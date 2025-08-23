package id.co.kredibel.view.profile;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import butterknife.BindView;
import butterknife.ButterKnife;
import com.bumptech.glide.Glide;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.auth.api.signin.GoogleSignInClient;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import de.hdodenhof.circleimageview.CircleImageView;
import id.co.kredibel.devel.R;
import id.co.kredibel.model.parcels.User;
import id.co.kredibel.model.services.GoogleServices;
import id.co.kredibel.model.services.Session;
import id.co.kredibel.utils.Prop;
import id.co.kredibel.view.MainActivity;
import id.co.kredibel.view.auth.AuthActivity;
import id.co.kredibel.view.custom.KDialog;
import java.util.Objects;

/* loaded from: classes2.dex */
public class ProfileFragment extends Fragment implements ProfileView {

    @BindView(R.id.btnUpdate)
    Button btnUpdate;
    User curentUser;
    private GoogleSignInClient googleSignInClient;

    @BindView(R.id.imgProfile)
    CircleImageView imgProfile;
    private MainActivity mainActivity;
    ProfilePresenter profilePresenter;

    @BindView(R.id.shimmerProfile)
    ShimmerFrameLayout shimmerProfile;

    @BindView(R.id.txtDescription)
    TextView txtDescription;

    @BindView(R.id.txtExit)
    TextView txtExit;

    @BindView(R.id.txtInitialName)
    TextView txtInitialName;

    @BindView(R.id.txtUsername)
    TextView txtUsername;

    @Override // id.co.kredibel.view.base.BaseView
    public void onEmpty() {
    }

    @Override // id.co.kredibel.view.base.BaseView
    public void onError(String str) {
    }

    public ProfileFragment() {
    }

    public ProfileFragment(MainActivity mainActivity) {
        this.mainActivity = mainActivity;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.profilePresenter = new ProfilePresenter();
        this.profilePresenter.onAttach((ProfileView) this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws NoSuchMethodException, SecurityException {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_profile, viewGroup, false);
        ButterKnife.bind(this, viewInflate);
        initAction();
        this.profilePresenter.loadDataProfile();
        return viewInflate;
    }

    private void initAction() {
        this.googleSignInClient = GoogleSignIn.getClient((Activity) this.mainActivity, GoogleServices.getGso(getActivity()));
        this.btnUpdate.setOnClickListener(new View.OnClickListener() { // from class: id.co.kredibel.view.profile.-$$Lambda$ProfileFragment$BX06mt2RkCgzx5t4bwYpzbs1zf0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.lambda$initAction$0$ProfileFragment(view);
            }
        });
        this.txtExit.setOnClickListener(new View.OnClickListener() { // from class: id.co.kredibel.view.profile.-$$Lambda$ProfileFragment$GbPzxOPbS3YQMYjKBG7-1FLxPWY
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.lambda$initAction$3$ProfileFragment(view);
            }
        });
    }

    public /* synthetic */ void lambda$initAction$0$ProfileFragment(View view) {
        Intent intent = new Intent(getContext(), (Class<?>) EditProfileActivity.class);
        intent.putExtra(Prop.USER, this.curentUser);
        startActivityForResult(intent, Prop.UPDATE_PROFILE_REQ);
    }

    public /* synthetic */ void lambda$initAction$3$ProfileFragment(View view) {
        KDialog kDialog = new KDialog(this.mainActivity);
        kDialog.setTitle(getString(R.string.signout_title_dialog));
        kDialog.setMessage(getString(R.string.signout_msg_dialog));
        kDialog.setOkAction(getString(R.string.exit), new View.OnClickListener() { // from class: id.co.kredibel.view.profile.-$$Lambda$ProfileFragment$63G7lcxz42bJqhShO0f-oqQaKrw
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.lambda$null$2$ProfileFragment(view2);
            }
        });
        kDialog.onCancel(getString(R.string.cancel));
        kDialog.show();
    }

    public /* synthetic */ void lambda$null$2$ProfileFragment(View view) {
        Session.removeUser();
        this.googleSignInClient.signOut().addOnCompleteListener(new OnCompleteListener() { // from class: id.co.kredibel.view.profile.-$$Lambda$ProfileFragment$-QqgGeNkcdxrc9OOz9-U-DIxhg0
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                this.f$0.lambda$null$1$ProfileFragment(task);
            }
        });
    }

    public /* synthetic */ void lambda$null$1$ProfileFragment(Task task) {
        startActivity(new Intent(this.mainActivity, (Class<?>) AuthActivity.class));
        this.mainActivity.finish();
    }

    private void renderview(User user) {
        this.curentUser = user;
        if (user.getPhotourl() != null && user.getPhotourl().length() > 0) {
            Glide.with(getContext()).load(user.getPhotourl()).into(this.imgProfile);
            this.txtInitialName.setVisibility(8);
        } else {
            this.txtInitialName.setVisibility(0);
        }
        if (user.getDisplayname() != null && user.getDisplayname().length() > 0) {
            this.txtInitialName.setText(user.getDisplayname().substring(0, 1));
            this.txtUsername.setText(user.getDisplayname());
        }
        if (user.getDescription() == null || user.getDescription().length() <= 0) {
            return;
        }
        this.txtDescription.setText(user.getDescription());
    }

    @Override // id.co.kredibel.view.profile.ProfileView
    public void onLoadData(User user) {
        renderview(user);
    }

    @Override // id.co.kredibel.view.base.BaseView
    public void onProgress(boolean z) {
        if (z) {
            this.shimmerProfile.startShimmer();
        } else {
            this.shimmerProfile.stopShimmer();
            this.shimmerProfile.hideShimmer();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 == -1 && i == Prop.UPDATE_PROFILE_REQ) {
            renderview((User) Objects.requireNonNull(Session.getUser()));
        }
    }
}
