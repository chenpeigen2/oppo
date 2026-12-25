package com.android.systemui.log;

import android.graphics.Point;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SideFpsLogger {
    private final LogBuffer buffer;

    public SideFpsLogger(LogBuffer logBuffer) {
        this.buffer = logBuffer;
    }

    public final void authDurationChanged(long j) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        SideFpsLogger$$ExternalSyntheticLambda0 sideFpsLogger$$ExternalSyntheticLambda0 = new SideFpsLogger$$ExternalSyntheticLambda0(1);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("SideFpsLogger", logLevel, sideFpsLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setLong1(j);
        logBuffer.commit(logMessageObtain);
    }

    public final void restToUnlockSettingEnabledChanged(boolean z) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        SideFpsLogger$$ExternalSyntheticLambda0 sideFpsLogger$$ExternalSyntheticLambda0 = new SideFpsLogger$$ExternalSyntheticLambda0(2);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("SideFpsLogger", logLevel, sideFpsLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setBool1(z);
        logBuffer.commit(logMessageObtain);
    }

    public final void sensorLocationStateChanged(int i, int i2, int i3, boolean z) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        SideFpsLogger$$ExternalSyntheticLambda0 sideFpsLogger$$ExternalSyntheticLambda0 = new SideFpsLogger$$ExternalSyntheticLambda0(3);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("SideFpsLogger", logLevel, sideFpsLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setInt1(i);
        logMessageObtain.setInt2(i2);
        logMessageObtain.setStr2(String.valueOf(i3));
        logMessageObtain.setBool1(z);
        logBuffer.commit(logMessageObtain);
    }

    public final void sfpsProgressBarStateChanged(boolean z, Point point, boolean z2, int i, float f) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        SideFpsLogger$$ExternalSyntheticLambda0 sideFpsLogger$$ExternalSyntheticLambda0 = new SideFpsLogger$$ExternalSyntheticLambda0(0);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("SideFpsLogger", logLevel, sideFpsLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setBool1(z);
        logMessageObtain.setInt1(point.x);
        logMessageObtain.setInt2(point.y);
        logMessageObtain.setStr1(String.valueOf(f));
        logMessageObtain.setBool3(z2);
        logMessageObtain.setLong1(i);
        logBuffer.commit(logMessageObtain);
    }
}
