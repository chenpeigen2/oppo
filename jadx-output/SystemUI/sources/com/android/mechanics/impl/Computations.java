package com.android.mechanics.impl;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException$$ExternalSyntheticOutline0;
import com.android.mechanics.haptics.BreakpointHaptics;
import com.android.mechanics.impl.DiscontinuityAnimation;
import com.android.mechanics.impl.GuaranteeState;
import com.android.mechanics.spec.InputDirection;
import com.android.mechanics.spec.Mapping;
import com.android.mechanics.spec.MotionSpec;
import com.android.mechanics.spec.SegmentData;
import com.android.mechanics.spec.SemanticKey;
import com.android.mechanics.spring.SpringState;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class Computations implements CurrentFrameInput, LastFrameState, StaticConfig {
    private DiscontinuityAnimation memoizedAnimation;
    public long memoizedAnimationTimeNanos;
    private ComputedValues memoizedComputedValues;
    private InputDirection memoizedDirection;
    public float memoizedInput;
    private MotionSpec memoizedSpec;
    public long memoizedSpringState;
    public long memoizedTimeNanos;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ComputedValues {
        private final DiscontinuityAnimation animation;
        private final BreakpointHaptics breakpointHaptics;
        public final long guarantee;
        private final SegmentData segment;

        public ComputedValues(SegmentData segmentData, long j, DiscontinuityAnimation discontinuityAnimation, BreakpointHaptics breakpointHaptics) {
            this.segment = segmentData;
            this.guarantee = j;
            this.animation = discontinuityAnimation;
            this.breakpointHaptics = breakpointHaptics;
        }

        public final SegmentData component1() {
            return this.segment;
        }

        public final DiscontinuityAnimation component3() {
            return this.animation;
        }

        public final BreakpointHaptics component4() {
            return this.breakpointHaptics;
        }

        /* renamed from: copy-26C3nls, reason: not valid java name */
        public final ComputedValues m5198copy26C3nls(SegmentData segmentData, long j, DiscontinuityAnimation discontinuityAnimation, BreakpointHaptics breakpointHaptics) {
            return new ComputedValues(segmentData, j, discontinuityAnimation, breakpointHaptics);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ComputedValues)) {
                return false;
            }
            ComputedValues computedValues = (ComputedValues) obj;
            return Intrinsics.areEqual(this.segment, computedValues.segment) && GuaranteeState.m5203equalsimpl0(this.guarantee, computedValues.guarantee) && Intrinsics.areEqual(this.animation, computedValues.animation) && Intrinsics.areEqual(this.breakpointHaptics, computedValues.breakpointHaptics);
        }

        public final DiscontinuityAnimation getAnimation() {
            return this.animation;
        }

        public final BreakpointHaptics getBreakpointHaptics() {
            return this.breakpointHaptics;
        }

        /* renamed from: getGuarantee-uOrO5Yk, reason: not valid java name */
        public final long m5199getGuaranteeuOrO5Yk() {
            return this.guarantee;
        }

        public final SegmentData getSegment() {
            return this.segment;
        }

        public final int hashCode() {
            int iHashCode = this.segment.hashCode() * 31;
            GuaranteeState.Companion companion = GuaranteeState.Companion;
            int iHashCode2 = (this.animation.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(iHashCode, 31, this.guarantee)) * 31;
            BreakpointHaptics breakpointHaptics = this.breakpointHaptics;
            return iHashCode2 + (breakpointHaptics == null ? 0 : breakpointHaptics.hashCode());
        }

        public String toString() {
            SegmentData segmentData = this.segment;
            GuaranteeState.Companion companion = GuaranteeState.Companion;
            return "ComputedValues(segment=" + segmentData + ", guarantee=" + PointerEventTimeoutCancellationException$$ExternalSyntheticOutline0.m(this.guarantee, "GuaranteeState(packedValue=", ")") + ", animation=" + this.animation + ", breakpointHaptics=" + this.breakpointHaptics + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SegmentChangeType.values().length];
            try {
                SegmentChangeType segmentChangeType = SegmentChangeType.Same;
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                SegmentChangeType segmentChangeType2 = SegmentChangeType.Same;
                iArr[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                SegmentChangeType segmentChangeType3 = SegmentChangeType.Same;
                iArr[4] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                SegmentChangeType segmentChangeType4 = SegmentChangeType.Same;
                iArr[2] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                SegmentChangeType segmentChangeType5 = SegmentChangeType.Same;
                iArr[3] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public Computations() {
        MotionSpec.Companion companion = MotionSpec.Companion;
        this.memoizedSpec = companion.getInitiallyUndefined();
        this.memoizedInput = Float.MIN_VALUE;
        this.memoizedAnimationTimeNanos = Long.MIN_VALUE;
        this.memoizedDirection = InputDirection.Min;
        SegmentData segmentDataSegmentAtInput = companion.getInitiallyUndefined().segmentAtInput(this.memoizedInput, this.memoizedDirection);
        long jM5207getInactiveuOrO5Yk = GuaranteeState.Companion.m5207getInactiveuOrO5Yk();
        DiscontinuityAnimation.Companion companion2 = DiscontinuityAnimation.Companion;
        this.memoizedComputedValues = new ComputedValues(segmentDataSegmentAtInput, jM5207getInactiveuOrO5Yk, companion2.getNone(), BreakpointHaptics.None.INSTANCE);
        this.memoizedAnimation = companion2.getNone();
        this.memoizedTimeNanos = Long.MIN_VALUE;
        this.memoizedSpringState = SpringState.Companion.m5288getAtRestcKNkDq8();
    }

    public final float computeDirectMappedVelocity(long j) {
        return (float) (((Intrinsics.areEqual(getLastSegment().getSpec(), getSpec()) && getLastSegment().isValidForInput(getCurrentInput(), getCurrentDirection())) ? getLastSegment().getMapping().map(getCurrentInput()) - getLastSegment().getMapping().map(getLastInput()) : (SpringState.m5285getDisplacementimpl(m5197getCurrentSpringStatecKNkDq8()) - SpringState.m5285getDisplacementimpl(mo5145getLastSpringStatecKNkDq8())) + (getCurrentComputedValues$frameworks__libs__systemui__mechanics__android_common__mechanics().getSegment().getMapping().map(getCurrentInput()) - getLastSegment().getMapping().map(getLastInput()))) / (j / 1.0E9d));
    }

    public final <T> T computedSemanticState(SemanticKey semanticKey) {
        SegmentData lastSegment = isSameSegmentAndAtRest() ? getLastSegment() : getCurrentComputedValues$frameworks__libs__systemui__mechanics__android_common__mechanics().getSegment();
        return (T) lastSegment.getSpec().semanticState(semanticKey, lastSegment.getKey());
    }

    public final boolean getComputedIsOutputFixed() {
        if (!SpringState.m5284equalsimpl0(mo5145getLastSpringStatecKNkDq8(), SpringState.Companion.m5288getAtRestcKNkDq8())) {
            return false;
        }
        Mapping mapping = getLastSegment().getMapping();
        if (!(mapping instanceof Mapping.Fixed)) {
            return false;
        }
        if (Intrinsics.areEqual(getLastSegment().getSpec(), getSpec()) && getLastSegment().isValidForInput(getCurrentInput(), getCurrentDirection())) {
            return true;
        }
        Mapping mapping2 = getCurrentComputedValues$frameworks__libs__systemui__mechanics__android_common__mechanics().getSegment().getMapping();
        return (mapping2 instanceof Mapping.Fixed) && ((Mapping.Fixed) mapping).getValue() == ((Mapping.Fixed) mapping2).getValue();
    }

    public final boolean getComputedIsStable() {
        if (isSameSegmentAndAtRest()) {
            return true;
        }
        return SpringState.m5284equalsimpl0(m5197getCurrentSpringStatecKNkDq8(), SpringState.Companion.m5288getAtRestcKNkDq8());
    }

    public final float getComputedOutput() {
        if (isSameSegmentAndAtRest()) {
            return getLastSegment().getMapping().map(getCurrentInput());
        }
        return SpringState.m5285getDisplacementimpl(m5197getCurrentSpringStatecKNkDq8()) + getComputedOutputTarget();
    }

    public final float getComputedOutputTarget() {
        return isSameSegmentAndAtRest() ? getLastSegment().getMapping().map(getCurrentInput()) : getCurrentComputedValues$frameworks__libs__systemui__mechanics__android_common__mechanics().getSegment().getMapping().map(getCurrentInput());
    }

    @Override // com.android.mechanics.impl.CurrentFrameInput
    public abstract /* synthetic */ long getCurrentAnimationTimeNanos();

    /* JADX WARN: Removed duplicated region for block: B:144:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x038e  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x03e7  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0425  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0437  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0442  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x046e  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x04bd  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x04c8  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.android.mechanics.impl.Computations.ComputedValues getCurrentComputedValues$frameworks__libs__systemui__mechanics__android_common__mechanics() {
        /*
            Method dump skipped, instructions count: 1243
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.mechanics.impl.Computations.getCurrentComputedValues$frameworks__libs__systemui__mechanics__android_common__mechanics():com.android.mechanics.impl.Computations$ComputedValues");
    }

    @Override // com.android.mechanics.impl.CurrentFrameInput
    public abstract /* synthetic */ InputDirection getCurrentDirection();

    @Override // com.android.mechanics.impl.CurrentFrameInput
    public abstract /* synthetic */ float getCurrentGestureDragOffset();

    @Override // com.android.mechanics.impl.CurrentFrameInput
    public abstract /* synthetic */ float getCurrentInput();

    /* JADX WARN: Removed duplicated region for block: B:16:0x0079  */
    /* renamed from: getCurrentSpringState-cKNkDq8, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long m5197getCurrentSpringStatecKNkDq8() {
        /*
            r12 = this;
            com.android.mechanics.impl.Computations$ComputedValues r0 = r12.getCurrentComputedValues$frameworks__libs__systemui__mechanics__android_common__mechanics()
            com.android.mechanics.impl.DiscontinuityAnimation r0 = r0.getAnimation()
            long r1 = r12.getCurrentAnimationTimeNanos()
            com.android.mechanics.impl.DiscontinuityAnimation r3 = r12.memoizedAnimation
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r3 == 0) goto L1d
            long r3 = r12.memoizedTimeNanos
            int r3 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r3 != 0) goto L1d
            long r0 = r12.memoizedSpringState
            return r0
        L1d:
            r12.memoizedAnimation = r0
            r12.memoizedTimeNanos = r1
            long r3 = r0.springStartState
            com.android.mechanics.spring.SpringState$Companion r5 = com.android.mechanics.spring.SpringState.Companion
            long r6 = r5.m5288getAtRestcKNkDq8()
            boolean r3 = com.android.mechanics.spring.SpringState.m5284equalsimpl0(r3, r6)
            if (r3 == 0) goto L34
            long r0 = r5.m5288getAtRestcKNkDq8()
            goto L7f
        L34:
            long r3 = r0.getSpringStartTimeNanos()
            long r8 = r1 - r3
            long r6 = r0.m5202getSpringStartStatecKNkDq8()
            long r10 = r0.m5201getSpringParametersXm82nJY()
            long r1 = com.android.mechanics.spring.SpringStateKt.m5289calculateUpdatedStateHmwrNDQ(r6, r8, r10)
            long r3 = r0.m5201getSpringParametersXm82nJY()
            float r0 = r12.getStableThreshold()
            long r6 = com.android.mechanics.spring.SpringState.AtRest
            boolean r6 = com.android.mechanics.spring.SpringState.m5284equalsimpl0(r1, r6)
            if (r6 == 0) goto L57
            goto L79
        L57:
            float r6 = com.android.mechanics.spring.SpringParameters.m5281getStiffnessimpl(r3)
            float r7 = com.android.mechanics.spring.SpringState.m5285getDisplacementimpl(r1)
            float r7 = r7 * r6
            float r6 = com.android.mechanics.spring.SpringState.m5285getDisplacementimpl(r1)
            float r6 = r6 * r7
            float r7 = com.android.mechanics.spring.SpringState.m5286getVelocityimpl(r1)
            float r8 = com.android.mechanics.spring.SpringState.m5286getVelocityimpl(r1)
            float r8 = r8 * r7
            float r8 = r8 + r6
            float r3 = com.android.mechanics.spring.SpringParameters.m5281getStiffnessimpl(r3)
            float r3 = r3 * r0
            float r3 = r3 * r0
            int r0 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r0 > 0) goto L7e
        L79:
            long r0 = r5.m5288getAtRestcKNkDq8()
            goto L7f
        L7e:
            r0 = r1
        L7f:
            r12.memoizedSpringState = r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.mechanics.impl.Computations.m5197getCurrentSpringStatecKNkDq8():long");
    }

    public abstract /* synthetic */ float getDirectMappedVelocity();

    public abstract /* synthetic */ String getLabel();

    public abstract /* synthetic */ DiscontinuityAnimation getLastAnimation();

    public abstract /* synthetic */ long getLastFrameTimeNanos();

    public abstract /* synthetic */ float getLastGestureDragOffset();

    /* renamed from: getLastGuaranteeState-uOrO5Yk */
    public abstract /* synthetic */ long mo5144getLastGuaranteeStateuOrO5Yk();

    public abstract /* synthetic */ long getLastHapticsTimeNanos();

    public abstract /* synthetic */ float getLastInput();

    public abstract /* synthetic */ SegmentData getLastSegment();

    /* renamed from: getLastSpringState-cKNkDq8 */
    public abstract /* synthetic */ long mo5145getLastSpringStatecKNkDq8();

    @Override // com.android.mechanics.impl.CurrentFrameInput
    public abstract /* synthetic */ MotionSpec getSpec();

    public abstract /* synthetic */ float getStableThreshold();

    public final boolean isSameSegmentAndAtRest() {
        return SpringState.m5284equalsimpl0(mo5145getLastSpringStatecKNkDq8(), SpringState.Companion.m5288getAtRestcKNkDq8()) && Intrinsics.areEqual(getLastSegment().getSpec(), getSpec()) && getLastSegment().isValidForInput(getCurrentInput(), getCurrentDirection());
    }

    public abstract /* synthetic */ void setLastHapticsTimeNanos(long j);

    public void snapToInput() {
        this.memoizedSpec = getSpec();
        this.memoizedInput = getCurrentInput();
        this.memoizedAnimationTimeNanos = getCurrentAnimationTimeNanos();
        InputDirection currentDirection = getCurrentDirection();
        this.memoizedDirection = currentDirection;
        SegmentData segmentDataSegmentAtInput = this.memoizedSpec.segmentAtInput(this.memoizedInput, currentDirection);
        long jM5207getInactiveuOrO5Yk = GuaranteeState.Companion.m5207getInactiveuOrO5Yk();
        DiscontinuityAnimation.Companion companion = DiscontinuityAnimation.Companion;
        this.memoizedComputedValues = new ComputedValues(segmentDataSegmentAtInput, jM5207getInactiveuOrO5Yk, companion.getNone(), BreakpointHaptics.None.INSTANCE);
        this.memoizedAnimation = companion.getNone();
        this.memoizedTimeNanos = getCurrentAnimationTimeNanos();
        this.memoizedSpringState = SpringState.Companion.m5288getAtRestcKNkDq8();
    }
}
