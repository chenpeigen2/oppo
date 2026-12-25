package com.oplus.systemui.scenario.host.impl.domain.binder;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class ScenarioDialogViewBinder$$ExternalSyntheticLambda23 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ScenarioDialogViewBinder f$0;
    public /* synthetic */ int f$1;

    public /* synthetic */ ScenarioDialogViewBinder$$ExternalSyntheticLambda23(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                ScenarioDialogViewBinder scenarioDialogViewBinder = this.f$0;
                int i = this.f$1;
                ((Integer) obj2).getClass();
                scenarioDialogViewBinder.HomePrivacyHeader((Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                this.f$0.HomePrivacyCategory(this.f$1, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(65));
                break;
            default:
                ScenarioDialogViewBinder scenarioDialogViewBinder2 = this.f$0;
                int i2 = this.f$1;
                ((Integer) obj2).getClass();
                scenarioDialogViewBinder2.HomeScenarioHeader((Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
                break;
        }
        return Unit.INSTANCE;
    }
}
