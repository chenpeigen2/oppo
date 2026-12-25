package com.android.systemui.screencapture.common.ui.compose;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.ToggleButtonDefaults;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.common.ui.compose.IconKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class RadioButtonGroupKt$$ExternalSyntheticLambda5 implements Function3 {
    public /* synthetic */ RadioButtonGroupItem f$0;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        RadioButtonGroupItem radioButtonGroupItem = this.f$0;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        float f = RadioButtonGroupKt.ICON_SIZE;
        if (composer.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(316900761, iIntValue, -1, "com.android.systemui.screencapture.common.ui.compose.SelectableRadioButton.<anonymous> (RadioButtonGroup.kt:154)");
            }
            if (radioButtonGroupItem.getIcon() != null && radioButtonGroupItem.getLabel() != null) {
                composer.startReplaceGroup(452514485);
                Icon icon = radioButtonGroupItem.getIcon();
                Modifier.Companion companion = Modifier.Companion;
                IconKt.m5562IconFNF3uiM(icon, SizeKt.m504size3ABfNKs(companion, f), 0L, composer, 48, 4);
                SpacerKt.Spacer(SizeKt.m504size3ABfNKs(companion, ToggleButtonDefaults.INSTANCE.m1746getIconSpacingD9Ej5fM()), composer, 0);
                TextKt.m1734TextNvy7gAk(radioButtonGroupItem.getLabel(), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
                composer.endReplaceGroup();
            } else if (radioButtonGroupItem.getIcon() != null) {
                composer.startReplaceGroup(452718806);
                IconKt.m5562IconFNF3uiM(radioButtonGroupItem.getIcon(), SizeKt.m504size3ABfNKs(Modifier.Companion, f), 0L, composer, 48, 4);
                composer.endReplaceGroup();
            } else {
                if (radioButtonGroupItem.getLabel() != null) {
                    composer.startReplaceGroup(452829569);
                    TextKt.m1734TextNvy7gAk(radioButtonGroupItem.getLabel(), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
                    composer = composer;
                } else {
                    composer.startReplaceGroup(446798953);
                }
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
