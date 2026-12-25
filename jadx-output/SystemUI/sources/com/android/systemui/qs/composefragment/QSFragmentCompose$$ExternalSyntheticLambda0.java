package com.android.systemui.qs.composefragment;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.compose.modifiers.SysuiTestTagKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class QSFragmentCompose$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ QSFragmentCompose f$0;

    public /* synthetic */ QSFragmentCompose$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        QSFragmentCompose qSFragmentCompose = this.f$0;
        switch (i) {
            case 0:
                break;
            case 1:
                ((Integer) obj2).getClass();
                int i2 = QSFragmentCompose.$r8$clinit;
                qSFragmentCompose.CollapsableQuickSettingsSTL((Composer) obj, RecomposeScopeImplKt.updateChangedFlags(1));
                break;
            default:
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1758843793, iIntValue, -1, "com.android.systemui.qs.composefragment.QSFragmentCompose.onCreateView.<anonymous>.<anonymous>.<anonymous>.<anonymous> (QSFragmentCompose.kt:231)");
                    }
                    Modifier modifierSysUiResTagContainer = SysuiTestTagKt.sysUiResTagContainer(Modifier.Companion);
                    int i3 = QSFragmentCompose.$r8$clinit;
                    qSFragmentCompose.Content(modifierSysUiResTagContainer, composer, 6);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
