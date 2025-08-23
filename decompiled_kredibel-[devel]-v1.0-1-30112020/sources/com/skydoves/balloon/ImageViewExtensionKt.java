package com.skydoves.balloon;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.widget.ImageViewCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ImageViewExtension.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0000¨\u0006\u0005"}, d2 = {"applyIconForm", "", "Landroidx/appcompat/widget/AppCompatImageView;", "iconForm", "Lcom/skydoves/balloon/IconForm;", "balloon_release"}, k = 2, mv = {1, 1, 16})
/* loaded from: classes2.dex */
public final class ImageViewExtensionKt {
    public static final void applyIconForm(AppCompatImageView applyIconForm, IconForm iconForm) {
        Intrinsics.checkParameterIsNotNull(applyIconForm, "$this$applyIconForm");
        Intrinsics.checkParameterIsNotNull(iconForm, "iconForm");
        Drawable drawable = iconForm.getDrawable();
        if (drawable != null) {
            applyIconForm.setImageDrawable(drawable);
            ImageViewCompat.setImageTintList(applyIconForm, ColorStateList.valueOf(iconForm.getIconColor()));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iconForm.getIconSize(), iconForm.getIconSize());
            layoutParams.setMargins(0, 0, iconForm.getIconSpace(), 0);
            applyIconForm.setLayoutParams(layoutParams);
            ViewExtensionKt.visible(applyIconForm, true);
        }
    }
}
