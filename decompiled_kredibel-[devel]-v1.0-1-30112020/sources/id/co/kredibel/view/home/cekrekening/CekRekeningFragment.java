package id.co.kredibel.view.home.cekrekening;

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
import id.co.kredibel.view.MainActivity;
import id.co.kredibel.view.base.BaseFragment;
import id.co.kredibel.view.home.HomePresenter;
import id.co.kredibel.view.home.HomeView;
import id.co.kredibel.view.rekening.RekeningActivity;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* loaded from: classes2.dex */
public class CekRekeningFragment extends BaseFragment implements HomeView {
    private static CekRekeningFragment fragment;
    private CekRekeningHistoryAdapter adapter;
    private Context context;

    @BindView(R.id.edtSearch)
    EditText edtSearch;
    private HomePresenter homePresenter;

    @BindView(R.id.imgIcSearch)
    ImageView imgIcSearch;

    @BindView(R.id.relEmpty)
    RelativeLayout relEmpty;

    @BindView(R.id.rvHistoryBank)
    RecyclerView rvHistoryBank;

    @BindView(R.id.txtDummyNumber)
    TextView txtDummyNumber;
    private View view;

    @Override // id.co.kredibel.view.home.HomeView
    public void onAddPhoneHistory(EntityPhoneHistory entityPhoneHistory) {
    }

    @Override // id.co.kredibel.view.home.HomeView
    public void onGetPhoneHistory(List<EntityPhoneHistory> list) {
    }

    public CekRekeningFragment() {
    }

    private CekRekeningFragment(Context context) {
        this.context = context;
        if (this.homePresenter == null) {
            this.homePresenter = new HomePresenter();
        }
    }

    public static CekRekeningFragment newInstance(Context context) {
        if (fragment == null) {
            fragment = new CekRekeningFragment(context);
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
            this.view = layoutInflater.inflate(R.layout.fragment_cek_rekening, viewGroup, false);
            ButterKnife.bind(this, this.view);
            this.txtDummyNumber.setText(getString(R.string.dummy_rek));
            initRecycler();
            initAction();
        }
        return this.view;
    }

    private void initAction() {
        this.imgIcSearch.setOnClickListener(new View.OnClickListener() { // from class: id.co.kredibel.view.home.cekrekening.-$$Lambda$CekRekeningFragment$9mYm2uMAeJs2ZkGuJYXa16yTMwU
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.lambda$initAction$0$CekRekeningFragment(view);
            }
        });
        this.txtDummyNumber.setOnClickListener(new View.OnClickListener() { // from class: id.co.kredibel.view.home.cekrekening.-$$Lambda$CekRekeningFragment$TzinF7WzC8BfqZilSqmmvaEs8Kw
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.lambda$initAction$1$CekRekeningFragment(view);
            }
        });
    }

    public /* synthetic */ void lambda$initAction$0$CekRekeningFragment(View view) {
        goRekActivity(this.edtSearch.getText().toString().trim());
    }

    public /* synthetic */ void lambda$initAction$1$CekRekeningFragment(View view) {
        goRekActivity(this.txtDummyNumber.getText().toString().trim());
    }

    private void initRecycler() {
        this.homePresenter.checkHistory(HomePresenter.BANK);
        this.rvHistoryBank.setLayoutManager(new LinearLayoutManager(this.context, 1, false));
        this.adapter = new CekRekeningHistoryAdapter(new ArrayList());
        this.rvHistoryBank.setAdapter(this.adapter);
    }

    private void goRekActivity(String str) {
        if (str.length() == 0) {
            return;
        }
        this.homePresenter.addHistory(HomePresenter.BANK, str);
        Intent intent = new Intent(this.context, (Class<?>) RekeningActivity.class);
        intent.putExtra("norek", str);
        this.context.startActivity(intent);
    }

    @Override // id.co.kredibel.view.home.HomeView
    public void onAddBankHistory(EntityBankHistory entityBankHistory) {
        this.adapter.addItem(entityBankHistory);
    }

    @Override // id.co.kredibel.view.home.HomeView
    public void onGetBankHistory(List<EntityBankHistory> list) {
        this.relEmpty.setVisibility(list.size() > 0 ? 8 : 0);
        this.adapter.setBankHistories(list);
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
        Snackbar.make(((MainActivity) Objects.requireNonNull((MainActivity) this.context)).findViewById(android.R.id.content), str, -1).show();
    }
}
