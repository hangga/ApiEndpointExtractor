package id.co.kredibel.view.rekening.fragments;

import android.view.View;
import android.widget.LinearLayout;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import id.co.kredibel.devel.R;

/* loaded from: classes2.dex */
public class RekDisscussionFragment_ViewBinding implements Unbinder {
    private RekDisscussionFragment target;

    public RekDisscussionFragment_ViewBinding(RekDisscussionFragment rekDisscussionFragment, View view) {
        this.target = rekDisscussionFragment;
        rekDisscussionFragment.discussionContainer = (LinearLayout) Utils.findRequiredViewAsType(view, R.id.discussionContainer, "field 'discussionContainer'", LinearLayout.class);
    }

    @Override // butterknife.Unbinder
    public void unbind() {
        RekDisscussionFragment rekDisscussionFragment = this.target;
        if (rekDisscussionFragment == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.target = null;
        rekDisscussionFragment.discussionContainer = null;
    }
}
