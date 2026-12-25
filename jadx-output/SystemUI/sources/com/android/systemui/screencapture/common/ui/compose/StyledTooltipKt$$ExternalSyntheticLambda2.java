package com.android.systemui.screencapture.common.ui.compose;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.unit.Dp;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class StyledTooltipKt$$ExternalSyntheticLambda2 implements Function2 {
    public /* synthetic */ String f$0;
    public /* synthetic */ long f$1;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String str = this.f$0;
        long j = this.f$1;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1544753656, iIntValue, -1, "com.android.systemui.screencapture.common.ui.compose.StyledTooltip.<anonymous>.<anonymous> (StyledTooltip.kt:51)");
            }
            TextKt.m1734TextNvy7gAk(str, PaddingKt.m465paddingVpY3zN4(Modifier.Companion, Dp.m4514constructorimpl(8.0f), Dp.m4514constructorimpl(8.0f)), j, null, 0L, null, null, null, 0L, null, TextAlign.m4450boximpl(TextAlign.Companion.m4452getCentere0LSkKk()), 0L, 0, false, 1, 0, null, MaterialTheme.INSTANCE.getTypography(composer, 0).getLabelLarge(), composer, 48, 27648, 105464);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
