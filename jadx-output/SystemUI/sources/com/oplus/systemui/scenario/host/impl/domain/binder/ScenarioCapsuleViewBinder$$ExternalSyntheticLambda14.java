package com.oplus.systemui.scenario.host.impl.domain.binder;

import android.os.Trace;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class ScenarioCapsuleViewBinder$$ExternalSyntheticLambda14 implements Function4 {
    public /* synthetic */ Function3 f$0;

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        Function3 function3 = this.f$0;
        String str = (String) obj2;
        Composer composer = (Composer) obj3;
        int iIntValue = ((Integer) obj4).intValue();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1022976601, iIntValue, -1, "com.oplus.systemui.scenario.host.impl.domain.binder.ScenarioCapsuleViewBinder.CapsuleAnimatedContent.<anonymous> (ScenarioCapsuleViewBinder.kt:577)");
        }
        Trace.traceBegin(8L, "ScenarioCapsuleState:" + str);
        try {
            function3.invoke(str, composer, Integer.valueOf((iIntValue >> 3) & 14));
            Trace.traceEnd(8L);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            return Unit.INSTANCE;
        } catch (Throwable th) {
            Trace.traceEnd(8L);
            throw th;
        }
    }
}
