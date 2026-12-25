package com.android.systemui.screencapture.record.smallscreen.ui.compose;

import androidx.compose.foundation.BasicMarqueeKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PostRecordSnackbarKt$$ExternalSyntheticLambda1 implements Function3 {
    public /* synthetic */ SnackbarVisualsWithIcon f$0;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        SnackbarVisualsWithIcon snackbarVisualsWithIcon = this.f$0;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if (composer.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-99702236, iIntValue, -1, "com.android.systemui.screencapture.record.smallscreen.ui.compose.PostRecordSnackbar.<anonymous>.<anonymous> (PostRecordSnackbar.kt:99)");
            }
            String actionLabel = snackbarVisualsWithIcon.getActionLabel();
            MaterialTheme materialTheme = MaterialTheme.INSTANCE;
            TextKt.m1734TextNvy7gAk(actionLabel, BasicMarqueeKt.m144basicMarquee1Mj1MLw$default(Modifier.Companion, 0, 0, 63), materialTheme.getColorScheme(composer, 0).m1158getInverseOnSurface0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, materialTheme.getTypography(composer, 0).getLabelLarge(), composer, 48, 0, 131064);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
