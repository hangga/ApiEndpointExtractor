package id.co.kredibel.model.data.remote.response.bank;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes2.dex */
public class Pagination implements Parcelable {
    public static final Parcelable.Creator<Pagination> CREATOR = new Parcelable.Creator<Pagination>() { // from class: id.co.kredibel.model.data.remote.response.bank.Pagination.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Pagination createFromParcel(Parcel parcel) {
            return new Pagination(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Pagination[] newArray(int i) {
            return new Pagination[i];
        }
    };

    @SerializedName("current_page")
    @Expose
    private Integer currentPage;

    @SerializedName("skip")
    @Expose
    private Integer skip;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Integer getCurrentPage() {
        return this.currentPage;
    }

    public Integer getSkip() {
        return this.skip;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeValue(this.currentPage);
        parcel.writeValue(this.skip);
    }

    public Pagination() {
    }

    protected Pagination(Parcel parcel) {
        this.currentPage = (Integer) parcel.readValue(Integer.class.getClassLoader());
        this.skip = (Integer) parcel.readValue(Integer.class.getClassLoader());
    }
}
