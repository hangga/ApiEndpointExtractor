package id.co.kredibel.model.data.remote.response.reportform;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes2.dex */
public class ReportForm {

    @SerializedName("data")
    @Expose
    private Data data;

    @SerializedName("message")
    @Expose
    private String message;

    public Data getData() {
        return this.data;
    }

    public String getMessage() {
        return this.message;
    }
}
