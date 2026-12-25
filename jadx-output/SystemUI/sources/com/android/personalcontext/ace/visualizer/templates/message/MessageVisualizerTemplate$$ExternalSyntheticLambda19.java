package com.android.personalcontext.ace.visualizer.templates.message;

import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MessageVisualizerTemplate$$ExternalSyntheticLambda19 implements Function3 {
    public /* synthetic */ MessageVisualizerTemplate f$0;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        MessageVisualizerTemplate messageVisualizerTemplate = this.f$0;
        MessageChip messageChip = (MessageChip) obj;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if ((iIntValue & 6) == 0) {
            iIntValue |= (iIntValue & 8) == 0 ? composer.changed(messageChip) : composer.changedInstance(messageChip) ? 4 : 2;
        }
        if (composer.shouldExecute((iIntValue & 19) != 18, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1865360944, iIntValue, -1, "com.android.personalcontext.ace.visualizer.templates.message.MessageVisualizerTemplate.MergedChipsRow.<anonymous>.<anonymous> (MessageVisualizerTemplate.kt:130)");
            }
            if (messageChip instanceof SuggestionChip) {
                composer.startReplaceGroup(1610508082);
                messageVisualizerTemplate.MessageSuggestionChip$frameworks__libs__systemui__ace__src__com__android__personalcontext__ace__visualizer__android_common__personalcontext_ace_visualizer((SuggestionChip) messageChip, composer, 0);
                composer.endReplaceGroup();
            } else if (messageChip instanceof RemoteActionChip) {
                composer.startReplaceGroup(1610510708);
                messageVisualizerTemplate.MessageRemoteActionChip((RemoteActionChip) messageChip, composer, 0);
                composer.endReplaceGroup();
            } else {
                if (!(messageChip instanceof ClientActionChip)) {
                    throw TextFieldImplKt$$ExternalSyntheticOutline0.m(composer, 1610506226);
                }
                composer.startReplaceGroup(1610513396);
                messageVisualizerTemplate.MessageClientActionChip((ClientActionChip) messageChip, composer, 0);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
