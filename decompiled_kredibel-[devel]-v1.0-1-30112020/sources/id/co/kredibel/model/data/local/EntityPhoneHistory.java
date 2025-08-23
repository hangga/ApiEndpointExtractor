package id.co.kredibel.model.data.local;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes2.dex */
public class EntityPhoneHistory implements Parcelable {
    public static final Parcelable.Creator<EntityPhoneHistory> CREATOR = new Parcelable.Creator<EntityPhoneHistory>() { // from class: id.co.kredibel.model.data.local.EntityPhoneHistory.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public EntityPhoneHistory createFromParcel(Parcel parcel) {
            return new EntityPhoneHistory(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public EntityPhoneHistory[] newArray(int i) {
            return new EntityPhoneHistory[i];
        }
    };

    /* renamed from: id, reason: collision with root package name */
    private int f14id;
    private String phoneNumber;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public EntityPhoneHistory() {
    }

    protected EntityPhoneHistory(Parcel parcel) {
        this.f14id = parcel.readInt();
        this.phoneNumber = parcel.readString();
    }

    public int getId() {
        return this.f14id;
    }

    public void setId(int i) {
        this.f14id = i;
    }

    public String getPhoneNumber() {
        return this.phoneNumber;
    }

    public void setPhoneNumber(String str) {
        this.phoneNumber = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f14id);
        parcel.writeString(this.phoneNumber);
    }
}
