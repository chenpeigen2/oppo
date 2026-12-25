package com.oplus.systemui.qs.slider;

import android.view.MotionEvent;
import com.oplus.systemui.qs.base.util.Gefingerpoken;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusQsBrightnessSliderController$interceptListener$1 implements Gefingerpoken {
    public /* synthetic */ OplusQsBrightnessSliderController this$0;

    @Override // com.oplus.systemui.qs.base.util.Gefingerpoken
    public /* bridge */ /* synthetic */ boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.oplus.systemui.qs.base.util.Gefingerpoken
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        OplusQsBrightnessSliderController oplusQsBrightnessSliderController = this.this$0;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1 || actionMasked == 3) {
            oplusQsBrightnessSliderController.falsingManager.isFalseTouch(10);
        }
        OplusQsBrightnessSliderController.access$enforceAdminBlocked(oplusQsBrightnessSliderController);
        return false;
    }

    @Override // com.oplus.systemui.qs.base.util.Gefingerpoken
    public /* bridge */ /* synthetic */ boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }
}
