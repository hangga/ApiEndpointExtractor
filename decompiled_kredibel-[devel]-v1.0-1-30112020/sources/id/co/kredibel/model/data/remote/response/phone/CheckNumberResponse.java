package id.co.kredibel.model.data.remote.response.phone;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes2.dex */
public class CheckNumberResponse {

    @SerializedName("message")
    @Expose
    String message;

    @SerializedName("data")
    @Expose
    PhoneData phoneData;

    public PhoneData getPhoneData() {
        return this.phoneData;
    }

    public String getMessage() {
        return this.message;
    }
}
