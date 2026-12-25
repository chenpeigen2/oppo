package androidx.compose.foundation.text.input.internal.selection;

import androidx.compose.foundation.contextmenu.ContextMenuScope;
import androidx.compose.foundation.contextmenu.ContextMenuState;
import androidx.compose.foundation.text.MenuItemsAvailability;
import androidx.compose.foundation.text.TextContextMenuItems;
import androidx.compose.runtime.State;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class TextFieldSelectionStateKt$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ State f$0;
    public /* synthetic */ ContextMenuState f$1;
    public /* synthetic */ Function2 f$2;
    public /* synthetic */ TextFieldSelectionState f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        State state = this.f$0;
        ContextMenuState contextMenuState = this.f$1;
        Function2 function2 = this.f$2;
        TextFieldSelectionState textFieldSelectionState = this.f$3;
        ContextMenuScope contextMenuScope = (ContextMenuScope) obj;
        int i = ((MenuItemsAvailability) state.getValue()).value;
        TextFieldSelectionStateKt.contextMenuBuilder$lambda$0$textFieldItem(contextMenuScope, contextMenuState, function2, textFieldSelectionState, TextContextMenuItems.Cut, (i & 4) == 4);
        TextFieldSelectionStateKt.contextMenuBuilder$lambda$0$textFieldItem(contextMenuScope, contextMenuState, function2, textFieldSelectionState, TextContextMenuItems.Copy, (i & 1) == 1);
        TextFieldSelectionStateKt.contextMenuBuilder$lambda$0$textFieldItem(contextMenuScope, contextMenuState, function2, textFieldSelectionState, TextContextMenuItems.Paste, (i & 2) == 2);
        TextFieldSelectionStateKt.contextMenuBuilder$lambda$0$textFieldItem(contextMenuScope, contextMenuState, function2, textFieldSelectionState, TextContextMenuItems.SelectAll, (i & 8) == 8);
        TextFieldSelectionStateKt.contextMenuBuilder$lambda$0$textFieldItem(contextMenuScope, contextMenuState, function2, textFieldSelectionState, TextContextMenuItems.Autofill, (i & 16) == 16);
        return Unit.INSTANCE;
    }
}
