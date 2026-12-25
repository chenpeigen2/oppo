package androidx.compose.foundation.text;

import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.text.input.OffsetMapping;
import androidx.compose.ui.text.input.TextFieldValue;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class TextFieldKeyInputKt {
    /* renamed from: textFieldKeyInput-2WJ9YEU, reason: not valid java name */
    public static final Modifier m774textFieldKeyInput2WJ9YEU(Modifier modifier, LegacyTextFieldState legacyTextFieldState, TextFieldSelectionManager textFieldSelectionManager, TextFieldValue textFieldValue, Function1 function1, boolean z, boolean z2, OffsetMapping offsetMapping, UndoManager undoManager, int i) {
        TextFieldKeyInputKt$$ExternalSyntheticLambda0 textFieldKeyInputKt$$ExternalSyntheticLambda0 = new TextFieldKeyInputKt$$ExternalSyntheticLambda0();
        textFieldKeyInputKt$$ExternalSyntheticLambda0.f$0 = legacyTextFieldState;
        textFieldKeyInputKt$$ExternalSyntheticLambda0.f$1 = textFieldSelectionManager;
        textFieldKeyInputKt$$ExternalSyntheticLambda0.f$2 = textFieldValue;
        textFieldKeyInputKt$$ExternalSyntheticLambda0.f$3 = z;
        textFieldKeyInputKt$$ExternalSyntheticLambda0.f$4 = z2;
        textFieldKeyInputKt$$ExternalSyntheticLambda0.f$5 = offsetMapping;
        textFieldKeyInputKt$$ExternalSyntheticLambda0.f$6 = undoManager;
        textFieldKeyInputKt$$ExternalSyntheticLambda0.f$7 = function1;
        textFieldKeyInputKt$$ExternalSyntheticLambda0.f$8 = i;
        VarHandle.storeStoreFence();
        return ComposedModifierKt.composed(modifier, InspectableValueKt.getNoInspectorInfo(), textFieldKeyInputKt$$ExternalSyntheticLambda0);
    }
}
