package com.android.personalcontext.ace.visualizer.templates.call;

import androidx.compose.foundation.text.CoreTextFieldKt$$ExternalSyntheticOutline0;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class CallVisualizerTemplateKt$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ CallVisualizerTemplateKt$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        Object obj3 = this.f$0;
        switch (i) {
            case 0:
                CallVisualizerWidget callVisualizerWidget = (CallVisualizerWidget) obj3;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(2143270389, iIntValue, -1, "com.android.personalcontext.ace.visualizer.templates.call.CallTemplate.<anonymous> (CallVisualizerTemplate.kt:64)");
                    }
                    CallWidgetContainerKt.CallWidgetContainer(callVisualizerWidget, composer, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                CallVisualizerTemplateKt.CallTemplate((CallVisualizerWidget) obj3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(1));
                break;
            default:
                Function2 function2 = (Function2) obj3;
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (composer2.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(773172449, iIntValue2, -1, "com.android.personalcontext.ace.visualizer.templates.call.CallTheme.<anonymous> (CallVisualizerTemplate.kt:84)");
                    }
                    if (CoreTextFieldKt$$ExternalSyntheticOutline0.m(function2, composer2, 0)) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer2.skipToGroupEnd();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
