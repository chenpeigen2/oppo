package com.android.compose.animation.scene.transformation;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.Easing;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TransformationRange {
    public static final Companion Companion = new Companion();
    private final Easing easing;
    public final float end;
    public final float start;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public TransformationRange(float f, float f2, Easing easing) {
        this.start = f;
        this.end = f2;
        this.easing = easing;
        if (isSpecified(f) && (0.0f > f || f > 1.0f)) {
            Path$$ExternalSyntheticBUOutline0.m("Failed requirement.");
            throw null;
        }
        if (isSpecified(f2) && (0.0f > f2 || f2 > 1.0f)) {
            Path$$ExternalSyntheticBUOutline0.m("Failed requirement.");
            throw null;
        }
        if (isSpecified(f) && isSpecified(f2) && f > f2) {
            Path$$ExternalSyntheticBUOutline0.m("Failed requirement.");
            throw null;
        }
    }

    public static boolean isSpecified(float f) {
        return !(f == Float.MIN_VALUE);
    }

    public final Easing component3() {
        return this.easing;
    }

    public final TransformationRange copy(float f, float f2, Easing easing) {
        return new TransformationRange(f, f2, easing);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TransformationRange)) {
            return false;
        }
        TransformationRange transformationRange = (TransformationRange) obj;
        return Float.compare(this.start, transformationRange.start) == 0 && Float.compare(this.end, transformationRange.end) == 0 && Intrinsics.areEqual(this.easing, transformationRange.easing);
    }

    public final Easing getEasing() {
        return this.easing;
    }

    public final float getEnd() {
        return this.end;
    }

    public final float getStart() {
        return this.start;
    }

    public final int hashCode() {
        return this.easing.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(this.end, Float.hashCode(this.start) * 31, 31);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0042 A[PHI: r2
  0x0042: PHI (r2v1 float) = (r2v0 float), (r2v2 float) binds: [B:24:0x0040, B:11:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final float progress(float r6) {
        /*
            r5 = this;
            float r0 = r5.start
            boolean r1 = isSpecified(r0)
            r2 = 0
            r3 = 1065353216(0x3f800000, float:1.0)
            float r4 = r5.end
            if (r1 == 0) goto L21
            boolean r1 = isSpecified(r4)
            if (r1 == 0) goto L21
            float r6 = r6 - r0
            float r4 = r4 - r0
            float r6 = r6 / r4
            int r0 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r0 >= 0) goto L1b
            goto L1c
        L1b:
            r2 = r6
        L1c:
            int r6 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r6 <= 0) goto L42
            goto L39
        L21:
            boolean r1 = isSpecified(r0)
            if (r1 != 0) goto L2e
            boolean r1 = isSpecified(r4)
            if (r1 != 0) goto L2e
            goto L43
        L2e:
            boolean r1 = isSpecified(r4)
            if (r1 == 0) goto L3b
            float r6 = r6 / r4
            int r0 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r0 <= 0) goto L43
        L39:
            r6 = r3
            goto L43
        L3b:
            float r6 = r6 - r0
            float r3 = r3 - r0
            float r6 = r6 / r3
            int r0 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r0 >= 0) goto L43
        L42:
            r6 = r2
        L43:
            androidx.compose.animation.core.Easing r5 = r5.easing
            float r5 = r5.transform(r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.compose.animation.scene.transformation.TransformationRange.progress(float):float");
    }

    public final TransformationRange reversed$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout() {
        float f = this.end;
        float f2 = isSpecified(f) ? 1.0f - f : Float.MIN_VALUE;
        float f3 = this.start;
        return new TransformationRange(f2, isSpecified(f3) ? 1.0f - f3 : Float.MIN_VALUE, this.easing);
    }

    public String toString() {
        Easing easing = this.easing;
        StringBuilder sbM = MonoSpline$$ExternalSyntheticOutline0.m("TransformationRange(start=", this.start, ", end=", this.end, ", easing=");
        sbM.append(easing);
        sbM.append(")");
        return sbM.toString();
    }

    public TransformationRange(Float f, Float f2, Easing easing) {
        this(f != null ? f.floatValue() : Float.MIN_VALUE, f2 != null ? f2.floatValue() : Float.MIN_VALUE, easing);
    }
}
