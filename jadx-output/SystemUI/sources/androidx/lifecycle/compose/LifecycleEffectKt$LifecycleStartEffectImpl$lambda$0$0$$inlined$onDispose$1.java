package androidx.lifecycle.compose;

import androidx.compose.runtime.DisposableEffectResult;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.LifecycleResumePauseEffectScope;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class LifecycleEffectKt$LifecycleStartEffectImpl$lambda$0$0$$inlined$onDispose$1 implements DisposableEffectResult {
    public /* synthetic */ Ref$ObjectRef $effectResult$inlined;
    public /* synthetic */ LifecycleOwner $lifecycleOwner$inlined;
    public /* synthetic */ LifecycleEventObserver $observer$inlined;
    public final /* synthetic */ int $r8$classId;

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        switch (this.$r8$classId) {
            case 0:
                this.$lifecycleOwner$inlined.getLifecycle().removeObserver((LifecycleEffectKt$$ExternalSyntheticLambda17) this.$observer$inlined);
                LifecycleStopOrDisposeEffectResult lifecycleStopOrDisposeEffectResult = (LifecycleStopOrDisposeEffectResult) this.$effectResult$inlined.element;
                if (lifecycleStopOrDisposeEffectResult != null) {
                    lifecycleStopOrDisposeEffectResult.runStopOrDisposeEffect();
                    break;
                }
                break;
            default:
                this.$lifecycleOwner$inlined.getLifecycle().removeObserver((LifecycleEffectKt$$ExternalSyntheticLambda17) this.$observer$inlined);
                LifecyclePauseOrDisposeEffectResult lifecyclePauseOrDisposeEffectResult = (LifecyclePauseOrDisposeEffectResult) this.$effectResult$inlined.element;
                if (lifecyclePauseOrDisposeEffectResult != null) {
                    LifecycleResumePauseEffectScope.AnonymousClass1 anonymousClass1 = (LifecycleResumePauseEffectScope.AnonymousClass1) lifecyclePauseOrDisposeEffectResult;
                    anonymousClass1.$onPauseOrDisposeEffect.invoke(anonymousClass1.this$0);
                    break;
                }
                break;
        }
    }
}
