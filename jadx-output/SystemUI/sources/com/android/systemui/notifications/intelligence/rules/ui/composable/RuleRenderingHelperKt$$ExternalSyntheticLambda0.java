package com.android.systemui.notifications.intelligence.rules.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.android.systemui.notifications.intelligence.rules.shared.model.AppModel;
import com.android.systemui.notifications.intelligence.rules.shared.model.PersonModel;
import com.android.systemui.notifications.intelligence.rules.ui.viewmodel.TextChunk;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class RuleRenderingHelperKt$$ExternalSyntheticLambda0 implements Function3 {
    public /* synthetic */ TextChunk.Icon f$0;
    public /* synthetic */ Function3 f$1;
    public /* synthetic */ Function3 f$2;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        TextChunk.Icon icon = this.f$0;
        Function3 function3 = this.f$1;
        Function3 function32 = this.f$2;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if (composer.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1049069947, iIntValue, -1, "com.android.systemui.notifications.intelligence.rules.ui.composable.buildInlineContentMap.<anonymous>.<anonymous> (RuleRenderingHelper.kt:60)");
            }
            Object model = icon.getModel();
            if (model instanceof AppModel) {
                composer.startReplaceGroup(-1161092599);
                function3.invoke(model, composer, 0);
                composer.endReplaceGroup();
            } else {
                if (!(model instanceof PersonModel)) {
                    composer.startReplaceGroup(-1634030798);
                    composer.endReplaceGroup();
                    Path$$ExternalSyntheticBUOutline0.m$1("Unsupported model type for inline icon");
                    return null;
                }
                composer.startReplaceGroup(-1161090900);
                function32.invoke(model, composer, 0);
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
