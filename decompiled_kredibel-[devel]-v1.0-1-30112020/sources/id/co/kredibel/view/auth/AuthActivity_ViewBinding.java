package id.co.kredibel.view.auth;

import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import butterknife.internal.Utils;
import com.google.android.material.textfield.TextInputEditText;
import id.co.kredibel.devel.R;
import id.co.kredibel.view.base.BaseActionActivity_ViewBinding;

/* loaded from: classes2.dex */
public class AuthActivity_ViewBinding extends BaseActionActivity_ViewBinding {
    private AuthActivity target;

    public AuthActivity_ViewBinding(AuthActivity authActivity) {
        this(authActivity, authActivity.getWindow().getDecorView());
    }

    public AuthActivity_ViewBinding(AuthActivity authActivity, View view) {
        super(authActivity, view);
        this.target = authActivity;
        authActivity.progressBar = (ProgressBar) Utils.findRequiredViewAsType(view, R.id.progressBar, "field 'progressBar'", ProgressBar.class);
        authActivity.btnSignIn = (Button) Utils.findRequiredViewAsType(view, R.id.btnSignIn, "field 'btnSignIn'", Button.class);
        authActivity.edtPhone = (TextInputEditText) Utils.findRequiredViewAsType(view, R.id.edtPhone, "field 'edtPhone'", TextInputEditText.class);
        authActivity.googleLoginBtn = (Button) Utils.findRequiredViewAsType(view, R.id.googleLoginBtn, "field 'googleLoginBtn'", Button.class);
    }

    @Override // id.co.kredibel.view.base.BaseActionActivity_ViewBinding, butterknife.Unbinder
    public void unbind() {
        AuthActivity authActivity = this.target;
        if (authActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.target = null;
        authActivity.progressBar = null;
        authActivity.btnSignIn = null;
        authActivity.edtPhone = null;
        authActivity.googleLoginBtn = null;
        super.unbind();
    }
}
