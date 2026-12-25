package androidx.activity.compose;

import androidx.activity.compose.internal.BackHandlerDispatcherCompat;
import androidx.compose.runtime.DisposableEffectResult;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class PredictiveBackHandlerKt$PredictiveBackHandler$lambda$4$0$$inlined$onDispose$1 implements DisposableEffectResult {
    public /* synthetic */ BackHandlerDispatcherCompat $dispatcher$inlined;
    public /* synthetic */ ComposePredictiveBackHandler $handler$inlined;

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() throws Exception {
        this.$dispatcher$inlined.removeHandler(this.$handler$inlined);
    }
}
