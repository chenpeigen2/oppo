package com.android.systemui.screencapture.record.smallscreen.ui.compose;

import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import com.android.systemui.screencapture.common.ui.viewmodel.DrawableLoaderViewModel;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class RecordDetailsSettingsKt {
    public static final void AppSelectorButton(String str, DrawableLoaderViewModel drawableLoaderViewModel, Function0 function0, boolean z, Modifier modifier, Composer composer, int i) {
        Modifier modifier2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1858930180);
        int i2 = 2;
        int i3 = i | (composerStartRestartGroup.changed(str) ? 4 : 2) | (composerStartRestartGroup.changed(drawableLoaderViewModel) ? 32 : 16) | (composerStartRestartGroup.changedInstance(function0) ? 256 : 128) | (composerStartRestartGroup.changed(z) ? 2048 : 1024) | 24576;
        if (composerStartRestartGroup.shouldExecute((i3 & 9363) != 9362, i3 & 1)) {
            modifier2 = Modifier.Companion;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1858930180, i3, -1, "com.android.systemui.screencapture.record.smallscreen.ui.compose.AppSelectorButton (RecordDetailsSettings.kt:252)");
            }
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new RecordDetailsSettingsKt$$ExternalSyntheticLambda8();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Modifier modifierM161clickableoSLSa3U$default = ClickableKt.m161clickableoSLSa3U$default(SemanticsModifierKt.semantics(modifier2, false, (Function1) objRememberedValue), false, null, null, function0, 15);
            RecordDetailsSettingsKt$$ExternalSyntheticLambda2 recordDetailsSettingsKt$$ExternalSyntheticLambda2 = new RecordDetailsSettingsKt$$ExternalSyntheticLambda2(i2);
            recordDetailsSettingsKt$$ExternalSyntheticLambda2.f$1 = drawableLoaderViewModel;
            recordDetailsSettingsKt$$ExternalSyntheticLambda2.f$0 = str;
            VarHandle.storeStoreFence();
            SettingsRow(z, modifierM161clickableoSLSa3U$default, ComposableLambdaKt.rememberComposableLambda(1494392614, true, recordDetailsSettingsKt$$ExternalSyntheticLambda2, composerStartRestartGroup, 54), composerStartRestartGroup, ((i3 >> 9) & 14) | 384);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            modifier2 = modifier;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            RecordDetailsSettingsKt$$ExternalSyntheticLambda10 recordDetailsSettingsKt$$ExternalSyntheticLambda10 = new RecordDetailsSettingsKt$$ExternalSyntheticLambda10();
            recordDetailsSettingsKt$$ExternalSyntheticLambda10.f$0 = str;
            recordDetailsSettingsKt$$ExternalSyntheticLambda10.f$1 = drawableLoaderViewModel;
            recordDetailsSettingsKt$$ExternalSyntheticLambda10.f$2 = function0;
            recordDetailsSettingsKt$$ExternalSyntheticLambda10.f$3 = z;
            recordDetailsSettingsKt$$ExternalSyntheticLambda10.f$4 = modifier2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(recordDetailsSettingsKt$$ExternalSyntheticLambda10);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:71:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void RecordDetailsSettings(com.android.systemui.screencapture.record.ui.viewmodel.ScreenCaptureRecordParametersViewModel r20, com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.RecordDetailsTargetViewModel r21, com.android.systemui.screencapture.common.ui.viewmodel.DrawableLoaderViewModel r22, kotlin.jvm.functions.Function0 r23, androidx.compose.ui.Modifier r24, androidx.compose.runtime.Composer r25, int r26, int r27) {
        /*
            Method dump skipped, instructions count: 329
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.record.smallscreen.ui.compose.RecordDetailsSettingsKt.RecordDetailsSettings(com.android.systemui.screencapture.record.ui.viewmodel.ScreenCaptureRecordParametersViewModel, com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.RecordDetailsTargetViewModel, com.android.systemui.screencapture.common.ui.viewmodel.DrawableLoaderViewModel, kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0176  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void RichSwitch(androidx.compose.runtime.State r20, java.lang.String r21, boolean r22, boolean r23, kotlin.jvm.functions.Function1 r24, androidx.compose.ui.Modifier r25, boolean r26, int r27, androidx.compose.runtime.Composer r28, int r29, int r30) {
        /*
            Method dump skipped, instructions count: 490
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.record.smallscreen.ui.compose.RecordDetailsSettingsKt.RichSwitch(androidx.compose.runtime.State, java.lang.String, boolean, boolean, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, boolean, int, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final void SettingsRow(boolean z, Modifier modifier, Function3 function3, Composer composer, int i) {
        int i2;
        boolean z2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1504622879);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function3) ? 256 : 128;
        }
        int i3 = 1;
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1504622879, i2, -1, "com.android.systemui.screencapture.record.smallscreen.ui.compose.SettingsRow (RecordDetailsSettings.kt:304)");
            }
            MaterialTheme materialTheme = MaterialTheme.INSTANCE;
            EnterTransition enterTransitionFadeIn$default = EnterExitTransitionKt.fadeIn$default(materialTheme.getMotionScheme(composerStartRestartGroup, 0).fastEffectsSpec(), 2);
            FiniteAnimationSpec finiteAnimationSpecFastSpatialSpec = materialTheme.getMotionScheme(composerStartRestartGroup, 0).fastSpatialSpec();
            Alignment.Companion companion = Alignment.Companion;
            EnterTransition enterTransitionPlus = enterTransitionFadeIn$default.plus(EnterExitTransitionKt.expandVertically$default(finiteAnimationSpecFastSpatialSpec, companion.getTop(), null, 12));
            ExitTransition exitTransitionPlus = EnterExitTransitionKt.fadeOut$default(materialTheme.getMotionScheme(composerStartRestartGroup, 0).fastEffectsSpec(), 2).plus(EnterExitTransitionKt.shrinkVertically$default(materialTheme.getMotionScheme(composerStartRestartGroup, 0).fastSpatialSpec(), companion.getTop(), null, 12));
            RecordDetailsSettingsKt$$ExternalSyntheticLambda2 recordDetailsSettingsKt$$ExternalSyntheticLambda2 = new RecordDetailsSettingsKt$$ExternalSyntheticLambda2(i3);
            recordDetailsSettingsKt$$ExternalSyntheticLambda2.f$0 = modifier;
            recordDetailsSettingsKt$$ExternalSyntheticLambda2.f$1 = function3;
            VarHandle.storeStoreFence();
            z2 = z;
            AnimatedVisibilityKt.AnimatedVisibility(z2, (Modifier) null, enterTransitionPlus, exitTransitionPlus, (String) null, ComposableLambdaKt.rememberComposableLambda(1014582599, true, recordDetailsSettingsKt$$ExternalSyntheticLambda2, composerStartRestartGroup, 54), composerStartRestartGroup, (i2 & 14) | 196608, 18);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            z2 = z;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            RecordDetailsSettingsKt$$ExternalSyntheticLambda19 recordDetailsSettingsKt$$ExternalSyntheticLambda19 = new RecordDetailsSettingsKt$$ExternalSyntheticLambda19();
            recordDetailsSettingsKt$$ExternalSyntheticLambda19.f$0 = z2;
            recordDetailsSettingsKt$$ExternalSyntheticLambda19.f$1 = modifier;
            recordDetailsSettingsKt$$ExternalSyntheticLambda19.f$2 = function3;
            recordDetailsSettingsKt$$ExternalSyntheticLambda19.f$3 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(recordDetailsSettingsKt$$ExternalSyntheticLambda19);
        }
    }
}
