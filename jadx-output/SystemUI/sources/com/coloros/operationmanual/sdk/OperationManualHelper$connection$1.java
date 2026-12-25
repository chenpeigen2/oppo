package com.coloros.operationmanual.sdk;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Messenger;
import android.util.Log;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class OperationManualHelper$connection$1 implements ServiceConnection {
    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        synchronized (OperationManualHelper.locker) {
            Log.d("OperationManualHelper", "onServiceConnected...");
            OperationManualHelper.serviceMessenger = new Messenger(iBinder);
            OperationManualHelper.locker.notifyAll();
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        synchronized (OperationManualHelper.locker) {
            Log.d("OperationManualHelper", "onServiceDisconnected...");
            OperationManualHelper.serviceMessenger = null;
            OperationManualHelper.locker.notifyAll();
        }
    }
}
