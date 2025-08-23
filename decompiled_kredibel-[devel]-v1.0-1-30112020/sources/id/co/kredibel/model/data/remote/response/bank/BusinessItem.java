package id.co.kredibel.model.data.remote.response.bank;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes2.dex */
public class BusinessItem {

    @SerializedName("is_verified")
    @Expose
    public Boolean isVerified;

    @SerializedName(AppMeasurementSdk.ConditionalUserProperty.NAME)
    @Expose
    public String name;

    @SerializedName("picture_url")
    @Expose
    public String pictureUrl;

    @SerializedName("site_url")
    @Expose
    public String siteUrl;

    @SerializedName("slug")
    @Expose
    public String slug;
}
