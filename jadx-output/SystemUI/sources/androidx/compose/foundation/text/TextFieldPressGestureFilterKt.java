package androidx.compose.foundation.text;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.InspectableValueKt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class TextFieldPressGestureFilterKt {
    public static final Modifier tapPressTextFieldModifier(Modifier modifier, MutableInteractionSource mutableInteractionSource, boolean z, Function1 function1) {
        if (!z) {
            return modifier;
        }
        TextFieldPressGestureFilterKt$$ExternalSyntheticLambda0 textFieldPressGestureFilterKt$$ExternalSyntheticLambda0 = new TextFieldPressGestureFilterKt$$ExternalSyntheticLambda0();
        textFieldPressGestureFilterKt$$ExternalSyntheticLambda0.f$0 = function1;
        textFieldPressGestureFilterKt$$ExternalSyntheticLambda0.f$1 = mutableInteractionSource;
        VarHandle.storeStoreFence();
        return ComposedModifierKt.composed(modifier, InspectableValueKt.getNoInspectorInfo(), textFieldPressGestureFilterKt$$ExternalSyntheticLambda0);
    }
}
