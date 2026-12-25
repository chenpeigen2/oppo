package com.android.compose.gesture;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.DecayAnimationSpec;
import androidx.compose.animation.core.TwoWayConverter;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.animation.core.VectorizedAnimationSpec;
import androidx.compose.animation.core.VectorizedDecayAnimationSpec;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.FloatCompanionObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class ScrollOffsetTargetAnimationKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.compose.gesture.ScrollOffsetTargetAnimationKt$animateToScrollOffsetTarget$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        float F$0;
        float F$1;
        float F$2;
        float F$3;
        float F$4;
        float F$5;
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ScrollOffsetTargetAnimationKt.animateToScrollOffsetTarget(null, 0.0f, 0.0f, null, null, this);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00ca, code lost:
    
        if (r15 == r0) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x01d5, code lost:
    
        if (r15 != r0) goto L45;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object animateToScrollOffsetTarget(androidx.compose.animation.core.Animatable r10, float r11, float r12, androidx.compose.animation.core.DecayAnimationSpec r13, androidx.compose.animation.core.AnimationSpec r14, kotlin.coroutines.Continuation r15) {
        /*
            Method dump skipped, instructions count: 514
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.compose.gesture.ScrollOffsetTargetAnimationKt.animateToScrollOffsetTarget(androidx.compose.animation.core.Animatable, float, float, androidx.compose.animation.core.DecayAnimationSpec, androidx.compose.animation.core.AnimationSpec, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final long binarySearch(ScrollOffsetTargetAnimationKt$$ExternalSyntheticLambda0 scrollOffsetTargetAnimationKt$$ExternalSyntheticLambda0) {
        if (((Boolean) scrollOffsetTargetAnimationKt$$ExternalSyntheticLambda0.invoke(0L)).booleanValue()) {
            return 0L;
        }
        long j = 0;
        long j2 = 128;
        while (!((Boolean) scrollOffsetTargetAnimationKt$$ExternalSyntheticLambda0.invoke(Long.valueOf(j2))).booleanValue()) {
            if (j2 > 4611686018427387903L) {
                throw new IllegalStateException(("overflow, f(" + j2 + ") returned false").toString());
            }
            j = j2;
            j2 = 2 * j2;
        }
        long j3 = j;
        long j4 = j2;
        while (j3 <= j2) {
            long j5 = ((j2 - j3) / 2) + j3;
            if (((Boolean) scrollOffsetTargetAnimationKt$$ExternalSyntheticLambda0.invoke(Long.valueOf(j5))).booleanValue()) {
                j2 = j5 - 1;
                j4 = j5;
            } else {
                j3 = j5 + 1;
            }
        }
        return j4;
    }

    public static final boolean willDecayFasterThanAnimating(AnimationSpec animationSpec, DecayAnimationSpec decayAnimationSpec, float f, float f2, float f3) {
        long j;
        if (f != f2) {
            TwoWayConverter vectorConverter = VectorConvertersKt.getVectorConverter(FloatCompanionObject.INSTANCE);
            VectorizedDecayAnimationSpec vectorizedDecayAnimationSpecVectorize = decayAnimationSpec.vectorize(vectorConverter);
            AnimationVector1D animationVector1D = (AnimationVector1D) vectorConverter.getConvertToVector().invoke(Float.valueOf(f));
            AnimationVector1D animationVector1D2 = (AnimationVector1D) vectorConverter.getConvertToVector().invoke(Float.valueOf(f3));
            try {
                ScrollOffsetTargetAnimationKt$$ExternalSyntheticLambda0 scrollOffsetTargetAnimationKt$$ExternalSyntheticLambda0 = new ScrollOffsetTargetAnimationKt$$ExternalSyntheticLambda0();
                scrollOffsetTargetAnimationKt$$ExternalSyntheticLambda0.f$0 = vectorConverter;
                scrollOffsetTargetAnimationKt$$ExternalSyntheticLambda0.f$1 = vectorizedDecayAnimationSpecVectorize;
                scrollOffsetTargetAnimationKt$$ExternalSyntheticLambda0.f$2 = animationVector1D;
                scrollOffsetTargetAnimationKt$$ExternalSyntheticLambda0.f$3 = animationVector1D2;
                scrollOffsetTargetAnimationKt$$ExternalSyntheticLambda0.f$4 = f;
                scrollOffsetTargetAnimationKt$$ExternalSyntheticLambda0.f$5 = f2;
                VarHandle.storeStoreFence();
                long jBinarySearch = binarySearch(scrollOffsetTargetAnimationKt$$ExternalSyntheticLambda0);
                VectorizedAnimationSpec vectorizedAnimationSpecVectorize = animationSpec.vectorize(vectorConverter);
                AnimationVector1D animationVector1D3 = (AnimationVector1D) vectorConverter.getConvertToVector().invoke(Float.valueOf(f2));
                long durationNanos = vectorizedAnimationSpecVectorize.getDurationNanos(animationVector1D, animationVector1D3, animationVector1D2) / 1000000;
                boolean z = false;
                int i = 0;
                while (true) {
                    j = jBinarySearch;
                    if (z || i >= durationNanos) {
                        break;
                    }
                    int i2 = i + 8;
                    float fFloatValue = ((Number) vectorConverter.getConvertFromVector().invoke(vectorizedAnimationSpecVectorize.getValueFromNanos(i2 * 1000000, animationVector1D, animationVector1D3, animationVector1D2))).floatValue();
                    z = f >= f2 ? fFloatValue <= f2 : fFloatValue >= f2;
                    jBinarySearch = j;
                    i = i2;
                }
                if (j > i) {
                    return false;
                }
            } catch (Exception e) {
                StringBuilder sb = new StringBuilder("binarySearch() threw an exception\n");
                sb.append("  initialOffset=" + f);
                sb.append('\n');
                sb.append("  targetOffset=" + f2);
                sb.append('\n');
                sb.append("  initialVelocity=" + f3);
                sb.append('\n');
                sb.append("  decayAnimationSpec=" + decayAnimationSpec);
                sb.append('\n');
                sb.append("  animationSpec=" + animationSpec);
                sb.append('\n');
                throw new IllegalStateException(sb.toString(), e);
            }
        }
        return true;
    }
}
