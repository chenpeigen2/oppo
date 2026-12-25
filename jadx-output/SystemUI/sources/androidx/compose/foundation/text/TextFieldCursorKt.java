package androidx.compose.foundation.text;

import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.text.input.OffsetMapping;
import androidx.compose.ui.text.input.TextFieldValue;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class TextFieldCursorKt {
    public static final Modifier cursor(Modifier modifier, LegacyTextFieldState legacyTextFieldState, TextFieldValue textFieldValue, OffsetMapping offsetMapping, Brush brush, boolean z) {
        if (!z) {
            return modifier;
        }
        TextFieldCursorKt$$ExternalSyntheticLambda0 textFieldCursorKt$$ExternalSyntheticLambda0 = new TextFieldCursorKt$$ExternalSyntheticLambda0();
        textFieldCursorKt$$ExternalSyntheticLambda0.f$0 = brush;
        textFieldCursorKt$$ExternalSyntheticLambda0.f$1 = legacyTextFieldState;
        textFieldCursorKt$$ExternalSyntheticLambda0.f$2 = textFieldValue;
        textFieldCursorKt$$ExternalSyntheticLambda0.f$3 = offsetMapping;
        VarHandle.storeStoreFence();
        return ComposedModifierKt.composed(modifier, InspectableValueKt.getNoInspectorInfo(), textFieldCursorKt$$ExternalSyntheticLambda0);
    }
}
