package androidx.compose.ui.window;

import androidx.compose.runtime.DisposableEffectResult;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class AndroidPopup_androidKt$Popup$2$1$invoke$$inlined$onDispose$1 implements DisposableEffectResult {
    public /* synthetic */ PopupLayout $popupLayout$inlined;

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        PopupLayout popupLayout = this.$popupLayout$inlined;
        popupLayout.disposeComposition();
        popupLayout.dismiss();
    }
}
