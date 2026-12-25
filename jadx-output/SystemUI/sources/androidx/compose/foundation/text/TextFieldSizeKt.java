package androidx.compose.foundation.text;

import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.text.TextStyle;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class TextFieldSizeKt {
    public static final Modifier legacyTextFieldMinSize(Modifier modifier, TextStyle textStyle) {
        TextFieldSizeKt$$ExternalSyntheticLambda0 textFieldSizeKt$$ExternalSyntheticLambda0 = new TextFieldSizeKt$$ExternalSyntheticLambda0(0);
        textFieldSizeKt$$ExternalSyntheticLambda0.f$0 = textStyle;
        VarHandle.storeStoreFence();
        return ComposedModifierKt.composed(modifier, InspectableValueKt.getNoInspectorInfo(), textFieldSizeKt$$ExternalSyntheticLambda0);
    }

    public static final Modifier textFieldMinSize(Modifier modifier, TextStyle textStyle) {
        return modifier.then(new TextFieldSizeElement(textStyle));
    }
}
