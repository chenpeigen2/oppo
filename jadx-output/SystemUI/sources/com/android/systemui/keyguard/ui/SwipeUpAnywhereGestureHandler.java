package com.android.systemui.keyguard.ui;

import android.content.Context;
import android.view.MotionEvent;
import com.android.systemui.settings.DisplayTracker;
import com.android.systemui.statusbar.gesture.SwipeUpGestureHandler;
import com.android.systemui.statusbar.gesture.SwipeUpGestureLogger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SwipeUpAnywhereGestureHandler extends SwipeUpGestureHandler {
    public SwipeUpAnywhereGestureHandler(Context context, DisplayTracker displayTracker, SwipeUpGestureLogger swipeUpGestureLogger) {
        super(context, displayTracker, swipeUpGestureLogger, "SwipeUpAnywhereGestureHandler");
    }

    @Override // com.android.systemui.statusbar.gesture.SwipeUpGestureHandler
    public boolean startOfGestureIsWithinBounds(MotionEvent motionEvent) {
        return true;
    }
}
