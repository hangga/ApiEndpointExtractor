package id.co.kredibel.view.home;

import id.co.kredibel.model.data.local.EntityBankHistory;
import id.co.kredibel.model.data.local.EntityPhoneHistory;
import id.co.kredibel.view.base.BaseView;
import java.util.List;

/* loaded from: classes2.dex */
public interface HomeView extends BaseView {
    void onAddBankHistory(EntityBankHistory entityBankHistory);

    void onAddPhoneHistory(EntityPhoneHistory entityPhoneHistory);

    void onGetBankHistory(List<EntityBankHistory> list);

    void onGetPhoneHistory(List<EntityPhoneHistory> list);
}
