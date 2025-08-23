package id.co.kredibel.view.reports;

import id.co.kredibel.model.data.remote.response.reportform.ReportForm;
import id.co.kredibel.view.base.BaseView;

/* loaded from: classes2.dex */
public interface ReportView extends BaseView {
    void onGetForm(ReportForm reportForm);

    void onReportSent(String str);
}
