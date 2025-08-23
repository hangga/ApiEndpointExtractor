package id.co.kredibel.view.base;

import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.FileProvider;
import butterknife.BindView;
import com.google.android.material.snackbar.Snackbar;
import id.co.kredibel.devel.R;
import id.co.kredibel.utils.FileCompressor;
import id.co.kredibel.utils.OnCheckPermission;
import id.co.kredibel.utils.Utils;
import java.io.File;
import java.io.IOException;
import java.util.List;

/* loaded from: classes2.dex */
public class BaseActionActivity extends AppCompatActivity {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static int PERMISSION_REQ_CAMERA = 1;
    public static int PERMISSION_REQ_INTERNAL_STORAGE = 2;
    public static int PICK_CAMERA = 13;
    public static int PICK_GALLERY = 12;

    @BindView(R.id.btnBack)
    ImageView btnBack;
    public File camerafile;
    public FileCompressor mCompressor;
    public String[] permissionsNeeded;

    @BindView(R.id.txtTitle)
    TextView txtTitle;

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_base_action);
    }

    public void initToolbar(String str, View.OnClickListener onClickListener) {
        this.txtTitle.setText(str);
        this.btnBack.setOnClickListener(onClickListener);
    }

    public void showMessage(String str) {
        Snackbar.make(findViewById(android.R.id.content), str, -1).show();
    }

    public void showEmptyPage(int i, int i2, int i3) {
        findViewById(R.id.relEmpty).setVisibility(0);
        ((ImageView) findViewById(R.id.imgDefault)).setImageResource(i);
        ((TextView) findViewById(R.id.txtEmptyTitle)).setText(i2);
        ((TextView) findViewById(R.id.txtEmptyDes)).setText(i3);
    }

    public ArrayAdapter createAdapter(int i) {
        return new ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, getResources().getStringArray(i));
    }

    public ArrayAdapter createAdapter(List<String> list) {
        return new ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, list);
    }

    public String getRealPathFromUri(Uri uri) {
        Cursor cursorQuery = null;
        try {
            cursorQuery = getContentResolver().query(uri, new String[]{"_data"}, null, null, null);
            int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow("_data");
            cursorQuery.moveToFirst();
            return cursorQuery.getString(columnIndexOrThrow);
        } finally {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        }
    }

    public void takeGallery(Context context) {
        if (!Utils.isHasPermissions(context, new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"}, new OnCheckPermission() { // from class: id.co.kredibel.view.base.-$$Lambda$BaseActionActivity$Bg4YeCSzFYTca8R9bC1x1_5Ct-4
            @Override // id.co.kredibel.utils.OnCheckPermission
            public final void onPermissionNeeded(String[] strArr) {
                this.f$0.lambda$takeGallery$0$BaseActionActivity(strArr);
            }
        })) {
            if (Build.VERSION.SDK_INT >= 23) {
                Utils.log("CEK-DISINI:OnPermissionNeeded():M");
                requestPermissions(this.permissionsNeeded, PERMISSION_REQ_INTERNAL_STORAGE);
                return;
            }
            return;
        }
        startActivityForResult(new Intent("android.intent.action.PICK", MediaStore.Images.Media.EXTERNAL_CONTENT_URI), PICK_GALLERY);
    }

    public /* synthetic */ void lambda$takeGallery$0$BaseActionActivity(String[] strArr) {
        Utils.log("CEK-DISINI:OnPermissionNeeded()");
        this.permissionsNeeded = strArr;
    }

    public void takeCamera() {
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        if (intent.resolveActivity(getPackageManager()) != null) {
            File fileCreateImageFile = null;
            try {
                fileCreateImageFile = Utils.createImageFile(this);
            } catch (IOException e) {
                e.printStackTrace();
            }
            if (fileCreateImageFile != null) {
                Uri uriForFile = FileProvider.getUriForFile(this, "id.co.kredibel.devel.provider", fileCreateImageFile);
                this.camerafile = fileCreateImageFile;
                intent.putExtra("output", uriForFile);
                startActivityForResult(intent, PICK_CAMERA);
            }
        }
    }
}
