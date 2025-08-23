package id.co.kredibel.model.data.remote.response;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import id.co.kredibel.model.data.remote.response.bank.Pagination;
import java.util.List;

/* loaded from: classes2.dex */
public class Review implements Parcelable {
    public static final Parcelable.Creator<Review> CREATOR = new Parcelable.Creator<Review>() { // from class: id.co.kredibel.model.data.remote.response.Review.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Review createFromParcel(Parcel parcel) {
            return new Review(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Review[] newArray(int i) {
            return new Review[i];
        }
    };

    @SerializedName("count_all")
    @Expose
    private Integer countAll;

    @SerializedName("pagination")
    @Expose
    private Pagination pagination;

    @SerializedName("rating")
    @Expose
    private Double rating;

    @SerializedName("ratings")
    @Expose
    private Ratings ratings;

    @SerializedName("reviews")
    @Expose
    private List<ReviewItem> reviews;

    @SerializedName(FirebaseAnalytics.Param.SCORE)
    @Expose
    private Double score;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Review() {
        this.reviews = null;
    }

    protected Review(Parcel parcel) {
        this.reviews = null;
        this.score = (Double) parcel.readValue(Double.class.getClassLoader());
        this.rating = (Double) parcel.readValue(Double.class.getClassLoader());
        this.countAll = (Integer) parcel.readValue(Integer.class.getClassLoader());
        this.ratings = (Ratings) parcel.readParcelable(Ratings.class.getClassLoader());
        this.reviews = parcel.createTypedArrayList(ReviewItem.CREATOR);
        this.pagination = (Pagination) parcel.readParcelable(Pagination.class.getClassLoader());
    }

    public Double getScore() {
        return this.score;
    }

    public Double getRating() {
        return this.rating;
    }

    public Integer getCountAll() {
        return this.countAll;
    }

    public Ratings getRatings() {
        return this.ratings;
    }

    public List<ReviewItem> getReviews() {
        return this.reviews;
    }

    public Pagination getPagination() {
        return this.pagination;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeValue(this.score);
        parcel.writeValue(this.rating);
        parcel.writeValue(this.countAll);
        parcel.writeParcelable(this.ratings, i);
        parcel.writeTypedList(this.reviews);
        parcel.writeParcelable(this.pagination, i);
    }
}
