package androidx.compose.animation.core;

import androidx.compose.runtime.DisposableEffectResult;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class TransitionKt$updateTransition$lambda$1$0$$inlined$onDispose$1 implements DisposableEffectResult {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Transition $transition$inlined;

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        switch (this.$r8$classId) {
            case 0:
                this.$transition$inlined.onDisposed$animation_core();
                break;
            default:
                this.$transition$inlined.onDisposed$animation_core();
                break;
        }
    }
}
