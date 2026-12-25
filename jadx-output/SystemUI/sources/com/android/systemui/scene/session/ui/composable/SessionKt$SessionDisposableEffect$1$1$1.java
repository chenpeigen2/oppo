package com.android.systemui.scene.session.ui.composable;

import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.RememberObserver;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SessionKt$SessionDisposableEffect$1$1$1 implements RememberObserver {
    public /* synthetic */ Function1 $effect;
    public DisposableEffectResult onDispose;

    public final DisposableEffectResult getOnDispose() {
        return this.onDispose;
    }

    @Override // androidx.compose.runtime.RememberObserver
    public final void onAbandoned() {
    }

    @Override // androidx.compose.runtime.RememberObserver
    public final void onForgotten() {
        DisposableEffectResult disposableEffectResult = this.onDispose;
        if (disposableEffectResult != null) {
            disposableEffectResult.dispose();
        }
        this.onDispose = null;
    }

    @Override // androidx.compose.runtime.RememberObserver
    public final void onRemembered() {
        this.onDispose = (DisposableEffectResult) this.$effect.invoke(new DisposableEffectScope());
    }

    public final void setOnDispose(DisposableEffectResult disposableEffectResult) {
        this.onDispose = disposableEffectResult;
    }
}
