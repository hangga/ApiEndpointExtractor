package id.co.kredibel.model.data.remote.response;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes2.dex */
public class Ratings implements Parcelable {
    public static final Parcelable.Creator<Ratings> CREATOR = new Parcelable.Creator<Ratings>() { // from class: id.co.kredibel.model.data.remote.response.Ratings.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Ratings createFromParcel(Parcel parcel) {
            return new Ratings(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Ratings[] newArray(int i) {
            return new Ratings[i];
        }
    };

    @SerializedName("rating_1")
    @Expose
    private Integer rating1;

    @SerializedName("rating_2")
    @Expose
    private Integer rating2;

    @SerializedName("rating_3")
    @Expose
    private Integer rating3;

    @SerializedName("rating_4")
    @Expose
    private Integer rating4;

    @SerializedName("rating_5")
    @Expose
    private Integer rating5;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeValue(this.rating1);
        parcel.writeValue(this.rating2);
        parcel.writeValue(this.rating3);
        parcel.writeValue(this.rating4);
        parcel.writeValue(this.rating5);
    }

    public Ratings() {
    }

    protected Ratings(Parcel parcel) {
        this.rating1 = (Integer) parcel.readValue(Integer.class.getClassLoader());
        this.rating2 = (Integer) parcel.readValue(Integer.class.getClassLoader());
        this.rating3 = (Integer) parcel.readValue(Integer.class.getClassLoader());
        this.rating4 = (Integer) parcel.readValue(Integer.class.getClassLoader());
        this.rating5 = (Integer) parcel.readValue(Integer.class.getClassLoader());
    }
}
