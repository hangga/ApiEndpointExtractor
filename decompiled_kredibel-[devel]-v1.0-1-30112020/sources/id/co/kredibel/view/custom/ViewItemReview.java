package id.co.kredibel.view.custom;

import android.content.Context;
import android.view.LayoutInflater;
import android.widget.RatingBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import de.hdodenhof.circleimageview.CircleImageView;
import id.co.kredibel.devel.R;
import id.co.kredibel.model.data.remote.response.ReviewItem;
import id.co.kredibel.utils.ImageUtils;
import java.util.Objects;

/* loaded from: classes2.dex */
public class ViewItemReview extends ConstraintLayout {
    CircleImageView imgAccount;
    RatingBar ratingbar_ulasan;
    TextView tv_date;
    TextView tv_nama;
    TextView tv_review;
    TextView tv_title_review;

    public ViewItemReview(Context context, ReviewItem reviewItem) {
        super(context);
        inflate(context);
        setData(context, reviewItem);
    }

    void setData(Context context, ReviewItem reviewItem) {
        ImageUtils.loadAvatar(context, reviewItem.getUser().getPictureUrl(), this.imgAccount);
        this.tv_nama.setText(reviewItem.getUser().getFirstName() + " " + reviewItem.getUser().getLastName());
        this.tv_date.setText(reviewItem.getCreatedAt());
        this.tv_title_review.setText(reviewItem.getTitle());
        this.tv_review.setText(reviewItem.getReview());
        this.ratingbar_ulasan.setRating((float) reviewItem.getRating().intValue());
    }

    void inflate(Context context) {
        ((LayoutInflater) Objects.requireNonNull((LayoutInflater) context.getSystemService("layout_inflater"))).inflate(R.layout.layout_item_ulasan_relative, this);
        this.imgAccount = (CircleImageView) findViewById(R.id.imgAccount);
        this.tv_nama = (TextView) findViewById(R.id.tv_nama);
        this.tv_date = (TextView) findViewById(R.id.tv_date);
        this.ratingbar_ulasan = (RatingBar) findViewById(R.id.ratingbar_ulasan);
        this.tv_title_review = (TextView) findViewById(R.id.tv_title_review);
        this.tv_review = (TextView) findViewById(R.id.tv_review);
    }
}
