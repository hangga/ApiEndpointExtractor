package id.co.kredibel.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import butterknife.BindView;
import butterknife.ButterKnife;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.snackbar.Snackbar;
import id.co.kredibel.devel.R;
import id.co.kredibel.utils.Prop;
import id.co.kredibel.view.call.CallFragment;
import id.co.kredibel.view.contact.ContactFragment;
import id.co.kredibel.view.home.HomeFragment;
import id.co.kredibel.view.profile.ProfileFragment;
import id.co.kredibel.view.reports.ReportFragment;

/* loaded from: classes2.dex */
public class MainActivity extends AppCompatActivity {
    Animation anim_close;
    Animation anim_open;
    Animation anim_toleft;
    Animation anim_toright;

    @BindView(R.id.appBar)
    AppBarLayout appBar;

    @BindView(R.id.bottomNav)
    BottomNavigationView bottomNav;
    CallFragment callFragment;
    ContactFragment contactFragment;

    @BindView(R.id.edtToolBarSearch)
    EditText edtToolBarSearch;

    @BindView(R.id.fabBank)
    FloatingActionButton fabBank;

    @BindView(R.id.fabMain)
    FloatingActionButton fabMain;

    @BindView(R.id.fabPhone)
    FloatingActionButton fabPhone;

    @BindView(R.id.fragment_container)
    NestedScrollView fragment_container;
    HomeFragment homeFragment;

    @BindView(R.id.imgIcBackSearch)
    ImageView imgIcBackSearch;

    @BindView(R.id.imgIcToolBarSearch)
    ImageView imgIcToolBarSearch;
    Boolean isOpen = false;
    ProfileFragment profileFragment;

    @BindView(R.id.progressBar)
    ProgressBar progressBar;

    @BindView(R.id.relFab)
    RelativeLayout relFab;

    @BindView(R.id.relSearchBoxToolBar)
    RelativeLayout relSearchBoxToolBar;
    ReportFragment reportFragment;

    @BindView(R.id.txtFabBank)
    TextView txtFabBank;

    @BindView(R.id.txtFabPhone)
    TextView txtFabPhone;

    public TextView getTxtFabPhone() {
        return this.txtFabPhone;
    }

    public TextView getTxtFabBank() {
        return this.txtFabBank;
    }

    public FloatingActionButton getFabPhone() {
        return this.fabPhone;
    }

    public FloatingActionButton getFabBank() {
        return this.fabBank;
    }

    public ImageView getImgIcBackSearch() {
        return this.imgIcBackSearch;
    }

    public ProgressBar getProgressBar() {
        return this.progressBar;
    }

    public EditText getEdtToolBarSearch() {
        return this.edtToolBarSearch;
    }

    public ImageView getImgIcToolBarSearch() {
        return this.imgIcToolBarSearch;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_main);
        ButterKnife.bind(this);
        initAction();
    }

    private void initAction() {
        this.anim_close = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.fab_close);
        this.anim_open = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.fab_open);
        this.anim_toright = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.rotate_toright);
        this.anim_toleft = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.rotate_toleft);
        this.imgIcBackSearch.setOnClickListener(new View.OnClickListener() { // from class: id.co.kredibel.view.-$$Lambda$MainActivity$AUVxbnrr6XUIYIUK2h5AjU-w-MM
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.lambda$initAction$0$MainActivity(view);
            }
        });
        this.bottomNav.setOnNavigationItemSelectedListener(new BottomNavigationView.OnNavigationItemSelectedListener() { // from class: id.co.kredibel.view.-$$Lambda$MainActivity$cWMkPWqyv56qvgp97eMuGUHSLY4
            @Override // com.google.android.material.bottomnavigation.BottomNavigationView.OnNavigationItemSelectedListener
            public final boolean onNavigationItemSelected(MenuItem menuItem) {
                return this.f$0.lambda$initAction$1$MainActivity(menuItem);
            }
        });
        new Thread(new Runnable() { // from class: id.co.kredibel.view.-$$Lambda$MainActivity$DERTSLDJ28tFsygRo9XTggZ8r5w
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$initAction$2$MainActivity();
            }
        }).start();
        this.fabMain.setOnClickListener(new View.OnClickListener() { // from class: id.co.kredibel.view.-$$Lambda$MainActivity$FuZSh6b-1iZHz_YxrF1_kfKiB38
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.lambda$initAction$3$MainActivity(view);
            }
        });
    }

    public /* synthetic */ void lambda$initAction$0$MainActivity(View view) {
        this.edtToolBarSearch.setText("");
    }

    public /* synthetic */ boolean lambda$initAction$1$MainActivity(MenuItem menuItem) {
        switch (menuItem.getItemId()) {
            case R.id.akun /* 2131361864 */:
                if (this.profileFragment == null) {
                    this.profileFragment = new ProfileFragment(this);
                }
                loadFragment(this.profileFragment);
                break;
            case R.id.home /* 2131362044 */:
                if (this.homeFragment == null) {
                    this.homeFragment = new HomeFragment(this);
                }
                loadFragment(this.homeFragment);
                break;
            case R.id.kontak /* 2131362085 */:
                if (this.contactFragment == null) {
                    this.contactFragment = new ContactFragment(this);
                }
                loadFragment(this.contactFragment);
                break;
            case R.id.laporan /* 2131362087 */:
                if (this.reportFragment == null) {
                    this.reportFragment = new ReportFragment(this);
                }
                loadFragment(this.reportFragment);
                break;
            case R.id.panggilan /* 2131362184 */:
                if (this.callFragment == null) {
                    this.callFragment = new CallFragment(this);
                }
                loadFragment(this.callFragment);
                break;
        }
        return true;
    }

    public /* synthetic */ void lambda$initAction$2$MainActivity() {
        this.homeFragment = new HomeFragment(this);
        loadFragment(this.homeFragment);
    }

    public /* synthetic */ void lambda$initAction$3$MainActivity(View view) {
        openMenu(!this.isOpen.booleanValue());
    }

    public void openMenu(boolean z) {
        this.isOpen = Boolean.valueOf(z);
        if (z) {
            this.fabBank.show();
            this.fabPhone.show();
            this.txtFabBank.setVisibility(0);
            this.txtFabPhone.setVisibility(0);
            this.fabBank.startAnimation(this.anim_open);
            this.fabPhone.startAnimation(this.anim_open);
            this.fabMain.startAnimation(this.anim_toright);
            return;
        }
        this.fabBank.hide();
        this.fabPhone.hide();
        this.txtFabBank.setVisibility(8);
        this.txtFabPhone.setVisibility(8);
        this.fabBank.startAnimation(this.anim_close);
        this.fabPhone.startAnimation(this.anim_close);
        this.fabMain.startAnimation(this.anim_toleft);
    }

    private void loadFragment(final Fragment fragment) {
        forceCloseMenu();
        if (fragment != null) {
            this.relSearchBoxToolBar.setVisibility(((fragment instanceof CallFragment) || (fragment instanceof ContactFragment) || (fragment instanceof ReportFragment)) ? 0 : 8);
            this.relFab.setVisibility(fragment instanceof ReportFragment ? 0 : 8);
            new Thread(new Runnable() { // from class: id.co.kredibel.view.-$$Lambda$MainActivity$r0GrpmIwtDjSYRI2ra6JMZfGpcQ
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$loadFragment$4$MainActivity(fragment);
                }
            }).start();
        }
    }

    public /* synthetic */ void lambda$loadFragment$4$MainActivity(Fragment fragment) {
        getSupportFragmentManager().beginTransaction().replace(R.id.fragment_container, fragment).commit();
    }

    void forceCloseMenu() {
        this.fabBank.hide();
        this.fabPhone.hide();
        this.fabMain.startAnimation(this.anim_toleft);
        this.txtFabBank.setVisibility(8);
        this.txtFabPhone.setVisibility(8);
        this.relFab.setVisibility(8);
        this.isOpen = false;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 == -1) {
            if (i == Prop.POST_REVIEW_REQ) {
                if (intent.getParcelableExtra(Prop.REVIEW_DATA) != null) {
                    showMessage(getString(R.string.submit_review_success));
                }
            } else if (i == Prop.POST_REPORT_REQ) {
                showMessage(getString(R.string.report_sent));
            }
        }
    }

    public void showMessage(String str) {
        Snackbar.make(findViewById(android.R.id.content), str, -1).show();
    }
}
