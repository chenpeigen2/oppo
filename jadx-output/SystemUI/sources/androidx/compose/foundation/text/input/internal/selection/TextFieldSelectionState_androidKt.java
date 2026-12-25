package androidx.compose.foundation.text.input.internal.selection;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.text.ContextMenu_androidKt;
import androidx.compose.foundation.text.TextContextMenuItems;
import androidx.compose.foundation.text.TextDragObserver;
import androidx.compose.foundation.text.contextmenu.builder.TextContextMenuBuilderScope;
import androidx.compose.foundation.text.contextmenu.modifier.TextContextMenuModifier_androidKt;
import androidx.compose.foundation.text.selection.MouseSelectionObserver;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.pointer.PointerInputScope;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class TextFieldSelectionState_androidKt {
    public static final Modifier addBasicTextFieldTextContextMenuComponents(Modifier modifier, TextFieldSelectionState textFieldSelectionState, CoroutineScope coroutineScope) {
        TextFieldSelectionState_androidKt$$ExternalSyntheticLambda0 textFieldSelectionState_androidKt$$ExternalSyntheticLambda0 = new TextFieldSelectionState_androidKt$$ExternalSyntheticLambda0();
        textFieldSelectionState_androidKt$$ExternalSyntheticLambda0.f$0 = textFieldSelectionState;
        textFieldSelectionState_androidKt$$ExternalSyntheticLambda0.f$1 = coroutineScope;
        VarHandle.storeStoreFence();
        return TextContextMenuModifier_androidKt.addTextContextMenuComponentsWithContext(modifier, textFieldSelectionState_androidKt$$ExternalSyntheticLambda0);
    }

    public static final void addBasicTextFieldTextContextMenuComponents$lambda$0$textFieldSuspendItem(TextContextMenuBuilderScope textContextMenuBuilderScope, CoroutineScope coroutineScope, Context context, TextFieldSelectionState textFieldSelectionState, TextContextMenuItems textContextMenuItems, boolean z, Function1 function1) {
        TextFieldSelectionState_androidKt$$ExternalSyntheticLambda5 textFieldSelectionState_androidKt$$ExternalSyntheticLambda5 = new TextFieldSelectionState_androidKt$$ExternalSyntheticLambda5();
        textFieldSelectionState_androidKt$$ExternalSyntheticLambda5.f$0 = coroutineScope;
        textFieldSelectionState_androidKt$$ExternalSyntheticLambda5.f$1 = function1;
        VarHandle.storeStoreFence();
        TextToolbarState textToolbarState = TextToolbarState.None;
        Resources resources = context.getResources();
        TextFieldSelectionState_androidKt$$ExternalSyntheticLambda6 textFieldSelectionState_androidKt$$ExternalSyntheticLambda6 = new TextFieldSelectionState_androidKt$$ExternalSyntheticLambda6();
        textFieldSelectionState_androidKt$$ExternalSyntheticLambda6.f$0 = textFieldSelectionState_androidKt$$ExternalSyntheticLambda5;
        textFieldSelectionState_androidKt$$ExternalSyntheticLambda6.f$1 = null;
        textFieldSelectionState_androidKt$$ExternalSyntheticLambda6.f$2 = textFieldSelectionState;
        textFieldSelectionState_androidKt$$ExternalSyntheticLambda6.f$3 = textToolbarState;
        VarHandle.storeStoreFence();
        ContextMenu_androidKt.textItem(textContextMenuBuilderScope, resources, textContextMenuItems, z, textFieldSelectionState_androidKt$$ExternalSyntheticLambda6);
    }

    public static final Object detectTextFieldTapGestures(TextFieldSelectionState textFieldSelectionState, PointerInputScope pointerInputScope, MutableInteractionSource mutableInteractionSource, Function0 function0, Function0 function02, Continuation continuation) {
        Object objDefaultDetectTextFieldTapGestures = TextFieldSelectionStateKt.defaultDetectTextFieldTapGestures(textFieldSelectionState, pointerInputScope, mutableInteractionSource, function0, function02, continuation);
        return objDefaultDetectTextFieldTapGestures == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDefaultDetectTextFieldTapGestures : Unit.INSTANCE;
    }

    public static final Object textFieldSelectionGestures(TextFieldSelectionState textFieldSelectionState, PointerInputScope pointerInputScope, MouseSelectionObserver mouseSelectionObserver, TextDragObserver textDragObserver, Continuation continuation) {
        Object objDefaultTextFieldSelectionGestures = TextFieldSelectionStateKt.defaultTextFieldSelectionGestures(pointerInputScope, mouseSelectionObserver, textDragObserver, continuation);
        return objDefaultTextFieldSelectionGestures == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDefaultTextFieldSelectionGestures : Unit.INSTANCE;
    }
}
