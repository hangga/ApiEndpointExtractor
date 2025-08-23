package id.co.kredibel.view.profile;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import androidx.fragment.app.FragmentActivity;
import butterknife.BindView;
import butterknife.ButterKnife;
import com.bumptech.glide.Glide;
import com.google.android.material.textfield.TextInputEditText;
import de.hdodenhof.circleimageview.CircleImageView;
import id.co.kredibel.devel.R;
import id.co.kredibel.model.parcels.User;
import id.co.kredibel.utils.FileCompressor;
import id.co.kredibel.utils.Prop;
import id.co.kredibel.view.attachment.Attach;
import id.co.kredibel.view.base.BaseActionActivity;
import java.io.File;
import java.io.IOException;
import java.util.Objects;

/* loaded from: classes2.dex */
public class EditProfileActivity extends BaseActionActivity implements ProfileView {
    private String attachment;

    @BindView(R.id.avatarContainer)
    RelativeLayout avatarContainer;

    @BindView(R.id.btnUpdate)
    Button btnUpdate;
    private File compressedFile;

    @BindView(R.id.edtDeskripsi)
    EditText edtDeskripsi;

    @BindView(R.id.edtNama)
    TextInputEditText edtNama;

    @BindView(R.id.imgProfileEdit)
    CircleImageView imgProfileEdit;
    private ProfilePresenter profilePresenter;

    @BindView(R.id.progressBar)
    ProgressBar progressBar;
    private User user;

    @Override // id.co.kredibel.view.base.BaseView
    public void onEmpty() {
    }

    @Override // id.co.kredibel.view.base.BaseActionActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.user = (User) getIntent().getParcelableExtra(Prop.USER);
        setContentView(R.layout.activity_edit_profile);
        ButterKnife.bind(this);
        this.profilePresenter = new ProfilePresenter();
        this.profilePresenter.onAttach((ProfileView) this);
        this.mCompressor = new FileCompressor(this);
        renderUser();
        initToolbar(getString(R.string.update_profile), new View.OnClickListener() { // from class: id.co.kredibel.view.profile.-$$Lambda$EditProfileActivity$GsIKmh2Y151upYu7vYvjcSCFLA4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.lambda$onCreate$0$EditProfileActivity(view);
            }
        });
    }

    public /* synthetic */ void lambda$onCreate$0$EditProfileActivity(View view) {
        finish();
    }

    private void renderUser() {
        Glide.with((FragmentActivity) this).load(this.user.getPhotourl()).into(this.imgProfileEdit);
        this.edtNama.setText(this.user.getDisplayname());
        this.edtDeskripsi.setText(this.user.getDescription());
        this.avatarContainer.setClickable(true);
        this.avatarContainer.setOnClickListener(new View.OnClickListener() { // from class: id.co.kredibel.view.profile.-$$Lambda$EditProfileActivity$FapNvJs4EjgZvHukSqRMFYcy0zw
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.lambda$renderUser$1$EditProfileActivity(view);
            }
        });
        this.btnUpdate.setOnClickListener(new View.OnClickListener() { // from class: id.co.kredibel.view.profile.-$$Lambda$EditProfileActivity$UJRdrMQ4LdjrSA41_YjGxGNxrzo
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.lambda$renderUser$2$EditProfileActivity(view);
            }
        });
    }

    public /* synthetic */ void lambda$renderUser$1$EditProfileActivity(View view) {
        takeGallery(this);
    }

    public /* synthetic */ void lambda$renderUser$2$EditProfileActivity(View view) {
        this.user.setDisplayname(this.edtNama.getText().toString());
        File file = this.compressedFile;
        if (file != null) {
            this.user.setPhotourl(file.getAbsolutePath());
        }
        this.user.setDescription(this.edtDeskripsi.getText().toString());
        this.profilePresenter.updateProfile(this.user);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 == -1 && i == PICK_GALLERY) {
            try {
                this.compressedFile = this.mCompressor.compressToFile(new File(getRealPathFromUri(((Intent) Objects.requireNonNull(intent)).getData())));
                Glide.with((FragmentActivity) this).load(this.compressedFile).into(this.imgProfileEdit);
                new Attach(this).upload(this.compressedFile, new Attach.OnUploadSuccess() { // from class: id.co.kredibel.view.profile.-$$Lambda$EditProfileActivity$iqvR1hvJ3suj9M9QnVTzdZ__Iuo
                    @Override // id.co.kredibel.view.attachment.Attach.OnUploadSuccess
                    public final void OnUpload(String str) {
                        this.f$0.lambda$onActivityResult$3$EditProfileActivity(str);
                    }
                });
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public /* synthetic */ void lambda$onActivityResult$3$EditProfileActivity(String str) {
        this.attachment = str;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity, androidx.core.app.ActivityCompat.OnRequestPermissionsResultCallback
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (i == PERMISSION_REQ_INTERNAL_STORAGE) {
            takeGallery(this);
        }
    }

    @Override // id.co.kredibel.view.profile.ProfileView
    public void onLoadData(User user) {
        setResult(-1, getIntent());
        finish();
    }

    @Override // id.co.kredibel.view.base.BaseView
    public void onProgress(boolean z) {
        this.progressBar.setVisibility(z ? 0 : 8);
    }

    @Override // id.co.kredibel.view.base.BaseView
    public void onError(String str) {
        showMessage(str);
    }
}
