package id.co.kredibel.view;

import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import id.co.kredibel.devel.R;

/* loaded from: classes2.dex */
public class MainActivity_ViewBinding implements Unbinder {
    private MainActivity target;

    public MainActivity_ViewBinding(MainActivity mainActivity) {
        this(mainActivity, mainActivity.getWindow().getDecorView());
    }

    public MainActivity_ViewBinding(MainActivity mainActivity, View view) {
        this.target = mainActivity;
        mainActivity.bottomNav = (BottomNavigationView) Utils.findRequiredViewAsType(view, R.id.bottomNav, "field 'bottomNav'", BottomNavigationView.class);
        mainActivity.appBar = (AppBarLayout) Utils.findRequiredViewAsType(view, R.id.appBar, "field 'appBar'", AppBarLayout.class);
        mainActivity.progressBar = (ProgressBar) Utils.findRequiredViewAsType(view, R.id.progressBar, "field 'progressBar'", ProgressBar.class);
        mainActivity.fragment_container = (NestedScrollView) Utils.findRequiredViewAsType(view, R.id.fragment_container, "field 'fragment_container'", NestedScrollView.class);
        mainActivity.relSearchBoxToolBar = (RelativeLayout) Utils.findRequiredViewAsType(view, R.id.relSearchBoxToolBar, "field 'relSearchBoxToolBar'", RelativeLayout.class);
        mainActivity.edtToolBarSearch = (EditText) Utils.findRequiredViewAsType(view, R.id.edtToolBarSearch, "field 'edtToolBarSearch'", EditText.class);
        mainActivity.imgIcToolBarSearch = (ImageView) Utils.findRequiredViewAsType(view, R.id.imgIcToolBarSearch, "field 'imgIcToolBarSearch'", ImageView.class);
        mainActivity.imgIcBackSearch = (ImageView) Utils.findRequiredViewAsType(view, R.id.imgIcBackSearch, "field 'imgIcBackSearch'", ImageView.class);
        mainActivity.fabMain = (FloatingActionButton) Utils.findRequiredViewAsType(view, R.id.fabMain, "field 'fabMain'", FloatingActionButton.class);
        mainActivity.fabBank = (FloatingActionButton) Utils.findRequiredViewAsType(view, R.id.fabBank, "field 'fabBank'", FloatingActionButton.class);
        mainActivity.fabPhone = (FloatingActionButton) Utils.findRequiredViewAsType(view, R.id.fabPhone, "field 'fabPhone'", FloatingActionButton.class);
        mainActivity.txtFabPhone = (TextView) Utils.findRequiredViewAsType(view, R.id.txtFabPhone, "field 'txtFabPhone'", TextView.class);
        mainActivity.txtFabBank = (TextView) Utils.findRequiredViewAsType(view, R.id.txtFabBank, "field 'txtFabBank'", TextView.class);
        mainActivity.relFab = (RelativeLayout) Utils.findRequiredViewAsType(view, R.id.relFab, "field 'relFab'", RelativeLayout.class);
    }

    @Override // butterknife.Unbinder
    public void unbind() {
        MainActivity mainActivity = this.target;
        if (mainActivity == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.target = null;
        mainActivity.bottomNav = null;
        mainActivity.appBar = null;
        mainActivity.progressBar = null;
        mainActivity.fragment_container = null;
        mainActivity.relSearchBoxToolBar = null;
        mainActivity.edtToolBarSearch = null;
        mainActivity.imgIcToolBarSearch = null;
        mainActivity.imgIcBackSearch = null;
        mainActivity.fabMain = null;
        mainActivity.fabBank = null;
        mainActivity.fabPhone = null;
        mainActivity.txtFabPhone = null;
        mainActivity.txtFabBank = null;
        mainActivity.relFab = null;
    }
}
