package androidx.lifecycle.compose;

import androidx.compose.runtime.DisposableEffectResult;
import androidx.lifecycle.LifecycleOwner;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class LifecycleEffectKt$LifecycleEventEffect$lambda$1$0$$inlined$onDispose$1 implements DisposableEffectResult {
    public /* synthetic */ LifecycleOwner $lifecycleOwner$inlined;
    public /* synthetic */ LifecycleEffectKt$$ExternalSyntheticLambda14 $observer$inlined;

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        this.$lifecycleOwner$inlined.getLifecycle().removeObserver(this.$observer$inlined);
    }
}
