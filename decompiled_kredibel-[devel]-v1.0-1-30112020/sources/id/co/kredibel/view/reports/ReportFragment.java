package id.co.kredibel.view.reports;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import butterknife.ButterKnife;
import id.co.kredibel.devel.R;
import id.co.kredibel.utils.Prop;
import id.co.kredibel.view.MainActivity;
import id.co.kredibel.view.base.BaseFragment;

/* loaded from: classes2.dex */
public class ReportFragment extends BaseFragment {
    private View.OnClickListener clickReportBank = new View.OnClickListener() { // from class: id.co.kredibel.view.reports.ReportFragment.1
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Intent intent = new Intent(ReportFragment.this.mainActivity, (Class<?>) PostReportActivity.class);
            intent.putExtra("type", Prop.BANK);
            ReportFragment.this.mainActivity.startActivityForResult(intent, Prop.POST_REPORT_REQ);
            ReportFragment.this.mainActivity.openMenu(false);
        }
    };
    private View.OnClickListener clickReportPhone = new View.OnClickListener() { // from class: id.co.kredibel.view.reports.ReportFragment.2
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Intent intent = new Intent(ReportFragment.this.mainActivity, (Class<?>) PostReportActivity.class);
            intent.putExtra("type", Prop.PHONE);
            ReportFragment.this.mainActivity.startActivityForResult(intent, Prop.POST_REPORT_REQ);
            ReportFragment.this.mainActivity.openMenu(false);
        }
    };
    private MainActivity mainActivity;
    private View view;

    public ReportFragment() {
        if (this.mainActivity == null) {
            this.mainActivity = (MainActivity) getActivity();
        }
    }

    public ReportFragment(MainActivity mainActivity) {
        this.mainActivity = mainActivity;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws NoSuchMethodException, SecurityException {
        if (this.view == null) {
            this.view = layoutInflater.inflate(R.layout.fragment_report, viewGroup, false);
            ButterKnife.bind(this, this.view);
            showEmptyPage(this.view, R.mipmap.laporan_art, R.string.report_frame_title, R.string.report_frame_des);
            initAction();
        }
        return this.view;
    }

    private void initAction() {
        if (this.mainActivity == null) {
            this.mainActivity = (MainActivity) getActivity();
        }
        this.mainActivity.getFabBank().setOnClickListener(this.clickReportBank);
        this.mainActivity.getFabPhone().setOnClickListener(this.clickReportPhone);
        this.mainActivity.getTxtFabBank().setOnClickListener(this.clickReportBank);
        this.mainActivity.getTxtFabPhone().setOnClickListener(this.clickReportPhone);
    }
}
