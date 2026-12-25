package com.android.systemui.statusbar.quickactions.av.ui.compose;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.Typography;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import com.android.systemui.R;
import com.oplus.transition.OplusAnimationController;
import com.oplus.transition.ShellContinuousTransitionController;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class SensorActivityDrillInKt$$ExternalSyntheticLambda4 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ ColorScheme f$1;

    public /* synthetic */ SensorActivityDrillInKt$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                Typography typography = (Typography) this.f$0;
                ColorScheme colorScheme = this.f$1;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1560984944, iIntValue, -1, "com.android.systemui.statusbar.quickactions.av.ui.compose.SensorActivityDrillIn.<anonymous>.<anonymous>.<anonymous> (SensorActivityDrillIn.kt:103)");
                    }
                    String strStringResource = StringResources_androidKt.stringResource(R.string.sensor_activity_see_all_access_button, composer, 0);
                    int iM4452getCentere0LSkKk = TextAlign.Companion.m4452getCentere0LSkKk();
                    TextStyle labelMedium = typography.getLabelMedium();
                    TextKt.m1734TextNvy7gAk(strStringResource, SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, null), colorScheme.m1172getOnSurface0d7_KjU(), null, 0L, null, null, null, 0L, null, TextAlign.m4450boximpl(iM4452getCentere0LSkKk), 0L, 0, false, 0, 0, null, labelMedium.m4232copyp1EtxEg((16645977 & 1) != 0 ? labelMedium.spanStyle.m4189getColor0d7_KjU() : 0L, (16645977 & 2) != 0 ? labelMedium.spanStyle.m4190getFontSizeXSAIIZE() : 0L, (16645977 & 4) != 0 ? labelMedium.spanStyle.getFontWeight() : FontWeight.Companion.getExtraBold(), labelMedium.spanStyle.m4191getFontStyle4Lr2A7w(), labelMedium.spanStyle.m4192getFontSynthesisZQGJjVo(), (16645977 & 32) != 0 ? labelMedium.spanStyle.getFontFamily() : null, labelMedium.spanStyle.getFontFeatureSettings(), (16645977 & 128) != 0 ? labelMedium.spanStyle.m4193getLetterSpacingXSAIIZE() : 0L, labelMedium.spanStyle.m4188getBaselineShift5SSeXJ0(), labelMedium.spanStyle.getTextGeometricTransform(), labelMedium.spanStyle.getLocaleList(), labelMedium.spanStyle.m4187getBackground0d7_KjU(), labelMedium.spanStyle.getTextDecoration(), labelMedium.spanStyle.getShadow(), labelMedium.spanStyle.getDrawStyle(), (16645977 & 32768) != 0 ? labelMedium.paragraphStyle.m4161getTextAligne0LSkKk() : 0, (16645977 & OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS) != 0 ? labelMedium.paragraphStyle.m4163getTextDirections_7Xco() : 0, (16645977 & 131072) != 0 ? labelMedium.paragraphStyle.m4159getLineHeightXSAIIZE() : 0L, labelMedium.paragraphStyle.getTextIndent(), (16645977 & OplusAnimationController.FLAG_ROOT_LEASH_PARENT_HAS_SCALE) != 0 ? labelMedium.platformStyle : null, (16645977 & ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE) != 0 ? labelMedium.paragraphStyle.getLineHeightStyle() : null, (16645977 & 2097152) != 0 ? labelMedium.paragraphStyle.m4158getLineBreakrAG3T2k() : 0, (16645977 & 4194304) != 0 ? labelMedium.paragraphStyle.m4156getHyphensvmbZdU8() : 0, labelMedium.paragraphStyle.getTextMotion()), composer, 48, 0, 130040);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
            default:
                ColorScheme colorScheme2 = this.f$1;
                String str = (String) this.f$0;
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (composer2.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-858504962, iIntValue2, -1, "com.android.systemui.statusbar.quickactions.av.ui.compose.AppDetailItem.<anonymous> (SensorActivityDrillIn.kt:164)");
                    }
                    TextKt.m1734TextNvy7gAk(str, null, colorScheme2.m1172getOnSurface0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, 0).getTitleSmallEmphasized(), composer2, 0, 0, 131066);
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
