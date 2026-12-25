package com.android.systemui.shade;

import com.android.systemui.log.ConstantStringsLogger;
import com.android.systemui.log.ConstantStringsLoggerImpl;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ShadeWindowLogger implements ConstantStringsLogger {
    public final /* synthetic */ ConstantStringsLoggerImpl $$delegate_0;
    private final LogBuffer buffer;

    public ShadeWindowLogger(LogBuffer logBuffer) {
        this.$$delegate_0 = new ConstantStringsLoggerImpl(logBuffer, "systemui.shadewindow");
        this.buffer = logBuffer;
    }

    @Override // com.android.systemui.log.ConstantStringsLogger
    public void d(String str) {
        this.$$delegate_0.d(str);
    }

    @Override // com.android.systemui.log.ConstantStringsLogger
    public void e(String str) {
        this.$$delegate_0.e(str);
    }

    public final void logApplyVisibility(boolean z) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        ShadeWindowLogger$$ExternalSyntheticLambda0 shadeWindowLogger$$ExternalSyntheticLambda0 = new ShadeWindowLogger$$ExternalSyntheticLambda0(2);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("systemui.shadewindow", logLevel, shadeWindowLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setBool1(z);
        logBuffer.commit(logMessageObtain);
    }

    public final void logIsExpanded(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        ShadeWindowLogger$$ExternalSyntheticLambda0 shadeWindowLogger$$ExternalSyntheticLambda0 = new ShadeWindowLogger$$ExternalSyntheticLambda0(5);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("systemui.shadewindow", logLevel, shadeWindowLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(String.valueOf(z));
        logMessageObtain.setBool1(z2);
        logMessageObtain.setBool2(z3);
        logMessageObtain.setBool3(z4);
        logMessageObtain.setBool4(z5);
        logMessageObtain.setInt1(z6 ? 1 : 0);
        logMessageObtain.setInt2(z7 ? 1 : 0);
        logMessageObtain.setLong1(z8 ? 1L : 0L);
        logMessageObtain.setLong2(z9 ? 1L : 0L);
        logMessageObtain.setDouble1(z10 ? 1.0d : 0.0d);
        logMessageObtain.setBool5(z11);
        logBuffer.commit(logMessageObtain);
    }

    public final void logIsExpandedEx(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        ShadeWindowLogger$$ExternalSyntheticLambda0 shadeWindowLogger$$ExternalSyntheticLambda0 = new ShadeWindowLogger$$ExternalSyntheticLambda0(6);
        LogBuffer.Companion companion = LogBuffer.Companion;
        companion.getClass();
        if (!LogBuffer.isLogBufferDisabled) {
            LogMessage logMessageObtain = logBuffer.obtain("systemui.shadewindow", logLevel, shadeWindowLogger$$ExternalSyntheticLambda0, null);
            logMessageObtain.setBool1(z);
            logMessageObtain.setBool2(z2);
            logMessageObtain.setBool3(z3);
            logMessageObtain.setBool4(z4);
            logBuffer.commit(logMessageObtain);
        }
        LogBuffer logBuffer2 = this.buffer;
        ShadeWindowLogger$$ExternalSyntheticLambda0 shadeWindowLogger$$ExternalSyntheticLambda02 = new ShadeWindowLogger$$ExternalSyntheticLambda0(7);
        companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain2 = logBuffer2.obtain("systemui.shadewindow", logLevel, shadeWindowLogger$$ExternalSyntheticLambda02, null);
        logMessageObtain2.setBool1(z5);
        logBuffer2.commit(logMessageObtain2);
    }

    public final void logNewState(Object obj) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        ShadeWindowLogger$$ExternalSyntheticLambda0 shadeWindowLogger$$ExternalSyntheticLambda0 = new ShadeWindowLogger$$ExternalSyntheticLambda0(1);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("systemui.shadewindow", logLevel, shadeWindowLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(obj.toString());
        logBuffer.commit(logMessageObtain);
    }

    public final void logSetLaunchingActivity(boolean z, String str) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        ShadeWindowLogger$$ExternalSyntheticLambda0 shadeWindowLogger$$ExternalSyntheticLambda0 = new ShadeWindowLogger$$ExternalSyntheticLambda0(3);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("systemui.shadewindow", logLevel, shadeWindowLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setBool1(z);
        logMessageObtain.setStr1(str);
        logBuffer.commit(logMessageObtain);
    }

    public final void logShadeFocusable(boolean z) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        ShadeWindowLogger$$ExternalSyntheticLambda0 shadeWindowLogger$$ExternalSyntheticLambda0 = new ShadeWindowLogger$$ExternalSyntheticLambda0(0);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("systemui.shadewindow", logLevel, shadeWindowLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setBool1(z);
        logBuffer.commit(logMessageObtain);
    }

    public final void logShadeVisibleAndFocusable(boolean z) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        ShadeWindowLogger$$ExternalSyntheticLambda0 shadeWindowLogger$$ExternalSyntheticLambda0 = new ShadeWindowLogger$$ExternalSyntheticLambda0(4);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("systemui.shadewindow", logLevel, shadeWindowLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setBool1(z);
        logBuffer.commit(logMessageObtain);
    }

    @Override // com.android.systemui.log.ConstantStringsLogger
    public void v(String str) {
        this.$$delegate_0.v(str);
    }

    @Override // com.android.systemui.log.ConstantStringsLogger
    public void w(String str) {
        this.$$delegate_0.w(str);
    }
}
