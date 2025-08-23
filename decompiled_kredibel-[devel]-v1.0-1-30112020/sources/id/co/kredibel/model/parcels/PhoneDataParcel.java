package id.co.kredibel.model.parcels;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes2.dex */
public class PhoneDataParcel implements Parcelable {
    public static final Parcelable.Creator<PhoneDataParcel> CREATOR = new Parcelable.Creator<PhoneDataParcel>() { // from class: id.co.kredibel.model.parcels.PhoneDataParcel.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PhoneDataParcel createFromParcel(Parcel parcel) {
            return new PhoneDataParcel(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PhoneDataParcel[] newArray(int i) {
            return new PhoneDataParcel[i];
        }
    };
    public String name;
    public int numberReported;
    public String phoneNumber;
    public int score;
    public String status;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public PhoneDataParcel() {
    }

    protected PhoneDataParcel(Parcel parcel) {
        this.phoneNumber = parcel.readString();
        this.name = parcel.readString();
        this.score = parcel.readInt();
        this.status = parcel.readString();
        this.numberReported = parcel.readInt();
    }

    public String getPhoneNumber() {
        return this.phoneNumber;
    }

    public void setPhoneNumber(String str) {
        this.phoneNumber = str;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public int getScore() {
        return this.score;
    }

    public void setScore(int i) {
        this.score = i;
    }

    public String getStatus() {
        return this.status;
    }

    public void setStatus(String str) {
        this.status = str;
    }

    public int getNumberReported() {
        return this.numberReported;
    }

    public void setNumberReported(int i) {
        this.numberReported = i;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.phoneNumber);
        parcel.writeString(this.name);
        parcel.writeInt(this.score);
        parcel.writeString(this.status);
        parcel.writeInt(this.numberReported);
    }
}
