package com.android.systemui.communal.ui.compose;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.MaterialTheme;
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
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.unit.Dp;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class EnableWidgetDialogKt {
    public static final void DialogComposable(String str, String str2, Function0 function0, Function0 function02, Composer composer, int i) {
        String str3;
        String str4;
        Function0 function03;
        Function0 function04;
        Composer composerStartRestartGroup = composer.startRestartGroup(-906920275);
        int i2 = i | (composerStartRestartGroup.changed(str) ? 4 : 2) | (composerStartRestartGroup.changed(str2) ? 32 : 16) | (composerStartRestartGroup.changedInstance(function0) ? 256 : 128) | (composerStartRestartGroup.changedInstance(function02) ? 2048 : 1024);
        if (composerStartRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-906920275, i2, -1, "com.android.systemui.communal.ui.compose.DialogComposable (EnableWidgetDialog.kt:90)");
            }
            Modifier.Companion companion = Modifier.Companion;
            Modifier modifierM468paddingqDBjuR0$default = PaddingKt.m468paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), 0.0f, Dp.m4514constructorimpl(18.0f), 0.0f, Dp.m4514constructorimpl(8.0f), 5, null);
            MaterialTheme materialTheme = MaterialTheme.INSTANCE;
            Modifier modifierM138backgroundbw27NRU = BackgroundKt.m138backgroundbw27NRU(modifierM468paddingqDBjuR0$default, materialTheme.getColorScheme(composerStartRestartGroup, 0).m1190getSurfaceBright0d7_KjU(), RoundedCornerShapeKt.m637RoundedCornerShape0680j_4(Dp.m4514constructorimpl(28.0f)));
            Alignment.Companion companion2 = Alignment.Companion;
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(companion2.getTopStart(), false);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM138backgroundbw27NRU);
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
            ChangeSize$$ExternalSyntheticOutline0.m(companion3, composerM2598constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
            Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion3, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null);
            Arrangement arrangement = Arrangement.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(arrangement.m384spacedBy0680j_4(Dp.m4514constructorimpl(20.0f)), companion2.getStart(), composerStartRestartGroup, 6);
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default);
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
            ChangeSize$$ExternalSyntheticOutline0.m(companion3, composerM2598constructorimpl2, measurePolicyColumnMeasurePolicy, composerM2598constructorimpl2, currentCompositionLocalMap2);
            Updater.m2602setimpl(composerM2598constructorimpl2, modifierMaterializeModifier2, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion3, composerM2598constructorimpl2, Integer.valueOf(iHashCode2), composerM2598constructorimpl2));
            Modifier modifierWrapContentHeight$default = SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(PaddingKt.m466paddingVpY3zN4$default(companion, Dp.m4514constructorimpl(24.0f), 0.0f, 2, null), 0.0f, 1, null), null, false, 3, null);
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(companion2.getTopStart(), false);
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWrapContentHeight$default);
            Function0 constructor3 = companion3.getConstructor();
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
            ChangeSize$$ExternalSyntheticOutline0.m(companion3, composerM2598constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy2, composerM2598constructorimpl3, currentCompositionLocalMap3);
            Updater.m2602setimpl(composerM2598constructorimpl3, modifierMaterializeModifier3, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion3, composerM2598constructorimpl3, Integer.valueOf(iHashCode3), composerM2598constructorimpl3));
            TextKt.m1734TextNvy7gAk(str, null, materialTheme.getColorScheme(composerStartRestartGroup, 0).m1172getOnSurface0d7_KjU(), null, 0L, null, null, null, 0L, null, TextAlign.m4450boximpl(TextAlign.Companion.m4452getCentere0LSkKk()), 0L, 0, false, 1, 0, null, materialTheme.getTypography(composerStartRestartGroup, 0).getTitleMedium(), composerStartRestartGroup, i2 & 14, 24576, 113658);
            composerStartRestartGroup = composerStartRestartGroup;
            composerStartRestartGroup.endNode();
            Modifier modifierWrapContentHeight$default2 = SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(PaddingKt.m468paddingqDBjuR0$default(companion, 0.0f, 0.0f, Dp.m4514constructorimpl(12.0f), 0.0f, 11, null), 0.0f, 1, null), null, false, 3, null);
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(companion2.getCenter(), false);
            int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWrapContentHeight$default2);
            Function0 constructor4 = companion3.getConstructor();
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
                throw null;
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor4);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM2598constructorimpl4 = Updater.m2598constructorimpl(composerStartRestartGroup);
            ChangeSize$$ExternalSyntheticOutline0.m(companion3, composerM2598constructorimpl4, measurePolicyMaybeCachedBoxMeasurePolicy3, composerM2598constructorimpl4, currentCompositionLocalMap4);
            Updater.m2602setimpl(composerM2598constructorimpl4, modifierMaterializeModifier4, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion3, composerM2598constructorimpl4, Integer.valueOf(iHashCode4), composerM2598constructorimpl4));
            Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement.getEnd(), companion2.getTop(), composerStartRestartGroup, 6);
            int iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap5 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default2);
            Function0 constructor5 = companion3.getConstructor();
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
                throw null;
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor5);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM2598constructorimpl5 = Updater.m2598constructorimpl(composerStartRestartGroup);
            ChangeSize$$ExternalSyntheticOutline0.m(companion3, composerM2598constructorimpl5, measurePolicyRowMeasurePolicy, composerM2598constructorimpl5, currentCompositionLocalMap5);
            Updater.m2602setimpl(composerM2598constructorimpl5, modifierMaterializeModifier5, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion3, composerM2598constructorimpl5, Integer.valueOf(iHashCode5), composerM2598constructorimpl5));
            str3 = str;
            ButtonKt.TextButton(function02, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, PaddingKt.m458PaddingValues0680j_4(Dp.m4514constructorimpl(16.0f)), (MutableInteractionSource) null, ComposableSingletons$EnableWidgetDialogKt.INSTANCE.m5616xf04016b5(), composerStartRestartGroup, ((i2 >> 9) & 14) | 817889280, 382);
            PaddingValues paddingValuesM458PaddingValues0680j_4 = PaddingKt.m458PaddingValues0680j_4(Dp.m4514constructorimpl(16.0f));
            EnableWidgetDialogKt$$ExternalSyntheticLambda3 enableWidgetDialogKt$$ExternalSyntheticLambda3 = new EnableWidgetDialogKt$$ExternalSyntheticLambda3();
            enableWidgetDialogKt$$ExternalSyntheticLambda3.f$0 = str2;
            VarHandle.storeStoreFence();
            str4 = str2;
            function03 = function0;
            function04 = function02;
            ButtonKt.TextButton(function03, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, paddingValuesM458PaddingValues0680j_4, (MutableInteractionSource) null, (Function3) ComposableLambdaKt.rememberComposableLambda(-1297407490, true, enableWidgetDialogKt$$ExternalSyntheticLambda3, composerStartRestartGroup, 54), composerStartRestartGroup, ((i2 >> 6) & 14) | 817889280, 382);
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endNode();
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            str3 = str;
            str4 = str2;
            function03 = function0;
            function04 = function02;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            EnableWidgetDialogKt$$ExternalSyntheticLambda4 enableWidgetDialogKt$$ExternalSyntheticLambda4 = new EnableWidgetDialogKt$$ExternalSyntheticLambda4();
            enableWidgetDialogKt$$ExternalSyntheticLambda4.f$0 = str3;
            enableWidgetDialogKt$$ExternalSyntheticLambda4.f$1 = str4;
            enableWidgetDialogKt$$ExternalSyntheticLambda4.f$2 = function03;
            enableWidgetDialogKt$$ExternalSyntheticLambda4.f$3 = function04;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(enableWidgetDialogKt$$ExternalSyntheticLambda4);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x011f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void EnableWidgetDialog(boolean r19, com.android.systemui.statusbar.phone.SystemUIDialogFactory r20, java.lang.String r21, java.lang.String r22, kotlin.jvm.functions.Function0 r23, kotlin.jvm.functions.Function0 r24, androidx.compose.runtime.Composer r25, int r26) {
        /*
            Method dump skipped, instructions count: 364
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.ui.compose.EnableWidgetDialogKt.EnableWidgetDialog(boolean, com.android.systemui.statusbar.phone.SystemUIDialogFactory, java.lang.String, java.lang.String, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int):void");
    }
}
