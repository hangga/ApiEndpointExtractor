package id.co.kredibel.model.data.remote.response.phone;

import androidx.core.app.NotificationCompat;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import id.co.kredibel.model.parcels.PhoneDataParcel;

/* loaded from: classes2.dex */
public class PhoneData {

    @SerializedName(AppMeasurementSdk.ConditionalUserProperty.NAME)
    @Expose
    private String name;

    @SerializedName("numberReported")
    @Expose
    private int numberReported;

    @SerializedName("phoneNumber")
    @Expose
    private String phoneNumber;

    @SerializedName(FirebaseAnalytics.Param.SCORE)
    @Expose
    private int score;

    @SerializedName(NotificationCompat.CATEGORY_STATUS)
    @Expose
    private String status;

    public PhoneDataParcel toParcel() {
        PhoneDataParcel phoneDataParcel = new PhoneDataParcel();
        phoneDataParcel.setPhoneNumber(this.phoneNumber);
        phoneDataParcel.setName(this.name);
        phoneDataParcel.setScore(this.score);
        phoneDataParcel.setStatus(this.status);
        phoneDataParcel.setNumberReported(this.numberReported);
        return phoneDataParcel;
    }

    public int getNumberReported() {
        return this.numberReported;
    }

    public void setNumberReported(int i) {
        this.numberReported = i;
    }

    public String getPhoneNumber() {
        String str = this.phoneNumber;
        return str == null ? "" : str;
    }

    public void setPhoneNumber(String str) {
        this.phoneNumber = str;
    }

    public String getName() {
        String str = this.name;
        return str == null ? "" : str;
    }

    public String getInitial() {
        String str = this.name;
        return str != null ? String.valueOf(str.charAt(0)) : "";
    }

    public void setName(String str) {
        this.name = str;
    }

    public int getScore() {
        return this.score;
    }

    public void setScore(int i) {
        this.score = i;
    }

    public String getStatus() {
        return this.status;
    }

    public void setStatus(String str) {
        this.status = str;
    }
}
