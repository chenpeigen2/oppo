package com.android.systemui.dream.ui.composable;

import android.content.res.Resources;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.semantics.Role;
import com.android.systemui.R;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class DreamSwitcherDialogKt {
    public static final void DreamActionRow(int i, String str, Function0 function0, Composer composer, int i2) {
        Composer composer2;
        int i3;
        Composer composerStartRestartGroup = composer.startRestartGroup(1740098400);
        int i4 = i2 | (composerStartRestartGroup.changed(i) ? 4 : 2) | (composerStartRestartGroup.changed(str) ? 32 : 16) | (composerStartRestartGroup.changedInstance(function0) ? 256 : 128);
        if (composerStartRestartGroup.shouldExecute((i4 & 147) != 146, i4 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1740098400, i4, -1, "com.android.systemui.dream.ui.composable.DreamActionRow (DreamSwitcherDialog.kt:398)");
            }
            Modifier.Companion companion = Modifier.Companion;
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null);
            Dimensions dimensions = Dimensions.INSTANCE;
            Modifier modifierM464padding3ABfNKs = PaddingKt.m464padding3ABfNKs(ClickableKt.m161clickableoSLSa3U$default(BackgroundKt.m138backgroundbw27NRU(ClipKt.clip(modifierFillMaxWidth$default, RoundedCornerShapeKt.m638RoundedCornerShapea9UjIt4(dimensions.m5723getContainerCornerRadiusBottomD9Ej5fM(), dimensions.m5723getContainerCornerRadiusBottomD9Ej5fM(), dimensions.m5724getContainerCornerRadiusTopD9Ej5fM(), dimensions.m5724getContainerCornerRadiusTopD9Ej5fM())), MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m1191getSurfaceContainer0d7_KjU(), RectangleShapeKt.getRectangleShape()), false, null, Role.m4072boximpl(Role.Companion.m4074getButtono7Vup1c()), function0, 11), dimensions.m5716getActionRowPaddingD9Ej5fM());
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.Companion.getCenterVertically(), composerStartRestartGroup, 48);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM464padding3ABfNKs);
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
            IconKt.m1371Iconww6aTOc(PainterResources_androidKt.painterResource(i, composerStartRestartGroup, i4 & 14), (String) null, SizeKt.m504size3ABfNKs(companion, dimensions.m5729getIconSizeD9Ej5fM()), 0L, composerStartRestartGroup, 440, 8);
            SpacerKt.Spacer(SizeKt.m509width3ABfNKs(companion, dimensions.m5730getIconSpacingD9Ej5fM()), composerStartRestartGroup, 6);
            composer2 = composerStartRestartGroup;
            i3 = 1;
            TextKt.m1734TextNvy7gAk(str, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, (i4 >> 3) & 14, 0, 262142);
            composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            i3 = 1;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            DreamSwitcherDialogKt$$ExternalSyntheticLambda6 dreamSwitcherDialogKt$$ExternalSyntheticLambda6 = new DreamSwitcherDialogKt$$ExternalSyntheticLambda6(i3);
            dreamSwitcherDialogKt$$ExternalSyntheticLambda6.f$2 = i;
            dreamSwitcherDialogKt$$ExternalSyntheticLambda6.f$0 = str;
            dreamSwitcherDialogKt$$ExternalSyntheticLambda6.f$1 = function0;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(dreamSwitcherDialogKt$$ExternalSyntheticLambda6);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void DreamCard(com.android.systemui.dreams.ui.model.DreamItemUiModel r20, kotlin.jvm.functions.Function0 r21, androidx.compose.runtime.Composer r22, int r23) {
        /*
            Method dump skipped, instructions count: 556
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.dream.ui.composable.DreamSwitcherDialogKt.DreamCard(com.android.systemui.dreams.ui.model.DreamItemUiModel, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0125  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void DreamCarousel(java.util.List r25, kotlin.jvm.functions.Function0 r26, kotlin.jvm.functions.Function1 r27, androidx.compose.runtime.Composer r28, int r29) {
        /*
            Method dump skipped, instructions count: 687
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.dream.ui.composable.DreamSwitcherDialogKt.DreamCarousel(java.util.List, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x03b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void DreamSelectionDialog(java.util.List<com.android.systemui.dreams.ui.model.DreamItemUiModel> r36, kotlin.jvm.functions.Function1 r37, kotlin.jvm.functions.Function1 r38, kotlin.jvm.functions.Function0 r39, androidx.compose.runtime.Composer r40, int r41) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1157
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.dream.ui.composable.DreamSwitcherDialogKt.DreamSelectionDialog(java.util.List, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void DreamSwitcherDialog(com.android.systemui.dreams.ui.viewmodel.DreamSwitcherDialogViewModel.Factory r19, com.android.systemui.dreams.ui.viewmodel.DreamDialogController r20, androidx.compose.runtime.Composer r21, int r22) {
        /*
            Method dump skipped, instructions count: 344
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.dream.ui.composable.DreamSwitcherDialogKt.DreamSwitcherDialog(com.android.systemui.dreams.ui.viewmodel.DreamSwitcherDialogViewModel$Factory, com.android.systemui.dreams.ui.viewmodel.DreamDialogController, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void OpenSettingsCard(kotlin.jvm.functions.Function0 r13, androidx.compose.runtime.Composer r14, int r15) {
        /*
            Method dump skipped, instructions count: 291
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.dream.ui.composable.DreamSwitcherDialogKt.OpenSettingsCard(kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int):void");
    }

    public static final void ScrollHintArrow(Modifier modifier, Function0 function0, Composer composer, int i) throws Resources.NotFoundException {
        Composer composerStartRestartGroup = composer.startRestartGroup(2132614713);
        int i2 = (composerStartRestartGroup.changedInstance(function0) ? 4 : 2) | i;
        int i3 = 1;
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2132614713, i2, -1, "com.android.systemui.dream.ui.composable.ScrollHintArrow (DreamSwitcherDialog.kt:426)");
            }
            Dimensions dimensions = Dimensions.INSTANCE;
            Modifier modifierM161clickableoSLSa3U$default = ClickableKt.m161clickableoSLSa3U$default(ClipKt.clip(SizeKt.m504size3ABfNKs(modifier, dimensions.m5734getScrollArrowSizeD9Ej5fM()), RoundedCornerShapeKt.getCircleShape()), false, null, Role.m4072boximpl(Role.Companion.m4074getButtono7Vup1c()), function0, 11);
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.getCenter(), false);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM161clickableoSLSa3U$default);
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
            ChangeSize$$ExternalSyntheticOutline0.m(companion, composerM2598constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
            Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
            Painter painterPainterResource = PainterResources_androidKt.painterResource(R.drawable.ic_chevron_right, composerStartRestartGroup, 0);
            Modifier modifierClip = ClipKt.clip(SizeKt.m504size3ABfNKs(Modifier.Companion, dimensions.m5732getScrollArrowIconSizeD9Ej5fM()), RoundedCornerShapeKt.getCircleShape());
            MaterialTheme materialTheme = MaterialTheme.INSTANCE;
            long jM1191getSurfaceContainer0d7_KjU = materialTheme.getColorScheme(composerStartRestartGroup, 0).m1191getSurfaceContainer0d7_KjU();
            IconKt.m1371Iconww6aTOc(painterPainterResource, (String) null, PaddingKt.m464padding3ABfNKs(BackgroundKt.m138backgroundbw27NRU(modifierClip, ColorKt.Color(Color.m3002getRedimpl(jM1191getSurfaceContainer0d7_KjU), Color.m3001getGreenimpl(jM1191getSurfaceContainer0d7_KjU), Color.m2999getBlueimpl(jM1191getSurfaceContainer0d7_KjU), 0.8f, Color.m3000getColorSpaceimpl(jM1191getSurfaceContainer0d7_KjU)), RectangleShapeKt.getRectangleShape()), dimensions.m5731getScrollArrowIconPaddingD9Ej5fM()), materialTheme.getColorScheme(composerStartRestartGroup, 0).m1172getOnSurface0d7_KjU(), composerStartRestartGroup, 56, 0);
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            DreamSwitcherDialogKt$$ExternalSyntheticLambda21 dreamSwitcherDialogKt$$ExternalSyntheticLambda21 = new DreamSwitcherDialogKt$$ExternalSyntheticLambda21(i3);
            dreamSwitcherDialogKt$$ExternalSyntheticLambda21.f$1 = function0;
            dreamSwitcherDialogKt$$ExternalSyntheticLambda21.f$0 = modifier;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(dreamSwitcherDialogKt$$ExternalSyntheticLambda21);
        }
    }
}
