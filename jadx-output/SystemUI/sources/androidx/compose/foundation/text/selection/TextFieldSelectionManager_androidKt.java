package androidx.compose.foundation.text.selection;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.foundation.Magnifier_androidKt;
import androidx.compose.foundation.internal.ClipboardUtils;
import androidx.compose.foundation.text.ContextMenu_androidKt;
import androidx.compose.foundation.text.TextContextMenuItems;
import androidx.compose.foundation.text.contextmenu.builder.TextContextMenuBuilderScope;
import androidx.compose.foundation.text.contextmenu.modifier.TextContextMenuModifier_androidKt;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.Clipboard;
import androidx.compose.ui.platform.InspectableValueKt;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class TextFieldSelectionManager_androidKt {
    public static final Modifier addBasicTextFieldTextContextMenuComponents(Modifier modifier, TextFieldSelectionManager textFieldSelectionManager, CoroutineScope coroutineScope) {
        TextFieldSelectionManager_androidKt$$ExternalSyntheticLambda1 textFieldSelectionManager_androidKt$$ExternalSyntheticLambda1 = new TextFieldSelectionManager_androidKt$$ExternalSyntheticLambda1();
        textFieldSelectionManager_androidKt$$ExternalSyntheticLambda1.f$0 = textFieldSelectionManager;
        textFieldSelectionManager_androidKt$$ExternalSyntheticLambda1.f$1 = coroutineScope;
        VarHandle.storeStoreFence();
        return TextContextMenuModifier_androidKt.addTextContextMenuComponentsWithContext(modifier, textFieldSelectionManager_androidKt$$ExternalSyntheticLambda1);
    }

    public static final void addBasicTextFieldTextContextMenuComponents$lambda$0$textFieldSuspendItem(TextContextMenuBuilderScope textContextMenuBuilderScope, CoroutineScope coroutineScope, Context context, TextContextMenuItems textContextMenuItems, boolean z, Function1 function1) {
        TextFieldSelectionManager_androidKt$$ExternalSyntheticLambda3 textFieldSelectionManager_androidKt$$ExternalSyntheticLambda3 = new TextFieldSelectionManager_androidKt$$ExternalSyntheticLambda3(1);
        textFieldSelectionManager_androidKt$$ExternalSyntheticLambda3.f$0 = coroutineScope;
        textFieldSelectionManager_androidKt$$ExternalSyntheticLambda3.f$1 = function1;
        VarHandle.storeStoreFence();
        Resources resources = context.getResources();
        TextFieldSelectionManager_androidKt$$ExternalSyntheticLambda4 textFieldSelectionManager_androidKt$$ExternalSyntheticLambda4 = new TextFieldSelectionManager_androidKt$$ExternalSyntheticLambda4(2);
        textFieldSelectionManager_androidKt$$ExternalSyntheticLambda4.f$0 = textFieldSelectionManager_androidKt$$ExternalSyntheticLambda3;
        textFieldSelectionManager_androidKt$$ExternalSyntheticLambda4.f$1 = null;
        VarHandle.storeStoreFence();
        ContextMenu_androidKt.textItem(textContextMenuBuilderScope, resources, textContextMenuItems, z, textFieldSelectionManager_androidKt$$ExternalSyntheticLambda4);
    }

    public static final Object hasAvailableTextToPaste(TextFieldSelectionManager textFieldSelectionManager, Continuation continuation) {
        Clipboard clipboard$foundation = textFieldSelectionManager.getClipboard$foundation();
        return Boxing.boxBoolean(clipboard$foundation != null ? ClipboardUtils.hasText(clipboard$foundation) : false);
    }

    public static final boolean isSelectionHandleInVisibleBound(TextFieldSelectionManager textFieldSelectionManager, boolean z) {
        return TextFieldSelectionManagerKt.isSelectionHandleInVisibleBoundDefault(textFieldSelectionManager, z);
    }

    public static final Modifier textFieldMagnifier(Modifier modifier, TextFieldSelectionManager textFieldSelectionManager) {
        int i = Magnifier_androidKt.$r8$clinit;
        TextFieldSelectionManager_androidKt$$ExternalSyntheticLambda0 textFieldSelectionManager_androidKt$$ExternalSyntheticLambda0 = new TextFieldSelectionManager_androidKt$$ExternalSyntheticLambda0();
        textFieldSelectionManager_androidKt$$ExternalSyntheticLambda0.f$0 = textFieldSelectionManager;
        VarHandle.storeStoreFence();
        return ComposedModifierKt.composed(modifier, InspectableValueKt.getNoInspectorInfo(), textFieldSelectionManager_androidKt$$ExternalSyntheticLambda0);
    }
}
