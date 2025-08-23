package id.co.kredibel.view.contact;

import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.ButterKnife;
import com.github.tamir7.contacts.Contact;
import id.co.kredibel.devel.R;
import id.co.kredibel.utils.Utils;
import id.co.kredibel.view.MainActivity;
import id.co.kredibel.view.base.BaseFragment;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class ContactFragment extends BaseFragment implements ContactView {
    private ContactAdapter contactAdapter;
    private ContactPresenter contactPresenter;
    private MainActivity mainActivity;

    @BindView(R.id.rvContact)
    RecyclerView rvContact;
    private View view;
    private List<Contact> contacts = new ArrayList();
    private final SectionCallback sectionCallback = new SectionCallback() { // from class: id.co.kredibel.view.contact.ContactFragment.1
        @Override // id.co.kredibel.view.contact.SectionCallback
        public boolean isSection(int i) {
            return i == 0 || ((Contact) ContactFragment.this.contacts.get(i)).getDisplayName().charAt(0) != ((Contact) ContactFragment.this.contacts.get(i - 1)).getDisplayName().charAt(0);
        }

        @Override // id.co.kredibel.view.contact.SectionCallback
        public CharSequence getSectionHeader(int i) {
            return ((Contact) ContactFragment.this.contacts.get(i)).getDisplayName().subSequence(0, 1);
        }
    };
    private final int MYREQUEST = 213;

    @Override // id.co.kredibel.view.base.BaseView
    public void onError(String str) {
    }

    public ContactFragment() {
        if (this.contactPresenter == null) {
            this.contactPresenter = new ContactPresenter();
        }
    }

    public ContactFragment(MainActivity mainActivity) {
        this.mainActivity = mainActivity;
        if (this.contactPresenter == null) {
            this.contactPresenter = new ContactPresenter();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.contactPresenter.onAttach((ContactView) this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.contactPresenter.onDetach();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void retriveData(String str) {
        if (!Utils.isHasPermission(this.mainActivity, "android.permission.READ_CONTACTS")) {
            showNeedPermissionPage(this.view, R.mipmap.panggilan_art, R.string.contact_title, R.string.contact_title, new View.OnClickListener() { // from class: id.co.kredibel.view.contact.-$$Lambda$ContactFragment$pAAX1lKzevM-gnOjKdWvD0B0W50
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.lambda$retriveData$0$ContactFragment(view);
                }
            });
        } else if (str == null) {
            this.contactPresenter.getContact();
        } else {
            this.contactPresenter.searchContact(str);
        }
    }

    public /* synthetic */ void lambda$retriveData$0$ContactFragment(View view) {
        requestPermissions(new String[]{"android.permission.READ_CONTACTS"}, 213);
    }

    private void initAction() {
        this.mainActivity.getImgIcBackSearch().setOnClickListener(new View.OnClickListener() { // from class: id.co.kredibel.view.contact.-$$Lambda$ContactFragment$8tmK5ao5KPjZYGpHEMvNd0cCvxQ
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.lambda$initAction$1$ContactFragment(view);
            }
        });
        this.mainActivity.getEdtToolBarSearch().setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: id.co.kredibel.view.contact.-$$Lambda$ContactFragment$Rrc8r0lJfegks0sLuvaUk7dNREA
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return this.f$0.lambda$initAction$2$ContactFragment(textView, i, keyEvent);
            }
        });
        this.mainActivity.getEdtToolBarSearch().addTextChangedListener(new TextWatcher() { // from class: id.co.kredibel.view.contact.ContactFragment.2
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                if (editable.toString().length() == 0) {
                    ContactFragment.this.retriveData("");
                }
            }
        });
        this.mainActivity.getImgIcToolBarSearch().setOnClickListener(new View.OnClickListener() { // from class: id.co.kredibel.view.contact.-$$Lambda$ContactFragment$ZyoOCju-kLx7ALfaf2qusKNKjnw
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.lambda$initAction$3$ContactFragment(view);
            }
        });
        final LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.mainActivity, 1, false);
        this.rvContact.setLayoutManager(linearLayoutManager);
        this.contactAdapter = new ContactAdapter(this.contacts);
        this.rvContact.setAdapter(this.contactAdapter);
        this.rvContact.addItemDecoration(new ContactItemDecoration(getResources().getDimensionPixelSize(R.dimen.sticky_height), true, this.sectionCallback));
        this.rvContact.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: id.co.kredibel.view.contact.ContactFragment.3
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                super.onScrolled(recyclerView, i, i2);
                Utils.log("TOP-DAB:" + linearLayoutManager.findFirstVisibleItemPosition() + linearLayoutManager.getChildCount());
            }
        });
        retriveData(null);
    }

    public /* synthetic */ void lambda$initAction$1$ContactFragment(View view) {
        if (this.mainActivity.getEdtToolBarSearch().getText().toString().length() > 0) {
            this.mainActivity.getEdtToolBarSearch().setText("");
            retriveData(null);
        }
    }

    public /* synthetic */ boolean lambda$initAction$2$ContactFragment(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 3) {
            return false;
        }
        retriveData(this.mainActivity.getEdtToolBarSearch().getText().toString());
        return true;
    }

    public /* synthetic */ void lambda$initAction$3$ContactFragment(View view) {
        retriveData(this.mainActivity.getEdtToolBarSearch().getText().toString());
    }

    @Override // androidx.fragment.app.Fragment
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (i == 213) {
            retriveData(null);
            this.view.findViewById(R.id.relEmpty).setVisibility(8);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws NoSuchMethodException, SecurityException {
        if (this.view == null) {
            this.view = layoutInflater.inflate(R.layout.fragment_contact, viewGroup, false);
            ButterKnife.bind(this, this.view);
            initAction();
        }
        return this.view;
    }

    @Override // id.co.kredibel.view.contact.ContactView
    public void onGetData(List<Contact> list) {
        this.view.findViewById(R.id.relEmpty).setVisibility(8);
        this.contacts = list;
        if (list.size() > 0) {
            for (int i = 0; i < list.size(); i++) {
                Utils.log("CEK-SEARCH:GetData():" + list.get(i).getDisplayName());
            }
        }
        this.contactAdapter.setContacts(list);
        this.contactAdapter.notifyDataSetChanged();
    }

    @Override // id.co.kredibel.view.base.BaseView
    public void onProgress(boolean z) {
        this.mainActivity.getProgressBar().setVisibility(z ? 0 : 8);
    }

    @Override // id.co.kredibel.view.base.BaseView
    public void onEmpty() {
        showEmptyPage(this.view, R.mipmap.ic_empty, R.string.not_found_title, R.string.not_found_message);
    }
}
