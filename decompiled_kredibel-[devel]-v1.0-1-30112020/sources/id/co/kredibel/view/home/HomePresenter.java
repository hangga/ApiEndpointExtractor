package id.co.kredibel.view.home;

import id.co.kredibel.KredibelApp;
import id.co.kredibel.model.data.local.EntityBankHistory;
import id.co.kredibel.model.data.local.EntityPhoneHistory;
import id.co.kredibel.model.data.remote.ApiInterface;
import id.co.kredibel.model.data.remote.RetrofitClient;
import id.co.kredibel.view.base.BasePresenter;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.List;

/* loaded from: classes2.dex */
public class HomePresenter implements BasePresenter<HomeView> {
    public static int BANK = 0;
    public static int PHONE = 1;
    private ApiInterface apiInterface;
    private HomeView homeView;

    public HomePresenter() {
        if (this.apiInterface == null) {
            this.apiInterface = (ApiInterface) RetrofitClient.getRetrofit().create(ApiInterface.class);
        }
    }

    public void checkHistory(int i) {
        if (i == BANK) {
            Observable.fromArray(KredibelApp.db.daoUser().getBankHistory()).subscribeOn(Schedulers.newThread()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: id.co.kredibel.view.home.-$$Lambda$HomePresenter$BiorZmBxjUWrcNBSQEETAi-JJ2Y
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) throws Exception {
                    this.f$0.lambda$checkHistory$0$HomePresenter((List) obj);
                }
            });
        } else if (i == PHONE) {
            Observable.fromArray(KredibelApp.db.daoUser().getPhoneHistory()).subscribeOn(Schedulers.newThread()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: id.co.kredibel.view.home.-$$Lambda$HomePresenter$9C0EQi1ECncgCclaZ7s6oIrPOT4
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) throws Exception {
                    this.f$0.lambda$checkHistory$1$HomePresenter((List) obj);
                }
            });
        }
    }

    public /* synthetic */ void lambda$checkHistory$0$HomePresenter(List list) throws Exception {
        this.homeView.onGetBankHistory(list);
    }

    public /* synthetic */ void lambda$checkHistory$1$HomePresenter(List list) throws Exception {
        this.homeView.onGetPhoneHistory(list);
    }

    public void addHistory(int i, String str) {
        if (i == BANK) {
            if (KredibelApp.db.daoUser().getBankHistoryByNorek(str).size() == 0) {
                EntityBankHistory entityBankHistory = new EntityBankHistory();
                entityBankHistory.setBankAccount(str);
                KredibelApp.db.daoUser().insert(entityBankHistory);
                this.homeView.onAddBankHistory(entityBankHistory);
                return;
            }
            return;
        }
        if (i == PHONE && KredibelApp.db.daoUser().getPhoneHistoryByNo(str).size() == 0) {
            EntityPhoneHistory entityPhoneHistory = new EntityPhoneHistory();
            entityPhoneHistory.setPhoneNumber(str);
            KredibelApp.db.daoUser().insert(entityPhoneHistory);
            this.homeView.onAddPhoneHistory(entityPhoneHistory);
        }
    }

    @Override // id.co.kredibel.view.base.BasePresenter
    public void onAttach(HomeView homeView) {
        this.homeView = homeView;
    }

    @Override // id.co.kredibel.view.base.BasePresenter
    public void onDetach() {
        this.homeView = null;
    }
}
