package id.co.kredibel.model.data.remote.response.bank;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes2.dex */
public class DiscussionItem implements Parcelable {
    public static final Parcelable.Creator<DiscussionItem> CREATOR = new Parcelable.Creator<DiscussionItem>() { // from class: id.co.kredibel.model.data.remote.response.bank.DiscussionItem.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DiscussionItem createFromParcel(Parcel parcel) {
            return new DiscussionItem(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DiscussionItem[] newArray(int i) {
            return new DiscussionItem[i];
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

    @SerializedName("discussion")
    @Expose
    private String discussion;

    /* renamed from: id, reason: collision with root package name */
    @SerializedName("id")
    @Expose
    private Integer f18id;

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

    public Integer getId() {
        return this.f18id;
    }

    public String getBankAccount() {
        return this.bankAccount;
    }

    public String getDiscussion() {
        return this.discussion;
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

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeValue(this.f18id);
        parcel.writeString(this.bankAccount);
        parcel.writeString(this.discussion);
        parcel.writeString(this.createdAt);
        parcel.writeString(this.updatedAt);
        parcel.writeParcelable(this.user, i);
        parcel.writeTypedList(this.attachment);
    }

    public DiscussionItem() {
        this.attachment = null;
    }

    protected DiscussionItem(Parcel parcel) {
        this.attachment = null;
        this.f18id = (Integer) parcel.readValue(Integer.class.getClassLoader());
        this.bankAccount = parcel.readString();
        this.discussion = parcel.readString();
        this.createdAt = parcel.readString();
        this.updatedAt = parcel.readString();
        this.user = (User) parcel.readParcelable(User.class.getClassLoader());
        this.attachment = parcel.createTypedArrayList(Attachment.CREATOR);
    }
}
