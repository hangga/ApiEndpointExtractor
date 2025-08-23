package id.co.kredibel.model.services;

import id.co.kredibel.KredibelApp;
import id.co.kredibel.model.data.local.EntityUser;
import id.co.kredibel.model.parcels.User;

/* loaded from: classes2.dex */
public class Session {

    public interface OnGetUser {
        void onFailed(String str);

        void onGetUser(User user);
    }

    public static void updateUser(User user) {
        KredibelApp.db.daoUser().deleteUser();
        EntityUser entityUser = new EntityUser();
        entityUser.setUid(user.getUid());
        entityUser.setDisplayname(user.getDisplayname());
        entityUser.setDescription(user.getDescription());
        entityUser.setEmail(user.getEmail());
        entityUser.setPhone(user.getPhone());
        entityUser.setPhotourl(user.getPhotourl());
        entityUser.setToken(user.getToken());
        KredibelApp.db.daoUser().insert(entityUser);
    }

    public static void getUser(OnGetUser onGetUser) {
        try {
            onGetUser.onGetUser(KredibelApp.db.daoUser().getUser().toParcel());
        } catch (Exception unused) {
            onGetUser.onGetUser(null);
        }
    }

    public static User getUser() {
        if (KredibelApp.db.daoUser().getUser() == null) {
            return null;
        }
        return KredibelApp.db.daoUser().getUser().toParcel();
    }

    public static void removeUser() {
        KredibelApp.db.daoUser().deleteUser();
    }
}
