package com.oplus.systemui.qs;

import android.view.MotionEvent;
import com.android.systemui.Gefingerpoken;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusBrightnessSliderController$mOnInterceptListener$1 implements Gefingerpoken {
    public /* synthetic */ OplusBrightnessSliderController this$0;

    @Override // com.android.systemui.Gefingerpoken
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 1 && actionMasked != 3) {
            return false;
        }
        this.this$0.falsingManager.isFalseTouch(10);
        return false;
    }

    @Override // com.android.systemui.Gefingerpoken
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return false;
    }
}
