package com.android.systemui.notifications.intelligence.rules.ui.composable;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.R;
import com.heytap.accessory.constant.AFConstants;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class NotificationRuleEditKt {
    public static final void AddButton(List list, Function0 function0, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1271376270);
        int i3 = i | (composerStartRestartGroup.changedInstance(list) ? 4 : 2);
        if (composerStartRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1271376270, i3, -1, "com.android.systemui.notifications.intelligence.rules.ui.composable.AddButton (NotificationRuleEdit.kt:164)");
            }
            if (list.isEmpty()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    NotificationRuleEditKt$$ExternalSyntheticLambda12 notificationRuleEditKt$$ExternalSyntheticLambda12 = new NotificationRuleEditKt$$ExternalSyntheticLambda12(0);
                    notificationRuleEditKt$$ExternalSyntheticLambda12.f$0 = list;
                    notificationRuleEditKt$$ExternalSyntheticLambda12.f$1 = function0;
                    VarHandle.storeStoreFence();
                    scopeUpdateScopeEndRestartGroup.updateScope(notificationRuleEditKt$$ExternalSyntheticLambda12);
                    return;
                }
                return;
            }
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Object obj = objRememberedValue;
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                NotificationRuleEditKt$$ExternalSyntheticLambda6 notificationRuleEditKt$$ExternalSyntheticLambda6 = new NotificationRuleEditKt$$ExternalSyntheticLambda6(1);
                notificationRuleEditKt$$ExternalSyntheticLambda6.f$0 = function0;
                VarHandle.storeStoreFence();
                composerStartRestartGroup.updateRememberedValue(notificationRuleEditKt$$ExternalSyntheticLambda6);
                obj = notificationRuleEditKt$$ExternalSyntheticLambda6;
            }
            i2 = 1;
            ButtonKt.Button((Function0) obj, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$NotificationRuleEditKt.INSTANCE.m6143x1903fb67(), composerStartRestartGroup, 805306368, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            i2 = 1;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            NotificationRuleEditKt$$ExternalSyntheticLambda12 notificationRuleEditKt$$ExternalSyntheticLambda122 = new NotificationRuleEditKt$$ExternalSyntheticLambda12(i2);
            notificationRuleEditKt$$ExternalSyntheticLambda122.f$0 = list;
            notificationRuleEditKt$$ExternalSyntheticLambda122.f$1 = function0;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup2.updateScope(notificationRuleEditKt$$ExternalSyntheticLambda122);
        }
    }

    public static final void ErrorMessage(Modifier modifier, Composer composer, int i) {
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1777160051);
        int i2 = i | (composerStartRestartGroup.changed(modifier) ? 4 : 2);
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1777160051, i2, -1, "com.android.systemui.notifications.intelligence.rules.ui.composable.ErrorMessage (NotificationRuleEdit.kt:232)");
            }
            String strStringResource = StringResources_androidKt.stringResource(R.string.notification_rules_save_error, composerStartRestartGroup, 0);
            MaterialTheme materialTheme = MaterialTheme.INSTANCE;
            composer2 = composerStartRestartGroup;
            TextKt.m1734TextNvy7gAk(strStringResource, PaddingKt.m464padding3ABfNKs(BackgroundKt.m138backgroundbw27NRU(modifier, materialTheme.getColorScheme(composerStartRestartGroup, 0).m1157getErrorContainer0d7_KjU(), materialTheme.getShapes(composerStartRestartGroup, 0).getMedium()), Dp.m4514constructorimpl(8.0f)), materialTheme.getColorScheme(composerStartRestartGroup, 0).m1163getOnErrorContainer0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, materialTheme.getTypography(composerStartRestartGroup, 0).getLabelLarge(), composer2, 0, 0, 131064);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            NotificationRuleEditKt$$ExternalSyntheticLambda11 notificationRuleEditKt$$ExternalSyntheticLambda11 = new NotificationRuleEditKt$$ExternalSyntheticLambda11();
            notificationRuleEditKt$$ExternalSyntheticLambda11.f$0 = modifier;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(notificationRuleEditKt$$ExternalSyntheticLambda11);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0422  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0489  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x04bf  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x04ca  */
    /* JADX WARN: Removed duplicated region for block: B:164:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void NotificationRuleEdit(com.android.systemui.notifications.intelligence.rules.ui.viewmodel.NotificationRuleEditViewModel r64, kotlin.jvm.functions.Function0 r65, kotlin.jvm.functions.Function1 r66, kotlin.jvm.functions.Function0 r67, androidx.compose.ui.Modifier r68, androidx.compose.runtime.Composer r69, int r70, int r71) {
        /*
            Method dump skipped, instructions count: 1256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.notifications.intelligence.rules.ui.composable.NotificationRuleEditKt.NotificationRuleEdit(com.android.systemui.notifications.intelligence.rules.ui.viewmodel.NotificationRuleEditViewModel, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final void SaveRuleButton(boolean z, boolean z2, Function0 function0, Modifier modifier, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(1366321699);
        int i2 = i | (composerStartRestartGroup.changed(z) ? 4 : 2) | (composerStartRestartGroup.changed(z2) ? 32 : 16) | (composerStartRestartGroup.changedInstance(function0) ? 256 : 128) | (composerStartRestartGroup.changed(modifier) ? 2048 : 1024);
        if (composerStartRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1366321699, i2, -1, "com.android.systemui.notifications.intelligence.rules.ui.composable.SaveRuleButton (NotificationRuleEdit.kt:219)");
            }
            NotificationRuleEditKt$$ExternalSyntheticLambda15 notificationRuleEditKt$$ExternalSyntheticLambda15 = new NotificationRuleEditKt$$ExternalSyntheticLambda15();
            notificationRuleEditKt$$ExternalSyntheticLambda15.f$0 = z2;
            VarHandle.storeStoreFence();
            ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-566510061, true, notificationRuleEditKt$$ExternalSyntheticLambda15, composerStartRestartGroup, 54);
            int i3 = i2 >> 6;
            ButtonKt.Button(function0, modifier, z, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, composableLambdaRememberComposableLambda, composerStartRestartGroup, (i3 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) | (i3 & 14) | 805306368 | ((i2 << 6) & 896), 504);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            NotificationRuleEditKt$$ExternalSyntheticLambda16 notificationRuleEditKt$$ExternalSyntheticLambda16 = new NotificationRuleEditKt$$ExternalSyntheticLambda16();
            notificationRuleEditKt$$ExternalSyntheticLambda16.f$0 = z;
            notificationRuleEditKt$$ExternalSyntheticLambda16.f$1 = z2;
            notificationRuleEditKt$$ExternalSyntheticLambda16.f$2 = function0;
            notificationRuleEditKt$$ExternalSyntheticLambda16.f$3 = modifier;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(notificationRuleEditKt$$ExternalSyntheticLambda16);
        }
    }
}
