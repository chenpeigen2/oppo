package com.android.systemui.inputmethod.ui.composable;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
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
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.text.style.TextAlign;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.common.ui.compose.IconKt;
import com.android.systemui.inputmethod.ui.viewmodel.ImeSwitcherMenuViewModel;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class ImeSwitcherMenuListKt {
    /* JADX WARN: Removed duplicated region for block: B:58:0x011c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void ImeSwitcherMenuList(java.util.List<com.android.systemui.inputmethod.ui.viewmodel.ImeSwitcherMenuViewModel.MenuItem> r19, com.android.systemui.inputmethod.ui.viewmodel.ImeSwitcherMenuViewModel r20, kotlin.jvm.functions.Function0 r21, boolean r22, androidx.compose.runtime.Composer r23, int r24) {
        /*
            Method dump skipped, instructions count: 370
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.inputmethod.ui.composable.ImeSwitcherMenuListKt.ImeSwitcherMenuList(java.util.List, com.android.systemui.inputmethod.ui.viewmodel.ImeSwitcherMenuViewModel, kotlin.jvm.functions.Function0, boolean, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x029e  */
    /* JADX WARN: Type inference failed for: r12v7, types: [androidx.compose.ui.Modifier] */
    /* JADX WARN: Type inference failed for: r2v20, types: [androidx.compose.ui.Modifier] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void ImeSwitcherMenuListItem(com.android.systemui.inputmethod.ui.viewmodel.ImeSwitcherMenuViewModel.MenuItem r44, boolean r45, com.android.systemui.inputmethod.ui.viewmodel.ImeSwitcherMenuViewModel r46, kotlin.jvm.functions.Function0 r47, com.android.systemui.inputmethod.ui.composable.LayoutSpecs r48, androidx.compose.runtime.Composer r49, int r50) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1324
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.inputmethod.ui.composable.ImeSwitcherMenuListKt.ImeSwitcherMenuListItem(com.android.systemui.inputmethod.ui.viewmodel.ImeSwitcherMenuViewModel$MenuItem, boolean, com.android.systemui.inputmethod.ui.viewmodel.ImeSwitcherMenuViewModel, kotlin.jvm.functions.Function0, com.android.systemui.inputmethod.ui.composable.LayoutSpecs, androidx.compose.runtime.Composer, int):void");
    }

    /* renamed from: SubtypeIconOrShortLabel-iJQMabo, reason: not valid java name */
    public static final void m5812SubtypeIconOrShortLabeliJQMabo(ImeSwitcherMenuViewModel.MenuItem menuItem, long j, LayoutSpecs layoutSpecs, Composer composer, int i) {
        long j2 = j;
        Composer composerStartRestartGroup = composer.startRestartGroup(-962597867);
        int i2 = (composerStartRestartGroup.changedInstance(menuItem) ? 4 : 2) | i | (composerStartRestartGroup.changed(j2) ? 32 : 16);
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(layoutSpecs) ? 256 : 128;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-962597867, i2, -1, "com.android.systemui.inputmethod.ui.composable.SubtypeIconOrShortLabel (ImeSwitcherMenuList.kt:240)");
            }
            Modifier.Companion companion = Modifier.Companion;
            Modifier modifierPadding = PaddingKt.padding(companion, layoutSpecs.getSubtypeIconPadding());
            Arrangement.Horizontal start = Arrangement.INSTANCE.getStart();
            Alignment.Companion companion2 = Alignment.Companion;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(start, companion2.getTop(), composerStartRestartGroup, 0);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierPadding);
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
            Icon subtypeIcon = menuItem.getSubtypeIcon();
            if (subtypeIcon != null) {
                composerStartRestartGroup.startReplaceGroup(-1826189564);
                IconKt.m5562IconFNF3uiM(subtypeIcon, TestTagKt.testTag(SizeKt.m504size3ABfNKs(companion, layoutSpecs.m5820getSubtypeIconSizeD9Ej5fM()), "SubtypeIcon"), j2, composerStartRestartGroup, (i2 << 3) & 896, 0);
                composerStartRestartGroup.endReplaceGroup();
                j2 = j;
            } else {
                CharSequence subtypeShortLabel = menuItem.getSubtypeShortLabel();
                if (subtypeShortLabel == null || subtypeShortLabel.length() == 0) {
                    j2 = j;
                    composerStartRestartGroup.startReplaceGroup(-1825508990);
                    SpacerKt.Spacer(SizeKt.m504size3ABfNKs(companion, layoutSpecs.m5820getSubtypeIconSizeD9Ej5fM()), composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1825928699);
                    Modifier modifierM504size3ABfNKs = SizeKt.m504size3ABfNKs(companion, layoutSpecs.m5820getSubtypeIconSizeD9Ej5fM());
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(companion2.getCenter(), false);
                    int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM504size3ABfNKs);
                    Function0 constructor2 = companion3.getConstructor();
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
                    ChangeSize$$ExternalSyntheticOutline0.m(companion3, composerM2598constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy, composerM2598constructorimpl2, currentCompositionLocalMap2);
                    Updater.m2602setimpl(composerM2598constructorimpl2, modifierMaterializeModifier2, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion3, composerM2598constructorimpl2, Integer.valueOf(iHashCode2), composerM2598constructorimpl2));
                    j2 = j;
                    TextKt.m1734TextNvy7gAk(menuItem.getSubtypeShortLabel().toString(), null, j2, null, 0L, null, null, null, 0L, null, TextAlign.m4450boximpl(TextAlign.Companion.m4452getCentere0LSkKk()), 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 0).getBodyMedium(), composerStartRestartGroup, (i2 << 3) & 896, 0, 130042);
                    composerStartRestartGroup = composerStartRestartGroup;
                    composerStartRestartGroup.endNode();
                    composerStartRestartGroup.endReplaceGroup();
                }
            }
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ImeSwitcherMenuListKt$$ExternalSyntheticLambda6 imeSwitcherMenuListKt$$ExternalSyntheticLambda6 = new ImeSwitcherMenuListKt$$ExternalSyntheticLambda6();
            imeSwitcherMenuListKt$$ExternalSyntheticLambda6.f$0 = menuItem;
            imeSwitcherMenuListKt$$ExternalSyntheticLambda6.f$1 = j2;
            imeSwitcherMenuListKt$$ExternalSyntheticLambda6.f$2 = layoutSpecs;
            imeSwitcherMenuListKt$$ExternalSyntheticLambda6.f$3 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(imeSwitcherMenuListKt$$ExternalSyntheticLambda6);
        }
    }
}
