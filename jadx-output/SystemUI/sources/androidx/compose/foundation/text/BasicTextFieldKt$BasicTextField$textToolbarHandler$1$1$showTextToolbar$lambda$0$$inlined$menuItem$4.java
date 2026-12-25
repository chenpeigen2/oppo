package androidx.compose.foundation.text;

import androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState;
import androidx.compose.foundation.text.input.internal.selection.TextToolbarState;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class BasicTextFieldKt$BasicTextField$textToolbarHandler$1$1$showTextToolbar$lambda$0$$inlined$menuItem$4 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ TextFieldSelectionState $this_menuItem;
    public /* synthetic */ TextFieldSelectionState $this_with$inlined;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                this.$this_with$inlined.selectAll();
                this.$this_menuItem.updateTextToolbarState(TextToolbarState.Selection);
                break;
            default:
                this.$this_with$inlined.autofill();
                this.$this_menuItem.updateTextToolbarState(TextToolbarState.None);
                break;
        }
        return Unit.INSTANCE;
    }
}
