package com.oplus.systemui.scenario.host.impl.domain.binder;

import androidx.compose.foundation.text.CoreTextFieldKt$$ExternalSyntheticOutline0;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class ScenarioCapsuleViewBinder$$ExternalSyntheticLambda11 implements Function3 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function2 f$0;

    public /* synthetic */ ScenarioCapsuleViewBinder$$ExternalSyntheticLambda11(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i = this.$r8$classId;
        Function2 function2 = this.f$0;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        switch (i) {
            case 0:
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1457150375, iIntValue, -1, "com.oplus.systemui.scenario.host.impl.domain.binder.ScenarioCapsuleViewBinder.CapsuleAnimatedVisibility.<anonymous> (ScenarioCapsuleViewBinder.kt:536)");
                }
                if (CoreTextFieldKt$$ExternalSyntheticOutline0.m(function2, composer, 0)) {
                    ComposerKt.traceEventEnd();
                }
                break;
            default:
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1272470497, iIntValue, -1, "com.oplus.systemui.scenario.host.impl.domain.binder.ScenarioCapsuleViewBinder.ImageAnimatedVisibility.<anonymous> (ScenarioCapsuleViewBinder.kt:602)");
                }
                if (CoreTextFieldKt$$ExternalSyntheticOutline0.m(function2, composer, 0)) {
                    ComposerKt.traceEventEnd();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
