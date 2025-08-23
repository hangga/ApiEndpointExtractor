package id.co.kredibel.model.data.local;

import id.co.kredibel.model.parcels.User;

/* loaded from: classes2.dex */
public class EntityUser {
    private String description;
    private String displayname;
    private String email;

    /* renamed from: id, reason: collision with root package name */
    private int f15id;
    private String phone;
    private String photourl;
    private String token;
    private String uid;

    public String getUid() {
        return this.uid;
    }

    public void setUid(String str) {
        this.uid = str;
    }

    public int getId() {
        return this.f15id;
    }

    public void setId(int i) {
        this.f15id = i;
    }

    public String getToken() {
        return this.token;
    }

    public void setToken(String str) {
        this.token = str;
    }

    public String getEmail() {
        return this.email;
    }

    public void setEmail(String str) {
        this.email = str;
    }

    public String getPhotourl() {
        return this.photourl;
    }

    public void setPhotourl(String str) {
        this.photourl = str;
    }

    public String getPhone() {
        return this.phone;
    }

    public void setPhone(String str) {
        this.phone = str;
    }

    public String getDescription() {
        return this.description;
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public String getDisplayname() {
        return this.displayname;
    }

    public void setDisplayname(String str) {
        this.displayname = str;
    }

    public User toParcel() {
        try {
            return new User(this.uid, this.token, this.email, this.photourl, this.phone, this.displayname, this.description);
        } catch (Exception unused) {
            return new User();
        }
    }
}
