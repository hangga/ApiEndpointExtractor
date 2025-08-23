package com.skydoves.balloon;

import android.view.View;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BalloonExtension.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u001a\u001d\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u000e\b\u0004\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004H\u0081\b\u001a\u0012\u0010\u0005\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0000\u001a\u00020\u0006\u001a\"\u0010\u0005\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0000\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b\u001a\u0012\u0010\n\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0000\u001a\u00020\u0006\u001a\"\u0010\n\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0000\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b\u001a\u0012\u0010\u000b\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0000\u001a\u00020\u0006\u001a\"\u0010\u000b\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0000\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b\u001a\u0012\u0010\f\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0000\u001a\u00020\u0006\u001a\"\u0010\f\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0000\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b\u001a\u0012\u0010\r\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0000\u001a\u00020\u0006\u001a\"\u0010\r\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0000\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b\u001a\u0012\u0010\u000e\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0000\u001a\u00020\u0006\u001a\"\u0010\u000e\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0000\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b¨\u0006\u000f"}, d2 = {"balloon", "", "Landroid/view/View;", "block", "Lkotlin/Function0;", "showAlignBottom", "Lcom/skydoves/balloon/Balloon;", "xOff", "", "yOff", "showAlignLeft", "showAlignRight", "showAlignTop", "showAsDropDown", "showBalloon", "balloon_release"}, k = 2, mv = {1, 1, 16})
/* loaded from: classes2.dex */
public final class BalloonExtensionKt {
    public static final void balloon(View balloon, final Function0<Unit> block) {
        Intrinsics.checkParameterIsNotNull(balloon, "$this$balloon");
        Intrinsics.checkParameterIsNotNull(block, "block");
        balloon.post(new Runnable() { // from class: com.skydoves.balloon.BalloonExtensionKt.balloon.1
            @Override // java.lang.Runnable
            public final void run() {
                block.invoke();
            }
        });
    }

    public static final void showBalloon(final View showBalloon, final Balloon balloon) {
        Intrinsics.checkParameterIsNotNull(showBalloon, "$this$showBalloon");
        Intrinsics.checkParameterIsNotNull(balloon, "balloon");
        showBalloon.post(new Runnable() { // from class: com.skydoves.balloon.BalloonExtensionKt$showBalloon$$inlined$balloon$1
            @Override // java.lang.Runnable
            public final void run() {
                balloon.show(showBalloon);
            }
        });
    }

    public static final void showBalloon(final View showBalloon, final Balloon balloon, final int i, final int i2) {
        Intrinsics.checkParameterIsNotNull(showBalloon, "$this$showBalloon");
        Intrinsics.checkParameterIsNotNull(balloon, "balloon");
        showBalloon.post(new Runnable() { // from class: com.skydoves.balloon.BalloonExtensionKt$showBalloon$$inlined$balloon$2
            @Override // java.lang.Runnable
            public final void run() {
                balloon.show(showBalloon, i, i2);
            }
        });
    }

    public static final void showAsDropDown(final View showAsDropDown, final Balloon balloon) {
        Intrinsics.checkParameterIsNotNull(showAsDropDown, "$this$showAsDropDown");
        Intrinsics.checkParameterIsNotNull(balloon, "balloon");
        showAsDropDown.post(new Runnable() { // from class: com.skydoves.balloon.BalloonExtensionKt$showAsDropDown$$inlined$balloon$1
            @Override // java.lang.Runnable
            public final void run() {
                balloon.showAsDropDown(showAsDropDown);
            }
        });
    }

    public static final void showAsDropDown(final View showAsDropDown, final Balloon balloon, final int i, final int i2) {
        Intrinsics.checkParameterIsNotNull(showAsDropDown, "$this$showAsDropDown");
        Intrinsics.checkParameterIsNotNull(balloon, "balloon");
        showAsDropDown.post(new Runnable() { // from class: com.skydoves.balloon.BalloonExtensionKt$showAsDropDown$$inlined$balloon$2
            @Override // java.lang.Runnable
            public final void run() {
                balloon.showAsDropDown(showAsDropDown, i, i2);
            }
        });
    }

    public static final void showAlignTop(final View showAlignTop, final Balloon balloon) {
        Intrinsics.checkParameterIsNotNull(showAlignTop, "$this$showAlignTop");
        Intrinsics.checkParameterIsNotNull(balloon, "balloon");
        showAlignTop.post(new Runnable() { // from class: com.skydoves.balloon.BalloonExtensionKt$showAlignTop$$inlined$balloon$1
            @Override // java.lang.Runnable
            public final void run() {
                balloon.showAlignTop(showAlignTop);
            }
        });
    }

    public static final void showAlignTop(final View showAlignTop, final Balloon balloon, final int i, final int i2) {
        Intrinsics.checkParameterIsNotNull(showAlignTop, "$this$showAlignTop");
        Intrinsics.checkParameterIsNotNull(balloon, "balloon");
        showAlignTop.post(new Runnable() { // from class: com.skydoves.balloon.BalloonExtensionKt$showAlignTop$$inlined$balloon$2
            @Override // java.lang.Runnable
            public final void run() {
                balloon.showAlignTop(showAlignTop, i, i2);
            }
        });
    }

    public static final void showAlignBottom(final View showAlignBottom, final Balloon balloon) {
        Intrinsics.checkParameterIsNotNull(showAlignBottom, "$this$showAlignBottom");
        Intrinsics.checkParameterIsNotNull(balloon, "balloon");
        showAlignBottom.post(new Runnable() { // from class: com.skydoves.balloon.BalloonExtensionKt$showAlignBottom$$inlined$balloon$1
            @Override // java.lang.Runnable
            public final void run() {
                balloon.showAlignBottom(showAlignBottom);
            }
        });
    }

    public static final void showAlignBottom(final View showAlignBottom, final Balloon balloon, final int i, final int i2) {
        Intrinsics.checkParameterIsNotNull(showAlignBottom, "$this$showAlignBottom");
        Intrinsics.checkParameterIsNotNull(balloon, "balloon");
        showAlignBottom.post(new Runnable() { // from class: com.skydoves.balloon.BalloonExtensionKt$showAlignBottom$$inlined$balloon$2
            @Override // java.lang.Runnable
            public final void run() {
                balloon.showAlignBottom(showAlignBottom, i, i2);
            }
        });
    }

    public static final void showAlignRight(final View showAlignRight, final Balloon balloon) {
        Intrinsics.checkParameterIsNotNull(showAlignRight, "$this$showAlignRight");
        Intrinsics.checkParameterIsNotNull(balloon, "balloon");
        showAlignRight.post(new Runnable() { // from class: com.skydoves.balloon.BalloonExtensionKt$showAlignRight$$inlined$balloon$1
            @Override // java.lang.Runnable
            public final void run() {
                balloon.showAlignRight(showAlignRight);
            }
        });
    }

    public static final void showAlignRight(final View showAlignRight, final Balloon balloon, final int i, final int i2) {
        Intrinsics.checkParameterIsNotNull(showAlignRight, "$this$showAlignRight");
        Intrinsics.checkParameterIsNotNull(balloon, "balloon");
        showAlignRight.post(new Runnable() { // from class: com.skydoves.balloon.BalloonExtensionKt$showAlignRight$$inlined$balloon$2
            @Override // java.lang.Runnable
            public final void run() {
                balloon.showAlignRight(showAlignRight, i, i2);
            }
        });
    }

    public static final void showAlignLeft(final View showAlignLeft, final Balloon balloon) {
        Intrinsics.checkParameterIsNotNull(showAlignLeft, "$this$showAlignLeft");
        Intrinsics.checkParameterIsNotNull(balloon, "balloon");
        showAlignLeft.post(new Runnable() { // from class: com.skydoves.balloon.BalloonExtensionKt$showAlignLeft$$inlined$balloon$1
            @Override // java.lang.Runnable
            public final void run() {
                balloon.showAlignLeft(showAlignLeft);
            }
        });
    }

    public static final void showAlignLeft(final View showAlignLeft, final Balloon balloon, final int i, final int i2) {
        Intrinsics.checkParameterIsNotNull(showAlignLeft, "$this$showAlignLeft");
        Intrinsics.checkParameterIsNotNull(balloon, "balloon");
        showAlignLeft.post(new Runnable() { // from class: com.skydoves.balloon.BalloonExtensionKt$showAlignLeft$$inlined$balloon$2
            @Override // java.lang.Runnable
            public final void run() {
                balloon.showAlignLeft(showAlignLeft, i, i2);
            }
        });
    }
}
