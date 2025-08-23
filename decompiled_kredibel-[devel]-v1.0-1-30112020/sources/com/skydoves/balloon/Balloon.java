package com.skydoves.balloon;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.cardview.widget.CardView;
import androidx.core.view.ViewCompat;
import androidx.core.widget.ImageViewCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.skydoves.balloon.Balloon;
import com.skydoves.balloon.IconForm;
import com.skydoves.balloon.TextForm;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Balloon.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001:\u0002STB\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010%\u001a\u00020&H\u0002J\b\u0010'\u001a\u00020&H\u0002J\u0006\u0010(\u001a\u00020&J\u000e\u0010)\u001a\u00020&2\u0006\u0010*\u001a\u00020+J\u0006\u0010,\u001a\u00020\nJ\u0006\u0010-\u001a\u00020$J\u0010\u0010.\u001a\u00020$2\u0006\u0010/\u001a\u00020$H\u0002J\u0006\u00100\u001a\u00020$J\b\u00101\u001a\u00020&H\u0002J\b\u00102\u001a\u00020&H\u0002J\b\u00103\u001a\u00020&H\u0002J\b\u00104\u001a\u00020&H\u0002J\b\u00105\u001a\u00020&H\u0003J\b\u00106\u001a\u00020&H\u0002J\b\u00107\u001a\u00020&H\u0002J\b\u00108\u001a\u00020&H\u0002J\b\u00109\u001a\u00020&H\u0007J6\u0010:\u001a\u00020\u00002\u0006\u0010;\u001a\u00020\u00002#\b\u0004\u0010<\u001a\u001d\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b>\u0012\b\b?\u0012\u0004\b\b(;\u0012\u0004\u0012\u00020&0=H\u0083\bJ\u0016\u0010@\u001a\u00020\u00002\u0006\u0010;\u001a\u00020\u00002\u0006\u0010A\u001a\u00020\nJ&\u0010@\u001a\u00020\u00002\u0006\u0010;\u001a\u00020\u00002\u0006\u0010A\u001a\u00020\n2\u0006\u0010B\u001a\u00020$2\u0006\u0010C\u001a\u00020$J\u0016\u0010D\u001a\u00020\u00002\u0006\u0010;\u001a\u00020\u00002\u0006\u0010A\u001a\u00020\nJ&\u0010D\u001a\u00020\u00002\u0006\u0010;\u001a\u00020\u00002\u0006\u0010A\u001a\u00020\n2\u0006\u0010B\u001a\u00020$2\u0006\u0010C\u001a\u00020$J\u0016\u0010E\u001a\u00020\u00002\u0006\u0010;\u001a\u00020\u00002\u0006\u0010A\u001a\u00020\nJ&\u0010E\u001a\u00020\u00002\u0006\u0010;\u001a\u00020\u00002\u0006\u0010A\u001a\u00020\n2\u0006\u0010B\u001a\u00020$2\u0006\u0010C\u001a\u00020$J\u0016\u0010F\u001a\u00020\u00002\u0006\u0010;\u001a\u00020\u00002\u0006\u0010A\u001a\u00020\nJ&\u0010F\u001a\u00020\u00002\u0006\u0010;\u001a\u00020\u00002\u0006\u0010A\u001a\u00020\n2\u0006\u0010B\u001a\u00020$2\u0006\u0010C\u001a\u00020$J\u0016\u0010G\u001a\u00020\u00002\u0006\u0010;\u001a\u00020\u00002\u0006\u0010A\u001a\u00020\nJ&\u0010G\u001a\u00020\u00002\u0006\u0010;\u001a\u00020\u00002\u0006\u0010A\u001a\u00020\n2\u0006\u0010B\u001a\u00020$2\u0006\u0010C\u001a\u00020$J\u0016\u0010H\u001a\u00020\u00002\u0006\u0010;\u001a\u00020\u00002\u0006\u0010A\u001a\u00020\nJ&\u0010H\u001a\u00020\u00002\u0006\u0010;\u001a\u00020\u00002\u0006\u0010A\u001a\u00020\n2\u0006\u0010B\u001a\u00020$2\u0006\u0010C\u001a\u00020$J\u001a\u0010\u0015\u001a\u00020&2\u0012\u0010I\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020&0=J\u0014\u0010\u001b\u001a\u00020&2\f\u0010I\u001a\b\u0012\u0004\u0012\u00020&0JJ \u0010!\u001a\u00020&2\u0018\u0010I\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020L\u0012\u0004\u0012\u00020&0KJ\u000e\u0010M\u001a\u00020&2\u0006\u0010A\u001a\u00020\nJ!\u0010M\u001a\u00020&2\u0006\u0010A\u001a\u00020\n2\u000e\b\u0004\u0010<\u001a\b\u0012\u0004\u0012\u00020&0JH\u0083\bJ\u001e\u0010M\u001a\u00020&2\u0006\u0010A\u001a\u00020\n2\u0006\u0010B\u001a\u00020$2\u0006\u0010C\u001a\u00020$J\u000e\u0010N\u001a\u00020&2\u0006\u0010A\u001a\u00020\nJ\u001e\u0010N\u001a\u00020&2\u0006\u0010A\u001a\u00020\n2\u0006\u0010B\u001a\u00020$2\u0006\u0010C\u001a\u00020$J\u000e\u0010O\u001a\u00020&2\u0006\u0010A\u001a\u00020\nJ\u001e\u0010O\u001a\u00020&2\u0006\u0010A\u001a\u00020\n2\u0006\u0010B\u001a\u00020$2\u0006\u0010C\u001a\u00020$J\u000e\u0010P\u001a\u00020&2\u0006\u0010A\u001a\u00020\nJ\u001e\u0010P\u001a\u00020&2\u0006\u0010A\u001a\u00020\n2\u0006\u0010B\u001a\u00020$2\u0006\u0010C\u001a\u00020$J\u000e\u0010Q\u001a\u00020&2\u0006\u0010A\u001a\u00020\nJ\u001e\u0010Q\u001a\u00020&2\u0006\u0010A\u001a\u00020\n2\u0006\u0010B\u001a\u00020$2\u0006\u0010C\u001a\u00020$J\u000e\u0010R\u001a\u00020&2\u0006\u0010A\u001a\u00020\nJ\u001e\u0010R\u001a\u00020&2\u0006\u0010A\u001a\u00020\n2\u0006\u0010B\u001a\u00020$2\u0006\u0010C\u001a\u00020$R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000e@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u000e\u0010#\u001a\u00020$X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006U"}, d2 = {"Lcom/skydoves/balloon/Balloon;", "Landroidx/lifecycle/LifecycleObserver;", "context", "Landroid/content/Context;", "builder", "Lcom/skydoves/balloon/Balloon$Builder;", "(Landroid/content/Context;Lcom/skydoves/balloon/Balloon$Builder;)V", "balloonPersistence", "Lcom/skydoves/balloon/BalloonPersistence;", "bodyView", "Landroid/view/View;", "bodyWindow", "Landroid/widget/PopupWindow;", "<set-?>", "", "isShowing", "()Z", "onBalloonClickListener", "Lcom/skydoves/balloon/OnBalloonClickListener;", "getOnBalloonClickListener", "()Lcom/skydoves/balloon/OnBalloonClickListener;", "setOnBalloonClickListener", "(Lcom/skydoves/balloon/OnBalloonClickListener;)V", "onBalloonDismissListener", "Lcom/skydoves/balloon/OnBalloonDismissListener;", "getOnBalloonDismissListener", "()Lcom/skydoves/balloon/OnBalloonDismissListener;", "setOnBalloonDismissListener", "(Lcom/skydoves/balloon/OnBalloonDismissListener;)V", "onBalloonOutsideTouchListener", "Lcom/skydoves/balloon/OnBalloonOutsideTouchListener;", "getOnBalloonOutsideTouchListener", "()Lcom/skydoves/balloon/OnBalloonOutsideTouchListener;", "setOnBalloonOutsideTouchListener", "(Lcom/skydoves/balloon/OnBalloonOutsideTouchListener;)V", "supportRtlLayoutFactor", "", "applyBalloonAnimation", "", "createByBuilder", "dismiss", "dismissWithDelay", "delay", "", "getContentView", "getMeasureHeight", "getMeasureTextWidth", "measuredWidth", "getMeasureWidth", "initializeArrow", "initializeBackground", "initializeBalloonContent", "initializeBalloonListeners", "initializeBalloonWindow", "initializeCustomLayout", "initializeIcon", "initializeText", "onDestroy", "relay", "balloon", "block", "Lkotlin/Function1;", "Lkotlin/ParameterName;", AppMeasurementSdk.ConditionalUserProperty.NAME, "relayShow", "anchor", "xOff", "yOff", "relayShowAlignBottom", "relayShowAlignLeft", "relayShowAlignRight", "relayShowAlignTop", "relayShowAsDropDown", "unit", "Lkotlin/Function0;", "Lkotlin/Function2;", "Landroid/view/MotionEvent;", "show", "showAlignBottom", "showAlignLeft", "showAlignRight", "showAlignTop", "showAsDropDown", "Builder", "Factory", "balloon_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: classes.dex */
public final class Balloon implements LifecycleObserver {
    private final BalloonPersistence balloonPersistence;
    private final View bodyView;
    private final PopupWindow bodyWindow;
    private final Builder builder;
    private final Context context;
    private boolean isShowing;
    private OnBalloonClickListener onBalloonClickListener;
    private OnBalloonDismissListener onBalloonDismissListener;
    private OnBalloonOutsideTouchListener onBalloonOutsideTouchListener;
    private int supportRtlLayoutFactor;

    /* compiled from: Balloon.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH&¨\u0006\t"}, d2 = {"Lcom/skydoves/balloon/Balloon$Factory;", "", "()V", "create", "Lcom/skydoves/balloon/Balloon;", "context", "Landroid/content/Context;", "lifecycle", "Landroidx/lifecycle/LifecycleOwner;", "balloon_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: classes2.dex */
    public static abstract class Factory {
        public abstract Balloon create(Context context, LifecycleOwner lifecycle);
    }

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
    /* loaded from: classes2.dex */
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = new int[ArrowOrientation.values().length];
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        public static final /* synthetic */ int[] $EnumSwitchMapping$3;

        static {
            $EnumSwitchMapping$0[ArrowOrientation.BOTTOM.ordinal()] = 1;
            $EnumSwitchMapping$0[ArrowOrientation.TOP.ordinal()] = 2;
            $EnumSwitchMapping$0[ArrowOrientation.LEFT.ordinal()] = 3;
            $EnumSwitchMapping$0[ArrowOrientation.RIGHT.ordinal()] = 4;
            $EnumSwitchMapping$1 = new int[ArrowOrientation.values().length];
            $EnumSwitchMapping$1[ArrowOrientation.BOTTOM.ordinal()] = 1;
            $EnumSwitchMapping$1[ArrowOrientation.TOP.ordinal()] = 2;
            $EnumSwitchMapping$1[ArrowOrientation.LEFT.ordinal()] = 3;
            $EnumSwitchMapping$1[ArrowOrientation.RIGHT.ordinal()] = 4;
            $EnumSwitchMapping$2 = new int[ArrowOrientation.values().length];
            $EnumSwitchMapping$2[ArrowOrientation.BOTTOM.ordinal()] = 1;
            $EnumSwitchMapping$2[ArrowOrientation.TOP.ordinal()] = 2;
            $EnumSwitchMapping$2[ArrowOrientation.LEFT.ordinal()] = 3;
            $EnumSwitchMapping$2[ArrowOrientation.RIGHT.ordinal()] = 4;
            $EnumSwitchMapping$3 = new int[BalloonAnimation.values().length];
            $EnumSwitchMapping$3[BalloonAnimation.ELASTIC.ordinal()] = 1;
            $EnumSwitchMapping$3[BalloonAnimation.CIRCULAR.ordinal()] = 2;
            $EnumSwitchMapping$3[BalloonAnimation.FADE.ordinal()] = 3;
            $EnumSwitchMapping$3[BalloonAnimation.OVERSHOOT.ordinal()] = 4;
        }
    }

    public Balloon(Context context, Builder builder) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(builder, "builder");
        this.context = context;
        this.builder = builder;
        this.supportRtlLayoutFactor = DefinitionKt.unaryMinus(1, this.builder.isRtlSupport);
        this.balloonPersistence = BalloonPersistence.INSTANCE.getInstance(this.context);
        Object systemService = this.context.getSystemService("layout_inflater");
        if (systemService == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.view.LayoutInflater");
        }
        View viewInflate = ((LayoutInflater) systemService).inflate(R.layout.layout_balloon, (ViewGroup) null);
        Intrinsics.checkExpressionValueIsNotNull(viewInflate, "inflater.inflate(R.layout.layout_balloon, null)");
        this.bodyView = viewInflate;
        this.bodyWindow = new PopupWindow(this.bodyView, -2, -2);
        createByBuilder();
    }

    /* renamed from: isShowing, reason: from getter */
    public final boolean getIsShowing() {
        return this.isShowing;
    }

    public final OnBalloonClickListener getOnBalloonClickListener() {
        return this.onBalloonClickListener;
    }

    public final void setOnBalloonClickListener(OnBalloonClickListener onBalloonClickListener) {
        this.onBalloonClickListener = onBalloonClickListener;
    }

    public final OnBalloonDismissListener getOnBalloonDismissListener() {
        return this.onBalloonDismissListener;
    }

    public final void setOnBalloonDismissListener(OnBalloonDismissListener onBalloonDismissListener) {
        this.onBalloonDismissListener = onBalloonDismissListener;
    }

    public final OnBalloonOutsideTouchListener getOnBalloonOutsideTouchListener() {
        return this.onBalloonOutsideTouchListener;
    }

    public final void setOnBalloonOutsideTouchListener(OnBalloonOutsideTouchListener onBalloonOutsideTouchListener) {
        this.onBalloonOutsideTouchListener = onBalloonOutsideTouchListener;
    }

    private final void createByBuilder() {
        Lifecycle lifecycle;
        initializeArrow();
        initializeBackground();
        initializeBalloonWindow();
        initializeBalloonContent();
        initializeBalloonListeners();
        if (this.builder.layout == Integer.MIN_VALUE) {
            initializeIcon();
            initializeText();
        } else {
            initializeCustomLayout();
        }
        LifecycleOwner lifecycleOwner = this.builder.lifecycleOwner;
        if (lifecycleOwner == null || (lifecycle = lifecycleOwner.getLifecycle()) == null) {
            return;
        }
        lifecycle.addObserver(this);
    }

    private final void initializeArrow() {
        final AppCompatImageView appCompatImageView = (AppCompatImageView) this.bodyView.findViewById(R.id.balloon_arrow);
        ViewExtensionKt.visible(appCompatImageView, this.builder.arrowVisible);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(this.builder.arrowSize, this.builder.arrowSize);
        int i = WhenMappings.$EnumSwitchMapping$0[this.builder.arrowOrientation.ordinal()];
        if (i == 1) {
            RelativeLayout relativeLayout = (RelativeLayout) this.bodyView.findViewById(R.id.balloon_content);
            Intrinsics.checkExpressionValueIsNotNull(relativeLayout, "bodyView.balloon_content");
            layoutParams.addRule(8, relativeLayout.getId());
            appCompatImageView.setRotation(180.0f);
        } else if (i == 2) {
            RelativeLayout relativeLayout2 = (RelativeLayout) this.bodyView.findViewById(R.id.balloon_content);
            Intrinsics.checkExpressionValueIsNotNull(relativeLayout2, "bodyView.balloon_content");
            layoutParams.addRule(6, relativeLayout2.getId());
            appCompatImageView.setRotation(0.0f);
        } else if (i == 3) {
            RelativeLayout relativeLayout3 = (RelativeLayout) this.bodyView.findViewById(R.id.balloon_content);
            Intrinsics.checkExpressionValueIsNotNull(relativeLayout3, "bodyView.balloon_content");
            layoutParams.addRule(5, relativeLayout3.getId());
            appCompatImageView.setRotation(-90.0f);
        } else if (i == 4) {
            RelativeLayout relativeLayout4 = (RelativeLayout) this.bodyView.findViewById(R.id.balloon_content);
            Intrinsics.checkExpressionValueIsNotNull(relativeLayout4, "bodyView.balloon_content");
            layoutParams.addRule(7, relativeLayout4.getId());
            appCompatImageView.setRotation(90.0f);
        }
        this.bodyView.post(new Runnable() { // from class: com.skydoves.balloon.Balloon$initializeArrow$$inlined$with$lambda$1
            @Override // java.lang.Runnable
            public final void run() {
                int i2 = Balloon.WhenMappings.$EnumSwitchMapping$1[this.builder.arrowOrientation.ordinal()];
                if (i2 == 1 || i2 == 2) {
                    appCompatImageView.setX((this.bodyView.getWidth() * this.builder.arrowPosition) - (this.builder.arrowSize / 2));
                } else if (i2 == 3 || i2 == 4) {
                    appCompatImageView.setY((this.bodyView.getHeight() * this.builder.arrowPosition) - (this.builder.arrowSize / 2));
                }
            }
        });
        appCompatImageView.setLayoutParams(layoutParams);
        appCompatImageView.setAlpha(this.builder.alpha);
        Drawable drawable = this.builder.arrowDrawable;
        if (drawable != null) {
            appCompatImageView.setImageDrawable(drawable);
        }
        if (this.builder.arrowColor != Integer.MIN_VALUE) {
            ImageViewCompat.setImageTintList(appCompatImageView, ColorStateList.valueOf(this.builder.arrowColor));
        } else {
            ImageViewCompat.setImageTintList(appCompatImageView, ColorStateList.valueOf(this.builder.backgroundColor));
        }
    }

    private final void initializeBackground() {
        CardView cardView = (CardView) this.bodyView.findViewById(R.id.balloon_card);
        cardView.setAlpha(this.builder.alpha);
        if (this.builder.backgroundDrawable == null) {
            cardView.setCardBackgroundColor(this.builder.backgroundColor);
            cardView.setRadius(this.builder.cornerRadius);
        } else {
            cardView.setBackground(this.builder.backgroundDrawable);
        }
    }

    private final void initializeBalloonWindow() {
        if (Build.VERSION.SDK_INT >= 21) {
            this.bodyWindow.setElevation(this.builder.elevation);
        }
    }

    private final void initializeBalloonListeners() {
        this.onBalloonClickListener = this.builder.onBalloonClickListener;
        this.onBalloonDismissListener = this.builder.onBalloonDismissListener;
        this.onBalloonOutsideTouchListener = this.builder.onBalloonOutsideTouchListener;
        this.bodyView.setOnClickListener(new View.OnClickListener() { // from class: com.skydoves.balloon.Balloon.initializeBalloonListeners.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View it) {
                OnBalloonClickListener onBalloonClickListener = Balloon.this.getOnBalloonClickListener();
                if (onBalloonClickListener != null) {
                    Intrinsics.checkExpressionValueIsNotNull(it, "it");
                    onBalloonClickListener.onBalloonClick(it);
                }
                if (Balloon.this.builder.dismissWhenClicked) {
                    Balloon.this.dismiss();
                }
            }
        });
        PopupWindow popupWindow = this.bodyWindow;
        popupWindow.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.skydoves.balloon.Balloon$initializeBalloonListeners$$inlined$with$lambda$1
            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                OnBalloonDismissListener onBalloonDismissListener = this.this$0.getOnBalloonDismissListener();
                if (onBalloonDismissListener != null) {
                    onBalloonDismissListener.onBalloonDismiss();
                }
            }
        });
        popupWindow.setBackgroundDrawable(new ColorDrawable(0));
        popupWindow.setOutsideTouchable(true);
        popupWindow.setTouchInterceptor(new View.OnTouchListener() { // from class: com.skydoves.balloon.Balloon$initializeBalloonListeners$$inlined$with$lambda$2
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent event) {
                Intrinsics.checkParameterIsNotNull(view, "view");
                Intrinsics.checkParameterIsNotNull(event, "event");
                if (event.getAction() != 4) {
                    return false;
                }
                if (this.this$0.builder.dismissWhenTouchOutside) {
                    this.this$0.dismiss();
                }
                OnBalloonOutsideTouchListener onBalloonOutsideTouchListener = this.this$0.getOnBalloonOutsideTouchListener();
                if (onBalloonOutsideTouchListener == null) {
                    return true;
                }
                onBalloonOutsideTouchListener.onBalloonOutsideTouch(view, event);
                return true;
            }
        });
    }

    private final void initializeBalloonContent() {
        RelativeLayout relativeLayout = (RelativeLayout) this.bodyView.findViewById(R.id.balloon_content);
        int i = WhenMappings.$EnumSwitchMapping$2[this.builder.arrowOrientation.ordinal()];
        if (i == 1 || i == 2) {
            relativeLayout.setPadding(this.builder.arrowSize - 2, this.builder.arrowSize - 2, this.builder.arrowSize - 2, this.builder.arrowSize - 2);
        } else if (i == 3 || i == 4) {
            relativeLayout.setPadding(this.builder.arrowSize - 2, relativeLayout.getPaddingTop() - 2, relativeLayout.getPaddingBottom() - 2, this.builder.arrowSize - 2);
        }
        LinearLayout linearLayout = (LinearLayout) this.bodyView.findViewById(R.id.balloon_detail);
        if (this.builder.padding != Integer.MIN_VALUE) {
            linearLayout.setPadding(this.builder.padding, this.builder.padding, this.builder.padding, this.builder.padding);
        } else {
            linearLayout.setPadding(this.builder.paddingLeft, this.builder.paddingTop, this.builder.paddingRight, this.builder.paddingBottom);
        }
    }

    private final void initializeIcon() {
        AppCompatImageView appCompatImageView = (AppCompatImageView) this.bodyView.findViewById(R.id.balloon_icon);
        IconForm iconForm = this.builder.iconForm;
        if (iconForm != null) {
            ImageViewExtensionKt.applyIconForm(appCompatImageView, iconForm);
            return;
        }
        Context context = appCompatImageView.getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        IconForm.Builder builder = new IconForm.Builder(context);
        builder.setDrawable(this.builder.iconDrawable);
        builder.setIconSize(this.builder.iconSize);
        builder.setIconColor(this.builder.iconColor);
        builder.setIconSpace(this.builder.iconSpace);
        ImageViewExtensionKt.applyIconForm(appCompatImageView, builder.build());
    }

    private final void initializeText() {
        AppCompatTextView appCompatTextView = (AppCompatTextView) this.bodyView.findViewById(R.id.balloon_text);
        TextForm textForm = this.builder.textForm;
        if (textForm != null) {
            TextViewExtensionKt.applyTextForm(appCompatTextView, textForm);
        } else {
            Context context = appCompatTextView.getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            TextForm.Builder builder = new TextForm.Builder(context);
            builder.setText(this.builder.text);
            builder.setTextSize(this.builder.textSize);
            builder.setTextColor(this.builder.textColor);
            builder.setTextTypeface(this.builder.textTypeface);
            builder.setTextTypeface(this.builder.textTypefaceObject);
            TextViewExtensionKt.applyTextForm(appCompatTextView, builder.build());
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        Context context2 = appCompatTextView.getContext();
        Intrinsics.checkExpressionValueIsNotNull(context2, "context");
        appCompatTextView.measure(iMakeMeasureSpec, View.MeasureSpec.makeMeasureSpec(ContextExtensionKt.displaySize(context2).y, 0));
        appCompatTextView.getLayoutParams().width = getMeasureTextWidth(appCompatTextView.getMeasuredWidth());
    }

    private final void initializeCustomLayout() {
        ((LinearLayout) this.bodyView.findViewById(R.id.balloon_detail)).removeAllViews();
        Object systemService = this.context.getSystemService("layout_inflater");
        if (systemService == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.view.LayoutInflater");
        }
        ((LayoutInflater) systemService).inflate(this.builder.layout, (LinearLayout) this.bodyView.findViewById(R.id.balloon_detail));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void applyBalloonAnimation() {
        if (this.builder.balloonAnimationStyle == Integer.MIN_VALUE) {
            int i = WhenMappings.$EnumSwitchMapping$3[this.builder.balloonAnimation.ordinal()];
            if (i == 1) {
                this.bodyWindow.setAnimationStyle(R.style.Elastic);
                return;
            }
            if (i == 2) {
                View contentView = this.bodyWindow.getContentView();
                Intrinsics.checkExpressionValueIsNotNull(contentView, "bodyWindow.contentView");
                ViewExtensionKt.circularRevealed(contentView);
                this.bodyWindow.setAnimationStyle(R.style.NormalDispose);
                return;
            }
            if (i == 3) {
                this.bodyWindow.setAnimationStyle(R.style.Fade);
                return;
            } else if (i == 4) {
                this.bodyWindow.setAnimationStyle(R.style.Overshoot);
                return;
            } else {
                this.bodyWindow.setAnimationStyle(R.style.Normal);
                return;
            }
        }
        this.bodyWindow.setAnimationStyle(this.builder.balloonAnimationStyle);
    }

    private final void show(View anchor, final Function0<Unit> block) {
        if (!getIsShowing()) {
            this.isShowing = true;
            String str = this.builder.preferenceName;
            if (str != null) {
                if (!this.balloonPersistence.shouldShowUP(str, this.builder.showTimes)) {
                    return;
                } else {
                    this.balloonPersistence.putIncrementedTimes(str);
                }
            }
            long j = this.builder.autoDismissDuration;
            if (j != -1) {
                dismissWithDelay(j);
            }
            anchor.post(new Runnable() { // from class: com.skydoves.balloon.Balloon.show.2
                @Override // java.lang.Runnable
                public final void run() {
                    Balloon.this.bodyView.measure(0, 0);
                    Balloon.this.bodyWindow.setWidth(Balloon.this.getMeasureWidth());
                    Balloon.this.bodyWindow.setHeight(Balloon.this.getMeasureHeight());
                    LinearLayout linearLayout = (LinearLayout) Balloon.this.bodyView.findViewById(R.id.balloon_detail);
                    Intrinsics.checkExpressionValueIsNotNull(linearLayout, "this.bodyView.balloon_detail");
                    linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                    Balloon.this.applyBalloonAnimation();
                    block.invoke();
                }
            });
            return;
        }
        if (this.builder.dismissWhenShowAgain) {
            dismiss();
        }
    }

    private final Balloon relay(final Balloon balloon, final Function1<? super Balloon, Unit> block) {
        setOnBalloonDismissListener(new Function0<Unit>() { // from class: com.skydoves.balloon.Balloon.relay.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                block.invoke(balloon);
            }
        });
        return balloon;
    }

    public final void dismiss() {
        if (this.isShowing) {
            this.isShowing = false;
            final Function0<Unit> function0 = new Function0<Unit>() { // from class: com.skydoves.balloon.Balloon$dismiss$dismissWindow$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.this$0.bodyWindow.dismiss();
                }
            };
            if (this.builder.balloonAnimation == BalloonAnimation.CIRCULAR) {
                View contentView = this.bodyWindow.getContentView();
                Intrinsics.checkExpressionValueIsNotNull(contentView, "this.bodyWindow.contentView");
                ViewExtensionKt.circularUnRevealed(contentView, new Function0<Unit>() { // from class: com.skydoves.balloon.Balloon.dismiss.1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        function0.invoke();
                    }
                });
                return;
            }
            function0.invoke();
        }
    }

    public final void dismissWithDelay(long delay) {
        new Handler().postDelayed(new Runnable() { // from class: com.skydoves.balloon.Balloon.dismissWithDelay.1
            @Override // java.lang.Runnable
            public final void run() {
                Balloon.this.dismiss();
            }
        }, delay);
    }

    public final void setOnBalloonClickListener(final Function1<? super View, Unit> unit) {
        Intrinsics.checkParameterIsNotNull(unit, "unit");
        this.onBalloonClickListener = new OnBalloonClickListener() { // from class: com.skydoves.balloon.Balloon.setOnBalloonClickListener.1
            @Override // com.skydoves.balloon.OnBalloonClickListener
            public void onBalloonClick(View view) {
                Intrinsics.checkParameterIsNotNull(view, "view");
                unit.invoke(view);
            }
        };
    }

    public final void setOnBalloonDismissListener(final Function0<Unit> unit) {
        Intrinsics.checkParameterIsNotNull(unit, "unit");
        this.onBalloonDismissListener = new OnBalloonDismissListener() { // from class: com.skydoves.balloon.Balloon.setOnBalloonDismissListener.1
            @Override // com.skydoves.balloon.OnBalloonDismissListener
            public void onBalloonDismiss() {
                unit.invoke();
            }
        };
    }

    public final void setOnBalloonOutsideTouchListener(final Function2<? super View, ? super MotionEvent, Unit> unit) {
        Intrinsics.checkParameterIsNotNull(unit, "unit");
        this.onBalloonOutsideTouchListener = new OnBalloonOutsideTouchListener() { // from class: com.skydoves.balloon.Balloon.setOnBalloonOutsideTouchListener.1
            @Override // com.skydoves.balloon.OnBalloonOutsideTouchListener
            public void onBalloonOutsideTouch(View view, MotionEvent event) {
                Intrinsics.checkParameterIsNotNull(view, "view");
                Intrinsics.checkParameterIsNotNull(event, "event");
                unit.invoke(view, event);
            }
        };
    }

    public final int getMeasureWidth() {
        int i = ContextExtensionKt.displaySize(this.context).x;
        if (this.builder.widthRatio != 0.0f) {
            return (int) ((i * this.builder.widthRatio) - this.builder.space);
        }
        if (this.builder.width != Integer.MIN_VALUE) {
            return this.builder.width;
        }
        return this.bodyView.getMeasuredWidth() > i ? i : this.bodyView.getMeasuredWidth();
    }

    private final int getMeasureTextWidth(int measuredWidth) {
        int i;
        int i2 = ContextExtensionKt.displaySize(this.context).x;
        int iDp2Px = this.builder.iconSize + this.builder.iconSpace + this.builder.space + (this.builder.padding != Integer.MIN_VALUE ? this.builder.padding * 2 : this.builder.paddingLeft + this.builder.paddingRight) + ContextExtensionKt.dp2Px(this.context, 24);
        if (measuredWidth < i2) {
            return measuredWidth;
        }
        if (this.builder.widthRatio != 0.0f) {
            i = (int) (i2 * this.builder.widthRatio);
        } else {
            if (this.builder.width == Integer.MIN_VALUE) {
                return i2 - iDp2Px;
            }
            i = this.builder.width;
        }
        return i - iDp2Px;
    }

    public final int getMeasureHeight() {
        if (this.builder.height != Integer.MIN_VALUE) {
            return this.builder.height;
        }
        return this.bodyView.getMeasuredHeight();
    }

    public final View getContentView() {
        LinearLayout linearLayout = (LinearLayout) this.bodyView.findViewById(R.id.balloon_detail);
        Intrinsics.checkExpressionValueIsNotNull(linearLayout, "bodyView.balloon_detail");
        return linearLayout;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        dismiss();
    }

    /* compiled from: Balloon.kt */
    @BalloonDsl
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010A\u001a\u00020BJ\u000e\u0010$\u001a\u00020\u00002\u0006\u0010C\u001a\u00020\u0010J\u0010\u0010D\u001a\u00020\u00002\b\b\u0001\u0010C\u001a\u00020\u0006J\u0010\u0010E\u001a\u00020\u00002\b\b\u0001\u0010C\u001a\u00020\bJ\u0010\u0010F\u001a\u00020\u00002\b\b\u0001\u0010C\u001a\u00020\bJ\u0010\u0010G\u001a\u00020\u00002\b\u0010C\u001a\u0004\u0018\u00010\nJ\u0010\u0010H\u001a\u00020\u00002\b\b\u0001\u0010C\u001a\u00020\bJ\u000e\u0010I\u001a\u00020\u00002\u0006\u0010C\u001a\u00020\fJ\u0010\u0010J\u001a\u00020\u00002\b\b\u0001\u0010C\u001a\u00020\u0006J\u0010\u0010K\u001a\u00020\u00002\b\b\u0001\u0010C\u001a\u00020\bJ\u000e\u0010L\u001a\u00020\u00002\u0006\u0010C\u001a\u00020\u0010J\u000e\u0010M\u001a\u00020\u00002\u0006\u0010C\u001a\u00020\u0012J\u0010\u0010N\u001a\u00020\u00002\b\b\u0001\u0010C\u001a\u00020\bJ\u0010\u0010O\u001a\u00020\u00002\b\b\u0001\u0010C\u001a\u00020\bJ\u0010\u0010P\u001a\u00020\u00002\b\u0010C\u001a\u0004\u0018\u00010\nJ\u0010\u0010Q\u001a\u00020\u00002\b\b\u0001\u0010C\u001a\u00020\bJ\u000e\u0010R\u001a\u00020\u00002\u0006\u0010C\u001a\u00020\u0016J\u0010\u0010S\u001a\u00020\u00002\b\b\u0001\u0010C\u001a\u00020\bJ\u0010\u0010T\u001a\u00020\u00002\b\b\u0001\u0010C\u001a\u00020\u0006J\u000e\u0010U\u001a\u00020\u00002\u0006\u0010C\u001a\u00020\u0010J\u000e\u0010V\u001a\u00020\u00002\u0006\u0010C\u001a\u00020\u0010J\u000e\u0010W\u001a\u00020\u00002\u0006\u0010C\u001a\u00020\u0010J\u0012\u0010X\u001a\u00020\u00002\b\b\u0001\u0010C\u001a\u00020\bH\u0007J\u0010\u0010Y\u001a\u00020\u00002\b\b\u0001\u0010C\u001a\u00020\bJ\u0010\u0010Z\u001a\u00020\u00002\b\b\u0001\u0010C\u001a\u00020\bJ\u0010\u0010[\u001a\u00020\u00002\b\b\u0001\u0010C\u001a\u00020\bJ\u0010\u0010\\\u001a\u00020\u00002\b\u0010C\u001a\u0004\u0018\u00010\nJ\u0010\u0010]\u001a\u00020\u00002\b\b\u0001\u0010C\u001a\u00020\bJ\u000e\u0010^\u001a\u00020\u00002\u0006\u0010C\u001a\u00020!J\u0010\u0010_\u001a\u00020\u00002\b\b\u0001\u0010C\u001a\u00020\bJ\u0010\u0010`\u001a\u00020\u00002\b\b\u0001\u0010C\u001a\u00020\bJ\u0010\u0010a\u001a\u00020\u00002\b\b\u0001\u0010%\u001a\u00020\bJ\u0010\u0010b\u001a\u00020\u00002\b\u0010C\u001a\u0004\u0018\u00010'J\u001a\u0010c\u001a\u00020\u00002\u0012\u0010d\u001a\u000e\u0012\u0004\u0012\u00020f\u0012\u0004\u0012\u00020g0eJ\u000e\u0010c\u001a\u00020\u00002\u0006\u0010C\u001a\u00020)J\u0014\u0010h\u001a\u00020\u00002\f\u0010d\u001a\b\u0012\u0004\u0012\u00020g0iJ\u000e\u0010h\u001a\u00020\u00002\u0006\u0010C\u001a\u00020+J \u0010j\u001a\u00020\u00002\u0018\u0010d\u001a\u0014\u0012\u0004\u0012\u00020f\u0012\u0004\u0012\u00020l\u0012\u0004\u0012\u00020g0kJ\u000e\u0010j\u001a\u00020\u00002\u0006\u0010C\u001a\u00020-J\u0010\u0010m\u001a\u00020\u00002\b\b\u0001\u0010C\u001a\u00020\bJ\u0010\u0010n\u001a\u00020\u00002\b\b\u0001\u0010C\u001a\u00020\bJ\u0010\u0010o\u001a\u00020\u00002\b\b\u0001\u0010C\u001a\u00020\bJ\u0010\u0010p\u001a\u00020\u00002\b\b\u0001\u0010C\u001a\u00020\bJ\u0010\u0010q\u001a\u00020\u00002\b\b\u0001\u0010C\u001a\u00020\bJ\u000e\u0010r\u001a\u00020\u00002\u0006\u0010C\u001a\u000204J\u000e\u0010s\u001a\u00020\u00002\u0006\u0010C\u001a\u00020\bJ\u0010\u0010t\u001a\u00020\u00002\b\b\u0001\u0010C\u001a\u00020\bJ\u000e\u0010u\u001a\u00020\u00002\u0006\u0010C\u001a\u000204J\u0010\u0010v\u001a\u00020\u00002\b\b\u0001\u0010C\u001a\u00020\bJ\u0010\u0010w\u001a\u00020\u00002\b\b\u0001\u0010C\u001a\u00020\bJ\u000e\u0010x\u001a\u00020\u00002\u0006\u0010C\u001a\u00020:J\u0010\u0010y\u001a\u00020\u00002\b\b\u0001\u0010C\u001a\u00020\bJ\u0010\u0010z\u001a\u00020\u00002\b\b\u0001\u0010C\u001a\u00020\u0006J\u000e\u0010{\u001a\u00020\u00002\u0006\u0010C\u001a\u00020>J\u000e\u0010{\u001a\u00020\u00002\u0006\u0010C\u001a\u00020\bJ\u0010\u0010|\u001a\u00020\u00002\b\b\u0001\u0010C\u001a\u00020\bJ\u0010\u0010}\u001a\u00020\u00002\b\b\u0001\u0010C\u001a\u00020\u0006R\u0012\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0007\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000b\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\r\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000e\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000f\u001a\u00020\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0011\u001a\u00020\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0013\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0015\u001a\u00020\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0017\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0018\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0019\u001a\u00020\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001a\u001a\u00020\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001b\u001a\u00020\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001c\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001d\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001e\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001f\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010 \u001a\u0004\u0018\u00010!8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\"\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010#\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010$\u001a\u00020\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010%\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010&\u001a\u0004\u0018\u00010'8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010(\u001a\u0004\u0018\u00010)8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010*\u001a\u0004\u0018\u00010+8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010,\u001a\u0004\u0018\u00010-8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010.\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010/\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u00100\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u00101\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u00102\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u00103\u001a\u0004\u0018\u0001048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u00105\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u00106\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u00107\u001a\u0002048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u00108\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u00109\u001a\u0004\u0018\u00010:8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010;\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010<\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010=\u001a\u0004\u0018\u00010>8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010?\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010@\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006~"}, d2 = {"Lcom/skydoves/balloon/Balloon$Builder;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "alpha", "", "arrowColor", "", "arrowDrawable", "Landroid/graphics/drawable/Drawable;", "arrowOrientation", "Lcom/skydoves/balloon/ArrowOrientation;", "arrowPosition", "arrowSize", "arrowVisible", "", "autoDismissDuration", "", "backgroundColor", "backgroundDrawable", "balloonAnimation", "Lcom/skydoves/balloon/BalloonAnimation;", "balloonAnimationStyle", "cornerRadius", "dismissWhenClicked", "dismissWhenShowAgain", "dismissWhenTouchOutside", "elevation", "height", "iconColor", "iconDrawable", "iconForm", "Lcom/skydoves/balloon/IconForm;", "iconSize", "iconSpace", "isRtlSupport", "layout", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "onBalloonClickListener", "Lcom/skydoves/balloon/OnBalloonClickListener;", "onBalloonDismissListener", "Lcom/skydoves/balloon/OnBalloonDismissListener;", "onBalloonOutsideTouchListener", "Lcom/skydoves/balloon/OnBalloonOutsideTouchListener;", "padding", "paddingBottom", "paddingLeft", "paddingRight", "paddingTop", "preferenceName", "", "showTimes", "space", "text", "textColor", "textForm", "Lcom/skydoves/balloon/TextForm;", "textSize", "textTypeface", "textTypefaceObject", "Landroid/graphics/Typeface;", "width", "widthRatio", "build", "Lcom/skydoves/balloon/Balloon;", "value", "setAlpha", "setArrowColor", "setArrowColorResource", "setArrowDrawable", "setArrowDrawableResource", "setArrowOrientation", "setArrowPosition", "setArrowSize", "setArrowVisible", "setAutoDismissDuration", "setBackgroundColor", "setBackgroundColorResource", "setBackgroundDrawable", "setBackgroundDrawableResource", "setBalloonAnimation", "setBalloonAnimationStyle", "setCornerRadius", "setDismissWhenClicked", "setDismissWhenShowAgain", "setDismissWhenTouchOutside", "setElevation", "setHeight", "setIconColor", "setIconColorResource", "setIconDrawable", "setIconDrawableResource", "setIconForm", "setIconSize", "setIconSpace", "setLayout", "setLifecycleOwner", "setOnBalloonClickListener", "unit", "Lkotlin/Function1;", "Landroid/view/View;", "", "setOnBalloonDismissListener", "Lkotlin/Function0;", "setOnBalloonOutsideTouchListener", "Lkotlin/Function2;", "Landroid/view/MotionEvent;", "setPadding", "setPaddingBottom", "setPaddingLeft", "setPaddingRight", "setPaddingTop", "setPreferenceName", "setShowTime", "setSpace", "setText", "setTextColor", "setTextColorResource", "setTextForm", "setTextResource", "setTextSize", "setTextTypeface", "setWidth", "setWidthRatio", "balloon_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: classes2.dex */
    public static final class Builder {
        public float alpha;
        public int arrowColor;
        public Drawable arrowDrawable;
        public ArrowOrientation arrowOrientation;
        public float arrowPosition;
        public int arrowSize;
        public boolean arrowVisible;
        public long autoDismissDuration;
        public int backgroundColor;
        public Drawable backgroundDrawable;
        public BalloonAnimation balloonAnimation;
        public int balloonAnimationStyle;
        private final Context context;
        public float cornerRadius;
        public boolean dismissWhenClicked;
        public boolean dismissWhenShowAgain;
        public boolean dismissWhenTouchOutside;
        public float elevation;
        public int height;
        public int iconColor;
        public Drawable iconDrawable;
        public IconForm iconForm;
        public int iconSize;
        public int iconSpace;
        public boolean isRtlSupport;
        public int layout;
        public LifecycleOwner lifecycleOwner;
        public OnBalloonClickListener onBalloonClickListener;
        public OnBalloonDismissListener onBalloonDismissListener;
        public OnBalloonOutsideTouchListener onBalloonOutsideTouchListener;
        public int padding;
        public int paddingBottom;
        public int paddingLeft;
        public int paddingRight;
        public int paddingTop;
        public String preferenceName;
        public int showTimes;
        public int space;
        public String text;
        public int textColor;
        public TextForm textForm;
        public float textSize;
        public int textTypeface;
        public Typeface textTypefaceObject;
        public int width;
        public float widthRatio;

        public Builder(Context context) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            this.context = context;
            this.width = Integer.MIN_VALUE;
            this.height = Integer.MIN_VALUE;
            this.padding = Integer.MIN_VALUE;
            this.arrowVisible = true;
            this.arrowColor = Integer.MIN_VALUE;
            this.arrowSize = ContextExtensionKt.dp2Px(this.context, 12);
            this.arrowPosition = 0.5f;
            this.arrowOrientation = ArrowOrientation.BOTTOM;
            this.backgroundColor = ViewCompat.MEASURED_STATE_MASK;
            this.cornerRadius = ContextExtensionKt.dp2Px(this.context, 5);
            this.text = "";
            this.textColor = -1;
            this.textSize = 12.0f;
            this.iconSize = ContextExtensionKt.dp2Px(this.context, 28);
            this.iconSpace = ContextExtensionKt.dp2Px(this.context, 8);
            this.iconColor = -1;
            this.alpha = 1.0f;
            this.elevation = ContextExtensionKt.dp2Px(this.context, 2.0f);
            this.layout = Integer.MIN_VALUE;
            this.autoDismissDuration = -1L;
            this.balloonAnimationStyle = Integer.MIN_VALUE;
            this.balloonAnimation = BalloonAnimation.FADE;
            this.showTimes = 1;
        }

        public final Builder setWidth(int value) {
            Builder builder = this;
            builder.width = ContextExtensionKt.dp2Px(builder.context, value);
            return builder;
        }

        public final Builder setWidthRatio(float value) {
            Builder builder = this;
            builder.widthRatio = value;
            return builder;
        }

        public final Builder setHeight(int value) {
            Builder builder = this;
            builder.height = ContextExtensionKt.dp2Px(builder.context, value);
            return builder;
        }

        public final Builder setPadding(int value) {
            Builder builder = this;
            builder.padding = ContextExtensionKt.dp2Px(builder.context, value);
            return builder;
        }

        public final Builder setPaddingLeft(int value) {
            Builder builder = this;
            builder.paddingLeft = ContextExtensionKt.dp2Px(builder.context, value);
            return builder;
        }

        public final Builder setPaddingTop(int value) {
            Builder builder = this;
            builder.paddingTop = ContextExtensionKt.dp2Px(builder.context, value);
            return builder;
        }

        public final Builder setPaddingRight(int value) {
            Builder builder = this;
            builder.paddingRight = ContextExtensionKt.dp2Px(builder.context, value);
            return builder;
        }

        public final Builder setPaddingBottom(int value) {
            Builder builder = this;
            builder.paddingBottom = ContextExtensionKt.dp2Px(builder.context, value);
            return builder;
        }

        public final Builder setSpace(int value) {
            Builder builder = this;
            builder.space = ContextExtensionKt.dp2Px(builder.context, value);
            return builder;
        }

        public final Builder setArrowVisible(boolean value) {
            Builder builder = this;
            builder.arrowVisible = value;
            return builder;
        }

        public final Builder setArrowColor(int value) {
            Builder builder = this;
            builder.arrowColor = value;
            return builder;
        }

        public final Builder setArrowColorResource(int value) {
            Builder builder = this;
            builder.arrowColor = ContextExtensionKt.contextColor(builder.context, value);
            return builder;
        }

        public final Builder setArrowSize(int value) {
            Builder builder = this;
            builder.arrowSize = ContextExtensionKt.dp2Px(builder.context, value);
            return builder;
        }

        public final Builder setArrowPosition(float value) {
            Builder builder = this;
            builder.arrowPosition = value;
            return builder;
        }

        public final Builder setArrowOrientation(ArrowOrientation value) {
            Intrinsics.checkParameterIsNotNull(value, "value");
            Builder builder = this;
            builder.arrowOrientation = value;
            return builder;
        }

        public final Builder setArrowDrawable(Drawable value) {
            Builder builder = this;
            builder.arrowDrawable = value != null ? value.mutate() : null;
            return builder;
        }

        public final Builder setArrowDrawableResource(int value) {
            Builder builder = this;
            Drawable drawableContextDrawable = ContextExtensionKt.contextDrawable(builder.context, value);
            builder.arrowDrawable = drawableContextDrawable != null ? drawableContextDrawable.mutate() : null;
            return builder;
        }

        public final Builder setBackgroundColor(int value) {
            Builder builder = this;
            builder.backgroundColor = value;
            return builder;
        }

        public final Builder setBackgroundColorResource(int value) {
            Builder builder = this;
            builder.backgroundColor = ContextExtensionKt.contextColor(builder.context, value);
            return builder;
        }

        public final Builder setBackgroundDrawable(Drawable value) {
            Builder builder = this;
            builder.backgroundDrawable = value != null ? value.mutate() : null;
            return builder;
        }

        public final Builder setBackgroundDrawableResource(int value) {
            Builder builder = this;
            Drawable drawableContextDrawable = ContextExtensionKt.contextDrawable(builder.context, value);
            builder.backgroundDrawable = drawableContextDrawable != null ? drawableContextDrawable.mutate() : null;
            return builder;
        }

        public final Builder setCornerRadius(float value) {
            Builder builder = this;
            builder.cornerRadius = ContextExtensionKt.dp2Px(builder.context, value);
            return builder;
        }

        public final Builder setText(String value) {
            Intrinsics.checkParameterIsNotNull(value, "value");
            Builder builder = this;
            builder.text = value;
            return builder;
        }

        public final Builder setTextResource(int value) {
            Builder builder = this;
            String string = builder.context.getString(value);
            Intrinsics.checkExpressionValueIsNotNull(string, "context.getString(value)");
            builder.text = string;
            return builder;
        }

        public final Builder setTextColor(int value) {
            Builder builder = this;
            builder.textColor = value;
            return builder;
        }

        public final Builder setTextColorResource(int value) {
            Builder builder = this;
            builder.textColor = ContextExtensionKt.contextColor(builder.context, value);
            return builder;
        }

        public final Builder setTextSize(float value) {
            Builder builder = this;
            builder.textSize = value;
            return builder;
        }

        public final Builder setTextTypeface(int value) {
            Builder builder = this;
            builder.textTypeface = value;
            return builder;
        }

        public final Builder setTextTypeface(Typeface value) {
            Intrinsics.checkParameterIsNotNull(value, "value");
            Builder builder = this;
            builder.textTypefaceObject = value;
            return builder;
        }

        public final Builder setTextForm(TextForm value) {
            Intrinsics.checkParameterIsNotNull(value, "value");
            Builder builder = this;
            builder.textForm = value;
            return builder;
        }

        public final Builder setIconDrawable(Drawable value) {
            Builder builder = this;
            builder.iconDrawable = value != null ? value.mutate() : null;
            return builder;
        }

        public final Builder setIconDrawableResource(int value) {
            Builder builder = this;
            Drawable drawableContextDrawable = ContextExtensionKt.contextDrawable(builder.context, value);
            builder.iconDrawable = drawableContextDrawable != null ? drawableContextDrawable.mutate() : null;
            return builder;
        }

        public final Builder setIconSize(int value) {
            Builder builder = this;
            builder.iconSize = ContextExtensionKt.dp2Px(builder.context, value);
            return builder;
        }

        public final Builder setIconColor(int value) {
            Builder builder = this;
            builder.iconColor = value;
            return builder;
        }

        public final Builder setIconColorResource(int value) {
            Builder builder = this;
            builder.iconColor = ContextExtensionKt.contextColor(builder.context, value);
            return builder;
        }

        public final Builder setIconSpace(int value) {
            Builder builder = this;
            builder.iconSpace = ContextExtensionKt.dp2Px(builder.context, value);
            return builder;
        }

        public final Builder setIconForm(IconForm value) {
            Intrinsics.checkParameterIsNotNull(value, "value");
            Builder builder = this;
            builder.iconForm = value;
            return builder;
        }

        public final Builder setAlpha(float value) {
            Builder builder = this;
            builder.alpha = value;
            return builder;
        }

        public final Builder setElevation(int value) {
            Builder builder = this;
            builder.elevation = ContextExtensionKt.dp2Px(builder.context, value);
            return builder;
        }

        public final Builder setLayout(int layout) {
            Builder builder = this;
            builder.layout = layout;
            return builder;
        }

        public final Builder setLifecycleOwner(LifecycleOwner value) {
            Builder builder = this;
            builder.lifecycleOwner = value;
            return builder;
        }

        public final Builder setBalloonAnimation(BalloonAnimation value) {
            Intrinsics.checkParameterIsNotNull(value, "value");
            Builder builder = this;
            builder.balloonAnimation = value;
            return builder;
        }

        public final Builder setBalloonAnimationStyle(int value) {
            Builder builder = this;
            builder.balloonAnimationStyle = value;
            return builder;
        }

        public final Builder setOnBalloonClickListener(OnBalloonClickListener value) {
            Intrinsics.checkParameterIsNotNull(value, "value");
            Builder builder = this;
            builder.onBalloonClickListener = value;
            return builder;
        }

        public final Builder setOnBalloonDismissListener(OnBalloonDismissListener value) {
            Intrinsics.checkParameterIsNotNull(value, "value");
            Builder builder = this;
            builder.onBalloonDismissListener = value;
            return builder;
        }

        public final Builder setOnBalloonOutsideTouchListener(OnBalloonOutsideTouchListener value) {
            Intrinsics.checkParameterIsNotNull(value, "value");
            Builder builder = this;
            builder.onBalloonOutsideTouchListener = value;
            return builder;
        }

        public final Builder setOnBalloonClickListener(final Function1<? super View, Unit> unit) {
            Intrinsics.checkParameterIsNotNull(unit, "unit");
            Builder builder = this;
            builder.onBalloonClickListener = new OnBalloonClickListener() { // from class: com.skydoves.balloon.Balloon$Builder$setOnBalloonClickListener$$inlined$apply$lambda$1
                @Override // com.skydoves.balloon.OnBalloonClickListener
                public void onBalloonClick(View view) {
                    Intrinsics.checkParameterIsNotNull(view, "view");
                    unit.invoke(view);
                }
            };
            return builder;
        }

        public final Builder setOnBalloonDismissListener(final Function0<Unit> unit) {
            Intrinsics.checkParameterIsNotNull(unit, "unit");
            Builder builder = this;
            builder.onBalloonDismissListener = new OnBalloonDismissListener() { // from class: com.skydoves.balloon.Balloon$Builder$setOnBalloonDismissListener$$inlined$apply$lambda$1
                @Override // com.skydoves.balloon.OnBalloonDismissListener
                public void onBalloonDismiss() {
                    unit.invoke();
                }
            };
            return builder;
        }

        public final Builder setOnBalloonOutsideTouchListener(final Function2<? super View, ? super MotionEvent, Unit> unit) {
            Intrinsics.checkParameterIsNotNull(unit, "unit");
            Builder builder = this;
            builder.onBalloonOutsideTouchListener = new OnBalloonOutsideTouchListener() { // from class: com.skydoves.balloon.Balloon$Builder$setOnBalloonOutsideTouchListener$$inlined$apply$lambda$1
                @Override // com.skydoves.balloon.OnBalloonOutsideTouchListener
                public void onBalloonOutsideTouch(View view, MotionEvent event) {
                    Intrinsics.checkParameterIsNotNull(view, "view");
                    Intrinsics.checkParameterIsNotNull(event, "event");
                    unit.invoke(view, event);
                }
            };
            return builder;
        }

        public final Builder setDismissWhenTouchOutside(boolean value) {
            Builder builder = this;
            builder.dismissWhenTouchOutside = value;
            return builder;
        }

        public final Builder setDismissWhenShowAgain(boolean value) {
            Builder builder = this;
            builder.dismissWhenShowAgain = value;
            return builder;
        }

        public final Builder setDismissWhenClicked(boolean value) {
            Builder builder = this;
            builder.dismissWhenClicked = value;
            return builder;
        }

        public final Builder setAutoDismissDuration(long value) {
            Builder builder = this;
            builder.autoDismissDuration = value;
            return builder;
        }

        public final Builder setPreferenceName(String value) {
            Intrinsics.checkParameterIsNotNull(value, "value");
            Builder builder = this;
            builder.preferenceName = value;
            return builder;
        }

        public final Builder setShowTime(int value) {
            Builder builder = this;
            builder.showTimes = value;
            return builder;
        }

        public final Builder isRtlSupport(boolean value) {
            Builder builder = this;
            builder.isRtlSupport = value;
            return builder;
        }

        public final Balloon build() {
            return new Balloon(this.context, this);
        }
    }

    public final void show(final View anchor) {
        Intrinsics.checkParameterIsNotNull(anchor, "anchor");
        if (!getIsShowing()) {
            this.isShowing = true;
            String str = this.builder.preferenceName;
            if (str != null) {
                if (!this.balloonPersistence.shouldShowUP(str, this.builder.showTimes)) {
                    return;
                } else {
                    this.balloonPersistence.putIncrementedTimes(str);
                }
            }
            long j = this.builder.autoDismissDuration;
            if (j != -1) {
                dismissWithDelay(j);
            }
            anchor.post(new Runnable() { // from class: com.skydoves.balloon.Balloon$show$$inlined$show$1
                @Override // java.lang.Runnable
                public final void run() {
                    this.this$0$inline_fun.bodyView.measure(0, 0);
                    this.this$0$inline_fun.bodyWindow.setWidth(this.this$0$inline_fun.getMeasureWidth());
                    this.this$0$inline_fun.bodyWindow.setHeight(this.this$0$inline_fun.getMeasureHeight());
                    LinearLayout linearLayout = (LinearLayout) this.this$0$inline_fun.bodyView.findViewById(R.id.balloon_detail);
                    Intrinsics.checkExpressionValueIsNotNull(linearLayout, "this.bodyView.balloon_detail");
                    linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                    this.this$0$inline_fun.applyBalloonAnimation();
                    this.bodyWindow.showAsDropDown(anchor, this.supportRtlLayoutFactor * ((anchor.getMeasuredWidth() / 2) - (this.getMeasureWidth() / 2)), (-this.getMeasureHeight()) - (anchor.getMeasuredHeight() / 2));
                }
            });
            return;
        }
        if (this.builder.dismissWhenShowAgain) {
            dismiss();
        }
    }

    public final Balloon relayShow(final Balloon balloon, final View anchor) {
        Intrinsics.checkParameterIsNotNull(balloon, "balloon");
        Intrinsics.checkParameterIsNotNull(anchor, "anchor");
        setOnBalloonDismissListener(new Function0<Unit>() { // from class: com.skydoves.balloon.Balloon$relayShow$$inlined$relay$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.$balloon.show(anchor);
            }
        });
        return balloon;
    }

    public final void show(final View anchor, final int xOff, final int yOff) {
        Intrinsics.checkParameterIsNotNull(anchor, "anchor");
        if (!getIsShowing()) {
            this.isShowing = true;
            String str = this.builder.preferenceName;
            if (str != null) {
                if (!this.balloonPersistence.shouldShowUP(str, this.builder.showTimes)) {
                    return;
                } else {
                    this.balloonPersistence.putIncrementedTimes(str);
                }
            }
            long j = this.builder.autoDismissDuration;
            if (j != -1) {
                dismissWithDelay(j);
            }
            anchor.post(new Runnable() { // from class: com.skydoves.balloon.Balloon$show$$inlined$show$2
                @Override // java.lang.Runnable
                public final void run() {
                    this.this$0$inline_fun.bodyView.measure(0, 0);
                    this.this$0$inline_fun.bodyWindow.setWidth(this.this$0$inline_fun.getMeasureWidth());
                    this.this$0$inline_fun.bodyWindow.setHeight(this.this$0$inline_fun.getMeasureHeight());
                    LinearLayout linearLayout = (LinearLayout) this.this$0$inline_fun.bodyView.findViewById(R.id.balloon_detail);
                    Intrinsics.checkExpressionValueIsNotNull(linearLayout, "this.bodyView.balloon_detail");
                    linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                    this.this$0$inline_fun.applyBalloonAnimation();
                    this.bodyWindow.showAsDropDown(anchor, xOff, yOff);
                }
            });
            return;
        }
        if (this.builder.dismissWhenShowAgain) {
            dismiss();
        }
    }

    public final Balloon relayShow(final Balloon balloon, final View anchor, final int xOff, final int yOff) {
        Intrinsics.checkParameterIsNotNull(balloon, "balloon");
        Intrinsics.checkParameterIsNotNull(anchor, "anchor");
        setOnBalloonDismissListener(new Function0<Unit>() { // from class: com.skydoves.balloon.Balloon$relayShow$$inlined$relay$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.$balloon.show(anchor, xOff, yOff);
            }
        });
        return balloon;
    }

    public final void showAsDropDown(final View anchor) {
        Intrinsics.checkParameterIsNotNull(anchor, "anchor");
        if (!getIsShowing()) {
            this.isShowing = true;
            String str = this.builder.preferenceName;
            if (str != null) {
                if (!this.balloonPersistence.shouldShowUP(str, this.builder.showTimes)) {
                    return;
                } else {
                    this.balloonPersistence.putIncrementedTimes(str);
                }
            }
            long j = this.builder.autoDismissDuration;
            if (j != -1) {
                dismissWithDelay(j);
            }
            anchor.post(new Runnable() { // from class: com.skydoves.balloon.Balloon$showAsDropDown$$inlined$show$1
                @Override // java.lang.Runnable
                public final void run() {
                    this.this$0$inline_fun.bodyView.measure(0, 0);
                    this.this$0$inline_fun.bodyWindow.setWidth(this.this$0$inline_fun.getMeasureWidth());
                    this.this$0$inline_fun.bodyWindow.setHeight(this.this$0$inline_fun.getMeasureHeight());
                    LinearLayout linearLayout = (LinearLayout) this.this$0$inline_fun.bodyView.findViewById(R.id.balloon_detail);
                    Intrinsics.checkExpressionValueIsNotNull(linearLayout, "this.bodyView.balloon_detail");
                    linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                    this.this$0$inline_fun.applyBalloonAnimation();
                    this.bodyWindow.showAsDropDown(anchor);
                }
            });
            return;
        }
        if (this.builder.dismissWhenShowAgain) {
            dismiss();
        }
    }

    public final Balloon relayShowAsDropDown(final Balloon balloon, final View anchor) {
        Intrinsics.checkParameterIsNotNull(balloon, "balloon");
        Intrinsics.checkParameterIsNotNull(anchor, "anchor");
        setOnBalloonDismissListener(new Function0<Unit>() { // from class: com.skydoves.balloon.Balloon$relayShowAsDropDown$$inlined$relay$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.$balloon.showAsDropDown(anchor);
            }
        });
        return balloon;
    }

    public final void showAsDropDown(final View anchor, final int xOff, final int yOff) {
        Intrinsics.checkParameterIsNotNull(anchor, "anchor");
        if (!getIsShowing()) {
            this.isShowing = true;
            String str = this.builder.preferenceName;
            if (str != null) {
                if (!this.balloonPersistence.shouldShowUP(str, this.builder.showTimes)) {
                    return;
                } else {
                    this.balloonPersistence.putIncrementedTimes(str);
                }
            }
            long j = this.builder.autoDismissDuration;
            if (j != -1) {
                dismissWithDelay(j);
            }
            anchor.post(new Runnable() { // from class: com.skydoves.balloon.Balloon$showAsDropDown$$inlined$show$2
                @Override // java.lang.Runnable
                public final void run() {
                    this.this$0$inline_fun.bodyView.measure(0, 0);
                    this.this$0$inline_fun.bodyWindow.setWidth(this.this$0$inline_fun.getMeasureWidth());
                    this.this$0$inline_fun.bodyWindow.setHeight(this.this$0$inline_fun.getMeasureHeight());
                    LinearLayout linearLayout = (LinearLayout) this.this$0$inline_fun.bodyView.findViewById(R.id.balloon_detail);
                    Intrinsics.checkExpressionValueIsNotNull(linearLayout, "this.bodyView.balloon_detail");
                    linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                    this.this$0$inline_fun.applyBalloonAnimation();
                    this.bodyWindow.showAsDropDown(anchor, xOff, yOff);
                }
            });
            return;
        }
        if (this.builder.dismissWhenShowAgain) {
            dismiss();
        }
    }

    public final Balloon relayShowAsDropDown(final Balloon balloon, final View anchor, final int xOff, final int yOff) {
        Intrinsics.checkParameterIsNotNull(balloon, "balloon");
        Intrinsics.checkParameterIsNotNull(anchor, "anchor");
        setOnBalloonDismissListener(new Function0<Unit>() { // from class: com.skydoves.balloon.Balloon$relayShowAsDropDown$$inlined$relay$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.$balloon.showAsDropDown(anchor, xOff, yOff);
            }
        });
        return balloon;
    }

    public final void showAlignTop(final View anchor) {
        Intrinsics.checkParameterIsNotNull(anchor, "anchor");
        if (!getIsShowing()) {
            this.isShowing = true;
            String str = this.builder.preferenceName;
            if (str != null) {
                if (!this.balloonPersistence.shouldShowUP(str, this.builder.showTimes)) {
                    return;
                } else {
                    this.balloonPersistence.putIncrementedTimes(str);
                }
            }
            long j = this.builder.autoDismissDuration;
            if (j != -1) {
                dismissWithDelay(j);
            }
            anchor.post(new Runnable() { // from class: com.skydoves.balloon.Balloon$showAlignTop$$inlined$show$1
                @Override // java.lang.Runnable
                public final void run() {
                    this.this$0$inline_fun.bodyView.measure(0, 0);
                    this.this$0$inline_fun.bodyWindow.setWidth(this.this$0$inline_fun.getMeasureWidth());
                    this.this$0$inline_fun.bodyWindow.setHeight(this.this$0$inline_fun.getMeasureHeight());
                    LinearLayout linearLayout = (LinearLayout) this.this$0$inline_fun.bodyView.findViewById(R.id.balloon_detail);
                    Intrinsics.checkExpressionValueIsNotNull(linearLayout, "this.bodyView.balloon_detail");
                    linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                    this.this$0$inline_fun.applyBalloonAnimation();
                    this.bodyWindow.showAsDropDown(anchor, this.supportRtlLayoutFactor * ((anchor.getMeasuredWidth() / 2) - (this.getMeasureWidth() / 2)), (-this.getMeasureHeight()) - anchor.getMeasuredHeight());
                }
            });
            return;
        }
        if (this.builder.dismissWhenShowAgain) {
            dismiss();
        }
    }

    public final Balloon relayShowAlignTop(final Balloon balloon, final View anchor) {
        Intrinsics.checkParameterIsNotNull(balloon, "balloon");
        Intrinsics.checkParameterIsNotNull(anchor, "anchor");
        setOnBalloonDismissListener(new Function0<Unit>() { // from class: com.skydoves.balloon.Balloon$relayShowAlignTop$$inlined$relay$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.$balloon.showAlignTop(anchor);
            }
        });
        return balloon;
    }

    public final void showAlignTop(final View anchor, final int xOff, final int yOff) {
        Intrinsics.checkParameterIsNotNull(anchor, "anchor");
        if (!getIsShowing()) {
            this.isShowing = true;
            String str = this.builder.preferenceName;
            if (str != null) {
                if (!this.balloonPersistence.shouldShowUP(str, this.builder.showTimes)) {
                    return;
                } else {
                    this.balloonPersistence.putIncrementedTimes(str);
                }
            }
            long j = this.builder.autoDismissDuration;
            if (j != -1) {
                dismissWithDelay(j);
            }
            anchor.post(new Runnable() { // from class: com.skydoves.balloon.Balloon$showAlignTop$$inlined$show$2
                @Override // java.lang.Runnable
                public final void run() {
                    this.this$0$inline_fun.bodyView.measure(0, 0);
                    this.this$0$inline_fun.bodyWindow.setWidth(this.this$0$inline_fun.getMeasureWidth());
                    this.this$0$inline_fun.bodyWindow.setHeight(this.this$0$inline_fun.getMeasureHeight());
                    LinearLayout linearLayout = (LinearLayout) this.this$0$inline_fun.bodyView.findViewById(R.id.balloon_detail);
                    Intrinsics.checkExpressionValueIsNotNull(linearLayout, "this.bodyView.balloon_detail");
                    linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                    this.this$0$inline_fun.applyBalloonAnimation();
                    this.bodyWindow.showAsDropDown(anchor, this.supportRtlLayoutFactor * (((anchor.getMeasuredWidth() / 2) - (this.getMeasureWidth() / 2)) + xOff), ((-this.getMeasureHeight()) - anchor.getMeasuredHeight()) + yOff);
                }
            });
            return;
        }
        if (this.builder.dismissWhenShowAgain) {
            dismiss();
        }
    }

    public final Balloon relayShowAlignTop(final Balloon balloon, final View anchor, final int xOff, final int yOff) {
        Intrinsics.checkParameterIsNotNull(balloon, "balloon");
        Intrinsics.checkParameterIsNotNull(anchor, "anchor");
        setOnBalloonDismissListener(new Function0<Unit>() { // from class: com.skydoves.balloon.Balloon$relayShowAlignTop$$inlined$relay$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.$balloon.showAlignTop(anchor, xOff, yOff);
            }
        });
        return balloon;
    }

    public final void showAlignBottom(final View anchor) {
        Intrinsics.checkParameterIsNotNull(anchor, "anchor");
        if (!getIsShowing()) {
            this.isShowing = true;
            String str = this.builder.preferenceName;
            if (str != null) {
                if (!this.balloonPersistence.shouldShowUP(str, this.builder.showTimes)) {
                    return;
                } else {
                    this.balloonPersistence.putIncrementedTimes(str);
                }
            }
            long j = this.builder.autoDismissDuration;
            if (j != -1) {
                dismissWithDelay(j);
            }
            anchor.post(new Runnable() { // from class: com.skydoves.balloon.Balloon$showAlignBottom$$inlined$show$1
                @Override // java.lang.Runnable
                public final void run() {
                    this.this$0$inline_fun.bodyView.measure(0, 0);
                    this.this$0$inline_fun.bodyWindow.setWidth(this.this$0$inline_fun.getMeasureWidth());
                    this.this$0$inline_fun.bodyWindow.setHeight(this.this$0$inline_fun.getMeasureHeight());
                    LinearLayout linearLayout = (LinearLayout) this.this$0$inline_fun.bodyView.findViewById(R.id.balloon_detail);
                    Intrinsics.checkExpressionValueIsNotNull(linearLayout, "this.bodyView.balloon_detail");
                    linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                    this.this$0$inline_fun.applyBalloonAnimation();
                    this.bodyWindow.showAsDropDown(anchor, this.supportRtlLayoutFactor * ((anchor.getMeasuredWidth() / 2) - (this.getMeasureWidth() / 2)), 0);
                }
            });
            return;
        }
        if (this.builder.dismissWhenShowAgain) {
            dismiss();
        }
    }

    public final Balloon relayShowAlignBottom(final Balloon balloon, final View anchor) {
        Intrinsics.checkParameterIsNotNull(balloon, "balloon");
        Intrinsics.checkParameterIsNotNull(anchor, "anchor");
        setOnBalloonDismissListener(new Function0<Unit>() { // from class: com.skydoves.balloon.Balloon$relayShowAlignBottom$$inlined$relay$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.$balloon.showAlignBottom(anchor);
            }
        });
        return balloon;
    }

    public final void showAlignBottom(final View anchor, final int xOff, final int yOff) {
        Intrinsics.checkParameterIsNotNull(anchor, "anchor");
        if (!getIsShowing()) {
            this.isShowing = true;
            String str = this.builder.preferenceName;
            if (str != null) {
                if (!this.balloonPersistence.shouldShowUP(str, this.builder.showTimes)) {
                    return;
                } else {
                    this.balloonPersistence.putIncrementedTimes(str);
                }
            }
            long j = this.builder.autoDismissDuration;
            if (j != -1) {
                dismissWithDelay(j);
            }
            anchor.post(new Runnable() { // from class: com.skydoves.balloon.Balloon$showAlignBottom$$inlined$show$2
                @Override // java.lang.Runnable
                public final void run() {
                    this.this$0$inline_fun.bodyView.measure(0, 0);
                    this.this$0$inline_fun.bodyWindow.setWidth(this.this$0$inline_fun.getMeasureWidth());
                    this.this$0$inline_fun.bodyWindow.setHeight(this.this$0$inline_fun.getMeasureHeight());
                    LinearLayout linearLayout = (LinearLayout) this.this$0$inline_fun.bodyView.findViewById(R.id.balloon_detail);
                    Intrinsics.checkExpressionValueIsNotNull(linearLayout, "this.bodyView.balloon_detail");
                    linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                    this.this$0$inline_fun.applyBalloonAnimation();
                    this.bodyWindow.showAsDropDown(anchor, this.supportRtlLayoutFactor * (((anchor.getMeasuredWidth() / 2) - (this.getMeasureWidth() / 2)) + xOff), yOff);
                }
            });
            return;
        }
        if (this.builder.dismissWhenShowAgain) {
            dismiss();
        }
    }

    public final Balloon relayShowAlignBottom(final Balloon balloon, final View anchor, final int xOff, final int yOff) {
        Intrinsics.checkParameterIsNotNull(balloon, "balloon");
        Intrinsics.checkParameterIsNotNull(anchor, "anchor");
        setOnBalloonDismissListener(new Function0<Unit>() { // from class: com.skydoves.balloon.Balloon$relayShowAlignBottom$$inlined$relay$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.$balloon.showAlignBottom(anchor, xOff, yOff);
            }
        });
        return balloon;
    }

    public final void showAlignRight(final View anchor) {
        Intrinsics.checkParameterIsNotNull(anchor, "anchor");
        if (!getIsShowing()) {
            this.isShowing = true;
            String str = this.builder.preferenceName;
            if (str != null) {
                if (!this.balloonPersistence.shouldShowUP(str, this.builder.showTimes)) {
                    return;
                } else {
                    this.balloonPersistence.putIncrementedTimes(str);
                }
            }
            long j = this.builder.autoDismissDuration;
            if (j != -1) {
                dismissWithDelay(j);
            }
            anchor.post(new Runnable() { // from class: com.skydoves.balloon.Balloon$showAlignRight$$inlined$show$1
                @Override // java.lang.Runnable
                public final void run() {
                    this.this$0$inline_fun.bodyView.measure(0, 0);
                    this.this$0$inline_fun.bodyWindow.setWidth(this.this$0$inline_fun.getMeasureWidth());
                    this.this$0$inline_fun.bodyWindow.setHeight(this.this$0$inline_fun.getMeasureHeight());
                    LinearLayout linearLayout = (LinearLayout) this.this$0$inline_fun.bodyView.findViewById(R.id.balloon_detail);
                    Intrinsics.checkExpressionValueIsNotNull(linearLayout, "this.bodyView.balloon_detail");
                    linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                    this.this$0$inline_fun.applyBalloonAnimation();
                    PopupWindow popupWindow = this.bodyWindow;
                    View view = anchor;
                    popupWindow.showAsDropDown(view, view.getMeasuredWidth(), (-(this.getMeasureHeight() / 2)) - (anchor.getMeasuredHeight() / 2));
                }
            });
            return;
        }
        if (this.builder.dismissWhenShowAgain) {
            dismiss();
        }
    }

    public final Balloon relayShowAlignRight(final Balloon balloon, final View anchor) {
        Intrinsics.checkParameterIsNotNull(balloon, "balloon");
        Intrinsics.checkParameterIsNotNull(anchor, "anchor");
        setOnBalloonDismissListener(new Function0<Unit>() { // from class: com.skydoves.balloon.Balloon$relayShowAlignRight$$inlined$relay$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.$balloon.showAlignRight(anchor);
            }
        });
        return balloon;
    }

    public final void showAlignRight(final View anchor, final int xOff, final int yOff) {
        Intrinsics.checkParameterIsNotNull(anchor, "anchor");
        if (!getIsShowing()) {
            this.isShowing = true;
            String str = this.builder.preferenceName;
            if (str != null) {
                if (!this.balloonPersistence.shouldShowUP(str, this.builder.showTimes)) {
                    return;
                } else {
                    this.balloonPersistence.putIncrementedTimes(str);
                }
            }
            long j = this.builder.autoDismissDuration;
            if (j != -1) {
                dismissWithDelay(j);
            }
            anchor.post(new Runnable() { // from class: com.skydoves.balloon.Balloon$showAlignRight$$inlined$show$2
                @Override // java.lang.Runnable
                public final void run() {
                    this.this$0$inline_fun.bodyView.measure(0, 0);
                    this.this$0$inline_fun.bodyWindow.setWidth(this.this$0$inline_fun.getMeasureWidth());
                    this.this$0$inline_fun.bodyWindow.setHeight(this.this$0$inline_fun.getMeasureHeight());
                    LinearLayout linearLayout = (LinearLayout) this.this$0$inline_fun.bodyView.findViewById(R.id.balloon_detail);
                    Intrinsics.checkExpressionValueIsNotNull(linearLayout, "this.bodyView.balloon_detail");
                    linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                    this.this$0$inline_fun.applyBalloonAnimation();
                    PopupWindow popupWindow = this.bodyWindow;
                    View view = anchor;
                    popupWindow.showAsDropDown(view, view.getMeasuredWidth() + xOff, ((-(this.getMeasureHeight() / 2)) - (anchor.getMeasuredHeight() / 2)) + yOff);
                }
            });
            return;
        }
        if (this.builder.dismissWhenShowAgain) {
            dismiss();
        }
    }

    public final Balloon relayShowAlignRight(final Balloon balloon, final View anchor, final int xOff, final int yOff) {
        Intrinsics.checkParameterIsNotNull(balloon, "balloon");
        Intrinsics.checkParameterIsNotNull(anchor, "anchor");
        setOnBalloonDismissListener(new Function0<Unit>() { // from class: com.skydoves.balloon.Balloon$relayShowAlignRight$$inlined$relay$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.$balloon.showAlignRight(anchor, xOff, yOff);
            }
        });
        return balloon;
    }

    public final void showAlignLeft(final View anchor) {
        Intrinsics.checkParameterIsNotNull(anchor, "anchor");
        if (!getIsShowing()) {
            this.isShowing = true;
            String str = this.builder.preferenceName;
            if (str != null) {
                if (!this.balloonPersistence.shouldShowUP(str, this.builder.showTimes)) {
                    return;
                } else {
                    this.balloonPersistence.putIncrementedTimes(str);
                }
            }
            long j = this.builder.autoDismissDuration;
            if (j != -1) {
                dismissWithDelay(j);
            }
            anchor.post(new Runnable() { // from class: com.skydoves.balloon.Balloon$showAlignLeft$$inlined$show$1
                @Override // java.lang.Runnable
                public final void run() {
                    this.this$0$inline_fun.bodyView.measure(0, 0);
                    this.this$0$inline_fun.bodyWindow.setWidth(this.this$0$inline_fun.getMeasureWidth());
                    this.this$0$inline_fun.bodyWindow.setHeight(this.this$0$inline_fun.getMeasureHeight());
                    LinearLayout linearLayout = (LinearLayout) this.this$0$inline_fun.bodyView.findViewById(R.id.balloon_detail);
                    Intrinsics.checkExpressionValueIsNotNull(linearLayout, "this.bodyView.balloon_detail");
                    linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                    this.this$0$inline_fun.applyBalloonAnimation();
                    this.bodyWindow.showAsDropDown(anchor, -this.getMeasureWidth(), (-(this.getMeasureHeight() / 2)) - (anchor.getMeasuredHeight() / 2));
                }
            });
            return;
        }
        if (this.builder.dismissWhenShowAgain) {
            dismiss();
        }
    }

    public final Balloon relayShowAlignLeft(final Balloon balloon, final View anchor) {
        Intrinsics.checkParameterIsNotNull(balloon, "balloon");
        Intrinsics.checkParameterIsNotNull(anchor, "anchor");
        setOnBalloonDismissListener(new Function0<Unit>() { // from class: com.skydoves.balloon.Balloon$relayShowAlignLeft$$inlined$relay$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.$balloon.showAlignLeft(anchor);
            }
        });
        return balloon;
    }

    public final void showAlignLeft(final View anchor, final int xOff, final int yOff) {
        Intrinsics.checkParameterIsNotNull(anchor, "anchor");
        if (!getIsShowing()) {
            this.isShowing = true;
            String str = this.builder.preferenceName;
            if (str != null) {
                if (!this.balloonPersistence.shouldShowUP(str, this.builder.showTimes)) {
                    return;
                } else {
                    this.balloonPersistence.putIncrementedTimes(str);
                }
            }
            long j = this.builder.autoDismissDuration;
            if (j != -1) {
                dismissWithDelay(j);
            }
            anchor.post(new Runnable() { // from class: com.skydoves.balloon.Balloon$showAlignLeft$$inlined$show$2
                @Override // java.lang.Runnable
                public final void run() {
                    this.this$0$inline_fun.bodyView.measure(0, 0);
                    this.this$0$inline_fun.bodyWindow.setWidth(this.this$0$inline_fun.getMeasureWidth());
                    this.this$0$inline_fun.bodyWindow.setHeight(this.this$0$inline_fun.getMeasureHeight());
                    LinearLayout linearLayout = (LinearLayout) this.this$0$inline_fun.bodyView.findViewById(R.id.balloon_detail);
                    Intrinsics.checkExpressionValueIsNotNull(linearLayout, "this.bodyView.balloon_detail");
                    linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                    this.this$0$inline_fun.applyBalloonAnimation();
                    this.bodyWindow.showAsDropDown(anchor, (-this.getMeasureWidth()) + xOff, ((-(this.getMeasureHeight() / 2)) - (anchor.getMeasuredHeight() / 2)) + yOff);
                }
            });
            return;
        }
        if (this.builder.dismissWhenShowAgain) {
            dismiss();
        }
    }

    public final Balloon relayShowAlignLeft(final Balloon balloon, final View anchor, final int xOff, final int yOff) {
        Intrinsics.checkParameterIsNotNull(balloon, "balloon");
        Intrinsics.checkParameterIsNotNull(anchor, "anchor");
        setOnBalloonDismissListener(new Function0<Unit>() { // from class: com.skydoves.balloon.Balloon$relayShowAlignLeft$$inlined$relay$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.$balloon.showAlignLeft(anchor, xOff, yOff);
            }
        });
        return balloon;
    }
}
