package com.android.systemui.volume.dialog.sliders.ui;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.haptics.slider.compose.ui.SliderHapticsViewModel;
import com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogOverscrollViewModel;
import com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogSliderViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class VolumeDialogSliderViewBinderKt$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ VolumeDialogSliderViewModel f$0;
    public /* synthetic */ VolumeDialogOverscrollViewModel f$1;
    public /* synthetic */ SliderHapticsViewModel.Factory f$2;
    public /* synthetic */ Modifier f$4;
    public /* synthetic */ VolumeSliderDimensions f$5;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                ((Integer) obj2).getClass();
                VolumeDialogSliderViewBinderKt.VolumeDialogSlider(this.f$0, this.f$1, this.f$2, this.f$4, this.f$5, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(1));
                break;
            default:
                ((Integer) obj2).getClass();
                VolumeDialogSliderViewBinderKt.VolumeDialogSlider(this.f$0, this.f$1, this.f$2, this.f$4, this.f$5, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(1));
                break;
        }
        return Unit.INSTANCE;
    }
}
