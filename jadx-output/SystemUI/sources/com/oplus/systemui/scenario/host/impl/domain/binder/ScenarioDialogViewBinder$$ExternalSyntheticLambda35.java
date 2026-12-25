package com.oplus.systemui.scenario.host.impl.domain.binder;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class ScenarioDialogViewBinder$$ExternalSyntheticLambda35 implements Function2 {
    public /* synthetic */ ScenarioDialogViewBinder f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ Integer f$2;
    public /* synthetic */ String f$3;
    public /* synthetic */ Modifier f$4;
    public /* synthetic */ int f$5;
    public /* synthetic */ int f$6;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ScenarioDialogViewBinder scenarioDialogViewBinder = this.f$0;
        String str = this.f$1;
        Integer num = this.f$2;
        String str2 = this.f$3;
        Modifier modifier = this.f$4;
        int i = this.f$5;
        int i2 = this.f$6;
        ((Integer) obj2).getClass();
        scenarioDialogViewBinder.DialogHeader(str, num, str2, modifier, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
