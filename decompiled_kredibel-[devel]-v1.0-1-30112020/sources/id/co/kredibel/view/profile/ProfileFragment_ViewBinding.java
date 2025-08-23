package id.co.kredibel.view.profile;

import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.facebook.shimmer.ShimmerFrameLayout;
import de.hdodenhof.circleimageview.CircleImageView;
import id.co.kredibel.devel.R;

/* loaded from: classes2.dex */
public class ProfileFragment_ViewBinding implements Unbinder {
    private ProfileFragment target;

    public ProfileFragment_ViewBinding(ProfileFragment profileFragment, View view) {
        this.target = profileFragment;
        profileFragment.shimmerProfile = (ShimmerFrameLayout) Utils.findRequiredViewAsType(view, R.id.shimmerProfile, "field 'shimmerProfile'", ShimmerFrameLayout.class);
        profileFragment.imgProfile = (CircleImageView) Utils.findRequiredViewAsType(view, R.id.imgProfile, "field 'imgProfile'", CircleImageView.class);
        profileFragment.txtExit = (TextView) Utils.findRequiredViewAsType(view, R.id.txtExit, "field 'txtExit'", TextView.class);
        profileFragment.txtInitialName = (TextView) Utils.findRequiredViewAsType(view, R.id.txtInitialName, "field 'txtInitialName'", TextView.class);
        profileFragment.txtUsername = (TextView) Utils.findRequiredViewAsType(view, R.id.txtUsername, "field 'txtUsername'", TextView.class);
        profileFragment.txtDescription = (TextView) Utils.findRequiredViewAsType(view, R.id.txtDescription, "field 'txtDescription'", TextView.class);
        profileFragment.btnUpdate = (Button) Utils.findRequiredViewAsType(view, R.id.btnUpdate, "field 'btnUpdate'", Button.class);
    }

    @Override // butterknife.Unbinder
    public void unbind() {
        ProfileFragment profileFragment = this.target;
        if (profileFragment == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.target = null;
        profileFragment.shimmerProfile = null;
        profileFragment.imgProfile = null;
        profileFragment.txtExit = null;
        profileFragment.txtInitialName = null;
        profileFragment.txtUsername = null;
        profileFragment.txtDescription = null;
        profileFragment.btnUpdate = null;
    }
}
