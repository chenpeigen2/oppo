package com.android.systemui.brightness.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.brightness.ui.viewmodel.BrightnessSliderViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BrightnessSliderKt$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BrightnessSliderViewModel f$0;
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ ContainerColors f$2;
    public /* synthetic */ BrightnessSliderDimensions f$3;
    public /* synthetic */ int f$4;
    public /* synthetic */ int f$5;

    public /* synthetic */ BrightnessSliderKt$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                BrightnessSliderViewModel brightnessSliderViewModel = this.f$0;
                Modifier modifier = this.f$1;
                ContainerColors containerColors = this.f$2;
                BrightnessSliderDimensions brightnessSliderDimensions = this.f$3;
                int i = this.f$4;
                int i2 = this.f$5;
                ((Integer) obj2).getClass();
                BrightnessSliderKt.BrightnessSliderContainer(brightnessSliderViewModel, modifier, containerColors, brightnessSliderDimensions, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                break;
            default:
                BrightnessSliderViewModel brightnessSliderViewModel2 = this.f$0;
                Modifier modifier2 = this.f$1;
                ContainerColors containerColors2 = this.f$2;
                BrightnessSliderDimensions brightnessSliderDimensions2 = this.f$3;
                int i3 = this.f$4;
                int i4 = this.f$5;
                ((Integer) obj2).intValue();
                BrightnessSliderKt.BrightnessSliderContainer(brightnessSliderViewModel2, modifier2, containerColors2, brightnessSliderDimensions2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
                break;
        }
        return Unit.INSTANCE;
    }
}
