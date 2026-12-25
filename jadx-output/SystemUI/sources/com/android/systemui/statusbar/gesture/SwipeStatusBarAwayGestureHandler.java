package com.android.systemui.statusbar.gesture;

import android.content.Context;
import android.view.MotionEvent;
import com.android.systemui.settings.DisplayTracker;
import com.android.systemui.statusbar.window.StatusBarWindowController;
import com.android.systemui.statusbar.window.StatusBarWindowControllerImpl;
import com.android.systemui.statusbar.window.StatusBarWindowControllerStore;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SwipeStatusBarAwayGestureHandler extends SwipeUpGestureHandler {
    private final Context context;
    private final StatusBarWindowControllerStore statusBarWindowControllerStore;

    public SwipeStatusBarAwayGestureHandler(Context context, DisplayTracker displayTracker, SwipeUpGestureLogger swipeUpGestureLogger, StatusBarWindowControllerStore statusBarWindowControllerStore) {
        super(context, displayTracker, swipeUpGestureLogger, "SwipeStatusBarAway");
        this.context = context;
        this.statusBarWindowControllerStore = statusBarWindowControllerStore;
    }

    @Override // com.android.systemui.statusbar.gesture.SwipeUpGestureHandler
    public boolean startOfGestureIsWithinBounds(MotionEvent motionEvent) {
        StatusBarWindowController statusBarWindowController = (StatusBarWindowController) this.statusBarWindowControllerStore.forDisplay(this.context.getDisplayId());
        if (statusBarWindowController == null) {
            statusBarWindowController = (StatusBarWindowController) this.statusBarWindowControllerStore.getDefaultDisplay();
        }
        StatusBarWindowControllerImpl statusBarWindowControllerImpl = (StatusBarWindowControllerImpl) statusBarWindowController;
        return motionEvent.getY() >= ((float) statusBarWindowControllerImpl.getStatusBarHeight()) && motionEvent.getY() <= ((float) (statusBarWindowControllerImpl.getStatusBarHeight() * 3));
    }
}
