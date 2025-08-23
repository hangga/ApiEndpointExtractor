package id.co.kredibel.model.data.local;

import android.database.Cursor;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public final class DbDao_Impl implements DbDao {
    private final RoomDatabase __db;
    private final EntityInsertionAdapter<EntityBankHistory> __insertionAdapterOfEntityBankHistory;
    private final EntityInsertionAdapter<EntityPhoneHistory> __insertionAdapterOfEntityPhoneHistory;
    private final EntityInsertionAdapter<EntityUser> __insertionAdapterOfEntityUser;
    private final SharedSQLiteStatement __preparedStmtOfDeleteBankHistory;
    private final SharedSQLiteStatement __preparedStmtOfDeletePhoneHistory;
    private final SharedSQLiteStatement __preparedStmtOfDeleteUser;

    public DbDao_Impl(RoomDatabase roomDatabase) {
        this.__db = roomDatabase;
        this.__insertionAdapterOfEntityUser = new EntityInsertionAdapter<EntityUser>(roomDatabase) { // from class: id.co.kredibel.model.data.local.DbDao_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "INSERT OR ABORT INTO `EntityUser` (`id`,`uid`,`token`,`email`,`photourl`,`phone`,`displayname`,`description`) VALUES (nullif(?, 0),?,?,?,?,?,?,?)";
            }

            @Override // androidx.room.EntityInsertionAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, EntityUser entityUser) {
                supportSQLiteStatement.bindLong(1, entityUser.getId());
                if (entityUser.getUid() == null) {
                    supportSQLiteStatement.bindNull(2);
                } else {
                    supportSQLiteStatement.bindString(2, entityUser.getUid());
                }
                if (entityUser.getToken() == null) {
                    supportSQLiteStatement.bindNull(3);
                } else {
                    supportSQLiteStatement.bindString(3, entityUser.getToken());
                }
                if (entityUser.getEmail() == null) {
                    supportSQLiteStatement.bindNull(4);
                } else {
                    supportSQLiteStatement.bindString(4, entityUser.getEmail());
                }
                if (entityUser.getPhotourl() == null) {
                    supportSQLiteStatement.bindNull(5);
                } else {
                    supportSQLiteStatement.bindString(5, entityUser.getPhotourl());
                }
                if (entityUser.getPhone() == null) {
                    supportSQLiteStatement.bindNull(6);
                } else {
                    supportSQLiteStatement.bindString(6, entityUser.getPhone());
                }
                if (entityUser.getDisplayname() == null) {
                    supportSQLiteStatement.bindNull(7);
                } else {
                    supportSQLiteStatement.bindString(7, entityUser.getDisplayname());
                }
                if (entityUser.getDescription() == null) {
                    supportSQLiteStatement.bindNull(8);
                } else {
                    supportSQLiteStatement.bindString(8, entityUser.getDescription());
                }
            }
        };
        this.__insertionAdapterOfEntityBankHistory = new EntityInsertionAdapter<EntityBankHistory>(roomDatabase) { // from class: id.co.kredibel.model.data.local.DbDao_Impl.2
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "INSERT OR ABORT INTO `EntityBankHistory` (`id`,`bankaccount`) VALUES (nullif(?, 0),?)";
            }

            @Override // androidx.room.EntityInsertionAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, EntityBankHistory entityBankHistory) {
                supportSQLiteStatement.bindLong(1, entityBankHistory.getId());
                if (entityBankHistory.getBankAccount() == null) {
                    supportSQLiteStatement.bindNull(2);
                } else {
                    supportSQLiteStatement.bindString(2, entityBankHistory.getBankAccount());
                }
            }
        };
        this.__insertionAdapterOfEntityPhoneHistory = new EntityInsertionAdapter<EntityPhoneHistory>(roomDatabase) { // from class: id.co.kredibel.model.data.local.DbDao_Impl.3
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "INSERT OR ABORT INTO `EntityPhoneHistory` (`id`,`phonenumber`) VALUES (nullif(?, 0),?)";
            }

            @Override // androidx.room.EntityInsertionAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, EntityPhoneHistory entityPhoneHistory) {
                supportSQLiteStatement.bindLong(1, entityPhoneHistory.getId());
                if (entityPhoneHistory.getPhoneNumber() == null) {
                    supportSQLiteStatement.bindNull(2);
                } else {
                    supportSQLiteStatement.bindString(2, entityPhoneHistory.getPhoneNumber());
                }
            }
        };
        this.__preparedStmtOfDeleteUser = new SharedSQLiteStatement(roomDatabase) { // from class: id.co.kredibel.model.data.local.DbDao_Impl.4
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM entityuser";
            }
        };
        this.__preparedStmtOfDeleteBankHistory = new SharedSQLiteStatement(roomDatabase) { // from class: id.co.kredibel.model.data.local.DbDao_Impl.5
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "delete from entitybankhistory";
            }
        };
        this.__preparedStmtOfDeletePhoneHistory = new SharedSQLiteStatement(roomDatabase) { // from class: id.co.kredibel.model.data.local.DbDao_Impl.6
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "delete from entityphonehistory";
            }
        };
    }

    @Override // id.co.kredibel.model.data.local.DbDao
    public void insert(EntityUser... entityUserArr) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfEntityUser.insert(entityUserArr);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // id.co.kredibel.model.data.local.DbDao
    public void insert(EntityBankHistory... entityBankHistoryArr) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfEntityBankHistory.insert(entityBankHistoryArr);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // id.co.kredibel.model.data.local.DbDao
    public void insert(EntityPhoneHistory... entityPhoneHistoryArr) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfEntityPhoneHistory.insert(entityPhoneHistoryArr);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // id.co.kredibel.model.data.local.DbDao
    public void deleteUser() {
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.__preparedStmtOfDeleteUser.acquire();
        this.__db.beginTransaction();
        try {
            supportSQLiteStatementAcquire.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
            this.__preparedStmtOfDeleteUser.release(supportSQLiteStatementAcquire);
        }
    }

    @Override // id.co.kredibel.model.data.local.DbDao
    public void deleteBankHistory() {
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.__preparedStmtOfDeleteBankHistory.acquire();
        this.__db.beginTransaction();
        try {
            supportSQLiteStatementAcquire.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
            this.__preparedStmtOfDeleteBankHistory.release(supportSQLiteStatementAcquire);
        }
    }

    @Override // id.co.kredibel.model.data.local.DbDao
    public void deletePhoneHistory() {
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.__preparedStmtOfDeletePhoneHistory.acquire();
        this.__db.beginTransaction();
        try {
            supportSQLiteStatementAcquire.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
            this.__preparedStmtOfDeletePhoneHistory.release(supportSQLiteStatementAcquire);
        }
    }

    @Override // id.co.kredibel.model.data.local.DbDao
    public List<EntityUser> getExistUser() {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("select * from entityuser", 0);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "uid");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "token");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "email");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "photourl");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "phone");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "displayname");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "description");
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                EntityUser entityUser = new EntityUser();
                entityUser.setId(cursorQuery.getInt(columnIndexOrThrow));
                entityUser.setUid(cursorQuery.getString(columnIndexOrThrow2));
                entityUser.setToken(cursorQuery.getString(columnIndexOrThrow3));
                entityUser.setEmail(cursorQuery.getString(columnIndexOrThrow4));
                entityUser.setPhotourl(cursorQuery.getString(columnIndexOrThrow5));
                entityUser.setPhone(cursorQuery.getString(columnIndexOrThrow6));
                entityUser.setDisplayname(cursorQuery.getString(columnIndexOrThrow7));
                entityUser.setDescription(cursorQuery.getString(columnIndexOrThrow8));
                arrayList.add(entityUser);
            }
            return arrayList;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // id.co.kredibel.model.data.local.DbDao
    public EntityUser getUser() {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("select * from entityuser ORDER BY id DESC LIMIT 1", 0);
        this.__db.assertNotSuspendingTransaction();
        EntityUser entityUser = null;
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "uid");
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "token");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "email");
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "photourl");
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "phone");
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "displayname");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "description");
            if (cursorQuery.moveToFirst()) {
                entityUser = new EntityUser();
                entityUser.setId(cursorQuery.getInt(columnIndexOrThrow));
                entityUser.setUid(cursorQuery.getString(columnIndexOrThrow2));
                entityUser.setToken(cursorQuery.getString(columnIndexOrThrow3));
                entityUser.setEmail(cursorQuery.getString(columnIndexOrThrow4));
                entityUser.setPhotourl(cursorQuery.getString(columnIndexOrThrow5));
                entityUser.setPhone(cursorQuery.getString(columnIndexOrThrow6));
                entityUser.setDisplayname(cursorQuery.getString(columnIndexOrThrow7));
                entityUser.setDescription(cursorQuery.getString(columnIndexOrThrow8));
            }
            return entityUser;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // id.co.kredibel.model.data.local.DbDao
    public List<EntityBankHistory> getBankHistory() {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("select * from entitybankhistory order by id desc", 0);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "bankaccount");
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                EntityBankHistory entityBankHistory = new EntityBankHistory();
                entityBankHistory.setId(cursorQuery.getInt(columnIndexOrThrow));
                entityBankHistory.setBankAccount(cursorQuery.getString(columnIndexOrThrow2));
                arrayList.add(entityBankHistory);
            }
            return arrayList;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // id.co.kredibel.model.data.local.DbDao
    public List<EntityBankHistory> getBankHistoryByNorek(String str) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("select * from entitybankhistory where bankaccount =? order by id desc", 1);
        if (str == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, str);
        }
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "bankaccount");
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                EntityBankHistory entityBankHistory = new EntityBankHistory();
                entityBankHistory.setId(cursorQuery.getInt(columnIndexOrThrow));
                entityBankHistory.setBankAccount(cursorQuery.getString(columnIndexOrThrow2));
                arrayList.add(entityBankHistory);
            }
            return arrayList;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // id.co.kredibel.model.data.local.DbDao
    public List<EntityPhoneHistory> getPhoneHistory() {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("select * from entityphonehistory order by id desc", 0);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "phonenumber");
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                EntityPhoneHistory entityPhoneHistory = new EntityPhoneHistory();
                entityPhoneHistory.setId(cursorQuery.getInt(columnIndexOrThrow));
                entityPhoneHistory.setPhoneNumber(cursorQuery.getString(columnIndexOrThrow2));
                arrayList.add(entityPhoneHistory);
            }
            return arrayList;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // id.co.kredibel.model.data.local.DbDao
    public List<EntityPhoneHistory> getPhoneHistoryByNo(String str) {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("select * from entityphonehistory where phonenumber=? order by id desc", 1);
        if (str == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, str);
        }
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "phonenumber");
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                EntityPhoneHistory entityPhoneHistory = new EntityPhoneHistory();
                entityPhoneHistory.setId(cursorQuery.getInt(columnIndexOrThrow));
                entityPhoneHistory.setPhoneNumber(cursorQuery.getString(columnIndexOrThrow2));
                arrayList.add(entityPhoneHistory);
            }
            return arrayList;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }
}
