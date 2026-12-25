package androidx.compose.ui.platform;

import androidx.compose.ui.input.pointer.PointerIcon;
import androidx.compose.ui.input.pointer.PointerIconService;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AndroidComposeView$pointerIconService$1 implements PointerIconService {
    public PointerIcon currentMouseCursorIcon;
    public PointerIcon currentStylusHoverIcon;
    public /* synthetic */ AndroidComposeView this$0;

    @Override // androidx.compose.ui.input.pointer.PointerIconService
    public PointerIcon getIcon() {
        return this.currentMouseCursorIcon;
    }

    @Override // androidx.compose.ui.input.pointer.PointerIconService
    public PointerIcon getStylusHoverIcon() {
        return this.currentStylusHoverIcon;
    }

    @Override // androidx.compose.ui.input.pointer.PointerIconService
    public void setIcon(PointerIcon pointerIcon) {
        if (pointerIcon == null) {
            pointerIcon = PointerIcon.Companion.getDefault();
        }
        this.currentMouseCursorIcon = pointerIcon;
        AndroidComposeViewVerificationHelperMethodsN.INSTANCE.setPointerIcon(this.this$0, pointerIcon);
    }

    @Override // androidx.compose.ui.input.pointer.PointerIconService
    public void setStylusHoverIcon(PointerIcon pointerIcon) {
        this.currentStylusHoverIcon = pointerIcon;
    }
}
