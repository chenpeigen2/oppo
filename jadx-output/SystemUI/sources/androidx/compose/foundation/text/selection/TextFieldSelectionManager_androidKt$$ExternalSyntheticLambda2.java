package androidx.compose.foundation.text.selection;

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
public final /* synthetic */ class TextFieldSelectionManager_androidKt$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ TextFieldSelectionManager f$0;
    public /* synthetic */ CoroutineScope f$1;
    public /* synthetic */ Context f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        TextFieldSelectionManager textFieldSelectionManager = this.f$0;
        CoroutineScope coroutineScope = this.f$1;
        Context context = this.f$2;
        TextContextMenuBuilderScope textContextMenuBuilderScope = (TextContextMenuBuilderScope) obj;
        textContextMenuBuilderScope.separator();
        TextFieldSelectionManager_androidKt.addBasicTextFieldTextContextMenuComponents$lambda$0$textFieldSuspendItem(textContextMenuBuilderScope, coroutineScope, context, TextContextMenuItems.Cut, textFieldSelectionManager.canShowCutMenuItem$foundation(), new TextFieldSelectionManager_androidKt$addBasicTextFieldTextContextMenuComponents$1$2$1$1(textFieldSelectionManager, null));
        TextFieldSelectionManager_androidKt.addBasicTextFieldTextContextMenuComponents$lambda$0$textFieldSuspendItem(textContextMenuBuilderScope, coroutineScope, context, TextContextMenuItems.Copy, textFieldSelectionManager.canShowCopyMenuItem$foundation(), new TextFieldSelectionManager_androidKt$addBasicTextFieldTextContextMenuComponents$1$2$1$2(textFieldSelectionManager, null));
        TextFieldSelectionManager_androidKt.addBasicTextFieldTextContextMenuComponents$lambda$0$textFieldSuspendItem(textContextMenuBuilderScope, coroutineScope, context, TextContextMenuItems.Paste, textFieldSelectionManager.canShowPasteMenuItem$foundation(), new TextFieldSelectionManager_androidKt$addBasicTextFieldTextContextMenuComponents$1$2$1$3(textFieldSelectionManager, null));
        TextContextMenuItems textContextMenuItems = TextContextMenuItems.SelectAll;
        boolean zCanShowSelectAllMenuItem$foundation = textFieldSelectionManager.canShowSelectAllMenuItem$foundation();
        TextFieldSelectionManager_androidKt$$ExternalSyntheticLambda5 textFieldSelectionManager_androidKt$$ExternalSyntheticLambda5 = new TextFieldSelectionManager_androidKt$$ExternalSyntheticLambda5(0);
        textFieldSelectionManager_androidKt$$ExternalSyntheticLambda5.f$0 = textFieldSelectionManager;
        VarHandle.storeStoreFence();
        TextFieldSelectionManager_androidKt$$ExternalSyntheticLambda5 textFieldSelectionManager_androidKt$$ExternalSyntheticLambda52 = new TextFieldSelectionManager_androidKt$$ExternalSyntheticLambda5(1);
        textFieldSelectionManager_androidKt$$ExternalSyntheticLambda52.f$0 = textFieldSelectionManager;
        VarHandle.storeStoreFence();
        Resources resources = context.getResources();
        TextFieldSelectionManager_androidKt$$ExternalSyntheticLambda4 textFieldSelectionManager_androidKt$$ExternalSyntheticLambda4 = new TextFieldSelectionManager_androidKt$$ExternalSyntheticLambda4(2);
        textFieldSelectionManager_androidKt$$ExternalSyntheticLambda4.f$0 = textFieldSelectionManager_androidKt$$ExternalSyntheticLambda52;
        textFieldSelectionManager_androidKt$$ExternalSyntheticLambda4.f$1 = textFieldSelectionManager_androidKt$$ExternalSyntheticLambda5;
        VarHandle.storeStoreFence();
        ContextMenu_androidKt.textItem(textContextMenuBuilderScope, resources, textContextMenuItems, zCanShowSelectAllMenuItem$foundation, textFieldSelectionManager_androidKt$$ExternalSyntheticLambda4);
        TextContextMenuItems textContextMenuItems2 = TextContextMenuItems.Autofill;
        boolean zCanShowAutofillMenuItem$foundation = textFieldSelectionManager.canShowAutofillMenuItem$foundation();
        TextFieldSelectionManager_androidKt$$ExternalSyntheticLambda5 textFieldSelectionManager_androidKt$$ExternalSyntheticLambda53 = new TextFieldSelectionManager_androidKt$$ExternalSyntheticLambda5(2);
        textFieldSelectionManager_androidKt$$ExternalSyntheticLambda53.f$0 = textFieldSelectionManager;
        VarHandle.storeStoreFence();
        Resources resources2 = context.getResources();
        TextFieldSelectionManager_androidKt$$ExternalSyntheticLambda4 textFieldSelectionManager_androidKt$$ExternalSyntheticLambda42 = new TextFieldSelectionManager_androidKt$$ExternalSyntheticLambda4(2);
        textFieldSelectionManager_androidKt$$ExternalSyntheticLambda42.f$0 = textFieldSelectionManager_androidKt$$ExternalSyntheticLambda53;
        textFieldSelectionManager_androidKt$$ExternalSyntheticLambda42.f$1 = null;
        VarHandle.storeStoreFence();
        ContextMenu_androidKt.textItem(textContextMenuBuilderScope, resources2, textContextMenuItems2, zCanShowAutofillMenuItem$foundation, textFieldSelectionManager_androidKt$$ExternalSyntheticLambda42);
        textContextMenuBuilderScope.separator();
        return Unit.INSTANCE;
    }
}
