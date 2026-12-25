package com.android.systemui.keyguard.ui.viewmodel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class BurnInScaleViewModel {
    public final float scale;
    public final boolean scaleClockOnly;

    public BurnInScaleViewModel(float f, boolean z) {
        this.scale = f;
        this.scaleClockOnly = z;
    }

    public final BurnInScaleViewModel copy(float f, boolean z) {
        return new BurnInScaleViewModel(f, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BurnInScaleViewModel)) {
            return false;
        }
        BurnInScaleViewModel burnInScaleViewModel = (BurnInScaleViewModel) obj;
        return Float.compare(this.scale, burnInScaleViewModel.scale) == 0 && this.scaleClockOnly == burnInScaleViewModel.scaleClockOnly;
    }

    public final float getScale() {
        return this.scale;
    }

    public final boolean getScaleClockOnly() {
        return this.scaleClockOnly;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.scaleClockOnly) + (Float.hashCode(this.scale) * 31);
    }

    public String toString() {
        return "BurnInScaleViewModel(scale=" + this.scale + ", scaleClockOnly=" + this.scaleClockOnly + ")";
    }
}
