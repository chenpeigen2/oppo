package com.android.systemui.qs.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.ContentScope;
import com.android.systemui.qs.ui.composable.QuickSettingsShade;
import com.android.systemui.qs.ui.viewmodel.QuickSettingsContainerViewModel;
import com.android.systemui.qs.ui.viewmodel.QuickSettingsShadeOverlayContentViewModel;
import com.android.systemui.shade.ui.composable.ChipHighlightModel;
import com.android.systemui.shade.ui.composable.ShadeHeaderKt;
import com.android.systemui.shade.ui.viewmodel.ShadeHeaderViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class QuickSettingsShadeOverlay$$ExternalSyntheticLambda7 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ QuickSettingsShadeOverlayContentViewModel f$0;
    public /* synthetic */ QuickSettingsContainerViewModel f$1;
    public /* synthetic */ ContentScope f$2;

    public /* synthetic */ QuickSettingsShadeOverlay$$ExternalSyntheticLambda7(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                QuickSettingsShadeOverlayContentViewModel quickSettingsShadeOverlayContentViewModel = this.f$0;
                QuickSettingsContainerViewModel quickSettingsContainerViewModel = this.f$1;
                ContentScope contentScope = this.f$2;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(626857898, iIntValue, -1, "com.android.systemui.qs.ui.composable.QuickSettingsShadeOverlay.Content.<anonymous>.<anonymous> (QuickSettingsShadeOverlay.kt:218)");
                    }
                    if (quickSettingsShadeOverlayContentViewModel.getShowHeader()) {
                        composer.startReplaceGroup(205908325);
                        ShadeHeaderViewModel shadeHeaderViewModel = quickSettingsContainerViewModel.getShadeHeaderViewModel();
                        ShadeHeaderKt.OverlayShadeHeader(contentScope, shadeHeaderViewModel, shadeHeaderViewModel.getInactiveChipHighlight(), ChipHighlightModel.Strong.INSTANCE, true, contentScope.element(Modifier.Companion, QuickSettingsShade.Elements.INSTANCE.getStatusBar()), composer, 27648, 0);
                    } else {
                        composer.startReplaceGroup(195082040);
                    }
                    composer.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
            default:
                ContentScope contentScope2 = this.f$2;
                QuickSettingsShadeOverlayContentViewModel quickSettingsShadeOverlayContentViewModel2 = this.f$0;
                QuickSettingsContainerViewModel quickSettingsContainerViewModel2 = this.f$1;
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (composer2.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(492275209, iIntValue2, -1, "com.android.systemui.qs.ui.composable.QuickSettingsShadeOverlay.Content.<anonymous>.<anonymous> (QuickSettingsShadeOverlay.kt:230)");
                    }
                    QuickSettingsShadeOverlayKt.QuickSettingsContainer(contentScope2, quickSettingsShadeOverlayContentViewModel2, quickSettingsContainerViewModel2, null, composer2, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer2.skipToGroupEnd();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
