package com.android.compose.dialog;

import androidx.compose.foundation.text.CoreTextFieldKt$$ExternalSyntheticOutline0;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.style.TextAlign;
import com.oplus.transition.OplusAnimationController;
import com.oplus.transition.ShellContinuousTransitionController;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class AlertDialogContentKt$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function2 f$0;

    public /* synthetic */ AlertDialogContentKt$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        Function2 function2 = this.f$0;
        switch (i) {
            case 0:
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(453998044, iIntValue, -1, "com.android.compose.dialog.AlertDialogContent.<anonymous>.<anonymous>.<anonymous> (AlertDialogContent.kt:75)");
                    }
                    if (CoreTextFieldKt$$ExternalSyntheticOutline0.m(function2, composer, 0)) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
            case 1:
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (composer2.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(835048285, iIntValue2, -1, "com.android.compose.dialog.AlertDialogContent.<anonymous>.<anonymous> (AlertDialogContent.kt:84)");
                    }
                    TextStyle headlineSmall = MaterialTheme.INSTANCE.getTypography(composer2, 0).getHeadlineSmall();
                    TextStyle textStyleM4232copyp1EtxEg = headlineSmall.m4232copyp1EtxEg((16645977 & 1) != 0 ? headlineSmall.spanStyle.m4189getColor0d7_KjU() : 0L, (16645977 & 2) != 0 ? headlineSmall.spanStyle.m4190getFontSizeXSAIIZE() : 0L, (16645977 & 4) != 0 ? headlineSmall.spanStyle.getFontWeight() : null, headlineSmall.spanStyle.m4191getFontStyle4Lr2A7w(), headlineSmall.spanStyle.m4192getFontSynthesisZQGJjVo(), (16645977 & 32) != 0 ? headlineSmall.spanStyle.getFontFamily() : null, headlineSmall.spanStyle.getFontFeatureSettings(), (16645977 & 128) != 0 ? headlineSmall.spanStyle.m4193getLetterSpacingXSAIIZE() : 0L, headlineSmall.spanStyle.m4188getBaselineShift5SSeXJ0(), headlineSmall.spanStyle.getTextGeometricTransform(), headlineSmall.spanStyle.getLocaleList(), headlineSmall.spanStyle.m4187getBackground0d7_KjU(), headlineSmall.spanStyle.getTextDecoration(), headlineSmall.spanStyle.getShadow(), headlineSmall.spanStyle.getDrawStyle(), (16645977 & 32768) != 0 ? headlineSmall.paragraphStyle.m4161getTextAligne0LSkKk() : TextAlign.Companion.m4452getCentere0LSkKk(), (16645977 & OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS) != 0 ? headlineSmall.paragraphStyle.m4163getTextDirections_7Xco() : 0, (16645977 & 131072) != 0 ? headlineSmall.paragraphStyle.m4159getLineHeightXSAIIZE() : 0L, headlineSmall.paragraphStyle.getTextIndent(), (16645977 & OplusAnimationController.FLAG_ROOT_LEASH_PARENT_HAS_SCALE) != 0 ? headlineSmall.platformStyle : null, (16645977 & ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE) != 0 ? headlineSmall.paragraphStyle.getLineHeightStyle() : null, (16645977 & 2097152) != 0 ? headlineSmall.paragraphStyle.m4158getLineBreakrAG3T2k() : 0, (16645977 & 4194304) != 0 ? headlineSmall.paragraphStyle.m4156getHyphensvmbZdU8() : 0, headlineSmall.paragraphStyle.getTextMotion());
                    AlertDialogContentKt$$ExternalSyntheticLambda0 alertDialogContentKt$$ExternalSyntheticLambda0 = new AlertDialogContentKt$$ExternalSyntheticLambda0(3);
                    alertDialogContentKt$$ExternalSyntheticLambda0.f$0 = function2;
                    VarHandle.storeStoreFence();
                    TextKt.ProvideTextStyle(textStyleM4232copyp1EtxEg, ComposableLambdaKt.rememberComposableLambda(-198318324, true, alertDialogContentKt$$ExternalSyntheticLambda0, composer2, 54), composer2, 48);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer2.skipToGroupEnd();
                }
                break;
            case 2:
                Composer composer3 = (Composer) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (composer3.shouldExecute((iIntValue3 & 3) != 2, iIntValue3 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(963598231, iIntValue3, -1, "com.android.compose.dialog.AlertDialogContent.<anonymous>.<anonymous>.<anonymous> (AlertDialogContent.kt:96)");
                    }
                    TextStyle bodyMedium = MaterialTheme.INSTANCE.getTypography(composer3, 0).getBodyMedium();
                    TextStyle textStyleM4232copyp1EtxEg2 = bodyMedium.m4232copyp1EtxEg((16645977 & 1) != 0 ? bodyMedium.spanStyle.m4189getColor0d7_KjU() : 0L, (16645977 & 2) != 0 ? bodyMedium.spanStyle.m4190getFontSizeXSAIIZE() : 0L, (16645977 & 4) != 0 ? bodyMedium.spanStyle.getFontWeight() : null, bodyMedium.spanStyle.m4191getFontStyle4Lr2A7w(), bodyMedium.spanStyle.m4192getFontSynthesisZQGJjVo(), (16645977 & 32) != 0 ? bodyMedium.spanStyle.getFontFamily() : null, bodyMedium.spanStyle.getFontFeatureSettings(), (16645977 & 128) != 0 ? bodyMedium.spanStyle.m4193getLetterSpacingXSAIIZE() : 0L, bodyMedium.spanStyle.m4188getBaselineShift5SSeXJ0(), bodyMedium.spanStyle.getTextGeometricTransform(), bodyMedium.spanStyle.getLocaleList(), bodyMedium.spanStyle.m4187getBackground0d7_KjU(), bodyMedium.spanStyle.getTextDecoration(), bodyMedium.spanStyle.getShadow(), bodyMedium.spanStyle.getDrawStyle(), (16645977 & 32768) != 0 ? bodyMedium.paragraphStyle.m4161getTextAligne0LSkKk() : TextAlign.Companion.m4452getCentere0LSkKk(), (16645977 & OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS) != 0 ? bodyMedium.paragraphStyle.m4163getTextDirections_7Xco() : 0, (16645977 & 131072) != 0 ? bodyMedium.paragraphStyle.m4159getLineHeightXSAIIZE() : 0L, bodyMedium.paragraphStyle.getTextIndent(), (16645977 & OplusAnimationController.FLAG_ROOT_LEASH_PARENT_HAS_SCALE) != 0 ? bodyMedium.platformStyle : null, (16645977 & ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE) != 0 ? bodyMedium.paragraphStyle.getLineHeightStyle() : null, (16645977 & 2097152) != 0 ? bodyMedium.paragraphStyle.m4158getLineBreakrAG3T2k() : 0, (16645977 & 4194304) != 0 ? bodyMedium.paragraphStyle.m4156getHyphensvmbZdU8() : 0, bodyMedium.paragraphStyle.getTextMotion());
                    AlertDialogContentKt$$ExternalSyntheticLambda0 alertDialogContentKt$$ExternalSyntheticLambda02 = new AlertDialogContentKt$$ExternalSyntheticLambda0(4);
                    alertDialogContentKt$$ExternalSyntheticLambda02.f$0 = function2;
                    VarHandle.storeStoreFence();
                    TextKt.ProvideTextStyle(textStyleM4232copyp1EtxEg2, ComposableLambdaKt.rememberComposableLambda(1697534214, true, alertDialogContentKt$$ExternalSyntheticLambda02, composer3, 54), composer3, 48);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer3.skipToGroupEnd();
                }
                break;
            case 3:
                Composer composer4 = (Composer) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                if (composer4.shouldExecute((iIntValue4 & 3) != 2, iIntValue4 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-198318324, iIntValue4, -1, "com.android.compose.dialog.AlertDialogContent.<anonymous>.<anonymous>.<anonymous> (AlertDialogContent.kt:87)");
                    }
                    if (CoreTextFieldKt$$ExternalSyntheticOutline0.m(function2, composer4, 0)) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer4.skipToGroupEnd();
                }
                break;
            default:
                Composer composer5 = (Composer) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                if (composer5.shouldExecute((iIntValue5 & 3) != 2, iIntValue5 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1697534214, iIntValue5, -1, "com.android.compose.dialog.AlertDialogContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AlertDialogContent.kt:99)");
                    }
                    if (CoreTextFieldKt$$ExternalSyntheticOutline0.m(function2, composer5, 0)) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer5.skipToGroupEnd();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
