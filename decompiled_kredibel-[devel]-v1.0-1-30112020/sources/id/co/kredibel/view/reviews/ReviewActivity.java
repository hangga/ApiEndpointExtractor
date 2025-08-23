package id.co.kredibel.view.reviews;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RatingBar;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.ButterKnife;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import id.co.kredibel.devel.R;
import id.co.kredibel.model.data.remote.response.postreview.PostReviewResponse;
import id.co.kredibel.model.services.Session;
import id.co.kredibel.utils.FileCompressor;
import id.co.kredibel.utils.Prop;
import id.co.kredibel.utils.Utils;
import id.co.kredibel.view.attachment.ViewThumbAttachment;
import id.co.kredibel.view.base.BaseActionActivity;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Objects;

/* loaded from: classes2.dex */
public class ReviewActivity extends BaseActionActivity implements ReviewView {

    @BindView(R.id.btnSendReview)
    Button btnSendReview;

    @BindView(R.id.containerBukti)
    LinearLayout containerBukti;

    @BindView(R.id.containerPostReview)
    LinearLayout containerPostReview;

    @BindView(R.id.edtDesReview)
    EditText edtDesReview;

    @BindView(R.id.edtJudulReview)
    TextInputEditText edtJudulReview;

    @BindView(R.id.imgAddImage)
    ImageView imgAddImage;
    String nomor;

    @BindView(R.id.progressBar)
    ProgressBar progressBar;

    @BindView(R.id.ratingbarUlasan)
    RatingBar ratingbarUlasan;
    ReviewPresenter reviewPresenter;

    @BindView(R.id.txtChooseFile)
    TextView txtChooseFile;
    int type;
    private View.OnClickListener viewBuktiClick = new View.OnClickListener() { // from class: id.co.kredibel.view.reviews.-$$Lambda$ReviewActivity$5AjfkILXxkcOjO3MV2VosyqBDdU
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.f$0.lambda$new$0$ReviewActivity(view);
        }
    };

    @Override // id.co.kredibel.view.base.BaseView
    public void onEmpty() {
    }

    public /* synthetic */ void lambda$new$0$ReviewActivity(View view) {
        takeGallery(this);
    }

    @Override // id.co.kredibel.view.base.BaseActionActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_review);
        ButterKnife.bind(this);
        this.reviewPresenter = new ReviewPresenter(this);
        this.mCompressor = new FileCompressor(this);
        this.type = getIntent().getIntExtra("type", 0);
        this.nomor = getIntent().getStringExtra(Prop.NOMOR);
        initToolbar(getString(R.string.write_review), new View.OnClickListener() { // from class: id.co.kredibel.view.reviews.-$$Lambda$ReviewActivity$ewYHQ4KaUYCbtf6vDTBfqjcW5lw
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.lambda$onCreate$1$ReviewActivity(view);
            }
        });
        initview();
    }

    public /* synthetic */ void lambda$onCreate$1$ReviewActivity(View view) {
        finish();
    }

    void initview() {
        this.imgAddImage.setOnClickListener(this.viewBuktiClick);
        this.txtChooseFile.setOnClickListener(this.viewBuktiClick);
        this.btnSendReview.setOnClickListener(new View.OnClickListener() { // from class: id.co.kredibel.view.reviews.-$$Lambda$ReviewActivity$HvQ0Q2Y94m828xqTaoqpRU4WSYk
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.lambda$initview$2$ReviewActivity(view);
            }
        });
    }

    public /* synthetic */ void lambda$initview$2$ReviewActivity(View view) {
        if (isInputValid()) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < this.containerBukti.getChildCount(); i++) {
                if (this.containerBukti.getChildAt(i) instanceof ViewThumbAttachment) {
                    arrayList.add(((ViewThumbAttachment) this.containerBukti.getChildAt(i)).getImageResponse().getData().getFilename());
                }
            }
            this.reviewPresenter.postReview(this.type, Session.getUser().getToken(), this.nomor, ((Editable) Objects.requireNonNull(this.edtJudulReview.getText())).toString(), this.edtDesReview.getText().toString(), (int) this.ratingbarUlasan.getRating(), arrayList);
        }
    }

    boolean isInputValid() {
        boolean z;
        int i = 0;
        while (true) {
            if (i >= this.containerPostReview.getChildCount()) {
                z = true;
                break;
            }
            if ((this.containerPostReview.getChildAt(i) instanceof TextInputLayout) && ((TextInputLayout) this.containerPostReview.getChildAt(i)).getEditText().getText().toString().isEmpty()) {
                Utils.showBallon(this, this.containerPostReview.getChildAt(i), ((TextInputLayout) this.containerPostReview.getChildAt(i)).getHint().toString());
                z = false;
                break;
            }
            i++;
        }
        if (this.ratingbarUlasan.getRating() < 1.0f) {
            Utils.showBallon(this, this.ratingbarUlasan, "Rating Penjual?");
            z = false;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.containerBukti.getChildCount(); i3++) {
            if (this.containerBukti.getChildAt(i3) instanceof ViewThumbAttachment) {
                i2++;
            }
        }
        if (i2 >= 1) {
            return z;
        }
        Utils.showBallon(this, this.containerBukti, getString(R.string.label_upload_bukti));
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: invalidateThumb, reason: merged with bridge method [inline-methods] */
    public void lambda$attachBukti$3$ReviewActivity() {
        if (this.containerBukti.getChildCount() == 2) {
            this.txtChooseFile.setVisibility(0);
            this.imgAddImage.setVisibility(8);
        } else {
            this.txtChooseFile.setVisibility(8);
            this.imgAddImage.setVisibility(0);
        }
    }

    private void attachBukti(File file) {
        this.containerBukti.addView(new ViewThumbAttachment(file, this, new ViewThumbAttachment.OnRemoveAction() { // from class: id.co.kredibel.view.reviews.-$$Lambda$ReviewActivity$m3hC3vtUoyDd6D9gk9qflgzPwg4
            @Override // id.co.kredibel.view.attachment.ViewThumbAttachment.OnRemoveAction
            public final void onRemoved() {
                this.f$0.lambda$attachBukti$3$ReviewActivity();
            }
        }), this.containerBukti.getChildCount() == 2 ? 0 : this.containerBukti.getChildCount() - 2);
        lambda$attachBukti$3$ReviewActivity();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 == -1) {
            if (i == PICK_GALLERY) {
                try {
                    attachBukti(this.mCompressor.compressToFile(new File(getRealPathFromUri(((Intent) Objects.requireNonNull(intent)).getData()))));
                    return;
                } catch (IOException e) {
                    Utils.log("CEK-DISINI:" + e.getMessage());
                    e.printStackTrace();
                    return;
                }
            }
            if (i == PICK_CAMERA) {
                try {
                    attachBukti(this.mCompressor.compressToFile(this.camerafile));
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
            }
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity, androidx.core.app.ActivityCompat.OnRequestPermissionsResultCallback
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (i == PERMISSION_REQ_INTERNAL_STORAGE) {
            takeGallery(this);
        } else if (i == PERMISSION_REQ_CAMERA) {
            takeCamera();
        }
    }

    @Override // id.co.kredibel.view.reviews.ReviewView
    public void onSuccess(PostReviewResponse postReviewResponse) {
        Intent intent = new Intent();
        intent.putExtra(Prop.REVIEW_DATA, postReviewResponse);
        setResult(-1, intent);
        finish();
    }

    @Override // id.co.kredibel.view.base.BaseView
    public void onProgress(boolean z) {
        this.progressBar.setVisibility(z ? 0 : 8);
        this.btnSendReview.setEnabled(!z);
    }

    @Override // id.co.kredibel.view.base.BaseView
    public void onError(String str) {
        showMessage(str);
    }
}
