package com.android.systemui.screencapture.common.ui.compose;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.common.ui.compose.IconKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PrimaryButtonKt$$ExternalSyntheticLambda1 implements Function3 {
    public /* synthetic */ Icon f$0;
    public /* synthetic */ float f$1;
    public /* synthetic */ String f$2;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Icon icon = this.f$0;
        float f = this.f$1;
        String str = this.f$2;
        RowScope rowScope = (RowScope) obj;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if ((iIntValue & 6) == 0) {
            iIntValue |= composer.changed(rowScope) ? 4 : 2;
        }
        if (composer.shouldExecute((iIntValue & 19) != 18, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(819428978, iIntValue, -1, "com.android.systemui.screencapture.common.ui.compose.PrimaryButton.<anonymous> (PrimaryButton.kt:69)");
            }
            if (icon != null) {
                composer.startReplaceGroup(-985394283);
                Modifier.Companion companion = Modifier.Companion;
                IconKt.m5562IconFNF3uiM(icon, rowScope.align(SizeKt.m504size3ABfNKs(companion, Dp.m4514constructorimpl(20.0f)), Alignment.Companion.getCenterVertically()), 0L, composer, 0, 4);
                SpacerKt.Spacer(SizeKt.m504size3ABfNKs(companion, f), composer, 0);
            } else {
                composer.startReplaceGroup(-988039792);
            }
            composer.endReplaceGroup();
            Modifier modifierAlign = rowScope.align(Modifier.Companion, Alignment.Companion.getCenterVertically());
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new PrimaryButtonKt$$ExternalSyntheticLambda3();
                composer.updateRememberedValue(objRememberedValue);
            }
            TextKt.m1734TextNvy7gAk(str, SemanticsModifierKt.clearAndSetSemantics(modifierAlign, (Function1) objRememberedValue), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, null, composer, 0, 24576, 245756);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
