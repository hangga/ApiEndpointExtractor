package id.co.kredibel.model.parcels;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes2.dex */
public class User implements Parcelable {
    public static final Parcelable.Creator<User> CREATOR = new Parcelable.Creator<User>() { // from class: id.co.kredibel.model.parcels.User.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public User createFromParcel(Parcel parcel) {
            return new User(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public User[] newArray(int i) {
            return new User[i];
        }
    };
    private String description;
    private String displayname;
    private String email;
    private String phone;
    private String photourl;
    private String token;
    private String uid;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public User(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.uid = str;
        this.token = str2;
        this.email = str3;
        this.photourl = str4;
        this.phone = str5;
        this.displayname = str6;
        this.description = str7;
    }

    public User() {
    }

    protected User(Parcel parcel) {
        this.uid = parcel.readString();
        this.token = parcel.readString();
        this.email = parcel.readString();
        this.photourl = parcel.readString();
        this.phone = parcel.readString();
        this.displayname = parcel.readString();
        this.description = parcel.readString();
    }

    public String getDescription() {
        return this.description;
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public String getUid() {
        return this.uid;
    }

    public void setUid(String str) {
        this.uid = str;
    }

    public String getToken() {
        return this.token;
    }

    public void setToken(String str) {
        this.token = str;
    }

    public String getEmail() {
        return this.email;
    }

    public void setEmail(String str) {
        this.email = str;
    }

    public String getPhotourl() {
        return this.photourl;
    }

    public void setPhotourl(String str) {
        this.photourl = str;
    }

    public String getPhone() {
        return this.phone;
    }

    public void setPhone(String str) {
        this.phone = str;
    }

    public String getDisplayname() {
        return this.displayname;
    }

    public void setDisplayname(String str) {
        this.displayname = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.uid);
        parcel.writeString(this.token);
        parcel.writeString(this.email);
        parcel.writeString(this.photourl);
        parcel.writeString(this.phone);
        parcel.writeString(this.displayname);
        parcel.writeString(this.description);
    }
}
