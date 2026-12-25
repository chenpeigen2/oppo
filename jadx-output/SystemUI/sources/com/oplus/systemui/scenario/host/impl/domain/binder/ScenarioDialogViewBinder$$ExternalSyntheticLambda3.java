package com.oplus.systemui.scenario.host.impl.domain.binder;

import androidx.compose.foundation.text.CoreTextFieldKt$$ExternalSyntheticOutline0;
import androidx.compose.material3.MaterialThemeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class ScenarioDialogViewBinder$$ExternalSyntheticLambda3 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function2 f$0;

    public /* synthetic */ ScenarioDialogViewBinder$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        char c = 1;
        Function2 function2 = this.f$0;
        switch (i) {
            case 0:
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(634181216, iIntValue, -1, "com.oplus.systemui.scenario.host.impl.domain.binder.ScenarioDialogViewBinder.DialogTheme.<anonymous> (ScenarioDialogViewBinder.kt:261)");
                    }
                    ScenarioDialogViewBinder$$ExternalSyntheticLambda3 scenarioDialogViewBinder$$ExternalSyntheticLambda3 = new ScenarioDialogViewBinder$$ExternalSyntheticLambda3(c == true ? 1 : 0);
                    scenarioDialogViewBinder$$ExternalSyntheticLambda3.f$0 = function2;
                    VarHandle.storeStoreFence();
                    MaterialThemeKt.MaterialTheme(null, null, null, ComposableLambdaKt.rememberComposableLambda(-2138173940, true, scenarioDialogViewBinder$$ExternalSyntheticLambda3, composer, 54), composer, 3072, 7);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
            default:
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (composer2.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-2138173940, iIntValue2, -1, "com.oplus.systemui.scenario.host.impl.domain.binder.ScenarioDialogViewBinder.DialogTheme.<anonymous>.<anonymous> (ScenarioDialogViewBinder.kt:261)");
                    }
                    if (CoreTextFieldKt$$ExternalSyntheticOutline0.m(function2, composer2, 0)) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer2.skipToGroupEnd();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
