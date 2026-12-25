package com.oplus.systemui.scenario.host.impl.domain.binder;

import android.view.View;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class ScenarioDialogViewBinder$$ExternalSyntheticLambda14 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ScenarioDialogViewBinder f$0;
    public /* synthetic */ View f$1;
    public /* synthetic */ View f$2;
    public /* synthetic */ float f$3;

    public /* synthetic */ ScenarioDialogViewBinder$$ExternalSyntheticLambda14(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                ((Integer) obj2).getClass();
                this.f$0.m10457HomePageLayoutTDGSqEk(this.f$1, this.f$2, this.f$3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(4097));
                break;
            default:
                ((Integer) obj2).getClass();
                this.f$0.m10458HomeScrollContentViewTDGSqEk(this.f$1, this.f$2, this.f$3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(4097));
                break;
        }
        return Unit.INSTANCE;
    }
}
