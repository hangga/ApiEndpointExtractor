package id.co.kredibel.model.data.remote.response.image;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes2.dex */
public class Data {

    @SerializedName("filename")
    @Expose
    private String filename;

    public String getFilename() {
        return this.filename;
    }
}
