package id.co.kredibel.view.home;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import id.co.kredibel.devel.R;
import id.co.kredibel.view.home.cekphone.CekPhoneFragment;
import id.co.kredibel.view.home.cekrekening.CekRekeningFragment;

/* loaded from: classes2.dex */
public class HomePagerAdapter extends FragmentPagerAdapter {
    private static final int[] TAB_TITLES = {R.string.cek_rek, R.string.cek_phone};
    private Context mContext;

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return 2;
    }

    HomePagerAdapter(Context context, FragmentManager fragmentManager) {
        super(fragmentManager);
        this.mContext = context;
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter
    public Fragment getItem(int i) {
        if (i == 0) {
            return CekRekeningFragment.newInstance(this.mContext);
        }
        return CekPhoneFragment.newInstance(this.mContext);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public CharSequence getPageTitle(int i) {
        return this.mContext.getResources().getString(TAB_TITLES[i]);
    }
}
