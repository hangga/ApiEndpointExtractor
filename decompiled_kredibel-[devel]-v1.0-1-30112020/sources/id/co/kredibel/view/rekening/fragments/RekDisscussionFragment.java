package id.co.kredibel.view.rekening.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import butterknife.BindView;
import butterknife.ButterKnife;
import id.co.kredibel.devel.R;
import id.co.kredibel.model.data.remote.response.bank.Discussion;
import id.co.kredibel.view.custom.ViewItemDiskusi;

/* loaded from: classes2.dex */
public class RekDisscussionFragment extends Fragment {
    static RekDisscussionFragment rekDisscussionFragment;
    private Discussion discussion;

    @BindView(R.id.discussionContainer)
    LinearLayout discussionContainer;

    public static RekDisscussionFragment newInstance(Discussion discussion) {
        if (rekDisscussionFragment == null) {
            rekDisscussionFragment = new RekDisscussionFragment();
        }
        Bundle bundle = new Bundle();
        bundle.putParcelable("discussion", discussion);
        rekDisscussionFragment.setArguments(bundle);
        return rekDisscussionFragment;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getArguments() != null) {
            this.discussion = (Discussion) getArguments().getParcelable("discussion");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws NoSuchMethodException, SecurityException {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_rek_disscussion, viewGroup, false);
        ButterKnife.bind(this, viewInflate);
        renderView();
        return viewInflate;
    }

    void renderView() {
        for (int i = 0; i < this.discussion.getCountAll().intValue(); i++) {
            this.discussionContainer.addView(new ViewItemDiskusi(getContext(), this.discussion.getDiscussions().get(i)));
        }
    }
}
