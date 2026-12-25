package com.android.mechanics.spec.builder;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.mechanics.spring.SpringParameters;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class MaterialSprings {

    /* renamed from: default, reason: not valid java name */
    public final long f34default;
    public final long fast;
    public final long slow;
    public final float stabilityThreshold;

    public MaterialSprings(long j, long j2, long j3, float f) {
        this.f34default = j;
        this.fast = j2;
        this.slow = j3;
        this.stabilityThreshold = f;
    }

    /* renamed from: copy-ZEUv_ZY, reason: not valid java name */
    public final MaterialSprings m5255copyZEUv_ZY(long j, long j2, long j3, float f) {
        return new MaterialSprings(j, j2, j3, f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MaterialSprings)) {
            return false;
        }
        MaterialSprings materialSprings = (MaterialSprings) obj;
        return SpringParameters.m5279equalsimpl0(this.f34default, materialSprings.f34default) && SpringParameters.m5279equalsimpl0(this.fast, materialSprings.fast) && SpringParameters.m5279equalsimpl0(this.slow, materialSprings.slow) && Float.compare(this.stabilityThreshold, materialSprings.stabilityThreshold) == 0;
    }

    /* renamed from: getDefault-Xm82nJY, reason: not valid java name */
    public final long m5256getDefaultXm82nJY() {
        return this.f34default;
    }

    /* renamed from: getFast-Xm82nJY, reason: not valid java name */
    public final long m5257getFastXm82nJY() {
        return this.fast;
    }

    /* renamed from: getSlow-Xm82nJY, reason: not valid java name */
    public final long m5258getSlowXm82nJY() {
        return this.slow;
    }

    public final float getStabilityThreshold() {
        return this.stabilityThreshold;
    }

    public final int hashCode() {
        SpringParameters.Companion companion = SpringParameters.Companion;
        return Float.hashCode(this.stabilityThreshold) + ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(Long.hashCode(this.f34default) * 31, 31, this.fast), 31, this.slow);
    }

    public String toString() {
        String strM5282toStringimpl = SpringParameters.m5282toStringimpl(this.f34default);
        String strM5282toStringimpl2 = SpringParameters.m5282toStringimpl(this.fast);
        String strM5282toStringimpl3 = SpringParameters.m5282toStringimpl(this.slow);
        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("MaterialSprings(default=", strM5282toStringimpl, ", fast=", strM5282toStringimpl2, ", slow=");
        sbM.append(strM5282toStringimpl3);
        sbM.append(", stabilityThreshold=");
        sbM.append(this.stabilityThreshold);
        sbM.append(")");
        return sbM.toString();
    }
}
