package id.co.kredibel.view.base;

import id.co.kredibel.view.base.BaseView;

/* loaded from: classes2.dex */
public interface BasePresenter<T extends BaseView> {
    void onAttach(T t);

    void onDetach();
}
