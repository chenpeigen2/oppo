package com.oplus.systemui.scenario.host.impl.domain.binder;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import com.oplusos.systemui.common.viewdialog.model.DialogPage;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class ScenarioDialogViewBinder$$ExternalSyntheticLambda11 implements Function2 {
    public /* synthetic */ ScenarioDialogViewBinder f$0;
    public /* synthetic */ DialogPage f$1;
    public /* synthetic */ int f$2;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ScenarioDialogViewBinder scenarioDialogViewBinder = this.f$0;
        DialogPage dialogPage = this.f$1;
        int i = this.f$2;
        ((Integer) obj2).getClass();
        scenarioDialogViewBinder.DetailPageLayout(dialogPage, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
