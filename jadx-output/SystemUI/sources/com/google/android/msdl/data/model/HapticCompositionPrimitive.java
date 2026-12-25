package com.google.android.msdl.data.model;

import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import com.android.systemui.biometrics.udfps.NormalizedTouchData$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class HapticCompositionPrimitive {
    public int delayMillis;
    public final int primitiveId;
    public float scale;

    public HapticCompositionPrimitive(float f, int i, int i2) {
        this.primitiveId = i;
        this.scale = f;
        this.delayMillis = i2;
    }

    public final HapticCompositionPrimitive copy(int i, float f, int i2) {
        return new HapticCompositionPrimitive(f, i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HapticCompositionPrimitive)) {
            return false;
        }
        HapticCompositionPrimitive hapticCompositionPrimitive = (HapticCompositionPrimitive) obj;
        return this.primitiveId == hapticCompositionPrimitive.primitiveId && Float.compare(this.scale, hapticCompositionPrimitive.scale) == 0 && this.delayMillis == hapticCompositionPrimitive.delayMillis;
    }

    public final int getDelayMillis() {
        return this.delayMillis;
    }

    public final int getPrimitiveId() {
        return this.primitiveId;
    }

    public final float getScale() {
        return this.scale;
    }

    public final int hashCode() {
        return Integer.hashCode(this.delayMillis) + ChangeSize$$ExternalSyntheticOutline0.m(this.scale, Integer.hashCode(this.primitiveId) * 31, 31);
    }

    public final void setDelayMillis(int i) {
        this.delayMillis = i;
    }

    public final void setScale(float f) {
        this.scale = f;
    }

    public String toString() {
        return SurfaceContainer$$ExternalSyntheticOutline0.m(this.delayMillis, ")", NormalizedTouchData$$ExternalSyntheticOutline0.m(this.scale, this.primitiveId, "HapticCompositionPrimitive(primitiveId=", ", scale=", ", delayMillis="));
    }
}
