package androidx.compose.foundation.text.input.internal.selection;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.foundation.text.ContextMenu_androidKt;
import androidx.compose.foundation.text.TextContextMenuItems;
import androidx.compose.foundation.text.contextmenu.builder.TextContextMenuBuilderScope;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class TextFieldSelectionState_androidKt$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ TextFieldSelectionState f$0;
    public /* synthetic */ CoroutineScope f$1;
    public /* synthetic */ Context f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        TextFieldSelectionState textFieldSelectionState = this.f$0;
        CoroutineScope coroutineScope = this.f$1;
        Context context = this.f$2;
        TextContextMenuBuilderScope textContextMenuBuilderScope = (TextContextMenuBuilderScope) obj;
        textContextMenuBuilderScope.separator();
        TextFieldSelectionState_androidKt.addBasicTextFieldTextContextMenuComponents$lambda$0$textFieldSuspendItem(textContextMenuBuilderScope, coroutineScope, context, textFieldSelectionState, TextContextMenuItems.Cut, textFieldSelectionState.canShowCutMenuItem(), new TextFieldSelectionState_androidKt$addBasicTextFieldTextContextMenuComponents$1$1$1$1(textFieldSelectionState, null));
        TextFieldSelectionState_androidKt.addBasicTextFieldTextContextMenuComponents$lambda$0$textFieldSuspendItem(textContextMenuBuilderScope, coroutineScope, context, textFieldSelectionState, TextContextMenuItems.Copy, textFieldSelectionState.canShowCopyMenuItem(), new TextFieldSelectionState_androidKt$addBasicTextFieldTextContextMenuComponents$1$1$1$2(textFieldSelectionState, null));
        TextFieldSelectionState_androidKt.addBasicTextFieldTextContextMenuComponents$lambda$0$textFieldSuspendItem(textContextMenuBuilderScope, coroutineScope, context, textFieldSelectionState, TextContextMenuItems.Paste, textFieldSelectionState.canShowPasteMenuItem(), new TextFieldSelectionState_androidKt$addBasicTextFieldTextContextMenuComponents$1$1$1$3(textFieldSelectionState, null));
        TextContextMenuItems textContextMenuItems = TextContextMenuItems.SelectAll;
        boolean zCanShowSelectAllMenuItem = textFieldSelectionState.canShowSelectAllMenuItem();
        TextToolbarState textToolbarState = TextToolbarState.Selection;
        TextFieldSelectionState_androidKt$$ExternalSyntheticLambda2 textFieldSelectionState_androidKt$$ExternalSyntheticLambda2 = new TextFieldSelectionState_androidKt$$ExternalSyntheticLambda2(0);
        textFieldSelectionState_androidKt$$ExternalSyntheticLambda2.f$0 = textFieldSelectionState;
        VarHandle.storeStoreFence();
        TextFieldSelectionState_androidKt$$ExternalSyntheticLambda2 textFieldSelectionState_androidKt$$ExternalSyntheticLambda22 = new TextFieldSelectionState_androidKt$$ExternalSyntheticLambda2(1);
        textFieldSelectionState_androidKt$$ExternalSyntheticLambda22.f$0 = textFieldSelectionState;
        VarHandle.storeStoreFence();
        Resources resources = context.getResources();
        TextFieldSelectionState_androidKt$$ExternalSyntheticLambda6 textFieldSelectionState_androidKt$$ExternalSyntheticLambda6 = new TextFieldSelectionState_androidKt$$ExternalSyntheticLambda6();
        textFieldSelectionState_androidKt$$ExternalSyntheticLambda6.f$0 = textFieldSelectionState_androidKt$$ExternalSyntheticLambda22;
        textFieldSelectionState_androidKt$$ExternalSyntheticLambda6.f$1 = textFieldSelectionState_androidKt$$ExternalSyntheticLambda2;
        textFieldSelectionState_androidKt$$ExternalSyntheticLambda6.f$2 = textFieldSelectionState;
        textFieldSelectionState_androidKt$$ExternalSyntheticLambda6.f$3 = textToolbarState;
        VarHandle.storeStoreFence();
        ContextMenu_androidKt.textItem(textContextMenuBuilderScope, resources, textContextMenuItems, zCanShowSelectAllMenuItem, textFieldSelectionState_androidKt$$ExternalSyntheticLambda6);
        TextContextMenuItems textContextMenuItems2 = TextContextMenuItems.Autofill;
        boolean zCanShowAutofillMenuItem = textFieldSelectionState.canShowAutofillMenuItem();
        TextFieldSelectionState_androidKt$$ExternalSyntheticLambda2 textFieldSelectionState_androidKt$$ExternalSyntheticLambda23 = new TextFieldSelectionState_androidKt$$ExternalSyntheticLambda2(2);
        textFieldSelectionState_androidKt$$ExternalSyntheticLambda23.f$0 = textFieldSelectionState;
        VarHandle.storeStoreFence();
        TextToolbarState textToolbarState2 = TextToolbarState.None;
        Resources resources2 = context.getResources();
        TextFieldSelectionState_androidKt$$ExternalSyntheticLambda6 textFieldSelectionState_androidKt$$ExternalSyntheticLambda62 = new TextFieldSelectionState_androidKt$$ExternalSyntheticLambda6();
        textFieldSelectionState_androidKt$$ExternalSyntheticLambda62.f$0 = textFieldSelectionState_androidKt$$ExternalSyntheticLambda23;
        textFieldSelectionState_androidKt$$ExternalSyntheticLambda62.f$1 = null;
        textFieldSelectionState_androidKt$$ExternalSyntheticLambda62.f$2 = textFieldSelectionState;
        textFieldSelectionState_androidKt$$ExternalSyntheticLambda62.f$3 = textToolbarState2;
        VarHandle.storeStoreFence();
        ContextMenu_androidKt.textItem(textContextMenuBuilderScope, resources2, textContextMenuItems2, zCanShowAutofillMenuItem, textFieldSelectionState_androidKt$$ExternalSyntheticLambda62);
        textContextMenuBuilderScope.separator();
        return Unit.INSTANCE;
    }
}
