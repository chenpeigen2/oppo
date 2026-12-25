package com.android.systemui.qs.ui.composable;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.ContentScope;
import com.android.systemui.compose.modifiers.SysuiTestTagKt;
import com.android.systemui.qs.panels.ui.compose.EditModeKt;
import com.android.systemui.qs.panels.ui.compose.TileDetailsKt;
import com.android.systemui.qs.panels.ui.viewmodel.DetailsViewModel;
import com.android.systemui.qs.panels.ui.viewmodel.EditModeViewModel;
import com.android.systemui.qs.ui.composable.QuickSettingsShade;
import com.android.systemui.qs.ui.composable.ShadeBodyState;
import com.android.systemui.qs.ui.viewmodel.QuickSettingsContainerViewModel;
import com.android.systemui.qs.ui.viewmodel.QuickSettingsShadeOverlayContentViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class QuickSettingsShadeOverlayKt$$ExternalSyntheticLambda3 implements Function4 {
    public /* synthetic */ QuickSettingsContainerViewModel f$0;
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ ContentScope f$2;
    public /* synthetic */ QuickSettingsShadeOverlayContentViewModel f$3;
    public /* synthetic */ MutableState f$4;

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        QuickSettingsContainerViewModel quickSettingsContainerViewModel = this.f$0;
        Modifier modifier = this.f$1;
        ContentScope contentScope = this.f$2;
        QuickSettingsShadeOverlayContentViewModel quickSettingsShadeOverlayContentViewModel = this.f$3;
        MutableState mutableState = this.f$4;
        ShadeBodyState shadeBodyState = (ShadeBodyState) obj2;
        Composer composer = (Composer) obj3;
        int iIntValue = ((Integer) obj4).intValue();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1745557928, iIntValue, -1, "com.android.systemui.qs.ui.composable.QuickSettingsContainer.<anonymous> (QuickSettingsShadeOverlay.kt:305)");
        }
        if (Intrinsics.areEqual(shadeBodyState, ShadeBodyState.Editing.INSTANCE)) {
            composer.startReplaceGroup(-1547700304);
            EditModeViewModel editModeViewModel = quickSettingsContainerViewModel.getEditModeViewModel();
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, null);
            QuickSettingsShade.Dimensions dimensions = QuickSettingsShade.Dimensions.INSTANCE;
            EditModeKt.EditMode(editModeViewModel, PaddingKt.m465paddingVpY3zN4(modifierFillMaxWidth$default, dimensions.getHorizontalPadding(composer, 6), dimensions.getVerticalPadding(composer, 6)), composer, 0, 0);
            composer.endReplaceGroup();
        } else if (Intrinsics.areEqual(shadeBodyState, ShadeBodyState.TileDetails.INSTANCE)) {
            composer.startReplaceGroup(-1547179101);
            DetailsViewModel detailsViewModel = quickSettingsContainerViewModel.getDetailsViewModel();
            Object objRememberedValue = composer.rememberedValue();
            Object obj5 = objRememberedValue;
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                QuickSettingsShadeOverlayKt$$ExternalSyntheticLambda5 quickSettingsShadeOverlayKt$$ExternalSyntheticLambda5 = new QuickSettingsShadeOverlayKt$$ExternalSyntheticLambda5(0);
                quickSettingsShadeOverlayKt$$ExternalSyntheticLambda5.f$0 = mutableState;
                VarHandle.storeStoreFence();
                composer.updateRememberedValue(quickSettingsShadeOverlayKt$$ExternalSyntheticLambda5);
                obj5 = quickSettingsShadeOverlayKt$$ExternalSyntheticLambda5;
            }
            TileDetailsKt.TileDetails(modifier, detailsViewModel, (Function0) obj5, composer, 384, 0);
            composer.endReplaceGroup();
        } else {
            if (!Intrinsics.areEqual(shadeBodyState, ShadeBodyState.Default.INSTANCE)) {
                throw TextFieldImplKt$$ExternalSyntheticOutline0.m(composer, -1851041808);
            }
            composer.startReplaceGroup(-1546912346);
            QuickSettingsShadeOverlayKt.QuickSettingsLayout(contentScope, quickSettingsContainerViewModel, quickSettingsShadeOverlayContentViewModel.getToolbarViewModelFactory(), quickSettingsShadeOverlayContentViewModel.getBuildNumberViewModelFactory(), quickSettingsShadeOverlayContentViewModel.isTransparencyEnabled(), quickSettingsShadeOverlayContentViewModel.getVolumeSliderViewModel(), quickSettingsShadeOverlayContentViewModel.getAudioDetailsViewModelFactory(), SysuiTestTagKt.sysuiResTag(modifier, "quick_settings_panel"), composer, 0);
            composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }
}
