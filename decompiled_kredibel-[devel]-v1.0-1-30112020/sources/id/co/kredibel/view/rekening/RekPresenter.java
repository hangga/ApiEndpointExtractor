package id.co.kredibel.view.rekening;

import android.content.Context;
import id.co.kredibel.devel.R;
import id.co.kredibel.model.data.remote.ApiInterface;
import id.co.kredibel.model.data.remote.RetrofitClient;
import id.co.kredibel.model.data.remote.response.bank.CheckRekResponse;
import id.co.kredibel.utils.NetworkUtils;
import id.co.kredibel.utils.Utils;
import id.co.kredibel.view.base.BasePresenter;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;

/* loaded from: classes2.dex */
public class RekPresenter implements BasePresenter<RekView> {
    private ApiInterface apiInterface;
    private RekView rekView;

    public RekPresenter(RekView rekView) {
        this.rekView = rekView;
        if (this.apiInterface == null) {
            this.apiInterface = (ApiInterface) RetrofitClient.getRetrofit().create(ApiInterface.class);
        }
    }

    public void checkRekening(Context context, String str, String str2) {
        this.rekView.onProgress(true);
        if (!NetworkUtils.isConnectedFast(context) && context != null) {
            this.rekView.onProgress(false);
            this.rekView.onError(context.getString(R.string.error_connection));
        } else {
            this.apiInterface.checkRek(str, str2).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<CheckRekResponse>() { // from class: id.co.kredibel.view.rekening.RekPresenter.1
                @Override // io.reactivex.SingleObserver
                public void onSubscribe(Disposable disposable) {
                }

                @Override // io.reactivex.SingleObserver
                public void onSuccess(CheckRekResponse checkRekResponse) {
                    try {
                        if (checkRekResponse.getBankData() == null || checkRekResponse.getBankData().size() <= 0) {
                            RekPresenter.this.rekView.onEmpty();
                        } else {
                            RekPresenter.this.rekView.onGetData(checkRekResponse);
                        }
                    } catch (Exception e) {
                        Utils.log("ERRORNYA-DISINI:" + e.getMessage());
                        RekPresenter.this.rekView.onEmpty();
                    }
                    RekPresenter.this.rekView.onProgress(false);
                }

                @Override // io.reactivex.SingleObserver
                public void onError(Throwable th) {
                    RekPresenter.this.rekView.onError(th.getMessage());
                    RekPresenter.this.rekView.onProgress(false);
                }
            });
        }
    }

    @Override // id.co.kredibel.view.base.BasePresenter
    public void onAttach(RekView rekView) {
        this.rekView = rekView;
    }

    @Override // id.co.kredibel.view.base.BasePresenter
    public void onDetach() {
        this.rekView = null;
    }
}
