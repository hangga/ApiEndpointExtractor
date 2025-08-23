package id.co.kredibel.view.auth;

import android.app.Activity;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.tasks.Task;
import com.google.firebase.FirebaseException;
import com.google.firebase.auth.PhoneAuthCredential;
import com.google.firebase.auth.PhoneAuthProvider;
import id.co.kredibel.devel.R;
import id.co.kredibel.model.data.remote.ApiInterface;
import id.co.kredibel.model.data.remote.RetrofitClient;
import id.co.kredibel.model.parcels.User;
import id.co.kredibel.model.services.GoogleServices;
import id.co.kredibel.utils.NetworkUtils;
import id.co.kredibel.view.base.BasePresenter;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import retrofit2.Response;

/* loaded from: classes2.dex */
public class AuthPresenter implements BasePresenter<AuthView> {
    private ApiInterface apiInterface;
    private AuthView authView;

    public void connect(String str, String str2, String str3) {
        this.authView.onProgress(true);
        if (this.apiInterface == null) {
            this.apiInterface = (ApiInterface) RetrofitClient.getRetrofit().create(ApiInterface.class);
        }
        this.apiInterface.connect(str, str2, str3).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<Response<Void>>() { // from class: id.co.kredibel.view.auth.AuthPresenter.1
            @Override // io.reactivex.Observer
            public void onComplete() {
            }

            @Override // io.reactivex.Observer
            public void onSubscribe(Disposable disposable) {
            }

            @Override // io.reactivex.Observer
            public void onNext(Response<Void> response) {
                AuthPresenter.this.authView.onProgress(false);
                AuthPresenter.this.authView.onConnect(true);
            }

            @Override // io.reactivex.Observer
            public void onError(Throwable th) {
                AuthPresenter.this.authView.onProgress(false);
                AuthPresenter.this.authView.onConnect(false);
            }
        });
    }

    void verifyGoogleAccount(Activity activity, Task<GoogleSignInAccount> task) throws Throwable {
        this.authView.onProgress(true);
        try {
            GoogleSignInAccount result = task.getResult(ApiException.class);
            if (result != null) {
                new GoogleServices().firebaseAuthWithGoogle(activity, result, new GoogleServices.OnGetToken() { // from class: id.co.kredibel.view.auth.AuthPresenter.2
                    @Override // id.co.kredibel.model.services.GoogleServices.OnGetToken
                    public void onComplete(User user) {
                        AuthPresenter.this.authView.onProgress(false);
                        AuthPresenter.this.authView.onSigned(user);
                    }

                    @Override // id.co.kredibel.model.services.GoogleServices.OnGetToken
                    public void onFailed(String str) {
                        AuthPresenter.this.authView.onProgress(false);
                        AuthPresenter.this.authView.onError(str);
                    }
                });
            }
        } catch (ApiException e) {
            e.printStackTrace();
        }
    }

    void verifyOTP(Activity activity, String str, String str2) {
        this.authView.onProgress(true);
        if (!NetworkUtils.isConnectedFast(activity) && activity != null) {
            this.authView.onProgress(false);
            this.authView.onError(activity.getString(R.string.error_connection));
        } else {
            new GoogleServices().firebaseAuthWithPhone(activity, PhoneAuthProvider.getCredential(str, str2), new GoogleServices.OnGetToken() { // from class: id.co.kredibel.view.auth.AuthPresenter.3
                @Override // id.co.kredibel.model.services.GoogleServices.OnGetToken
                public void onComplete(User user) {
                    AuthPresenter.this.authView.onProgress(false);
                    AuthPresenter.this.authView.onSigned(user);
                }

                @Override // id.co.kredibel.model.services.GoogleServices.OnGetToken
                public void onFailed(String str3) {
                    AuthPresenter.this.authView.onError(str3);
                    AuthPresenter.this.authView.onProgress(false);
                }
            });
        }
    }

    public void verifyPhone(Activity activity, String str) {
        this.authView.onProgress(true);
        if (!NetworkUtils.isConnectedFast(activity) && activity != null) {
            this.authView.onProgress(false);
            this.authView.onError(activity.getString(R.string.error_connection));
        } else {
            PhoneAuthProvider.getInstance().verifyPhoneNumber(str, 60L, TimeUnit.SECONDS, activity, new PhoneAuthProvider.OnVerificationStateChangedCallbacks() { // from class: id.co.kredibel.view.auth.AuthPresenter.4
                @Override // com.google.firebase.auth.PhoneAuthProvider.OnVerificationStateChangedCallbacks
                public void onVerificationCompleted(PhoneAuthCredential phoneAuthCredential) {
                    AuthPresenter.this.authView.onProgress(false);
                    AuthPresenter.this.authView.onGetCredential(phoneAuthCredential);
                }

                @Override // com.google.firebase.auth.PhoneAuthProvider.OnVerificationStateChangedCallbacks
                public void onVerificationFailed(FirebaseException firebaseException) {
                    AuthPresenter.this.authView.onProgress(false);
                    AuthPresenter.this.authView.onError(firebaseException.getMessage());
                }

                @Override // com.google.firebase.auth.PhoneAuthProvider.OnVerificationStateChangedCallbacks
                public void onCodeSent(String str2, PhoneAuthProvider.ForceResendingToken forceResendingToken) {
                    AuthPresenter.this.authView.onProgress(false);
                    AuthPresenter.this.authView.onOTPSent(str2);
                }
            });
        }
    }

    @Override // id.co.kredibel.view.base.BasePresenter
    public void onAttach(AuthView authView) {
        this.authView = authView;
    }

    @Override // id.co.kredibel.view.base.BasePresenter
    public void onDetach() {
        this.authView = null;
    }
}
