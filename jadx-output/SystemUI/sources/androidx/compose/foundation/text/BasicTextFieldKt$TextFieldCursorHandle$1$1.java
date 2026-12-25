package androidx.compose.foundation.text;

import androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState;
import androidx.compose.foundation.text.selection.OffsetProvider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class BasicTextFieldKt$TextFieldCursorHandle$1$1 implements OffsetProvider {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ TextFieldSelectionState $selectionState;

    @Override // androidx.compose.foundation.text.selection.OffsetProvider
    /* renamed from: provide-F1C5BW0, reason: not valid java name */
    public final long mo677provideF1C5BW0() {
        switch (this.$r8$classId) {
            case 0:
                return this.$selectionState.getCursorHandleState$foundation(true).m898getPositionF1C5BW0();
            case 1:
                return this.$selectionState.getSelectionHandleState$foundation(true, true).m898getPositionF1C5BW0();
            default:
                return this.$selectionState.getSelectionHandleState$foundation(false, true).m898getPositionF1C5BW0();
        }
    }
}
