package com.android.systemui.media;

import android.graphics.drawable.Drawable;
import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MediaDeviceDrawableResult {
    private final Drawable icon;
    public final int iconResId;
    private final Drawable iconWithoutTheme;

    public MediaDeviceDrawableResult(Drawable drawable, Drawable drawable2, int i) {
        this.icon = drawable;
        this.iconWithoutTheme = drawable2;
        this.iconResId = i;
    }

    public final Drawable component1() {
        return this.icon;
    }

    public final Drawable component2() {
        return this.iconWithoutTheme;
    }

    public final MediaDeviceDrawableResult copy(Drawable drawable, Drawable drawable2, int i) {
        return new MediaDeviceDrawableResult(drawable, drawable2, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaDeviceDrawableResult)) {
            return false;
        }
        MediaDeviceDrawableResult mediaDeviceDrawableResult = (MediaDeviceDrawableResult) obj;
        return Intrinsics.areEqual(this.icon, mediaDeviceDrawableResult.icon) && Intrinsics.areEqual(this.iconWithoutTheme, mediaDeviceDrawableResult.iconWithoutTheme) && this.iconResId == mediaDeviceDrawableResult.iconResId;
    }

    public final Drawable getIcon() {
        return this.icon;
    }

    public final int getIconResId() {
        return this.iconResId;
    }

    public final Drawable getIconWithoutTheme() {
        return this.iconWithoutTheme;
    }

    public final int hashCode() {
        Drawable drawable = this.icon;
        int iHashCode = (drawable == null ? 0 : drawable.hashCode()) * 31;
        Drawable drawable2 = this.iconWithoutTheme;
        return Integer.hashCode(this.iconResId) + ((iHashCode + (drawable2 != null ? drawable2.hashCode() : 0)) * 31);
    }

    public String toString() {
        Drawable drawable = this.icon;
        Drawable drawable2 = this.iconWithoutTheme;
        StringBuilder sb = new StringBuilder("MediaDeviceDrawableResult(icon=");
        sb.append(drawable);
        sb.append(", iconWithoutTheme=");
        sb.append(drawable2);
        sb.append(", iconResId=");
        return SurfaceContainer$$ExternalSyntheticOutline0.m(this.iconResId, ")", sb);
    }
}
