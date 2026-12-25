package com.android.systemui.notifications.intelligence.rules.ui.composable;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class FreeformTextRuleCreationScreenKt$$ExternalSyntheticLambda5 implements Function3 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ TextStyle f$0;

    public /* synthetic */ FreeformTextRuleCreationScreenKt$$ExternalSyntheticLambda5(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i = this.$r8$classId;
        TextStyle textStyle = this.f$0;
        switch (i) {
            case 0:
                Composer composer = (Composer) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                if (composer.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(54654237, iIntValue, -1, "com.android.systemui.notifications.intelligence.rules.ui.composable.NextButton.<anonymous> (FreeformTextRuleCreationScreen.kt:160)");
                    }
                    MaterialTheme materialTheme = MaterialTheme.INSTANCE;
                    ProgressIndicatorKt.m1535CircularProgressIndicator4lLiAd8(SizeKt.m504size3ABfNKs(PaddingKt.m468paddingqDBjuR0$default(Modifier.Companion, 0.0f, 0.0f, Dp.m4514constructorimpl(8.0f), 0.0f, 11, null), Dp.m4514constructorimpl(24.0f)), materialTheme.getColorScheme(composer, 0).m1158getInverseOnSurface0d7_KjU(), 0.0f, 0L, 0, 0.0f, composer, 6, 60);
                    TextKt.m1734TextNvy7gAk(StringResources_androidKt.stringResource(R.string.notification_rules_generating, composer, 0), null, materialTheme.getColorScheme(composer, 0).m1158getInverseOnSurface0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyle, composer, 0, 0, 131066);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
            default:
                Composer composer2 = (Composer) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                if (composer2.shouldExecute((iIntValue2 & 17) != 16, iIntValue2 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1844328346, iIntValue2, -1, "com.android.systemui.notifications.intelligence.rules.ui.composable.NextButton.<anonymous> (FreeformTextRuleCreationScreen.kt:172)");
                    }
                    TextKt.m1734TextNvy7gAk(StringResources_androidKt.stringResource(R.string.notification_rules_next, composer2, 0), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyle, composer2, 0, 0, 131070);
                    if (ComposerKt.isTraceInProgress()) {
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
