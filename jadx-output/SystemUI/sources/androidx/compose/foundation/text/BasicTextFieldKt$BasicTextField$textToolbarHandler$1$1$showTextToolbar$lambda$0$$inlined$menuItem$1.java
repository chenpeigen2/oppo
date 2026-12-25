package androidx.compose.foundation.text;

import androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState;
import androidx.compose.foundation.text.input.internal.selection.TextToolbarState;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class BasicTextFieldKt$BasicTextField$textToolbarHandler$1$1$showTextToolbar$lambda$0$$inlined$menuItem$1 implements Function0 {
    public /* synthetic */ CoroutineScope $coroutineScope$inlined;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ TextFieldSelectionState $this_menuItem;
    public /* synthetic */ TextFieldSelectionState $this_with$inlined;

    public /* synthetic */ BasicTextFieldKt$BasicTextField$textToolbarHandler$1$1$showTextToolbar$lambda$0$$inlined$menuItem$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                BuildersKt.launch$default(this.$coroutineScope$inlined, null, CoroutineStart.UNDISPATCHED, new BasicTextFieldKt$BasicTextField$textToolbarHandler$1$1$showTextToolbar$2$1$1(this.$this_with$inlined, null), 1);
                this.$this_menuItem.updateTextToolbarState(TextToolbarState.None);
                break;
            case 1:
                BuildersKt.launch$default(this.$coroutineScope$inlined, null, CoroutineStart.UNDISPATCHED, new BasicTextFieldKt$BasicTextField$textToolbarHandler$1$1$showTextToolbar$2$2$1(this.$this_with$inlined, null), 1);
                this.$this_menuItem.updateTextToolbarState(TextToolbarState.None);
                break;
            default:
                BuildersKt.launch$default(this.$coroutineScope$inlined, null, CoroutineStart.UNDISPATCHED, new BasicTextFieldKt$BasicTextField$textToolbarHandler$1$1$showTextToolbar$2$3$1(this.$this_with$inlined, null), 1);
                this.$this_menuItem.updateTextToolbarState(TextToolbarState.None);
                break;
        }
        return Unit.INSTANCE;
    }
}
