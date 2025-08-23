package id.co.kredibel.view.phone;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import id.co.kredibel.devel.R;
import id.co.kredibel.view.phone.fragments.PhoneDisscusFragment;
import id.co.kredibel.view.phone.fragments.PhoneInfoFragment;

/* loaded from: classes2.dex */
public class PhoneInfoPagerAdapter extends FragmentPagerAdapter {
    private static final int[] TAB_TITLES = {R.string.info, R.string.diskusi};
    private Context mContext;

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return 2;
    }

    PhoneInfoPagerAdapter(Context context, FragmentManager fragmentManager) {
        super(fragmentManager);
        this.mContext = context;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public CharSequence getPageTitle(int i) {
        return this.mContext.getResources().getString(TAB_TITLES[i]);
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter
    public Fragment getItem(int i) {
        if (i == 0) {
            return PhoneInfoFragment.newInstance();
        }
        return PhoneDisscusFragment.newInstance();
    }
}
