package com.skydoves.balloon;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.os.Build;
import android.view.View;
import android.view.ViewAnimationUtils;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ViewExtension.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0001\u001a\u001a\u0010\u0003\u001a\u00020\u0001*\u00020\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0001\u001a\u0014\u0010\u0006\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0007\u001a\u00020\bH\u0001¨\u0006\t"}, d2 = {"circularRevealed", "", "Landroid/view/View;", "circularUnRevealed", "doAfterFinish", "Lkotlin/Function0;", "visible", "value", "", "balloon_release"}, k = 2, mv = {1, 1, 16})
/* loaded from: classes2.dex */
public final class ViewExtensionKt {
    public static final void visible(View visible, boolean z) {
        Intrinsics.checkParameterIsNotNull(visible, "$this$visible");
        if (z) {
            visible.setVisibility(0);
        } else {
            visible.setVisibility(8);
        }
    }

    public static final void circularRevealed(final View circularRevealed) {
        Intrinsics.checkParameterIsNotNull(circularRevealed, "$this$circularRevealed");
        circularRevealed.setVisibility(4);
        if (Build.VERSION.SDK_INT >= 21) {
            circularRevealed.post(new Runnable() { // from class: com.skydoves.balloon.ViewExtensionKt.circularRevealed.1
                @Override // java.lang.Runnable
                public final void run() {
                    if (circularRevealed.isAttachedToWindow()) {
                        circularRevealed.setVisibility(0);
                        View view = circularRevealed;
                        Animator animatorCreateCircularReveal = ViewAnimationUtils.createCircularReveal(view, (view.getLeft() + circularRevealed.getRight()) / 2, (circularRevealed.getTop() + circularRevealed.getBottom()) / 2, 0.0f, Math.max(circularRevealed.getWidth(), circularRevealed.getHeight()));
                        animatorCreateCircularReveal.setDuration(500L);
                        animatorCreateCircularReveal.start();
                    }
                }
            });
        }
    }

    public static final void circularUnRevealed(final View circularUnRevealed, final Function0<Unit> doAfterFinish) {
        Intrinsics.checkParameterIsNotNull(circularUnRevealed, "$this$circularUnRevealed");
        Intrinsics.checkParameterIsNotNull(doAfterFinish, "doAfterFinish");
        if (Build.VERSION.SDK_INT >= 21) {
            circularUnRevealed.post(new Runnable() { // from class: com.skydoves.balloon.ViewExtensionKt.circularUnRevealed.1
                @Override // java.lang.Runnable
                public final void run() {
                    if (circularUnRevealed.isAttachedToWindow()) {
                        View view = circularUnRevealed;
                        Animator animatorCreateCircularReveal = ViewAnimationUtils.createCircularReveal(view, (view.getLeft() + circularUnRevealed.getRight()) / 2, (circularUnRevealed.getTop() + circularUnRevealed.getBottom()) / 2, Math.max(circularUnRevealed.getWidth(), circularUnRevealed.getHeight()), 0.0f);
                        animatorCreateCircularReveal.setDuration(500L);
                        animatorCreateCircularReveal.start();
                        animatorCreateCircularReveal.addListener(new AnimatorListenerAdapter() { // from class: com.skydoves.balloon.ViewExtensionKt.circularUnRevealed.1.2
                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public void onAnimationEnd(Animator animation) {
                                super.onAnimationEnd(animation);
                                doAfterFinish.invoke();
                            }
                        });
                    }
                }
            });
        }
    }
}
