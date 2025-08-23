package id.co.kredibel.model.data.remote.response.reportform;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes2.dex */
public class Identitas {

    @SerializedName("data")
    @Expose
    public List<DatumIdentitas> data = null;

    @SerializedName("message")
    @Expose
    public String message;
}
