package com.oplusos.wallpaperserver;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Binder;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.os.SystemProperties;
import android.util.Log;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.oplus.systemui.biometrics.finger.KeyguardFingerprintUtils;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.wallpaperserver.DyWallpaperService;
import com.oplusos.wallpaperserver.IDyWallpaperProxy;
import java.lang.ref.WeakReference;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DyWallpaperService extends Service implements WallpaperListener {
    public static final Companion Companion = new Companion();
    public static final boolean DEBUG_AGINGVERSION = "1".equals(SystemProperties.get("persist.sys.agingtest", "0"));
    public static final boolean DEBUG_BARRIER = "1".equals(SystemProperties.get("persist.sys.stabilty.dynamic.barrierdebug", "0"));
    private static final String PERMISSION = "com.oplus.permission.safe.KEYGUARD";
    private static final String TAG = "DyWallpaperService";
    private SignalHandler mHandler;
    private final RemoteCallbackList<ITaskCallBack> mCallbacks = new RemoteCallbackList() { // from class: com.oplusos.wallpaperserver.DyWallpaperService$mCallbacks$1
        @Override // android.os.RemoteCallbackList
        public final void onCallbackDied(IInterface iInterface) {
            DyWallpaperService.SignalHandler signalHandler;
            ITaskCallBack iTaskCallBack = (ITaskCallBack) iInterface;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "DyWallpaperService-->onCallbackDied:");
            }
            super.onCallbackDied(iTaskCallBack);
            DyWallpaperService.Companion companion = DyWallpaperService.Companion;
            if ((companion.getDEBUG_AGINGVERSION() || companion.getDEBUG_BARRIER()) && (signalHandler = this.this$0.mHandler) != null) {
                signalHandler.postDelayed(DyWallpaperService$mCallbacks$1$onCallbackDied$2.INSTANCE, 1000L);
            }
        }
    };
    private final IDyWallpaperProxy.Stub mBinder = new IDyWallpaperProxy.Stub() { // from class: com.oplusos.wallpaperserver.DyWallpaperService$mBinder$1
        private final boolean checkCallPermission() {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "DyWallpaperService-->checkCallPermission");
            }
            String[] packagesForUid = this.this$0.getPackageManager().getPackagesForUid(Binder.getCallingUid());
            String str = null;
            if (packagesForUid != null) {
                if (!(packagesForUid.length == 0)) {
                    str = packagesForUid[0];
                }
            }
            if (str == null) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", "DyWallpaperService-->checkCallPermission no permission");
                }
                return false;
            }
            boolean zCheckPermission = checkPermission(this.this$0.getApplicationContext(), str);
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                OplusLockIconView$$ExternalSyntheticOutline0.m("checkCallPermission check: ", "DyWallpaperService-->", "SystemUi--Keyguard", zCheckPermission);
            }
            return zCheckPermission;
        }

        private final boolean checkPermission(Context context, String str) {
            PackageManager packageManager = context.getPackageManager();
            return packageManager != null && packageManager.checkPermission("com.oplus.permission.safe.KEYGUARD", str) == 0;
        }

        @Override // com.oplusos.wallpaperserver.IDyWallpaperProxy
        public void aodVisibilityChangeFinished() {
            if (checkCallPermission()) {
                ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getSubFullscreenController().getClass();
            }
        }

        @Override // com.oplusos.wallpaperserver.IDyWallpaperProxy
        public void register(ITaskCallBack iTaskCallBack) {
            RemoteCallbackList remoteCallbackList;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "DyWallpaperService-->binder register");
            }
            if (checkCallPermission() && (remoteCallbackList = this.this$0.mCallbacks) != null) {
                remoteCallbackList.register(iTaskCallBack);
            }
        }

        @Override // com.oplusos.wallpaperserver.IDyWallpaperProxy
        public void unregister(ITaskCallBack iTaskCallBack) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "DyWallpaperService-->binder unregister");
            }
            if (checkCallPermission()) {
                this.this$0.mCallbacks.unregister(iTaskCallBack);
            }
        }
    };

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final boolean getDEBUG_AGINGVERSION() {
            return DyWallpaperService.DEBUG_AGINGVERSION;
        }

        public final boolean getDEBUG_BARRIER() {
            return DyWallpaperService.DEBUG_BARRIER;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SignalHandler extends Handler {
        private final WeakReference<DyWallpaperService> mDyWallpaperServiceWeakReference;

        public SignalHandler(DyWallpaperService dyWallpaperService, Looper looper) {
            super(looper);
            this.mDyWallpaperServiceWeakReference = new WeakReference<>(dyWallpaperService);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            DyWallpaperService dyWallpaperService = this.mDyWallpaperServiceWeakReference.get();
            if (dyWallpaperService != null) {
                DyWallpaperService.access$sendBroadcast(dyWallpaperService, message.what, message.arg1);
            }
        }
    }

    public static final void access$sendBroadcast(DyWallpaperService dyWallpaperService, int i, int i2) {
        synchronized (dyWallpaperService.mCallbacks) {
            int iBeginBroadcast = dyWallpaperService.mCallbacks.beginBroadcast();
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "DyWallpaperService-->".concat("Message =  " + i2 + ", callbacksNum = " + iBeginBroadcast + ", num = " + dyWallpaperService.mCallbacks.getRegisteredCallbackCount()));
            }
            for (int i3 = 0; i3 < iBeginBroadcast; i3++) {
                if (i == 0) {
                    ITaskCallBack iTaskCallBack = (ITaskCallBack) dyWallpaperService.mCallbacks.getBroadcastItem(i3);
                    if (iTaskCallBack != null) {
                        iTaskCallBack.onPowerDisplayEvent(i2);
                    }
                } else if (i == 1) {
                    try {
                        ITaskCallBack iTaskCallBack2 = (ITaskCallBack) dyWallpaperService.mCallbacks.getBroadcastItem(i3);
                        if (iTaskCallBack2 != null) {
                            iTaskCallBack2.onKeyguardEvent(i2);
                        }
                    } catch (RemoteException e) {
                        Log.d(TAG, "sendBroadcast remoteError = " + e);
                    }
                }
            }
            dyWallpaperService.mCallbacks.finishBroadcast();
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "DyWallpaperService-->onBind:");
        }
        return this.mBinder;
    }

    @Override // android.app.Service
    public final void onCreate() {
        Looper looper;
        super.onCreate();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "DyWallpaperService-->onCreate:");
        }
        WallpaperSignalController.Companion.getInstance(getApplicationContext()).addListener(this);
        HandlerThread workerThread = KeyguardFingerprintUtils.getWorkerThread();
        if (workerThread == null || (looper = workerThread.getLooper()) == null) {
            return;
        }
        this.mHandler = new SignalHandler(this, looper);
    }

    @Override // android.app.Service
    public final void onDestroy() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "DyWallpaperService-->onDestroy:");
        }
        WallpaperSignalController.Companion.getInstance(getApplicationContext()).removeListener(this);
        this.mCallbacks.kill();
    }

    public final void onKeyguardEvent(int i) {
        SignalHandler signalHandler = this.mHandler;
        if (signalHandler != null) {
            Message messageObtainMessage = signalHandler.obtainMessage(1);
            messageObtainMessage.arg1 = i;
            signalHandler.sendMessage(messageObtainMessage);
        }
    }

    public final void onPowerDisplayEvent(int i) {
        SignalHandler signalHandler = this.mHandler;
        if (signalHandler != null) {
            Message messageObtainMessage = signalHandler.obtainMessage(0);
            messageObtainMessage.arg1 = i;
            signalHandler.sendMessage(messageObtainMessage);
        }
    }

    @Override // android.app.Service
    public void onRebind(Intent intent) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "DyWallpaperService-->onRebind");
        }
        super.onRebind(intent);
    }

    @Override // android.app.Service
    public void onTaskRemoved(Intent intent) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "DyWallpaperService-->onTaskRemoved");
        }
        super.onTaskRemoved(intent);
    }
}
