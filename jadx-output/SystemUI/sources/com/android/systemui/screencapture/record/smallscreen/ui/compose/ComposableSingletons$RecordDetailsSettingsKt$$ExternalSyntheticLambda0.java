package com.android.systemui.screencapture.record.smallscreen.ui.compose;

import androidx.compose.animation.AnimationModifierKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.res.StringResources_androidKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ComposableSingletons$RecordDetailsSettingsKt$$ExternalSyntheticLambda0 implements Function3 {
    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Integer) obj).intValue();
        Composer composer = (Composer) obj2;
        int iIntValue2 = ((Integer) obj3).intValue();
        if ((iIntValue2 & 6) == 0) {
            iIntValue2 |= composer.changed(iIntValue) ? 4 : 2;
        }
        if (composer.shouldExecute((iIntValue2 & 19) != 18, iIntValue2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1879970693, iIntValue2, -1, "com.android.systemui.screencapture.record.smallscreen.ui.compose.ComposableSingletons$RecordDetailsSettingsKt.lambda$-1879970693.<anonymous> (RecordDetailsSettings.kt:174)");
            }
            String strStringResource = StringResources_androidKt.stringResource(iIntValue, composer, iIntValue2 & 14);
            MaterialTheme materialTheme = MaterialTheme.INSTANCE;
            TextKt.m1734TextNvy7gAk(strStringResource, AnimationModifierKt.animateContentSize$default(Modifier.Companion, materialTheme.getMotionScheme(composer, 0).fastSpatialSpec(), 2), materialTheme.getColorScheme(composer, 0).m1172getOnSurface0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, materialTheme.getTypography(composer, 0).getBodySmall(), composer, 0, 0, 131064);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
