package id.co.kredibel.view.reviews;

import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RatingBar;
import android.widget.TextView;
import butterknife.internal.Utils;
import com.google.android.material.textfield.TextInputEditText;
import id.co.kredibel.devel.R;
import id.co.kredibel.view.base.BaseActionActivity_ViewBinding;

/* loaded from: classes2.dex */
public class ReviewActivity_ViewBinding extends BaseActionActivity_ViewBinding {
    private ReviewActivity target;

    public ReviewActivity_ViewBinding(ReviewActivity reviewActivity) {
        this(reviewActivity, reviewActivity.getWindow().getDecorView());
    }

    public ReviewActivity_ViewBinding(ReviewActivity reviewActivity, View view) {
        super(reviewActivity, view);
        this.target = reviewActivity;
        reviewActivity.containerPostReview = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.containerPostReview, "field 'containerPostReview'", LinearLayout.class);
        reviewActivity.progressBar = (ProgressBar) Utils.findRequiredViewAsType(view, R.id.progressBar, "field 'progressBar'", ProgressBar.class);
        reviewActivity.containerBukti = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.containerBukti, "field 'containerBukti'", LinearLayout.class);
        reviewActivity.imgAddImage = (ImageView) Utils.findRequiredViewAsType(view, R.id.imgAddImage, "field 'imgAddImage'", ImageView.class);
        reviewActivity.txtChooseFile = (TextView) Utils.findRequiredViewAsType(view, R.id.txtChooseFile, "field 'txtChooseFile'", TextView.class);
        reviewActivity.ratingbarUlasan = (RatingBar) Utils.findRequiredViewAsType(view, R.id.ratingbarUlasan, "field 'ratingbarUlasan'", RatingBar.class);
        reviewActivity.edtJudulReview = (TextInputEditText) Utils.findRequiredViewAsType(view, R.id.edtJudulReview, "field 'edtJudulReview'", TextInputEditText.class);
        reviewActivity.edtDesReview = (EditText) Utils.findRequiredViewAsType(view, R.id.edtDesReview, "field 'edtDesReview'", EditText.class);
        reviewActivity.btnSendReview = (Button) Utils.findRequiredViewAsType(view, R.id.btnSendReview, "field 'btnSendReview'", Button.class);
    }

    @Override // id.co.kredibel.view.base.BaseActionActivity_ViewBinding, butterknife.Unbinder
    public void unbind() {
        ReviewActivity reviewActivity = this.target;
        if (reviewActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.target = null;
        reviewActivity.containerPostReview = null;
        reviewActivity.progressBar = null;
        reviewActivity.containerBukti = null;
        reviewActivity.imgAddImage = null;
        reviewActivity.txtChooseFile = null;
        reviewActivity.ratingbarUlasan = null;
        reviewActivity.edtJudulReview = null;
        reviewActivity.edtDesReview = null;
        reviewActivity.btnSendReview = null;
        super.unbind();
    }
}
