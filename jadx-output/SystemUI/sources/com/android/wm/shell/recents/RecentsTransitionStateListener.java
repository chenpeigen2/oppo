package com.android.wm.shell.recents;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public interface RecentsTransitionStateListener {
    public static final int TRANSITION_STATE_ANIMATING = 3;
    public static final int TRANSITION_STATE_NOT_RUNNING = 1;
    public static final int TRANSITION_STATE_REQUESTED = 2;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes7.dex */
    public @interface RecentsTransitionState {
    }

    static boolean isAnimating(int i) {
        return i >= 3;
    }

    static boolean isRunning(int i) {
        return i >= 2;
    }

    static String stateToString(int i) {
        return i != 1 ? i != 2 ? i != 3 ? "UNKNOWN" : "TRANSITION_STATE_ANIMATING" : "TRANSITION_STATE_REQUESTED" : "TRANSITION_STATE_NOT_RUNNING";
    }

    default void onTransitionStateChanged(int i, int i2) {
    }
}
