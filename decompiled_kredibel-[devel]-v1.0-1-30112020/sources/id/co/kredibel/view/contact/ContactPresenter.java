package id.co.kredibel.view.contact;

import com.github.tamir7.contacts.Contact;
import com.github.tamir7.contacts.Contacts;
import id.co.kredibel.view.base.BasePresenter;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class ContactPresenter implements BasePresenter<ContactView> {
    private ContactView contactView;
    private List<Contact> contacts;

    void searchContact(final String str) {
        this.contactView.onProgress(true);
        Observable.fromArray(this.contacts).subscribeOn(Schedulers.newThread()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: id.co.kredibel.view.contact.-$$Lambda$ContactPresenter$TrjJxBCzV4W2aME5DZSUX_eRwe8
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) throws Exception {
                this.f$0.lambda$searchContact$0$ContactPresenter(str, (List) obj);
            }
        });
    }

    public /* synthetic */ void lambda$searchContact$0$ContactPresenter(String str, List list) throws Exception {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            if (((Contact) list.get(i)).getDisplayName().toLowerCase().contains(str.toLowerCase())) {
                arrayList.add(list.get(i));
            }
        }
        this.contactView.onProgress(false);
        this.contactView.onGetData(arrayList);
        if (arrayList.size() == 0) {
            this.contactView.onEmpty();
        }
    }

    public void getContact() {
        this.contactView.onProgress(true);
        Observable.fromArray(Contacts.getQuery().find()).subscribeOn(Schedulers.newThread()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: id.co.kredibel.view.contact.-$$Lambda$ContactPresenter$MGt_G4da13HK8z4ZFAiaJCCjvco
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) throws Exception {
                this.f$0.lambda$getContact$1$ContactPresenter((List) obj);
            }
        });
    }

    public /* synthetic */ void lambda$getContact$1$ContactPresenter(List list) throws Exception {
        this.contacts = list;
        this.contactView.onGetData(list);
        this.contactView.onProgress(false);
    }

    @Override // id.co.kredibel.view.base.BasePresenter
    public void onAttach(ContactView contactView) {
        this.contactView = contactView;
    }

    @Override // id.co.kredibel.view.base.BasePresenter
    public void onDetach() {
        this.contactView = null;
    }
}
