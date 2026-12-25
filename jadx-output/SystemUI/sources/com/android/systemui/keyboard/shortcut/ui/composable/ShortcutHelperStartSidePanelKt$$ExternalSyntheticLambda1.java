package com.android.systemui.keyboard.shortcut.ui.composable;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material3.DefaultDrawerItemsColor;
import androidx.compose.material3.DropdownMenuItemMeasurePolicy$$ExternalSyntheticOutline0;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.style.Hyphens;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.android.systemui.keyboard.shortcut.ui.model.IconSource;
import com.oplus.transition.OplusAnimationController;
import com.oplus.transition.ShellContinuousTransitionController;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShortcutHelperStartSidePanelKt$$ExternalSyntheticLambda1 implements Function2 {
    public /* synthetic */ DefaultDrawerItemsColor f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ IconSource f$2;
    public /* synthetic */ String f$3;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        TextStyle textStyleM4232copyp1EtxEg;
        DefaultDrawerItemsColor defaultDrawerItemsColor = this.f$0;
        boolean z = this.f$1;
        IconSource iconSource = this.f$2;
        String str = this.f$3;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1634048937, iIntValue, -1, "com.android.systemui.keyboard.shortcut.ui.composable.CategoryItemTwoPane.<anonymous> (ShortcutHelperStartSidePanel.kt:128)");
            }
            Modifier.Companion companion = Modifier.Companion;
            Modifier modifierM466paddingVpY3zN4$default = PaddingKt.m466paddingVpY3zN4$default(companion, Dp.m4514constructorimpl(24.0f), 0.0f, 2, null);
            Alignment.Companion companion2 = Alignment.Companion;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), companion2.getCenterVertically(), composer, 48);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM466paddingVpY3zN4$default);
            ComposeUiNode.Companion companion3 = ComposeUiNode.Companion;
            Function0 constructor = companion3.getConstructor();
            if (composer.getApplier() == null) {
                ComposablesKt.invalidApplier();
                throw null;
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer composerM2598constructorimpl = Updater.m2598constructorimpl(composer);
            ChangeSize$$ExternalSyntheticOutline0.m(companion3, composerM2598constructorimpl, measurePolicyRowMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
            Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion3, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ShortcutHelperSharedComponentsKt.m5921ShortcutCategoryIconww6aTOc(iconSource, SizeKt.m504size3ABfNKs(companion, Dp.m4514constructorimpl(24.0f)), null, ((Color) defaultDrawerItemsColor.iconColor(z, composer, 0).getValue()).value, composer, 440, 0);
            SpacerKt.Spacer(SizeKt.m509width3ABfNKs(companion, Dp.m4514constructorimpl(12.0f)), composer, 6);
            Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, companion, 1.0f, false, 2, null);
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(companion2.getTopStart(), false);
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierWeight$default);
            Function0 constructor2 = companion3.getConstructor();
            if (composer.getApplier() == null) {
                ComposablesKt.invalidApplier();
                throw null;
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor2);
            } else {
                composer.useNode();
            }
            Composer composerM2598constructorimpl2 = Updater.m2598constructorimpl(composer);
            ChangeSize$$ExternalSyntheticOutline0.m(companion3, composerM2598constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy, composerM2598constructorimpl2, currentCompositionLocalMap2);
            Updater.m2602setimpl(composerM2598constructorimpl2, modifierMaterializeModifier2, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion3, composerM2598constructorimpl2, Integer.valueOf(iHashCode2), composerM2598constructorimpl2));
            long sp = TextUnitKt.getSp(18);
            long j = ((Color) defaultDrawerItemsColor.textColor(z, composer, 0).getValue()).value;
            if (z) {
                composer.startReplaceGroup(-1645254866);
                TextStyle titleMediumEmphasized = MaterialTheme.INSTANCE.getTypography(composer, 0).getTitleMediumEmphasized();
                textStyleM4232copyp1EtxEg = titleMediumEmphasized.m4232copyp1EtxEg((16645977 & 1) != 0 ? titleMediumEmphasized.spanStyle.m4189getColor0d7_KjU() : 0L, (16645977 & 2) != 0 ? titleMediumEmphasized.spanStyle.m4190getFontSizeXSAIIZE() : 0L, (16645977 & 4) != 0 ? titleMediumEmphasized.spanStyle.getFontWeight() : null, titleMediumEmphasized.spanStyle.m4191getFontStyle4Lr2A7w(), titleMediumEmphasized.spanStyle.m4192getFontSynthesisZQGJjVo(), (16645977 & 32) != 0 ? titleMediumEmphasized.spanStyle.getFontFamily() : null, titleMediumEmphasized.spanStyle.getFontFeatureSettings(), (16645977 & 128) != 0 ? titleMediumEmphasized.spanStyle.m4193getLetterSpacingXSAIIZE() : 0L, titleMediumEmphasized.spanStyle.m4188getBaselineShift5SSeXJ0(), titleMediumEmphasized.spanStyle.getTextGeometricTransform(), titleMediumEmphasized.spanStyle.getLocaleList(), titleMediumEmphasized.spanStyle.m4187getBackground0d7_KjU(), titleMediumEmphasized.spanStyle.getTextDecoration(), titleMediumEmphasized.spanStyle.getShadow(), titleMediumEmphasized.spanStyle.getDrawStyle(), (16645977 & 32768) != 0 ? titleMediumEmphasized.paragraphStyle.m4161getTextAligne0LSkKk() : 0, (16645977 & OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS) != 0 ? titleMediumEmphasized.paragraphStyle.m4163getTextDirections_7Xco() : 0, (16645977 & 131072) != 0 ? titleMediumEmphasized.paragraphStyle.m4159getLineHeightXSAIIZE() : 0L, titleMediumEmphasized.paragraphStyle.getTextIndent(), (16645977 & OplusAnimationController.FLAG_ROOT_LEASH_PARENT_HAS_SCALE) != 0 ? titleMediumEmphasized.platformStyle : null, (16645977 & ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE) != 0 ? titleMediumEmphasized.paragraphStyle.getLineHeightStyle() : null, (16645977 & 2097152) != 0 ? titleMediumEmphasized.paragraphStyle.m4158getLineBreakrAG3T2k() : 0, (16645977 & 4194304) != 0 ? titleMediumEmphasized.paragraphStyle.m4156getHyphensvmbZdU8() : Hyphens.Companion.m4403getAutovmbZdU8(), titleMediumEmphasized.paragraphStyle.getTextMotion());
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-1645059690);
                TextStyle titleMedium = MaterialTheme.INSTANCE.getTypography(composer, 0).getTitleMedium();
                textStyleM4232copyp1EtxEg = titleMedium.m4232copyp1EtxEg((16645977 & 1) != 0 ? titleMedium.spanStyle.m4189getColor0d7_KjU() : 0L, (16645977 & 2) != 0 ? titleMedium.spanStyle.m4190getFontSizeXSAIIZE() : 0L, (16645977 & 4) != 0 ? titleMedium.spanStyle.getFontWeight() : null, titleMedium.spanStyle.m4191getFontStyle4Lr2A7w(), titleMedium.spanStyle.m4192getFontSynthesisZQGJjVo(), (16645977 & 32) != 0 ? titleMedium.spanStyle.getFontFamily() : null, titleMedium.spanStyle.getFontFeatureSettings(), (16645977 & 128) != 0 ? titleMedium.spanStyle.m4193getLetterSpacingXSAIIZE() : 0L, titleMedium.spanStyle.m4188getBaselineShift5SSeXJ0(), titleMedium.spanStyle.getTextGeometricTransform(), titleMedium.spanStyle.getLocaleList(), titleMedium.spanStyle.m4187getBackground0d7_KjU(), titleMedium.spanStyle.getTextDecoration(), titleMedium.spanStyle.getShadow(), titleMedium.spanStyle.getDrawStyle(), (16645977 & 32768) != 0 ? titleMedium.paragraphStyle.m4161getTextAligne0LSkKk() : 0, (16645977 & OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS) != 0 ? titleMedium.paragraphStyle.m4163getTextDirections_7Xco() : 0, (16645977 & 131072) != 0 ? titleMedium.paragraphStyle.m4159getLineHeightXSAIIZE() : 0L, titleMedium.paragraphStyle.getTextIndent(), (16645977 & OplusAnimationController.FLAG_ROOT_LEASH_PARENT_HAS_SCALE) != 0 ? titleMedium.platformStyle : null, (16645977 & ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE) != 0 ? titleMedium.paragraphStyle.getLineHeightStyle() : null, (16645977 & 2097152) != 0 ? titleMedium.paragraphStyle.m4158getLineBreakrAG3T2k() : 0, (16645977 & 4194304) != 0 ? titleMedium.paragraphStyle.m4156getHyphensvmbZdU8() : Hyphens.Companion.m4403getAutovmbZdU8(), titleMedium.paragraphStyle.getTextMotion());
                composer.endReplaceGroup();
            }
            TextKt.m1734TextNvy7gAk(str, null, j, null, sp, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyleM4232copyp1EtxEg, composer, 24576, 0, 131050);
            if (DropdownMenuItemMeasurePolicy$$ExternalSyntheticOutline0.m(composer)) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
