package com.android.systemui.touchpad.tutorial.ui.composable;

import android.content.res.Configuration;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.CoreTextFieldKt$$ExternalSyntheticOutline0;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.outlined.ArrowBackKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.DropdownMenuItemMeasurePolicy$$ExternalSyntheticOutline0;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.FocusRequesterModifierKt;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.input.pointer.PointerInteropFilter_androidKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.res.VectorResources_androidKt;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.R;
import com.android.systemui.inputdevice.tutorial.ui.composable.TutorialComponentsKt;
import com.android.systemui.keyboard.shortcut.ui.composable.ShortcutHelperUtilsKt;
import com.android.systemui.touchpad.tutorial.ui.viewmodel.Screen;
import com.heytap.accessory.constant.AFConstants;
import com.heytap.accessory.constant.FastPairConstants;
import com.oplus.transition.OplusAnimationController;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class TutorialSelectionScreenKt {
    public static final void FourTutorialButtons(Function0 function0, Function0 function02, Function0 function03, Function0 function04, Screen screen, Modifier modifier, Composer composer, int i) {
        int i2;
        Modifier modifier2;
        int i3;
        Function0 function05;
        FocusRequester focusRequester;
        Function0 function06 = function03;
        Function0 function07 = function04;
        Composer composerStartRestartGroup = composer.startRestartGroup(-566679518);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function02) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function06) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function07) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changed(screen.ordinal()) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? 131072 : OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
        }
        if (composerStartRestartGroup.shouldExecute((74899 & i2) != 74898, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-566679518, i2, -1, "com.android.systemui.touchpad.tutorial.ui.composable.FourTutorialButtons (TutorialSelectionScreen.kt:274)");
            }
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.Companion;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = CoreTextFieldKt$$ExternalSyntheticOutline0.m(composerStartRestartGroup);
            }
            FocusRequester focusRequester2 = (FocusRequester) objRememberedValue;
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = CoreTextFieldKt$$ExternalSyntheticOutline0.m(composerStartRestartGroup);
            }
            FocusRequester focusRequester3 = (FocusRequester) objRememberedValue2;
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == companion.getEmpty()) {
                objRememberedValue3 = CoreTextFieldKt$$ExternalSyntheticOutline0.m(composerStartRestartGroup);
            }
            FocusRequester focusRequester4 = (FocusRequester) objRememberedValue3;
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == companion.getEmpty()) {
                objRememberedValue4 = CoreTextFieldKt$$ExternalSyntheticOutline0.m(composerStartRestartGroup);
            }
            FocusRequester focusRequester5 = (FocusRequester) objRememberedValue4;
            Unit unit = Unit.INSTANCE;
            boolean z = (57344 & i2) == 16384;
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue5 == companion.getEmpty()) {
                objRememberedValue5 = new TutorialSelectionScreenKt$FourTutorialButtons$1$1(screen, focusRequester2, focusRequester3, focusRequester4, focusRequester5, null);
                focusRequester = focusRequester2;
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            } else {
                focusRequester = focusRequester2;
            }
            EffectsKt.LaunchedEffect(unit, (Function2) objRememberedValue5, composerStartRestartGroup, 6);
            String strStringResource = StringResources_androidKt.stringResource(R.string.touchpad_tutorial_home_gesture_button, composerStartRestartGroup, 0);
            ImageVector.Companion companion2 = ImageVector.Companion;
            ImageVector imageVectorVectorResource = VectorResources_androidKt.vectorResource(companion2, R.drawable.touchpad_tutorial_home_icon, composerStartRestartGroup, 6);
            MaterialTheme materialTheme = MaterialTheme.INSTANCE;
            int i4 = i2;
            m6884TutorialButtonD_bmR2Q(strStringResource, imageVectorVectorResource, materialTheme.getColorScheme(composerStartRestartGroup, 0).m1164getOnPrimary0d7_KjU(), function02, materialTheme.getColorScheme(composerStartRestartGroup, 0).m1180getPrimary0d7_KjU(), FocusableKt.focusable$default(FocusRequesterModifierKt.focusRequester(modifier, focusRequester), false, null, 3), composerStartRestartGroup, (i2 << 6) & 7168);
            function05 = function02;
            composerStartRestartGroup = composerStartRestartGroup;
            i3 = i;
            modifier2 = modifier;
            m6884TutorialButtonD_bmR2Q(StringResources_androidKt.stringResource(R.string.touchpad_tutorial_back_gesture_button, composerStartRestartGroup, 0), ArrowBackKt.getArrowBack(Icons.AutoMirrored.Outlined.INSTANCE), materialTheme.getColorScheme(composerStartRestartGroup, 0).m1174getOnTertiary0d7_KjU(), function0, materialTheme.getColorScheme(composerStartRestartGroup, 0).m1199getTertiary0d7_KjU(), FocusableKt.focusable$default(FocusRequesterModifierKt.focusRequester(modifier, focusRequester3), false, null, 3), composerStartRestartGroup, (i4 << 9) & 7168);
            m6884TutorialButtonD_bmR2Q(StringResources_androidKt.stringResource(R.string.touchpad_tutorial_recent_apps_gesture_button, composerStartRestartGroup, 0), VectorResources_androidKt.vectorResource(companion2, R.drawable.touchpad_tutorial_recents_icon, composerStartRestartGroup, 6), materialTheme.getColorScheme(composerStartRestartGroup, 0).m1168getOnSecondary0d7_KjU(), function03, materialTheme.getColorScheme(composerStartRestartGroup, 0).m1185getSecondary0d7_KjU(), FocusableKt.focusable$default(FocusRequesterModifierKt.focusRequester(modifier2, focusRequester4), false, null, 3), composerStartRestartGroup, (i4 << 3) & 7168);
            function06 = function03;
            m6884TutorialButtonD_bmR2Q(StringResources_androidKt.stringResource(R.string.touchpad_tutorial_switch_apps_gesture_button, composerStartRestartGroup, 0), VectorResources_androidKt.vectorResource(companion2, R.drawable.touchpad_tutorial_apps_icon, composerStartRestartGroup, 6), materialTheme.getColorScheme(composerStartRestartGroup, 0).m1180getPrimary0d7_KjU(), function04, materialTheme.getColorScheme(composerStartRestartGroup, 0).m1164getOnPrimary0d7_KjU(), FocusableKt.focusable$default(FocusRequesterModifierKt.focusRequester(modifier2, focusRequester5), false, null, 3), composerStartRestartGroup, i4 & 7168);
            function07 = function04;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            modifier2 = modifier;
            i3 = i;
            function05 = function02;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            TutorialSelectionScreenKt$$ExternalSyntheticLambda2 tutorialSelectionScreenKt$$ExternalSyntheticLambda2 = new TutorialSelectionScreenKt$$ExternalSyntheticLambda2(3);
            tutorialSelectionScreenKt$$ExternalSyntheticLambda2.f$0 = function0;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda2.f$1 = function05;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda2.f$2 = function06;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda2.f$3 = function07;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda2.f$4 = screen;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda2.f$5 = modifier2;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda2.f$6 = i3;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(tutorialSelectionScreenKt$$ExternalSyntheticLambda2);
        }
    }

    public static final void HorizontalCompactSelectionButtons(Function0 function0, Function0 function02, Function0 function03, Function0 function04, Screen screen, Modifier modifier, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1003266553);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function02) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function03) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function04) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changed(screen.ordinal()) ? FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? 131072 : OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
        }
        if (composerStartRestartGroup.shouldExecute((74899 & i2) != 74898, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1003266553, i2, -1, "com.android.systemui.touchpad.tutorial.ui.composable.HorizontalCompactSelectionButtons (TutorialSelectionScreen.kt:224)");
            }
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.m384spacedBy0680j_4(Dp.m4514constructorimpl(16.0f)), Alignment.Companion.getCenterVertically(), composerStartRestartGroup, 54);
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
            ChangeSize$$ExternalSyntheticOutline0.m(companion, composerM2598constructorimpl, measurePolicyRowMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
            Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
            FourTutorialButtons(function0, function02, function03, function04, screen, SizeKt.fillMaxSize$default(RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.Companion, 1.0f, false, 2, null), 0.0f, 1, null), composerStartRestartGroup, 65534 & i2);
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            TutorialSelectionScreenKt$$ExternalSyntheticLambda2 tutorialSelectionScreenKt$$ExternalSyntheticLambda2 = new TutorialSelectionScreenKt$$ExternalSyntheticLambda2(0);
            tutorialSelectionScreenKt$$ExternalSyntheticLambda2.f$0 = function0;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda2.f$1 = function02;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda2.f$2 = function03;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda2.f$3 = function04;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda2.f$4 = screen;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda2.f$5 = modifier;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda2.f$6 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(tutorialSelectionScreenKt$$ExternalSyntheticLambda2);
        }
    }

    public static final void HorizontalSelectionButtons(Function0 function0, Function0 function02, Function0 function03, Function0 function04, Screen screen, Modifier modifier, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-253169382);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function02) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function03) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function04) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changed(screen.ordinal()) ? FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? 131072 : OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
        }
        if (composerStartRestartGroup.shouldExecute((74899 & i2) != 74898, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-253169382, i2, -1, "com.android.systemui.touchpad.tutorial.ui.composable.HorizontalSelectionButtons (TutorialSelectionScreen.kt:136)");
            }
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composerStartRestartGroup, 0);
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
            TwoByTwoTutorialButtons(function0, function02, function03, function04, screen, SizeKt.fillMaxSize$default(ColumnScope.weight$default(ColumnScopeInstance.INSTANCE, Modifier.Companion, 1.0f, false, 2, null), 0.0f, 1, null), composerStartRestartGroup, 65534 & i2);
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            TutorialSelectionScreenKt$$ExternalSyntheticLambda2 tutorialSelectionScreenKt$$ExternalSyntheticLambda2 = new TutorialSelectionScreenKt$$ExternalSyntheticLambda2(2);
            tutorialSelectionScreenKt$$ExternalSyntheticLambda2.f$0 = function0;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda2.f$1 = function02;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda2.f$2 = function03;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda2.f$3 = function04;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda2.f$4 = screen;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda2.f$5 = modifier;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda2.f$6 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(tutorialSelectionScreenKt$$ExternalSyntheticLambda2);
        }
    }

    /* renamed from: TutorialButton-D_bmR2Q, reason: not valid java name */
    public static final void m6884TutorialButtonD_bmR2Q(String str, ImageVector imageVector, long j, Function0 function0, long j2, Modifier modifier, Composer composer, int i) {
        int i2;
        Function0 function02 = function0;
        Modifier modifier2 = modifier;
        Composer composerStartRestartGroup = composer.startRestartGroup(7579216);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(imageVector) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(j) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function02) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changed(j2) ? FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier2) ? 131072 : OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
        }
        if (composerStartRestartGroup.shouldExecute((74899 & i2) != 74898, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(7579216, i2, -1, "com.android.systemui.touchpad.tutorial.ui.composable.TutorialButton (TutorialSelectionScreen.kt:330)");
            }
            RoundedCornerShape roundedCornerShapeM637RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m637RoundedCornerShape0680j_4(Dp.m4514constructorimpl(16.0f));
            int i3 = i2 >> 12;
            ButtonColors buttonColorsM1092buttonColorsro_MJ88 = ButtonDefaults.INSTANCE.m1092buttonColorsro_MJ88(j2, 0L, 0L, 0L, composerStartRestartGroup, i3 & 14, 14);
            TutorialSelectionScreenKt$$ExternalSyntheticLambda7 tutorialSelectionScreenKt$$ExternalSyntheticLambda7 = new TutorialSelectionScreenKt$$ExternalSyntheticLambda7();
            tutorialSelectionScreenKt$$ExternalSyntheticLambda7.f$0 = imageVector;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda7.f$1 = j;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda7.f$2 = str;
            VarHandle.storeStoreFence();
            function02 = function0;
            modifier2 = modifier;
            ButtonKt.Button(function02, modifier2, false, (Shape) roundedCornerShapeM637RoundedCornerShape0680j_4, buttonColorsM1092buttonColorsro_MJ88, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, (Function3) ComposableLambdaKt.rememberComposableLambda(1643154528, true, tutorialSelectionScreenKt$$ExternalSyntheticLambda7, composerStartRestartGroup, 54), composerStartRestartGroup, ((i2 >> 9) & 14) | 805306368 | (i3 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT), 484);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            TutorialSelectionScreenKt$$ExternalSyntheticLambda8 tutorialSelectionScreenKt$$ExternalSyntheticLambda8 = new TutorialSelectionScreenKt$$ExternalSyntheticLambda8();
            tutorialSelectionScreenKt$$ExternalSyntheticLambda8.f$0 = str;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda8.f$1 = imageVector;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda8.f$2 = j;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda8.f$3 = function02;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda8.f$4 = j2;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda8.f$5 = modifier2;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda8.f$6 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(tutorialSelectionScreenKt$$ExternalSyntheticLambda8);
        }
    }

    public static final void TutorialSelectionScreen(Function0 function0, Function0 function02, Function0 function03, Function0 function04, Function0 function05, Screen screen, Composer composer, int i) {
        int i2;
        Function0 function06;
        Function0 function07;
        Function0 function08;
        Function0 function09;
        Object obj = function05;
        Composer composerStartRestartGroup = composer.startRestartGroup(102176832);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function02) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function03) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function04) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(obj) ? FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changed(screen.ordinal()) ? 131072 : OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
        }
        int i3 = i2;
        if (composerStartRestartGroup.shouldExecute((74899 & i3) != 74898, i3 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(102176832, i3, -1, "com.android.systemui.touchpad.tutorial.ui.composable.TutorialSelectionScreen (TutorialSelectionScreen.kt:69)");
            }
            Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
            Modifier.Companion companion = Modifier.Companion;
            Modifier modifierSafeDrawingPadding = WindowInsetsPadding_androidKt.safeDrawingPadding(SizeKt.fillMaxSize$default(BackgroundKt.m138backgroundbw27NRU(companion, MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m1191getSurfaceContainer0d7_KjU(), RectangleShapeKt.getRectangleShape()), 0.0f, 1, null));
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new TutorialSelectionScreenKt$$ExternalSyntheticLambda0();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Modifier modifierPointerInteropFilter = PointerInteropFilter_androidKt.pointerInteropFilter(modifierSafeDrawingPadding, null, (Function1) objRememberedValue);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(center, Alignment.Companion.getStart(), composerStartRestartGroup, 6);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierPointerInteropFilter);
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
            ChangeSize$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl, measurePolicyColumnMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
            Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            boolean zHasCompactWindowSize = ShortcutHelperUtilsKt.hasCompactWindowSize(composerStartRestartGroup, 0);
            float fM4514constructorimpl = Dp.m4514constructorimpl(zHasCompactWindowSize ? 24.0f : 48.0f);
            if (((Configuration) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.getLocalConfiguration())).orientation == 2) {
                composerStartRestartGroup.startReplaceGroup(880684234);
                if (zHasCompactWindowSize) {
                    composerStartRestartGroup.startReplaceGroup(-802873525);
                    HorizontalCompactSelectionButtons(function0, function02, function03, function04, screen, PaddingKt.m464padding3ABfNKs(ColumnScope.weight$default(columnScopeInstance, companion, 1.0f, false, 2, null), fM4514constructorimpl), composerStartRestartGroup, (57344 & (i3 >> 3)) | (i3 & 8190));
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-802856796);
                    HorizontalSelectionButtons(function0, function02, function03, function04, screen, PaddingKt.m464padding3ABfNKs(ColumnScope.weight$default(columnScopeInstance, companion, 1.0f, false, 2, null), fM4514constructorimpl), composerStartRestartGroup, (i3 & 8190) | ((i3 >> 3) & 57344));
                    composerStartRestartGroup.endReplaceGroup();
                }
                composerStartRestartGroup.endReplaceGroup();
                function06 = function0;
                function07 = function02;
                function08 = function03;
                function09 = function04;
            } else {
                composerStartRestartGroup.startReplaceGroup(881748092);
                VerticalSelectionButtons(function0, function02, function03, function04, screen, PaddingKt.m464padding3ABfNKs(ColumnScope.weight$default(columnScopeInstance, companion, 1.0f, false, 2, null), fM4514constructorimpl), composerStartRestartGroup, (i3 & 8190) | ((i3 >> 3) & 57344));
                function06 = function0;
                function07 = function02;
                function08 = function03;
                function09 = function04;
                composerStartRestartGroup.endReplaceGroup();
            }
            TutorialComponentsKt.DoneButton(function05, PaddingKt.m467paddingqDBjuR0(companion, fM4514constructorimpl, Dp.m4514constructorimpl(0.0f), fM4514constructorimpl, Dp.m4514constructorimpl(32.0f)), false, false, composerStartRestartGroup, (i3 >> 12) & 14, 12);
            obj = function05;
            composerStartRestartGroup = composerStartRestartGroup;
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            function06 = function0;
            function07 = function02;
            function08 = function03;
            function09 = function04;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            TutorialSelectionScreenKt$$ExternalSyntheticLambda2 tutorialSelectionScreenKt$$ExternalSyntheticLambda2 = new TutorialSelectionScreenKt$$ExternalSyntheticLambda2(5);
            tutorialSelectionScreenKt$$ExternalSyntheticLambda2.f$0 = function06;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda2.f$1 = function07;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda2.f$2 = function08;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda2.f$3 = function09;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda2.f$5 = obj;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda2.f$4 = screen;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda2.f$6 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(tutorialSelectionScreenKt$$ExternalSyntheticLambda2);
        }
    }

    public static final void TwoByTwoTutorialButtons(Function0 function0, Function0 function02, Function0 function03, Function0 function04, Screen screen, Modifier modifier, Composer composer, int i) {
        int i2;
        Modifier modifier2;
        FocusRequester focusRequester;
        Function0 function05 = function03;
        Function0 function06 = function04;
        Composer composerStartRestartGroup = composer.startRestartGroup(778581663);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function02) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function05) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function06) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changed(screen.ordinal()) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? 131072 : OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
        }
        if (composerStartRestartGroup.shouldExecute((74899 & i2) != 74898, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(778581663, i2, -1, "com.android.systemui.touchpad.tutorial.ui.composable.TwoByTwoTutorialButtons (TutorialSelectionScreen.kt:157)");
            }
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.Companion;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = CoreTextFieldKt$$ExternalSyntheticOutline0.m(composerStartRestartGroup);
            }
            FocusRequester focusRequester2 = (FocusRequester) objRememberedValue;
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = CoreTextFieldKt$$ExternalSyntheticOutline0.m(composerStartRestartGroup);
            }
            FocusRequester focusRequester3 = (FocusRequester) objRememberedValue2;
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == companion.getEmpty()) {
                objRememberedValue3 = CoreTextFieldKt$$ExternalSyntheticOutline0.m(composerStartRestartGroup);
            }
            FocusRequester focusRequester4 = (FocusRequester) objRememberedValue3;
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == companion.getEmpty()) {
                objRememberedValue4 = CoreTextFieldKt$$ExternalSyntheticOutline0.m(composerStartRestartGroup);
            }
            FocusRequester focusRequester5 = (FocusRequester) objRememberedValue4;
            Unit unit = Unit.INSTANCE;
            boolean z = (57344 & i2) == 16384;
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue5 == companion.getEmpty()) {
                objRememberedValue5 = new TutorialSelectionScreenKt$TwoByTwoTutorialButtons$1$1(screen, focusRequester2, focusRequester3, focusRequester4, focusRequester5, null);
                focusRequester = focusRequester2;
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            } else {
                focusRequester = focusRequester2;
            }
            EffectsKt.LaunchedEffect(unit, (Function2) objRememberedValue5, composerStartRestartGroup, 6);
            Modifier.Companion companion2 = Modifier.Companion;
            Arrangement arrangement = Arrangement.INSTANCE;
            Arrangement.Vertical top = arrangement.getTop();
            Alignment.Companion companion3 = Alignment.Companion;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(top, companion3.getStart(), composerStartRestartGroup, 0);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion2);
            ComposeUiNode.Companion companion4 = ComposeUiNode.Companion;
            Function0 constructor = companion4.getConstructor();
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
            ChangeSize$$ExternalSyntheticOutline0.m(companion4, composerM2598constructorimpl, measurePolicyColumnMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
            Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion4, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            Modifier modifierWeight$default = ColumnScope.weight$default(columnScopeInstance, companion2, 1.0f, false, 2, null);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement.getStart(), companion3.getTop(), composerStartRestartGroup, 0);
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWeight$default);
            Function0 constructor2 = companion4.getConstructor();
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
                throw null;
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM2598constructorimpl2 = Updater.m2598constructorimpl(composerStartRestartGroup);
            ChangeSize$$ExternalSyntheticOutline0.m(companion4, composerM2598constructorimpl2, measurePolicyRowMeasurePolicy, composerM2598constructorimpl2, currentCompositionLocalMap2);
            Updater.m2602setimpl(composerM2598constructorimpl2, modifierMaterializeModifier2, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion4, composerM2598constructorimpl2, Integer.valueOf(iHashCode2), composerM2598constructorimpl2));
            String strStringResource = StringResources_androidKt.stringResource(R.string.touchpad_tutorial_home_gesture_button, composerStartRestartGroup, 0);
            ImageVector.Companion companion5 = ImageVector.Companion;
            ImageVector imageVectorVectorResource = VectorResources_androidKt.vectorResource(companion5, R.drawable.touchpad_tutorial_home_icon, composerStartRestartGroup, 6);
            MaterialTheme materialTheme = MaterialTheme.INSTANCE;
            int i3 = i2;
            m6884TutorialButtonD_bmR2Q(strStringResource, imageVectorVectorResource, materialTheme.getColorScheme(composerStartRestartGroup, 0).m1164getOnPrimary0d7_KjU(), function02, materialTheme.getColorScheme(composerStartRestartGroup, 0).m1180getPrimary0d7_KjU(), SizeKt.fillMaxSize$default(FocusableKt.focusable$default(FocusRequesterModifierKt.focusRequester(modifier, focusRequester), false, null, 3), 0.0f, 1, null), composerStartRestartGroup, (i2 << 6) & 7168);
            composerStartRestartGroup = composerStartRestartGroup;
            SpacerKt.Spacer(SizeKt.m504size3ABfNKs(companion2, Dp.m4514constructorimpl(16.0f)), composerStartRestartGroup, 6);
            modifier2 = modifier;
            m6884TutorialButtonD_bmR2Q(StringResources_androidKt.stringResource(R.string.touchpad_tutorial_back_gesture_button, composerStartRestartGroup, 0), ArrowBackKt.getArrowBack(Icons.AutoMirrored.Outlined.INSTANCE), materialTheme.getColorScheme(composerStartRestartGroup, 0).m1174getOnTertiary0d7_KjU(), function0, materialTheme.getColorScheme(composerStartRestartGroup, 0).m1199getTertiary0d7_KjU(), SizeKt.fillMaxSize$default(FocusableKt.focusable$default(FocusRequesterModifierKt.focusRequester(modifier, focusRequester3), false, null, 3), 0.0f, 1, null), composerStartRestartGroup, (i3 << 9) & 7168);
            composerStartRestartGroup.endNode();
            SpacerKt.Spacer(SizeKt.m504size3ABfNKs(companion2, Dp.m4514constructorimpl(16.0f)), composerStartRestartGroup, 6);
            Modifier modifierWeight$default2 = ColumnScope.weight$default(columnScopeInstance, companion2, 1.0f, false, 2, null);
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(arrangement.getStart(), companion3.getTop(), composerStartRestartGroup, 0);
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWeight$default2);
            Function0 constructor3 = companion4.getConstructor();
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
                throw null;
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor3);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM2598constructorimpl3 = Updater.m2598constructorimpl(composerStartRestartGroup);
            ChangeSize$$ExternalSyntheticOutline0.m(companion4, composerM2598constructorimpl3, measurePolicyRowMeasurePolicy2, composerM2598constructorimpl3, currentCompositionLocalMap3);
            Updater.m2602setimpl(composerM2598constructorimpl3, modifierMaterializeModifier3, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion4, composerM2598constructorimpl3, Integer.valueOf(iHashCode3), composerM2598constructorimpl3));
            m6884TutorialButtonD_bmR2Q(StringResources_androidKt.stringResource(R.string.touchpad_tutorial_recent_apps_gesture_button, composerStartRestartGroup, 0), VectorResources_androidKt.vectorResource(companion5, R.drawable.touchpad_tutorial_recents_icon, composerStartRestartGroup, 6), materialTheme.getColorScheme(composerStartRestartGroup, 0).m1168getOnSecondary0d7_KjU(), function03, materialTheme.getColorScheme(composerStartRestartGroup, 0).m1185getSecondary0d7_KjU(), SizeKt.fillMaxSize$default(FocusableKt.focusable$default(FocusRequesterModifierKt.focusRequester(modifier2, focusRequester4), false, null, 3), 0.0f, 1, null), composerStartRestartGroup, (i3 << 3) & 7168);
            SpacerKt.Spacer(SizeKt.m504size3ABfNKs(companion2, Dp.m4514constructorimpl(16.0f)), composerStartRestartGroup, 6);
            function05 = function03;
            m6884TutorialButtonD_bmR2Q(StringResources_androidKt.stringResource(R.string.touchpad_tutorial_switch_apps_gesture_button, composerStartRestartGroup, 0), VectorResources_androidKt.vectorResource(companion5, R.drawable.touchpad_tutorial_apps_icon, composerStartRestartGroup, 6), materialTheme.getColorScheme(composerStartRestartGroup, 0).m1180getPrimary0d7_KjU(), function04, materialTheme.getColorScheme(composerStartRestartGroup, 0).m1164getOnPrimary0d7_KjU(), SizeKt.fillMaxSize$default(FocusableKt.focusable$default(FocusRequesterModifierKt.focusRequester(modifier2, focusRequester5), false, null, 3), 0.0f, 1, null), composerStartRestartGroup, i3 & 7168);
            function06 = function04;
            if (DropdownMenuItemMeasurePolicy$$ExternalSyntheticOutline0.m(composerStartRestartGroup)) {
                ComposerKt.traceEventEnd();
            }
        } else {
            modifier2 = modifier;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            TutorialSelectionScreenKt$$ExternalSyntheticLambda2 tutorialSelectionScreenKt$$ExternalSyntheticLambda2 = new TutorialSelectionScreenKt$$ExternalSyntheticLambda2(4);
            tutorialSelectionScreenKt$$ExternalSyntheticLambda2.f$0 = function0;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda2.f$1 = function02;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda2.f$2 = function05;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda2.f$3 = function06;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda2.f$4 = screen;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda2.f$5 = modifier2;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda2.f$6 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(tutorialSelectionScreenKt$$ExternalSyntheticLambda2);
        }
    }

    public static final void VerticalSelectionButtons(Function0 function0, Function0 function02, Function0 function03, Function0 function04, Screen screen, Modifier modifier, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(97284716);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function02) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function03) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function04) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changed(screen.ordinal()) ? FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? 131072 : OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
        }
        if (composerStartRestartGroup.shouldExecute((74899 & i2) != 74898, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(97284716, i2, -1, "com.android.systemui.touchpad.tutorial.ui.composable.VerticalSelectionButtons (TutorialSelectionScreen.kt:249)");
            }
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.m384spacedBy0680j_4(Dp.m4514constructorimpl(16.0f)), Alignment.Companion.getCenterHorizontally(), composerStartRestartGroup, 54);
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
            FourTutorialButtons(function0, function02, function03, function04, screen, SizeKt.fillMaxSize$default(ColumnScope.weight$default(ColumnScopeInstance.INSTANCE, Modifier.Companion, 1.0f, false, 2, null), 0.0f, 1, null), composerStartRestartGroup, 65534 & i2);
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            TutorialSelectionScreenKt$$ExternalSyntheticLambda2 tutorialSelectionScreenKt$$ExternalSyntheticLambda2 = new TutorialSelectionScreenKt$$ExternalSyntheticLambda2(1);
            tutorialSelectionScreenKt$$ExternalSyntheticLambda2.f$0 = function0;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda2.f$1 = function02;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda2.f$2 = function03;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda2.f$3 = function04;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda2.f$4 = screen;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda2.f$5 = modifier;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda2.f$6 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(tutorialSelectionScreenKt$$ExternalSyntheticLambda2);
        }
    }
}
