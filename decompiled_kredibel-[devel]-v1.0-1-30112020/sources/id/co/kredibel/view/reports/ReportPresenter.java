package id.co.kredibel.view.reports;

import id.co.kredibel.model.data.remote.ApiInterface;
import id.co.kredibel.model.data.remote.RetrofitClient;
import id.co.kredibel.model.data.remote.body.ReportBody;
import id.co.kredibel.model.data.remote.response.SimpleResponse;
import id.co.kredibel.view.base.BasePresenter;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;

/* loaded from: classes2.dex */
public class ReportPresenter implements BasePresenter<ReportView> {
    private ApiInterface apiInterface;
    private ReportView reportView;

    public ReportPresenter(ReportView reportView) {
        this.reportView = reportView;
        if (this.apiInterface == null) {
            this.apiInterface = (ApiInterface) RetrofitClient.getRetrofit().create(ApiInterface.class);
        }
    }

    public void postReportPhone(String str, ReportBody reportBody) {
        this.reportView.onProgress(true);
        this.apiInterface.postReportPhone(str, reportBody).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<SimpleResponse>() { // from class: id.co.kredibel.view.reports.ReportPresenter.1
            @Override // io.reactivex.Observer
            public void onSubscribe(Disposable disposable) {
            }

            @Override // io.reactivex.Observer
            public void onNext(SimpleResponse simpleResponse) {
                ReportPresenter.this.reportView.onProgress(false);
                ReportPresenter.this.reportView.onReportSent(simpleResponse.getMessage());
            }

            @Override // io.reactivex.Observer
            public void onError(Throwable th) {
                ReportPresenter.this.reportView.onProgress(false);
                ReportPresenter.this.reportView.onError(th.getMessage());
            }

            @Override // io.reactivex.Observer
            public void onComplete() {
                ReportPresenter.this.reportView.onProgress(false);
            }
        });
    }

    public void postReportBank(String str, ReportBody reportBody) {
        this.reportView.onProgress(true);
        this.apiInterface.postReportBank(str, reportBody).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<SimpleResponse>() { // from class: id.co.kredibel.view.reports.ReportPresenter.2
            @Override // io.reactivex.Observer
            public void onSubscribe(Disposable disposable) {
            }

            @Override // io.reactivex.Observer
            public void onNext(SimpleResponse simpleResponse) {
                ReportPresenter.this.reportView.onProgress(false);
                ReportPresenter.this.reportView.onReportSent(simpleResponse.getMessage());
            }

            @Override // io.reactivex.Observer
            public void onError(Throwable th) {
                ReportPresenter.this.reportView.onProgress(false);
                ReportPresenter.this.reportView.onError(th.getMessage());
            }

            @Override // io.reactivex.Observer
            public void onComplete() {
                ReportPresenter.this.reportView.onProgress(false);
            }
        });
    }

    @Override // id.co.kredibel.view.base.BasePresenter
    public void onAttach(ReportView reportView) {
        this.reportView = reportView;
    }

    @Override // id.co.kredibel.view.base.BasePresenter
    public void onDetach() {
        this.reportView = null;
    }
}
