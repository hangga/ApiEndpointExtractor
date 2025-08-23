package id.co.kredibel.view.auth;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import butterknife.BindView;
import butterknife.ButterKnife;
import com.google.firebase.auth.PhoneAuthCredential;
import id.co.kredibel.devel.R;
import id.co.kredibel.model.parcels.User;
import id.co.kredibel.model.services.Session;
import id.co.kredibel.view.base.BaseActionActivity;

/* loaded from: classes2.dex */
public class OtpActivity extends BaseActionActivity implements AuthView {
    AuthPresenter authPresenter;

    @BindView(R.id.btnSend)
    Button btnSend;

    @BindView(R.id.edtOtp)
    EditText edtOtp;

    @BindView(R.id.progressBar)
    ProgressBar progressBar;
    private String verification_id;

    @Override // id.co.kredibel.view.auth.AuthView
    public void onConnect(boolean z) {
    }

    @Override // id.co.kredibel.view.base.BaseView
    public void onEmpty() {
    }

    @Override // id.co.kredibel.view.auth.AuthView
    public void onGetCredential(PhoneAuthCredential phoneAuthCredential) {
    }

    @Override // id.co.kredibel.view.auth.AuthView
    public void onOTPSent(String str) {
    }

    @Override // id.co.kredibel.view.base.BaseActionActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_otp);
        ButterKnife.bind(this);
        this.verification_id = getIntent().getStringExtra("verification_id");
        this.authPresenter = new AuthPresenter();
        this.authPresenter.onAttach((AuthView) this);
        initToolbar(getString(R.string.otp_title), new View.OnClickListener() { // from class: id.co.kredibel.view.auth.-$$Lambda$OtpActivity$pXvZjwpq-iiFbzHo39yo6OxxTk8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.lambda$onCreate$0$OtpActivity(view);
            }
        });
        this.btnSend.setOnClickListener(new View.OnClickListener() { // from class: id.co.kredibel.view.auth.-$$Lambda$OtpActivity$g-H82Q2iVFyNyu3ta2SFuo_3a7Q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.lambda$onCreate$1$OtpActivity(view);
            }
        });
    }

    public /* synthetic */ void lambda$onCreate$0$OtpActivity(View view) {
        finish();
    }

    public /* synthetic */ void lambda$onCreate$1$OtpActivity(View view) {
        this.authPresenter.verifyOTP(this, this.verification_id, this.edtOtp.getText().toString().trim());
    }

    @Override // id.co.kredibel.view.auth.AuthView
    public void onSigned(User user) {
        Session.updateUser(user);
        Intent intent = new Intent();
        intent.putExtra("is_success", true);
        setResult(123, intent);
        finish();
    }

    @Override // id.co.kredibel.view.base.BaseView
    public void onProgress(boolean z) {
        if (z) {
            this.progressBar.setVisibility(0);
            this.edtOtp.setEnabled(false);
            this.btnSend.setEnabled(false);
        } else {
            this.progressBar.setVisibility(8);
            this.edtOtp.setEnabled(true);
            this.btnSend.setEnabled(true);
        }
    }

    @Override // id.co.kredibel.view.base.BaseView
    public void onError(String str) {
        showMessage(str);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.authPresenter.onDetach();
    }
}
