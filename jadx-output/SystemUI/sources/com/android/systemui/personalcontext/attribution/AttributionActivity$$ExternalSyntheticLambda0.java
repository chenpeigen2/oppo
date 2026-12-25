package com.android.systemui.personalcontext.attribution;

import android.service.personalcontext.insight.interaction.AttributionDetails;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.android.systemui.personalcontext.attribution.AttributionActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class AttributionActivity$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ AttributionDetails f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        AttributionDetails attributionDetails = this.f$0;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        AttributionActivity.Companion companion = AttributionActivity.Companion;
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-857040206, iIntValue, -1, "com.android.systemui.personalcontext.attribution.AttributionActivity.onCreate.<anonymous>.<anonymous> (AttributionActivity.kt:45)");
            }
            attributionDetails.getClass();
            AttributionDialogComposableKt.AttributionDialogComposable(attributionDetails, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
