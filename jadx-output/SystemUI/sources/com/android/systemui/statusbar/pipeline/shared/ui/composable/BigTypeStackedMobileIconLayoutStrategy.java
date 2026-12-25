package com.android.systemui.statusbar.pipeline.shared.ui.composable;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.material3.ContentColorKt;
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
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.TextUnit;
import com.android.systemui.statusbar.pipeline.mobile.ui.model.DualSim;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModel;
import com.android.systemui.statusbar.pipeline.shared.ui.composable.OplusStackedMobileIconLayoutStrategy;
import com.android.systemui.statusbar.pipeline.ui.viewmodel.OplusStackedMobileIconViewModel;
import com.heytap.accessory.constant.AFConstants;
import com.heytap.accessory.constant.FastPairConstants;
import com.oplus.transition.OplusAnimationController;
import com.oplus.transition.ShellContinuousTransitionController;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class BigTypeStackedMobileIconLayoutStrategy implements OplusStackedMobileIconLayoutStrategy {
    public static final BigTypeStackedMobileIconLayoutStrategy INSTANCE = new BigTypeStackedMobileIconLayoutStrategy();
    private static final String strategyName = "BigTypeLayout";

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.composable.OplusStackedMobileIconLayoutStrategy
    /* renamed from: SignalIcon-cf5BqRc, reason: not valid java name */
    public /* bridge */ /* synthetic */ void mo6824SignalIconcf5BqRc(DualSim dualSim, OplusStackedMobileIconViewModel oplusStackedMobileIconViewModel, long j, String str, Modifier modifier, Composer composer, int i) {
        super.mo6824SignalIconcf5BqRc(dualSim, oplusStackedMobileIconViewModel, j, str, modifier, composer, i);
    }

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.composable.OplusStackedMobileIconLayoutStrategy
    public void StackedMobileIcon(StackedMobileIconViewModel stackedMobileIconViewModel, OplusStackedMobileIconViewModel oplusStackedMobileIconViewModel, Modifier modifier, FontFamily fontFamily, FontWeight fontWeight, FontFamily fontFamily2, Composer composer, int i) {
        int i2;
        FontFamily fontFamily3;
        OplusStackedMobileIconViewModel oplusStackedMobileIconViewModel2;
        FontWeight fontWeight2;
        Composer composer2;
        StackedMobileIconViewModel stackedMobileIconViewModel2 = stackedMobileIconViewModel;
        FontFamily fontFamily4 = fontFamily2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-2129459493);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? composerStartRestartGroup.changed(stackedMobileIconViewModel2) : composerStartRestartGroup.changedInstance(stackedMobileIconViewModel2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? composerStartRestartGroup.changed(oplusStackedMobileIconViewModel) : composerStartRestartGroup.changedInstance(oplusStackedMobileIconViewModel) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changed(fontFamily) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changed(fontWeight) ? FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR : 8192;
        }
        if ((i & 196608) == 0) {
            i2 |= composerStartRestartGroup.changed(fontFamily4) ? 131072 : OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS;
        }
        if ((1572864 & i) == 0) {
            i2 |= composerStartRestartGroup.changed(this) ? ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE : OplusAnimationController.FLAG_ROOT_LEASH_PARENT_HAS_SCALE;
        }
        int i3 = 0;
        if (composerStartRestartGroup.shouldExecute((599187 & i2) != 599186, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2129459493, i2, -1, "com.android.systemui.statusbar.pipeline.shared.ui.composable.BigTypeStackedMobileIconLayoutStrategy.StackedMobileIcon (BigTypeStackedMobileIconLayoutStrategy.kt:49)");
            }
            DualSim dualSim = stackedMobileIconViewModel2.getDualSim();
            if (dualSim == null) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    BigTypeStackedMobileIconLayoutStrategy$$ExternalSyntheticLambda0 bigTypeStackedMobileIconLayoutStrategy$$ExternalSyntheticLambda0 = new BigTypeStackedMobileIconLayoutStrategy$$ExternalSyntheticLambda0(i3);
                    bigTypeStackedMobileIconLayoutStrategy$$ExternalSyntheticLambda0.f$0 = this;
                    bigTypeStackedMobileIconLayoutStrategy$$ExternalSyntheticLambda0.f$1 = stackedMobileIconViewModel2;
                    bigTypeStackedMobileIconLayoutStrategy$$ExternalSyntheticLambda0.f$2 = oplusStackedMobileIconViewModel;
                    bigTypeStackedMobileIconLayoutStrategy$$ExternalSyntheticLambda0.f$3 = modifier;
                    bigTypeStackedMobileIconLayoutStrategy$$ExternalSyntheticLambda0.f$4 = fontFamily;
                    bigTypeStackedMobileIconLayoutStrategy$$ExternalSyntheticLambda0.f$5 = fontWeight;
                    bigTypeStackedMobileIconLayoutStrategy$$ExternalSyntheticLambda0.f$6 = fontFamily4;
                    bigTypeStackedMobileIconLayoutStrategy$$ExternalSyntheticLambda0.f$7 = i;
                    VarHandle.storeStoreFence();
                    scopeUpdateScopeEndRestartGroup.updateScope(bigTypeStackedMobileIconLayoutStrategy$$ExternalSyntheticLambda0);
                    return;
                }
                return;
            }
            long j = ((Color) composerStartRestartGroup.consume(ContentColorKt.getLocalContentColor())).value;
            OplusStackedMobileIconDimensions dimensions = getDimensions();
            Alignment.Companion companion = Alignment.Companion;
            Alignment.Vertical bottom = companion.getBottom();
            int i4 = i2;
            Modifier modifierM468paddingqDBjuR0$default = PaddingKt.m468paddingqDBjuR0$default(modifier, dimensions.m6826getContentStartPaddingD9Ej5fM(), 0.0f, 0.0f, 0.0f, 14, null);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), bottom, composerStartRestartGroup, 48);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM468paddingqDBjuR0$default);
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
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            boolean roaming = stackedMobileIconViewModel.getRoaming();
            Modifier.Companion companion3 = Modifier.Companion;
            Modifier modifierDefaultStackedMobileTextModifier = OplusStackedMobileIconLayoutStrategyKt.defaultStackedMobileTextModifier(PaddingKt.m468paddingqDBjuR0$default(companion3, dimensions.m6837getRoamingTextStartPaddingD9Ej5fM(), 0.0f, dimensions.m6835getRoamingTextEndPaddingD9Ej5fM(), 0.0f, 10, null), dimensions);
            int i5 = i4 & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT;
            int i6 = i4 << 3;
            int i7 = i6 & 57344;
            int i8 = i6 & 458752;
            OplusStackedMobileIconLayoutStrategyKt.m6841RoamingTextTgFrcIs(roaming, oplusStackedMobileIconViewModel, j, modifierDefaultStackedMobileTextModifier, fontFamily, fontWeight, dimensions, composerStartRestartGroup, i5 | i7 | i8, 0);
            OplusStackedMobileIconLayoutStrategy.ComposeDefaultImpls.m6839SignalIcon$defaultFU0evQE(dualSim, oplusStackedMobileIconViewModel, j, stackedMobileIconViewModel.getContentDescription(), PaddingKt.m468paddingqDBjuR0$default(companion3, dimensions.m6827getMobileSignalIconStartPaddingD9Ej5fM(), 0.0f, 0.0f, 0.0f, 14, null), INSTANCE, composerStartRestartGroup, i5 | 196608, 0);
            oplusStackedMobileIconViewModel2 = oplusStackedMobileIconViewModel;
            stackedMobileIconViewModel2 = stackedMobileIconViewModel;
            OplusStackedMobileIconLayoutStrategyKt.m6840NetworkTypeTextY85pibM(stackedMobileIconViewModel2, oplusStackedMobileIconViewModel.getNetworkTypeTextInfo(), j, PaddingKt.m468paddingqDBjuR0$default(rowScopeInstance.align(companion3, companion.getCenterVertically()), dimensions.m6832getNetworkTypeTextStartPaddingD9Ej5fM(), 0.0f, dimensions.m6830getNetworkTypeTextEndPaddingD9Ej5fM(), 0.0f, 10, null), fontFamily, fontWeight, fontFamily4, dimensions, TextUnit.m4582boximpl(dimensions.m6831getNetworkTypeTextPrefixFontSizeXSAIIZE()), TextUnit.m4582boximpl(dimensions.m6833getNetworkTypeTextSuffixFontSizeXSAIIZE()), composerStartRestartGroup, (i4 & 14) | i7 | i8 | (i6 & 3670016), 0);
            fontFamily4 = fontFamily4;
            composer2 = composerStartRestartGroup;
            fontWeight2 = fontWeight;
            fontFamily3 = fontFamily;
            composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            fontFamily3 = fontFamily;
            oplusStackedMobileIconViewModel2 = oplusStackedMobileIconViewModel;
            fontWeight2 = fontWeight;
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            BigTypeStackedMobileIconLayoutStrategy$$ExternalSyntheticLambda0 bigTypeStackedMobileIconLayoutStrategy$$ExternalSyntheticLambda02 = new BigTypeStackedMobileIconLayoutStrategy$$ExternalSyntheticLambda0(1);
            bigTypeStackedMobileIconLayoutStrategy$$ExternalSyntheticLambda02.f$0 = this;
            bigTypeStackedMobileIconLayoutStrategy$$ExternalSyntheticLambda02.f$1 = stackedMobileIconViewModel2;
            bigTypeStackedMobileIconLayoutStrategy$$ExternalSyntheticLambda02.f$2 = oplusStackedMobileIconViewModel2;
            bigTypeStackedMobileIconLayoutStrategy$$ExternalSyntheticLambda02.f$3 = modifier;
            bigTypeStackedMobileIconLayoutStrategy$$ExternalSyntheticLambda02.f$4 = fontFamily3;
            bigTypeStackedMobileIconLayoutStrategy$$ExternalSyntheticLambda02.f$5 = fontWeight2;
            bigTypeStackedMobileIconLayoutStrategy$$ExternalSyntheticLambda02.f$6 = fontFamily4;
            bigTypeStackedMobileIconLayoutStrategy$$ExternalSyntheticLambda02.f$7 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup2.updateScope(bigTypeStackedMobileIconLayoutStrategy$$ExternalSyntheticLambda02);
        }
    }

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.composable.OplusStackedMobileIconLayoutStrategy
    public OplusStackedMobileIconDimensions getDimensions() {
        return OplusStackedMobileIconDimensions.Companion.bigType();
    }

    @Override // com.android.systemui.statusbar.pipeline.shared.ui.composable.OplusStackedMobileIconLayoutStrategy
    public String getStrategyName() {
        return strategyName;
    }
}
