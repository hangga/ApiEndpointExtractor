package id.co.kredibel.model.data.remote.body;

import java.util.List;

/* loaded from: classes2.dex */
public class ReportBody {
    private List<String> attachment;
    private String bankAccount;
    private String bankHolder;
    private String bankName;
    private String chronology;
    private List<String> contact;
    private String loss;
    private int platform;
    private int product;
    private String reporterIdCard;
    private String reporterIdType;
    private String reporterName;
    private String reporterPhone;
    private String token;
    private List<Integer> type;

    public String getToken() {
        return this.token;
    }

    public void setToken(String str) {
        this.token = str;
    }

    public String getReporterName() {
        return this.reporterName;
    }

    public void setReporterName(String str) {
        this.reporterName = str;
    }

    public String getReporterIdType() {
        return this.reporterIdType;
    }

    public void setReporterIdType(String str) {
        this.reporterIdType = str;
    }

    public String getReporterIdCard() {
        return this.reporterIdCard;
    }

    public void setReporterIdCard(String str) {
        this.reporterIdCard = str;
    }

    public String getReporterPhone() {
        return this.reporterPhone;
    }

    public void setReporterPhone(String str) {
        this.reporterPhone = str;
    }

    public String getBankName() {
        return this.bankName;
    }

    public void setBankName(String str) {
        this.bankName = str;
    }

    public String getBankHolder() {
        return this.bankHolder;
    }

    public void setBankHolder(String str) {
        this.bankHolder = str;
    }

    public String getBankAccount() {
        return this.bankAccount;
    }

    public void setBankAccount(String str) {
        this.bankAccount = str;
    }

    public String getChronology() {
        return this.chronology;
    }

    public void setChronology(String str) {
        this.chronology = str;
    }

    public int getPlatform() {
        return this.platform;
    }

    public void setPlatform(int i) {
        this.platform = i;
    }

    public int getProduct() {
        return this.product;
    }

    public void setProduct(int i) {
        this.product = i;
    }

    public String getLoss() {
        return this.loss;
    }

    public void setLoss(String str) {
        this.loss = str;
    }

    public List<Integer> getType() {
        return this.type;
    }

    public void setType(List<Integer> list) {
        this.type = list;
    }

    public List<String> getContact() {
        return this.contact;
    }

    public void setContact(List<String> list) {
        this.contact = list;
    }

    public List<String> getAttachment() {
        return this.attachment;
    }

    public void setAttachment(List<String> list) {
        this.attachment = list;
    }
}
