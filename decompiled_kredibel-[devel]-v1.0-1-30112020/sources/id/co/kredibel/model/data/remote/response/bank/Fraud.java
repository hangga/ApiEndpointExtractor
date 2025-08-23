package id.co.kredibel.model.data.remote.response.bank;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes2.dex */
public class Fraud {

    @SerializedName("count_all")
    @Expose
    public Integer countAll;

    @SerializedName("count_month")
    @Expose
    public Integer countMonth;

    @SerializedName("count_week")
    @Expose
    public Integer countWeek;

    @SerializedName("pagination")
    @Expose
    public Pagination pagination;

    @SerializedName(FirebaseAnalytics.Param.SCORE)
    @Expose
    public Integer score;

    @SerializedName("stats")
    @Expose
    public List<Stat> stats = null;

    @SerializedName("frauds")
    @Expose
    public List<FraudItem> frauds = null;
}
