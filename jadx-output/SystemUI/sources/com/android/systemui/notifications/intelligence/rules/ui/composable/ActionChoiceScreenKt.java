package com.android.systemui.notifications.intelligence.rules.ui.composable;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.shape.CornerBasedShape;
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
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.notifications.intelligence.rules.shared.model.ActionModel;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class ActionChoiceScreenKt {
    private static final List<String> defaultBundleNames = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"My Custom Bundle [TK]", "Demo Bundle [TK]", "Example Bundle [TK]"});
    private static final List<String> defaultBundleEmojis = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"📦", "🎁", "💝"});
    private static final List<ActionModel> MoreAlertingActions = CollectionsKt__CollectionsKt.listOf((Object[]) new ActionModel[]{ActionModel.HighlightAndAlert.INSTANCE, ActionModel.Highlight.INSTANCE});

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0101  */
    /* JADX WARN: Type inference failed for: r10v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v5, types: [com.android.systemui.notifications.intelligence.rules.ui.composable.ActionChoiceScreenKt$$ExternalSyntheticLambda1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r12v0, types: [androidx.compose.runtime.Composer] */
    /* JADX WARN: Type inference failed for: r6v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v12, types: [com.android.systemui.notifications.intelligence.rules.ui.composable.ActionChoiceScreenKt$$ExternalSyntheticLambda1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v13 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void ActionChoiceScreen(com.android.systemui.notifications.intelligence.rules.ui.viewmodel.RulesScreenViewState.EditField.Action r17, kotlin.jvm.functions.Function0 r18, androidx.compose.runtime.Composer r19, int r20) {
        /*
            Method dump skipped, instructions count: 562
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.notifications.intelligence.rules.ui.composable.ActionChoiceScreenKt.ActionChoiceScreen(com.android.systemui.notifications.intelligence.rules.ui.viewmodel.RulesScreenViewState$EditField$Action, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int):void");
    }

    public static final void ActionItem(ActionModel actionModel, boolean z, Function0 function0, Modifier modifier, Composer composer, int i) {
        Function0 function02;
        Composer composer2;
        long jColor;
        Modifier modifierM146borderxT4_qwU;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1892339128);
        int i2 = i | (composerStartRestartGroup.changedInstance(actionModel) ? 4 : 2) | (composerStartRestartGroup.changed(z) ? 32 : 16) | (composerStartRestartGroup.changedInstance(function0) ? 256 : 128) | 3072;
        if (composerStartRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            Modifier.Companion companion = Modifier.Companion;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1892339128, i2, -1, "com.android.systemui.notifications.intelligence.rules.ui.composable.ActionItem (ActionChoiceScreen.kt:95)");
            }
            MaterialTheme materialTheme = MaterialTheme.INSTANCE;
            CornerBasedShape medium = materialTheme.getShapes(composerStartRestartGroup, 0).getMedium();
            if (z) {
                composerStartRestartGroup.startReplaceGroup(1066006943);
                jColor = materialTheme.getColorScheme(composerStartRestartGroup, 0).m1172getOnSurface0d7_KjU();
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(1066072012);
                long jM1172getOnSurface0d7_KjU = materialTheme.getColorScheme(composerStartRestartGroup, 0).m1172getOnSurface0d7_KjU();
                jColor = ColorKt.Color(Color.m3002getRedimpl(jM1172getOnSurface0d7_KjU), Color.m3001getGreenimpl(jM1172getOnSurface0d7_KjU), Color.m2999getBlueimpl(jM1172getOnSurface0d7_KjU), 0.8f, Color.m3000getColorSpaceimpl(jM1172getOnSurface0d7_KjU));
                composerStartRestartGroup.endReplaceGroup();
            }
            long j = jColor;
            if (z) {
                composerStartRestartGroup.startReplaceGroup(1066261856);
                modifierM146borderxT4_qwU = BorderKt.m146borderxT4_qwU(companion, Dp.m4514constructorimpl(2.0f), ActionKt.toColor(actionModel, composerStartRestartGroup, i2 & 14), medium);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(1066393389);
                float fM4514constructorimpl = Dp.m4514constructorimpl(1.0f);
                long jM1178getOutline0d7_KjU = materialTheme.getColorScheme(composerStartRestartGroup, 0).m1178getOutline0d7_KjU();
                modifierM146borderxT4_qwU = BorderKt.m146borderxT4_qwU(companion, fM4514constructorimpl, ColorKt.Color(Color.m3002getRedimpl(jM1178getOutline0d7_KjU), Color.m3001getGreenimpl(jM1178getOutline0d7_KjU), Color.m2999getBlueimpl(jM1178getOutline0d7_KjU), 0.1f, Color.m3000getColorSpaceimpl(jM1178getOutline0d7_KjU)), medium);
                composerStartRestartGroup.endReplaceGroup();
            }
            Modifier modifierM464padding3ABfNKs = PaddingKt.m464padding3ABfNKs(ClickableKt.m161clickableoSLSa3U$default(BackgroundKt.m138backgroundbw27NRU(companion.then(modifierM146borderxT4_qwU), materialTheme.getColorScheme(composerStartRestartGroup, 0).m1189getSurface0d7_KjU(), medium), true, null, null, function0, 14), Dp.m4514constructorimpl(16.0f));
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composerStartRestartGroup, 0);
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
            ChangeSize$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl, measurePolicyColumnMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
            Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
            int i3 = i2 & 14;
            ActionKt.ReadOnlyAction(actionModel, composerStartRestartGroup, i3);
            composer2 = composerStartRestartGroup;
            modifier = companion;
            function02 = function0;
            TextKt.m1734TextNvy7gAk(ActionKt.toDescription(actionModel, composerStartRestartGroup, i3), PaddingKt.m468paddingqDBjuR0$default(companion, 0.0f, Dp.m4514constructorimpl(12.0f), 0.0f, 0.0f, 13, null), j, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, materialTheme.getTypography(composerStartRestartGroup, 0).getBodyMedium(), composer2, 48, 0, 131064);
            composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            function02 = function0;
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        Modifier modifier2 = modifier;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ActionChoiceScreenKt$$ExternalSyntheticLambda5 actionChoiceScreenKt$$ExternalSyntheticLambda5 = new ActionChoiceScreenKt$$ExternalSyntheticLambda5();
            actionChoiceScreenKt$$ExternalSyntheticLambda5.f$0 = actionModel;
            actionChoiceScreenKt$$ExternalSyntheticLambda5.f$1 = z;
            actionChoiceScreenKt$$ExternalSyntheticLambda5.f$2 = function02;
            actionChoiceScreenKt$$ExternalSyntheticLambda5.f$3 = modifier2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(actionChoiceScreenKt$$ExternalSyntheticLambda5);
        }
    }

    public static final void HeaderText(String str, Modifier modifier, Composer composer, int i) {
        Composer composer2;
        Modifier modifier2;
        Composer composerStartRestartGroup = composer.startRestartGroup(474937377);
        int i2 = i | (composerStartRestartGroup.changed(str) ? 4 : 2) | 48;
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            Modifier.Companion companion = Modifier.Companion;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(474937377, i2, -1, "com.android.systemui.notifications.intelligence.rules.ui.composable.HeaderText (ActionChoiceScreen.kt:80)");
            }
            MaterialTheme materialTheme = MaterialTheme.INSTANCE;
            composer2 = composerStartRestartGroup;
            TextKt.m1734TextNvy7gAk(str, PaddingKt.m464padding3ABfNKs(companion, Dp.m4514constructorimpl(16.0f)), materialTheme.getColorScheme(composerStartRestartGroup, 0).m1172getOnSurface0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, materialTheme.getTypography(composerStartRestartGroup, 0).getTitleMediumEmphasized(), composer2, i2 & 14, 0, 131064);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = companion;
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
            modifier2 = modifier;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ActionChoiceScreenKt$$ExternalSyntheticLambda4 actionChoiceScreenKt$$ExternalSyntheticLambda4 = new ActionChoiceScreenKt$$ExternalSyntheticLambda4();
            actionChoiceScreenKt$$ExternalSyntheticLambda4.f$0 = str;
            actionChoiceScreenKt$$ExternalSyntheticLambda4.f$1 = modifier2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(actionChoiceScreenKt$$ExternalSyntheticLambda4);
        }
    }
}
