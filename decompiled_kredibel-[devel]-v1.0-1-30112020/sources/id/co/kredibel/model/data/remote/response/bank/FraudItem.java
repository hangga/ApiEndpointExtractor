package id.co.kredibel.model.data.remote.response.bank;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes2.dex */
public class FraudItem {

    @SerializedName("bank_account")
    @Expose
    public String bankAccount;

    @SerializedName("created_at")
    @Expose
    public String createdAt;

    @SerializedName("description")
    @Expose
    public String description;

    /* renamed from: id, reason: collision with root package name */
    @SerializedName("id")
    @Expose
    public Integer f19id;

    @SerializedName("is_verified")
    @Expose
    public Boolean isVerified;

    @SerializedName(AppMeasurementSdk.ConditionalUserProperty.NAME)
    @Expose
    public String name;

    @SerializedName("report")
    @Expose
    public Report report;

    @SerializedName(FirebaseAnalytics.Param.SCORE)
    @Expose
    public Integer score;

    @SerializedName("status_id")
    @Expose
    public Integer statusId;
}
