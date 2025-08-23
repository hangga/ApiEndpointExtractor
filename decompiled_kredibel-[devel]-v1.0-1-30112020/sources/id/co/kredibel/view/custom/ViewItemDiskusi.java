package id.co.kredibel.view.custom;

import android.content.Context;
import android.view.LayoutInflater;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import de.hdodenhof.circleimageview.CircleImageView;
import id.co.kredibel.devel.R;
import id.co.kredibel.model.data.remote.response.bank.DiscussionItem;
import id.co.kredibel.utils.ImageUtils;
import java.util.Objects;

/* loaded from: classes2.dex */
public class ViewItemDiskusi extends ConstraintLayout {
    CircleImageView imgAccount;
    TextView tv_date;
    TextView tv_diskusi;
    TextView tv_nama;

    public ViewItemDiskusi(Context context, DiscussionItem discussionItem) {
        super(context);
        inflate(context);
        setData(context, discussionItem);
    }

    void setData(Context context, DiscussionItem discussionItem) {
        ImageUtils.loadAvatar(context, discussionItem.getUser().getPictureUrl(), this.imgAccount);
        this.tv_nama.setText(discussionItem.getUser().getFirstName() + " " + discussionItem.getUser().getLastName());
        this.tv_date.setText(discussionItem.getCreatedAt());
        this.tv_diskusi.setText(discussionItem.getDiscussion());
    }

    void inflate(Context context) {
        ((LayoutInflater) Objects.requireNonNull((LayoutInflater) context.getSystemService("layout_inflater"))).inflate(R.layout.layout_item_diskusi, this);
        this.imgAccount = (CircleImageView) findViewById(R.id.imgAccount);
        this.tv_nama = (TextView) findViewById(R.id.tv_nama);
        this.tv_date = (TextView) findViewById(R.id.tv_date);
        this.tv_diskusi = (TextView) findViewById(R.id.tv_diskusi);
    }
}
