package androidx.compose.foundation.text.input.internal.selection;

import androidx.compose.foundation.contextmenu.ContextMenuState;
import androidx.compose.foundation.contextmenu.ContextMenuStateKt;
import androidx.compose.foundation.text.TextContextMenuItems;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TextFieldSelectionStateKt$contextMenuBuilder$lambda$0$textFieldItem$$inlined$TextItem$1 implements Function0 {
    public /* synthetic */ TextContextMenuItems $label$inlined;
    public /* synthetic */ Function2 $onMenuItemClicked$inlined;
    public /* synthetic */ ContextMenuState $state;
    public /* synthetic */ TextFieldSelectionState $this_contextMenuBuilder$inlined;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.$onMenuItemClicked$inlined.invoke(this.$this_contextMenuBuilder$inlined, this.$label$inlined);
        ContextMenuStateKt.close(this.$state);
        return Unit.INSTANCE;
    }
}
