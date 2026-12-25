package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.contextmenu.ContextMenuScope;
import androidx.compose.foundation.contextmenu.ContextMenuState;
import androidx.compose.foundation.text.MenuItemsAvailability;
import androidx.compose.foundation.text.TextContextMenuItems;
import androidx.compose.runtime.State;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class TextFieldSelectionManagerKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ State f$0;
    public /* synthetic */ TextFieldSelectionManager f$1;
    public /* synthetic */ ContextMenuState f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        State state = this.f$0;
        TextFieldSelectionManager textFieldSelectionManager = this.f$1;
        ContextMenuState contextMenuState = this.f$2;
        ContextMenuScope contextMenuScope = (ContextMenuScope) obj;
        int i = ((MenuItemsAvailability) state.getValue()).value;
        TextContextMenuItems textContextMenuItems = TextContextMenuItems.Cut;
        boolean z = (i & 4) == 4;
        TextFieldSelectionManagerKt$$ExternalSyntheticLambda2 textFieldSelectionManagerKt$$ExternalSyntheticLambda2 = new TextFieldSelectionManagerKt$$ExternalSyntheticLambda2(0);
        textFieldSelectionManagerKt$$ExternalSyntheticLambda2.f$0 = textFieldSelectionManager;
        VarHandle.storeStoreFence();
        TextFieldSelectionManagerKt.contextMenuBuilder$lambda$0$textFieldItem(contextMenuScope, contextMenuState, textContextMenuItems, z, textFieldSelectionManagerKt$$ExternalSyntheticLambda2);
        TextContextMenuItems textContextMenuItems2 = TextContextMenuItems.Copy;
        boolean z2 = (i & 1) == 1;
        TextFieldSelectionManagerKt$$ExternalSyntheticLambda2 textFieldSelectionManagerKt$$ExternalSyntheticLambda22 = new TextFieldSelectionManagerKt$$ExternalSyntheticLambda2(1);
        textFieldSelectionManagerKt$$ExternalSyntheticLambda22.f$0 = textFieldSelectionManager;
        VarHandle.storeStoreFence();
        TextFieldSelectionManagerKt.contextMenuBuilder$lambda$0$textFieldItem(contextMenuScope, contextMenuState, textContextMenuItems2, z2, textFieldSelectionManagerKt$$ExternalSyntheticLambda22);
        TextContextMenuItems textContextMenuItems3 = TextContextMenuItems.Paste;
        boolean z3 = (i & 2) == 2;
        TextFieldSelectionManagerKt$$ExternalSyntheticLambda2 textFieldSelectionManagerKt$$ExternalSyntheticLambda23 = new TextFieldSelectionManagerKt$$ExternalSyntheticLambda2(2);
        textFieldSelectionManagerKt$$ExternalSyntheticLambda23.f$0 = textFieldSelectionManager;
        VarHandle.storeStoreFence();
        TextFieldSelectionManagerKt.contextMenuBuilder$lambda$0$textFieldItem(contextMenuScope, contextMenuState, textContextMenuItems3, z3, textFieldSelectionManagerKt$$ExternalSyntheticLambda23);
        TextContextMenuItems textContextMenuItems4 = TextContextMenuItems.SelectAll;
        boolean z4 = (i & 8) == 8;
        TextFieldSelectionManagerKt$$ExternalSyntheticLambda2 textFieldSelectionManagerKt$$ExternalSyntheticLambda24 = new TextFieldSelectionManagerKt$$ExternalSyntheticLambda2(3);
        textFieldSelectionManagerKt$$ExternalSyntheticLambda24.f$0 = textFieldSelectionManager;
        VarHandle.storeStoreFence();
        TextFieldSelectionManagerKt.contextMenuBuilder$lambda$0$textFieldItem(contextMenuScope, contextMenuState, textContextMenuItems4, z4, textFieldSelectionManagerKt$$ExternalSyntheticLambda24);
        TextContextMenuItems textContextMenuItems5 = TextContextMenuItems.Autofill;
        boolean z5 = (i & 16) == 16;
        TextFieldSelectionManagerKt$$ExternalSyntheticLambda2 textFieldSelectionManagerKt$$ExternalSyntheticLambda25 = new TextFieldSelectionManagerKt$$ExternalSyntheticLambda2(4);
        textFieldSelectionManagerKt$$ExternalSyntheticLambda25.f$0 = textFieldSelectionManager;
        VarHandle.storeStoreFence();
        TextFieldSelectionManagerKt.contextMenuBuilder$lambda$0$textFieldItem(contextMenuScope, contextMenuState, textContextMenuItems5, z5, textFieldSelectionManagerKt$$ExternalSyntheticLambda25);
        return Unit.INSTANCE;
    }
}
