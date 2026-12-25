package com.android.systemui.bluetooth.qsdialog;

import android.bluetooth.BluetoothDevice;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import java.util.List;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BluetoothTileDialogLogger {
    private final LogBuffer logBuffer;

    public BluetoothTileDialogLogger(LogBuffer logBuffer) {
        this.logBuffer = logBuffer;
    }

    public final void logActiveDeviceChanged(String str, int i) {
        LogBuffer logBuffer = this.logBuffer;
        LogLevel logLevel = LogLevel.DEBUG;
        BluetoothTileDialogLogger$$ExternalSyntheticLambda0 bluetoothTileDialogLogger$$ExternalSyntheticLambda0 = new BluetoothTileDialogLogger$$ExternalSyntheticLambda0(0);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("BluetoothTileDialogLog", logLevel, bluetoothTileDialogLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str);
        logMessageObtain.setInt1(i);
        logBuffer.commit(logMessageObtain);
    }

    public final void logAttributesChanged(String str) {
        LogBuffer logBuffer = this.logBuffer;
        LogLevel logLevel = LogLevel.DEBUG;
        BluetoothTileDialogLogger$$ExternalSyntheticLambda0 bluetoothTileDialogLogger$$ExternalSyntheticLambda0 = new BluetoothTileDialogLogger$$ExternalSyntheticLambda0(1);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("BluetoothTileDialogLog", logLevel, bluetoothTileDialogLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str);
        logBuffer.commit(logMessageObtain);
    }

    public final void logAudioSharingButtonClick(AudioSharingButtonClick audioSharingButtonClick, DeviceItem deviceItem) {
        LogBuffer logBuffer = this.logBuffer;
        LogLevel logLevel = LogLevel.DEBUG;
        BluetoothTileDialogLogger$$ExternalSyntheticLambda0 bluetoothTileDialogLogger$$ExternalSyntheticLambda0 = new BluetoothTileDialogLogger$$ExternalSyntheticLambda0(7);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("BluetoothTileDialogLog", logLevel, bluetoothTileDialogLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(audioSharingButtonClick.toString());
        logMessageObtain.setStr2(deviceItem.toString());
        logBuffer.commit(logMessageObtain);
    }

    public final void logAudioSharingRequest(AudioSharingRequest audioSharingRequest) {
        LogBuffer logBuffer = this.logBuffer;
        LogLevel logLevel = LogLevel.DEBUG;
        BluetoothTileDialogLogger$$ExternalSyntheticLambda0 bluetoothTileDialogLogger$$ExternalSyntheticLambda0 = new BluetoothTileDialogLogger$$ExternalSyntheticLambda0(9);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("BluetoothTileDialogLog", logLevel, bluetoothTileDialogLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(audioSharingRequest.toString());
        logBuffer.commit(logMessageObtain);
    }

    public final void logAudioSharingStateChanged(boolean z) {
        LogBuffer logBuffer = this.logBuffer;
        LogLevel logLevel = LogLevel.DEBUG;
        BluetoothTileDialogLogger$$ExternalSyntheticLambda0 bluetoothTileDialogLogger$$ExternalSyntheticLambda0 = new BluetoothTileDialogLogger$$ExternalSyntheticLambda0(3);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("BluetoothTileDialogLog", logLevel, bluetoothTileDialogLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(String.valueOf(z));
        logBuffer.commit(logMessageObtain);
    }

    public final void logAudioSourceStateUpdate() {
        LogBuffer logBuffer = this.logBuffer;
        LogLevel logLevel = LogLevel.DEBUG;
        BluetoothTileDialogLogger$$ExternalSyntheticLambda0 bluetoothTileDialogLogger$$ExternalSyntheticLambda0 = new BluetoothTileDialogLogger$$ExternalSyntheticLambda0(5);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        logBuffer.commit(logBuffer.obtain("BluetoothTileDialogLog", logLevel, bluetoothTileDialogLogger$$ExternalSyntheticLambda0, null));
    }

    public final void logBatteryChanged(String str, int i, byte[] bArr) {
        String string;
        LogBuffer logBuffer = this.logBuffer;
        LogLevel logLevel = LogLevel.DEBUG;
        BluetoothTileDialogLogger$$ExternalSyntheticLambda0 bluetoothTileDialogLogger$$ExternalSyntheticLambda0 = new BluetoothTileDialogLogger$$ExternalSyntheticLambda0(8);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("BluetoothTileDialogLog", logLevel, bluetoothTileDialogLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str);
        logMessageObtain.setInt1(i);
        if (bArr == null || (string = bArr.toString()) == null) {
            string = "";
        }
        logMessageObtain.setStr2(string);
        logBuffer.commit(logMessageObtain);
    }

    public final void logBluetoothState(BluetoothStateStage bluetoothStateStage, String str) {
        LogBuffer logBuffer = this.logBuffer;
        LogLevel logLevel = LogLevel.DEBUG;
        BluetoothTileDialogLogger$$ExternalSyntheticLambda0 bluetoothTileDialogLogger$$ExternalSyntheticLambda0 = new BluetoothTileDialogLogger$$ExternalSyntheticLambda0(2);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("BluetoothTileDialogLog", logLevel, bluetoothTileDialogLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(bluetoothStateStage.toString());
        logMessageObtain.setStr2(str);
        logBuffer.commit(logMessageObtain);
    }

    public final void logConnectedLeByGroupId(Map<Integer, ? extends List<BluetoothDevice>> map) {
        LogBuffer logBuffer = this.logBuffer;
        LogLevel logLevel = LogLevel.DEBUG;
        BluetoothTileDialogLogger$$ExternalSyntheticLambda0 bluetoothTileDialogLogger$$ExternalSyntheticLambda0 = new BluetoothTileDialogLogger$$ExternalSyntheticLambda0(11);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("BluetoothTileDialogLog", logLevel, bluetoothTileDialogLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(map.toString());
        logBuffer.commit(logMessageObtain);
    }

    public final void logDeviceClick(String str, DeviceItemType deviceItemType) {
        LogBuffer logBuffer = this.logBuffer;
        LogLevel logLevel = LogLevel.DEBUG;
        BluetoothTileDialogLogger$$ExternalSyntheticLambda0 bluetoothTileDialogLogger$$ExternalSyntheticLambda0 = new BluetoothTileDialogLogger$$ExternalSyntheticLambda0(10);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("BluetoothTileDialogLog", logLevel, bluetoothTileDialogLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str);
        logMessageObtain.setStr2(deviceItemType.toString());
        logBuffer.commit(logMessageObtain);
    }

    public final void logDeviceClickInAudioSharingWhenEnabled(boolean z) {
        LogBuffer logBuffer = this.logBuffer;
        LogLevel logLevel = LogLevel.DEBUG;
        BluetoothTileDialogLogger$$ExternalSyntheticLambda0 bluetoothTileDialogLogger$$ExternalSyntheticLambda0 = new BluetoothTileDialogLogger$$ExternalSyntheticLambda0(4);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("BluetoothTileDialogLog", logLevel, bluetoothTileDialogLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(String.valueOf(z));
        logBuffer.commit(logMessageObtain);
    }

    public final void logDeviceFetch(JobStatus jobStatus, DeviceFetchTrigger deviceFetchTrigger, long j) {
        LogBuffer logBuffer = this.logBuffer;
        LogLevel logLevel = LogLevel.DEBUG;
        BluetoothTileDialogLogger$$ExternalSyntheticLambda0 bluetoothTileDialogLogger$$ExternalSyntheticLambda0 = new BluetoothTileDialogLogger$$ExternalSyntheticLambda0(13);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("BluetoothTileDialogLog", logLevel, bluetoothTileDialogLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(jobStatus.toString());
        logMessageObtain.setStr2(deviceFetchTrigger.toString());
        logMessageObtain.setLong1(j);
        logBuffer.commit(logMessageObtain);
    }

    public final void logDeviceUiUpdate(long j, List<DeviceItem> list) {
        LogBuffer logBuffer = this.logBuffer;
        LogLevel logLevel = LogLevel.DEBUG;
        BluetoothTileDialogLogger$$ExternalSyntheticLambda0 bluetoothTileDialogLogger$$ExternalSyntheticLambda0 = new BluetoothTileDialogLogger$$ExternalSyntheticLambda0(6);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("BluetoothTileDialogLog", logLevel, bluetoothTileDialogLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setLong1(j);
        logMessageObtain.setStr1(list.toString());
        logBuffer.commit(logMessageObtain);
    }

    public final void logLaunchSettingsCriteriaMatched(String str, DeviceItem deviceItem) {
        LogBuffer logBuffer = this.logBuffer;
        LogLevel logLevel = LogLevel.DEBUG;
        BluetoothTileDialogLogger$$ExternalSyntheticLambda0 bluetoothTileDialogLogger$$ExternalSyntheticLambda0 = new BluetoothTileDialogLogger$$ExternalSyntheticLambda0(12);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("BluetoothTileDialogLog", logLevel, bluetoothTileDialogLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str);
        logMessageObtain.setStr2(deviceItem.toString());
        logBuffer.commit(logMessageObtain);
    }

    public final void logProfileConnectionStateChanged(String str, String str2, int i) {
        LogBuffer logBuffer = this.logBuffer;
        LogLevel logLevel = LogLevel.DEBUG;
        BluetoothTileDialogLogger$$ExternalSyntheticLambda0 bluetoothTileDialogLogger$$ExternalSyntheticLambda0 = new BluetoothTileDialogLogger$$ExternalSyntheticLambda0(14);
        LogBuffer.Companion.getClass();
        if (LogBuffer.isLogBufferDisabled) {
            return;
        }
        LogMessage logMessageObtain = logBuffer.obtain("BluetoothTileDialogLog", logLevel, bluetoothTileDialogLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setStr1(str);
        logMessageObtain.setStr2(str2);
        logMessageObtain.setInt1(i);
        logBuffer.commit(logMessageObtain);
    }
}
