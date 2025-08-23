package id.co.kredibel.view.call;

import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.ButterKnife;
import com.wickerlabs.logmanager.LogObject;
import id.co.kredibel.devel.R;
import id.co.kredibel.utils.OnCheckPermission;
import id.co.kredibel.utils.Utils;
import id.co.kredibel.view.MainActivity;
import id.co.kredibel.view.base.BaseFragment;
import id.co.kredibel.view.custom.ViewItemCall;
import java.util.List;

/* loaded from: classes2.dex */
public class CallFragment extends BaseFragment implements CallView {
    private int MYREQUEST = 213;
    private CallPresenter callPresenter;

    @BindView(R.id.logContainer)
    LinearLayout logContainer;
    private MainActivity mainActivity;
    private String[] reqPermissions;
    private View view;

    @Override // id.co.kredibel.view.base.BaseView
    public void onError(String str) {
    }

    public CallFragment() {
        if (this.callPresenter == null) {
            this.callPresenter = new CallPresenter();
        }
    }

    public CallFragment(MainActivity mainActivity) {
        this.mainActivity = mainActivity;
        if (this.callPresenter == null) {
            this.callPresenter = new CallPresenter();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.callPresenter.onAttach((CallView) this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.callPresenter.onDetach();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws NoSuchMethodException, SecurityException {
        if (this.view == null) {
            this.view = layoutInflater.inflate(R.layout.fragment_call, viewGroup, false);
            ButterKnife.bind(this, this.view);
            initAction();
        }
        return this.view;
    }

    private void initAction() {
        retiveData(null);
        this.mainActivity.getImgIcBackSearch().setOnClickListener(new View.OnClickListener() { // from class: id.co.kredibel.view.call.-$$Lambda$CallFragment$VKNOL1YsAqFqPS8Kt6dOwS1qLqQ
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.lambda$initAction$0$CallFragment(view);
            }
        });
        this.mainActivity.getImgIcToolBarSearch().setOnClickListener(new View.OnClickListener() { // from class: id.co.kredibel.view.call.-$$Lambda$CallFragment$a7jlu7S-TYrQ5OAGd0-N8XSPLOQ
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.lambda$initAction$1$CallFragment(view);
            }
        });
        this.mainActivity.getEdtToolBarSearch().setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: id.co.kredibel.view.call.-$$Lambda$CallFragment$B0uRvBdwGCDIUVUHZFb1mietvuI
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return this.f$0.lambda$initAction$2$CallFragment(textView, i, keyEvent);
            }
        });
        this.mainActivity.getEdtToolBarSearch().addTextChangedListener(new TextWatcher() { // from class: id.co.kredibel.view.call.CallFragment.1
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                if (editable.toString().length() == 0) {
                    CallFragment.this.retiveData(null);
                }
            }
        });
    }

    public /* synthetic */ void lambda$initAction$0$CallFragment(View view) {
        this.mainActivity.getEdtToolBarSearch().setText("");
        retiveData(null);
    }

    public /* synthetic */ void lambda$initAction$1$CallFragment(View view) {
        retiveData(this.mainActivity.getEdtToolBarSearch().getText().toString());
    }

    public /* synthetic */ boolean lambda$initAction$2$CallFragment(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 3) {
            return false;
        }
        retiveData(this.mainActivity.getEdtToolBarSearch().getText().toString());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void retiveData(String str) {
        onProgress(false);
        if (!Utils.isHasPermissions(this.mainActivity, new String[]{"android.permission.READ_CALL_LOG", "android.permission.READ_CONTACTS"}, new OnCheckPermission() { // from class: id.co.kredibel.view.call.-$$Lambda$CallFragment$qj9rihy0CWVlObVH4siJ4ZGGDFY
            @Override // id.co.kredibel.utils.OnCheckPermission
            public final void onPermissionNeeded(String[] strArr) {
                this.f$0.lambda$retiveData$3$CallFragment(strArr);
            }
        })) {
            showNeedPermissionPage(this.view, R.mipmap.panggilan_art, R.string.call_log_title, R.string.call_log_des, new View.OnClickListener() { // from class: id.co.kredibel.view.call.-$$Lambda$CallFragment$cOuFs5D_t5JdvvXy5OMiTBWYuAs
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.lambda$retiveData$4$CallFragment(view);
                }
            });
        } else if (str == null) {
            this.callPresenter.getCallLogs(this.mainActivity);
        } else {
            this.callPresenter.searchCall(str);
        }
    }

    public /* synthetic */ void lambda$retiveData$3$CallFragment(String[] strArr) {
        this.reqPermissions = strArr;
    }

    public /* synthetic */ void lambda$retiveData$4$CallFragment(View view) {
        requestPermissions(this.reqPermissions, this.MYREQUEST);
    }

    @Override // id.co.kredibel.view.call.CallView
    public void onGetData(List<LogObject> list) {
        if (list.size() == 0) {
            return;
        }
        this.view.findViewById(R.id.relEmpty).setVisibility(8);
        this.logContainer.removeAllViews();
        for (int i = 0; i < list.size(); i++) {
            this.logContainer.addView(new ViewItemCall(this.mainActivity, list.get(i)));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (i == this.MYREQUEST && iArr.length > 0 && iArr[0] == 0) {
            retiveData(null);
            this.view.findViewById(R.id.relEmpty).setVisibility(8);
        }
    }

    @Override // id.co.kredibel.view.base.BaseView
    public void onProgress(boolean z) {
        Utils.log("CEK-ON_PROGRESS:" + z);
        this.mainActivity.getProgressBar().setVisibility(z ? 0 : 8);
    }

    @Override // id.co.kredibel.view.base.BaseView
    public void onEmpty() {
        showEmptyPage(this.view, R.mipmap.panggilan_art, R.string.not_found_title, R.string.not_found_message);
    }
}
