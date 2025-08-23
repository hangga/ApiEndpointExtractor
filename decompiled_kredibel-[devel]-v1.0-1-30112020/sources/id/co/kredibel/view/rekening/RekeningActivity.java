package id.co.kredibel.view.rekening;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import butterknife.BindView;
import butterknife.ButterKnife;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.google.android.material.tabs.TabLayout;
import de.hdodenhof.circleimageview.CircleImageView;
import id.co.kredibel.devel.R;
import id.co.kredibel.model.data.remote.response.Review;
import id.co.kredibel.model.data.remote.response.bank.AccountInformation;
import id.co.kredibel.model.data.remote.response.bank.BankData;
import id.co.kredibel.model.data.remote.response.bank.CheckRekResponse;
import id.co.kredibel.model.data.remote.response.bank.Discussion;
import id.co.kredibel.model.services.Session;
import id.co.kredibel.utils.ImageUtils;
import id.co.kredibel.utils.Prop;
import id.co.kredibel.view.base.BaseActionActivity;
import id.co.kredibel.view.custom.KViewPager;
import id.co.kredibel.view.rekening.fragments.RekDisscussionFragment;
import id.co.kredibel.view.rekening.fragments.RekInfoFragment;
import id.co.kredibel.view.reports.PostReportActivity;
import id.co.kredibel.view.reviews.ReviewActivity;
import java.util.ArrayList;
import java.util.Objects;

/* loaded from: classes2.dex */
public class RekeningActivity extends BaseActionActivity implements RekView {
    private AccountInformation accountInformation;

    @BindView(R.id.btnReport)
    Button btnReport;

    @BindView(R.id.btnReview)
    Button btnReview;
    private Discussion discussion;

    @BindView(R.id.imgAvatar)
    CircleImageView imgAvatar;

    @BindView(R.id.indicator)
    View indicator;
    private int indicatorWidth;
    RekPresenter rekPresenter;
    private Review review;

    @BindView(R.id.shimmer_view_container)
    ShimmerFrameLayout shimmer_view_container;

    @BindView(R.id.tab)
    TabLayout tab;

    @BindView(R.id.txtNUmber)
    TextView txtNUmber;

    @BindView(R.id.txtName)
    TextView txtName;

    @BindView(R.id.txtbankName)
    TextView txtbankName;

    @BindView(R.id.txtverified)
    TextView txtverified;

    @BindView(R.id.view_pager)
    KViewPager view_pager;

    @Override // id.co.kredibel.view.base.BaseActionActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_bank_account_info);
        ButterKnife.bind(this);
        initToolbar(getString(R.string.cek_rek), new View.OnClickListener() { // from class: id.co.kredibel.view.rekening.-$$Lambda$RekeningActivity$bTxoa9wFC46kqif_CTshvTS0jik
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.lambda$onCreate$0$RekeningActivity(view);
            }
        });
        String stringExtra = getIntent().getStringExtra("norek");
        this.rekPresenter = new RekPresenter(this);
        this.rekPresenter.checkRekening(this, Session.getUser().getToken(), stringExtra);
    }

    public /* synthetic */ void lambda$onCreate$0$RekeningActivity(View view) {
        finish();
    }

    void renderDataView() {
        this.txtNUmber.setText(this.accountInformation.getBankAccount());
        this.txtName.setText(this.accountInformation.getName());
        this.txtbankName.setText(this.accountInformation.getBankName());
        this.txtverified.setVisibility(this.accountInformation.getVerified().booleanValue() ? 0 : 8);
        ImageUtils.loadAvatar(this, this.accountInformation.getPictureUrl(), this.imgAvatar);
        ArrayList arrayList = new ArrayList();
        arrayList.add(RekInfoFragment.newInstance(this.accountInformation, this.review));
        arrayList.add(RekDisscussionFragment.newInstance(this.discussion));
        this.view_pager.setAdapter(new RekInfoPagerAdapter(arrayList, this, getSupportFragmentManager()));
        this.tab.setupWithViewPager(this.view_pager);
        ((TabLayout.Tab) Objects.requireNonNull(this.tab.getTabAt(0))).setIcon(R.mipmap.info_circle);
        ((TabLayout.Tab) Objects.requireNonNull(this.tab.getTabAt(1))).setIcon(R.mipmap.comments);
        this.tab.post(new Runnable() { // from class: id.co.kredibel.view.rekening.-$$Lambda$RekeningActivity$60C4ktNjyBhFz7kBW5acKJmIPs4
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$renderDataView$1$RekeningActivity();
            }
        });
        this.view_pager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: id.co.kredibel.view.rekening.RekeningActivity.1
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int i) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageSelected(int i) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrolled(int i, float f, int i2) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) RekeningActivity.this.indicator.getLayoutParams();
                layoutParams.leftMargin = (int) ((f + i) * RekeningActivity.this.indicatorWidth);
                RekeningActivity.this.indicator.setLayoutParams(layoutParams);
            }
        });
        this.btnReport.setOnClickListener(new View.OnClickListener() { // from class: id.co.kredibel.view.rekening.-$$Lambda$RekeningActivity$T7sCvteV4YC9ww_KBxUBz3ZPFJo
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.lambda$renderDataView$2$RekeningActivity(view);
            }
        });
        this.btnReview.setOnClickListener(new View.OnClickListener() { // from class: id.co.kredibel.view.rekening.-$$Lambda$RekeningActivity$8ksJUNrjqgGY2vNUN1jh03GApgY
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.lambda$renderDataView$3$RekeningActivity(view);
            }
        });
    }

    public /* synthetic */ void lambda$renderDataView$1$RekeningActivity() {
        this.indicatorWidth = this.tab.getWidth() / this.tab.getTabCount();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.indicator.getLayoutParams();
        layoutParams.width = this.indicatorWidth;
        this.indicator.setLayoutParams(layoutParams);
    }

    public /* synthetic */ void lambda$renderDataView$2$RekeningActivity(View view) {
        Intent intent = new Intent(this, (Class<?>) PostReportActivity.class);
        intent.putExtra("type", Prop.BANK);
        intent.putExtra(Prop.NOMOR, this.accountInformation.getBankAccount());
        intent.putExtra(Prop.NAMA, this.accountInformation.getName());
        intent.putExtra("bankName", this.accountInformation.getBankName());
        startActivityForResult(intent, Prop.POST_REPORT_REQ);
    }

    public /* synthetic */ void lambda$renderDataView$3$RekeningActivity(View view) {
        Intent intent = new Intent(this, (Class<?>) ReviewActivity.class);
        intent.putExtra("type", Prop.BANK);
        intent.putExtra(Prop.NOMOR, this.accountInformation.getBankAccount());
        intent.putExtra(Prop.NAMA, this.accountInformation.getName());
        intent.putExtra("bankName", this.accountInformation.getBankName());
        startActivityForResult(intent, Prop.POST_REVIEW_REQ);
    }

    @Override // id.co.kredibel.view.rekening.RekView
    public void onGetData(CheckRekResponse checkRekResponse) {
        BankData bankData = checkRekResponse.getBankData().get(0);
        this.accountInformation = bankData.getAccountInformation();
        this.review = bankData.getReview();
        this.discussion = bankData.getDiscussion();
        renderDataView();
    }

    @Override // id.co.kredibel.view.base.BaseView
    public void onProgress(boolean z) {
        if (z) {
            this.shimmer_view_container.startShimmer();
        } else {
            this.shimmer_view_container.stopShimmer();
            this.shimmer_view_container.hideShimmer();
        }
    }

    @Override // id.co.kredibel.view.base.BaseView
    public void onError(String str) {
        showMessage(str);
    }

    @Override // id.co.kredibel.view.base.BaseView
    public void onEmpty() {
        showEmptyPage(R.mipmap.ic_empty, R.string.not_found_title, R.string.not_found_message);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.rekPresenter.onDetach();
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
}
