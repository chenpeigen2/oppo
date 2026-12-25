package com.android.serial.accessdialog;

import android.annotation.RequiresPermission;
import android.hardware.serial.SerialPortListener;
import android.os.IBinder;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface SerialAccessManager {
    @RequiresPermission("android.permission.MANAGE_SERIAL_PORTS")
    void grantSerialPortAccess(String str, int i, boolean z, IBinder iBinder);

    void registerSerialPortListener(Executor executor, SerialPortListener serialPortListener);

    @RequiresPermission("android.permission.MANAGE_SERIAL_PORTS")
    void revokeSerialPortAccess(String str, int i, boolean z, IBinder iBinder);

    void unregisterSerialPortListener(SerialPortListener serialPortListener);
}
