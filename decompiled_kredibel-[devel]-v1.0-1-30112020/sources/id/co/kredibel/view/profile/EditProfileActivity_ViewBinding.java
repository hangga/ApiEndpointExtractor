package id.co.kredibel.view.profile;

import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import butterknife.internal.Utils;
import com.google.android.material.textfield.TextInputEditText;
import de.hdodenhof.circleimageview.CircleImageView;
import id.co.kredibel.devel.R;
import id.co.kredibel.view.base.BaseActionActivity_ViewBinding;

/* loaded from: classes2.dex */
public class EditProfileActivity_ViewBinding extends BaseActionActivity_ViewBinding {
    private EditProfileActivity target;

    public EditProfileActivity_ViewBinding(EditProfileActivity editProfileActivity) {
        this(editProfileActivity, editProfileActivity.getWindow().getDecorView());
    }

    public EditProfileActivity_ViewBinding(EditProfileActivity editProfileActivity, View view) {
        super(editProfileActivity, view);
        this.target = editProfileActivity;
        editProfileActivity.progressBar = (ProgressBar) Utils.findRequiredViewAsType(view, R.id.progressBar, "field 'progressBar'", ProgressBar.class);
        editProfileActivity.edtNama = (TextInputEditText) Utils.findRequiredViewAsType(view, R.id.edtNama, "field 'edtNama'", TextInputEditText.class);
        editProfileActivity.edtDeskripsi = (EditText) Utils.findRequiredViewAsType(view, R.id.edtDeskripsi, "field 'edtDeskripsi'", EditText.class);
        editProfileActivity.imgProfileEdit = (CircleImageView) Utils.findRequiredViewAsType(view, R.id.imgProfileEdit, "field 'imgProfileEdit'", CircleImageView.class);
        editProfileActivity.btnUpdate = (Button) Utils.findRequiredViewAsType(view, R.id.btnUpdate, "field 'btnUpdate'", Button.class);
        editProfileActivity.avatarContainer = (RelativeLayout) Utils.findRequiredViewAsType(view, R.id.avatarContainer, "field 'avatarContainer'", RelativeLayout.class);
    }

    @Override // id.co.kredibel.view.base.BaseActionActivity_ViewBinding, butterknife.Unbinder
    public void unbind() {
        EditProfileActivity editProfileActivity = this.target;
        if (editProfileActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.target = null;
        editProfileActivity.progressBar = null;
        editProfileActivity.edtNama = null;
        editProfileActivity.edtDeskripsi = null;
        editProfileActivity.imgProfileEdit = null;
        editProfileActivity.btnUpdate = null;
        editProfileActivity.avatarContainer = null;
        super.unbind();
    }
}
