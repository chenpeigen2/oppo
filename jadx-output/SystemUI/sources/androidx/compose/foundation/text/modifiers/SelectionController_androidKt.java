package androidx.compose.foundation.text.modifiers;

import androidx.compose.foundation.text.selection.SelectionRegistrar;
import androidx.compose.ui.Modifier;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class SelectionController_androidKt {
    public static final Modifier makeSelectionModifier(SelectionRegistrar selectionRegistrar, long j, Function0 function0) {
        return SelectionControllerKt.makeDefaultSelectionModifier(selectionRegistrar, j, function0);
    }
}
