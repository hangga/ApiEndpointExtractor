package id.co.kredibel.view.base;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import id.co.kredibel.devel.R;

/* loaded from: classes2.dex */
public class BaseFragment extends Fragment {
    public void showEmptyPage(View view, int i, int i2, int i3) {
        view.findViewById(R.id.relEmpty).setVisibility(0);
        ((ImageView) view.findViewById(R.id.imgDefault)).setImageResource(i);
        ((TextView) view.findViewById(R.id.txtEmptyTitle)).setText(i2);
        ((TextView) view.findViewById(R.id.txtEmptyDes)).setText(i3);
    }

    public void showNeedPermissionPage(View view, int i, int i2, int i3, View.OnClickListener onClickListener) {
        view.findViewById(R.id.relEmpty).setVisibility(0);
        view.findViewById(R.id.btnGrantAccess).setVisibility(0);
        view.findViewById(R.id.btnGrantAccess).setOnClickListener(onClickListener);
        ((ImageView) view.findViewById(R.id.imgDefault)).setImageResource(i);
        ((TextView) view.findViewById(R.id.txtEmptyTitle)).setText(i2);
        ((TextView) view.findViewById(R.id.txtEmptyDes)).setText(i3);
    }
}
