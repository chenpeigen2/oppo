package androidx.compose.animation.core;

import androidx.compose.animation.core.InfiniteTransition;
import androidx.compose.runtime.DisposableEffectResult;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class InfiniteTransitionKt$animateValue$lambda$2$0$$inlined$onDispose$1 implements DisposableEffectResult {
    public /* synthetic */ InfiniteTransition $this_animateValue$inlined;
    public /* synthetic */ InfiniteTransition.TransitionAnimationState $transitionAnimation$inlined;

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        this.$this_animateValue$inlined.removeAnimation$animation_core(this.$transitionAnimation$inlined);
    }
}
