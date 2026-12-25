package androidx.compose.ui.autofill;

import androidx.collection.MutableScatterMap;
import androidx.compose.ui.semantics.SemanticsActions;
import androidx.compose.ui.semantics.SemanticsConfiguration;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class AndroidAutofillManager_androidKt {
    private static final String logTag = "ComposeAutofillManager";

    public static final boolean access$isAutofillable(SemanticsConfiguration semanticsConfiguration) {
        MutableScatterMap props$ui = semanticsConfiguration.getProps$ui();
        SemanticsActions semanticsActions = SemanticsActions.INSTANCE;
        return props$ui.contains(semanticsActions.getOnAutofillText()) || semanticsConfiguration.getProps$ui().contains(semanticsActions.getOnFillData());
    }
}
