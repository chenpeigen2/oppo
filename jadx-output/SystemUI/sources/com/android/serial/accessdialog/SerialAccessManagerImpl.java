package com.android.serial.accessdialog;

import android.annotation.RequiresPermission;
import android.hardware.serial.SerialManager;
import android.hardware.serial.SerialPortListener;
import android.os.IBinder;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SerialAccessManagerImpl implements SerialAccessManager {
    private final SerialManager serialManager;

    public SerialAccessManagerImpl(SerialManager serialManager) {
        this.serialManager = serialManager;
    }

    @Override // com.android.serial.accessdialog.SerialAccessManager
    @RequiresPermission("android.permission.MANAGE_SERIAL_PORTS")
    public void grantSerialPortAccess(String str, int i, boolean z, IBinder iBinder) {
        this.serialManager.grantSerialPortAccess(str, i, z, iBinder);
    }

    @Override // com.android.serial.accessdialog.SerialAccessManager
    public void registerSerialPortListener(Executor executor, SerialPortListener serialPortListener) {
        this.serialManager.registerSerialPortListener(executor, serialPortListener);
    }

    @Override // com.android.serial.accessdialog.SerialAccessManager
    @RequiresPermission("android.permission.MANAGE_SERIAL_PORTS")
    public void revokeSerialPortAccess(String str, int i, boolean z, IBinder iBinder) {
        this.serialManager.revokeSerialPortAccess(str, i, z, iBinder);
    }

    @Override // com.android.serial.accessdialog.SerialAccessManager
    public void unregisterSerialPortListener(SerialPortListener serialPortListener) {
        this.serialManager.unregisterSerialPortListener(serialPortListener);
    }
}
