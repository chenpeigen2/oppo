package com.oplus.systemui.scenario.host.impl.domain.binder;

import android.view.View;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class ScenarioDialogViewBinder$$ExternalSyntheticLambda25 implements Function2 {
    public /* synthetic */ ScenarioDialogViewBinder f$0;
    public /* synthetic */ View f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ int f$3;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ScenarioDialogViewBinder scenarioDialogViewBinder = this.f$0;
        View view = this.f$1;
        boolean z = this.f$2;
        int i = this.f$3;
        ((Integer) obj2).getClass();
        scenarioDialogViewBinder.HomePrivacyContent(view, z, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
