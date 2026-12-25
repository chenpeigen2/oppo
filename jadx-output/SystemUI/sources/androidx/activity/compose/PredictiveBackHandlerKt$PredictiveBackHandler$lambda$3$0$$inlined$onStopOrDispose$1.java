package androidx.activity.compose;

import androidx.lifecycle.compose.LifecycleStopOrDisposeEffectResult;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class PredictiveBackHandlerKt$PredictiveBackHandler$lambda$3$0$$inlined$onStopOrDispose$1 implements LifecycleStopOrDisposeEffectResult {
    public /* synthetic */ ComposePredictiveBackHandler $handler$inlined;

    @Override // androidx.lifecycle.compose.LifecycleStopOrDisposeEffectResult
    public final void runStopOrDisposeEffect() {
        this.$handler$inlined.setBackEnabled(false);
    }
}
