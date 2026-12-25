package com.android.compose.animation.scene.transformation;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TransformationWithRange {
    private final TransformationRange range;
    private final Transformation transformation;

    public TransformationWithRange(Transformation transformation, TransformationRange transformationRange) {
        this.transformation = transformation;
        this.range = transformationRange;
    }

    public final Transformation component1() {
        return this.transformation;
    }

    public final TransformationRange component2() {
        return this.range;
    }

    public final TransformationWithRange copy(Transformation transformation, TransformationRange transformationRange) {
        return new TransformationWithRange(transformation, transformationRange);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TransformationWithRange)) {
            return false;
        }
        TransformationWithRange transformationWithRange = (TransformationWithRange) obj;
        return Intrinsics.areEqual(this.transformation, transformationWithRange.transformation) && Intrinsics.areEqual(this.range, transformationWithRange.range);
    }

    public final TransformationRange getRange() {
        return this.range;
    }

    public final Transformation getTransformation() {
        return this.transformation;
    }

    public final int hashCode() {
        int iHashCode = this.transformation.hashCode() * 31;
        TransformationRange transformationRange = this.range;
        return iHashCode + (transformationRange == null ? 0 : transformationRange.hashCode());
    }

    public final TransformationWithRange reversed() {
        TransformationRange transformationRange = this.range;
        return transformationRange == null ? this : new TransformationWithRange(this.transformation, transformationRange.reversed$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout());
    }

    public String toString() {
        return "TransformationWithRange(transformation=" + this.transformation + ", range=" + this.range + ")";
    }
}
