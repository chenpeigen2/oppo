package com.android.systemui.shade;

import android.view.MotionEvent;
import com.android.systemui.log.LogBuffer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class TouchLogger {
    public static final Companion Companion = new Companion();
    private static DispatchTouchLogger touchLogger;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final boolean logDispatchTouch(String str, MotionEvent motionEvent, boolean z) {
            DispatchTouchLogger dispatchTouchLogger = TouchLogger.touchLogger;
            if (dispatchTouchLogger != null) {
                dispatchTouchLogger.logDispatchTouch(str, motionEvent, z);
            }
            return z;
        }

        public final void logTouchesTo(LogBuffer logBuffer) {
            TouchLogger.touchLogger = new DispatchTouchLogger(logBuffer);
        }
    }

    public static final boolean logDispatchTouch(String str, MotionEvent motionEvent, boolean z) {
        return Companion.logDispatchTouch(str, motionEvent, z);
    }

    public static final void logTouchesTo(LogBuffer logBuffer) {
        Companion.logTouchesTo(logBuffer);
    }
}
