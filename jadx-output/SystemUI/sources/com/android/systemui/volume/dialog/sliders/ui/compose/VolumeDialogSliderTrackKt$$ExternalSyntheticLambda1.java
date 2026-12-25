package com.android.systemui.volume.dialog.sliders.ui.compose;

import androidx.compose.material3.SliderColors;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class VolumeDialogSliderTrackKt$$ExternalSyntheticLambda1 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function4 f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ Contents f$2;
    public /* synthetic */ TrackMeasurePolicy f$3;
    public /* synthetic */ SliderColors f$4;
    public /* synthetic */ Modifier f$5;
    public /* synthetic */ int f$6;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                Function4 function4 = this.f$0;
                boolean z = this.f$1;
                Contents contents = this.f$2;
                TrackMeasurePolicy trackMeasurePolicy = this.f$3;
                SliderColors sliderColors = this.f$4;
                Modifier modifier = this.f$5;
                int i = this.f$6;
                ((Integer) obj2).getClass();
                VolumeDialogSliderTrackKt.TrackIcon(function4, z, contents, trackMeasurePolicy, sliderColors, modifier, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
                break;
            default:
                Function4 function42 = this.f$0;
                boolean z2 = this.f$1;
                Contents contents2 = this.f$2;
                TrackMeasurePolicy trackMeasurePolicy2 = this.f$3;
                SliderColors sliderColors2 = this.f$4;
                Modifier modifier2 = this.f$5;
                int i2 = this.f$6;
                ((Integer) obj2).getClass();
                VolumeDialogSliderTrackKt.TrackIcon(function42, z2, contents2, trackMeasurePolicy2, sliderColors2, modifier2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
                break;
        }
        return Unit.INSTANCE;
    }
}
