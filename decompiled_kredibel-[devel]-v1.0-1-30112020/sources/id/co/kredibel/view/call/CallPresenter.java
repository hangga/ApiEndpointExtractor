package id.co.kredibel.view.call;

import android.content.Context;
import com.wickerlabs.logmanager.LogObject;
import com.wickerlabs.logmanager.LogsManager;
import id.co.kredibel.view.base.BasePresenter;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class CallPresenter implements BasePresenter<CallView> {
    private CallView callView;
    private List<LogObject> logObjectList;

    public void getCallLogs(Context context) {
        this.callView.onProgress(true);
        Observable.fromArray(new LogsManager(context).getLogs(LogsManager.ALL_CALLS)).subscribeOn(Schedulers.newThread()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: id.co.kredibel.view.call.-$$Lambda$CallPresenter$qRR539FgF819BM9psAmEPsl4iUQ
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) throws Exception {
                this.f$0.lambda$getCallLogs$0$CallPresenter((List) obj);
            }
        });
    }

    public /* synthetic */ void lambda$getCallLogs$0$CallPresenter(List list) throws Exception {
        this.logObjectList = list;
        this.callView.onGetData(list);
        this.callView.onProgress(false);
    }

    void searchCall(final String str) {
        this.callView.onProgress(true);
        Observable.fromArray(this.logObjectList).subscribeOn(Schedulers.newThread()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: id.co.kredibel.view.call.-$$Lambda$CallPresenter$eAeGJgri6brI2MrWlYrwUaMDpXQ
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) throws Exception {
                this.f$0.lambda$searchCall$1$CallPresenter(str, (List) obj);
            }
        });
    }

    public /* synthetic */ void lambda$searchCall$1$CallPresenter(String str, List list) throws Exception {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.logObjectList.size(); i++) {
            if (this.logObjectList.get(i).getContactName().toLowerCase().contains(str.toLowerCase())) {
                arrayList.add(this.logObjectList.get(i));
            }
        }
        this.callView.onGetData(arrayList);
        this.callView.onProgress(false);
        if (arrayList.size() == 0) {
            this.callView.onEmpty();
        }
    }

    @Override // id.co.kredibel.view.base.BasePresenter
    public void onAttach(CallView callView) {
        this.callView = callView;
    }

    @Override // id.co.kredibel.view.base.BasePresenter
    public void onDetach() {
        this.callView = null;
    }
}
