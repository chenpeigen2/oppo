package com.oplus.systemui.navigationbar.gesture.swipeupgesture;

import android.content.Context;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SwipeUpGesturePreProcess {
    public Context mContext;
    public long mLastEventTime;
    public int mScreenHeight;
    public int mScreenWidth;
    public volatile int mSwipeActionState;
    public SwipeUpGestureManager mSwipeUpGestureManager;

    public long getLastEventTime() {
        return this.mLastEventTime;
    }

    public int getSwipeActionState() {
        return this.mSwipeActionState;
    }
}
