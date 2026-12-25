package com.android.systemui.brightness.ui.compose;

import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.SnapshotMutableIntStateImpl;
import com.android.systemui.haptics.slider.compose.ui.SliderHapticsViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BrightnessSliderKt$$ExternalSyntheticLambda13 implements Function1 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ SliderHapticsViewModel f$2;
    public /* synthetic */ Function1 f$3;
    public /* synthetic */ MutableIntState f$4;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z = this.f$0;
        boolean z2 = this.f$1;
        SliderHapticsViewModel sliderHapticsViewModel = this.f$2;
        Function1 function1 = this.f$3;
        MutableIntState mutableIntState = this.f$4;
        float fFloatValue = ((Float) obj).floatValue();
        if (z && !z2) {
            sliderHapticsViewModel.onValueChange(fFloatValue);
            SnapshotMutableIntStateImpl snapshotMutableIntStateImpl = (SnapshotMutableIntStateImpl) mutableIntState;
            snapshotMutableIntStateImpl.setIntValue((int) fFloatValue);
            function1.invoke(Integer.valueOf(snapshotMutableIntStateImpl.getIntValue()));
        }
        return Unit.INSTANCE;
    }
}
