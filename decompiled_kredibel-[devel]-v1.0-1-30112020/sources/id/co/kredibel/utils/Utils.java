package id.co.kredibel.utils;

import android.accounts.AccountManager;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Environment;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.google.android.gms.common.api.ApiException;
import com.google.android.material.snackbar.Snackbar;
import com.skydoves.balloon.ArrowOrientation;
import com.skydoves.balloon.Balloon;
import com.skydoves.balloon.BalloonAnimation;
import com.skydoves.balloon.OnBalloonClickListener;
import id.co.kredibel.devel.R;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class Utils {
    private static String[] mBulan = {"Januari", "Februari", "Maret", "April", "Mei", "Juni", "Juli", "Agustus", "Sepember", "Oktober", "Nopember", "Desember"};

    static /* synthetic */ void lambda$showBallon$0(View view) {
    }

    public static void log(String str) {
    }

    public static int getGoogleAccountCount(Context context) {
        return AccountManager.get(context).getAccountsByType("com.google").length;
    }

    public static String reformatDate(String str) throws NumberFormatException {
        try {
            String strSubstring = str.substring(0, 4);
            int i = Integer.parseInt(str.substring(5, 7).replace("0", ""));
            return str.substring(8, 10) + " " + mBulan[i - 1] + " " + strSubstring + ", " + str.substring(11, 16);
        } catch (Exception unused) {
            return str;
        }
    }

    public static boolean isHasPermissions(Context context, String[] strArr, OnCheckPermission onCheckPermission) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            if (ContextCompat.checkSelfPermission(context, str) != 0) {
                arrayList.add(str);
                log("UN-GRANTED:" + str);
            }
        }
        log("UN-GRANTED:" + arrayList.size());
        onCheckPermission.onPermissionNeeded((String[]) arrayList.toArray(new String[0]));
        return arrayList.size() == 0;
    }

    public static boolean isHasPermission(Context context, String str) {
        try {
            return ContextCompat.checkSelfPermission(context, str) == 0;
        } catch (Exception unused) {
            return false;
        }
    }

    public static JSONObject getJsonAssets(Context context, String str) throws IOException {
        try {
            InputStream inputStreamOpen = context.getAssets().open(str);
            byte[] bArr = new byte[inputStreamOpen.available()];
            inputStreamOpen.read(bArr);
            inputStreamOpen.close();
            return new JSONObject(new String(bArr, StandardCharsets.UTF_8));
        } catch (IOException | JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static File createImageFile(Context context) throws IOException {
        File fileCreateTempFile = File.createTempFile("JPEG_" + new SimpleDateFormat("yyyyMMddHHmmss").format(new Date()) + "_", ".jpg", context.getExternalFilesDir(Environment.DIRECTORY_PICTURES));
        fileCreateTempFile.mkdirs();
        return fileCreateTempFile;
    }

    public static void showBallon(Context context, View view, String str) {
        new Balloon.Builder(context).setArrowSize(10).setArrowOrientation(ArrowOrientation.BOTTOM).setArrowVisible(true).setAutoDismissDuration(1000L).setWidthRatio(0.9f).setHeight(65).setTextSize(15.0f).setArrowPosition(0.62f).setCornerRadius(4.0f).setAlpha(0.9f).setText(str).setTextColor(ContextCompat.getColor(context, R.color.white)).setBackgroundColor(ContextCompat.getColor(context, R.color.color_red_material_dark)).setOnBalloonClickListener(new OnBalloonClickListener() { // from class: id.co.kredibel.utils.-$$Lambda$Utils$WvnevRaifNL3HRDmFczZIlD3yFs
            @Override // com.skydoves.balloon.OnBalloonClickListener
            public final void onBalloonClick(View view2) {
                Utils.lambda$showBallon$0(view2);
            }
        }).setBalloonAnimation(BalloonAnimation.FADE).build().show(view);
    }

    public static void googleErrorHandling(final Context context, View view, ApiException apiException) {
        log("LOGIN-GOOGLE-NYA:" + apiException.getCause());
        log("LOGIN-GOOGLE-NYA:" + apiException.getStatusCode());
        log("LOGIN-GOOGLE-NYA:" + apiException.getLocalizedMessage());
        log("LOGIN-GOOGLE-NYA:" + apiException.getMessage());
        log("LOGIN-GOOGLE-NYA:" + apiException.getStackTrace().toString());
        if (apiException.getStatusCode() == 12501 && Build.BRAND.toLowerCase().contains("xiaomi")) {
            Snackbar.make(view, R.string.check_your_account, 0).setAction(R.string.settings, new View.OnClickListener() { // from class: id.co.kredibel.utils.Utils.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    context.startActivity(new Intent("android.settings.SYNC_SETTINGS"));
                }
            }).show();
        }
    }
}
