package com.oplus.systemui.common.recovery;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import com.oplus.systemui.common.recovery.SystemUiRecoverySettingsService;
import com.oplus.systemui.common.service.RecoveryService$RecoveryTask;
import com.oplus.systemui.common.service.RecoveryService$ServerHandler;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SystemUiRecoverySettingsService extends Service {
    public static final Companion Companion = new Companion();
    private static final String TAG = "SystemUiRecoverySettingsService";
    public RecoveryService$RecoveryTask mRecoveryTask;
    private final SystemUiRecoveryProxyConfig systemUiRecoveryProxyStartable;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class Companion {
    }

    public SystemUiRecoverySettingsService(SystemUiRecoveryProxyConfig systemUiRecoveryProxyConfig) {
        this.systemUiRecoveryProxyStartable = systemUiRecoveryProxyConfig;
    }

    public boolean doRecoveryOperation(Context context) {
        SystemUIRecoveryProxyManager.Companion.getInstance().handleRecovery(context);
        return true;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [com.oplus.systemui.common.service.RecoveryService$RecoveryTask] */
    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        this.mRecoveryTask = new AsyncTask(this) { // from class: com.oplus.systemui.common.service.RecoveryService$RecoveryTask
            public final SystemUiRecoverySettingsService mContext;
            public Messenger mMessenger;

            {
                this.mContext = this;
            }

            @Override // android.os.AsyncTask
            public final Object doInBackground(Object[] objArr) {
                this.mMessenger = ((Messenger[]) objArr)[0];
                return Boolean.valueOf(this.this$0.doRecoveryOperation(this.mContext));
            }

            @Override // android.os.AsyncTask
            public final void onPostExecute(Object obj) throws RemoteException {
                try {
                    this.mMessenger.send(Message.obtain((Handler) null, ((Boolean) obj).booleanValue() ? 2 : 3));
                } catch (RemoteException e) {
                    LogUtil.e(LogUtil.TAG_COMMON, "RecoveryService", "mMessenger send failed, e:" + e);
                }
            }
        };
        RecoveryService$RecoveryTask recoveryService$RecoveryTask = this.mRecoveryTask;
        RecoveryService$ServerHandler recoveryService$ServerHandler = new RecoveryService$ServerHandler();
        recoveryService$ServerHandler.mTask = recoveryService$RecoveryTask;
        return new Messenger(recoveryService$ServerHandler).getBinder();
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        this.systemUiRecoveryProxyStartable.init();
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        RecoveryService$RecoveryTask recoveryService$RecoveryTask = this.mRecoveryTask;
        if (recoveryService$RecoveryTask != null) {
            recoveryService$RecoveryTask.cancel(true);
        }
    }

    @Override // android.app.Service
    public final boolean onUnbind(Intent intent) {
        RecoveryService$RecoveryTask recoveryService$RecoveryTask = this.mRecoveryTask;
        if (recoveryService$RecoveryTask != null) {
            recoveryService$RecoveryTask.cancel(true);
        }
        return super.onUnbind(intent);
    }
}
