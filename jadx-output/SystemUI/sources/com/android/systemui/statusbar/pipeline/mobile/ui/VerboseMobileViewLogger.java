package com.android.systemui.statusbar.pipeline.mobile.ui;

import android.view.View;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class VerboseMobileViewLogger {
    private final LogBuffer buffer;

    public VerboseMobileViewLogger(LogBuffer logBuffer) {
        this.buffer = logBuffer;
    }

    public final void logBinderReceivedNetworkTypeIcon(View view, int i, Icon.Resource resource) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.VERBOSE;
        VerboseMobileViewLogger$$ExternalSyntheticLambda0 verboseMobileViewLogger$$ExternalSyntheticLambda0 = new VerboseMobileViewLogger$$ExternalSyntheticLambda0(3);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("VerboseMobileViewLogger", logLevel, verboseMobileViewLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(MobileViewLogger.Companion.getIdForLogging(view));
        logMessageObtain.setInt1(i);
        logMessageObtain.setBool1(resource != null);
        logMessageObtain.setInt2(resource != null ? resource.getResId().intValue() : -1);
        logBuffer.commit(logMessageObtain);
    }

    public final void logBinderReceivedSignalCellularTypeIcon(View view, int i, SignalIconModel.CellularTypeIconModel cellularTypeIconModel, int i2, boolean z) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.VERBOSE;
        VerboseMobileViewLogger$$ExternalSyntheticLambda0 verboseMobileViewLogger$$ExternalSyntheticLambda0 = new VerboseMobileViewLogger$$ExternalSyntheticLambda0(1);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("VerboseMobileViewLogger", logLevel, verboseMobileViewLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(MobileViewLogger.Companion.getIdForLogging(view));
        logMessageObtain.setInt1(i);
        logMessageObtain.setInt2(cellularTypeIconModel.getLevel());
        logMessageObtain.setLong1(cellularTypeIconModel.getNumberOfLevels());
        logMessageObtain.setLong2(i2);
        logMessageObtain.setBool1(cellularTypeIconModel.getShowExclamationMark());
        logMessageObtain.setBool2(z);
        logMessageObtain.setStr2("cellular");
        if (cellularTypeIconModel instanceof SignalIconModel.CellularTypeIconModel.SatelliteV2) {
            logMessageObtain.setStr2("satelliteV2");
        }
        logBuffer.commit(logMessageObtain);
    }

    public final void logBinderReceivedSignalSatelliteIcon(View view, int i, SignalIconModel.Satellite satellite) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.VERBOSE;
        VerboseMobileViewLogger$$ExternalSyntheticLambda0 verboseMobileViewLogger$$ExternalSyntheticLambda0 = new VerboseMobileViewLogger$$ExternalSyntheticLambda0(4);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("VerboseMobileViewLogger", logLevel, verboseMobileViewLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(MobileViewLogger.Companion.getIdForLogging(view));
        logMessageObtain.setInt1(i);
        logMessageObtain.setInt2(satellite.getLevel());
        logBuffer.commit(logMessageObtain);
    }

    public final void logBinderReceivedVisibility(View view, int i, boolean z) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.VERBOSE;
        VerboseMobileViewLogger$$ExternalSyntheticLambda0 verboseMobileViewLogger$$ExternalSyntheticLambda0 = new VerboseMobileViewLogger$$ExternalSyntheticLambda0(2);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("VerboseMobileViewLogger", logLevel, verboseMobileViewLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(MobileViewLogger.Companion.getIdForLogging(view));
        logMessageObtain.setInt1(i);
        logMessageObtain.setBool1(z);
        logBuffer.commit(logMessageObtain);
    }

    public final void logBinderSignalIconResult(View view, int i, int i2) {
        LogBuffer logBuffer = this.buffer;
        LogLevel logLevel = LogLevel.VERBOSE;
        VerboseMobileViewLogger$$ExternalSyntheticLambda0 verboseMobileViewLogger$$ExternalSyntheticLambda0 = new VerboseMobileViewLogger$$ExternalSyntheticLambda0(0);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("VerboseMobileViewLogger", logLevel, verboseMobileViewLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(MobileViewLogger.Companion.getIdForLogging(view));
        logMessageObtain.setInt1(i);
        logMessageObtain.setInt2(i2);
        logBuffer.commit(logMessageObtain);
    }
}
