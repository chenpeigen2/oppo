package com.android.systemui.qs.panels.ui.compose.toolbar;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.BasicMarqueeKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.IndicationNodeFactory;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.RippleKt;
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
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.common.ui.compose.IconKt;
import com.android.systemui.globalactions.ui.viewmodel.GlobalActionUiState;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class PowerMenuKt {
    public static final void ActionRow(GlobalActionUiState.Visible visible, Modifier modifier, Composer composer, int i) {
        int i2;
        Modifier modifier2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1068121414);
        int i3 = i | (composerStartRestartGroup.changed(visible) ? 4 : 2) | 48;
        if (composerStartRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            Modifier.Companion companion = Modifier.Companion;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1068121414, i3, -1, "com.android.systemui.qs.panels.ui.compose.toolbar.ActionRow (PowerMenu.kt:92)");
            }
            Arrangement arrangement = Arrangement.INSTANCE;
            PowerMenuConstants powerMenuConstants = PowerMenuConstants.INSTANCE;
            Arrangement.HorizontalOrVertical horizontalOrVerticalM384spacedBy0680j_4 = arrangement.m384spacedBy0680j_4(powerMenuConstants.m6489getActionIconTextSpacingD9Ej5fM());
            Alignment.Vertical centerVertically = Alignment.Companion.getCenterVertically();
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null);
            int iM4074getButtono7Vup1c = Role.Companion.m4074getButtono7Vup1c();
            Function0 onClick = visible.getOnClick();
            IndicationNodeFactory indicationNodeFactoryM1556rippleH2RKhps$default = RippleKt.m1556rippleH2RKhps$default(Dp.Companion.m4522getUnspecifiedD9Ej5fM(), 4, 0L, true);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Modifier modifierM491height3ABfNKs = SizeKt.m491height3ABfNKs(PaddingKt.m466paddingVpY3zN4$default(ClickableKt.m159clickableO2vRcR0$default(modifierFillMaxWidth$default, (MutableInteractionSource) objRememberedValue, indicationNodeFactoryM1556rippleH2RKhps$default, false, null, Role.m4072boximpl(iM4074getButtono7Vup1c), onClick, 12), powerMenuConstants.m6488getActionHorizontalPaddingD9Ej5fM(), 0.0f, 2, null), powerMenuConstants.m6487getActionHeightD9Ej5fM());
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM384spacedBy0680j_4, centerVertically, composerStartRestartGroup, 54);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM491height3ABfNKs);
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
            IconKt.m5562IconFNF3uiM(visible.getIcon(), null, 0L, composerStartRestartGroup, 0, 6);
            i2 = 1;
            TextKt.m1734TextNvy7gAk(StringResources_androidKt.stringResource(visible.getTextResId(), composerStartRestartGroup, 0), BasicMarqueeKt.m144basicMarquee1Mj1MLw$default(companion, 0, 0, 63), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, 48, 0, 262140);
            composerStartRestartGroup = composerStartRestartGroup;
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = companion;
        } else {
            i2 = 1;
            composerStartRestartGroup.skipToGroupEnd();
            modifier2 = modifier;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            PowerMenuKt$$ExternalSyntheticLambda1 powerMenuKt$$ExternalSyntheticLambda1 = new PowerMenuKt$$ExternalSyntheticLambda1(i2);
            powerMenuKt$$ExternalSyntheticLambda1.f$1 = visible;
            powerMenuKt$$ExternalSyntheticLambda1.f$0 = modifier2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(powerMenuKt$$ExternalSyntheticLambda1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void PowerMenu(com.android.systemui.qs.panels.ui.viewmodel.toolbar.PowerMenuViewModel.Factory r10, kotlin.jvm.functions.Function0 r11, androidx.compose.ui.Modifier r12, androidx.compose.runtime.Composer r13, int r14, int r15) {
        /*
            Method dump skipped, instructions count: 248
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.panels.ui.compose.toolbar.PowerMenuKt.PowerMenu(com.android.systemui.qs.panels.ui.viewmodel.toolbar.PowerMenuViewModel$Factory, kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
    }
}
