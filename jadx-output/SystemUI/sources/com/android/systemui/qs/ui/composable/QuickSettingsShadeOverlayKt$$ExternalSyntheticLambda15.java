package com.android.systemui.qs.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.ContentScope;
import com.android.systemui.development.ui.viewmodel.BuildNumberViewModel;
import com.android.systemui.qs.panels.ui.viewmodel.toolbar.ToolbarViewModel;
import com.android.systemui.qs.tiles.dialog.AudioDetailsViewModel;
import com.android.systemui.qs.ui.viewmodel.QuickSettingsContainerViewModel;
import com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.AudioStreamSliderViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class QuickSettingsShadeOverlayKt$$ExternalSyntheticLambda15 implements Function2 {
    public /* synthetic */ ContentScope f$0;
    public /* synthetic */ QuickSettingsContainerViewModel f$1;
    public /* synthetic */ ToolbarViewModel.Factory f$2;
    public /* synthetic */ BuildNumberViewModel.Factory f$3;
    public /* synthetic */ boolean f$4;
    public /* synthetic */ AudioStreamSliderViewModel f$5;
    public /* synthetic */ AudioDetailsViewModel.Factory f$6;
    public /* synthetic */ Modifier f$7;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((Integer) obj2).getClass();
        QuickSettingsShadeOverlayKt.QuickSettingsLayout(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, this.f$6, this.f$7, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(1));
        return Unit.INSTANCE;
    }
}
