package androidx.compose.foundation.lazy.layout;

import androidx.compose.runtime.DisposableEffectResult;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class LazySaveableStateHolder$SaveableStateProvider$lambda$0$0$$inlined$onDispose$1 implements DisposableEffectResult {
    public /* synthetic */ Object $key$inlined;
    public /* synthetic */ LazySaveableStateHolder this$0;

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        this.this$0.previouslyComposedKeys.plusAssign(this.$key$inlined);
    }
}
