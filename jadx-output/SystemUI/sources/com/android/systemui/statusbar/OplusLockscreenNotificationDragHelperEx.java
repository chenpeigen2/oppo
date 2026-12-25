package com.android.systemui.statusbar;

import android.view.MotionEvent;
import com.android.systemui.Gefingerpoken;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class OplusLockscreenNotificationDragHelperEx implements Gefingerpoken {
    public boolean isTrackingTouch;

    @Override // com.android.systemui.Gefingerpoken
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    public boolean isTrackingTouch() {
        return this.isTrackingTouch;
    }

    @Override // com.android.systemui.Gefingerpoken
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // com.android.systemui.Gefingerpoken
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    public void setTrackingTouch(boolean z) {
        this.isTrackingTouch = z;
    }
}
