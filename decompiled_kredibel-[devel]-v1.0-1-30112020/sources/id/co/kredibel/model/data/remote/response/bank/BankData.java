package id.co.kredibel.model.data.remote.response.bank;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import id.co.kredibel.model.data.remote.response.Review;

/* loaded from: classes2.dex */
public class BankData {

    @SerializedName("account_information")
    @Expose
    private AccountInformation accountInformation;

    @SerializedName("business")
    @Expose
    private Business business;

    @SerializedName("discussion")
    @Expose
    private Discussion discussion;

    @SerializedName("fraud")
    @Expose
    private Fraud fraud;

    @SerializedName("review")
    @Expose
    private Review review;

    @SerializedName(FirebaseAnalytics.Event.SEARCH)
    @Expose
    private Search search;

    public AccountInformation getAccountInformation() {
        return this.accountInformation;
    }

    public Search getSearch() {
        return this.search;
    }

    public Business getBusiness() {
        return this.business;
    }

    public Fraud getFraud() {
        return this.fraud;
    }

    public Review getReview() {
        return this.review;
    }

    public Discussion getDiscussion() {
        return this.discussion;
    }
}
