package com.android.systemui.volume.panel.component.bottombar.ui;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.SizeKt;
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
import androidx.compose.ui.unit.Dp;
import com.android.compose.PlatformButtonsKt;
import com.android.systemui.volume.panel.component.bottombar.ui.viewmodel.BottomBarViewModel;
import com.android.systemui.volume.panel.ui.composable.ComposeVolumePanelUiComponent;
import com.android.systemui.volume.panel.ui.composable.VolumePanelComposeScope;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.KFunction;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class BottomBarComponent implements ComposeVolumePanelUiComponent {
    private final BottomBarViewModel viewModel;

    public BottomBarComponent(BottomBarViewModel bottomBarViewModel) {
        this.viewModel = bottomBarViewModel;
    }

    @Override // com.android.systemui.volume.panel.ui.composable.ComposeVolumePanelUiComponent
    public void Content(VolumePanelComposeScope volumePanelComposeScope, Modifier modifier, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(695359912);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(volumePanelComposeScope) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(this) ? 256 : 128;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(695359912, i2, -1, "com.android.systemui.volume.panel.component.bottombar.ui.BottomBarComponent.Content (BottomBarComponent.kt:46)");
            }
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(SizeKt.m493heightInVpY3zN4$default(modifier, Dp.m4514constructorimpl(volumePanelComposeScope.isLargeScreen() ? 54.0f : 48.0f), 0.0f, 2, null), 0.0f, 1, null);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getSpaceBetween(), Alignment.Companion.getCenterVertically(), composerStartRestartGroup, 54);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default);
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
            BottomBarViewModel bottomBarViewModel = this.viewModel;
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(bottomBarViewModel);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.Companion.getEmpty()) {
                BottomBarComponent$Content$1$1$1 bottomBarComponent$Content$1$1$1 = new BottomBarComponent$Content$1$1$1(0, bottomBarViewModel, BottomBarViewModel.class, "onSettingsClicked", "onSettingsClicked()V", 0);
                composerStartRestartGroup.updateRememberedValue(bottomBarComponent$Content$1$1$1);
                objRememberedValue = bottomBarComponent$Content$1$1$1;
            }
            ComposableSingletons$BottomBarComponentKt composableSingletons$BottomBarComponentKt = ComposableSingletons$BottomBarComponentKt.INSTANCE;
            PlatformButtonsKt.PlatformOutlinedButton((Function0) ((KFunction) objRememberedValue), null, false, null, null, composableSingletons$BottomBarComponentKt.getLambda$714543523$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(), composerStartRestartGroup, 196608, 30);
            BottomBarViewModel bottomBarViewModel2 = this.viewModel;
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(bottomBarViewModel2);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.Companion.getEmpty()) {
                BottomBarComponent$Content$1$2$1 bottomBarComponent$Content$1$2$1 = new BottomBarComponent$Content$1$2$1(0, bottomBarViewModel2, BottomBarViewModel.class, "onDoneClicked", "onDoneClicked()V", 0);
                composerStartRestartGroup.updateRememberedValue(bottomBarComponent$Content$1$2$1);
                objRememberedValue2 = bottomBarComponent$Content$1$2$1;
            }
            PlatformButtonsKt.PlatformButton((Function0) ((KFunction) objRememberedValue2), null, false, null, null, null, composableSingletons$BottomBarComponentKt.getLambda$3420420$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(), composerStartRestartGroup, 1572864, 62);
            composerStartRestartGroup = composerStartRestartGroup;
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            BottomBarComponent$$ExternalSyntheticLambda0 bottomBarComponent$$ExternalSyntheticLambda0 = new BottomBarComponent$$ExternalSyntheticLambda0();
            bottomBarComponent$$ExternalSyntheticLambda0.f$0 = this;
            bottomBarComponent$$ExternalSyntheticLambda0.f$1 = volumePanelComposeScope;
            bottomBarComponent$$ExternalSyntheticLambda0.f$2 = modifier;
            bottomBarComponent$$ExternalSyntheticLambda0.f$3 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(bottomBarComponent$$ExternalSyntheticLambda0);
        }
    }
}
