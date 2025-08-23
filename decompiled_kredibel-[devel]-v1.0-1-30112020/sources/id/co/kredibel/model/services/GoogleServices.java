package id.co.kredibel.model.services;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.GetTokenResult;
import com.google.firebase.auth.GoogleAuthProvider;
import com.google.firebase.auth.PhoneAuthCredential;
import com.google.firebase.auth.UserInfo;
import id.co.kredibel.devel.R;
import id.co.kredibel.model.parcels.User;
import java.util.Objects;

/* loaded from: classes2.dex */
public class GoogleServices {
    private static GoogleSignInOptions gso;

    public interface OnGetToken {
        void onComplete(User user);

        void onFailed(String str);
    }

    public static GoogleSignInOptions getGso(Context context) {
        if (gso == null) {
            gso = new GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN).requestIdToken(context.getString(R.string.default_web_client_id)).requestEmail().build();
        }
        return gso;
    }

    private void getFirebaseToken(final FirebaseUser firebaseUser, final OnGetToken onGetToken) {
        if (firebaseUser != null) {
            firebaseUser.getIdToken(true).addOnCompleteListener(new OnCompleteListener() { // from class: id.co.kredibel.model.services.-$$Lambda$GoogleServices$Wy-lNa5S74trmkDvcTvi_UFiuV0
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task) {
                    GoogleServices.lambda$getFirebaseToken$0(firebaseUser, onGetToken, task);
                }
            });
        } else if (onGetToken != null) {
            onGetToken.onComplete(null);
        }
    }

    static /* synthetic */ void lambda$getFirebaseToken$0(FirebaseUser firebaseUser, OnGetToken onGetToken, Task task) {
        for (UserInfo userInfo : firebaseUser.getProviderData()) {
            User user = new User();
            user.setUid(userInfo.getUid());
            user.setDisplayname(userInfo.getDisplayName());
            user.setEmail(userInfo.getEmail());
            user.setPhone(userInfo.getPhoneNumber());
            user.setPhotourl(userInfo.getPhotoUrl() == null ? "" : userInfo.getPhotoUrl().toString());
            user.setToken(((GetTokenResult) Objects.requireNonNull(task.getResult())).getToken());
            Session.updateUser(user);
            if (onGetToken != null) {
                onGetToken.onComplete(user);
            }
        }
    }

    public void refreshToken() {
        getFirebaseToken(FirebaseAuth.getInstance().getCurrentUser(), null);
    }

    public void refreshToken(OnGetToken onGetToken) {
        getFirebaseToken(FirebaseAuth.getInstance().getCurrentUser(), onGetToken);
    }

    public void firebaseAuthWithGoogle(Activity activity, GoogleSignInAccount googleSignInAccount, final OnGetToken onGetToken) {
        FirebaseAuth.getInstance().signInWithCredential(GoogleAuthProvider.getCredential(googleSignInAccount.getIdToken(), null)).addOnCompleteListener(activity, new OnCompleteListener() { // from class: id.co.kredibel.model.services.-$$Lambda$GoogleServices$MOENKhWHiNZX-5Ll2AK6ZwHn5B4
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                this.f$0.lambda$firebaseAuthWithGoogle$2$GoogleServices(onGetToken, task);
            }
        });
    }

    public /* synthetic */ void lambda$firebaseAuthWithGoogle$2$GoogleServices(final OnGetToken onGetToken, final Task task) {
        if (task.isSuccessful()) {
            ((FirebaseUser) Objects.requireNonNull(FirebaseAuth.getInstance().getCurrentUser())).getIdToken(true).addOnCompleteListener(new OnCompleteListener() { // from class: id.co.kredibel.model.services.-$$Lambda$GoogleServices$FTuNA4YTELbG2jHCaLBaZqa-7Ic
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task2) {
                    this.f$0.lambda$null$1$GoogleServices(task, onGetToken, task2);
                }
            });
        }
    }

    public /* synthetic */ void lambda$null$1$GoogleServices(Task task, OnGetToken onGetToken, Task task2) {
        if (task.isSuccessful()) {
            getFirebaseToken(((AuthResult) Objects.requireNonNull(task.getResult())).getUser(), onGetToken);
        }
    }

    public void firebaseAuthWithPhone(Activity activity, PhoneAuthCredential phoneAuthCredential, final OnGetToken onGetToken) {
        FirebaseAuth.getInstance().signInWithCredential(phoneAuthCredential).addOnCompleteListener(activity, new OnCompleteListener() { // from class: id.co.kredibel.model.services.-$$Lambda$GoogleServices$ZPDz8igA6hcr59z9CC2ynth6Q-0
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                this.f$0.lambda$firebaseAuthWithPhone$3$GoogleServices(onGetToken, task);
            }
        });
    }

    public /* synthetic */ void lambda$firebaseAuthWithPhone$3$GoogleServices(OnGetToken onGetToken, Task task) {
        if (task.isSuccessful()) {
            getFirebaseToken(((AuthResult) Objects.requireNonNull(task.getResult())).getUser(), onGetToken);
        } else if (task.getException() instanceof FirebaseAuthInvalidCredentialsException) {
            onGetToken.onFailed("Kode tidak valid.");
        }
    }
}
