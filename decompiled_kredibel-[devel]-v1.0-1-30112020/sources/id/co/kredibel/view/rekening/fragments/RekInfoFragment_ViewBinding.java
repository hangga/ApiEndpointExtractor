package id.co.kredibel.view.rekening.fragments;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import id.co.kredibel.devel.R;

/* loaded from: classes2.dex */
public class RekInfoFragment_ViewBinding implements Unbinder {
    private RekInfoFragment target;

    public RekInfoFragment_ViewBinding(RekInfoFragment rekInfoFragment, View view) {
        this.target = rekInfoFragment;
        rekInfoFragment.txtRating = (TextView) Utils.findRequiredViewAsType(view, R.id.txtRating, "field 'txtRating'", TextView.class);
        rekInfoFragment.txtScore = (TextView) Utils.findRequiredViewAsType(view, R.id.txtScore, "field 'txtScore'", TextView.class);
        rekInfoFragment.txtReport = (TextView) Utils.findRequiredViewAsType(view, R.id.txtReport, "field 'txtReport'", TextView.class);
        rekInfoFragment.reviewContainer = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.reviewContainer, "field 'reviewContainer'", LinearLayout.class);
        rekInfoFragment.relLoadmore = (RelativeLayout) Utils.findRequiredViewAsType(view, R.id.relLoadmore, "field 'relLoadmore'", RelativeLayout.class);
    }

    @Override // butterknife.Unbinder
    public void unbind() {
        RekInfoFragment rekInfoFragment = this.target;
        if (rekInfoFragment == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.target = null;
        rekInfoFragment.txtRating = null;
        rekInfoFragment.txtScore = null;
        rekInfoFragment.txtReport = null;
        rekInfoFragment.reviewContainer = null;
        rekInfoFragment.relLoadmore = null;
    }
}
