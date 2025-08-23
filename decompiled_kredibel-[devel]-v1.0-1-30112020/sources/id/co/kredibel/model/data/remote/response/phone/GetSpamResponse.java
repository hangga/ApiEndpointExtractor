package id.co.kredibel.model.data.remote.response.phone;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes2.dex */
public class GetSpamResponse {

    @SerializedName("data")
    @Expose
    public List<PhoneData> data = null;

    @SerializedName("message")
    @Expose
    public String message;
}
