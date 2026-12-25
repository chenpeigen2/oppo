package androidx.compose.foundation.text;

import androidx.compose.foundation.text.input.TextFieldDecorator;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class BasicTextFieldKt$DefaultTextFieldDecorator$1 implements TextFieldDecorator {
    public static final BasicTextFieldKt$DefaultTextFieldDecorator$1 INSTANCE = new BasicTextFieldKt$DefaultTextFieldDecorator$1();

    @Override // androidx.compose.foundation.text.input.TextFieldDecorator
    public final void Decoration(Function2 function2, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-2101003086);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(function2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(this) ? 32 : 16;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2101003086, i2, -1, "androidx.compose.foundation.text.DefaultTextFieldDecorator.<no name provided>.Decoration (BasicTextField.kt:649)");
            }
            if (CoreTextFieldKt$$ExternalSyntheticOutline0.m(function2, composerStartRestartGroup, i2 & 14)) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            BasicTextFieldKt$DefaultTextFieldDecorator$1$$ExternalSyntheticLambda1 basicTextFieldKt$DefaultTextFieldDecorator$1$$ExternalSyntheticLambda1 = new BasicTextFieldKt$DefaultTextFieldDecorator$1$$ExternalSyntheticLambda1();
            basicTextFieldKt$DefaultTextFieldDecorator$1$$ExternalSyntheticLambda1.f$0 = this;
            basicTextFieldKt$DefaultTextFieldDecorator$1$$ExternalSyntheticLambda1.f$1 = function2;
            basicTextFieldKt$DefaultTextFieldDecorator$1$$ExternalSyntheticLambda1.f$2 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(basicTextFieldKt$DefaultTextFieldDecorator$1$$ExternalSyntheticLambda1);
        }
    }
}
