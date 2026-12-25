package com.android.compose.lifecycle;

import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DisposableEffectWithLifecycleKt$disposableEffectWithLifecycle$observer$1 implements LifecycleEventObserver {
    public /* synthetic */ Function1 $effect;
    public /* synthetic */ Ref$ObjectRef $effectResult;
    public /* synthetic */ Lifecycle $lifecycle;
    public /* synthetic */ Lifecycle.State $minActiveState;
    public /* synthetic */ DisposableEffectScope $this_disposableEffectWithLifecycle;

    /* JADX WARN: Type inference failed for: r2v3, types: [T, java.lang.Object] */
    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        Lifecycle lifecycle = this.$lifecycle;
        Lifecycle.State state = this.$minActiveState;
        Ref$ObjectRef ref$ObjectRef = this.$effectResult;
        Function1 function1 = this.$effect;
        DisposableEffectScope disposableEffectScope = this.$this_disposableEffectWithLifecycle;
        boolean zIsAtLeast = lifecycle.getCurrentState().isAtLeast(state);
        T t = ref$ObjectRef.element;
        if (zIsAtLeast) {
            if (t != 0) {
                return;
            }
            ref$ObjectRef.element = function1.invoke(disposableEffectScope);
        } else {
            DisposableEffectResult disposableEffectResult = (DisposableEffectResult) t;
            if (disposableEffectResult != null) {
                disposableEffectResult.dispose();
            }
            ref$ObjectRef.element = null;
        }
    }
}
