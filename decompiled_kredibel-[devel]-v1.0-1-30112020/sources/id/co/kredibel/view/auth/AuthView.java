package id.co.kredibel.view.auth;

import com.google.firebase.auth.PhoneAuthCredential;
import id.co.kredibel.model.parcels.User;
import id.co.kredibel.view.base.BaseView;

/* loaded from: classes2.dex */
public interface AuthView extends BaseView {
    void onConnect(boolean z);

    void onGetCredential(PhoneAuthCredential phoneAuthCredential);

    void onOTPSent(String str);

    void onSigned(User user);
}
