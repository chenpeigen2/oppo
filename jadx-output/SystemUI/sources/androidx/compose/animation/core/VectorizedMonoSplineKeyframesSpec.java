package androidx.compose.animation.core;

import androidx.collection.IntList;
import androidx.collection.IntObjectMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class VectorizedMonoSplineKeyframesSpec implements VectorizedDurationBasedAnimationSpec {
    public final int delayMillis;
    public final int durationMillis;
    private final IntObjectMap keyframes;
    private AnimationVector lastInitialValue;
    private AnimationVector lastTargetValue;
    private MonoSpline monoSpline;
    public final float periodicBias;
    public float[] times;
    private final IntList timestamps;
    private AnimationVector valueVector;
    private float[][] values;
    private AnimationVector velocityVector;

    public VectorizedMonoSplineKeyframesSpec(IntList intList, IntObjectMap intObjectMap, int i, int i2, float f) {
        this.timestamps = intList;
        this.keyframes = intObjectMap;
        this.durationMillis = i;
        this.delayMillis = i2;
        this.periodicBias = f;
    }

    @Override // androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec
    public int getDelayMillis() {
        return this.delayMillis;
    }

    @Override // androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec
    public int getDurationMillis() {
        return this.durationMillis;
    }

    @Override // androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec, androidx.compose.animation.core.VectorizedFiniteAnimationSpec, androidx.compose.animation.core.VectorizedAnimationSpec
    public /* bridge */ /* synthetic */ long getDurationNanos(AnimationVector animationVector, AnimationVector animationVector2, AnimationVector animationVector3) {
        return super.getDurationNanos(animationVector, animationVector2, animationVector3);
    }

    public final float getEasedTimeFromIndex(int i, int i2) {
        Easing linearEasing;
        float fTransform;
        IntList intList = this.timestamps;
        if (i >= intList._size - 1) {
            fTransform = i2;
        } else {
            int i3 = intList.get(i);
            int i4 = this.timestamps.get(i + 1);
            if (i2 == i3) {
                fTransform = i3;
            } else {
                int i5 = i4 - i3;
                Pair pair = (Pair) this.keyframes.get(this.timestamps.get(i));
                if (pair == null || (linearEasing = (Easing) pair.getSecond()) == null) {
                    linearEasing = EasingKt.getLinearEasing();
                }
                float f = i2 - i3;
                float f2 = i5;
                fTransform = (linearEasing.transform(f / f2) * f2) + i3;
            }
        }
        return fTransform / 1000.0f;
    }

    @Override // androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec, androidx.compose.animation.core.VectorizedFiniteAnimationSpec, androidx.compose.animation.core.VectorizedAnimationSpec
    public /* bridge */ /* synthetic */ AnimationVector getEndVelocity(AnimationVector animationVector, AnimationVector animationVector2, AnimationVector animationVector3) {
        return super.getEndVelocity(animationVector, animationVector2, animationVector3);
    }

    @Override // androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec, androidx.compose.animation.core.VectorizedFiniteAnimationSpec, androidx.compose.animation.core.VectorizedAnimationSpec
    public AnimationVector getValueFromNanos(long j, AnimationVector animationVector, AnimationVector animationVector2, AnimationVector animationVector3) {
        int iClampPlayTime = (int) VectorizedAnimationSpecKt.clampPlayTime(this, j / 1000000);
        Pair pair = (Pair) this.keyframes.get(iClampPlayTime);
        if (pair != null) {
            return (AnimationVector) pair.getFirst();
        }
        if (iClampPlayTime >= getDurationMillis()) {
            return animationVector2;
        }
        if (iClampPlayTime <= 0) {
            return animationVector;
        }
        init$1(animationVector, animationVector2, animationVector3);
        int iBinarySearch$default = IntList.binarySearch$default(iClampPlayTime, this.timestamps);
        if (iBinarySearch$default < -1) {
            iBinarySearch$default = -(iBinarySearch$default + 2);
        }
        AnimationVector animationVector4 = this.valueVector;
        animationVector4.getClass();
        MonoSpline monoSpline = this.monoSpline;
        monoSpline.getClass();
        monoSpline.getPos(getEasedTimeFromIndex(iBinarySearch$default, iClampPlayTime), animationVector4, iBinarySearch$default);
        return animationVector4;
    }

    @Override // androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec, androidx.compose.animation.core.VectorizedFiniteAnimationSpec, androidx.compose.animation.core.VectorizedAnimationSpec
    public AnimationVector getVelocityFromNanos(long j, AnimationVector animationVector, AnimationVector animationVector2, AnimationVector animationVector3) {
        int iClampPlayTime = (int) VectorizedAnimationSpecKt.clampPlayTime(this, j / 1000000);
        init$1(animationVector, animationVector2, animationVector3);
        int iBinarySearch$default = IntList.binarySearch$default(iClampPlayTime, this.timestamps);
        if (iBinarySearch$default < -1) {
            iBinarySearch$default = -(iBinarySearch$default + 2);
        }
        AnimationVector animationVector4 = this.velocityVector;
        animationVector4.getClass();
        MonoSpline monoSpline = this.monoSpline;
        monoSpline.getClass();
        monoSpline.getSlope(getEasedTimeFromIndex(iBinarySearch$default, iClampPlayTime), animationVector4, iBinarySearch$default);
        return animationVector4;
    }

    public final void init$1(AnimationVector animationVector, AnimationVector animationVector2, AnimationVector animationVector3) {
        float[] fArr;
        if (this.valueVector == null) {
            this.valueVector = AnimationVectorsKt.newInstance(animationVector);
            this.velocityVector = AnimationVectorsKt.newInstance(animationVector3);
            int i = this.timestamps._size;
            float[] fArr2 = new float[i];
            for (int i2 = 0; i2 < i; i2++) {
                fArr2[i2] = this.timestamps.get(i2) / 1000.0f;
            }
            this.times = fArr2;
        }
        if (this.monoSpline != null && Intrinsics.areEqual(this.lastInitialValue, animationVector) && Intrinsics.areEqual(this.lastTargetValue, animationVector2)) {
            return;
        }
        boolean zAreEqual = Intrinsics.areEqual(this.lastInitialValue, animationVector);
        boolean zAreEqual2 = Intrinsics.areEqual(this.lastTargetValue, animationVector2);
        this.lastInitialValue = animationVector;
        this.lastTargetValue = animationVector2;
        int size$animation_core = animationVector.getSize$animation_core();
        float[][] fArr3 = this.values;
        if (fArr3 == null) {
            int i3 = this.timestamps._size;
            fArr3 = new float[i3][];
            for (int i4 = 0; i4 < i3; i4++) {
                int i5 = this.timestamps.get(i4);
                Pair pair = (Pair) this.keyframes.get(i5);
                if (i5 == 0 && pair == null) {
                    fArr = new float[size$animation_core];
                    for (int i6 = 0; i6 < size$animation_core; i6++) {
                        fArr[i6] = animationVector.get$animation_core(i6);
                    }
                } else if (i5 == getDurationMillis() && pair == null) {
                    fArr = new float[size$animation_core];
                    for (int i7 = 0; i7 < size$animation_core; i7++) {
                        fArr[i7] = animationVector2.get$animation_core(i7);
                    }
                } else {
                    pair.getClass();
                    AnimationVector animationVector4 = (AnimationVector) pair.getFirst();
                    float[] fArr4 = new float[size$animation_core];
                    for (int i8 = 0; i8 < size$animation_core; i8++) {
                        fArr4[i8] = animationVector4.get$animation_core(i8);
                    }
                    fArr = fArr4;
                }
                fArr3[i4] = fArr;
            }
            this.values = fArr3;
        } else {
            if (!zAreEqual && !this.keyframes.containsKey(0)) {
                int iBinarySearch$default = IntList.binarySearch$default(0, this.timestamps);
                float[] fArr5 = new float[size$animation_core];
                for (int i9 = 0; i9 < size$animation_core; i9++) {
                    fArr5[i9] = animationVector.get$animation_core(i9);
                }
                fArr3[iBinarySearch$default] = fArr5;
            }
            if (!zAreEqual2 && !this.keyframes.containsKey(getDurationMillis())) {
                int iBinarySearch$default2 = IntList.binarySearch$default(getDurationMillis(), this.timestamps);
                float[] fArr6 = new float[size$animation_core];
                for (int i10 = 0; i10 < size$animation_core; i10++) {
                    fArr6[i10] = animationVector2.get$animation_core(i10);
                }
                fArr3[iBinarySearch$default2] = fArr6;
            }
        }
        float[] fArr7 = this.times;
        if (fArr7 == null) {
            fArr7 = null;
        }
        this.monoSpline = new MonoSpline(fArr7, fArr3, this.periodicBias);
    }
}
