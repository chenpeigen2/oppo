package com.android.personalcontext.ace.visualizer.templates.call;

import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimationModifierKt;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class CallGeneralCardsContainerKt$$ExternalSyntheticLambda1 implements Function3 {
    public /* synthetic */ MutableState f$0;
    public /* synthetic */ CallVisualizerGeneralCard f$1;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
        MutableState mutableState = this.f$0;
        CallVisualizerGeneralCard callVisualizerGeneralCard = this.f$1;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if (composer.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-309669140, iIntValue, -1, "com.android.personalcontext.ace.visualizer.templates.call.CallGeneralCardContainer.<anonymous> (CallGeneralCardsContainer.kt:167)");
            }
            Modifier.Companion companion = Modifier.Companion;
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null);
            Object objRememberedValue = composer.rememberedValue();
            Composer.Companion companion2 = Composer.Companion;
            if (objRememberedValue == companion2.getEmpty()) {
                objRememberedValue = new CallGeneralCardsContainerKt$$ExternalSyntheticLambda3(0);
                composer.updateRememberedValue(objRememberedValue);
            }
            Modifier modifierSemantics = SemanticsModifierKt.semantics(modifierFillMaxWidth$default, true, (Function1) objRememberedValue);
            Object objRememberedValue2 = composer.rememberedValue();
            Object obj4 = objRememberedValue2;
            if (objRememberedValue2 == companion2.getEmpty()) {
                CallGeneralCardsContainerKt$$ExternalSyntheticLambda4 callGeneralCardsContainerKt$$ExternalSyntheticLambda4 = new CallGeneralCardsContainerKt$$ExternalSyntheticLambda4();
                callGeneralCardsContainerKt$$ExternalSyntheticLambda4.f$0 = mutableState;
                VarHandle.storeStoreFence();
                composer.updateRememberedValue(callGeneralCardsContainerKt$$ExternalSyntheticLambda4);
                obj4 = callGeneralCardsContainerKt$$ExternalSyntheticLambda4;
            }
            Modifier modifierM464padding3ABfNKs = PaddingKt.m464padding3ABfNKs(ClickableKt.m161clickableoSLSa3U$default(modifierSemantics, false, null, null, (Function0) obj4, 15), Dp.m4514constructorimpl(16.0f));
            Arrangement arrangement = Arrangement.INSTANCE;
            Arrangement.Vertical top = arrangement.getTop();
            Alignment.Companion companion3 = Alignment.Companion;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(top, companion3.getStart(), composer, 0);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM464padding3ABfNKs);
            ComposeUiNode.Companion companion4 = ComposeUiNode.Companion;
            Function0 constructor = companion4.getConstructor();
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
            ChangeSize$$ExternalSyntheticOutline0.m(companion4, composerM2598constructorimpl, measurePolicyColumnMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
            Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion4, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement.getStart(), companion3.getTop(), composer, 48);
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default2);
            Function0 constructor2 = companion4.getConstructor();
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
            ChangeSize$$ExternalSyntheticOutline0.m(companion4, composerM2598constructorimpl2, measurePolicyRowMeasurePolicy, composerM2598constructorimpl2, currentCompositionLocalMap2);
            Updater.m2602setimpl(composerM2598constructorimpl2, modifierMaterializeModifier2, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion4, composerM2598constructorimpl2, Integer.valueOf(iHashCode2), composerM2598constructorimpl2));
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            if (callVisualizerGeneralCard.getDataSource() != null) {
                composer.startReplaceGroup(-431945188);
                CallGeneralCardsContainerKt.SourceIcon(callVisualizerGeneralCard.getDataSource(), composer, 0);
                SpacerKt.Spacer(SizeKt.m509width3ABfNKs(companion, Dp.m4514constructorimpl(16.0f)), composer, 6);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-431810958);
                SpacerKt.Spacer(SizeKt.m509width3ABfNKs(companion, Dp.m4514constructorimpl(Dp.m4514constructorimpl(16.0f) + CallWidgetConstants.INSTANCE.m5305getIconSizeLargeD9Ej5fM())), composer, 6);
                composer.endReplaceGroup();
            }
            Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, companion, 1.0f, false, 2, null);
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion3.getStart(), composer, 0);
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer, modifierWeight$default);
            Function0 constructor3 = companion4.getConstructor();
            if (composer.getApplier() == null) {
                ComposablesKt.invalidApplier();
                throw null;
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor3);
            } else {
                composer.useNode();
            }
            Composer composerM2598constructorimpl3 = Updater.m2598constructorimpl(composer);
            ChangeSize$$ExternalSyntheticOutline0.m(companion4, composerM2598constructorimpl3, measurePolicyColumnMeasurePolicy2, composerM2598constructorimpl3, currentCompositionLocalMap3);
            Updater.m2602setimpl(composerM2598constructorimpl3, modifierMaterializeModifier3, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion4, composerM2598constructorimpl3, Integer.valueOf(iHashCode3), composerM2598constructorimpl3));
            MaterialTheme materialTheme = MaterialTheme.INSTANCE;
            TextStyle titleMedium = materialTheme.getTypography(composer, 0).getTitleMedium();
            TextStyle bodySmall = materialTheme.getTypography(composer, 0).getBodySmall();
            float fM4585getValueimpl = (TextUnit.m4585getValueimpl(titleMedium.m4244getLineHeightXSAIIZE()) - TextUnit.m4585getValueimpl(bodySmall.m4244getLineHeightXSAIIZE())) / 2.0f;
            if (fM4585getValueimpl < 0.0f) {
                fM4585getValueimpl = 0.0f;
            }
            long sp = TextUnitKt.getSp((int) fM4585getValueimpl);
            Density density = (Density) composer.consume(CompositionLocalsKt.getLocalDensity());
            float fMo235toDpu2uoSUM = density.mo235toDpu2uoSUM(density.mo238toPxR2X_6o(sp));
            Modifier modifierFillMaxWidth$default3 = SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null);
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(arrangement.getSpaceBetween(), companion3.getTop(), composer, 54);
            int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap4 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default3);
            Function0 constructor4 = companion4.getConstructor();
            if (composer.getApplier() == null) {
                ComposablesKt.invalidApplier();
                throw null;
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor4);
            } else {
                composer.useNode();
            }
            Composer composerM2598constructorimpl4 = Updater.m2598constructorimpl(composer);
            ChangeSize$$ExternalSyntheticOutline0.m(companion4, composerM2598constructorimpl4, measurePolicyRowMeasurePolicy2, composerM2598constructorimpl4, currentCompositionLocalMap4);
            Updater.m2602setimpl(composerM2598constructorimpl4, modifierMaterializeModifier4, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion4, composerM2598constructorimpl4, Integer.valueOf(iHashCode4), composerM2598constructorimpl4));
            TextKt.m1734TextNvy7gAk(callVisualizerGeneralCard.getTitle(), AnimationModifierKt.animateContentSize$default(rowScopeInstance.weight(companion, 1.0f, false), null, 3), materialTheme.getColorScheme(composer, 0).m1172getOnSurface0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, TextOverflow.Companion.m4485getEllipsisgIe3tQ8(), false, ((Boolean) mutableState.getValue()).booleanValue() ? 2 : 1, 0, null, titleMedium, composer, 0, 384, 110584);
            SpacerKt.Spacer(SizeKt.m509width3ABfNKs(companion, Dp.m4514constructorimpl(8.0f)), composer, 6);
            int i = 0;
            TextKt.m1734TextNvy7gAk(callVisualizerGeneralCard.getDate(), PaddingKt.m468paddingqDBjuR0$default(companion, 0.0f, fMo235toDpu2uoSUM, 0.0f, 0.0f, 13, null), materialTheme.getColorScheme(composer, 0).m1173getOnSurfaceVariant0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bodySmall, composer, 0, 0, 131064);
            composer.endNode();
            composer.endNode();
            SpacerKt.Spacer(SizeKt.m509width3ABfNKs(companion, Dp.m4514constructorimpl(4.0f)), composer, 6);
            CallGeneralCardsContainerKt.ExpandIcon(((Boolean) mutableState.getValue()).booleanValue(), composer, 0);
            composer.endNode();
            String detailedText = callVisualizerGeneralCard.getDetailedText();
            if (detailedText == null) {
                composer.startReplaceGroup(1423643716);
            } else {
                composer.startReplaceGroup(1423643717);
                SpacerKt.Spacer(SizeKt.m491height3ABfNKs(companion, Dp.m4514constructorimpl(6.0f)), composer, 6);
                CallGeneralCardsContainerKt.CallGeneralCardText(((Boolean) mutableState.getValue()).booleanValue(), detailedText, callVisualizerGeneralCard.getDetailedTextIcon(), composer, 0);
            }
            composer.endReplaceGroup();
            boolean zBooleanValue = ((Boolean) mutableState.getValue()).booleanValue();
            CallGeneralCardsContainerKt$$ExternalSyntheticLambda5 callGeneralCardsContainerKt$$ExternalSyntheticLambda5 = new CallGeneralCardsContainerKt$$ExternalSyntheticLambda5(i);
            callGeneralCardsContainerKt$$ExternalSyntheticLambda5.f$0 = callVisualizerGeneralCard;
            VarHandle.storeStoreFence();
            AnimatedVisibilityKt.AnimatedVisibility(columnScopeInstance, zBooleanValue, (Modifier) null, (EnterTransition) null, (ExitTransition) null, (String) null, ComposableLambdaKt.rememberComposableLambda(2014332474, true, callGeneralCardsContainerKt$$ExternalSyntheticLambda5, composer, 54), composer, 1572870, 30);
            composer.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
