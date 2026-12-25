package com.android.systemui.shade;

import android.view.MotionEvent;
import com.oplusos.systemui.common.BaseBinder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class NotificationShadeWindowViewControllerEx implements BaseBinder {
    private NotificationShadeWindowViewController base;

    public void bind(NotificationShadeWindowViewController notificationShadeWindowViewController) {
        setBase((Object) notificationShadeWindowViewController);
    }

    public void forwardSpotLightTouch(MotionEvent motionEvent) {
    }

    public void handleHoverSlideNoLock(MotionEvent motionEvent) {
    }

    public void handleSlideNoLock(MotionEvent motionEvent) {
    }

    public boolean isTouchCancelledEnd(MotionEvent motionEvent, boolean z) {
        return false;
    }

    public void setLockIconView(NotificationShadeWindowView notificationShadeWindowView) {
    }

    public boolean tryResetShadeWindowActiveWithTouch(MotionEvent motionEvent) {
        return false;
    }

    @Override // com.oplusos.systemui.common.BaseBinder
    public NotificationShadeWindowViewController getBase() {
        return this.base;
    }

    @Override // com.oplusos.systemui.common.BaseBinder
    public void setBase(NotificationShadeWindowViewController notificationShadeWindowViewController) {
        this.base = notificationShadeWindowViewController;
    }
}
