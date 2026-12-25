package com.google.android.setupdesign.data;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.google.android.setupcompat.restore.restoreprogress.IRestoreProgressService;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class RestoreProgressRepository$serviceFlow$1$connection$1 implements ServiceConnection {
    public /* synthetic */ ProducerScope $$this$callbackFlow;
    public /* synthetic */ RestoreProgressRepository this$0;

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        signalRetry("Binding died (permanent)");
    }

    @Override // android.content.ServiceConnection
    public final void onNullBinding(ComponentName componentName) {
        RestoreProgressRepository.logger.e("Service rejected intent. Closing flow gracefully.");
        this.$$this$callbackFlow.close(null);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        RestoreProgressRepository.logger.atInfo("RestoreProgressService connected");
        IRestoreProgressService iRestoreProgressServiceAsInterface = IRestoreProgressService.Stub.asInterface(iBinder);
        if (iRestoreProgressServiceAsInterface != null) {
            this.this$0.currentService.set(iRestoreProgressServiceAsInterface);
            this.$$this$callbackFlow.mo11133trySendJP2dKIU(iRestoreProgressServiceAsInterface);
        } else {
            RestoreProgressRepository.logger.e("Service binder was null. Closing flow gracefully.");
            this.$$this$callbackFlow.close(null);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        signalRetry("Service disconnected (transient)");
    }

    public final void signalRetry(String str) {
        RestoreProgressRepository.logger.atInfo("Signaling retry: ".concat(str));
        this.$$this$callbackFlow.close(new ServiceConnectionException(str));
    }
}
