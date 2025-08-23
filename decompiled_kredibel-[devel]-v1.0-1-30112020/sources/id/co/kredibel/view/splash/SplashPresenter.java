package id.co.kredibel.view.splash;

import android.content.Context;
import id.co.kredibel.devel.R;
import id.co.kredibel.model.data.remote.ApiInterface;
import id.co.kredibel.model.data.remote.RetrofitClient;
import id.co.kredibel.model.data.remote.response.SimpleResponse;
import id.co.kredibel.model.parcels.User;
import id.co.kredibel.model.services.Session;
import id.co.kredibel.utils.NetworkUtils;
import id.co.kredibel.view.base.BasePresenter;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Objects;

/* loaded from: classes2.dex */
public class SplashPresenter implements BasePresenter<SplashView> {
    private ApiInterface apiInterface;
    private SplashView splashView;

    SplashPresenter(SplashView splashView) {
        this.splashView = splashView;
        if (this.apiInterface == null) {
            this.apiInterface = (ApiInterface) RetrofitClient.getRetrofit().create(ApiInterface.class);
        }
    }

    void checkValid(Context context) {
        this.splashView.onProgress(true);
        if (!NetworkUtils.isConnectedFast(context)) {
            this.splashView.onProgress(false);
            this.splashView.onError(context.getString(R.string.error_connection));
        } else {
            this.apiInterface.checkSpamMe(((User) Objects.requireNonNull(Session.getUser())).getToken(), Session.getUser().getPhone()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<SimpleResponse>() { // from class: id.co.kredibel.view.splash.SplashPresenter.1
                @Override // io.reactivex.SingleObserver
                public void onSubscribe(Disposable disposable) {
                }

                @Override // io.reactivex.SingleObserver
                public void onSuccess(SimpleResponse simpleResponse) {
                    SplashPresenter.this.splashView.onProgress(false);
                    SplashPresenter.this.splashView.onTokenValid(true);
                }

                @Override // io.reactivex.SingleObserver
                public void onError(Throwable th) {
                    SplashPresenter.this.splashView.onProgress(false);
                    if (((String) Objects.requireNonNull(th.getMessage())).toLowerCase().contains("Token Invalid".toLowerCase())) {
                        SplashPresenter.this.splashView.onTokenValid(false);
                    } else {
                        SplashPresenter.this.splashView.onTokenValid(true);
                    }
                }
            });
        }
    }

    @Override // id.co.kredibel.view.base.BasePresenter
    public void onAttach(SplashView splashView) {
        this.splashView = splashView;
    }

    @Override // id.co.kredibel.view.base.BasePresenter
    public void onDetach() {
        this.splashView = null;
    }
}
