package id.co.kredibel.model.data.remote.response;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import id.co.kredibel.model.data.remote.response.bank.Attachment;
import id.co.kredibel.model.data.remote.response.bank.User;
import java.util.List;

/* loaded from: classes2.dex */
public class ReviewItem implements Parcelable {
    public static final Parcelable.Creator<ReviewItem> CREATOR = new Parcelable.Creator<ReviewItem>() { // from class: id.co.kredibel.model.data.remote.response.ReviewItem.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ReviewItem createFromParcel(Parcel parcel) {
            return new ReviewItem(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ReviewItem[] newArray(int i) {
            return new ReviewItem[i];
        }
    };

    @SerializedName("attachment")
    @Expose
    private List<Attachment> attachment;

    @SerializedName("bank_account")
    @Expose
    private String bankAccount;

    @SerializedName("created_at")
    @Expose
    private String createdAt;

    /* renamed from: id, reason: collision with root package name */
    @SerializedName("id")
    @Expose
    private Integer f16id;

    @SerializedName("is_verified")
    @Expose
    private Boolean isVerified;

    @SerializedName("rating")
    @Expose
    private Integer rating;

    @SerializedName("review")
    @Expose
    private String review;

    @SerializedName("title")
    @Expose
    private String title;

    @SerializedName("updated_at")
    @Expose
    private String updatedAt;

    @SerializedName("user")
    @Expose
    private User user;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ReviewItem() {
        this.attachment = null;
    }

    protected ReviewItem(Parcel parcel) {
        this.attachment = null;
        this.f16id = (Integer) parcel.readValue(Integer.class.getClassLoader());
        this.bankAccount = parcel.readString();
        this.title = parcel.readString();
        this.review = parcel.readString();
        this.rating = (Integer) parcel.readValue(Integer.class.getClassLoader());
        this.isVerified = (Boolean) parcel.readValue(Boolean.class.getClassLoader());
        this.createdAt = parcel.readString();
        this.updatedAt = parcel.readString();
        this.user = (User) parcel.readParcelable(User.class.getClassLoader());
        this.attachment = parcel.createTypedArrayList(Attachment.CREATOR);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeValue(this.f16id);
        parcel.writeString(this.bankAccount);
        parcel.writeString(this.title);
        parcel.writeString(this.review);
        parcel.writeValue(this.rating);
        parcel.writeValue(this.isVerified);
        parcel.writeString(this.createdAt);
        parcel.writeString(this.updatedAt);
        parcel.writeParcelable(this.user, i);
        parcel.writeTypedList(this.attachment);
    }

    public Integer getId() {
        return this.f16id;
    }

    public String getBankAccount() {
        return this.bankAccount;
    }

    public String getTitle() {
        return this.title;
    }

    public String getReview() {
        return this.review;
    }

    public Integer getRating() {
        return this.rating;
    }

    public Boolean getVerified() {
        return this.isVerified;
    }

    public String getCreatedAt() {
        return this.createdAt;
    }

    public String getUpdatedAt() {
        return this.updatedAt;
    }

    public User getUser() {
        return this.user;
    }

    public List<Attachment> getAttachment() {
        return this.attachment;
    }
}
