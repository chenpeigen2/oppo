package com.android.systemui.keyboard.shortcut.ui.composable;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.CoreTextFieldKt$$ExternalSyntheticOutline0;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.AddKt;
import androidx.compose.material.icons.filled.ErrorOutlineKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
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
import androidx.compose.ui.focus.FocusPropertiesKt;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.FocusRequesterModifierKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.android.compose.ui.graphics.painter.DrawablePainterKt;
import com.android.systemui.R;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutKey;
import com.android.systemui.keyboard.shortcut.ui.model.ShortcutCustomizationUiState;
import com.heytap.accessory.constant.AFConstants;
import com.heytap.accessory.constant.FastPairConstants;
import com.oplus.transition.OplusAnimationController;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class ShortcutCustomizerKt {
    public static final void ActionKeyContainer(ShortcutKey.Icon.ResIdIcon resIdIcon, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1727261028);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(resIdIcon) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1727261028, i2, -1, "com.android.systemui.keyboard.shortcut.ui.composable.ActionKeyContainer (ShortcutCustomizer.kt:462)");
            }
            Modifier modifierM464padding3ABfNKs = PaddingKt.m464padding3ABfNKs(BackgroundKt.m138backgroundbw27NRU(SizeKt.m508sizeInqDBjuR0$default(Modifier.Companion, Dp.m4514constructorimpl(105.0f), Dp.m4514constructorimpl(48.0f), 0.0f, 0.0f, 12), MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m1189getSurface0d7_KjU(), RoundedCornerShapeKt.m637RoundedCornerShape0680j_4(Dp.m4514constructorimpl(16.0f))), Dp.m4514constructorimpl(12.0f));
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.m384spacedBy0680j_4(Dp.m4514constructorimpl(8.0f)), Alignment.Companion.getCenterVertically(), composerStartRestartGroup, 54);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM464padding3ABfNKs);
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
            ActionKeyIcon(resIdIcon, composerStartRestartGroup, i2 & 14);
            ActionKeyText(composerStartRestartGroup, 0);
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutCustomizerKt$$ExternalSyntheticLambda27 shortcutCustomizerKt$$ExternalSyntheticLambda27 = new ShortcutCustomizerKt$$ExternalSyntheticLambda27(0);
            shortcutCustomizerKt$$ExternalSyntheticLambda27.f$0 = resIdIcon;
            shortcutCustomizerKt$$ExternalSyntheticLambda27.f$1 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutCustomizerKt$$ExternalSyntheticLambda27);
        }
    }

    public static final void ActionKeyIcon(ShortcutKey.Icon.ResIdIcon resIdIcon, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(651355030);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(resIdIcon) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(651355030, i2, -1, "com.android.systemui.keyboard.shortcut.ui.composable.ActionKeyIcon (ShortcutCustomizer.kt:492)");
            }
            IconKt.m1371Iconww6aTOc(PainterResources_androidKt.painterResource(resIdIcon.getDrawableResId(), composerStartRestartGroup, 0), StringResources_androidKt.stringResource(R.string.shortcut_helper_content_description_meta_key, composerStartRestartGroup, 0), SizeKt.wrapContentSize$default(SizeKt.m504size3ABfNKs(Modifier.Companion, Dp.m4514constructorimpl(24.0f)), Alignment.Companion.getCenter(), false, 2, null), 0L, composerStartRestartGroup, 392, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutCustomizerKt$$ExternalSyntheticLambda27 shortcutCustomizerKt$$ExternalSyntheticLambda27 = new ShortcutCustomizerKt$$ExternalSyntheticLambda27(1);
            shortcutCustomizerKt$$ExternalSyntheticLambda27.f$0 = resIdIcon;
            shortcutCustomizerKt$$ExternalSyntheticLambda27.f$1 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutCustomizerKt$$ExternalSyntheticLambda27);
        }
    }

    public static final void ActionKeyText(Composer composer, int i) {
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1191875402);
        if (composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1191875402, i, -1, "com.android.systemui.keyboard.shortcut.ui.composable.ActionKeyText (ShortcutCustomizer.kt:480)");
            }
            String strStringResource = StringResources_androidKt.stringResource(R.string.shortcut_helper_customizer_action_key_text, composerStartRestartGroup, 0);
            MaterialTheme materialTheme = MaterialTheme.INSTANCE;
            composer2 = composerStartRestartGroup;
            TextKt.m1734TextNvy7gAk(strStringResource, SizeKt.wrapContentSize$default(Modifier.Companion, Alignment.Companion.getCenter(), false, 2, null), materialTheme.getColorScheme(composerStartRestartGroup, 0).m1172getOnSurface0d7_KjU(), null, TextUnitKt.getSp(16), null, null, null, 0L, null, null, TextUnitKt.getSp(24), 0, false, 0, 0, null, materialTheme.getTypography(composerStartRestartGroup, 0).getTitleMedium(), composer2, 24624, 48, 129000);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutCustomizerKt$$ExternalSyntheticLambda26 shortcutCustomizerKt$$ExternalSyntheticLambda26 = new ShortcutCustomizerKt$$ExternalSyntheticLambda26(3);
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutCustomizerKt$$ExternalSyntheticLambda26);
        }
    }

    public static final void AddShortcutDialog(Modifier modifier, ShortcutCustomizationUiState.AddShortcutDialog addShortcutDialog, Function1 function1, Function0 function0, Function0 function02, Function0 function03, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1139858084);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(addShortcutDialog) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function02) ? FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function03) ? 131072 : OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
        }
        int i3 = 0;
        if (composerStartRestartGroup.shouldExecute((74899 & i2) != 74898, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1139858084, i2, -1, "com.android.systemui.keyboard.shortcut.ui.composable.AddShortcutDialog (ShortcutCustomizer.kt:123)");
            }
            ShortcutCustomizerKt$$ExternalSyntheticLambda3 shortcutCustomizerKt$$ExternalSyntheticLambda3 = new ShortcutCustomizerKt$$ExternalSyntheticLambda3(i3);
            shortcutCustomizerKt$$ExternalSyntheticLambda3.f$0 = modifier;
            shortcutCustomizerKt$$ExternalSyntheticLambda3.f$1 = addShortcutDialog;
            shortcutCustomizerKt$$ExternalSyntheticLambda3.f$2 = function1;
            shortcutCustomizerKt$$ExternalSyntheticLambda3.f$3 = function02;
            shortcutCustomizerKt$$ExternalSyntheticLambda3.f$4 = function03;
            shortcutCustomizerKt$$ExternalSyntheticLambda3.f$5 = function0;
            VarHandle.storeStoreFence();
            DialogSurface(ComposableLambdaKt.rememberComposableLambda(-1430624194, true, shortcutCustomizerKt$$ExternalSyntheticLambda3, composerStartRestartGroup, 54), composerStartRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutCustomizerKt$$ExternalSyntheticLambda4 shortcutCustomizerKt$$ExternalSyntheticLambda4 = new ShortcutCustomizerKt$$ExternalSyntheticLambda4(0);
            shortcutCustomizerKt$$ExternalSyntheticLambda4.f$0 = modifier;
            shortcutCustomizerKt$$ExternalSyntheticLambda4.f$1 = addShortcutDialog;
            shortcutCustomizerKt$$ExternalSyntheticLambda4.f$2 = function1;
            shortcutCustomizerKt$$ExternalSyntheticLambda4.f$3 = function0;
            shortcutCustomizerKt$$ExternalSyntheticLambda4.f$4 = function02;
            shortcutCustomizerKt$$ExternalSyntheticLambda4.f$5 = function03;
            shortcutCustomizerKt$$ExternalSyntheticLambda4.f$6 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutCustomizerKt$$ExternalSyntheticLambda4);
        }
    }

    public static final void ConfirmationDialog(Modifier modifier, String str, String str2, String str3, Function0 function0, Function0 function02, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(589201461);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(str2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changed(str3) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function02) ? 131072 : OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
        }
        int i3 = 1;
        if (composerStartRestartGroup.shouldExecute((74899 & i2) != 74898, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(589201461, i2, -1, "com.android.systemui.keyboard.shortcut.ui.composable.ConfirmationDialog (ShortcutCustomizer.kt:202)");
            }
            ShortcutCustomizerKt$$ExternalSyntheticLambda3 shortcutCustomizerKt$$ExternalSyntheticLambda3 = new ShortcutCustomizerKt$$ExternalSyntheticLambda3(i3);
            shortcutCustomizerKt$$ExternalSyntheticLambda3.f$0 = modifier;
            shortcutCustomizerKt$$ExternalSyntheticLambda3.f$1 = str;
            shortcutCustomizerKt$$ExternalSyntheticLambda3.f$2 = str2;
            shortcutCustomizerKt$$ExternalSyntheticLambda3.f$3 = function02;
            shortcutCustomizerKt$$ExternalSyntheticLambda3.f$4 = function0;
            shortcutCustomizerKt$$ExternalSyntheticLambda3.f$5 = str3;
            VarHandle.storeStoreFence();
            DialogSurface(ComposableLambdaKt.rememberComposableLambda(1373274575, true, shortcutCustomizerKt$$ExternalSyntheticLambda3, composerStartRestartGroup, 54), composerStartRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutCustomizerKt$$ExternalSyntheticLambda4 shortcutCustomizerKt$$ExternalSyntheticLambda4 = new ShortcutCustomizerKt$$ExternalSyntheticLambda4(1);
            shortcutCustomizerKt$$ExternalSyntheticLambda4.f$0 = modifier;
            shortcutCustomizerKt$$ExternalSyntheticLambda4.f$1 = str;
            shortcutCustomizerKt$$ExternalSyntheticLambda4.f$2 = str2;
            shortcutCustomizerKt$$ExternalSyntheticLambda4.f$5 = str3;
            shortcutCustomizerKt$$ExternalSyntheticLambda4.f$3 = function0;
            shortcutCustomizerKt$$ExternalSyntheticLambda4.f$4 = function02;
            shortcutCustomizerKt$$ExternalSyntheticLambda4.f$6 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutCustomizerKt$$ExternalSyntheticLambda4);
        }
    }

    public static final void DeleteShortcutDialog(Modifier modifier, Function0 function0, Function0 function02, Composer composer, int i) {
        int i2;
        Modifier modifier2;
        Function0 function03;
        Function0 function04;
        Composer composerStartRestartGroup = composer.startRestartGroup(577732870);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function02) ? 256 : 128;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(577732870, i2, -1, "com.android.systemui.keyboard.shortcut.ui.composable.DeleteShortcutDialog (ShortcutCustomizer.kt:163)");
            }
            modifier2 = modifier;
            function03 = function0;
            function04 = function02;
            ConfirmationDialog(modifier2, StringResources_androidKt.stringResource(R.string.shortcut_customize_mode_remove_shortcut_dialog_title, composerStartRestartGroup, 0), StringResources_androidKt.stringResource(R.string.shortcut_customize_mode_remove_shortcut_description, composerStartRestartGroup, 0), StringResources_androidKt.stringResource(R.string.shortcut_helper_customize_dialog_remove_button_label, composerStartRestartGroup, 0), function04, function03, composerStartRestartGroup, (i2 & 14) | (57344 & (i2 << 6)) | ((i2 << 12) & 458752));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            modifier2 = modifier;
            function03 = function0;
            function04 = function02;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutCustomizerKt$$ExternalSyntheticLambda1 shortcutCustomizerKt$$ExternalSyntheticLambda1 = new ShortcutCustomizerKt$$ExternalSyntheticLambda1(0);
            shortcutCustomizerKt$$ExternalSyntheticLambda1.f$0 = modifier2;
            shortcutCustomizerKt$$ExternalSyntheticLambda1.f$1 = function03;
            shortcutCustomizerKt$$ExternalSyntheticLambda1.f$2 = function04;
            shortcutCustomizerKt$$ExternalSyntheticLambda1.f$3 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutCustomizerKt$$ExternalSyntheticLambda1);
        }
    }

    public static final void Description(Composer composer, int i, String str) {
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(2071251211);
        int i2 = i | (composerStartRestartGroup.changed(str) ? 4 : 2);
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2071251211, i2, -1, "com.android.systemui.keyboard.shortcut.ui.composable.Description (ShortcutCustomizer.kt:433)");
            }
            MaterialTheme materialTheme = MaterialTheme.INSTANCE;
            composer2 = composerStartRestartGroup;
            TextKt.m1734TextNvy7gAk(str, SizeKt.wrapContentSize$default(SizeKt.m509width3ABfNKs(PaddingKt.m468paddingqDBjuR0$default(Modifier.Companion, Dp.m4514constructorimpl(24.0f), Dp.m4514constructorimpl(24.0f), Dp.m4514constructorimpl(24.0f), 0.0f, 8, null), Dp.m4514constructorimpl(316.0f)), Alignment.Companion.getCenter(), false, 2, null), materialTheme.getColorScheme(composerStartRestartGroup, 0).m1173getOnSurfaceVariant0d7_KjU(), null, 0L, null, null, null, 0L, null, TextAlign.m4450boximpl(TextAlign.Companion.m4452getCentere0LSkKk()), 0L, 0, false, 0, 0, null, materialTheme.getTypography(composerStartRestartGroup, 0).getBodyMedium(), composer2, i2 & 14, 0, 130040);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutCustomizerKt$$ExternalSyntheticLambda6 shortcutCustomizerKt$$ExternalSyntheticLambda6 = new ShortcutCustomizerKt$$ExternalSyntheticLambda6(2);
            shortcutCustomizerKt$$ExternalSyntheticLambda6.f$0 = str;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutCustomizerKt$$ExternalSyntheticLambda6);
        }
    }

    public static final void DialogButtons(Function0 function0, boolean z, Function0 function02, String str, Composer composer, int i, int i2) {
        boolean z2;
        int i3;
        Function0 function03;
        String str2;
        boolean z3;
        int i4;
        Composer composerStartRestartGroup = composer.startRestartGroup(311494300);
        int i5 = i | (composerStartRestartGroup.changedInstance(function0) ? 4 : 2);
        int i6 = i2 & 2;
        if (i6 != 0) {
            i3 = i5 | 48;
            z2 = z;
        } else {
            z2 = z;
            i3 = i5 | (composerStartRestartGroup.changed(z2) ? 32 : 16);
        }
        int i7 = i3 | (composerStartRestartGroup.changedInstance(function02) ? 256 : 128) | (composerStartRestartGroup.changed(str) ? 2048 : 1024);
        if (composerStartRestartGroup.shouldExecute((i7 & 1171) != 1170, i7 & 1)) {
            boolean z4 = i6 != 0 ? true : z2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(311494300, i7, -1, "com.android.systemui.keyboard.shortcut.ui.composable.DialogButtons (ShortcutCustomizer.kt:222)");
            }
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.Companion;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = CoreTextFieldKt$$ExternalSyntheticOutline0.m(composerStartRestartGroup);
            }
            FocusRequester focusRequester = (FocusRequester) objRememberedValue;
            Unit unit = Unit.INSTANCE;
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = new ShortcutCustomizerKt$DialogButtons$1$1(focusRequester, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            EffectsKt.LaunchedEffect(unit, (Function2) objRememberedValue2, composerStartRestartGroup, 6);
            Modifier.Companion companion2 = Modifier.Companion;
            Modifier modifierM508sizeInqDBjuR0$default = SizeKt.m508sizeInqDBjuR0$default(PaddingKt.m468paddingqDBjuR0$default(companion2, Dp.m4514constructorimpl(24.0f), Dp.m4514constructorimpl(24.0f), Dp.m4514constructorimpl(24.0f), 0.0f, 8, null), Dp.m4514constructorimpl(316.0f), Dp.m4514constructorimpl(48.0f), 0.0f, 0.0f, 12);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getEnd(), Alignment.Companion.getBottom(), composerStartRestartGroup, 54);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM508sizeInqDBjuR0$default);
            ComposeUiNode.Companion companion3 = ComposeUiNode.Companion;
            Function0 constructor = companion3.getConstructor();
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
            ChangeSize$$ExternalSyntheticOutline0.m(companion3, composerM2598constructorimpl, measurePolicyRowMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
            Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion3, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
            RoundedCornerShape roundedCornerShapeM637RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m637RoundedCornerShape0680j_4(Dp.m4514constructorimpl(50.0f));
            long jM3027getTransparent0d7_KjU = Color.Companion.m3027getTransparent0d7_KjU();
            Modifier modifierM493heightInVpY3zN4$default = SizeKt.m493heightInVpY3zN4$default(companion2, Dp.m4514constructorimpl(40.0f), 0.0f, 2, null);
            MaterialTheme materialTheme = MaterialTheme.INSTANCE;
            SurfacesKt.m5926ShortcutHelperButton01TuoB8(function0, materialTheme.getColorScheme(composerStartRestartGroup, 0).m1180getPrimary0d7_KjU(), jM3027getTransparent0d7_KjU, modifierM493heightInVpY3zN4$default, roundedCornerShapeM637RoundedCornerShape0680j_4, null, StringResources_androidKt.stringResource(R.string.shortcut_helper_customize_dialog_cancel_button_label, composerStartRestartGroup, 0), 0.0f, 0.0f, false, BorderStrokeKt.m156BorderStrokecXLIe8U(Dp.m4514constructorimpl(1.0f), materialTheme.getColorScheme(composerStartRestartGroup, 0).m1179getOutlineVariant0d7_KjU()), null, composerStartRestartGroup, (i7 & 14) | 3456, 0, 2976);
            SpacerKt.Spacer(SizeKt.m509width3ABfNKs(companion2, Dp.m4514constructorimpl(8.0f)), composerStartRestartGroup, 6);
            Modifier modifierFocusRequester = FocusRequesterModifierKt.focusRequester(SizeKt.m493heightInVpY3zN4$default(companion2, Dp.m4514constructorimpl(40.0f), 0.0f, 2, null), focusRequester);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == companion.getEmpty()) {
                i4 = 0;
                objRememberedValue3 = new ShortcutCustomizerKt$$ExternalSyntheticLambda7(0);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            } else {
                i4 = 0;
            }
            Modifier modifierFocusProperties = FocusPropertiesKt.focusProperties(modifierFocusRequester, (Function1) objRememberedValue3);
            function03 = function02;
            str2 = str;
            z3 = z4;
            SurfacesKt.m5926ShortcutHelperButton01TuoB8(function03, materialTheme.getColorScheme(composerStartRestartGroup, i4).m1164getOnPrimary0d7_KjU(), materialTheme.getColorScheme(composerStartRestartGroup, i4).m1180getPrimary0d7_KjU(), modifierFocusProperties, null, null, str2, 0.0f, 0.0f, z3, null, null, composerStartRestartGroup, ((i7 >> 6) & 14) | ((i7 << 9) & 3670016) | ((i7 << 24) & 1879048192), 0, 3504);
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            function03 = function02;
            str2 = str;
            composerStartRestartGroup.skipToGroupEnd();
            z3 = z2;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutCustomizerKt$$ExternalSyntheticLambda8 shortcutCustomizerKt$$ExternalSyntheticLambda8 = new ShortcutCustomizerKt$$ExternalSyntheticLambda8();
            shortcutCustomizerKt$$ExternalSyntheticLambda8.f$0 = function0;
            shortcutCustomizerKt$$ExternalSyntheticLambda8.f$1 = z3;
            shortcutCustomizerKt$$ExternalSyntheticLambda8.f$2 = function03;
            shortcutCustomizerKt$$ExternalSyntheticLambda8.f$3 = str2;
            shortcutCustomizerKt$$ExternalSyntheticLambda8.f$5 = i2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutCustomizerKt$$ExternalSyntheticLambda8);
        }
    }

    public static final void DialogSurface(Function2 function2, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1328753052);
        if (composerStartRestartGroup.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1328753052, i, -1, "com.android.systemui.keyboard.shortcut.ui.composable.DialogSurface (ShortcutCustomizer.kt:111)");
            }
            long jM1192getSurfaceContainerHigh0d7_KjU = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m1192getSurfaceContainerHigh0d7_KjU();
            ShortcutCustomizerKt$$ExternalSyntheticLambda16 shortcutCustomizerKt$$ExternalSyntheticLambda16 = new ShortcutCustomizerKt$$ExternalSyntheticLambda16(0);
            shortcutCustomizerKt$$ExternalSyntheticLambda16.f$0 = function2;
            VarHandle.storeStoreFence();
            i2 = 1;
            SurfaceKt.m1638SurfaceT9BRK9s(null, null, jM1192getSurfaceContainerHigh0d7_KjU, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1490320031, true, shortcutCustomizerKt$$ExternalSyntheticLambda16, composerStartRestartGroup, 54), composerStartRestartGroup, 12582912, AFConstants.ACTION_DEVICE_HANDLE_RECONNECT_INTENT);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            i2 = 1;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutCustomizerKt$$ExternalSyntheticLambda16 shortcutCustomizerKt$$ExternalSyntheticLambda162 = new ShortcutCustomizerKt$$ExternalSyntheticLambda16(i2);
            shortcutCustomizerKt$$ExternalSyntheticLambda162.f$0 = function2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutCustomizerKt$$ExternalSyntheticLambda162);
        }
    }

    public static final void ErrorIcon(boolean z, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(135979139);
        int i2 = (composerStartRestartGroup.changed(z) ? 4 : 2) | i;
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(135979139, i2, -1, "com.android.systemui.keyboard.shortcut.ui.composable.ErrorIcon (ShortcutCustomizer.kt:338)");
            }
            if (z) {
                composerStartRestartGroup.startReplaceGroup(800462978);
                IconKt.m1372Iconww6aTOc(ErrorOutlineKt.getErrorOutline(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m504size3ABfNKs(Modifier.Companion, Dp.m4514constructorimpl(20.0f)), MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m1156getError0d7_KjU(), composerStartRestartGroup, 432, 0);
            } else {
                composerStartRestartGroup.startReplaceGroup(787547231);
            }
            composerStartRestartGroup.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutCustomizerKt$$ExternalSyntheticLambda13 shortcutCustomizerKt$$ExternalSyntheticLambda13 = new ShortcutCustomizerKt$$ExternalSyntheticLambda13(1);
            shortcutCustomizerKt$$ExternalSyntheticLambda13.f$0 = z;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutCustomizerKt$$ExternalSyntheticLambda13);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00ff  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void ErrorMessageContainer(androidx.compose.runtime.Composer r29, int r30, java.lang.String r31) {
        /*
            Method dump skipped, instructions count: 375
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyboard.shortcut.ui.composable.ShortcutCustomizerKt.ErrorMessageContainer(androidx.compose.runtime.Composer, int, java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x00b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void OutlinedInputField(kotlin.jvm.functions.Function2 r28, kotlin.jvm.functions.Function2 r29, kotlin.jvm.functions.Function2 r30, boolean r31, androidx.compose.ui.Modifier r32, java.lang.String r33, androidx.compose.runtime.Composer r34, int r35) {
        /*
            Method dump skipped, instructions count: 380
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyboard.shortcut.ui.composable.ShortcutCustomizerKt.OutlinedInputField(kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, boolean, androidx.compose.ui.Modifier, java.lang.String, androidx.compose.runtime.Composer, int):void");
    }

    public static final void PlusIconContainer(Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(228065582);
        if (composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(228065582, i, -1, "com.android.systemui.keyboard.shortcut.ui.composable.PlusIconContainer (ShortcutCustomizer.kt:501)");
            }
            IconKt.m1372Iconww6aTOc(AddKt.getAdd(Icons.INSTANCE.getDefault()), StringResources_androidKt.stringResource(R.string.shortcut_helper_content_description_plus_icon, composerStartRestartGroup, 0), SizeKt.wrapContentSize$default(SizeKt.m504size3ABfNKs(PaddingKt.m466paddingVpY3zN4$default(Modifier.Companion, 0.0f, Dp.m4514constructorimpl(12.0f), 1, null), Dp.m4514constructorimpl(24.0f)), Alignment.Companion.getCenter(), false, 2, null), MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m1172getOnSurface0d7_KjU(), composerStartRestartGroup, 384, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutCustomizerKt$$ExternalSyntheticLambda26 shortcutCustomizerKt$$ExternalSyntheticLambda26 = new ShortcutCustomizerKt$$ExternalSyntheticLambda26(0);
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutCustomizerKt$$ExternalSyntheticLambda26);
        }
    }

    public static final void PressKeyPrompt(Composer composer, int i) {
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-2922020);
        if (composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2922020, i, -1, "com.android.systemui.keyboard.shortcut.ui.composable.PressKeyPrompt (ShortcutCustomizer.kt:395)");
            }
            String strStringResource = StringResources_androidKt.stringResource(R.string.shortcut_helper_add_shortcut_dialog_placeholder, composerStartRestartGroup, 0);
            MaterialTheme materialTheme = MaterialTheme.INSTANCE;
            composer2 = composerStartRestartGroup;
            TextKt.m1734TextNvy7gAk(strStringResource, null, materialTheme.getColorScheme(composerStartRestartGroup, 0).m1173getOnSurfaceVariant0d7_KjU(), null, TextUnitKt.getSp(16), null, null, null, 0L, null, null, TextUnitKt.getSp(24), 0, false, 0, 0, null, materialTheme.getTypography(composerStartRestartGroup, 0).getTitleSmall(), composer2, 24576, 48, 129002);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutCustomizerKt$$ExternalSyntheticLambda26 shortcutCustomizerKt$$ExternalSyntheticLambda26 = new ShortcutCustomizerKt$$ExternalSyntheticLambda26(2);
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutCustomizerKt$$ExternalSyntheticLambda26);
        }
    }

    public static final void PressedKeysTextContainer(List list, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-210540932);
        int i2 = i | (composerStartRestartGroup.changedInstance(list) ? 4 : 2);
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-210540932, i2, -1, "com.android.systemui.keyboard.shortcut.ui.composable.PressedKeysTextContainer (ShortcutCustomizer.kt:350)");
            }
            Modifier.Companion companion = Modifier.Companion;
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new ShortcutCustomizerKt$$ExternalSyntheticLambda7(3);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Modifier modifierSemantics = SemanticsModifierKt.semantics(companion, false, (Function1) objRememberedValue);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.Companion.getCenterVertically(), composerStartRestartGroup, 48);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierSemantics);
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
            ChangeSize$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl, measurePolicyRowMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
            Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
            composerStartRestartGroup.startReplaceGroup(957266061);
            int i3 = 0;
            for (Object obj : list) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                    throw null;
                }
                ShortcutKey shortcutKey = (ShortcutKey) obj;
                if (i3 > 0) {
                    composerStartRestartGroup.startReplaceGroup(-1961577598);
                    ShortcutKeySeparator(composerStartRestartGroup, 0);
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1975015912);
                }
                composerStartRestartGroup.endReplaceGroup();
                if (shortcutKey instanceof ShortcutKey.Text) {
                    composerStartRestartGroup.startReplaceGroup(-1961482428);
                    ShortcutTextKey((ShortcutKey.Text) shortcutKey, composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    if (shortcutKey instanceof ShortcutKey.Icon) {
                        composerStartRestartGroup.startReplaceGroup(-1961396124);
                        ShortcutIconKey((ShortcutKey.Icon) shortcutKey, composerStartRestartGroup, 0);
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-1975015912);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                }
                i3 = i4;
            }
            if (ChangeSize$$ExternalSyntheticOutline0.m(composerStartRestartGroup)) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutCustomizerKt$$ExternalSyntheticLambda12 shortcutCustomizerKt$$ExternalSyntheticLambda12 = new ShortcutCustomizerKt$$ExternalSyntheticLambda12(1);
            shortcutCustomizerKt$$ExternalSyntheticLambda12.f$0 = list;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutCustomizerKt$$ExternalSyntheticLambda12);
        }
    }

    public static final void PromptShortcutModifier(Modifier modifier, ShortcutKey.Icon.ResIdIcon resIdIcon, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(1394548862);
        int i2 = i | (composerStartRestartGroup.changed(resIdIcon) ? 32 : 16);
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1394548862, i2, -1, "com.android.systemui.keyboard.shortcut.ui.composable.PromptShortcutModifier (ShortcutCustomizer.kt:450)");
            }
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.m384spacedBy0680j_4(Dp.m4514constructorimpl(2.0f)), Alignment.Companion.getCenterVertically(), composerStartRestartGroup, 54);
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
            ActionKeyContainer(resIdIcon, composerStartRestartGroup, (i2 >> 3) & 14);
            PlusIconContainer(composerStartRestartGroup, 0);
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutCustomizerKt$$ExternalSyntheticLambda15 shortcutCustomizerKt$$ExternalSyntheticLambda15 = new ShortcutCustomizerKt$$ExternalSyntheticLambda15();
            shortcutCustomizerKt$$ExternalSyntheticLambda15.f$0 = modifier;
            shortcutCustomizerKt$$ExternalSyntheticLambda15.f$1 = resIdIcon;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutCustomizerKt$$ExternalSyntheticLambda15);
        }
    }

    public static final void ResetShortcutDialog(Modifier modifier, Function0 function0, Function0 function02, Composer composer, int i) {
        int i2;
        Modifier modifier2;
        Function0 function03;
        Function0 function04;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1746108786);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function02) ? 256 : 128;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1746108786, i2, -1, "com.android.systemui.keyboard.shortcut.ui.composable.ResetShortcutDialog (ShortcutCustomizer.kt:181)");
            }
            modifier2 = modifier;
            function03 = function0;
            function04 = function02;
            ConfirmationDialog(modifier2, StringResources_androidKt.stringResource(R.string.shortcut_customize_mode_reset_shortcut_dialog_title, composerStartRestartGroup, 0), StringResources_androidKt.stringResource(R.string.shortcut_customize_mode_reset_shortcut_description, composerStartRestartGroup, 0), StringResources_androidKt.stringResource(R.string.shortcut_helper_customize_dialog_reset_button_label, composerStartRestartGroup, 0), function04, function03, composerStartRestartGroup, (i2 & 14) | (57344 & (i2 << 6)) | ((i2 << 12) & 458752));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            modifier2 = modifier;
            function03 = function0;
            function04 = function02;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutCustomizerKt$$ExternalSyntheticLambda1 shortcutCustomizerKt$$ExternalSyntheticLambda1 = new ShortcutCustomizerKt$$ExternalSyntheticLambda1(1);
            shortcutCustomizerKt$$ExternalSyntheticLambda1.f$0 = modifier2;
            shortcutCustomizerKt$$ExternalSyntheticLambda1.f$1 = function03;
            shortcutCustomizerKt$$ExternalSyntheticLambda1.f$2 = function04;
            shortcutCustomizerKt$$ExternalSyntheticLambda1.f$3 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutCustomizerKt$$ExternalSyntheticLambda1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0126  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void SelectedKeyCombinationContainer(boolean r24, kotlin.jvm.functions.Function1 r25, java.util.List r26, java.lang.String r27, kotlin.jvm.functions.Function0 r28, kotlin.jvm.functions.Function0 r29, androidx.compose.runtime.Composer r30, int r31) {
        /*
            Method dump skipped, instructions count: 453
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyboard.shortcut.ui.composable.ShortcutCustomizerKt.SelectedKeyCombinationContainer(boolean, kotlin.jvm.functions.Function1, java.util.List, java.lang.String, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:97:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void ShortcutCustomizationDialog(com.android.systemui.keyboard.shortcut.ui.model.ShortcutCustomizationUiState r17, androidx.compose.ui.Modifier r18, kotlin.jvm.functions.Function1 r19, kotlin.jvm.functions.Function0 r20, kotlin.jvm.functions.Function0 r21, kotlin.jvm.functions.Function0 r22, kotlin.jvm.functions.Function0 r23, kotlin.jvm.functions.Function0 r24, androidx.compose.runtime.Composer r25, int r26, int r27) {
        /*
            Method dump skipped, instructions count: 387
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyboard.shortcut.ui.composable.ShortcutCustomizerKt.ShortcutCustomizationDialog(com.android.systemui.keyboard.shortcut.ui.model.ShortcutCustomizationUiState, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final void ShortcutIconKey(ShortcutKey.Icon icon, Composer composer, int i) {
        Painter painterRememberDrawablePainter;
        Composer composerStartRestartGroup = composer.startRestartGroup(593238823);
        int i2 = (composerStartRestartGroup.changed(icon) ? 4 : 2) | i;
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(593238823, i2, -1, "com.android.systemui.keyboard.shortcut.ui.composable.ShortcutIconKey (ShortcutCustomizer.kt:381)");
            }
            if (icon instanceof ShortcutKey.Icon.ResIdIcon) {
                composerStartRestartGroup.startReplaceGroup(-1128136087);
                painterRememberDrawablePainter = PainterResources_androidKt.painterResource(((ShortcutKey.Icon.ResIdIcon) icon).getDrawableResId(), composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                if (!(icon instanceof ShortcutKey.Icon.DrawableIcon)) {
                    throw TextFieldImplKt$$ExternalSyntheticOutline0.m(composerStartRestartGroup, -1128137894);
                }
                composerStartRestartGroup.startReplaceGroup(-1128133289);
                painterRememberDrawablePainter = DrawablePainterKt.rememberDrawablePainter(((ShortcutKey.Icon.DrawableIcon) icon).getDrawable(), composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            }
            IconKt.m1371Iconww6aTOc(painterRememberDrawablePainter, (String) null, SizeKt.m491height3ABfNKs(Modifier.Companion, Dp.m4514constructorimpl(24.0f)), MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m1173getOnSurfaceVariant0d7_KjU(), composerStartRestartGroup, 440, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutCustomizerKt$$ExternalSyntheticLambda28 shortcutCustomizerKt$$ExternalSyntheticLambda28 = new ShortcutCustomizerKt$$ExternalSyntheticLambda28(1);
            shortcutCustomizerKt$$ExternalSyntheticLambda28.f$0 = icon;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutCustomizerKt$$ExternalSyntheticLambda28);
        }
    }

    public static final void ShortcutKeySeparator(Composer composer, int i) {
        Composer composer2;
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(878409576);
        if (composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(878409576, i, -1, "com.android.systemui.keyboard.shortcut.ui.composable.ShortcutKeySeparator (ShortcutCustomizer.kt:370)");
            }
            String strStringResource = StringResources_androidKt.stringResource(R.string.shortcut_helper_plus_symbol, composerStartRestartGroup, 0);
            MaterialTheme materialTheme = MaterialTheme.INSTANCE;
            TextStyle bodyLargeEmphasized = materialTheme.getTypography(composerStartRestartGroup, 0).getBodyLargeEmphasized();
            long sp = TextUnitKt.getSp(16);
            long sp2 = TextUnitKt.getSp(24);
            long jM1173getOnSurfaceVariant0d7_KjU = materialTheme.getColorScheme(composerStartRestartGroup, 0).m1173getOnSurfaceVariant0d7_KjU();
            i2 = 1;
            composer2 = composerStartRestartGroup;
            TextKt.m1734TextNvy7gAk(strStringResource, null, jM1173getOnSurfaceVariant0d7_KjU, null, sp, null, null, null, 0L, null, null, sp2, 0, false, 0, 0, null, bodyLargeEmphasized, composer2, 24576, 48, 129002);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            i2 = 1;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutCustomizerKt$$ExternalSyntheticLambda26 shortcutCustomizerKt$$ExternalSyntheticLambda26 = new ShortcutCustomizerKt$$ExternalSyntheticLambda26(i2);
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutCustomizerKt$$ExternalSyntheticLambda26);
        }
    }

    public static final void ShortcutTextKey(ShortcutKey.Text text, Composer composer, int i) {
        Composer composer2;
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1265083071);
        int i3 = i | (composerStartRestartGroup.changed(text) ? 4 : 2);
        if (composerStartRestartGroup.shouldExecute((i3 & 3) != 2, i3 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1265083071, i3, -1, "com.android.systemui.keyboard.shortcut.ui.composable.ShortcutTextKey (ShortcutCustomizer.kt:407)");
            }
            String value = text.getValue();
            MaterialTheme materialTheme = MaterialTheme.INSTANCE;
            i2 = 0;
            composer2 = composerStartRestartGroup;
            TextKt.m1734TextNvy7gAk(value, null, materialTheme.getColorScheme(composerStartRestartGroup, 0).m1173getOnSurfaceVariant0d7_KjU(), null, TextUnitKt.getSp(16), null, null, null, 0L, null, null, TextUnitKt.getSp(24), 0, false, 0, 0, null, materialTheme.getTypography(composerStartRestartGroup, 0).getBodyLargeEmphasized(), composer2, 24576, 48, 129002);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            i2 = 0;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutCustomizerKt$$ExternalSyntheticLambda28 shortcutCustomizerKt$$ExternalSyntheticLambda28 = new ShortcutCustomizerKt$$ExternalSyntheticLambda28(i2);
            shortcutCustomizerKt$$ExternalSyntheticLambda28.f$0 = text;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutCustomizerKt$$ExternalSyntheticLambda28);
        }
    }

    public static final void Title(Composer composer, int i, String str) {
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1510501607);
        int i2 = i | (composerStartRestartGroup.changed(str) ? 4 : 2);
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1510501607, i2, -1, "com.android.systemui.keyboard.shortcut.ui.composable.Title (ShortcutCustomizer.kt:418)");
            }
            MaterialTheme materialTheme = MaterialTheme.INSTANCE;
            TextStyle headlineSmall = materialTheme.getTypography(composerStartRestartGroup, 0).getHeadlineSmall();
            composer2 = composerStartRestartGroup;
            TextKt.m1734TextNvy7gAk(str, SizeKt.wrapContentSize$default(SizeKt.m509width3ABfNKs(PaddingKt.m466paddingVpY3zN4$default(Modifier.Companion, Dp.m4514constructorimpl(24.0f), 0.0f, 2, null), Dp.m4514constructorimpl(316.0f)), Alignment.Companion.getCenter(), false, 2, null), materialTheme.getColorScheme(composerStartRestartGroup, 0).m1172getOnSurface0d7_KjU(), null, TextUnitKt.getSp(24), null, FontWeight.Companion.getW400(), null, 0L, null, TextAlign.m4450boximpl(TextAlign.Companion.m4452getCentere0LSkKk()), TextUnitKt.getSp(32), 0, false, 0, 0, null, headlineSmall, composer2, (i2 & 14) | 1597488, 48, 127912);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutCustomizerKt$$ExternalSyntheticLambda6 shortcutCustomizerKt$$ExternalSyntheticLambda6 = new ShortcutCustomizerKt$$ExternalSyntheticLambda6(1);
            shortcutCustomizerKt$$ExternalSyntheticLambda6.f$0 = str;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutCustomizerKt$$ExternalSyntheticLambda6);
        }
    }
}
