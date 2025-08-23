package id.co.kredibel.view.home.cekrekening;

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
public class CekRekeningFragment_ViewBinding implements Unbinder {
    private CekRekeningFragment target;

    public CekRekeningFragment_ViewBinding(CekRekeningFragment cekRekeningFragment, View view) {
        this.target = cekRekeningFragment;
        cekRekeningFragment.edtSearch = (EditText) Utils.findRequiredViewAsType(view, R.id.edtSearch, "field 'edtSearch'", EditText.class);
        cekRekeningFragment.imgIcSearch = (ImageView) Utils.findRequiredViewAsType(view, R.id.imgIcSearch, "field 'imgIcSearch'", ImageView.class);
        cekRekeningFragment.txtDummyNumber = (TextView) Utils.findRequiredViewAsType(view, R.id.txtDummyNumber, "field 'txtDummyNumber'", TextView.class);
        cekRekeningFragment.relEmpty = (RelativeLayout) Utils.findRequiredViewAsType(view, R.id.relEmpty, "field 'relEmpty'", RelativeLayout.class);
        cekRekeningFragment.rvHistoryBank = (RecyclerView) Utils.findRequiredViewAsType(view, R.id.rvHistoryBank, "field 'rvHistoryBank'", RecyclerView.class);
    }

    @Override // butterknife.Unbinder
    public void unbind() {
        CekRekeningFragment cekRekeningFragment = this.target;
        if (cekRekeningFragment == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.target = null;
        cekRekeningFragment.edtSearch = null;
        cekRekeningFragment.imgIcSearch = null;
        cekRekeningFragment.txtDummyNumber = null;
        cekRekeningFragment.relEmpty = null;
        cekRekeningFragment.rvHistoryBank = null;
    }
}
