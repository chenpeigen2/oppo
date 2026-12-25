package com.android.systemui.shade;

import android.view.MotionEvent;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DispatchTouchLogger {
    private final LogBuffer buffer;

    public DispatchTouchLogger(LogBuffer logBuffer) {
        this.buffer = logBuffer;
    }

    public final void logDispatchTouch(String str, MotionEvent motionEvent, boolean z) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        DispatchTouchLogger$$ExternalSyntheticLambda0 dispatchTouchLogger$$ExternalSyntheticLambda0 = new DispatchTouchLogger$$ExternalSyntheticLambda0();
        dispatchTouchLogger$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("systemui.shade.touch", logLevel, dispatchTouchLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str);
        logMessageObtain.setInt1(motionEvent.getAction());
        logMessageObtain.setLong1(motionEvent.getDownTime());
        logMessageObtain.setBool1(z);
        logBuffer.commit(logMessageObtain);
    }
}
