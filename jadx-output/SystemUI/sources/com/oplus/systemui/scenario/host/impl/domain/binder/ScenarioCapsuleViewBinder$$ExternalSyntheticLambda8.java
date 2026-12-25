package com.oplus.systemui.scenario.host.impl.domain.binder;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class ScenarioCapsuleViewBinder$$ExternalSyntheticLambda8 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ScenarioCapsuleViewBinder f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        ScenarioCapsuleViewBinder scenarioCapsuleViewBinder = this.f$0;
        Composer composer = (Composer) obj;
        ((Integer) obj2).getClass();
        switch (i) {
            case 0:
                scenarioCapsuleViewBinder.CapsuleContent(composer, RecomposeScopeImplKt.updateChangedFlags(9));
                break;
            case 1:
                scenarioCapsuleViewBinder.PrivacySection(composer, RecomposeScopeImplKt.updateChangedFlags(9));
                break;
            default:
                scenarioCapsuleViewBinder.ScenarioSection(composer, RecomposeScopeImplKt.updateChangedFlags(9));
                break;
        }
        return Unit.INSTANCE;
    }
}
