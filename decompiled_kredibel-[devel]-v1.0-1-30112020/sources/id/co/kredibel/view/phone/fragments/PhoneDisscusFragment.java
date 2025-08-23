package id.co.kredibel.view.phone.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import id.co.kredibel.devel.R;

/* loaded from: classes2.dex */
public class PhoneDisscusFragment extends Fragment {
    private static PhoneDisscusFragment phoneDisscusFragment;

    public static PhoneDisscusFragment newInstance() {
        if (phoneDisscusFragment == null) {
            phoneDisscusFragment = new PhoneDisscusFragment();
        }
        return phoneDisscusFragment;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_phone_disscus, viewGroup, false);
    }
}
