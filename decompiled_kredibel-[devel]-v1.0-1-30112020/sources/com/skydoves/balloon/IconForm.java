package com.skydoves.balloon;

import android.content.Context;
import android.graphics.drawable.Drawable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IconForm.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001\u0011B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\t\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\r\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0016\u0010\u000f\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\f¨\u0006\u0012"}, d2 = {"Lcom/skydoves/balloon/IconForm;", "", "builder", "Lcom/skydoves/balloon/IconForm$Builder;", "(Lcom/skydoves/balloon/IconForm$Builder;)V", "drawable", "Landroid/graphics/drawable/Drawable;", "getDrawable", "()Landroid/graphics/drawable/Drawable;", "iconColor", "", "getIconColor", "()I", "iconSize", "getIconSize", "iconSpace", "getIconSpace", "Builder", "balloon_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: classes2.dex */
public final class IconForm {
    private final Drawable drawable;
    private final int iconColor;
    private final int iconSize;
    private final int iconSpace;

    public IconForm(Builder builder) {
        Intrinsics.checkParameterIsNotNull(builder, "builder");
        this.drawable = builder.drawable;
        this.iconSize = builder.iconSize;
        this.iconSpace = builder.iconSpace;
        this.iconColor = builder.iconColor;
    }

    public final Drawable getDrawable() {
        return this.drawable;
    }

    public final int getIconSize() {
        return this.iconSize;
    }

    public final int getIconSpace() {
        return this.iconSpace;
    }

    public final int getIconColor() {
        return this.iconColor;
    }

    /* compiled from: IconForm.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\r\u001a\u00020\u000eJ\u0010\u0010\u000f\u001a\u00020\u00002\b\u0010\u0010\u001a\u0004\u0018\u00010\bJ\u0010\u0010\u0011\u001a\u00020\u00002\b\b\u0001\u0010\u0010\u001a\u00020\nJ\u0010\u0010\u0012\u001a\u00020\u00002\b\b\u0001\u0010\u0010\u001a\u00020\nJ\u0010\u0010\u0013\u001a\u00020\u00002\b\b\u0001\u0010\u0010\u001a\u00020\nJ\u0010\u0010\u0014\u001a\u00020\u00002\b\b\u0001\u0010\u0010\u001a\u00020\nJ\u0010\u0010\u0015\u001a\u00020\u00002\b\b\u0001\u0010\u0010\u001a\u00020\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\t\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\f\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/skydoves/balloon/IconForm$Builder;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "drawable", "Landroid/graphics/drawable/Drawable;", "iconColor", "", "iconSize", "iconSpace", "build", "Lcom/skydoves/balloon/IconForm;", "setDrawable", "value", "setDrawableResource", "setIconColor", "setIconColorResource", "setIconSize", "setIconSpace", "balloon_release"}, k = 1, mv = {1, 1, 16})
    @IconFormDsl
    public static final class Builder {
        private final Context context;
        public Drawable drawable;
        public int iconColor;
        public int iconSize;
        public int iconSpace;

        public Builder(Context context) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            this.context = context;
            this.iconSize = ContextExtensionKt.dp2Px(this.context, 28);
            this.iconSpace = ContextExtensionKt.dp2Px(this.context, 8);
            this.iconColor = -1;
        }

        public final Context getContext() {
            return this.context;
        }

        public final Builder setDrawable(Drawable value) {
            Builder builder = this;
            builder.drawable = value;
            return builder;
        }

        public final Builder setDrawableResource(int value) {
            Builder builder = this;
            builder.drawable = ContextExtensionKt.contextDrawable(builder.context, value);
            return builder;
        }

        public final Builder setIconSize(int value) {
            Builder builder = this;
            builder.iconSize = value;
            return builder;
        }

        public final Builder setIconSpace(int value) {
            Builder builder = this;
            builder.iconSpace = value;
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

        public final IconForm build() {
            return new IconForm(this);
        }
    }
}
