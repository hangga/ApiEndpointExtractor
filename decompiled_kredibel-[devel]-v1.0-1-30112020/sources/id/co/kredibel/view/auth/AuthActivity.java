package id.co.kredibel.view.auth;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.Selection;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import butterknife.BindView;
import butterknife.ButterKnife;
import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.auth.api.signin.GoogleSignInClient;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.auth.PhoneAuthCredential;
import id.co.kredibel.devel.R;
import id.co.kredibel.model.parcels.User;
import id.co.kredibel.model.services.GoogleServices;
import id.co.kredibel.model.services.Session;
import id.co.kredibel.utils.Prop;
import id.co.kredibel.utils.Utils;
import id.co.kredibel.view.MainActivity;
import id.co.kredibel.view.base.BaseActionActivity;
import java.util.Objects;

/* loaded from: classes2.dex */
public class AuthActivity extends BaseActionActivity implements AuthView {
    private static final int RC_SIGN_IN = 9001;
    AuthPresenter authPresenter;

    @BindView(R.id.btnSignIn)
    Button btnSignIn;

    @BindView(R.id.edtPhone)
    TextInputEditText edtPhone;
    private int googleCountBefore = 0;

    @BindView(R.id.googleLoginBtn)
    Button googleLoginBtn;
    GoogleSignInClient googleSignInClient;
    String phoneNumber;

    @BindView(R.id.progressBar)
    ProgressBar progressBar;

    @Override // id.co.kredibel.view.auth.AuthView
    public void onConnect(boolean z) {
    }

    @Override // id.co.kredibel.view.base.BaseView
    public void onEmpty() {
    }

    @Override // id.co.kredibel.view.auth.AuthView
    public void onGetCredential(PhoneAuthCredential phoneAuthCredential) {
    }

    @Override // id.co.kredibel.view.base.BaseActionActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_auth);
        this.phoneNumber = getIntent().getStringExtra("phoneNumber");
        ButterKnife.bind(this);
        this.authPresenter = new AuthPresenter();
        this.authPresenter.onAttach((AuthView) this);
        prefixHandler("+62");
        TextInputEditText textInputEditText = this.edtPhone;
        String str = this.phoneNumber;
        textInputEditText.setText((str == null || str.length() <= 0) ? "" : this.phoneNumber);
        Selection.setSelection(this.edtPhone.getText(), this.edtPhone.getText().length());
        this.btnSignIn.setOnClickListener(new View.OnClickListener() { // from class: id.co.kredibel.view.auth.-$$Lambda$AuthActivity$Vdw7rOfaq7eHix72cdnpBZfIG40
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.lambda$onCreate$0$AuthActivity(view);
            }
        });
        this.googleSignInClient = GoogleSignIn.getClient((Activity) this, GoogleServices.getGso(this));
        this.googleLoginBtn.setOnClickListener(new View.OnClickListener() { // from class: id.co.kredibel.view.auth.-$$Lambda$AuthActivity$diE0sDvC2Uom2JtXZG-to4fs0CA
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.lambda$onCreate$1$AuthActivity(view);
            }
        });
    }

    public /* synthetic */ void lambda$onCreate$0$AuthActivity(View view) {
        if (((Editable) Objects.requireNonNull(this.edtPhone.getText())).toString().trim().length() > 0) {
            this.authPresenter.verifyPhone(this, this.edtPhone.getText().toString());
        }
    }

    public /* synthetic */ void lambda$onCreate$1$AuthActivity(View view) {
        this.googleCountBefore = Utils.getGoogleAccountCount(this);
        startActivityForResult(this.googleSignInClient.getSignInIntent(), RC_SIGN_IN);
    }

    private void prefixHandler(final String str) {
        this.edtPhone.setText(str);
        Selection.setSelection(this.edtPhone.getText(), ((Editable) Objects.requireNonNull(this.edtPhone.getText())).length());
        this.edtPhone.addTextChangedListener(new TextWatcher() { // from class: id.co.kredibel.view.auth.AuthActivity.1
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                if (editable.toString().startsWith(str)) {
                    return;
                }
                AuthActivity.this.edtPhone.setText(str);
                Selection.setSelection(AuthActivity.this.edtPhone.getText(), AuthActivity.this.edtPhone.getText().length());
            }
        });
    }

    @Override // id.co.kredibel.view.auth.AuthView
    public void onOTPSent(String str) {
        Intent intent = new Intent();
        intent.setClass(this, OtpActivity.class);
        intent.putExtra("verification_id", str);
        intent.putExtra(Prop.PARAM_POST_TYPE, 123);
        startActivityForResult(intent, 123);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onActivityResult(int i, int i2, Intent intent) throws Throwable {
        super.onActivityResult(i, i2, intent);
        if (i2 != 0) {
            if (i == 123) {
                if (((Intent) Objects.requireNonNull(intent)).getBooleanExtra("is_success", false)) {
                    startActivity(new Intent(this, (Class<?>) MainActivity.class));
                    finish();
                    return;
                }
                return;
            }
            if (i == RC_SIGN_IN) {
                this.authPresenter.verifyGoogleAccount(this, GoogleSignIn.getSignedInAccountFromIntent(intent));
            }
        }
    }

    @Override // id.co.kredibel.view.auth.AuthView
    public void onSigned(User user) {
        Session.updateUser(user);
        startActivity(new Intent(this, (Class<?>) MainActivity.class));
        finish();
    }

    @Override // id.co.kredibel.view.base.BaseView
    public void onProgress(boolean z) {
        if (z) {
            this.progressBar.setVisibility(0);
        } else {
            this.progressBar.setVisibility(8);
        }
        this.edtPhone.setEnabled(!z);
        this.btnSignIn.setEnabled(!z);
        this.googleLoginBtn.setEnabled(!z);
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
