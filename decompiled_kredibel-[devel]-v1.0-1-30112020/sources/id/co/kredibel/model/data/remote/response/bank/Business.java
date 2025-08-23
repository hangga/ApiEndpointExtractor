package id.co.kredibel.model.data.remote.response.bank;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes2.dex */
public class Business {

    @SerializedName("businesses")
    @Expose
    public List<BusinessItem> businesses = null;
}
