package id.co.kredibel.view.splash;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import androidx.appcompat.app.AppCompatActivity;
import id.co.kredibel.devel.R;
import id.co.kredibel.model.parcels.User;
import id.co.kredibel.model.services.GoogleServices;
import id.co.kredibel.model.services.Session;
import id.co.kredibel.view.MainActivity;
import id.co.kredibel.view.auth.AuthActivity;
import java.util.Objects;

/* loaded from: classes2.dex */
public class SplashActivity extends AppCompatActivity implements SplashView {
    SplashPresenter splashPresenter;

    @Override // id.co.kredibel.view.base.BaseView
    public void onEmpty() {
    }

    @Override // id.co.kredibel.view.base.BaseView
    public void onError(String str) {
    }

    @Override // id.co.kredibel.view.base.BaseView
    public void onProgress(boolean z) {
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        getWindow().setFlags(1024, 1024);
        getWindow().getDecorView().setSystemUiVisibility(6);
        this.splashPresenter = new SplashPresenter(this);
        setContentView(R.layout.activity_splash);
        new Handler().postDelayed(new Runnable() { // from class: id.co.kredibel.view.splash.-$$Lambda$SplashActivity$Mwa7hucAwywg_SKHk9Zly-R5JEg
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$onCreate$0$SplashActivity();
            }
        }, 2000L);
    }

    public /* synthetic */ void lambda$onCreate$0$SplashActivity() {
        Session.getUser(new Session.OnGetUser() { // from class: id.co.kredibel.view.splash.SplashActivity.1
            @Override // id.co.kredibel.model.services.Session.OnGetUser
            public void onGetUser(User user) {
                if (user != null) {
                    SplashActivity.this.splashPresenter.checkValid(SplashActivity.this);
                } else {
                    SplashActivity.this.gologin();
                }
            }

            @Override // id.co.kredibel.model.services.Session.OnGetUser
            public void onFailed(String str) {
                Log.d("test", "splash cek:" + str);
            }
        });
    }

    void goHome() {
        startActivity(new Intent(this, (Class<?>) MainActivity.class));
        finish();
    }

    void gologin() {
        startActivity(new Intent(this, (Class<?>) AuthActivity.class));
        finish();
    }

    void gologin(String str) {
        Intent intent = new Intent(this, (Class<?>) AuthActivity.class);
        intent.putExtra("phoneNumber", str);
        startActivity(intent);
        finish();
    }

    @Override // id.co.kredibel.view.splash.SplashView
    public void onTokenValid(boolean z) {
        if (z) {
            goHome();
        } else {
            new GoogleServices().refreshToken(new GoogleServices.OnGetToken() { // from class: id.co.kredibel.view.splash.SplashActivity.2
                @Override // id.co.kredibel.model.services.GoogleServices.OnGetToken
                public void onComplete(User user) {
                    SplashActivity.this.goHome();
                }

                @Override // id.co.kredibel.model.services.GoogleServices.OnGetToken
                public void onFailed(String str) {
                    SplashActivity.this.gologin(((User) Objects.requireNonNull(Session.getUser())).getPhone());
                }
            });
        }
    }
}
