package com.android.systemui.statusbar.notification.row.ui.viewmodel;

import android.graphics.drawable.Drawable;
import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class FacePile extends ConversationAvatar {
    public final int bottomBackgroundColor;
    private final Drawable bottomIconDrawable;
    private final Drawable topIconDrawable;

    public FacePile(Drawable drawable, Drawable drawable2, int i) {
        this.topIconDrawable = drawable;
        this.bottomIconDrawable = drawable2;
        this.bottomBackgroundColor = i;
    }

    public final Drawable component1() {
        return this.topIconDrawable;
    }

    public final Drawable component2() {
        return this.bottomIconDrawable;
    }

    public final FacePile copy(Drawable drawable, Drawable drawable2, int i) {
        return new FacePile(drawable, drawable2, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FacePile)) {
            return false;
        }
        FacePile facePile = (FacePile) obj;
        return Intrinsics.areEqual(this.topIconDrawable, facePile.topIconDrawable) && Intrinsics.areEqual(this.bottomIconDrawable, facePile.bottomIconDrawable) && this.bottomBackgroundColor == facePile.bottomBackgroundColor;
    }

    public final int getBottomBackgroundColor() {
        return this.bottomBackgroundColor;
    }

    public final Drawable getBottomIconDrawable() {
        return this.bottomIconDrawable;
    }

    public final Drawable getTopIconDrawable() {
        return this.topIconDrawable;
    }

    public final int hashCode() {
        Drawable drawable = this.topIconDrawable;
        int iHashCode = (drawable == null ? 0 : drawable.hashCode()) * 31;
        Drawable drawable2 = this.bottomIconDrawable;
        return Integer.hashCode(this.bottomBackgroundColor) + ((iHashCode + (drawable2 != null ? drawable2.hashCode() : 0)) * 31);
    }

    public String toString() {
        Drawable drawable = this.topIconDrawable;
        Drawable drawable2 = this.bottomIconDrawable;
        StringBuilder sb = new StringBuilder("FacePile(topIconDrawable=");
        sb.append(drawable);
        sb.append(", bottomIconDrawable=");
        sb.append(drawable2);
        sb.append(", bottomBackgroundColor=");
        return SurfaceContainer$$ExternalSyntheticOutline0.m(this.bottomBackgroundColor, ")", sb);
    }
}
