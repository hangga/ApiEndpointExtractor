package com.skydoves.balloon;

import android.graphics.Typeface;
import android.widget.TextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TextViewExtension.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0000¨\u0006\u0005"}, d2 = {"applyTextForm", "", "Landroid/widget/TextView;", "textForm", "Lcom/skydoves/balloon/TextForm;", "balloon_release"}, k = 2, mv = {1, 1, 16})
/* loaded from: classes2.dex */
public final class TextViewExtensionKt {
    public static final void applyTextForm(TextView applyTextForm, TextForm textForm) {
        Intrinsics.checkParameterIsNotNull(applyTextForm, "$this$applyTextForm");
        Intrinsics.checkParameterIsNotNull(textForm, "textForm");
        applyTextForm.setText(textForm.getText());
        applyTextForm.setTextSize(textForm.getTextSize());
        applyTextForm.setTextColor(textForm.getTextColor());
        Typeface textTypeface = textForm.getTextTypeface();
        if (textTypeface != null) {
            applyTextForm.setTypeface(textTypeface);
        } else {
            applyTextForm.setTypeface(applyTextForm.getTypeface(), textForm.getTextStyle());
        }
    }
}
