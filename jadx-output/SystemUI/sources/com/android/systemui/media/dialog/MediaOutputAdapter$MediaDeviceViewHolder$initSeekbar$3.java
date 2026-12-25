package com.android.systemui.media.dialog;

import com.google.android.material.slider.Slider;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MediaOutputAdapter$MediaDeviceViewHolder$initSeekbar$3 implements Slider.OnSliderTouchListener {
    public /* synthetic */ Function0 $settleCallback;
    public /* synthetic */ MediaOutputAdapter this$0;

    @Override // com.google.android.material.slider.Slider.OnSliderTouchListener
    public final void onStartTrackingTouch(Slider slider) {
        this.this$0.setIsDragging(true);
    }

    @Override // com.google.android.material.slider.Slider.OnSliderTouchListener
    public final void onStopTrackingTouch(Slider slider) {
        this.this$0.setIsDragging(false);
        this.$settleCallback.invoke();
    }
}
