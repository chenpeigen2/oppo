package com.android.compose.lifecycle;

import androidx.compose.runtime.DisposableEffectResult;
import androidx.lifecycle.Lifecycle;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DisposableEffectWithLifecycleKt$disposableEffectWithLifecycle$$inlined$onDispose$1 implements DisposableEffectResult {
    public /* synthetic */ Ref$ObjectRef $effectResult$inlined;
    public /* synthetic */ Lifecycle $lifecycle$inlined;
    public /* synthetic */ DisposableEffectWithLifecycleKt$disposableEffectWithLifecycle$observer$1 $observer$inlined;

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        this.$lifecycle$inlined.removeObserver(this.$observer$inlined);
        Ref$ObjectRef ref$ObjectRef = this.$effectResult$inlined;
        DisposableEffectResult disposableEffectResult = (DisposableEffectResult) ref$ObjectRef.element;
        if (disposableEffectResult != null) {
            disposableEffectResult.dispose();
        }
        ref$ObjectRef.element = null;
    }
}
