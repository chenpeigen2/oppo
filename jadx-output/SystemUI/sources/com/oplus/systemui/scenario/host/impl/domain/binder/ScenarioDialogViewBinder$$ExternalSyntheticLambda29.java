package com.oplus.systemui.scenario.host.impl.domain.binder;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class ScenarioDialogViewBinder$$ExternalSyntheticLambda29 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ScenarioDialogViewBinder f$0;

    public /* synthetic */ ScenarioDialogViewBinder$$ExternalSyntheticLambda29(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        ScenarioDialogViewBinder scenarioDialogViewBinder = this.f$0;
        Composer composer = (Composer) obj;
        ((Integer) obj2).getClass();
        switch (i) {
            case 0:
                scenarioDialogViewBinder.HomeScenarioDivider(composer, RecomposeScopeImplKt.updateChangedFlags(9));
                break;
            case 1:
                scenarioDialogViewBinder.HomeScenarioContentAnimator(composer, RecomposeScopeImplKt.updateChangedFlags(9));
                break;
            case 2:
                scenarioDialogViewBinder.HomeScenarioContentAnimator(composer, RecomposeScopeImplKt.updateChangedFlags(9));
                break;
            case 3:
                scenarioDialogViewBinder.SecurityDetailLayout(composer, RecomposeScopeImplKt.updateChangedFlags(9));
                break;
            default:
                scenarioDialogViewBinder.SecurityDetailLayout(composer, RecomposeScopeImplKt.updateChangedFlags(9));
                break;
        }
        return Unit.INSTANCE;
    }
}
