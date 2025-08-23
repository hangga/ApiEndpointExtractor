package id.co.kredibel.model.data.remote.response;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes2.dex */
public class SimpleResponse {

    @SerializedName("message")
    @Expose
    private String message;

    public String getMessage() {
        return this.message;
    }
}
