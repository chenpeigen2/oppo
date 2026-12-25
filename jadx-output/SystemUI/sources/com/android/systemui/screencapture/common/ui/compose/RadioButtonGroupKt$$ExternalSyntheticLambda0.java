package com.android.systemui.screencapture.common.ui.compose;

import androidx.compose.material3.ToggleButtonColors;
import androidx.compose.material3.ToggleButtonShapes;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class RadioButtonGroupKt$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ RadioButtonGroupItem f$0;
    public /* synthetic */ ToggleButtonColors f$1;
    public /* synthetic */ ToggleButtonShapes f$2;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        RadioButtonGroupItem radioButtonGroupItem = this.f$0;
        ToggleButtonColors toggleButtonColors = this.f$1;
        ToggleButtonShapes toggleButtonShapes = this.f$2;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(676232771, iIntValue, -1, "com.android.systemui.screencapture.common.ui.compose.RadioButtonGroup.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RadioButtonGroup.kt:110)");
            }
            RadioButtonGroupKt.SelectableRadioButton(radioButtonGroupItem, toggleButtonColors, toggleButtonShapes, radioButtonGroupItem.getModifier(), composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
