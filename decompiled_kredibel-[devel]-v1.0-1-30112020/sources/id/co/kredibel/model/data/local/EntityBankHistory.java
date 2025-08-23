package id.co.kredibel.model.data.local;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes2.dex */
public class EntityBankHistory implements Parcelable {
    public static final Parcelable.Creator<EntityBankHistory> CREATOR = new Parcelable.Creator<EntityBankHistory>() { // from class: id.co.kredibel.model.data.local.EntityBankHistory.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public EntityBankHistory createFromParcel(Parcel parcel) {
            return new EntityBankHistory(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public EntityBankHistory[] newArray(int i) {
            return new EntityBankHistory[i];
        }
    };
    private String bankAccount;

    /* renamed from: id, reason: collision with root package name */
    private int f12id;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getId() {
        return this.f12id;
    }

    public void setId(int i) {
        this.f12id = i;
    }

    public String getBankAccount() {
        return this.bankAccount;
    }

    public void setBankAccount(String str) {
        this.bankAccount = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f12id);
        parcel.writeString(this.bankAccount);
    }

    public EntityBankHistory() {
    }

    protected EntityBankHistory(Parcel parcel) {
        this.f12id = parcel.readInt();
        this.bankAccount = parcel.readString();
    }
}
