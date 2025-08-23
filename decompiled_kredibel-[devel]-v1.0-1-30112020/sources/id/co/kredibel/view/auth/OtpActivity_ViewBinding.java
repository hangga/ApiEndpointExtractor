package id.co.kredibel.view.auth;

import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import butterknife.internal.Utils;
import id.co.kredibel.devel.R;
import id.co.kredibel.view.base.BaseActionActivity_ViewBinding;

/* loaded from: classes2.dex */
public class OtpActivity_ViewBinding extends BaseActionActivity_ViewBinding {
    private OtpActivity target;

    public OtpActivity_ViewBinding(OtpActivity otpActivity) {
        this(otpActivity, otpActivity.getWindow().getDecorView());
    }

    public OtpActivity_ViewBinding(OtpActivity otpActivity, View view) {
        super(otpActivity, view);
        this.target = otpActivity;
        otpActivity.edtOtp = (EditText) Utils.findRequiredViewAsType(view, R.id.edtOtp, "field 'edtOtp'", EditText.class);
        otpActivity.btnSend = (Button) Utils.findRequiredViewAsType(view, R.id.btnSend, "field 'btnSend'", Button.class);
        otpActivity.progressBar = (ProgressBar) Utils.findRequiredViewAsType(view, R.id.progressBar, "field 'progressBar'", ProgressBar.class);
    }

    @Override // id.co.kredibel.view.base.BaseActionActivity_ViewBinding, butterknife.Unbinder
    public void unbind() {
        OtpActivity otpActivity = this.target;
        if (otpActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.target = null;
        otpActivity.edtOtp = null;
        otpActivity.btnSend = null;
        otpActivity.progressBar = null;
        super.unbind();
    }
}
