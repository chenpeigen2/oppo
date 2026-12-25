package com.android.personalcontext.ace.visualizer.templates.call;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class CallVisualizerTemplate$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ CallVisualizerWidget f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        CallVisualizerWidget callVisualizerWidget = this.f$0;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1804086661, iIntValue, -1, "com.android.personalcontext.ace.visualizer.templates.call.CallVisualizerTemplate.handleInsight.<anonymous> (CallVisualizerTemplate.kt:54)");
            }
            CallVisualizerTemplateKt.CallTemplate(callVisualizerWidget, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
