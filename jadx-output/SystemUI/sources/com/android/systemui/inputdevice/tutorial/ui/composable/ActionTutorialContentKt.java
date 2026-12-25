package com.android.systemui.inputdevice.tutorial.ui.composable;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import androidx.window.core.layout.WindowSizeClass;
import com.android.compose.windowsizeclass.WindowSizeClassKt;
import com.heytap.accessory.constant.AFConstants;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class ActionTutorialContentKt {
    /* JADX WARN: Removed duplicated region for block: B:101:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:103:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0224  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void ActionTutorialContent(com.android.systemui.inputdevice.tutorial.ui.composable.TutorialActionState r22, kotlin.jvm.functions.Function0 r23, com.android.systemui.inputdevice.tutorial.ui.composable.TutorialScreenConfig r24, kotlin.jvm.functions.Function1 r25, androidx.compose.runtime.Composer r26, int r27, int r28) {
        /*
            Method dump skipped, instructions count: 584
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.inputdevice.tutorial.ui.composable.ActionTutorialContentKt.ActionTutorialContent(com.android.systemui.inputdevice.tutorial.ui.composable.TutorialActionState, kotlin.jvm.functions.Function0, com.android.systemui.inputdevice.tutorial.ui.composable.TutorialScreenConfig, kotlin.jvm.functions.Function1, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final void HorizontalDescriptionAndAnimation(TutorialActionState tutorialActionState, TutorialScreenConfig tutorialScreenConfig, boolean z, Modifier modifier, Composer composer, int i) {
        int i2;
        boolean z2;
        Composer composer2;
        TutorialActionState tutorialActionState2 = tutorialActionState;
        TutorialScreenConfig tutorialScreenConfig2 = tutorialScreenConfig;
        Composer composerStartRestartGroup = composer.startRestartGroup(-938307334);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? composerStartRestartGroup.changed(tutorialActionState2) : composerStartRestartGroup.changedInstance(tutorialActionState2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? composerStartRestartGroup.changed(tutorialScreenConfig2) : composerStartRestartGroup.changedInstance(tutorialScreenConfig2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? 2048 : 1024;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-938307334, i2, -1, "com.android.systemui.inputdevice.tutorial.ui.composable.HorizontalDescriptionAndAnimation (ActionTutorialContent.kt:162)");
            }
            Modifier modifierM467paddingqDBjuR0 = PaddingKt.m467paddingqDBjuR0(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, null), Dp.m4514constructorimpl(48.0f), Dp.m4514constructorimpl(100.0f), Dp.m4514constructorimpl(48.0f), Dp.m4514constructorimpl(8.0f));
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.Companion.getTop(), composerStartRestartGroup, 0);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM467paddingqDBjuR0);
            ComposeUiNode.Companion companion = ComposeUiNode.Companion;
            Function0 constructor = companion.getConstructor();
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
            ChangeSize$$ExternalSyntheticOutline0.m(companion, composerM2598constructorimpl, measurePolicyRowMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
            Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            Modifier.Companion companion2 = Modifier.Companion;
            Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, companion2, 1.0f, false, 2, null);
            int i3 = (i2 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) | (i2 & 14) | 64;
            TutorialDescription(tutorialActionState2, tutorialScreenConfig2, z, modifierWeight$default, composerStartRestartGroup, (i2 & 896) | i3, 0);
            z2 = z;
            composer2 = composerStartRestartGroup;
            SpacerKt.Spacer(SizeKt.m509width3ABfNKs(companion2, Dp.m4514constructorimpl(24.0f)), composer2, 6);
            tutorialActionState2 = tutorialActionState;
            tutorialScreenConfig2 = tutorialScreenConfig;
            TutorialAnimationKt.TutorialAnimation(tutorialActionState2, tutorialScreenConfig2, RowScope.weight$default(rowScopeInstance, companion2, 1.0f, false, 2, null), composer2, i3, 0);
            composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            z2 = z;
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ActionTutorialContentKt$$ExternalSyntheticLambda3 actionTutorialContentKt$$ExternalSyntheticLambda3 = new ActionTutorialContentKt$$ExternalSyntheticLambda3(1);
            actionTutorialContentKt$$ExternalSyntheticLambda3.f$0 = tutorialActionState2;
            actionTutorialContentKt$$ExternalSyntheticLambda3.f$1 = tutorialScreenConfig2;
            actionTutorialContentKt$$ExternalSyntheticLambda3.f$2 = z2;
            actionTutorialContentKt$$ExternalSyntheticLambda3.f$3 = modifier;
            actionTutorialContentKt$$ExternalSyntheticLambda3.f$4 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(actionTutorialContentKt$$ExternalSyntheticLambda3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void TutorialDescription(com.android.systemui.inputdevice.tutorial.ui.composable.TutorialActionState r35, com.android.systemui.inputdevice.tutorial.ui.composable.TutorialScreenConfig r36, boolean r37, androidx.compose.ui.Modifier r38, androidx.compose.runtime.Composer r39, int r40, int r41) {
        /*
            Method dump skipped, instructions count: 732
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.inputdevice.tutorial.ui.composable.ActionTutorialContentKt.TutorialDescription(com.android.systemui.inputdevice.tutorial.ui.composable.TutorialActionState, com.android.systemui.inputdevice.tutorial.ui.composable.TutorialScreenConfig, boolean, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final void VerticalDescriptionAndAnimation(TutorialActionState tutorialActionState, TutorialScreenConfig tutorialScreenConfig, boolean z, Modifier modifier, Composer composer, int i) {
        int i2;
        boolean z2;
        Composer composer2;
        TutorialActionState tutorialActionState2 = tutorialActionState;
        TutorialScreenConfig tutorialScreenConfig2 = tutorialScreenConfig;
        Composer composerStartRestartGroup = composer.startRestartGroup(1284117452);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? composerStartRestartGroup.changed(tutorialActionState2) : composerStartRestartGroup.changedInstance(tutorialActionState2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? composerStartRestartGroup.changed(tutorialScreenConfig2) : composerStartRestartGroup.changedInstance(tutorialScreenConfig2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? 2048 : 1024;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1284117452, i2, -1, "com.android.systemui.inputdevice.tutorial.ui.composable.VerticalDescriptionAndAnimation (ActionTutorialContent.kt:179)");
            }
            float fM4514constructorimpl = Dp.m4514constructorimpl(z ? 24.0f : 96.0f);
            boolean zIsHeightAtLeastBreakpoint = ((WindowSizeClass) composerStartRestartGroup.consume(WindowSizeClassKt.getLocalWindowSizeClass())).isHeightAtLeastBreakpoint(900);
            Modifier modifierM467paddingqDBjuR0 = PaddingKt.m467paddingqDBjuR0(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, null), Dp.m4514constructorimpl(0.0f), Dp.m4514constructorimpl(100.0f), Dp.m4514constructorimpl(0.0f), Dp.m4514constructorimpl(8.0f));
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composerStartRestartGroup, 0);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM467paddingqDBjuR0);
            ComposeUiNode.Companion companion = ComposeUiNode.Companion;
            Function0 constructor = companion.getConstructor();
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
            ChangeSize$$ExternalSyntheticOutline0.m(companion, composerM2598constructorimpl, measurePolicyColumnMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
            Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            if (zIsHeightAtLeastBreakpoint) {
                composerStartRestartGroup.startReplaceGroup(1887783998);
                SpacerKt.Spacer(ColumnScope.weight$default(columnScopeInstance, Modifier.Companion, 0.3f, false, 2, null), composerStartRestartGroup, 0);
            } else {
                composerStartRestartGroup.startReplaceGroup(-1615702260);
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier.Companion companion2 = Modifier.Companion;
            Modifier modifierM466paddingVpY3zN4$default = PaddingKt.m466paddingVpY3zN4$default(ColumnScope.weight$default(columnScopeInstance, companion2, 1.0f, false, 2, null), fM4514constructorimpl, 0.0f, 2, null);
            int i3 = (i2 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) | (i2 & 14) | 64;
            TutorialDescription(tutorialActionState2, tutorialScreenConfig2, z, modifierM466paddingVpY3zN4$default, composerStartRestartGroup, (i2 & 896) | i3, 0);
            z2 = z;
            composer2 = composerStartRestartGroup;
            tutorialActionState2 = tutorialActionState;
            tutorialScreenConfig2 = tutorialScreenConfig;
            TutorialAnimationKt.TutorialAnimation(tutorialActionState2, tutorialScreenConfig2, SizeKt.fillMaxWidth$default(ColumnScope.weight$default(columnScopeInstance, companion2, 1.8f, false, 2, null), 0.0f, 1, null), composer2, i3, 0);
            if (zIsHeightAtLeastBreakpoint) {
                composer2.startReplaceGroup(1887795390);
                SpacerKt.Spacer(ColumnScope.weight$default(columnScopeInstance, companion2, 0.3f, false, 2, null), composer2, 0);
            } else {
                composer2.startReplaceGroup(-1615702260);
            }
            composer2.endReplaceGroup();
            composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            z2 = z;
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ActionTutorialContentKt$$ExternalSyntheticLambda3 actionTutorialContentKt$$ExternalSyntheticLambda3 = new ActionTutorialContentKt$$ExternalSyntheticLambda3(0);
            actionTutorialContentKt$$ExternalSyntheticLambda3.f$0 = tutorialActionState2;
            actionTutorialContentKt$$ExternalSyntheticLambda3.f$1 = tutorialScreenConfig2;
            actionTutorialContentKt$$ExternalSyntheticLambda3.f$2 = z2;
            actionTutorialContentKt$$ExternalSyntheticLambda3.f$3 = modifier;
            actionTutorialContentKt$$ExternalSyntheticLambda3.f$4 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(actionTutorialContentKt$$ExternalSyntheticLambda3);
        }
    }
}
