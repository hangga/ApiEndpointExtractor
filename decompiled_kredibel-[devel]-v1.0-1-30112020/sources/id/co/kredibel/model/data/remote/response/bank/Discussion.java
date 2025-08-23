package id.co.kredibel.model.data.remote.response.bank;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes2.dex */
public class Discussion implements Parcelable {
    public static final Parcelable.Creator<Discussion> CREATOR = new Parcelable.Creator<Discussion>() { // from class: id.co.kredibel.model.data.remote.response.bank.Discussion.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Discussion createFromParcel(Parcel parcel) {
            return new Discussion(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Discussion[] newArray(int i) {
            return new Discussion[i];
        }
    };

    @SerializedName("count_all")
    @Expose
    private Integer countAll;

    @SerializedName("discussions")
    @Expose
    private List<DiscussionItem> discussions;

    @SerializedName("pagination")
    @Expose
    private Pagination pagination;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Integer getCountAll() {
        return this.countAll;
    }

    public List<DiscussionItem> getDiscussions() {
        return this.discussions;
    }

    public Pagination getPagination() {
        return this.pagination;
    }

    public Discussion() {
        this.discussions = null;
    }

    protected Discussion(Parcel parcel) {
        this.discussions = null;
        this.countAll = (Integer) parcel.readValue(Integer.class.getClassLoader());
        this.discussions = parcel.createTypedArrayList(DiscussionItem.CREATOR);
        this.pagination = (Pagination) parcel.readParcelable(Pagination.class.getClassLoader());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeValue(this.countAll);
        parcel.writeTypedList(this.discussions);
        parcel.writeParcelable(this.pagination, i);
    }
}
