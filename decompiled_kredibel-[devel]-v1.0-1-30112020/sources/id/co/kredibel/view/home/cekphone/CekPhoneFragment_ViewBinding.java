package id.co.kredibel.view.home.cekphone;

import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import id.co.kredibel.devel.R;

/* loaded from: classes2.dex */
public class CekPhoneFragment_ViewBinding implements Unbinder {
    private CekPhoneFragment target;

    public CekPhoneFragment_ViewBinding(CekPhoneFragment cekPhoneFragment, View view) {
        this.target = cekPhoneFragment;
        cekPhoneFragment.edtSearch = (EditText) Utils.findRequiredViewAsType(view, R.id.edtSearch, "field 'edtSearch'", EditText.class);
        cekPhoneFragment.imgIcSearch = (ImageView) Utils.findRequiredViewAsType(view, R.id.imgIcSearch, "field 'imgIcSearch'", ImageView.class);
        cekPhoneFragment.txtDummyNumber = (TextView) Utils.findRequiredViewAsType(view, R.id.txtDummyNumber, "field 'txtDummyNumber'", TextView.class);
        cekPhoneFragment.imgDefault = (ImageView) Utils.findRequiredViewAsType(view, R.id.imgDefault, "field 'imgDefault'", ImageView.class);
        cekPhoneFragment.relEmpty = (RelativeLayout) Utils.findRequiredViewAsType(view, R.id.relEmpty, "field 'relEmpty'", RelativeLayout.class);
        cekPhoneFragment.txtEmptyTitle = (TextView) Utils.findRequiredViewAsType(view, R.id.txtEmptyTitle, "field 'txtEmptyTitle'", TextView.class);
        cekPhoneFragment.rvHistoryPhone = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rvHistoryPhone, "field 'rvHistoryPhone'", RecyclerView.class);
    }

    @Override // butterknife.Unbinder
    public void unbind() {
        CekPhoneFragment cekPhoneFragment = this.target;
        if (cekPhoneFragment == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.target = null;
        cekPhoneFragment.edtSearch = null;
        cekPhoneFragment.imgIcSearch = null;
        cekPhoneFragment.txtDummyNumber = null;
        cekPhoneFragment.imgDefault = null;
        cekPhoneFragment.relEmpty = null;
        cekPhoneFragment.txtEmptyTitle = null;
        cekPhoneFragment.rvHistoryPhone = null;
    }
}
