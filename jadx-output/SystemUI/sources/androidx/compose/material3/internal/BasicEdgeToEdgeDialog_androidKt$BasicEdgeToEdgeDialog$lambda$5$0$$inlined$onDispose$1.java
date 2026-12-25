package androidx.compose.material3.internal;

import androidx.compose.runtime.DisposableEffectResult;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class BasicEdgeToEdgeDialog_androidKt$BasicEdgeToEdgeDialog$lambda$5$0$$inlined$onDispose$1 implements DisposableEffectResult {
    public /* synthetic */ DialogWrapper $dialog$inlined;

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        DialogWrapper dialogWrapper = this.$dialog$inlined;
        dialogWrapper.dismiss();
        dialogWrapper.disposeComposition();
    }
}
