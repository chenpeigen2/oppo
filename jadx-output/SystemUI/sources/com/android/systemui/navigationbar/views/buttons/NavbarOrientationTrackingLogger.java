package com.android.systemui.navigationbar.views.buttons;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class NavbarOrientationTrackingLogger {
    private final LogBuffer buffer;

    public NavbarOrientationTrackingLogger(LogBuffer logBuffer) {
        this.buffer = logBuffer;
    }

    public final void logPrimaryAndSecondaryVisibility(String str, boolean z, boolean z2, boolean z3, int i, int i2) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        NavbarOrientationTrackingLogger$$ExternalSyntheticLambda0 navbarOrientationTrackingLogger$$ExternalSyntheticLambda0 = new NavbarOrientationTrackingLogger$$ExternalSyntheticLambda0();
        navbarOrientationTrackingLogger$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("NavbarOrientationTracking", logLevel, navbarOrientationTrackingLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str);
        logMessageObtain.setBool1(z);
        logMessageObtain.setBool2(z2);
        logMessageObtain.setBool3(z3);
        logMessageObtain.setInt1(i2);
        logMessageObtain.setInt2(i);
        logBuffer.commit(logMessageObtain);
    }
}
