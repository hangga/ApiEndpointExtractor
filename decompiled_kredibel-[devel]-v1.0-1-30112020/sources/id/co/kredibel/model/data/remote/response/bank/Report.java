package id.co.kredibel.model.data.remote.response.bank;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes2.dex */
public class Report {

    @SerializedName("created_at")
    @Expose
    public String createdAt;

    @SerializedName("loss")
    @Expose
    public Integer loss;

    @SerializedName("platform")
    @Expose
    public String platform;

    @SerializedName("product")
    @Expose
    public String product;

    @SerializedName("reporter_name")
    @Expose
    public String reporterName;
}
