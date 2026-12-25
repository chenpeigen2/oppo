package com.android.systemui.dreams.touch;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DreamTouchHandlerLogger {
    private static final Companion Companion = new Companion();

    @Deprecated
    public static final String TAG = "DreamTouchHandler";
    private final LogBuffer buffer;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public DreamTouchHandlerLogger(LogBuffer logBuffer) {
        this.buffer = logBuffer;
    }

    public final void logEdgeSwipeDown(float f, float f2, float f3, boolean z, boolean z2) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        DreamTouchHandlerLogger$$ExternalSyntheticLambda0 dreamTouchHandlerLogger$$ExternalSyntheticLambda0 = new DreamTouchHandlerLogger$$ExternalSyntheticLambda0(3);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, dreamTouchHandlerLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setInt1(MathKt.roundToInt(f));
        logMessageObtain.setInt2(MathKt.roundToInt(f2));
        logMessageObtain.setLong1(MathKt.roundToInt(f3));
        logMessageObtain.setBool1(z);
        logMessageObtain.setBool2(z2);
        logBuffer.commit(logMessageObtain);
    }

    public final void logEdgeSwipeEnded(float f, boolean z, int i) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        DreamTouchHandlerLogger$$ExternalSyntheticLambda0 dreamTouchHandlerLogger$$ExternalSyntheticLambda0 = new DreamTouchHandlerLogger$$ExternalSyntheticLambda0(0);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, dreamTouchHandlerLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setInt1(i);
        logMessageObtain.setLong1(MathKt.roundToInt(f));
        logMessageObtain.setBool1(z);
        logBuffer.commit(logMessageObtain);
    }

    public final void logEdgeSwipeHapticPerformed() {
        this.buffer.log(TAG, LogLevel.DEBUG, "edge swipe haptic performed", (Throwable) null);
    }

    public final void logEdgeSwipeIgnoredNonEdge(float f, float f2, float f3, float f4, int i) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        DreamTouchHandlerLogger$$ExternalSyntheticLambda0 dreamTouchHandlerLogger$$ExternalSyntheticLambda0 = new DreamTouchHandlerLogger$$ExternalSyntheticLambda0(2);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, dreamTouchHandlerLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setInt1(MathKt.roundToInt(f));
        logMessageObtain.setInt2(MathKt.roundToInt(f2));
        logMessageObtain.setLong1(MathKt.roundToInt(f3));
        logMessageObtain.setLong2(MathKt.roundToInt(f4));
        logMessageObtain.setDouble1(i);
        logBuffer.commit(logMessageObtain);
    }

    public final void logEdgeSwipeRefused(float f, float f2) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        DreamTouchHandlerLogger$$ExternalSyntheticLambda0 dreamTouchHandlerLogger$$ExternalSyntheticLambda0 = new DreamTouchHandlerLogger$$ExternalSyntheticLambda0(1);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(TAG, logLevel, dreamTouchHandlerLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setInt1(MathKt.roundToInt(f));
        logMessageObtain.setInt2(MathKt.roundToInt(f2));
        logBuffer.commit(logMessageObtain);
    }

    public final void logLongPressDetected() {
        this.buffer.log(TAG, LogLevel.DEBUG, "long press detected", (Throwable) null);
    }

    public final void logLongPressIgnored() {
        this.buffer.log(TAG, LogLevel.DEBUG, "long press ignored", (Throwable) null);
    }
}
