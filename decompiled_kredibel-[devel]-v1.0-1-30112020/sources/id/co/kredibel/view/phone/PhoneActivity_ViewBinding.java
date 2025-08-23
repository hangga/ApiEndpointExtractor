package id.co.kredibel.view.phone;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import butterknife.internal.Utils;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.google.android.material.tabs.TabLayout;
import de.hdodenhof.circleimageview.CircleImageView;
import id.co.kredibel.devel.R;
import id.co.kredibel.view.base.BaseActionActivity_ViewBinding;

/* loaded from: classes2.dex */
public class PhoneActivity_ViewBinding extends BaseActionActivity_ViewBinding {
    private PhoneActivity target;

    public PhoneActivity_ViewBinding(PhoneActivity phoneActivity) {
        this(phoneActivity, phoneActivity.getWindow().getDecorView());
    }

    public PhoneActivity_ViewBinding(PhoneActivity phoneActivity, View view) {
        super(phoneActivity, view);
        this.target = phoneActivity;
        phoneActivity.tab = (TabLayout) Utils.findRequiredViewAsType(view, R.id.tab, "field 'tab'", TabLayout.class);
        phoneActivity.indicator = Utils.findRequiredView(view, R.id.indicator, "field 'indicator'");
        phoneActivity.view_pager = (ViewPager) Utils.findRequiredViewAsType(view, R.id.view_pager, "field 'view_pager'", ViewPager.class);
        phoneActivity.shimmer_view_container = (ShimmerFrameLayout) Utils.findRequiredViewAsType(view, R.id.shimmer_view_container, "field 'shimmer_view_container'", ShimmerFrameLayout.class);
        phoneActivity.txtNUmber = (TextView) Utils.findRequiredViewAsType(view, R.id.txtNUmber, "field 'txtNUmber'", TextView.class);
        phoneActivity.txtInitial = (TextView) Utils.findRequiredViewAsType(view, R.id.txtInitial, "field 'txtInitial'", TextView.class);
        phoneActivity.txtName = (TextView) Utils.findRequiredViewAsType(view, R.id.txtName, "field 'txtName'", TextView.class);
        phoneActivity.txtverified = (TextView) Utils.findRequiredViewAsType(view, R.id.txtverified, "field 'txtverified'", TextView.class);
        phoneActivity.btnCall = (ImageView) Utils.findRequiredViewAsType(view, R.id.btnCall, "field 'btnCall'", ImageView.class);
        phoneActivity.btnReport = (Button) Utils.findRequiredViewAsType(view, R.id.btnReport, "field 'btnReport'", Button.class);
        phoneActivity.btnReview = (Button) Utils.findRequiredViewAsType(view, R.id.btnReview, "field 'btnReview'", Button.class);
        phoneActivity.imgPhoneAvatar = (CircleImageView) Utils.findRequiredViewAsType(view, R.id.imgPhoneAvatar, "field 'imgPhoneAvatar'", CircleImageView.class);
    }

    @Override // id.co.kredibel.view.base.BaseActionActivity_ViewBinding, butterknife.Unbinder
    public void unbind() {
        PhoneActivity phoneActivity = this.target;
        if (phoneActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.target = null;
        phoneActivity.tab = null;
        phoneActivity.indicator = null;
        phoneActivity.view_pager = null;
        phoneActivity.shimmer_view_container = null;
        phoneActivity.txtNUmber = null;
        phoneActivity.txtInitial = null;
        phoneActivity.txtName = null;
        phoneActivity.txtverified = null;
        phoneActivity.btnCall = null;
        phoneActivity.btnReport = null;
        phoneActivity.btnReview = null;
        phoneActivity.imgPhoneAvatar = null;
        super.unbind();
    }
}
