package id.co.kredibel.view.rekening;

import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import butterknife.internal.Utils;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.google.android.material.tabs.TabLayout;
import de.hdodenhof.circleimageview.CircleImageView;
import id.co.kredibel.devel.R;
import id.co.kredibel.view.base.BaseActionActivity_ViewBinding;
import id.co.kredibel.view.custom.KViewPager;

/* loaded from: classes2.dex */
public class RekeningActivity_ViewBinding extends BaseActionActivity_ViewBinding {
    private RekeningActivity target;

    public RekeningActivity_ViewBinding(RekeningActivity rekeningActivity) {
        this(rekeningActivity, rekeningActivity.getWindow().getDecorView());
    }

    public RekeningActivity_ViewBinding(RekeningActivity rekeningActivity, View view) {
        super(rekeningActivity, view);
        this.target = rekeningActivity;
        rekeningActivity.tab = (TabLayout) Utils.findRequiredViewAsType(view, R.id.tab, "field 'tab'", TabLayout.class);
        rekeningActivity.indicator = Utils.findRequiredView(view, R.id.indicator, "field 'indicator'");
        rekeningActivity.view_pager = (KViewPager) Utils.findRequiredViewAsType(view, R.id.view_pager, "field 'view_pager'", KViewPager.class);
        rekeningActivity.shimmer_view_container = (ShimmerFrameLayout) Utils.findRequiredViewAsType(view, R.id.shimmer_view_container, "field 'shimmer_view_container'", ShimmerFrameLayout.class);
        rekeningActivity.txtNUmber = (TextView) Utils.findRequiredViewAsType(view, R.id.txtNUmber, "field 'txtNUmber'", TextView.class);
        rekeningActivity.txtName = (TextView) Utils.findRequiredViewAsType(view, R.id.txtName, "field 'txtName'", TextView.class);
        rekeningActivity.txtbankName = (TextView) Utils.findRequiredViewAsType(view, R.id.txtbankName, "field 'txtbankName'", TextView.class);
        rekeningActivity.imgAvatar = (CircleImageView) Utils.findRequiredViewAsType(view, R.id.imgAvatar, "field 'imgAvatar'", CircleImageView.class);
        rekeningActivity.txtverified = (TextView) Utils.findRequiredViewAsType(view, R.id.txtverified, "field 'txtverified'", TextView.class);
        rekeningActivity.btnReport = (Button) Utils.findRequiredViewAsType(view, R.id.btnReport, "field 'btnReport'", Button.class);
        rekeningActivity.btnReview = (Button) Utils.findRequiredViewAsType(view, R.id.btnReview, "field 'btnReview'", Button.class);
    }

    @Override // id.co.kredibel.view.base.BaseActionActivity_ViewBinding, butterknife.Unbinder
    public void unbind() {
        RekeningActivity rekeningActivity = this.target;
        if (rekeningActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.target = null;
        rekeningActivity.tab = null;
        rekeningActivity.indicator = null;
        rekeningActivity.view_pager = null;
        rekeningActivity.shimmer_view_container = null;
        rekeningActivity.txtNUmber = null;
        rekeningActivity.txtName = null;
        rekeningActivity.txtbankName = null;
        rekeningActivity.imgAvatar = null;
        rekeningActivity.txtverified = null;
        rekeningActivity.btnReport = null;
        rekeningActivity.btnReview = null;
        super.unbind();
    }
}
