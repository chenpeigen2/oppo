package com.android.systemui.qs.ui.composable;

import androidx.compose.runtime.State;
import com.android.systemui.qs.tiles.dialog.AudioDetailsViewModel;
import com.android.systemui.qs.ui.viewmodel.QuickSettingsContainerViewModel;
import com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.AudioStreamSliderViewModel;
import com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.SliderState;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class QuickSettingsShadeOverlayKt$$ExternalSyntheticLambda11 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                ((AudioStreamSliderViewModel) this.f$0).toggleMuted((SliderState) ((State) this.f$1).getValue());
                break;
            default:
                ((QuickSettingsContainerViewModel) this.f$0).getDetailsViewModel().onVolumeSettingsButtonClicked(((AudioDetailsViewModel.Factory) this.f$1).create());
                break;
        }
        return Unit.INSTANCE;
    }
}
