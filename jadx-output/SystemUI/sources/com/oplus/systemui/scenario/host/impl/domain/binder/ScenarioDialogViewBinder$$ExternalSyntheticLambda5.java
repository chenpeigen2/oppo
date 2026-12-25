package com.oplus.systemui.scenario.host.impl.domain.binder;

import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class ScenarioDialogViewBinder$$ExternalSyntheticLambda5 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ScenarioDialogViewBinder$$ExternalSyntheticLambda5(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return ScenarioDialogViewBinder.pageTransition;
            case 1:
                ((Float) obj).getClass();
                ScenarioDialogViewBinder scenarioDialogViewBinder = ScenarioDialogViewBinder.INSTANCE;
                return Float.valueOf(0.0f);
            default:
                return ScenarioDialogViewBinder.tipTransition;
        }
    }
}
