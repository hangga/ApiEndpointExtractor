package com.skydoves.balloon;

import androidx.activity.ComponentActivity;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.Fragment;
import com.skydoves.balloon.Balloon;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* compiled from: BalloonLazyExtension.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a-\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001\"\n\b\u0000\u0010\u0003\u0018\u0001*\u00020\u0004*\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00030\u0007H\u0087\b\u001a/\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001\"\n\b\u0000\u0010\u0003\u0018\u0001*\u00020\u0004*\u00020\b2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00030\u0007H\u0087\b¨\u0006\t"}, d2 = {"balloon", "Lkotlin/Lazy;", "Lcom/skydoves/balloon/Balloon;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/skydoves/balloon/Balloon$Factory;", "Landroidx/activity/ComponentActivity;", "factory", "Lkotlin/reflect/KClass;", "Landroidx/fragment/app/Fragment;", "balloon_release"}, k = 2, mv = {1, 1, 16})
/* loaded from: classes2.dex */
public final class BalloonLazyExtensionKt {
    public static final /* synthetic */ <T extends Balloon.Factory> Lazy<Balloon> balloon(ComponentActivity balloon, KClass<T> factory) {
        Intrinsics.checkParameterIsNotNull(balloon, "$this$balloon");
        Intrinsics.checkParameterIsNotNull(factory, "factory");
        return new ActivityBalloonLazy(balloon, balloon, factory);
    }

    public static final /* synthetic */ <T extends Balloon.Factory> Lazy<Balloon> balloon(Fragment balloon, KClass<T> factory) {
        Intrinsics.checkParameterIsNotNull(balloon, "$this$balloon");
        Intrinsics.checkParameterIsNotNull(factory, "factory");
        return new FragmentBalloonLazy(balloon, balloon, factory);
    }
}
