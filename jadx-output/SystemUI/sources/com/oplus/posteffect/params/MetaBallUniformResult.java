package com.oplus.posteffect.params;

import androidx.compose.foundation.gestures.DefaultDraggableAnchors$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.PathSegment$$ExternalSyntheticOutline0;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class MetaBallUniformResult {
    public static final Companion Companion = new Companion();
    private static final MetaBallUniformResult disabled = new MetaBallUniformResult();
    private final float[] ball1Array;
    private final float[] ball2Array;
    private final float[] ball3Array;
    public final boolean isEnableMetaBall;
    private final float[] preCmpArray12;
    private final float[] preCmpArray13;
    private final float[] preCmpArray23;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final MetaBallUniformResult getDisabled() {
            return MetaBallUniformResult.disabled;
        }
    }

    public /* synthetic */ MetaBallUniformResult() {
        this(false, new float[8], new float[8], new float[8], new float[24], new float[24], new float[24]);
    }

    public final float[] component2() {
        return this.ball1Array;
    }

    public final float[] component3() {
        return this.ball2Array;
    }

    public final float[] component4() {
        return this.ball3Array;
    }

    public final float[] component5() {
        return this.preCmpArray12;
    }

    public final float[] component6() {
        return this.preCmpArray13;
    }

    public final float[] component7() {
        return this.preCmpArray23;
    }

    public final MetaBallUniformResult copy(boolean z, float[] fArr, float[] fArr2, float[] fArr3, float[] fArr4, float[] fArr5, float[] fArr6) {
        return new MetaBallUniformResult(z, fArr, fArr2, fArr3, fArr4, fArr5, fArr6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MetaBallUniformResult)) {
            return false;
        }
        MetaBallUniformResult metaBallUniformResult = (MetaBallUniformResult) obj;
        return this.isEnableMetaBall == metaBallUniformResult.isEnableMetaBall && Intrinsics.areEqual(this.ball1Array, metaBallUniformResult.ball1Array) && Intrinsics.areEqual(this.ball2Array, metaBallUniformResult.ball2Array) && Intrinsics.areEqual(this.ball3Array, metaBallUniformResult.ball3Array) && Intrinsics.areEqual(this.preCmpArray12, metaBallUniformResult.preCmpArray12) && Intrinsics.areEqual(this.preCmpArray13, metaBallUniformResult.preCmpArray13) && Intrinsics.areEqual(this.preCmpArray23, metaBallUniformResult.preCmpArray23);
    }

    public final float[] getBall1Array() {
        return this.ball1Array;
    }

    public final float[] getBall2Array() {
        return this.ball2Array;
    }

    public final float[] getBall3Array() {
        return this.ball3Array;
    }

    public final float[] getPreCmpArray12() {
        return this.preCmpArray12;
    }

    public final float[] getPreCmpArray13() {
        return this.preCmpArray13;
    }

    public final float[] getPreCmpArray23() {
        return this.preCmpArray23;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    public final int hashCode() {
        boolean z = this.isEnableMetaBall;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        return Arrays.hashCode(this.preCmpArray23) + DefaultDraggableAnchors$$ExternalSyntheticOutline0.m(this.preCmpArray13, DefaultDraggableAnchors$$ExternalSyntheticOutline0.m(this.preCmpArray12, DefaultDraggableAnchors$$ExternalSyntheticOutline0.m(this.ball3Array, DefaultDraggableAnchors$$ExternalSyntheticOutline0.m(this.ball2Array, DefaultDraggableAnchors$$ExternalSyntheticOutline0.m(this.ball1Array, r0 * 31, 31), 31), 31), 31), 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("MetaBallUniformResult(isEnableMetaBall=");
        sb.append(this.isEnableMetaBall);
        sb.append(", ball1Array=");
        PathSegment$$ExternalSyntheticOutline0.m(this.ball1Array, sb, ", ball2Array=");
        PathSegment$$ExternalSyntheticOutline0.m(this.ball2Array, sb, ", ball3Array=");
        PathSegment$$ExternalSyntheticOutline0.m(this.ball3Array, sb, ", preCmpArray12=");
        PathSegment$$ExternalSyntheticOutline0.m(this.preCmpArray12, sb, ", preCmpArray13=");
        PathSegment$$ExternalSyntheticOutline0.m(this.preCmpArray13, sb, ", preCmpArray23=");
        sb.append(Arrays.toString(this.preCmpArray23));
        sb.append(')');
        return sb.toString();
    }

    public MetaBallUniformResult(boolean z, float[] fArr, float[] fArr2, float[] fArr3, float[] fArr4, float[] fArr5, float[] fArr6) {
        this.isEnableMetaBall = z;
        this.ball1Array = fArr;
        this.ball2Array = fArr2;
        this.ball3Array = fArr3;
        this.preCmpArray12 = fArr4;
        this.preCmpArray13 = fArr5;
        this.preCmpArray23 = fArr6;
    }
}
