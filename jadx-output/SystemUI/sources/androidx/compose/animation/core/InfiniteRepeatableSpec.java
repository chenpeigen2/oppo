package androidx.compose.animation.core;

import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class InfiniteRepeatableSpec implements AnimationSpec {
    private final DurationBasedAnimationSpec animation;
    public final long initialStartOffset;
    private final RepeatMode repeatMode;

    public InfiniteRepeatableSpec(DurationBasedAnimationSpec durationBasedAnimationSpec, RepeatMode repeatMode, long j) {
        this.animation = durationBasedAnimationSpec;
        this.repeatMode = repeatMode;
        this.initialStartOffset = j;
        if (durationBasedAnimationSpec instanceof TweenSpec) {
            TweenSpec tweenSpec = (TweenSpec) durationBasedAnimationSpec;
            if (tweenSpec.getDurationMillis() != 0 || tweenSpec.getDelay() != 0) {
                return;
            }
        } else if (durationBasedAnimationSpec instanceof SnapSpec) {
            if (((SnapSpec) durationBasedAnimationSpec).getDelay() != 0) {
                return;
            }
        } else if (durationBasedAnimationSpec instanceof KeyframesSpec) {
            KeyframesSpec keyframesSpec = (KeyframesSpec) durationBasedAnimationSpec;
            if (keyframesSpec.getConfig().getDurationMillis() != 0 || keyframesSpec.getConfig().getDelayMillis() != 0) {
                return;
            }
        } else {
            if (!(durationBasedAnimationSpec instanceof KeyframesWithSplineSpec)) {
                return;
            }
            KeyframesWithSplineSpec keyframesWithSplineSpec = (KeyframesWithSplineSpec) durationBasedAnimationSpec;
            if (keyframesWithSplineSpec.getConfig().getDurationMillis() != 0 || keyframesWithSplineSpec.getConfig().getDelayMillis() != 0) {
                return;
            }
        }
        Path$$ExternalSyntheticBUOutline0.m("Animation to be infinitely repeated cannot have a 0-duration");
        throw null;
    }

    public boolean equals(Object obj) {
        if (obj instanceof InfiniteRepeatableSpec) {
            InfiniteRepeatableSpec infiniteRepeatableSpec = (InfiniteRepeatableSpec) obj;
            if (Intrinsics.areEqual(infiniteRepeatableSpec.animation, this.animation) && infiniteRepeatableSpec.repeatMode == this.repeatMode && infiniteRepeatableSpec.initialStartOffset == this.initialStartOffset) {
                return true;
            }
        }
        return false;
    }

    public final DurationBasedAnimationSpec getAnimation() {
        return this.animation;
    }

    /* renamed from: getInitialStartOffset-Rmkjzm4, reason: not valid java name */
    public final long m102getInitialStartOffsetRmkjzm4() {
        return this.initialStartOffset;
    }

    public final RepeatMode getRepeatMode() {
        return this.repeatMode;
    }

    public final int hashCode() {
        return Long.hashCode(this.initialStartOffset) + ((this.repeatMode.hashCode() + (this.animation.hashCode() * 31)) * 31);
    }

    @Override // androidx.compose.animation.core.AnimationSpec
    public <V extends AnimationVector> VectorizedAnimationSpec vectorize(TwoWayConverter twoWayConverter) {
        return new VectorizedInfiniteRepeatableSpec(this.animation.vectorize(twoWayConverter), this.repeatMode, this.initialStartOffset);
    }
}
