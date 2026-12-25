package com.android.systemui.shade.ui.composable;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.TestTagKt;
import com.android.compose.animation.scene.ContentScope;
import com.android.systemui.qs.composefragment.ui.GridAnchorKt;
import com.android.systemui.qs.panels.ui.compose.EditModeKt;
import com.android.systemui.qs.ui.composable.QuickSettingsShade;
import com.android.systemui.qs.ui.viewmodel.QuickSettingsContainerViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShadeSceneKt$$ExternalSyntheticLambda33 implements Function3 {
    public /* synthetic */ ContentScope f$0;
    public /* synthetic */ QuickSettingsContainerViewModel f$1;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ContentScope contentScope = this.f$0;
        QuickSettingsContainerViewModel quickSettingsContainerViewModel = this.f$1;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if (composer.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-117392510, iIntValue, -1, "com.android.systemui.shade.ui.composable.SplitShade.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ShadeScene.kt:667)");
            }
            GridAnchorKt.GridAnchor(contentScope, null, composer, 0, 1);
            EditModeKt.EditMode(quickSettingsContainerViewModel.getEditModeViewModel(), PaddingKt.m466paddingVpY3zN4$default(TestTagKt.testTag(Modifier.Companion, "edit_mode_scene"), QuickSettingsShade.Dimensions.INSTANCE.getHorizontalPadding(composer, 6), 0.0f, 2, null), composer, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
