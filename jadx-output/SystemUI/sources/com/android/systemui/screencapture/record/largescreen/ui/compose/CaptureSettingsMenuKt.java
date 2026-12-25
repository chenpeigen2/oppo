package com.android.systemui.screencapture.record.largescreen.ui.compose;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.AndroidMenu_androidKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.R;
import com.android.systemui.screencapture.common.ui.compose.LoadIconKt;
import com.android.systemui.screencapture.common.ui.compose.StyledTooltipKt;
import com.android.systemui.screencapture.record.largescreen.ui.viewmodel.PreCaptureToolbarViewModel;
import com.android.systemui.screencapture.record.ui.viewmodel.ScreenCaptureRecordParametersViewModel;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class CaptureSettingsMenuKt {
    public static final void CaptureSettingsMenu(PreCaptureToolbarViewModel preCaptureToolbarViewModel, boolean z, Composer composer, int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(111903507);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(preCaptureToolbarViewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(111903507, i2, -1, "com.android.systemui.screencapture.record.largescreen.ui.compose.CaptureSettingsMenu (CaptureSettingsMenu.kt:54)");
            }
            ScreenCaptureRecordParametersViewModel recordParametersViewModel = preCaptureToolbarViewModel.getRecordParametersViewModel();
            String strStringResource = StringResources_androidKt.stringResource(R.string.screen_capture_toolbar_settings_button_a11y, composerStartRestartGroup, 0);
            String strStringResource2 = StringResources_androidKt.stringResource(R.string.screen_capture_a11y_settings_menu_expanded, composerStartRestartGroup, 0);
            String strStringResource3 = StringResources_androidKt.stringResource(R.string.screen_capture_a11y_settings_menu_collapsed, composerStartRestartGroup, 0);
            State stateLoadIcon = LoadIconKt.loadIcon(preCaptureToolbarViewModel, R.drawable.ic_settings, null, composerStartRestartGroup, (i2 & 14) | 384);
            Modifier.Companion companion = Modifier.Companion;
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getTopStart(), false);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
            ComposeUiNode.Companion companion2 = ComposeUiNode.Companion;
            Function0 constructor = companion2.getConstructor();
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
                throw null;
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM2598constructorimpl = Updater.m2598constructorimpl(composerStartRestartGroup);
            ChangeSize$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
            Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion3 = Composer.Companion;
            if (objRememberedValue == companion3.getEmpty()) {
                objRememberedValue = SnapshotStateKt.mutableStateOf(Boolean.FALSE, SnapshotStateKt.structuralEqualityPolicy());
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableState mutableState = (MutableState) objRememberedValue;
            CaptureSettingsMenuKt$$ExternalSyntheticLambda0 captureSettingsMenuKt$$ExternalSyntheticLambda0 = new CaptureSettingsMenuKt$$ExternalSyntheticLambda0();
            captureSettingsMenuKt$$ExternalSyntheticLambda0.f$0 = strStringResource;
            captureSettingsMenuKt$$ExternalSyntheticLambda0.f$1 = strStringResource2;
            captureSettingsMenuKt$$ExternalSyntheticLambda0.f$2 = strStringResource3;
            captureSettingsMenuKt$$ExternalSyntheticLambda0.f$3 = mutableState;
            captureSettingsMenuKt$$ExternalSyntheticLambda0.f$4 = stateLoadIcon;
            VarHandle.storeStoreFence();
            StyledTooltipKt.StyledTooltip(strStringResource, ComposableLambdaKt.rememberComposableLambda(1739520745, true, captureSettingsMenuKt$$ExternalSyntheticLambda0, composerStartRestartGroup, 54), composerStartRestartGroup, 48);
            boolean zBooleanValue = ((Boolean) mutableState.getValue()).booleanValue();
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            Object obj = objRememberedValue2;
            if (objRememberedValue2 == companion3.getEmpty()) {
                CaptureSettingsMenuKt$$ExternalSyntheticLambda1 captureSettingsMenuKt$$ExternalSyntheticLambda1 = new CaptureSettingsMenuKt$$ExternalSyntheticLambda1(0);
                captureSettingsMenuKt$$ExternalSyntheticLambda1.f$0 = mutableState;
                VarHandle.storeStoreFence();
                composerStartRestartGroup.updateRememberedValue(captureSettingsMenuKt$$ExternalSyntheticLambda1);
                obj = captureSettingsMenuKt$$ExternalSyntheticLambda1;
            }
            float fM4514constructorimpl = Dp.m4514constructorimpl(0.0f);
            RoundedCornerShape roundedCornerShapeM637RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m637RoundedCornerShape0680j_4(Dp.m4514constructorimpl(28.0f));
            CaptureSettingsMenuKt$$ExternalSyntheticLambda2 captureSettingsMenuKt$$ExternalSyntheticLambda2 = new CaptureSettingsMenuKt$$ExternalSyntheticLambda2();
            captureSettingsMenuKt$$ExternalSyntheticLambda2.f$0 = preCaptureToolbarViewModel;
            captureSettingsMenuKt$$ExternalSyntheticLambda2.f$1 = recordParametersViewModel;
            captureSettingsMenuKt$$ExternalSyntheticLambda2.f$2 = z;
            captureSettingsMenuKt$$ExternalSyntheticLambda2.f$3 = mutableState;
            VarHandle.storeStoreFence();
            composer2 = composerStartRestartGroup;
            AndroidMenu_androidKt.m1040DropdownMenuIlH_yew(zBooleanValue, (Function0) obj, null, (Float.floatToRawIntBits(Dp.m4514constructorimpl(28.0f)) & 4294967295L) | (Float.floatToRawIntBits(fM4514constructorimpl) << 32), null, null, roundedCornerShapeM637RoundedCornerShape0680j_4, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(1646930248, true, captureSettingsMenuKt$$ExternalSyntheticLambda2, composerStartRestartGroup, 54), composer2, 3120, 48, 1972);
            composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            CaptureSettingsMenuKt$$ExternalSyntheticLambda3 captureSettingsMenuKt$$ExternalSyntheticLambda3 = new CaptureSettingsMenuKt$$ExternalSyntheticLambda3();
            captureSettingsMenuKt$$ExternalSyntheticLambda3.f$0 = preCaptureToolbarViewModel;
            captureSettingsMenuKt$$ExternalSyntheticLambda3.f$1 = z;
            captureSettingsMenuKt$$ExternalSyntheticLambda3.f$2 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(captureSettingsMenuKt$$ExternalSyntheticLambda3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x009e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void SettingsMenuItem(java.lang.String r16, com.android.systemui.common.shared.model.Icon.Loaded r17, boolean r18, kotlin.jvm.functions.Function1 r19, boolean r20, androidx.compose.runtime.Composer r21, int r22) {
        /*
            Method dump skipped, instructions count: 272
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.record.largescreen.ui.compose.CaptureSettingsMenuKt.SettingsMenuItem(java.lang.String, com.android.systemui.common.shared.model.Icon$Loaded, boolean, kotlin.jvm.functions.Function1, boolean, androidx.compose.runtime.Composer, int):void");
    }
}
