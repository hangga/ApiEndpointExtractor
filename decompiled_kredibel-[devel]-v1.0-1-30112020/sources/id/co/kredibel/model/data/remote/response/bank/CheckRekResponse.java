package id.co.kredibel.model.data.remote.response.bank;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes2.dex */
public class CheckRekResponse {

    @SerializedName("data")
    @Expose
    private List<BankData> bankData = null;

    @SerializedName("message")
    @Expose
    private String message;

    public String getMessage() {
        return this.message;
    }

    public List<BankData> getBankData() {
        return this.bankData;
    }
}
