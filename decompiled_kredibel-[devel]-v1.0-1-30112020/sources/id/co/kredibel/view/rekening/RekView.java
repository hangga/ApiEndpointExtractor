package id.co.kredibel.view.rekening;

import id.co.kredibel.model.data.remote.response.bank.CheckRekResponse;
import id.co.kredibel.view.base.BaseView;

/* loaded from: classes2.dex */
public interface RekView extends BaseView {
    void onGetData(CheckRekResponse checkRekResponse);
}
