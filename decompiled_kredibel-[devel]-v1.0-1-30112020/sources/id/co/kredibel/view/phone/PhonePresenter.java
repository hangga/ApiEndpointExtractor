package id.co.kredibel.view.phone;

import android.content.Context;
import id.co.kredibel.devel.R;
import id.co.kredibel.model.data.remote.ApiInterface;
import id.co.kredibel.model.data.remote.RetrofitClient;
import id.co.kredibel.model.data.remote.response.phone.CheckNumberResponse;
import id.co.kredibel.utils.NetworkUtils;
import id.co.kredibel.view.base.BasePresenter;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;

/* loaded from: classes2.dex */
public class PhonePresenter implements BasePresenter<PhoneView> {
    private ApiInterface apiInterface;
    private PhoneView phoneView;

    public PhonePresenter(PhoneView phoneView) {
        this.phoneView = phoneView;
        if (this.apiInterface == null) {
            this.apiInterface = (ApiInterface) RetrofitClient.getRetrofit().create(ApiInterface.class);
        }
    }

    public void cekPhone(Context context, String str, String str2) {
        this.phoneView.onProgress(true);
        if (!NetworkUtils.isConnectedFast(context) && context != null) {
            this.phoneView.onProgress(false);
            this.phoneView.onError(context.getString(R.string.error_connection));
        } else {
            this.apiInterface.checkPhone(str, str2).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<CheckNumberResponse>() { // from class: id.co.kredibel.view.phone.PhonePresenter.1
                @Override // io.reactivex.SingleObserver
                public void onSubscribe(Disposable disposable) {
                }

                @Override // io.reactivex.SingleObserver
                public void onSuccess(CheckNumberResponse checkNumberResponse) {
                    PhonePresenter.this.phoneView.onGetData(checkNumberResponse);
                    PhonePresenter.this.phoneView.onProgress(false);
                }

                @Override // io.reactivex.SingleObserver
                public void onError(Throwable th) {
                    PhonePresenter.this.phoneView.onProgress(false);
                    PhonePresenter.this.phoneView.onError(th.getMessage());
                }
            });
        }
    }

    @Override // id.co.kredibel.view.base.BasePresenter
    public void onAttach(PhoneView phoneView) {
        this.phoneView = phoneView;
    }

    @Override // id.co.kredibel.view.base.BasePresenter
    public void onDetach() {
        this.phoneView = null;
    }
}
