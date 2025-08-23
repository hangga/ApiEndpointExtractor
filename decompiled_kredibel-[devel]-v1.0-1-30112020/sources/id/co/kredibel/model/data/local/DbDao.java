package id.co.kredibel.model.data.local;

import java.util.List;

/* loaded from: classes2.dex */
public interface DbDao {
    void deleteBankHistory();

    void deletePhoneHistory();

    void deleteUser();

    List<EntityBankHistory> getBankHistory();

    List<EntityBankHistory> getBankHistoryByNorek(String str);

    List<EntityUser> getExistUser();

    List<EntityPhoneHistory> getPhoneHistory();

    List<EntityPhoneHistory> getPhoneHistoryByNo(String str);

    EntityUser getUser();

    void insert(EntityBankHistory... entityBankHistoryArr);

    void insert(EntityPhoneHistory... entityPhoneHistoryArr);

    void insert(EntityUser... entityUserArr);
}
