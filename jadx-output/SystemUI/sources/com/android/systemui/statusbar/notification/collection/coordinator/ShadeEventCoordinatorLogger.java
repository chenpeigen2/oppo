package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ShadeEventCoordinatorLogger {
    private final LogBuffer buffer;

    public ShadeEventCoordinatorLogger(LogBuffer logBuffer) {
        this.buffer = logBuffer;
    }

    public final void logNotifRemovedByUser() {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        ShadeEventCoordinatorLogger$$ExternalSyntheticLambda0 shadeEventCoordinatorLogger$$ExternalSyntheticLambda0 = new ShadeEventCoordinatorLogger$$ExternalSyntheticLambda0(1);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        logBuffer.commit(logBuffer.obtain("ShadeEventCoordinator", logLevel, shadeEventCoordinatorLogger$$ExternalSyntheticLambda0, null));
    }

    public final void logShadeEmptied() {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        ShadeEventCoordinatorLogger$$ExternalSyntheticLambda0 shadeEventCoordinatorLogger$$ExternalSyntheticLambda0 = new ShadeEventCoordinatorLogger$$ExternalSyntheticLambda0(0);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        logBuffer.commit(logBuffer.obtain("ShadeEventCoordinator", logLevel, shadeEventCoordinatorLogger$$ExternalSyntheticLambda0, null));
    }
}
