package id.co.kredibel.model.data.remote.response.postreview;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes2.dex */
public class PostReviewResponse implements Parcelable {
    public static final Parcelable.Creator<PostReviewResponse> CREATOR = new Parcelable.Creator<PostReviewResponse>() { // from class: id.co.kredibel.model.data.remote.response.postreview.PostReviewResponse.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PostReviewResponse createFromParcel(Parcel parcel) {
            return new PostReviewResponse(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PostReviewResponse[] newArray(int i) {
            return new PostReviewResponse[i];
        }
    };

    @SerializedName("data")
    @Expose
    private List<String> data;

    @SerializedName("message")
    @Expose
    private String message;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public PostReviewResponse() {
    }

    protected PostReviewResponse(Parcel parcel) {
        this.message = parcel.readString();
        this.data = parcel.createStringArrayList();
    }

    public String getMessage() {
        return this.message;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    public List<String> getData() {
        return this.data;
    }

    public void setData(List<String> list) {
        this.data = list;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.message);
        parcel.writeStringList(this.data);
    }
}
