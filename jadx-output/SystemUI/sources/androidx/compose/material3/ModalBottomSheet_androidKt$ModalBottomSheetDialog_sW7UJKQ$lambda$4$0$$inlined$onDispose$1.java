package androidx.compose.material3;

import androidx.compose.runtime.DisposableEffectResult;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ModalBottomSheet_androidKt$ModalBottomSheetDialog_sW7UJKQ$lambda$4$0$$inlined$onDispose$1 implements DisposableEffectResult {
    public /* synthetic */ ModalBottomSheetDialogWrapper $dialog$inlined;

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        ModalBottomSheetDialogWrapper modalBottomSheetDialogWrapper = this.$dialog$inlined;
        modalBottomSheetDialogWrapper.dismiss();
        modalBottomSheetDialogWrapper.disposeComposition();
    }
}
