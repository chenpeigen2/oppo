package com.android.systemui.qs.brightness;

import android.view.MotionEvent;
import com.android.systemui.qs.brightness.BrightnessSliderView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BrightnessSliderController$$ExternalSyntheticLambda0 implements BrightnessSliderView.DispatchTouchEventListener {
    public /* synthetic */ BrightnessSliderController f$0;

    @Override // com.android.systemui.qs.brightness.BrightnessSliderView.DispatchTouchEventListener
    public final boolean onDispatchTouchEvent(MotionEvent motionEvent) {
        return this.f$0.mirrorTouchEvent(motionEvent);
    }
}
