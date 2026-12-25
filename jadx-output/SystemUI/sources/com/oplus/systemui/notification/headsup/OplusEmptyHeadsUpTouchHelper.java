package com.oplus.systemui.notification.headsup;

import android.view.MotionEvent;
import com.android.internal.statusbar.IStatusBarService;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManager;
import com.android.systemui.statusbar.notification.headsup.HeadsUpTouchHelper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusEmptyHeadsUpTouchHelper extends HeadsUpTouchHelper {
    public OplusEmptyHeadsUpTouchHelper(HeadsUpManager headsUpManager, IStatusBarService iStatusBarService, HeadsUpTouchHelper.Callback callback, HeadsUpTouchHelper.HeadsUpNotificationViewController headsUpNotificationViewController) {
        super(headsUpManager, iStatusBarService, callback, headsUpNotificationViewController);
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpTouchHelper
    public final boolean isTrackingHeadsUp() {
        return false;
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpTouchHelper
    public final void notifyFling(boolean z) {
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpTouchHelper, com.android.systemui.Gefingerpoken
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // com.android.systemui.statusbar.notification.headsup.HeadsUpTouchHelper, com.android.systemui.Gefingerpoken
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return false;
    }
}
