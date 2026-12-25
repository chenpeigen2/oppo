package com.android.systemui.accessibility.shortcutchooser.ui.composable;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.selection.SelectableKt;
import androidx.compose.foundation.selection.ToggleableKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.CheckboxKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.RadioButtonKt;
import androidx.compose.material3.SwitchKt;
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
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.ScaleKt;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.style.Hyphens;
import androidx.compose.ui.text.style.LineBreak;
import androidx.compose.ui.text.style.LineBreak_androidKt;
import androidx.compose.ui.unit.Dp;
import com.android.compose.ui.graphics.painter.DrawablePainterKt;
import com.android.systemui.accessibility.shortcutchooser.shared.model.AccessibilityTargetModel;
import com.heytap.accessory.constant.AFConstants;
import com.heytap.accessory.constant.FastPairConstants;
import com.oplus.transition.OplusAnimationController;
import com.oplus.transition.ShellContinuousTransitionController;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class ShortcutTargetRowKt {
    public static final void PickerSwitch(boolean z, Composer composer, int i) {
        int i2;
        boolean z2;
        Composer composerStartRestartGroup = composer.startRestartGroup(393819832);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(393819832, i2, -1, "com.android.systemui.accessibility.shortcutchooser.ui.composable.PickerSwitch (ShortcutTargetRow.kt:189)");
            }
            Modifier modifierScale = ScaleKt.scale(Modifier.Companion, 0.7692308f);
            ShortcutTargetRowKt$$ExternalSyntheticLambda4 shortcutTargetRowKt$$ExternalSyntheticLambda4 = new ShortcutTargetRowKt$$ExternalSyntheticLambda4();
            shortcutTargetRowKt$$ExternalSyntheticLambda4.f$0 = z;
            VarHandle.storeStoreFence();
            z2 = z;
            SwitchKt.Switch(z2, null, modifierScale, ComposableLambdaKt.rememberComposableLambda(1846976500, true, shortcutTargetRowKt$$ExternalSyntheticLambda4, composerStartRestartGroup, 54), false, null, null, composerStartRestartGroup, (i2 & 14) | 3504, AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            z2 = z;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutTargetRowKt$$ExternalSyntheticLambda5 shortcutTargetRowKt$$ExternalSyntheticLambda5 = new ShortcutTargetRowKt$$ExternalSyntheticLambda5();
            shortcutTargetRowKt$$ExternalSyntheticLambda5.f$0 = z2;
            shortcutTargetRowKt$$ExternalSyntheticLambda5.f$1 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutTargetRowKt$$ExternalSyntheticLambda5);
        }
    }

    public static final void ShortcutMultiSelectRow(AccessibilityTargetModel accessibilityTargetModel, Modifier modifier, Function0 function0, Composer composer, int i, int i2) {
        int i3;
        AccessibilityTargetModel accessibilityTargetModel2;
        Function0 function02;
        Composer composerStartRestartGroup = composer.startRestartGroup(573256926);
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(accessibilityTargetModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function0) ? 256 : 128;
        }
        if (composerStartRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            if (i4 != 0) {
                modifier = Modifier.Companion;
            }
            Modifier modifier2 = modifier;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(573256926, i3, -1, "com.android.systemui.accessibility.shortcutchooser.ui.composable.ShortcutMultiSelectRow (ShortcutTargetRow.kt:89)");
            }
            accessibilityTargetModel2 = accessibilityTargetModel;
            function02 = function0;
            ShortcutTargetRow(accessibilityTargetModel2, RowType.CHECKBOX, modifier2, accessibilityTargetModel.isAssigned, function02, composerStartRestartGroup, (i3 & 14) | 48 | ((i3 << 3) & 896) | ((i3 << 6) & 57344));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier = modifier2;
        } else {
            accessibilityTargetModel2 = accessibilityTargetModel;
            function02 = function0;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutTargetRowKt$$ExternalSyntheticLambda7 shortcutTargetRowKt$$ExternalSyntheticLambda7 = new ShortcutTargetRowKt$$ExternalSyntheticLambda7(1);
            shortcutTargetRowKt$$ExternalSyntheticLambda7.f$0 = accessibilityTargetModel2;
            shortcutTargetRowKt$$ExternalSyntheticLambda7.f$1 = modifier;
            shortcutTargetRowKt$$ExternalSyntheticLambda7.f$2 = function02;
            shortcutTargetRowKt$$ExternalSyntheticLambda7.f$3 = i;
            shortcutTargetRowKt$$ExternalSyntheticLambda7.f$4 = i2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutTargetRowKt$$ExternalSyntheticLambda7);
        }
    }

    public static final void ShortcutSingleSelectRow(AccessibilityTargetModel accessibilityTargetModel, Modifier modifier, boolean z, Function0 function0, Composer composer, int i, int i2) {
        int i3;
        AccessibilityTargetModel accessibilityTargetModel2;
        boolean z2;
        Function0 function02;
        Composer composerStartRestartGroup = composer.startRestartGroup(-254709405);
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(accessibilityTargetModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changed(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function0) ? 2048 : 1024;
        }
        if (composerStartRestartGroup.shouldExecute((i3 & 1171) != 1170, i3 & 1)) {
            if (i4 != 0) {
                modifier = Modifier.Companion;
            }
            Modifier modifier2 = modifier;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-254709405, i3, -1, "com.android.systemui.accessibility.shortcutchooser.ui.composable.ShortcutSingleSelectRow (ShortcutTargetRow.kt:79)");
            }
            int i5 = (i3 & 14) | 48;
            int i6 = i3 << 3;
            accessibilityTargetModel2 = accessibilityTargetModel;
            z2 = z;
            function02 = function0;
            ShortcutTargetRow(accessibilityTargetModel2, RowType.RADIO, modifier2, z2, function02, composerStartRestartGroup, i5 | (i6 & 896) | (i6 & 7168) | (i6 & 57344));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier = modifier2;
        } else {
            accessibilityTargetModel2 = accessibilityTargetModel;
            z2 = z;
            function02 = function0;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutTargetRowKt$$ExternalSyntheticLambda6 shortcutTargetRowKt$$ExternalSyntheticLambda6 = new ShortcutTargetRowKt$$ExternalSyntheticLambda6();
            shortcutTargetRowKt$$ExternalSyntheticLambda6.f$0 = accessibilityTargetModel2;
            shortcutTargetRowKt$$ExternalSyntheticLambda6.f$1 = modifier;
            shortcutTargetRowKt$$ExternalSyntheticLambda6.f$2 = z2;
            shortcutTargetRowKt$$ExternalSyntheticLambda6.f$3 = function02;
            shortcutTargetRowKt$$ExternalSyntheticLambda6.f$4 = i;
            shortcutTargetRowKt$$ExternalSyntheticLambda6.f$5 = i2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutTargetRowKt$$ExternalSyntheticLambda6);
        }
    }

    public static final void ShortcutTargetRow(AccessibilityTargetModel accessibilityTargetModel, RowType rowType, Modifier modifier, boolean z, Function0 function0, Composer composer, int i) {
        int i2;
        boolean z2;
        Modifier modifierM626toggleableoSLSa3U;
        int i3;
        Composer composerStartRestartGroup = composer.startRestartGroup(-285196882);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(accessibilityTargetModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(rowType.ordinal()) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR : 8192;
        }
        int i4 = i2;
        if (composerStartRestartGroup.shouldExecute((i4 & 9363) != 9362, i4 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-285196882, i4, -1, "com.android.systemui.accessibility.shortcutchooser.ui.composable.ShortcutTargetRow (ShortcutTargetRow.kt:125)");
            }
            Modifier modifierTestTag = TestTagKt.testTag(ClipKt.clip(SizeKt.m491height3ABfNKs(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, null), Dp.m4514constructorimpl(56.0f)), RoundedCornerShapeKt.m637RoundedCornerShape0680j_4(Dp.m4514constructorimpl(8.0f))), accessibilityTargetModel.getTargetName());
            int iOrdinal = rowType.ordinal();
            if (iOrdinal == 0) {
                Role roleM4072boximpl = Role.m4072boximpl(Role.Companion.m4076getCheckboxo7Vup1c());
                ShortcutTargetRowKt$$ExternalSyntheticLambda1 shortcutTargetRowKt$$ExternalSyntheticLambda1 = new ShortcutTargetRowKt$$ExternalSyntheticLambda1(0);
                shortcutTargetRowKt$$ExternalSyntheticLambda1.f$0 = function0;
                VarHandle.storeStoreFence();
                modifierM626toggleableoSLSa3U = ToggleableKt.m626toggleableoSLSa3U(modifierTestTag, z, true, roleM4072boximpl, null, shortcutTargetRowKt$$ExternalSyntheticLambda1);
            } else if (iOrdinal == 1) {
                Role roleM4072boximpl2 = Role.m4072boximpl(Role.Companion.m4079getRadioButtono7Vup1c());
                ShortcutTargetRowKt$$ExternalSyntheticLambda0 shortcutTargetRowKt$$ExternalSyntheticLambda0 = new ShortcutTargetRowKt$$ExternalSyntheticLambda0(0);
                shortcutTargetRowKt$$ExternalSyntheticLambda0.f$0 = function0;
                VarHandle.storeStoreFence();
                modifierM626toggleableoSLSa3U = SelectableKt.m623selectableoSLSa3U(modifierTestTag, z, true, roleM4072boximpl2, null, shortcutTargetRowKt$$ExternalSyntheticLambda0);
            } else if (iOrdinal == 2) {
                Role roleM4072boximpl3 = Role.m4072boximpl(Role.Companion.m4080getSwitcho7Vup1c());
                ShortcutTargetRowKt$$ExternalSyntheticLambda1 shortcutTargetRowKt$$ExternalSyntheticLambda12 = new ShortcutTargetRowKt$$ExternalSyntheticLambda1(1);
                shortcutTargetRowKt$$ExternalSyntheticLambda12.f$0 = function0;
                VarHandle.storeStoreFence();
                modifierM626toggleableoSLSa3U = ToggleableKt.m626toggleableoSLSa3U(modifierTestTag, z, true, roleM4072boximpl3, null, shortcutTargetRowKt$$ExternalSyntheticLambda12);
            } else {
                if (iOrdinal != 3) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return;
                }
                ShortcutTargetRowKt$$ExternalSyntheticLambda0 shortcutTargetRowKt$$ExternalSyntheticLambda02 = new ShortcutTargetRowKt$$ExternalSyntheticLambda0(1);
                shortcutTargetRowKt$$ExternalSyntheticLambda02.f$0 = function0;
                VarHandle.storeStoreFence();
                modifierM626toggleableoSLSa3U = ClickableKt.m161clickableoSLSa3U$default(modifierTestTag, false, null, null, shortcutTargetRowKt$$ExternalSyntheticLambda02, 15);
            }
            Modifier modifierM466paddingVpY3zN4$default = PaddingKt.m466paddingVpY3zN4$default(modifierM626toggleableoSLSa3U, Dp.m4514constructorimpl(8.0f), 0.0f, 2, null);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.m384spacedBy0680j_4(Dp.m4514constructorimpl(16.0f)), Alignment.Companion.getCenterVertically(), composerStartRestartGroup, 54);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM466paddingVpY3zN4$default);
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
            if (rowType == RowType.CHECKBOX) {
                composerStartRestartGroup.startReplaceGroup(1935767296);
                i3 = 1930663952;
                z2 = z;
                CheckboxKt.Checkbox(z2, null, null, false, null, null, composerStartRestartGroup, ((i4 >> 9) & 14) | 48, 60);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                i3 = 1930663952;
                if (rowType == RowType.RADIO) {
                    composerStartRestartGroup.startReplaceGroup(1935882244);
                    z2 = z;
                    RadioButtonKt.RadioButton(z2, null, null, false, null, null, composerStartRestartGroup, ((i4 >> 9) & 14) | 48, 60);
                } else {
                    z2 = z;
                    composerStartRestartGroup.startReplaceGroup(1930663952);
                }
                composerStartRestartGroup.endReplaceGroup();
            }
            Painter painterRememberDrawablePainter = DrawablePainterKt.rememberDrawablePainter(accessibilityTargetModel.getIcon(), composerStartRestartGroup, 0);
            Modifier.Companion companion2 = Modifier.Companion;
            int i5 = i3;
            ImageKt.Image(painterRememberDrawablePainter, (String) null, SizeKt.m504size3ABfNKs(companion2, Dp.m4514constructorimpl(40.0f)), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, 440, 120);
            String featureName = accessibilityTargetModel.getFeatureName();
            Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, companion2, 1.0f, false, 2, null);
            TextStyle titleMedium = MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 0).getTitleMedium();
            int iM4403getAutovmbZdU8 = Hyphens.Companion.m4403getAutovmbZdU8();
            int iM4418getHighQualityfcGXIks = LineBreak.Strategy.Companion.m4418getHighQualityfcGXIks();
            int iM4424getNormalusljTpc = LineBreak.Strictness.Companion.m4424getNormalusljTpc();
            int iM4429getPhrasejp8hJ3c = LineBreak.WordBreak.Companion.m4429getPhrasejp8hJ3c();
            LineBreak.Companion companion3 = LineBreak.Companion;
            TextKt.m1734TextNvy7gAk(featureName, modifierWeight$default, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, titleMedium.m4232copyp1EtxEg((16645977 & 1) != 0 ? titleMedium.spanStyle.m4189getColor0d7_KjU() : 0L, (16645977 & 2) != 0 ? titleMedium.spanStyle.m4190getFontSizeXSAIIZE() : 0L, (16645977 & 4) != 0 ? titleMedium.spanStyle.getFontWeight() : null, titleMedium.spanStyle.m4191getFontStyle4Lr2A7w(), titleMedium.spanStyle.m4192getFontSynthesisZQGJjVo(), (16645977 & 32) != 0 ? titleMedium.spanStyle.getFontFamily() : null, titleMedium.spanStyle.getFontFeatureSettings(), (16645977 & 128) != 0 ? titleMedium.spanStyle.m4193getLetterSpacingXSAIIZE() : 0L, titleMedium.spanStyle.m4188getBaselineShift5SSeXJ0(), titleMedium.spanStyle.getTextGeometricTransform(), titleMedium.spanStyle.getLocaleList(), titleMedium.spanStyle.m4187getBackground0d7_KjU(), titleMedium.spanStyle.getTextDecoration(), titleMedium.spanStyle.getShadow(), titleMedium.spanStyle.getDrawStyle(), (16645977 & 32768) != 0 ? titleMedium.paragraphStyle.m4161getTextAligne0LSkKk() : 0, (16645977 & OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS) != 0 ? titleMedium.paragraphStyle.m4163getTextDirections_7Xco() : 0, (16645977 & 131072) != 0 ? titleMedium.paragraphStyle.m4159getLineHeightXSAIIZE() : 0L, titleMedium.paragraphStyle.getTextIndent(), (16645977 & OplusAnimationController.FLAG_ROOT_LEASH_PARENT_HAS_SCALE) != 0 ? titleMedium.platformStyle : null, (16645977 & ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE) != 0 ? titleMedium.paragraphStyle.getLineHeightStyle() : null, (16645977 & 2097152) != 0 ? titleMedium.paragraphStyle.m4158getLineBreakrAG3T2k() : LineBreak_androidKt.access$packBytes(iM4418getHighQualityfcGXIks, iM4424getNormalusljTpc, iM4429getPhrasejp8hJ3c), (16645977 & 4194304) != 0 ? titleMedium.paragraphStyle.m4156getHyphensvmbZdU8() : iM4403getAutovmbZdU8, titleMedium.paragraphStyle.getTextMotion()), composerStartRestartGroup, 0, 0, 131068);
            if (rowType == RowType.TOGGLE) {
                composerStartRestartGroup.startReplaceGroup(1936708084);
                PickerSwitch(z2, composerStartRestartGroup, (i4 >> 9) & 14);
            } else {
                composerStartRestartGroup.startReplaceGroup(i5);
            }
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            z2 = z;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutTargetRowKt$$ExternalSyntheticLambda9 shortcutTargetRowKt$$ExternalSyntheticLambda9 = new ShortcutTargetRowKt$$ExternalSyntheticLambda9();
            shortcutTargetRowKt$$ExternalSyntheticLambda9.f$0 = accessibilityTargetModel;
            shortcutTargetRowKt$$ExternalSyntheticLambda9.f$1 = rowType;
            shortcutTargetRowKt$$ExternalSyntheticLambda9.f$2 = modifier;
            shortcutTargetRowKt$$ExternalSyntheticLambda9.f$3 = z2;
            shortcutTargetRowKt$$ExternalSyntheticLambda9.f$4 = function0;
            shortcutTargetRowKt$$ExternalSyntheticLambda9.f$5 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutTargetRowKt$$ExternalSyntheticLambda9);
        }
    }

    public static final void ShortcutToggleRow(AccessibilityTargetModel accessibilityTargetModel, Modifier modifier, Function0 function0, Composer composer, int i, int i2) {
        int i3;
        AccessibilityTargetModel accessibilityTargetModel2;
        Function0 function02;
        Composer composerStartRestartGroup = composer.startRestartGroup(-558880233);
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(accessibilityTargetModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function0) ? 256 : 128;
        }
        if (composerStartRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            if (i4 != 0) {
                modifier = Modifier.Companion;
            }
            Modifier modifier2 = modifier;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-558880233, i3, -1, "com.android.systemui.accessibility.shortcutchooser.ui.composable.ShortcutToggleRow (ShortcutTargetRow.kt:103)");
            }
            if (accessibilityTargetModel.isToggleable) {
                composerStartRestartGroup.startReplaceGroup(1987352877);
                accessibilityTargetModel2 = accessibilityTargetModel;
                function02 = function0;
                ShortcutTargetRow(accessibilityTargetModel2, RowType.TOGGLE, modifier2, accessibilityTargetModel.isStateOn, function02, composerStartRestartGroup, (i3 & 14) | 48 | ((i3 << 3) & 896) | ((i3 << 6) & 57344));
                composerStartRestartGroup.endReplaceGroup();
            } else {
                accessibilityTargetModel2 = accessibilityTargetModel;
                function02 = function0;
                composerStartRestartGroup.startReplaceGroup(1987451705);
                ShortcutTargetRow(accessibilityTargetModel2, RowType.CLICK, modifier2, false, function02, composerStartRestartGroup, (i3 & 14) | 3120 | ((i3 << 3) & 896) | ((i3 << 6) & 57344));
                composerStartRestartGroup.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier = modifier2;
        } else {
            accessibilityTargetModel2 = accessibilityTargetModel;
            function02 = function0;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutTargetRowKt$$ExternalSyntheticLambda7 shortcutTargetRowKt$$ExternalSyntheticLambda7 = new ShortcutTargetRowKt$$ExternalSyntheticLambda7(0);
            shortcutTargetRowKt$$ExternalSyntheticLambda7.f$0 = accessibilityTargetModel2;
            shortcutTargetRowKt$$ExternalSyntheticLambda7.f$1 = modifier;
            shortcutTargetRowKt$$ExternalSyntheticLambda7.f$2 = function02;
            shortcutTargetRowKt$$ExternalSyntheticLambda7.f$3 = i;
            shortcutTargetRowKt$$ExternalSyntheticLambda7.f$4 = i2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutTargetRowKt$$ExternalSyntheticLambda7);
        }
    }
}
