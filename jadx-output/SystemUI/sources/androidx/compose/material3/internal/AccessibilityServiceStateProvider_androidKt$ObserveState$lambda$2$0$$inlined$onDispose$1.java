package androidx.compose.material3.internal;

import androidx.compose.runtime.DisposableEffectResult;
import androidx.lifecycle.LifecycleOwner;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class AccessibilityServiceStateProvider_androidKt$ObserveState$lambda$2$0$$inlined$onDispose$1 implements DisposableEffectResult {
    public /* synthetic */ LifecycleOwner $lifecycleOwner$inlined;
    public /* synthetic */ AccessibilityServiceStateProvider_androidKt$$ExternalSyntheticLambda4 $observer$inlined;
    public /* synthetic */ Function0 $onDispose$inlined;

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        this.$onDispose$inlined.invoke();
        this.$lifecycleOwner$inlined.getLifecycle().removeObserver(this.$observer$inlined);
    }
}
