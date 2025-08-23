package id.co.kredibel.view.profile;

import android.net.Uri;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.UserProfileChangeRequest;
import id.co.kredibel.model.parcels.User;
import id.co.kredibel.model.services.Session;
import id.co.kredibel.view.base.BasePresenter;

/* loaded from: classes2.dex */
public class ProfilePresenter implements BasePresenter<ProfileView> {
    ProfileView profileView;

    void loadDataProfile() {
        this.profileView.onProgress(true);
        this.profileView.onLoadData(Session.getUser());
        this.profileView.onProgress(false);
    }

    void changePassword(String str) {
        this.profileView.onProgress(true);
        FirebaseAuth.getInstance().getCurrentUser().updatePassword(str).addOnCompleteListener(new OnCompleteListener() { // from class: id.co.kredibel.view.profile.-$$Lambda$ProfilePresenter$IaT1KtvpUr1H11gnsNN5HlkvkXo
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                this.f$0.lambda$changePassword$0$ProfilePresenter(task);
            }
        });
    }

    public /* synthetic */ void lambda$changePassword$0$ProfilePresenter(Task task) {
        if (task.isSuccessful()) {
            this.profileView.onProgress(false);
        }
    }

    void updateEmail(final User user, String str) {
        this.profileView.onProgress(true);
        user.setEmail(str);
        FirebaseAuth.getInstance().getCurrentUser().updateEmail(str).addOnCompleteListener(new OnCompleteListener<Void>() { // from class: id.co.kredibel.view.profile.ProfilePresenter.1
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public void onComplete(Task<Void> task) {
                if (task.isSuccessful()) {
                    ProfilePresenter.this.profileView.onLoadData(user);
                    ProfilePresenter.this.profileView.onProgress(false);
                }
            }
        });
    }

    void updateProfile(final User user) {
        this.profileView.onProgress(true);
        FirebaseAuth.getInstance().getCurrentUser().updateProfile(new UserProfileChangeRequest.Builder().setDisplayName(user.getDisplayname()).setPhotoUri(Uri.parse(user.getPhotourl())).build()).addOnCompleteListener(new OnCompleteListener() { // from class: id.co.kredibel.view.profile.-$$Lambda$ProfilePresenter$4R6G1q5XGQu-ooNZICrGufnGM0Y
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                this.f$0.lambda$updateProfile$1$ProfilePresenter(user, task);
            }
        });
    }

    public /* synthetic */ void lambda$updateProfile$1$ProfilePresenter(User user, Task task) {
        if (task.isSuccessful()) {
            Session.updateUser(user);
            this.profileView.onLoadData(user);
            this.profileView.onProgress(false);
        }
    }

    @Override // id.co.kredibel.view.base.BasePresenter
    public void onAttach(ProfileView profileView) {
        this.profileView = profileView;
    }

    @Override // id.co.kredibel.view.base.BasePresenter
    public void onDetach() {
        this.profileView = null;
    }
}
