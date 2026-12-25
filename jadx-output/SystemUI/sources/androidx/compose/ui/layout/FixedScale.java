package androidx.compose.ui.layout;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.ui.layout.ScaleFactor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class FixedScale implements ContentScale {
    public final float value;

    public FixedScale(float f) {
        this.value = f;
    }

    @Override // androidx.compose.ui.layout.ContentScale
    /* renamed from: computeScaleFactor-H7hwNQA */
    public final long mo3823computeScaleFactorH7hwNQA(long j, long j2) {
        float f = this.value;
        long jFloatToRawIntBits = (Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(f) & 4294967295L);
        ScaleFactor.Companion companion = ScaleFactor.Companion;
        return jFloatToRawIntBits;
    }

    public final FixedScale copy(float f) {
        return new FixedScale(f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FixedScale) && Float.compare(this.value, ((FixedScale) obj).value) == 0;
    }

    public final float getValue() {
        return this.value;
    }

    public final int hashCode() {
        return Float.hashCode(this.value);
    }

    public String toString() {
        return ChangeSize$$ExternalSyntheticOutline0.m(new StringBuilder("FixedScale(value="), this.value, ')');
    }
}
