package com.android.systemui.statusbar.pipeline.mobile.ui.binder;

import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class MobileIconColors {
    public final int contrast;
    public final int tint;

    public MobileIconColors(int i, int i2) {
        this.tint = i;
        this.contrast = i2;
    }

    public final MobileIconColors copy(int i, int i2) {
        return new MobileIconColors(i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MobileIconColors)) {
            return false;
        }
        MobileIconColors mobileIconColors = (MobileIconColors) obj;
        return this.tint == mobileIconColors.tint && this.contrast == mobileIconColors.contrast;
    }

    public final int getContrast() {
        return this.contrast;
    }

    public final int getTint() {
        return this.tint;
    }

    public final int hashCode() {
        return Integer.hashCode(this.contrast) + (Integer.hashCode(this.tint) * 31);
    }

    public String toString() {
        return MutableVectorKt$$ExternalSyntheticOutline0.m("MobileIconColors(tint=", this.tint, this.contrast, ", contrast=", ")");
    }
}
