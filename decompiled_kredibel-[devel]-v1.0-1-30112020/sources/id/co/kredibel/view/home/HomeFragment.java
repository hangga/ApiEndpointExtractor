package id.co.kredibel.view.home;

import android.content.res.Resources;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import butterknife.BindView;
import butterknife.ButterKnife;
import com.google.android.material.tabs.TabLayout;
import id.co.kredibel.devel.R;
import id.co.kredibel.view.MainActivity;
import java.util.Objects;

/* loaded from: classes2.dex */
public class HomeFragment extends Fragment {
    MainActivity mainActivity;

    @BindView(R.id.tabs)
    TabLayout tabs;
    View view;

    @BindView(R.id.view_pager)
    ViewPager view_pager;

    public HomeFragment() {
    }

    public HomeFragment(MainActivity mainActivity) {
        this.mainActivity = mainActivity;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws NoSuchMethodException, Resources.NotFoundException, SecurityException {
        if (this.view == null) {
            this.view = layoutInflater.inflate(R.layout.fragment_home, viewGroup, false);
            ButterKnife.bind(this, this.view);
            initaction();
        }
        return this.view;
    }

    private void initaction() throws Resources.NotFoundException {
        this.view_pager.setAdapter(new HomePagerAdapter(this.mainActivity, getChildFragmentManager()));
        this.tabs.setupWithViewPager(this.view_pager);
        ((TabLayout.Tab) Objects.requireNonNull(this.tabs.getTabAt(0))).setIcon(R.mipmap.rekening_icon);
        ((TabLayout.Tab) Objects.requireNonNull(this.tabs.getTabAt(1))).setIcon(R.mipmap.telepon_icon);
        this.tabs.setSelectedTabIndicatorColor(Color.parseColor("#FFFFFF"));
        this.tabs.setTabTextColors(Color.parseColor("#CBDBF3"), Color.parseColor("#ffffff"));
        this.tabs.setTabGravity(0);
        this.tabs.setScaleY(-1.0f);
        ((TextView) ((LinearLayout) ((LinearLayout) this.tabs.getChildAt(0)).getChildAt(0)).getChildAt(1)).setScaleY(-1.0f);
        ((TextView) ((LinearLayout) ((LinearLayout) this.tabs.getChildAt(0)).getChildAt(1)).getChildAt(1)).setScaleY(-1.0f);
        this.tabs.setVisibility(0);
    }
}
