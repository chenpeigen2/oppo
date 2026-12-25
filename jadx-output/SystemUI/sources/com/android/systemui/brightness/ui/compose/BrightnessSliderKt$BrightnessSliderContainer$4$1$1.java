package com.android.systemui.brightness.ui.compose;

import com.android.systemui.brightness.ui.viewmodel.BrightnessSliderViewModel;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final /* synthetic */ class BrightnessSliderKt$BrightnessSliderContainer$4$1$1 extends FunctionReferenceImpl implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        float fFloatValue = ((Number) obj).floatValue();
        ((BrightnessSliderViewModel.Companion) this.receiver).getClass();
        return Integer.valueOf(fFloatValue <= 20.0f ? BrightnessSliderViewModel.icons.getBrightnessLow() : fFloatValue >= 80.0f ? BrightnessSliderViewModel.icons.getBrightnessHigh() : BrightnessSliderViewModel.icons.getBrightnessMid());
    }
}
