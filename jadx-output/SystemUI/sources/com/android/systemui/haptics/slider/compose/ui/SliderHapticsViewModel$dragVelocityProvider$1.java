package com.android.systemui.haptics.slider.compose.ui;

import androidx.compose.ui.unit.Velocity;
import com.android.systemui.haptics.slider.SliderDragVelocityProvider;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SliderHapticsViewModel$dragVelocityProvider$1 implements SliderDragVelocityProvider {
    public /* synthetic */ SliderHapticsViewModel this$0;

    @Override // com.android.systemui.haptics.slider.SliderDragVelocityProvider
    public final float getTrackedVelocity() {
        float fM4603getYimpl;
        SliderHapticsViewModel sliderHapticsViewModel = this.this$0;
        long j = sliderHapticsViewModel.maxVelocity;
        int iOrdinal = sliderHapticsViewModel.orientation.ordinal();
        if (iOrdinal == 0) {
            fM4603getYimpl = Velocity.m4603getYimpl(sliderHapticsViewModel.velocityTracker.m3811calculateVelocityAH228Gc(j));
        } else {
            if (iOrdinal != 1) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return 0.0f;
            }
            fM4603getYimpl = Velocity.m4602getXimpl(sliderHapticsViewModel.velocityTracker.m3811calculateVelocityAH228Gc(j));
        }
        return Math.abs(fM4603getYimpl);
    }
}
