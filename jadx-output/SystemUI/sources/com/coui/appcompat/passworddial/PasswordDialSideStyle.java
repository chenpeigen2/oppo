package com.coui.appcompat.passworddial;

import android.graphics.drawable.Drawable;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class PasswordDialSideStyle {
    public static final Companion Companion = new Companion();
    private final CharSequence description;
    private final Drawable drawable;
    public final int type;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Builder {
        private CharSequence description;
        private Drawable drawable;
        public int type;

        public final PasswordDialSideStyle build() {
            return new PasswordDialSideStyle(this.drawable, this.description, this.type);
        }

        public final Builder description(CharSequence charSequence) {
            this.description = charSequence;
            return this;
        }

        public final Builder drawable(Drawable drawable) {
            this.drawable = drawable;
            return this;
        }

        public final Builder type(int i) {
            this.type = i;
            return this;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public PasswordDialSideStyle(Drawable drawable, CharSequence charSequence, int i) {
        this.drawable = drawable;
        this.description = charSequence;
        this.type = i;
    }

    public final Drawable component1() {
        return this.drawable;
    }

    public final CharSequence component2() {
        return this.description;
    }

    public final PasswordDialSideStyle copy(Drawable drawable, CharSequence charSequence, int i) {
        return new PasswordDialSideStyle(drawable, charSequence, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PasswordDialSideStyle)) {
            return false;
        }
        PasswordDialSideStyle passwordDialSideStyle = (PasswordDialSideStyle) obj;
        return Intrinsics.areEqual(this.drawable, passwordDialSideStyle.drawable) && Intrinsics.areEqual(this.description, passwordDialSideStyle.description) && this.type == passwordDialSideStyle.type;
    }

    public final CharSequence getDescription() {
        return this.description;
    }

    public final Drawable getDrawable() {
        return this.drawable;
    }

    public final int getType() {
        return this.type;
    }

    public final int hashCode() {
        Drawable drawable = this.drawable;
        int iHashCode = (drawable == null ? 0 : drawable.hashCode()) * 31;
        CharSequence charSequence = this.description;
        return Integer.hashCode(this.type) + ((iHashCode + (charSequence != null ? charSequence.hashCode() : 0)) * 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("PasswordDialSideStyle(drawable=");
        sb.append(this.drawable);
        sb.append(", description=");
        sb.append((Object) this.description);
        sb.append(", type=");
        return FloatList$$ExternalSyntheticOutline0.m(sb, this.type, ')');
    }
}
