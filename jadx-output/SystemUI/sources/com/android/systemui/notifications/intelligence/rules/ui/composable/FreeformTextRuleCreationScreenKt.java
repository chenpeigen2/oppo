package com.android.systemui.notifications.intelligence.rules.ui.composable;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.text.input.TextFieldState;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextFieldKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.R;
import com.android.systemui.notifications.intelligence.rules.shared.model.ActionModel;
import com.heytap.accessory.constant.AFConstants;
import com.heytap.accessory.constant.FastPairConstants;
import com.oplus.transition.OplusAnimationController;
import com.oplus.transition.ShellContinuousTransitionController;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class FreeformTextRuleCreationScreenKt {
    public static final void ErrorMessage(Modifier modifier, Composer composer, int i) {
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(753326048);
        int i2 = i | (composerStartRestartGroup.changed(modifier) ? 4 : 2);
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(753326048, i2, -1, "com.android.systemui.notifications.intelligence.rules.ui.composable.ErrorMessage (FreeformTextRuleCreationScreen.kt:134)");
            }
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getCenterHorizontally(), composerStartRestartGroup, 48);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier);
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
            String strStringResource = StringResources_androidKt.stringResource(R.string.notification_rules_generation_error_title, composerStartRestartGroup, 0);
            MaterialTheme materialTheme = MaterialTheme.INSTANCE;
            composer2 = composerStartRestartGroup;
            TextKt.m1734TextNvy7gAk(strStringResource, PaddingKt.m468paddingqDBjuR0$default(Modifier.Companion, 0.0f, 0.0f, 0.0f, Dp.m4514constructorimpl(8.0f), 7, null), materialTheme.getColorScheme(composerStartRestartGroup, 0).m1163getOnErrorContainer0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, materialTheme.getTypography(composerStartRestartGroup, 0).getTitleLargeEmphasized(), composer2, 48, 0, 131064);
            TextKt.m1734TextNvy7gAk(StringResources_androidKt.stringResource(R.string.notification_rules_generation_error_body, composer2, 0), null, materialTheme.getColorScheme(composer2, 0).m1163getOnErrorContainer0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, materialTheme.getTypography(composer2, 0).getBodyMedium(), composer2, 0, 0, 131066);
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
            FreeformTextRuleCreationScreenKt$$ExternalSyntheticLambda8 freeformTextRuleCreationScreenKt$$ExternalSyntheticLambda8 = new FreeformTextRuleCreationScreenKt$$ExternalSyntheticLambda8();
            freeformTextRuleCreationScreenKt$$ExternalSyntheticLambda8.f$0 = modifier;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(freeformTextRuleCreationScreenKt$$ExternalSyntheticLambda8);
        }
    }

    public static final void FreeformTextArea(ActionModel actionModel, TextFieldState textFieldState, boolean z, boolean z2, Function1 function1, Function1 function12, Modifier modifier, Composer composer, int i) {
        int i2;
        TextFieldState textFieldState2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(261042578);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(actionModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(textFieldState) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changed(z2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function12) ? 131072 : OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
        }
        if ((1572864 & i) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE : OplusAnimationController.FLAG_ROOT_LEASH_PARENT_HAS_SCALE;
        }
        if (composerStartRestartGroup.shouldExecute((599187 & i2) != 599186, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(261042578, i2, -1, "com.android.systemui.notifications.intelligence.rules.ui.composable.FreeformTextArea (FreeformTextRuleCreationScreen.kt:98)");
            }
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getCenterHorizontally(), composerStartRestartGroup, 48);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier);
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
            if (z) {
                composerStartRestartGroup.startReplaceGroup(-1210305022);
                ActionKt.ReadOnlyAction(actionModel, composerStartRestartGroup, i2 & 14);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-1210166452);
                int i3 = i2 >> 9;
                ActionKt.EditableAction(actionModel, function1, function12, composerStartRestartGroup, (i2 & 14) | (i3 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) | (i3 & 896));
                composerStartRestartGroup.endReplaceGroup();
            }
            Modifier.Companion companion2 = Modifier.Companion;
            TextFieldKt.TextField(textFieldState, ColumnScope.weight$default(columnScopeInstance, SizeKt.fillMaxWidth$default(companion2, 0.0f, 1, null), 1.0f, false, 2, null), !z, false, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, null, composerStartRestartGroup, (i2 >> 3) & 14, 0, 0, 33554424);
            textFieldState2 = textFieldState;
            composer2 = composerStartRestartGroup;
            if (z2) {
                composer2.startReplaceGroup(-1209782362);
                Modifier modifierFillMaxWidth = SizeKt.fillMaxWidth(companion2, 0.9f);
                MaterialTheme materialTheme = MaterialTheme.INSTANCE;
                ErrorMessage(PaddingKt.m464padding3ABfNKs(BackgroundKt.m138backgroundbw27NRU(modifierFillMaxWidth, materialTheme.getColorScheme(composer2, 0).m1157getErrorContainer0d7_KjU(), materialTheme.getShapes(composer2, 0).getMedium()), Dp.m4514constructorimpl(8.0f)), composer2, 0);
            } else {
                composer2.startReplaceGroup(-1214459642);
            }
            composer2.endReplaceGroup();
            composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            textFieldState2 = textFieldState;
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            FreeformTextRuleCreationScreenKt$$ExternalSyntheticLambda4 freeformTextRuleCreationScreenKt$$ExternalSyntheticLambda4 = new FreeformTextRuleCreationScreenKt$$ExternalSyntheticLambda4();
            freeformTextRuleCreationScreenKt$$ExternalSyntheticLambda4.f$0 = actionModel;
            freeformTextRuleCreationScreenKt$$ExternalSyntheticLambda4.f$1 = textFieldState2;
            freeformTextRuleCreationScreenKt$$ExternalSyntheticLambda4.f$2 = z;
            freeformTextRuleCreationScreenKt$$ExternalSyntheticLambda4.f$3 = z2;
            freeformTextRuleCreationScreenKt$$ExternalSyntheticLambda4.f$4 = function1;
            freeformTextRuleCreationScreenKt$$ExternalSyntheticLambda4.f$5 = function12;
            freeformTextRuleCreationScreenKt$$ExternalSyntheticLambda4.f$6 = modifier;
            freeformTextRuleCreationScreenKt$$ExternalSyntheticLambda4.f$7 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(freeformTextRuleCreationScreenKt$$ExternalSyntheticLambda4);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:83:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void FreeformTextRuleCreationScreen(com.android.systemui.notifications.intelligence.rules.ui.viewmodel.NotificationRuleFreeformTextCreationViewModel r22, kotlin.jvm.functions.Function0 r23, kotlin.jvm.functions.Function1 r24, androidx.compose.ui.Modifier r25, androidx.compose.runtime.Composer r26, int r27, int r28) {
        /*
            Method dump skipped, instructions count: 526
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.notifications.intelligence.rules.ui.composable.FreeformTextRuleCreationScreenKt.FreeformTextRuleCreationScreen(com.android.systemui.notifications.intelligence.rules.ui.viewmodel.NotificationRuleFreeformTextCreationViewModel, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final void NextButton(Modifier modifier, Function0 function0, boolean z, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(981837778);
        int i2 = i | (composerStartRestartGroup.changed(z) ? 4 : 2) | (composerStartRestartGroup.changedInstance(function0) ? 32 : 16);
        int i3 = 0;
        int i4 = 1;
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(981837778, i2, -1, "com.android.systemui.notifications.intelligence.rules.ui.composable.NextButton (FreeformTextRuleCreationScreen.kt:155)");
            }
            TextStyle labelLarge = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 0).getLabelLarge();
            if (z) {
                composerStartRestartGroup.startReplaceGroup(1202203912);
                FreeformTextRuleCreationScreenKt$$ExternalSyntheticLambda5 freeformTextRuleCreationScreenKt$$ExternalSyntheticLambda5 = new FreeformTextRuleCreationScreenKt$$ExternalSyntheticLambda5(i3);
                freeformTextRuleCreationScreenKt$$ExternalSyntheticLambda5.f$0 = labelLarge;
                VarHandle.storeStoreFence();
                ButtonKt.Button(function0, modifier, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, (Function3) ComposableLambdaKt.rememberComposableLambda(54654237, true, freeformTextRuleCreationScreenKt$$ExternalSyntheticLambda5, composerStartRestartGroup, 54), composerStartRestartGroup, ((i2 >> 3) & 14) | 805306800, 504);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(1202684288);
                FreeformTextRuleCreationScreenKt$$ExternalSyntheticLambda5 freeformTextRuleCreationScreenKt$$ExternalSyntheticLambda52 = new FreeformTextRuleCreationScreenKt$$ExternalSyntheticLambda5(i4);
                freeformTextRuleCreationScreenKt$$ExternalSyntheticLambda52.f$0 = labelLarge;
                VarHandle.storeStoreFence();
                ButtonKt.Button(function0, modifier, true, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, (Function3) ComposableLambdaKt.rememberComposableLambda(-1844328346, true, freeformTextRuleCreationScreenKt$$ExternalSyntheticLambda52, composerStartRestartGroup, 54), composerStartRestartGroup, ((i2 >> 3) & 14) | 805306800, 504);
                composerStartRestartGroup.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            FreeformTextRuleCreationScreenKt$$ExternalSyntheticLambda7 freeformTextRuleCreationScreenKt$$ExternalSyntheticLambda7 = new FreeformTextRuleCreationScreenKt$$ExternalSyntheticLambda7();
            freeformTextRuleCreationScreenKt$$ExternalSyntheticLambda7.f$0 = z;
            freeformTextRuleCreationScreenKt$$ExternalSyntheticLambda7.f$1 = function0;
            freeformTextRuleCreationScreenKt$$ExternalSyntheticLambda7.f$2 = modifier;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(freeformTextRuleCreationScreenKt$$ExternalSyntheticLambda7);
        }
    }
}
