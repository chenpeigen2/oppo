package androidx.compose.foundation.gestures.snapping;

import androidx.compose.animation.core.AnimationState;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class AnimationResult {
    private final AnimationState currentAnimationState;
    public final Object remainingOffset;

    public AnimationResult(Object obj, AnimationState animationState) {
        this.remainingOffset = obj;
        this.currentAnimationState = animationState;
    }

    public final AnimationState component2() {
        return this.currentAnimationState;
    }

    public final AnimationState getCurrentAnimationState() {
        return this.currentAnimationState;
    }

    public final Object getRemainingOffset() {
        return this.remainingOffset;
    }
}
