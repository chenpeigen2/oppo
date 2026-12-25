package com.android.systemui.statusbar.quickactions.av.ui.compose;

import android.graphics.drawable.Drawable;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ListItemColors;
import androidx.compose.material3.ListItemDefaults;
import androidx.compose.material3.ListItemKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.statusbar.quickactions.av.ui.viewmodel.SensorActivityViewModel;
import com.heytap.accessory.constant.FastPairConstants;
import com.oplus.transition.OplusAnimationController;
import com.oplus.transition.ShellContinuousTransitionController;
import java.lang.invoke.VarHandle;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class SensorActivityDrillInKt {
    public static final void AppDetailItem(SensorActivityViewModel sensorActivityViewModel, Drawable drawable, String str, String str2, List list, boolean z, boolean z2, Composer composer, int i) {
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-2147250404);
        int i2 = i | (composerStartRestartGroup.changedInstance(sensorActivityViewModel) ? 4 : 2) | (composerStartRestartGroup.changedInstance(drawable) ? 32 : 16) | (composerStartRestartGroup.changed(str) ? 256 : 128) | (composerStartRestartGroup.changed(str2) ? 2048 : 1024) | (composerStartRestartGroup.changedInstance(list) ? FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR : 8192) | (composerStartRestartGroup.changed(z) ? 131072 : OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS) | (composerStartRestartGroup.changed(z2) ? ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE : OplusAnimationController.FLAG_ROOT_LEASH_PARENT_HAS_SCALE);
        int i3 = 1;
        if (composerStartRestartGroup.shouldExecute((599187 & i2) != 599186, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2147250404, i2, -1, "com.android.systemui.statusbar.quickactions.av.ui.compose.AppDetailItem (SensorActivityDrillIn.kt:140)");
            }
            ColorScheme colorScheme = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0);
            float fM4514constructorimpl = Dp.m4514constructorimpl(16.0f);
            float fM4514constructorimpl2 = Dp.m4514constructorimpl(4.0f);
            float f = z ? fM4514constructorimpl : fM4514constructorimpl2;
            if (!z2) {
                fM4514constructorimpl = fM4514constructorimpl2;
            }
            RoundedCornerShape roundedCornerShapeM638RoundedCornerShapea9UjIt4 = RoundedCornerShapeKt.m638RoundedCornerShapea9UjIt4(f, f, fM4514constructorimpl, fM4514constructorimpl);
            composerStartRestartGroup.startReplaceGroup(507143937);
            composerStartRestartGroup.endReplaceGroup();
            ListItemColors listItemColorsColors = ListItemDefaults.INSTANCE.colors(composerStartRestartGroup, 0);
            ListItemColors listItemColorsM1399copy5r9EGqc = listItemColorsColors.m1399copy5r9EGqc(colorScheme.m1189getSurface0d7_KjU(), colorScheme.m1172getOnSurface0d7_KjU(), (488 & 4) != 0 ? listItemColorsColors.m1420getLeadingIconColor0d7_KjU() : 0L, listItemColorsColors.m1421getOverlineColor0d7_KjU(), (488 & 16) != 0 ? listItemColorsColors.m1430getSupportingTextColor0d7_KjU() : colorScheme.m1180getPrimary0d7_KjU(), listItemColorsColors.m1432getTrailingIconColor0d7_KjU(), listItemColorsColors.m1405getDisabledHeadlineColor0d7_KjU(), listItemColorsColors.m1407getDisabledLeadingIconColor0d7_KjU(), listItemColorsColors.m1411getDisabledTrailingIconColor0d7_KjU());
            Modifier modifierClip = ClipKt.clip(SizeKt.m491height3ABfNKs(Modifier.Companion, Dp.m4514constructorimpl(92.0f)), roundedCornerShapeM638RoundedCornerShapea9UjIt4);
            SensorActivityDrillInKt$$ExternalSyntheticLambda4 sensorActivityDrillInKt$$ExternalSyntheticLambda4 = new SensorActivityDrillInKt$$ExternalSyntheticLambda4(i3);
            sensorActivityDrillInKt$$ExternalSyntheticLambda4.f$1 = colorScheme;
            sensorActivityDrillInKt$$ExternalSyntheticLambda4.f$0 = str;
            VarHandle.storeStoreFence();
            ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-858504962, true, sensorActivityDrillInKt$$ExternalSyntheticLambda4, composerStartRestartGroup, 54);
            SensorActivityDrillInKt$$ExternalSyntheticLambda7 sensorActivityDrillInKt$$ExternalSyntheticLambda7 = new SensorActivityDrillInKt$$ExternalSyntheticLambda7(0);
            sensorActivityDrillInKt$$ExternalSyntheticLambda7.f$0 = sensorActivityViewModel;
            sensorActivityDrillInKt$$ExternalSyntheticLambda7.f$1 = str2;
            sensorActivityDrillInKt$$ExternalSyntheticLambda7.f$2 = list;
            VarHandle.storeStoreFence();
            composer2 = composerStartRestartGroup;
            ListItemKt.m1449ListItemHXNGIdc(composableLambdaRememberComposableLambda, modifierClip, null, ComposableLambdaKt.rememberComposableLambda(-1606774053, true, sensorActivityDrillInKt$$ExternalSyntheticLambda7, composerStartRestartGroup, 54), null, null, listItemColorsM1399copy5r9EGqc, 0.0f, 0.0f, composer2, 3078, 420);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            SensorActivityDrillInKt$$ExternalSyntheticLambda8 sensorActivityDrillInKt$$ExternalSyntheticLambda8 = new SensorActivityDrillInKt$$ExternalSyntheticLambda8();
            sensorActivityDrillInKt$$ExternalSyntheticLambda8.f$0 = sensorActivityViewModel;
            sensorActivityDrillInKt$$ExternalSyntheticLambda8.f$1 = drawable;
            sensorActivityDrillInKt$$ExternalSyntheticLambda8.f$2 = str;
            sensorActivityDrillInKt$$ExternalSyntheticLambda8.f$3 = str2;
            sensorActivityDrillInKt$$ExternalSyntheticLambda8.f$4 = list;
            sensorActivityDrillInKt$$ExternalSyntheticLambda8.f$5 = z;
            sensorActivityDrillInKt$$ExternalSyntheticLambda8.f$6 = z2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(sensorActivityDrillInKt$$ExternalSyntheticLambda8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:79:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void SensorActivityDrillIn(com.android.systemui.statusbar.quickactions.av.ui.viewmodel.SensorActivityViewModel.Factory r19, kotlin.jvm.functions.Function1 r20, androidx.compose.ui.Modifier r21, androidx.compose.runtime.Composer r22, int r23, int r24) {
        /*
            Method dump skipped, instructions count: 348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.quickactions.av.ui.compose.SensorActivityDrillInKt.SensorActivityDrillIn(com.android.systemui.statusbar.quickactions.av.ui.viewmodel.SensorActivityViewModel$Factory, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0366  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void SupportingContent(com.android.systemui.statusbar.quickactions.av.ui.viewmodel.SensorActivityViewModel r44, java.lang.String r45, java.util.List r46, androidx.compose.runtime.Composer r47, int r48) {
        /*
            Method dump skipped, instructions count: 994
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.quickactions.av.ui.compose.SensorActivityDrillInKt.SupportingContent(com.android.systemui.statusbar.quickactions.av.ui.viewmodel.SensorActivityViewModel, java.lang.String, java.util.List, androidx.compose.runtime.Composer, int):void");
    }
}
