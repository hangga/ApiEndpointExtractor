package id.co.kredibel.view.base;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import id.co.kredibel.devel.R;

/* loaded from: classes2.dex */
public class BaseActionActivity_ViewBinding implements Unbinder {
    private BaseActionActivity target;

    public BaseActionActivity_ViewBinding(BaseActionActivity baseActionActivity) {
        this(baseActionActivity, baseActionActivity.getWindow().getDecorView());
    }

    public BaseActionActivity_ViewBinding(BaseActionActivity baseActionActivity, View view) {
        this.target = baseActionActivity;
        baseActionActivity.btnBack = (ImageView) Utils.findRequiredViewAsType(view, R.id.btnBack, "field 'btnBack'", ImageView.class);
        baseActionActivity.txtTitle = (TextView) Utils.findRequiredViewAsType(view, R.id.txtTitle, "field 'txtTitle'", TextView.class);
    }

    @Override // butterknife.Unbinder
    public void unbind() {
        BaseActionActivity baseActionActivity = this.target;
        if (baseActionActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.target = null;
        baseActionActivity.btnBack = null;
        baseActionActivity.txtTitle = null;
    }
}
