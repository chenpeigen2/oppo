package com.android.personalcontext.ace.visualizer.templates.utils;

import android.graphics.Bitmap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TintableIcon {
    private final Bitmap bitmap;
    public final boolean tintable;

    public TintableIcon(Bitmap bitmap, boolean z) {
        this.bitmap = bitmap;
        this.tintable = z;
    }

    public final Bitmap component1() {
        return this.bitmap;
    }

    public final TintableIcon copy(Bitmap bitmap, boolean z) {
        return new TintableIcon(bitmap, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TintableIcon)) {
            return false;
        }
        TintableIcon tintableIcon = (TintableIcon) obj;
        return Intrinsics.areEqual(this.bitmap, tintableIcon.bitmap) && this.tintable == tintableIcon.tintable;
    }

    public final Bitmap getBitmap() {
        return this.bitmap;
    }

    public final boolean getTintable() {
        return this.tintable;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.tintable) + (this.bitmap.hashCode() * 31);
    }

    public String toString() {
        return "TintableIcon(bitmap=" + this.bitmap + ", tintable=" + this.tintable + ")";
    }
}
