package id.co.kredibel.model.data.remote.response.reportform;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes2.dex */
public class Data {

    @SerializedName("bank")
    @Expose
    private Bank bank;

    @SerializedName("contactType")
    @Expose
    private ContactType contactType;

    @SerializedName("identitas")
    @Expose
    private Identitas identitas;

    @SerializedName("platform")
    @Expose
    private Platform platform;

    @SerializedName("product")
    @Expose
    private Product product;

    public Bank getBank() {
        return this.bank;
    }

    public ContactType getContactType() {
        return this.contactType;
    }

    public Platform getPlatform() {
        return this.platform;
    }

    public Product getProduct() {
        return this.product;
    }

    public Identitas getIdentitas() {
        return this.identitas;
    }
}
