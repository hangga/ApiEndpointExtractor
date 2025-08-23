package id.co.kredibel.view.home.cekphone;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.ButterKnife;
import com.google.android.material.snackbar.Snackbar;
import id.co.kredibel.devel.R;
import id.co.kredibel.model.data.local.EntityBankHistory;
import id.co.kredibel.model.data.local.EntityPhoneHistory;
import id.co.kredibel.view.base.BaseFragment;
import id.co.kredibel.view.home.HomePresenter;
import id.co.kredibel.view.home.HomeView;
import id.co.kredibel.view.phone.PhoneActivity;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class CekPhoneFragment extends BaseFragment implements HomeView {
    private static CekPhoneFragment fragment;
    private CekPhoneHistoryAdapter adapter;
    private Context context;

    @BindView(R.id.edtSearch)
    EditText edtSearch;
    private HomePresenter homePresenter;

    @BindView(R.id.imgDefault)
    ImageView imgDefault;

    @BindView(R.id.imgIcSearch)
    ImageView imgIcSearch;

    @BindView(R.id.relEmpty)
    RelativeLayout relEmpty;

    @BindView(R.id.rvHistoryPhone)
    RecyclerView rvHistoryPhone;

    @BindView(R.id.txtDummyNumber)
    TextView txtDummyNumber;

    @BindView(R.id.txtEmptyTitle)
    TextView txtEmptyTitle;
    private View view;

    @Override // id.co.kredibel.view.home.HomeView
    public void onAddBankHistory(EntityBankHistory entityBankHistory) {
    }

    @Override // id.co.kredibel.view.home.HomeView
    public void onGetBankHistory(List<EntityBankHistory> list) {
    }

    private CekPhoneFragment(Context context) {
        this.context = context;
        if (this.homePresenter == null) {
            this.homePresenter = new HomePresenter();
        }
    }

    public static CekPhoneFragment newInstance(Context context) {
        if (fragment == null) {
            fragment = new CekPhoneFragment(context);
        }
        return fragment;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.homePresenter.onAttach((HomeView) this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.homePresenter.onDetach();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws NoSuchMethodException, SecurityException {
        if (this.view == null) {
            this.view = layoutInflater.inflate(R.layout.fragment_cek_phone, viewGroup, false);
            ButterKnife.bind(this, this.view);
            this.imgDefault.setImageResource(R.mipmap.phone_illustration);
            this.txtDummyNumber.setText(R.string.dummy_phone);
            this.txtEmptyTitle.setText(R.string.cek_phone_penipu);
            initRecycler();
            initAction();
        }
        return this.view;
    }

    private void initAction() {
        this.imgIcSearch.setOnClickListener(new View.OnClickListener() { // from class: id.co.kredibel.view.home.cekphone.-$$Lambda$CekPhoneFragment$o3p9CYkL5M51dG2CJ9KpNHwuWd4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.lambda$initAction$0$CekPhoneFragment(view);
            }
        });
        this.txtDummyNumber.setOnClickListener(new View.OnClickListener() { // from class: id.co.kredibel.view.home.cekphone.-$$Lambda$CekPhoneFragment$grHw5Xtra_D0Md7er7If8GX4Ebo
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.lambda$initAction$1$CekPhoneFragment(view);
            }
        });
    }

    public /* synthetic */ void lambda$initAction$0$CekPhoneFragment(View view) {
        goPhoneActivity(this.edtSearch.getText().toString().trim());
    }

    public /* synthetic */ void lambda$initAction$1$CekPhoneFragment(View view) {
        goPhoneActivity(this.txtDummyNumber.getText().toString().trim());
    }

    private void initRecycler() {
        this.homePresenter.checkHistory(HomePresenter.PHONE);
        this.rvHistoryPhone.setLayoutManager(new LinearLayoutManager(this.context, 1, false));
        this.adapter = new CekPhoneHistoryAdapter(this.context, new ArrayList());
        this.rvHistoryPhone.setAdapter(this.adapter);
    }

    private void goPhoneActivity(String str) {
        if (str.length() == 0) {
            return;
        }
        this.homePresenter.addHistory(HomePresenter.PHONE, str);
        Intent intent = new Intent(this.context, (Class<?>) PhoneActivity.class);
        intent.putExtra("phone", str);
        this.context.startActivity(intent);
    }

    @Override // id.co.kredibel.view.home.HomeView
    public void onAddPhoneHistory(EntityPhoneHistory entityPhoneHistory) {
        this.adapter.addItem(entityPhoneHistory);
    }

    @Override // id.co.kredibel.view.home.HomeView
    public void onGetPhoneHistory(List<EntityPhoneHistory> list) {
        this.relEmpty.setVisibility(list.size() > 0 ? 8 : 0);
        this.adapter.setPhoneHistories(list);
    }

    @Override // id.co.kredibel.view.base.BaseView
    public void onProgress(boolean z) {
        this.imgIcSearch.setEnabled(!z);
    }

    @Override // id.co.kredibel.view.base.BaseView
    public void onError(String str) {
        showMessage(str);
    }

    @Override // id.co.kredibel.view.base.BaseView
    public void onEmpty() {
        showEmptyPage(this.view, R.mipmap.ic_empty, R.string.not_found_title, R.string.not_found_message);
    }

    private void showMessage(String str) {
        Snackbar.make(getActivity().findViewById(android.R.id.content), str, -1).show();
    }
}
