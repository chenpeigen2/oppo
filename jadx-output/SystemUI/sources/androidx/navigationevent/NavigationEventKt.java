package androidx.navigationevent;

import android.annotation.SuppressLint;
import android.window.BackEvent;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class NavigationEventKt {
    @SuppressLint({"WrongConstant"})
    public static final BackEvent toBackEvent(NavigationEvent navigationEvent) {
        return new BackEvent(navigationEvent.getTouchX(), navigationEvent.getTouchY(), navigationEvent.getProgress(), navigationEvent.getSwipeEdge(), navigationEvent.getFrameTimeMillis());
    }

    @SuppressLint({"WrongConstant"})
    public static final NavigationEvent toNavigationEvent(BackEvent backEvent) {
        return new NavigationEvent(backEvent.getProgress(), backEvent.getTouchX(), backEvent.getTouchY(), backEvent.getSwipeEdge(), backEvent.getFrameTimeMillis());
    }
}
