package id.co.kredibel.view.phone;

import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager.widget.ViewPager;
import butterknife.BindView;
import butterknife.ButterKnife;
import com.bumptech.glide.Glide;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.google.android.material.tabs.TabLayout;
import de.hdodenhof.circleimageview.CircleImageView;
import id.co.kredibel.devel.R;
import id.co.kredibel.model.data.remote.response.phone.CheckNumberResponse;
import id.co.kredibel.model.data.remote.response.phone.PhoneData;
import id.co.kredibel.model.parcels.User;
import id.co.kredibel.model.services.Session;
import id.co.kredibel.utils.Prop;
import id.co.kredibel.utils.Utils;
import id.co.kredibel.view.base.BaseActionActivity;
import id.co.kredibel.view.reports.PostReportActivity;
import id.co.kredibel.view.reviews.ReviewActivity;
import java.util.Objects;

/* loaded from: classes2.dex */
public class PhoneActivity extends BaseActionActivity implements PhoneView {
    private final int MYREQUEST = 213;

    @BindView(R.id.btnCall)
    ImageView btnCall;

    @BindView(R.id.btnReport)
    Button btnReport;

    @BindView(R.id.btnReview)
    Button btnReview;
    String curentPhoneNumber;
    String deviceDisplayName;

    @BindView(R.id.imgPhoneAvatar)
    CircleImageView imgPhoneAvatar;

    @BindView(R.id.indicator)
    View indicator;
    private String name;
    private String phone;
    PhonePresenter phonePresenter;
    String photo;

    @BindView(R.id.shimmer_view_container)
    ShimmerFrameLayout shimmer_view_container;

    @BindView(R.id.tab)
    TabLayout tab;

    @BindView(R.id.txtInitial)
    TextView txtInitial;

    @BindView(R.id.txtNUmber)
    TextView txtNUmber;

    @BindView(R.id.txtName)
    TextView txtName;

    @BindView(R.id.txtverified)
    TextView txtverified;

    @BindView(R.id.view_pager)
    ViewPager view_pager;

    @Override // id.co.kredibel.view.base.BaseActionActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_phone_info);
        ButterKnife.bind(this);
        initToolbar(getString(R.string.cek_phone), new View.OnClickListener() { // from class: id.co.kredibel.view.phone.-$$Lambda$PhoneActivity$XVtiE7Q8Yl2m41riGECkh-0Eepg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.lambda$onCreate$0$PhoneActivity(view);
            }
        });
        this.phone = getIntent().getStringExtra(Prop.PHONE_NUMBER);
        this.deviceDisplayName = getIntent().getStringExtra(Prop.DISPLAY_NAME);
        this.photo = getIntent().getStringExtra(Prop.PHOTO_URL);
        this.phonePresenter = new PhonePresenter(this);
        this.phonePresenter.cekPhone(this, ((User) Objects.requireNonNull(Session.getUser())).getToken(), this.phone);
    }

    public /* synthetic */ void lambda$onCreate$0$PhoneActivity(View view) {
        finish();
    }

    void phoneCall() {
        Intent intent = new Intent("android.intent.action.CALL");
        intent.setData(Uri.fromParts("tel", this.curentPhoneNumber, null));
        startActivity(intent);
    }

    void renderLocalData() {
        TextView textView = this.txtName;
        String str = this.deviceDisplayName;
        textView.setText((str == null || str.length() <= 0) ? "" : this.deviceDisplayName);
        String str2 = this.photo;
        if (str2 != null && str2.length() > 0) {
            Glide.with((FragmentActivity) this).load(this.photo).into(this.imgPhoneAvatar);
            this.txtInitial.setVisibility(4);
        } else {
            this.txtInitial.setVisibility(0);
            this.txtInitial.setText(this.deviceDisplayName.length() != 0 ? this.deviceDisplayName.substring(0, 1) : "");
        }
        this.txtNUmber.setText(this.phone);
    }

    private void renderRemoteDataView(CheckNumberResponse checkNumberResponse) {
        final PhoneData phoneData = checkNumberResponse.getPhoneData();
        this.curentPhoneNumber = checkNumberResponse.getPhoneData().getPhoneNumber();
        try {
            if (this.deviceDisplayName != null && this.deviceDisplayName.length() > 0) {
                this.name = this.deviceDisplayName;
            } else {
                this.name = phoneData.getName();
            }
            this.txtName.setText(this.name);
        } catch (Exception unused) {
        }
        String str = this.photo;
        if (str != null && str.length() > 0) {
            Glide.with((FragmentActivity) this).load(this.photo).into(this.imgPhoneAvatar);
            this.txtInitial.setVisibility(4);
        } else {
            this.txtInitial.setVisibility(0);
            this.txtInitial.setText(this.name.length() == 0 ? "" : this.name.substring(0, 1));
        }
        this.txtNUmber.setText(this.curentPhoneNumber);
        this.btnCall.setOnClickListener(new View.OnClickListener() { // from class: id.co.kredibel.view.phone.-$$Lambda$PhoneActivity$60LrdIkHPVgg2lDriYCpbYObUug
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.lambda$renderRemoteDataView$1$PhoneActivity(view);
            }
        });
        this.btnReport.setOnClickListener(new View.OnClickListener() { // from class: id.co.kredibel.view.phone.-$$Lambda$PhoneActivity$WJww_ShqA07hGwsH28nnzdM1bjY
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.lambda$renderRemoteDataView$2$PhoneActivity(view);
            }
        });
        this.btnReview.setOnClickListener(new View.OnClickListener() { // from class: id.co.kredibel.view.phone.-$$Lambda$PhoneActivity$1cLstS2kHT0nIa0e1gVaavCMfzw
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.lambda$renderRemoteDataView$3$PhoneActivity(phoneData, view);
            }
        });
    }

    public /* synthetic */ void lambda$renderRemoteDataView$1$PhoneActivity(View view) {
        if (Utils.isHasPermission(this, "android.permission.CALL_PHONE")) {
            phoneCall();
        } else if (Build.VERSION.SDK_INT >= 23) {
            requestPermissions(new String[]{"android.permission.CALL_PHONE"}, 213);
        }
    }

    public /* synthetic */ void lambda$renderRemoteDataView$2$PhoneActivity(View view) {
        Intent intent = new Intent(this, (Class<?>) PostReportActivity.class);
        intent.putExtra("type", Prop.PHONE);
        intent.putExtra(Prop.NOMOR, this.phone);
        intent.putExtra(Prop.NAMA, this.name);
        startActivityForResult(intent, Prop.POST_REPORT_REQ);
    }

    public /* synthetic */ void lambda$renderRemoteDataView$3$PhoneActivity(PhoneData phoneData, View view) {
        Intent intent = new Intent(this, (Class<?>) ReviewActivity.class);
        intent.putExtra("type", Prop.PHONE);
        intent.putExtra(Prop.NOMOR, this.phone);
        intent.putExtra(Prop.NAMA, phoneData.getName());
        startActivityForResult(intent, Prop.POST_REVIEW_REQ);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity, androidx.core.app.ActivityCompat.OnRequestPermissionsResultCallback
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (i == 213 && iArr.length > 0 && iArr[0] == 0) {
            phoneCall();
        }
    }

    @Override // id.co.kredibel.view.phone.PhoneView
    public void onGetData(CheckNumberResponse checkNumberResponse) {
        renderRemoteDataView(checkNumberResponse);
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
        if (str.contains("401")) {
            renderLocalData();
        } else {
            showMessage(str);
        }
    }

    @Override // id.co.kredibel.view.base.BaseView
    public void onEmpty() {
        showEmptyPage(R.mipmap.ic_empty, R.string.not_found_title, R.string.not_found_message);
    }
}
