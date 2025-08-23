package id.co.kredibel.model.data.remote.response.bank;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import id.co.kredibel.model.data.local.EntityBankHistory;

/* loaded from: classes2.dex */
public class AccountInformation implements Parcelable {
    public static final Parcelable.Creator<AccountInformation> CREATOR = new Parcelable.Creator<AccountInformation>() { // from class: id.co.kredibel.model.data.remote.response.bank.AccountInformation.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AccountInformation createFromParcel(Parcel parcel) {
            return new AccountInformation(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AccountInformation[] newArray(int i) {
            return new AccountInformation[i];
        }
    };

    @SerializedName("bank_account")
    @Expose
    private String bankAccount;

    @SerializedName("bank_name")
    @Expose
    private String bankName;

    @SerializedName("expire_date")
    @Expose
    private String expireDate;

    @SerializedName("is_valid")
    @Expose
    private Integer isValid;

    @SerializedName("is_verified")
    @Expose
    private Boolean isVerified;

    @SerializedName(AppMeasurementSdk.ConditionalUserProperty.NAME)
    @Expose
    private String name;

    @SerializedName("picture_url")
    @Expose
    private String pictureUrl;

    @SerializedName("plan_id")
    @Expose
    private Integer planId;

    @SerializedName(FirebaseAnalytics.Param.SCORE)
    @Expose
    private Double score;

    @SerializedName(FirebaseAnalytics.Param.START_DATE)
    @Expose
    private String startDate;

    @SerializedName("status_id")
    @Expose
    private Integer statusId;

    @SerializedName("type_id")
    @Expose
    private Integer typeId;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getName() {
        return this.name;
    }

    public String getBankAccount() {
        return this.bankAccount;
    }

    public Boolean getVerified() {
        return this.isVerified;
    }

    public String getBankName() {
        return this.bankName;
    }

    public String getPictureUrl() {
        return this.pictureUrl;
    }

    public Integer getTypeId() {
        return this.typeId;
    }

    public Integer getStatusId() {
        return this.statusId;
    }

    public Integer getPlanId() {
        return this.planId;
    }

    public String getStartDate() {
        return this.startDate;
    }

    public String getExpireDate() {
        return this.expireDate;
    }

    public Integer getIsValid() {
        return this.isValid;
    }

    public Double getScore() {
        return this.score;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.name);
        parcel.writeString(this.bankAccount);
        parcel.writeValue(this.isVerified);
        parcel.writeString(this.bankName);
        parcel.writeString(this.pictureUrl);
        parcel.writeValue(this.typeId);
        parcel.writeValue(this.statusId);
        parcel.writeValue(this.planId);
        parcel.writeString(this.startDate);
        parcel.writeString(this.expireDate);
        parcel.writeValue(this.isValid);
        parcel.writeValue(this.score);
    }

    public AccountInformation() {
    }

    protected AccountInformation(Parcel parcel) {
        this.name = parcel.readString();
        this.bankAccount = parcel.readString();
        this.isVerified = (Boolean) parcel.readValue(Boolean.class.getClassLoader());
        this.bankName = parcel.readString();
        this.pictureUrl = parcel.readString();
        this.typeId = (Integer) parcel.readValue(Integer.class.getClassLoader());
        this.statusId = (Integer) parcel.readValue(Integer.class.getClassLoader());
        this.planId = (Integer) parcel.readValue(Integer.class.getClassLoader());
        this.startDate = parcel.readString();
        this.expireDate = parcel.readString();
        this.isValid = (Integer) parcel.readValue(Integer.class.getClassLoader());
        this.score = (Double) parcel.readValue(Double.class.getClassLoader());
    }

    public EntityBankHistory toEntity() {
        EntityBankHistory entityBankHistory = new EntityBankHistory();
        entityBankHistory.setBankAccount(this.bankAccount);
        return entityBankHistory;
    }
}
