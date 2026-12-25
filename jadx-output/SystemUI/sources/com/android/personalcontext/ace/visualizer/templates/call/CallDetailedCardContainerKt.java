package com.android.personalcontext.ace.visualizer.templates.call;

import android.app.RemoteAction;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.IntrinsicKt;
import androidx.compose.foundation.layout.IntrinsicSize;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.CardColors;
import androidx.compose.material3.CardDefaults;
import androidx.compose.material3.CardKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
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
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.unit.Dp;
import com.android.personalcontext.ace.visualizer.templates.call.CallVisualizerRow;
import com.android.personalcontext.ace.visualizer.templates.call.CallVisualizerRowItemText;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class CallDetailedCardContainerKt {
    private static final String TAG = "CallDetailedCardContainer";

    public static final void CallDetailedCardContainer(CallVisualizerDetailedCard callVisualizerDetailedCard, Composer composer, int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1569441233);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(callVisualizerDetailedCard) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1569441233, i2, -1, "com.android.personalcontext.ace.visualizer.templates.call.CallDetailedCardContainer (CallDetailedCardContainer.kt:62)");
            }
            composer2 = composerStartRestartGroup;
            CardColors cardColorsM1128cardColorsro_MJ88 = CardDefaults.INSTANCE.m1128cardColorsro_MJ88(MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m1195getSurfaceContainerLowest0d7_KjU(), 0L, 0L, 0L, composer2, 0, 14);
            RoundedCornerShape roundedCornerShapeM637RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m637RoundedCornerShape0680j_4(CallWidgetConstants.INSTANCE.m5309getRoundedCornerSizeLargeD9Ej5fM());
            CallDetailedCardContainerKt$$ExternalSyntheticLambda0 callDetailedCardContainerKt$$ExternalSyntheticLambda0 = new CallDetailedCardContainerKt$$ExternalSyntheticLambda0();
            callDetailedCardContainerKt$$ExternalSyntheticLambda0.f$0 = callVisualizerDetailedCard;
            VarHandle.storeStoreFence();
            CardKt.Card(null, roundedCornerShapeM637RoundedCornerShape0680j_4, cardColorsM1128cardColorsro_MJ88, null, null, ComposableLambdaKt.rememberComposableLambda(2019065923, true, callDetailedCardContainerKt$$ExternalSyntheticLambda0, composer2, 54), composer2, 196608, 25);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            CallDetailedCardContainerKt$$ExternalSyntheticLambda1 callDetailedCardContainerKt$$ExternalSyntheticLambda1 = new CallDetailedCardContainerKt$$ExternalSyntheticLambda1();
            callDetailedCardContainerKt$$ExternalSyntheticLambda1.f$0 = callVisualizerDetailedCard;
            callDetailedCardContainerKt$$ExternalSyntheticLambda1.f$1 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(callDetailedCardContainerKt$$ExternalSyntheticLambda1);
        }
    }

    public static final void CardHeader(String str, RemoteAction remoteAction, Composer composer, int i) {
        RemoteAction remoteAction2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1724906042);
        int i2 = i | (composerStartRestartGroup.changed(str) ? 4 : 2) | (composerStartRestartGroup.changedInstance(remoteAction) ? 32 : 16);
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1724906042, i2, -1, "com.android.personalcontext.ace.visualizer.templates.call.CardHeader (CallDetailedCardContainer.kt:158)");
            }
            Modifier.Companion companion = Modifier.Companion;
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getSpaceBetween(), Alignment.Companion.getCenterVertically(), composerStartRestartGroup, 54);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default);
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
            Modifier modifierWeight = RowScopeInstance.INSTANCE.weight(companion, 1.0f, false);
            MaterialTheme materialTheme = MaterialTheme.INSTANCE;
            TextKt.m1734TextNvy7gAk(str, modifierWeight, materialTheme.getColorScheme(composerStartRestartGroup, 0).m1172getOnSurface0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, materialTheme.getTypography(composerStartRestartGroup, 0).getTitleLargeEmphasized(), composerStartRestartGroup, i2 & 14, 0, 131064);
            composer2 = composerStartRestartGroup;
            SpacerKt.Spacer(SizeKt.m509width3ABfNKs(companion, Dp.m4514constructorimpl(0.0f)), composer2, 6);
            remoteAction2 = remoteAction;
            if (remoteAction2 == null) {
                composer2.startReplaceGroup(382754421);
            } else {
                composer2.startReplaceGroup(382754422);
                SourceNavigationButton(remoteAction2, composer2, 0);
            }
            composer2.endReplaceGroup();
            composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            remoteAction2 = remoteAction;
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            CallDetailedCardContainerKt$$ExternalSyntheticLambda2 callDetailedCardContainerKt$$ExternalSyntheticLambda2 = new CallDetailedCardContainerKt$$ExternalSyntheticLambda2();
            callDetailedCardContainerKt$$ExternalSyntheticLambda2.f$0 = str;
            callDetailedCardContainerKt$$ExternalSyntheticLambda2.f$1 = remoteAction2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(callDetailedCardContainerKt$$ExternalSyntheticLambda2);
        }
    }

    public static final void CardRow(CallVisualizerRow callVisualizerRow, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(1805296782);
        int i2 = i | (composerStartRestartGroup.changed(callVisualizerRow) ? 4 : 2);
        int i3 = 0;
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1805296782, i2, -1, "com.android.personalcontext.ace.visualizer.templates.call.CardRow (CallDetailedCardContainer.kt:93)");
            }
            Modifier.Companion companion = Modifier.Companion;
            Modifier modifierHeight = IntrinsicKt.height(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), IntrinsicSize.Min);
            Arrangement arrangement = Arrangement.INSTANCE;
            Arrangement.Horizontal start = arrangement.getStart();
            Alignment.Companion companion2 = Alignment.Companion;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(start, companion2.getTop(), composerStartRestartGroup, 0);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierHeight);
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
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            if (callVisualizerRow instanceof CallVisualizerRow.FullLength) {
                composerStartRestartGroup.startReplaceGroup(-835810050);
                Modifier modifierFillMaxHeight$default = SizeKt.fillMaxHeight$default(RowScope.weight$default(rowScopeInstance, companion, 1.0f, false, 2, null), 0.0f, 1, null);
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion2.getStart(), composerStartRestartGroup, 0);
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxHeight$default);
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
                CardRowItem(((CallVisualizerRow.FullLength) callVisualizerRow).getValue().getItem(), composerStartRestartGroup, 0);
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceGroup();
            } else {
                if (!(callVisualizerRow instanceof CallVisualizerRow.HalfHalfSplit)) {
                    throw TextFieldImplKt$$ExternalSyntheticOutline0.m(composerStartRestartGroup, -1550983712);
                }
                composerStartRestartGroup.startReplaceGroup(-835600459);
                Modifier modifierFillMaxHeight$default2 = SizeKt.fillMaxHeight$default(RowScope.weight$default(rowScopeInstance, companion, 1.0f, false, 2, null), 0.0f, 1, null);
                MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion2.getStart(), composerStartRestartGroup, 0);
                int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxHeight$default2);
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
                ChangeSize$$ExternalSyntheticOutline0.m(companion3, composerM2598constructorimpl3, measurePolicyColumnMeasurePolicy2, composerM2598constructorimpl3, currentCompositionLocalMap3);
                Updater.m2602setimpl(composerM2598constructorimpl3, modifierMaterializeModifier3, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion3, composerM2598constructorimpl3, Integer.valueOf(iHashCode3), composerM2598constructorimpl3));
                CallVisualizerRow.HalfHalfSplit halfHalfSplit = (CallVisualizerRow.HalfHalfSplit) callVisualizerRow;
                CardRowItem(halfHalfSplit.getValue().getItemOne(), composerStartRestartGroup, 0);
                composerStartRestartGroup.endNode();
                SpacerKt.Spacer(SizeKt.m509width3ABfNKs(companion, Dp.m4514constructorimpl(4.0f)), composerStartRestartGroup, 6);
                Modifier modifierFillMaxHeight$default3 = SizeKt.fillMaxHeight$default(RowScope.weight$default(rowScopeInstance, companion, 1.0f, false, 2, null), 0.0f, 1, null);
                MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion2.getStart(), composerStartRestartGroup, 0);
                int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxHeight$default3);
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
                ChangeSize$$ExternalSyntheticOutline0.m(companion3, composerM2598constructorimpl4, measurePolicyColumnMeasurePolicy3, composerM2598constructorimpl4, currentCompositionLocalMap4);
                Updater.m2602setimpl(composerM2598constructorimpl4, modifierMaterializeModifier4, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion3, composerM2598constructorimpl4, Integer.valueOf(iHashCode4), composerM2598constructorimpl4));
                CardRowItem(halfHalfSplit.getValue().getItemTwo(), composerStartRestartGroup, 0);
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceGroup();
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
            CallDetailedCardContainerKt$$ExternalSyntheticLambda3 callDetailedCardContainerKt$$ExternalSyntheticLambda3 = new CallDetailedCardContainerKt$$ExternalSyntheticLambda3(i3);
            callDetailedCardContainerKt$$ExternalSyntheticLambda3.f$0 = callVisualizerRow;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(callDetailedCardContainerKt$$ExternalSyntheticLambda3);
        }
    }

    public static final void CardRowItem(CallVisualizerRowItem callVisualizerRowItem, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-1650604760);
        int i2 = i | (composerStartRestartGroup.changed(callVisualizerRowItem) ? 4 : 2);
        int i3 = 0;
        int i4 = 1;
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1650604760, i2, -1, "com.android.personalcontext.ace.visualizer.templates.call.CardRowItem (CallDetailedCardContainer.kt:117)");
            }
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, null);
            RoundedCornerShape roundedCornerShapeM637RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m637RoundedCornerShape0680j_4(CallWidgetConstants.INSTANCE.m5310getRoundedCornerSizeMediumD9Ej5fM());
            long jM1192getSurfaceContainerHigh0d7_KjU = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 0).m1192getSurfaceContainerHigh0d7_KjU();
            CallDetailedCardContainerKt$$ExternalSyntheticLambda7 callDetailedCardContainerKt$$ExternalSyntheticLambda7 = new CallDetailedCardContainerKt$$ExternalSyntheticLambda7(i3);
            callDetailedCardContainerKt$$ExternalSyntheticLambda7.f$0 = callVisualizerRowItem;
            VarHandle.storeStoreFence();
            SurfaceKt.m1638SurfaceT9BRK9s(modifierFillMaxSize$default, roundedCornerShapeM637RoundedCornerShape0680j_4, jM1192getSurfaceContainerHigh0d7_KjU, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-541482643, true, callDetailedCardContainerKt$$ExternalSyntheticLambda7, composerStartRestartGroup, 54), composerStartRestartGroup, 12582918, 120);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            CallDetailedCardContainerKt$$ExternalSyntheticLambda7 callDetailedCardContainerKt$$ExternalSyntheticLambda72 = new CallDetailedCardContainerKt$$ExternalSyntheticLambda7(i4);
            callDetailedCardContainerKt$$ExternalSyntheticLambda72.f$0 = callVisualizerRowItem;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(callDetailedCardContainerKt$$ExternalSyntheticLambda72);
        }
    }

    public static final TextStyle CardRowItem$getTextSize(CallVisualizerRowItemText.TextSize textSize, Composer composer) {
        TextStyle labelSmall;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1902627204, 0, -1, "com.android.personalcontext.ace.visualizer.templates.call.CardRowItem.getTextSize (CallDetailedCardContainer.kt:120)");
        }
        int iOrdinal = textSize.ordinal();
        if (iOrdinal == 1) {
            composer.startReplaceGroup(1231329734);
            labelSmall = MaterialTheme.INSTANCE.getTypography(composer, 0).getLabelSmall();
            composer.endReplaceGroup();
        } else if (iOrdinal == 2) {
            composer.startReplaceGroup(1231331879);
            labelSmall = MaterialTheme.INSTANCE.getTypography(composer, 0).getTitleMedium();
            composer.endReplaceGroup();
        } else if (iOrdinal != 3) {
            composer.startReplaceGroup(1231336135);
            labelSmall = MaterialTheme.INSTANCE.getTypography(composer, 0).getLabelMedium();
            composer.endReplaceGroup();
        } else {
            composer.startReplaceGroup(1231334032);
            labelSmall = MaterialTheme.INSTANCE.getTypography(composer, 0).getTitleLargeEmphasized();
            composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return labelSmall;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void SourceNavigationButton(android.app.RemoteAction r12, androidx.compose.runtime.Composer r13, int r14) {
        /*
            r0 = 834206411(0x31b8facb, float:5.3836167E-9)
            androidx.compose.runtime.Composer r8 = r13.startRestartGroup(r0)
            boolean r13 = r8.changedInstance(r12)
            r11 = 2
            if (r13 == 0) goto L10
            r13 = 4
            goto L11
        L10:
            r13 = r11
        L11:
            r13 = r13 | r14
            r14 = r13 & 3
            r1 = 1
            if (r14 == r11) goto L19
            r14 = r1
            goto L1a
        L19:
            r14 = 0
        L1a:
            r2 = r13 & 1
            boolean r14 = r8.shouldExecute(r14, r2)
            if (r14 == 0) goto L9e
            boolean r14 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r14 == 0) goto L2e
            r14 = -1
            java.lang.String r2 = "com.android.personalcontext.ace.visualizer.templates.call.SourceNavigationButton (CallDetailedCardContainer.kt:176)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r13, r14, r2)
        L2e:
            androidx.compose.runtime.ProvidableCompositionLocal r13 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalContext()
            java.lang.Object r13 = r8.consume(r13)
            android.content.Context r13 = (android.content.Context) r13
            java.lang.CharSequence r14 = r12.getContentDescription()
            java.lang.String r14 = r14.toString()
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            com.android.personalcontext.ace.visualizer.templates.call.CallWidgetConstants r2 = com.android.personalcontext.ace.visualizer.templates.call.CallWidgetConstants.INSTANCE
            float r2 = r2.m5305getIconSizeLargeD9Ej5fM()
            androidx.compose.ui.Modifier r2 = androidx.compose.foundation.layout.SizeKt.m504size3ABfNKs(r0, r2)
            boolean r0 = r8.changedInstance(r12)
            boolean r3 = r8.changedInstance(r13)
            r0 = r0 | r3
            java.lang.Object r3 = r8.rememberedValue()
            if (r0 != 0) goto L63
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r3 != r0) goto L72
        L63:
            com.android.personalcontext.ace.visualizer.templates.call.CallDetailedCardContainerKt$$ExternalSyntheticLambda4 r3 = new com.android.personalcontext.ace.visualizer.templates.call.CallDetailedCardContainerKt$$ExternalSyntheticLambda4
            r3.<init>()
            r3.f$0 = r12
            r3.f$1 = r13
            java.lang.invoke.VarHandle.storeStoreFence()
            r8.updateRememberedValue(r3)
        L72:
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
            com.android.personalcontext.ace.visualizer.templates.call.CallDetailedCardContainerKt$$ExternalSyntheticLambda3 r13 = new com.android.personalcontext.ace.visualizer.templates.call.CallDetailedCardContainerKt$$ExternalSyntheticLambda3
            r13.<init>(r1)
            r13.f$0 = r14
            java.lang.invoke.VarHandle.storeStoreFence()
            r14 = 54
            r0 = 251421165(0xefc61ed, float:6.2217095E-30)
            androidx.compose.runtime.internal.ComposableLambda r7 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r0, r1, r13, r8, r14)
            r9 = 1572912(0x180030, float:2.204119E-39)
            r10 = 60
            r1 = r3
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            androidx.compose.material3.IconButtonKt.IconButton(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            boolean r13 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r13 == 0) goto La1
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto La1
        L9e:
            r8.skipToGroupEnd()
        La1:
            androidx.compose.runtime.ScopeUpdateScope r13 = r8.endRestartGroup()
            if (r13 == 0) goto Lb4
            com.android.personalcontext.ace.visualizer.templates.call.CallDetailedCardContainerKt$$ExternalSyntheticLambda3 r14 = new com.android.personalcontext.ace.visualizer.templates.call.CallDetailedCardContainerKt$$ExternalSyntheticLambda3
            r14.<init>(r11)
            r14.f$0 = r12
            java.lang.invoke.VarHandle.storeStoreFence()
            r13.updateScope(r14)
        Lb4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.personalcontext.ace.visualizer.templates.call.CallDetailedCardContainerKt.SourceNavigationButton(android.app.RemoteAction, androidx.compose.runtime.Composer, int):void");
    }
}
