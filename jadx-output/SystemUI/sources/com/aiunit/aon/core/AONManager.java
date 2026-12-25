package com.aiunit.aon.core;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Process;
import android.os.RemoteException;
import android.os.UserHandle;
import android.util.Log;
import com.aiunit.aon.AON.AnswerPhoneGesture$1$$ExternalSyntheticOutline0;
import com.aiunit.aon.common.ConnectionCallback;
import com.aiunit.aon.common.ConnectionCallbackNew;
import com.aiunit.aon.utils.IAONService;
import com.aiunit.aon.utils.common.CVLog;
import com.oplus.compat.content.ContextNative;
import com.oplus.wrapper.app.ActivityManager;
import com.oplus.wrapper.os.SystemProperties;
import java.util.Iterator;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public class AONManager {
    private static final String BACKGROUND_SERVICE = "com.aiunit.aon.AONService.Background";
    private static final long BIND_TIME_OUT_IN_MS = 3000;
    private static final String CLS_NAME = "com.aiunit.aon.AONService";
    private static final String PKG_NAME = "com.aiunit.aon";
    private static final int RECONNECT_TIMEOUT_IN_MS = 1500;
    private static final String SYSTEM_CAMERA_APP_WHITELIST_PRO = "ro.camera.privileged.3rdpartyApp";
    private static final String TAG = "AONManager";
    private static volatile AONManager sInstance;
    private volatile IAONService mAONService;
    private volatile ComponentName mComponentName;
    private volatile Context mContext;
    private final CallbackManager mConnectionCallbackManager = new CallbackManager();
    private final CallbackManager mConnectionCallbackNewManager = new CallbackManager();
    private final IBinder.DeathRecipient mDeathRecipient = new IBinder.DeathRecipient() { // from class: com.aiunit.aon.core.AONManager.1
        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            CVLog.e(AONManager.TAG, "binderDied! this.sAONService:" + AONManager.this.mAONService);
            AONManager aONManager = AONManager.this;
            aONManager.doOnServiceDisconnected(aONManager.mComponentName);
        }
    };
    private volatile boolean mServiceBind = false;
    private volatile int mCurrentUserId = 0;
    private final Handler mMainHandler = new Handler(Looper.getMainLooper());
    private final Runnable mUnbindServiceAction = new Runnable() { // from class: com.aiunit.aon.core.AONManager.2
        @Override // java.lang.Runnable
        public void run() {
            try {
                CVLog.w(AONManager.TAG, "connect service timeout, do unbind");
                IAONService iAONService = AONManager.this.mAONService;
                if (iAONService == null) {
                    AONManager.this.unbindServiceInner();
                    return;
                }
                CVLog.w(AONManager.TAG, "mAONService:" + iAONService.asBinder() + " exist, do nothing");
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    };
    private final ServiceConnection mServiceConnection = new ServiceConnection() { // from class: com.aiunit.aon.core.AONManager.3
        @Override // android.content.ServiceConnection
        public void onBindingDied(ComponentName componentName) {
            CVLog.w(AONManager.TAG, "onBindingDied:" + componentName);
            AONManager.this.doOnServiceDisconnectedAndUnbind(componentName);
        }

        @Override // android.content.ServiceConnection
        public void onNullBinding(ComponentName componentName) {
            CVLog.w(AONManager.TAG, "onNullBinding:" + componentName);
            AONManager.this.doOnServiceDisconnectedAndUnbind(componentName);
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            CVLog.i(AONManager.TAG, "service " + iBinder + " connected!");
            AONManager.this.doOnServiceConnected(componentName, iBinder);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            CVLog.i(AONManager.TAG, "service:" + AONManager.this.mAONService + " disconnected " + componentName);
            AONManager.this.doOnServiceDisconnected(componentName);
            CVLog.i(AONManager.TAG, "wait service reconnected");
            AONManager aONManager = AONManager.this;
            aONManager.mMainHandler.removeCallbacks(aONManager.mUnbindServiceAction);
            AONManager aONManager2 = AONManager.this;
            aONManager2.mMainHandler.postDelayed(aONManager2.mUnbindServiceAction, 1500L);
        }
    };

    private AONManager() {
    }

    public static void clear() {
        getInstance().clearCallback(false);
    }

    private void clearCallback(boolean z) {
        if (z) {
            this.mConnectionCallbackNewManager.clear();
        } else {
            this.mConnectionCallbackManager.clear();
        }
    }

    public static void clearNew() {
        getInstance().clearCallback(true);
    }

    private synchronized void connectBinderService() {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(PKG_NAME, CLS_NAME));
        if (this.mContext == null) {
            CVLog.w(TAG, "mContext is null");
            return;
        }
        CVLog.i(TAG, "connectBinderService this.mContext.getPackageName() " + this.mContext.getPackageName() + " / intent " + intent);
        try {
            if (Process.isApplicationUid(Process.myUid())) {
                String str = SystemProperties.get(SYSTEM_CAMERA_APP_WHITELIST_PRO, "");
                if (str == null || !str.contains(PKG_NAME)) {
                    this.mContext.startForegroundService(intent);
                } else {
                    CVLog.i(TAG, "AON is in the whiteList");
                    intent.putExtra(BACKGROUND_SERVICE, true);
                }
                this.mServiceBind = this.mContext.bindService(intent, this.mServiceConnection, 1);
            } else {
                String str2 = SystemProperties.get(SYSTEM_CAMERA_APP_WHITELIST_PRO, "");
                if (str2 == null || !str2.contains(PKG_NAME)) {
                    CVLog.i(TAG, "AON is not in the whiteList");
                    this.mContext.getClass().getMethod("startForegroundServiceAsUser", Intent.class, UserHandle.class).invoke(this.mContext, intent, com.oplus.wrapper.os.UserHandle.CURRENT);
                } else {
                    CVLog.i(TAG, "AON is in the whiteList");
                    intent.putExtra(BACKGROUND_SERVICE, true);
                }
                if (this.mContext.getPackageManager().checkSignatures(Process.myUid(), 1000) == 0) {
                    this.mServiceBind = ((Boolean) this.mContext.getClass().getMethod("bindServiceAsUser", Intent.class, ServiceConnection.class, Integer.TYPE, UserHandle.class).invoke(this.mContext, intent, this.mServiceConnection, 1, com.oplus.wrapper.os.UserHandle.CURRENT)).booleanValue();
                } else {
                    CVLog.i(TAG, "ContextNative.bindServiceAsUser");
                    Context context = this.mContext;
                    ServiceConnection serviceConnection = this.mServiceConnection;
                    UserHandle userHandle = com.oplus.wrapper.os.UserHandle.CURRENT;
                    this.mServiceBind = ContextNative.bindServiceAsUser(context, intent, serviceConnection);
                }
            }
            this.mCurrentUserId = getCurrentUserId();
            if (this.mServiceBind) {
                CVLog.i(TAG, "bindService success");
                this.mMainHandler.postDelayed(this.mUnbindServiceAction, BIND_TIME_OUT_IN_MS);
            } else {
                CVLog.w(TAG, "bindService failed, do unbind");
                unbindServiceInner();
            }
        } catch (Exception e) {
            Log.e(TAG, "connectBinderService error: " + e);
            e.printStackTrace();
        }
    }

    private synchronized void connectBinderServiceAsUser() {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(PKG_NAME, CLS_NAME));
        if (this.mContext == null) {
            CVLog.w(TAG, "mContext is null");
            return;
        }
        CVLog.i(TAG, "connectBinderServiceAsUser this.mContext.getPackageName() " + this.mContext.getPackageName() + " / intent " + intent);
        try {
            String str = SystemProperties.get(SYSTEM_CAMERA_APP_WHITELIST_PRO, "");
            if (str == null || !str.contains(PKG_NAME)) {
                CVLog.i(TAG, "AON is not in the whiteList");
                this.mContext.getClass().getMethod("startForegroundServiceAsUser", Intent.class, UserHandle.class).invoke(this.mContext, intent, com.oplus.wrapper.os.UserHandle.CURRENT);
            } else {
                CVLog.i(TAG, "AON is in the whiteList");
                intent.putExtra(BACKGROUND_SERVICE, true);
            }
            if (this.mContext.getPackageManager().checkSignatures(Process.myUid(), 1000) == 0) {
                this.mServiceBind = ((Boolean) this.mContext.getClass().getMethod("bindServiceAsUser", Intent.class, ServiceConnection.class, Integer.TYPE, UserHandle.class).invoke(this.mContext, intent, this.mServiceConnection, 1, com.oplus.wrapper.os.UserHandle.CURRENT)).booleanValue();
            } else {
                CVLog.i(TAG, "ContextNative.bindServiceAsUser");
                Context context = this.mContext;
                ServiceConnection serviceConnection = this.mServiceConnection;
                UserHandle userHandle = com.oplus.wrapper.os.UserHandle.CURRENT;
                this.mServiceBind = ContextNative.bindServiceAsUser(context, intent, serviceConnection);
            }
            this.mCurrentUserId = getCurrentUserId();
            if (this.mServiceBind) {
                CVLog.i(TAG, "bindService success");
                this.mMainHandler.postDelayed(this.mUnbindServiceAction, BIND_TIME_OUT_IN_MS);
            } else {
                CVLog.w(TAG, "bindService failed, do unbind");
                unbindServiceInner();
            }
        } catch (Exception e) {
            Log.e(TAG, "connectBinderServiceAsUser error: " + e);
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doOnServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.mMainHandler.removeCallbacks(this.mUnbindServiceAction);
        synchronized (this) {
            this.mComponentName = componentName;
            this.mAONService = IAONService.Stub.asInterface(iBinder);
            if (this.mAONService != null) {
                try {
                    this.mAONService.asBinder().linkToDeath(this.mDeathRecipient, 0);
                } catch (RemoteException e) {
                    CVLog.e(TAG, "Link to death error." + e.getMessage());
                    e.printStackTrace();
                }
            }
        }
        notifyServiceConnected(componentName, iBinder);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doOnServiceDisconnected(ComponentName componentName) {
        this.mMainHandler.removeCallbacks(this.mUnbindServiceAction);
        CVLog.i(TAG, "doOnServiceDisconnected," + componentName);
        if (componentName == null) {
            componentName = new ComponentName(PKG_NAME, CLS_NAME);
        }
        synchronized (this) {
            if (this.mAONService != null) {
                try {
                    this.mAONService.asBinder().unlinkToDeath(this.mDeathRecipient, 0);
                } catch (Exception e) {
                    CVLog.e(TAG, "UnLink to death error." + e.getMessage());
                }
                this.mComponentName = null;
                this.mAONService = null;
            } else {
                this.mComponentName = null;
                this.mAONService = null;
            }
        }
        notifyServiceDisconnected(componentName);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doOnServiceDisconnectedAndUnbind(ComponentName componentName) {
        this.mMainHandler.removeCallbacks(this.mUnbindServiceAction);
        unbindServiceInner();
        doOnServiceDisconnected(componentName);
    }

    private int getCurrentUserId() {
        try {
            return ActivityManager.getCurrentUser();
        } catch (Throwable unused) {
            CVLog.i(TAG, "getCurrentUserId failed by ActivityManager");
            return com.oplus.wrapper.os.UserHandle.getUserId(Process.myUid());
        }
    }

    public static AONManager getInstance() {
        if (sInstance == null) {
            synchronized (AONManager.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new AONManager();
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    private void notifyServiceConnected(ComponentName componentName, IBinder iBinder) {
        List<Object> list = this.mConnectionCallbackManager.getList();
        if (!list.isEmpty()) {
            Iterator<Object> it = list.iterator();
            while (it.hasNext()) {
                ConnectionCallback connectionCallback = (ConnectionCallback) it.next();
                if (connectionCallback != null) {
                    connectionCallback.onServiceConnect();
                }
            }
        }
        List<Object> list2 = this.mConnectionCallbackNewManager.getList();
        if (list2.isEmpty()) {
            return;
        }
        Iterator<Object> it2 = list2.iterator();
        while (it2.hasNext()) {
        }
    }

    private void notifyServiceDisconnected(ComponentName componentName) {
        List<Object> list = this.mConnectionCallbackManager.getList();
        if (!list.isEmpty()) {
            Iterator<Object> it = list.iterator();
            while (it.hasNext()) {
                ConnectionCallback connectionCallback = (ConnectionCallback) it.next();
                if (connectionCallback != null) {
                    connectionCallback.onServiceDisconnect();
                }
            }
        }
        List<Object> list2 = this.mConnectionCallbackNewManager.getList();
        if (list2.isEmpty()) {
            return;
        }
        Iterator<Object> it2 = list2.iterator();
        while (it2.hasNext()) {
        }
    }

    private void printLibraryVersion() {
        try {
            CVLog.i(TAG, "library version:14.0.11");
        } catch (Throwable th) {
            CVLog.e(TAG, "read versionName failed:" + th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void unbindServiceInner() {
        try {
            CVLog.i(TAG, "unbind service");
            this.mServiceBind = false;
            if (this.mContext != null) {
                this.mContext.unbindService(this.mServiceConnection);
            }
        } catch (Exception e) {
            CVLog.e(TAG, "unbind service connection error." + e.getMessage());
        }
    }

    public IAONService getAONService() {
        return this.mAONService;
    }

    public String getServerState() {
        IAONService iAONService = this.mAONService;
        if (iAONService != null) {
            return iAONService.getServerState();
        }
        CVLog.w(TAG, "service is null, please call after service connected");
        return "Unknown";
    }

    public String getVersionInfo() {
        IAONService iAONService = this.mAONService;
        if (iAONService != null) {
            return iAONService.getVersionInfo();
        }
        CVLog.w(TAG, "service is null, please call after service connected");
        return "Unknown";
    }

    public void init(Context context, ConnectionCallback connectionCallback) {
        ComponentName componentName;
        IBinder iBinderAsBinder;
        CVLog.i(TAG, "init sAONService: " + this.mAONService + " context: " + context + " callback: " + connectionCallback + " mServiceBinded: " + this.mServiceBind);
        printLibraryVersion();
        if (context == null || connectionCallback == null) {
            CVLog.w(TAG, "callback or context is null");
            return;
        }
        this.mConnectionCallbackManager.addCallback(connectionCallback);
        int currentUserId = getCurrentUserId();
        AnswerPhoneGesture$1$$ExternalSyntheticOutline0.m(currentUserId, "init with id:", TAG);
        synchronized (this) {
            try {
                this.mContext = context.getApplicationContext();
                if (this.mContext == null) {
                    CVLog.w(TAG, "getApplicationContext is null");
                    this.mContext = context;
                }
                if (!this.mServiceBind) {
                    connectBinderServiceAsUser();
                } else if (currentUserId != this.mCurrentUserId) {
                    CVLog.w(TAG, "user changed from " + this.mCurrentUserId + " to " + currentUserId + ", unbind and rebind");
                    unBindService();
                    connectBinderServiceAsUser();
                } else if (this.mAONService != null) {
                    iBinderAsBinder = this.mAONService.asBinder();
                    componentName = this.mComponentName;
                } else {
                    CVLog.i(TAG, "did bindService, wait result");
                }
                iBinderAsBinder = null;
                componentName = null;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (iBinderAsBinder != null) {
            CVLog.i(TAG, "service already connected");
            notifyServiceConnected(componentName, iBinderAsBinder);
        }
    }

    public void initNew(Context context, ConnectionCallbackNew connectionCallbackNew) {
        ComponentName componentName;
        IBinder iBinderAsBinder;
        CVLog.i(TAG, "initNew sAONService: " + this.mAONService + " context: " + context + " callback: " + connectionCallbackNew + " mServiceBinded: " + this.mServiceBind);
        printLibraryVersion();
        if (context == null || connectionCallbackNew == null) {
            CVLog.w(TAG, "callback or context is null");
            return;
        }
        this.mConnectionCallbackNewManager.addCallback(connectionCallbackNew);
        int currentUserId = getCurrentUserId();
        AnswerPhoneGesture$1$$ExternalSyntheticOutline0.m(currentUserId, "initNew with id:", TAG);
        synchronized (this) {
            try {
                this.mContext = context.getApplicationContext();
                if (this.mContext == null) {
                    CVLog.w(TAG, "getApplicationContext is null");
                    this.mContext = context;
                }
                if (!this.mServiceBind) {
                    connectBinderService();
                } else if (currentUserId != this.mCurrentUserId) {
                    CVLog.w(TAG, "user changed from " + this.mCurrentUserId + " to " + currentUserId + ", unbind and rebind");
                    unBindService();
                    connectBinderService();
                } else if (this.mAONService != null) {
                    iBinderAsBinder = this.mAONService.asBinder();
                    componentName = this.mComponentName;
                } else {
                    CVLog.i(TAG, "did bindService, wait result");
                }
                iBinderAsBinder = null;
                componentName = null;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (iBinderAsBinder != null) {
            CVLog.i(TAG, "service already connected");
            notifyServiceConnected(componentName, iBinderAsBinder);
        }
    }

    public synchronized void release(boolean z) {
        try {
            CVLog.i(TAG, "release service: " + this.mAONService + ", forceClear:" + z);
            if (!z) {
                int currentUserId = getCurrentUserId();
                if (currentUserId == this.mCurrentUserId) {
                    if (!this.mConnectionCallbackManager.isNotEmpty()) {
                        if (this.mConnectionCallbackNewManager.isNotEmpty()) {
                        }
                    }
                    CVLog.i(TAG, "this some callback that mean some action is running, not release.");
                    CVLog.i(TAG, "mConnectionCallbackList:" + this.mConnectionCallbackManager.getList());
                    CVLog.i(TAG, "mConnectionCallbackNewList:" + this.mConnectionCallbackNewManager.getList());
                    return;
                }
                CVLog.w(TAG, "currentUserId:" + currentUserId + " != " + this.mCurrentUserId + ", do release");
            }
            this.mMainHandler.removeCallbacks(this.mUnbindServiceAction);
            CVLog.i(TAG, "release service: " + this.mAONService);
            if (this.mAONService != null) {
                try {
                    this.mAONService.asBinder().unlinkToDeath(this.mDeathRecipient, 0);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            this.mComponentName = null;
            this.mAONService = null;
            this.mConnectionCallbackManager.clear();
            this.mConnectionCallbackNewManager.clear();
            unbindServiceInner();
        } catch (Throwable th) {
            throw th;
        }
    }

    public void removeConnectionCallback(ConnectionCallback connectionCallback) {
        if (!this.mConnectionCallbackManager.removeCallback(connectionCallback)) {
            CVLog.i(TAG, "remove do nothing: not find this callback");
            return;
        }
        CVLog.i(TAG, "removeConnectionCallback:" + connectionCallback);
    }

    public void removeConnectionCallbackNew(ConnectionCallbackNew connectionCallbackNew) {
        if (!this.mConnectionCallbackNewManager.removeCallback(connectionCallbackNew)) {
            CVLog.i(TAG, "removeNew do nothing: not find this callback");
            return;
        }
        CVLog.i(TAG, "removeConnectionCallbackNew:" + connectionCallbackNew);
    }

    public synchronized void unBindService() {
        CVLog.i(TAG, "unBindService");
        this.mMainHandler.removeCallbacks(this.mUnbindServiceAction);
        if (this.mAONService != null) {
            try {
                this.mAONService.asBinder().unlinkToDeath(this.mDeathRecipient, 0);
            } catch (Exception e) {
                e.printStackTrace();
            }
            this.mComponentName = null;
            this.mAONService = null;
            unbindServiceInner();
        } else {
            this.mComponentName = null;
            this.mAONService = null;
            unbindServiceInner();
        }
    }

    public synchronized void release() {
        release(true);
    }
}
