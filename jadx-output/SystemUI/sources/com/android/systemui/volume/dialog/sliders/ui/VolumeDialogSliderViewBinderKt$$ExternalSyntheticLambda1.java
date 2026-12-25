package com.android.systemui.volume.dialog.sliders.ui;

import com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogOverscrollViewModel;
import com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogSliderStateModel;
import com.android.systemui.volume.dialog.sliders.ui.viewmodel.VolumeDialogSliderViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class VolumeDialogSliderViewBinderKt$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ VolumeDialogOverscrollViewModel f$0;
    public /* synthetic */ VolumeDialogSliderStateModel f$1;
    public /* synthetic */ VolumeDialogSliderViewModel f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        VolumeDialogOverscrollViewModel volumeDialogOverscrollViewModel = this.f$0;
        VolumeDialogSliderStateModel volumeDialogSliderStateModel = this.f$1;
        VolumeDialogSliderViewModel volumeDialogSliderViewModel = this.f$2;
        float fFloatValue = ((Float) obj).floatValue();
        volumeDialogOverscrollViewModel.setSlider(fFloatValue, ((Number) volumeDialogSliderStateModel.getValueRange().getStart()).floatValue(), ((Number) volumeDialogSliderStateModel.getValueRange().getEndInclusive()).floatValue());
        volumeDialogSliderViewModel.setStreamVolume(fFloatValue);
        return Unit.INSTANCE;
    }
}
