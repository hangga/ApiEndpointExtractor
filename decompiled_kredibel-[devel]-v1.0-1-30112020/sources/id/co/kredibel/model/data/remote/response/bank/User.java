package id.co.kredibel.model.data.remote.response.bank;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes2.dex */
public class User implements Parcelable {
    public static final Parcelable.Creator<User> CREATOR = new Parcelable.Creator<User>() { // from class: id.co.kredibel.model.data.remote.response.bank.User.1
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

    @SerializedName("first_name")
    @Expose
    private String firstName;

    @SerializedName("is_verified")
    @Expose
    private Boolean isVerified;

    @SerializedName("last_name")
    @Expose
    private String lastName;

    @SerializedName("picture_url")
    @Expose
    private String pictureUrl;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public User() {
    }

    protected User(Parcel parcel) {
        this.firstName = parcel.readString();
        this.lastName = parcel.readString();
        this.pictureUrl = parcel.readString();
        this.isVerified = (Boolean) parcel.readValue(Boolean.class.getClassLoader());
    }

    public String getFirstName() {
        return this.firstName;
    }

    public String getLastName() {
        return this.lastName;
    }

    public String getPictureUrl() {
        return this.pictureUrl;
    }

    public Boolean getVerified() {
        return this.isVerified;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.firstName);
        parcel.writeString(this.lastName);
        parcel.writeString(this.pictureUrl);
        parcel.writeValue(this.isVerified);
    }
}
