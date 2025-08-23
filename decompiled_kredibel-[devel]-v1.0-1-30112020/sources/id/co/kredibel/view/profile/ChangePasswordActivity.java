package id.co.kredibel.view.profile;

import android.os.Bundle;
import android.view.View;
import butterknife.ButterKnife;
import id.co.kredibel.devel.R;
import id.co.kredibel.view.base.BaseActionActivity;

/* loaded from: classes2.dex */
public class ChangePasswordActivity extends BaseActionActivity {
    @Override // id.co.kredibel.view.base.BaseActionActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_change_password);
        ButterKnife.bind(this);
        initToolbar(getString(R.string.change_pass), new View.OnClickListener() { // from class: id.co.kredibel.view.profile.-$$Lambda$ChangePasswordActivity$baroq1I1r2LLPlmxoT0pOZOxiyo
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.lambda$onCreate$0$ChangePasswordActivity(view);
            }
        });
    }

    public /* synthetic */ void lambda$onCreate$0$ChangePasswordActivity(View view) {
        finish();
    }
}
