package androidx.compose.animation.core;

import androidx.compose.animation.core.Transition;
import androidx.compose.runtime.DisposableEffectResult;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class TransitionKt$createDeferredAnimation$lambda$1$0$$inlined$onDispose$1 implements DisposableEffectResult {
    public /* synthetic */ Object $lazyAnim$inlined;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Transition $this_createDeferredAnimation$inlined;

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        switch (this.$r8$classId) {
            case 0:
                this.$this_createDeferredAnimation$inlined.removeAnimation$animation_core((Transition.DeferredAnimation) this.$lazyAnim$inlined);
                break;
            case 1:
                this.$this_createDeferredAnimation$inlined.removeTransition$animation_core((Transition) this.$lazyAnim$inlined);
                break;
            default:
                this.$this_createDeferredAnimation$inlined.removeAnimation$animation_core((Transition.TransitionAnimationState) this.$lazyAnim$inlined);
                break;
        }
    }
}
