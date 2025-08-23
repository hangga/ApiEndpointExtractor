package id.co.kredibel.utils;

import android.content.Context;
import com.bumptech.glide.Glide;
import de.hdodenhof.circleimageview.CircleImageView;

/* loaded from: classes2.dex */
public class ImageUtils {
    public static void loadAvatar(Context context, String str, CircleImageView circleImageView) {
        Glide.with(context).load(str).centerCrop().into(circleImageView);
    }
}
