package com.android.systemui.statusbar.phone.fragment;

import android.os.Debug;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.disableflags.DisableFlagsLogger;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class CollapsedStatusBarFragmentLogger {
    private final LogBuffer buffer;
    private final DisableFlagsLogger disableFlagsLogger;

    public CollapsedStatusBarFragmentLogger(LogBuffer logBuffer, DisableFlagsLogger disableFlagsLogger) {
        this.buffer = logBuffer;
        this.disableFlagsLogger = disableFlagsLogger;
    }

    public final void logDisableFlagChange(DisableFlagsLogger.DisableState disableState) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        CollapsedStatusBarFragmentLogger$$ExternalSyntheticLambda0 collapsedStatusBarFragmentLogger$$ExternalSyntheticLambda0 = new CollapsedStatusBarFragmentLogger$$ExternalSyntheticLambda0();
        collapsedStatusBarFragmentLogger$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("CollapsedSbFragment", logLevel, collapsedStatusBarFragmentLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setInt1(disableState.getDisable1());
        logMessageObtain.setInt2(disableState.getDisable2());
        logBuffer.commit(logMessageObtain);
    }

    public final void logHideNotificationIcon(String str, String str2) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.DEBUG;
        CollapsedStatusBarFragmentLogger$$ExternalSyntheticLambda1 collapsedStatusBarFragmentLogger$$ExternalSyntheticLambda1 = new CollapsedStatusBarFragmentLogger$$ExternalSyntheticLambda1(0);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("CollapsedSbFragment", logLevel, collapsedStatusBarFragmentLogger$$ExternalSyntheticLambda1, null);
        KeyguardLogger$$ExternalSyntheticOutline0.m(logMessageObtain, str, str2, logBuffer, logMessageObtain);
    }

    public final void logHideStatusBarReason(String str, boolean z) {
        this.buffer.log("CollapsedSbFragment", LogLevel.INFO, CursorUtil$$ExternalSyntheticOutline0.m("hide reason: ", str, " ", z ? Debug.getCallers(8) : ""), (Throwable) null);
    }

    public final void logVisibilityModel(StatusBarVisibilityModel statusBarVisibilityModel) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.INFO;
        CollapsedStatusBarFragmentLogger$$ExternalSyntheticLambda1 collapsedStatusBarFragmentLogger$$ExternalSyntheticLambda1 = new CollapsedStatusBarFragmentLogger$$ExternalSyntheticLambda1(1);
        LogBuffer.Companion.getClass();
        if (!LogBuffer.isLogBufferDisabled) {
            LogMessage logMessageObtain = logBuffer.obtain("CollapsedSbFragment", logLevel, collapsedStatusBarFragmentLogger$$ExternalSyntheticLambda1, null);
            logMessageObtain.setBool1(statusBarVisibilityModel.getShowClock());
            logMessageObtain.setBool2(statusBarVisibilityModel.getShowNotificationIcons());
            logMessageObtain.setBool3(statusBarVisibilityModel.getShowPrimaryOngoingActivityChip());
            logMessageObtain.setInt1(statusBarVisibilityModel.getShowSecondaryOngoingActivityChip() ? 1 : 0);
            logMessageObtain.setBool4(statusBarVisibilityModel.getShowSystemInfo());
            logBuffer.commit(logMessageObtain);
        }
        LogUtil.i$default(LogUtil.TAG_STATUSBAR, "CollapsedSbFragment", "New visibilities calculated internally. " + statusBarVisibilityModel + " ", null, 8);
    }

    public final void logHideStatusBarReason(String str) {
        logHideStatusBarReason(str, false);
    }
}
