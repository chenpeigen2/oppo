package com.android.systemui.log;

import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class TouchHandlingViewLogger {
    private final LogBuffer logBuffer;
    private final String tag;

    public TouchHandlingViewLogger(LogBuffer logBuffer, String str) {
        this.logBuffer = logBuffer;
        this.tag = str;
    }

    public final void cancelingLongPressDueToTouchSlop(float f, int i) {
        LogBuffer logBuffer = this.logBuffer;
        String str = this.tag;
        LogLevel logLevel = LogLevel.DEBUG;
        TouchHandlingViewLogger$$ExternalSyntheticLambda0 touchHandlingViewLogger$$ExternalSyntheticLambda0 = new TouchHandlingViewLogger$$ExternalSyntheticLambda0(2);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(str, logLevel, touchHandlingViewLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setDouble1(f);
        logMessageObtain.setInt1(i);
        logBuffer.commit(logMessageObtain);
    }

    public final TouchHandlingViewLogger copy(LogBuffer logBuffer, String str) {
        return new TouchHandlingViewLogger(logBuffer, str);
    }

    public final void dispatchingSingleTap() {
        this.logBuffer.log(this.tag, LogLevel.DEBUG, "Dispatching single tap instead of long press", (Throwable) null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TouchHandlingViewLogger)) {
            return false;
        }
        TouchHandlingViewLogger touchHandlingViewLogger = (TouchHandlingViewLogger) obj;
        return Intrinsics.areEqual(this.logBuffer, touchHandlingViewLogger.logBuffer) && Intrinsics.areEqual(this.tag, touchHandlingViewLogger.tag);
    }

    public final int hashCode() {
        return this.tag.hashCode() + (this.logBuffer.hashCode() * 31);
    }

    public final void longPressTriggered() {
        this.logBuffer.log(this.tag, LogLevel.DEBUG, "long press event detected and dispatched", (Throwable) null);
    }

    public final void motionEventCancelled() {
        this.logBuffer.log(this.tag, LogLevel.DEBUG, "Long press may be cancelled due to MotionEventModel.Cancel", (Throwable) null);
    }

    public final void onUpEvent(float f, int i, long j) {
        LogBuffer logBuffer = this.logBuffer;
        String str = this.tag;
        LogLevel logLevel = LogLevel.DEBUG;
        TouchHandlingViewLogger$$ExternalSyntheticLambda0 touchHandlingViewLogger$$ExternalSyntheticLambda0 = new TouchHandlingViewLogger$$ExternalSyntheticLambda0(0);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(str, logLevel, touchHandlingViewLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setDouble1(f);
        logMessageObtain.setInt1(i);
        logMessageObtain.setLong1(j);
        logBuffer.commit(logMessageObtain);
    }

    public final void schedulingLongPress(long j) {
        LogBuffer logBuffer = this.logBuffer;
        String str = this.tag;
        LogLevel logLevel = LogLevel.DEBUG;
        TouchHandlingViewLogger$$ExternalSyntheticLambda0 touchHandlingViewLogger$$ExternalSyntheticLambda0 = new TouchHandlingViewLogger$$ExternalSyntheticLambda0(1);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain(str, logLevel, touchHandlingViewLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setLong1(j);
        logBuffer.commit(logMessageObtain);
    }

    public String toString() {
        return "TouchHandlingViewLogger(logBuffer=" + this.logBuffer + ", tag=" + this.tag + ")";
    }
}
