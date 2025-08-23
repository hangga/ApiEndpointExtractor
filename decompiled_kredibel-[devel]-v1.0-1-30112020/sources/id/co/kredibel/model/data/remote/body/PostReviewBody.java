package id.co.kredibel.model.data.remote.body;

import java.util.List;

/* loaded from: classes2.dex */
public class PostReviewBody {
    private List<String> attachment;
    private String bankAccount;
    private String phoneNumber;
    private int rating;
    private String review;
    private String title;
    private String token;

    public String getPhoneNumber() {
        return this.phoneNumber;
    }

    public void setPhoneNumber(String str) {
        this.phoneNumber = str;
    }

    public String getToken() {
        return this.token;
    }

    public void setToken(String str) {
        this.token = str;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public int getRating() {
        return this.rating;
    }

    public void setRating(int i) {
        this.rating = i;
    }

    public String getReview() {
        return this.review;
    }

    public void setReview(String str) {
        this.review = str;
    }

    public String getBankAccount() {
        return this.bankAccount;
    }

    public void setBankAccount(String str) {
        this.bankAccount = str;
    }

    public List<String> getAttachment() {
        return this.attachment;
    }

    public void setAttachment(List<String> list) {
        this.attachment = list;
    }
}
