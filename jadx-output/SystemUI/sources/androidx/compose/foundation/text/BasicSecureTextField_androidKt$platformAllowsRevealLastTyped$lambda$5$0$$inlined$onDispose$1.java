package androidx.compose.foundation.text;

import androidx.compose.runtime.DisposableEffectResult;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class BasicSecureTextField_androidKt$platformAllowsRevealLastTyped$lambda$5$0$$inlined$onDispose$1 implements DisposableEffectResult {
    public /* synthetic */ ContentResolverForSecureTextField $resolver$inlined;
    public /* synthetic */ BasicSecureTextField_androidKt$platformAllowsRevealLastTyped$settingsObserver$1$1 $settingsObserver$inlined;

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        ((BasicSecureTextField_androidKt$DefaultContentResolverForSecureTextField$1$1) this.$resolver$inlined).unregisterContentObserver(this.$settingsObserver$inlined);
    }
}
