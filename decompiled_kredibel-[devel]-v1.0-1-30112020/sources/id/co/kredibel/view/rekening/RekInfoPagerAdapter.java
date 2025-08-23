package id.co.kredibel.view.rekening;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import id.co.kredibel.devel.R;
import java.util.List;

/* loaded from: classes2.dex */
public class RekInfoPagerAdapter extends FragmentPagerAdapter {
    private static final int[] TAB_TITLES = {R.string.info, R.string.diskusi};
    private List<Fragment> fragments;
    private Context mContext;

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return 2;
    }

    RekInfoPagerAdapter(List<Fragment> list, Context context, FragmentManager fragmentManager) {
        super(fragmentManager);
        this.fragments = list;
        this.mContext = context;
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter
    public Fragment getItem(int i) {
        return this.fragments.get(i);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public CharSequence getPageTitle(int i) {
        return this.mContext.getResources().getString(TAB_TITLES[i]);
    }
}
