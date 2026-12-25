package com.android.personalcontext.ace.visualizer.templates.call;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.vector.ImageVector;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class CallFeedbackKt$$ExternalSyntheticLambda6 implements Function2 {
    public /* synthetic */ ImageVector f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ImageVector imageVector = this.f$0;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(293481310, iIntValue, -1, "com.android.personalcontext.ace.visualizer.templates.call.FeedbackButton.<anonymous> (CallFeedback.kt:138)");
            }
            IconKt.m1372Iconww6aTOc(imageVector, (String) null, SizeKt.m504size3ABfNKs(Modifier.Companion, CallWidgetConstants.INSTANCE.m5305getIconSizeLargeD9Ej5fM()), MaterialTheme.INSTANCE.getColorScheme(composer, 0).m1172getOnSurface0d7_KjU(), composer, 432, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
