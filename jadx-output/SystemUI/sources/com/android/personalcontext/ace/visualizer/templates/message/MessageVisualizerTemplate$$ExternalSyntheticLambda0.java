package com.android.personalcontext.ace.visualizer.templates.message;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MessageVisualizerTemplate$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MessageVisualizerTemplate f$0;
    public /* synthetic */ Object f$1;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                MessageVisualizerTemplate messageVisualizerTemplate = this.f$0;
                MessageTemplateData messageTemplateData = (MessageTemplateData) this.f$1;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1712776300, iIntValue, -1, "com.android.personalcontext.ace.visualizer.templates.message.MessageVisualizerTemplate.handleInsight.<anonymous> (MessageVisualizerTemplate.kt:92)");
                    }
                    messageVisualizerTemplate.MessageTemplate(messageTemplateData, composer, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
            case 1:
                MessageVisualizerTemplate messageVisualizerTemplate2 = this.f$0;
                MessageTemplateData messageTemplateData2 = (MessageTemplateData) this.f$1;
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (composer2.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-78646123, iIntValue2, -1, "com.android.personalcontext.ace.visualizer.templates.message.MessageVisualizerTemplate.MessageTemplate.<anonymous> (MessageVisualizerTemplate.kt:99)");
                    }
                    messageVisualizerTemplate2.MergedChipsRow(messageTemplateData2, composer2, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer2.skipToGroupEnd();
                }
                break;
            case 2:
                ((Integer) obj2).getClass();
                this.f$0.MessageTemplate((MessageTemplateData) this.f$1, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                this.f$0.MergedChipsRow((MessageTemplateData) this.f$1, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(1));
                break;
            default:
                ((Integer) obj2).getClass();
                this.f$0.MainTheme((Function2) this.f$1, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(7));
                break;
        }
        return Unit.INSTANCE;
    }
}
