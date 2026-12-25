package com.oplus.systemui.scenario.host.impl.domain.binder;

import android.view.View;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class ScenarioDialogViewBinder$$ExternalSyntheticLambda2 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ View f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ ScenarioDialogViewBinder$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                View view = this.f$0;
                View view2 = (View) this.f$1;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1248263468, iIntValue, -1, "com.oplus.systemui.scenario.host.impl.domain.binder.ScenarioDialogViewBinder.bind.<anonymous>.<anonymous>.<anonymous> (ScenarioDialogViewBinder.kt:234)");
                    }
                    ScenarioDialogViewBinder.INSTANCE.DialogContent(view, view2, composer, 512);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                ((ScenarioDialogViewBinder) this.f$1).HomeScenarioContent(this.f$0, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(65));
                break;
        }
        return Unit.INSTANCE;
    }
}
