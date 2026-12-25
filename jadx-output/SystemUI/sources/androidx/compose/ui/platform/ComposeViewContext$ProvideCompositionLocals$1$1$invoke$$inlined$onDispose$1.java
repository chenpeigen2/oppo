package androidx.compose.ui.platform;

import androidx.compose.runtime.DisposableEffectResult;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ComposeViewContext$ProvideCompositionLocals$1$1$invoke$$inlined$onDispose$1 implements DisposableEffectResult {
    public /* synthetic */ DisposableSaveableStateRegistry $saveableStateRegistry$inlined;

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        this.$saveableStateRegistry$inlined.dispose();
    }
}
