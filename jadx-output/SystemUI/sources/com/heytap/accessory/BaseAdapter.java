package com.heytap.accessory;

import android.annotation.TargetApi;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import android.os.Process;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.os.TransactionTooLargeException;
import com.heytap.accessory.api.IDeathCallback;
import com.heytap.accessory.api.IFrameworkManager;
import com.heytap.accessory.api.IMsgExpCallback;
import com.heytap.accessory.api.IPeerAgentAuthCallback;
import com.heytap.accessory.api.IPeerAgentCallback;
import com.heytap.accessory.api.IServiceChannelCallback;
import com.heytap.accessory.api.IServiceConnectionCallback;
import com.heytap.accessory.api.IServiceConnectionIndicationCallback;
import com.heytap.accessory.bean.GeneralException;
import com.heytap.accessory.bean.PeerAgent;
import com.heytap.accessory.bean.ServiceProfile;
import com.heytap.accessory.constant.AFConstants;
import com.heytap.accessory.logging.SdkLog;
import com.heytap.accessory.utils.ClassUtils;
import com.heytap.accessory.utils.ConfigUtil;
import com.heytap.accessory.utils.PackageUtils;
import com.heytap.accessory.utils.SdkConfig;
import com.heytap.accessory.utils.buffer.Buffer;
import java.lang.invoke.VarHandle;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BaseAdapter {
    public static final String ACTION_ACCESSORY_STATUS_CHANGED = "com.heytap.accessory.action.ACCESSORY_STATUS_CHANGED";
    public static final String ACTION_SERVICE_CONNECTION_REQUESTED = "com.heytap.accessory.action.SERVICE_CONNECTION_REQUESTED";
    private static final int BIND_SERVICE_MAX_ATTEMPTS = 5;
    private static final int ERROR_FATAL = 20001;
    private static final int ERROR_PERMISSION_DENIED = 20003;
    private static final int ERROR_PERMISSION_FAILED = 20004;
    public static final String EXTRA_PEER_AGENT = "peerAgent";
    public static final String EXTRA_TRANSACTION_ID = "transactionId";
    public static final String INTERNAL_FILE_CONSUMER = "com.heytap.accessory.file.receiver.FileConsumerImpl";
    public static final String INTERNAL_STREAM_CONSUMER = "com.heytap.accessory.stream.receiver.StreamConsumerImpl";
    private static final String TAG = "BaseAdapter";
    private static volatile BaseAdapter sAdapter;
    private final Set<d> mAgentCallbacks;
    private long mAppConnectionId;
    private Handler mBackgroundHandler;
    private final c mConnection;
    private final Context mContext;
    private final IDeathCallback mDeathCallback;
    private ServiceConnection mFtCConnection;
    private volatile boolean mIsFtBounded = false;
    private volatile boolean mIsStBounded = false;
    private ResultReceiver mProxyReceiver;
    private final ServiceConnectionIndicationCallback mScIndicationCallback;
    private IFrameworkManager mServiceProxy;
    private ServiceConnection mStConnection;
    private int mState;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class DeathCallbackStub extends IDeathCallback.Stub {
        private final String a;

        public DeathCallbackStub(String str) {
            this.a = str;
        }

        @Override // com.heytap.accessory.api.IDeathCallback
        public String getAppName() {
            return this.a;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class a implements ServiceConnection {
        public /* synthetic */ BaseAdapter a;

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            SdkLog.d(BaseAdapter.TAG, "Connected to consumer FT service");
            this.a.mIsFtBounded = true;
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            SdkLog.d(BaseAdapter.TAG, "File transfer connection closed");
            this.a.mIsFtBounded = false;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class b implements ServiceConnection {
        public /* synthetic */ BaseAdapter a;

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            SdkLog.d(BaseAdapter.TAG, "Connected to consumer FT service");
            this.a.mIsStBounded = true;
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            SdkLog.d(BaseAdapter.TAG, "File transfer connection closed");
            this.a.mIsStBounded = false;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class c implements ServiceConnection {
        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            synchronized (BaseAdapter.sAdapter) {
                if (iBinder != null) {
                    SdkLog.d(BaseAdapter.TAG, "Accessory service connected");
                    BaseAdapter.sAdapter.mServiceProxy = IFrameworkManager.Stub.asInterface(iBinder);
                    try {
                        Bundle bundleMakeFrameworkConnection = BaseAdapter.sAdapter.mServiceProxy.makeFrameworkConnection(Process.myPid(), BaseAdapter.sAdapter.mContext.getPackageName(), BaseAdapter.sAdapter.mDeathCallback, Config.getSdkVersionCode(), BaseAdapter.sAdapter.mScIndicationCallback);
                        if (bundleMakeFrameworkConnection == null) {
                            SdkLog.e(BaseAdapter.TAG, "Unable to setup client Identity.Invalid response from Framework");
                            return;
                        }
                        BaseAdapter.sAdapter.mAppConnectionId = bundleMakeFrameworkConnection.getLong(AFConstants.EXTRA_CLIENT_ID, -1L);
                        if (BaseAdapter.sAdapter.mAppConnectionId == -1) {
                            BaseAdapter.sAdapter.setState(-1);
                            SdkLog.e(BaseAdapter.TAG, "Unable to setup client Identity.Error:" + bundleMakeFrameworkConnection.getInt(AFConstants.EXTRA_ERROR_CODE));
                            return;
                        }
                        SdkLog.i(BaseAdapter.TAG, "Received AppConnectionId:" + BaseAdapter.sAdapter.mAppConnectionId);
                        BaseAdapter.sAdapter.setState(1);
                        int i = bundleMakeFrameworkConnection.getInt(AFConstants.EXTRA_KEY_PROCESS_ID);
                        if (i == Process.myPid()) {
                            BaseAdapter.sAdapter.mProxyReceiver = BaseAdapter.sAdapter.mServiceProxy.getClientCallback(BaseAdapter.sAdapter.mAppConnectionId);
                            SdkLog.i(BaseAdapter.TAG, "Running in OAF process, Updated my proxy: " + BaseAdapter.sAdapter.mProxyReceiver);
                        }
                        SdkConfig.setFrameworkProcessId(i);
                        SdkConfig.setFrameworkMaxHeaderLength(bundleMakeFrameworkConnection.getInt(AFConstants.EXTRA_KEY_MAX_HEADER_LEN));
                        SdkConfig.setFrameworkMaxFooterLength(bundleMakeFrameworkConnection.getInt(AFConstants.EXTRA_KEY_MAX_FOOTER_LEN));
                        SdkConfig.setFrameworkMaxMsgHeaderLength(bundleMakeFrameworkConnection.getInt(AFConstants.EXTRA_KEY_MAX_MSG_HEADER_LEN));
                        SdkConfig.setCompatibleFrameworkVersion(bundleMakeFrameworkConnection.getInt("framework_compatible_version"));
                    } catch (RemoteException e) {
                        SdkLog.e(BaseAdapter.TAG, "Unable to setup client Identity.", e);
                        BaseAdapter.sAdapter.setState(-1);
                        BaseAdapter.sAdapter.notifyDisconnection(e);
                    }
                }
                BaseAdapter.sAdapter.notifyAll();
                BaseAdapter.sAdapter.notifyConnection();
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            synchronized (BaseAdapter.sAdapter) {
                SdkLog.w(BaseAdapter.TAG, "Accessory service disconnected");
                BaseAdapter.sAdapter.setState(0);
                BaseAdapter.sAdapter.cleanup(false);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface d {
        void a();

        void b();

        void c();
    }

    private BaseAdapter(Context context, Handler handler) {
        a aVar = new a();
        aVar.a = this;
        VarHandle.storeStoreFence();
        this.mFtCConnection = aVar;
        b bVar = new b();
        bVar.a = this;
        VarHandle.storeStoreFence();
        this.mStConnection = bVar;
        this.mContext = context;
        this.mAppConnectionId = -1L;
        this.mState = 0;
        this.mConnection = new c();
        this.mDeathCallback = new DeathCallbackStub(context.getPackageName());
        this.mAgentCallbacks = new HashSet();
        this.mScIndicationCallback = new ServiceConnectionIndicationCallback(this, null);
        this.mBackgroundHandler = handler;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void cleanup(boolean z) {
        if (z) {
            try {
                tearFrameworkConnection();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (sAdapter.mState == 1) {
            this.mContext.unbindService(this.mConnection);
        }
        sAdapter.mAppConnectionId = -1L;
        setState(0);
        sAdapter.mServiceProxy = null;
        Iterator<d> it = sAdapter.mAgentCallbacks.iterator();
        while (it.hasNext()) {
            it.next().c();
        }
    }

    private synchronized void doBindFramework() {
        try {
            if (sAdapter.mServiceProxy == null) {
                setState(0);
                try {
                    SdkLog.i(TAG, "adapter context packageName - " + this.mContext.getPackageName());
                    Intent intent = new Intent("com.heytap.accessory.action.FRAMEWORK_MANAGER");
                    if (Initializer.useOAFApp()) {
                        intent.setPackage("com.heytap.accessory");
                    } else {
                        intent.setPackage(this.mContext.getPackageName());
                    }
                    intent.putExtra("accessory_framework_request_package", this.mContext.getPackageName());
                    for (int i = 1; needToRebind(i); i++) {
                        if (!this.mContext.bindService(intent, sAdapter.mConnection, 1)) {
                            SdkLog.e(TAG, "getDefaultAdapter: Binding to Accessory service failed!");
                            setState(-1);
                            throw new GeneralException(20001, "Is the Accessory Service Framework installed?!");
                        }
                        try {
                            SdkLog.i(TAG, "getDefaultAdapter: About start waiting");
                            sAdapter.wait(10000L);
                        } catch (InterruptedException e) {
                            setState(-1);
                            throw new GeneralException(20001, "Failed to Bind to Accessory Framework - Action interrupted!", e);
                        }
                    }
                    if (sAdapter.mServiceProxy == null) {
                        SdkLog.e(TAG, "Unable to bind to Accessory Service");
                        setState(-1);
                        throw new GeneralException(20001, "Unable to bind to Accessory Service!");
                    }
                    SdkLog.i(TAG, "Application is now connected to Accessory Framework!");
                } catch (SecurityException unused) {
                    SdkLog.e(TAG, "getDefaultAdapter: Permission denied! Binding to Accessory service failed!");
                    setState(-1);
                    if (!SdkConfig.checkAccessoryPermission(this.mContext)) {
                        throw new GeneralException(20003, "Permission denied to bind to Accessory Service! Please add permission and try again.");
                    }
                    throw new GeneralException(20004, "Permission validation failed to bind to  Accessory Service! Please re-install the application and try again.");
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static BaseAdapter getDefaultAdapter(Context context) {
        if (sAdapter == null) {
            synchronized (BaseAdapter.class) {
                try {
                    if (sAdapter == null) {
                        sAdapter = new BaseAdapter(context.getApplicationContext(), null);
                    }
                } finally {
                }
            }
        }
        return sAdapter;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleConnectionRequest(Context context, Intent intent, String str) {
        SdkLog.d(TAG, "handleConnectionRequest ");
        BaseJobAgent.requestAgent(context, str, new com.heytap.accessory.a(intent));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$bindToFramework$0() {
        try {
            doBindFramework();
        } catch (GeneralException e) {
            SdkLog.e(TAG, "bindToFramework failed!", e);
        }
    }

    private boolean needToRebind(int i) {
        return sAdapter.mAppConnectionId == -1 && getState() == 0 && i <= 5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void notifyConnection() {
        Iterator<d> it = sAdapter.mAgentCallbacks.iterator();
        while (it.hasNext()) {
            it.next().b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void notifyDisconnection(RemoteException remoteException) {
        try {
            if (remoteException instanceof TransactionTooLargeException) {
                SdkLog.w(TAG, "Remote call failed, binder transaction buffer low", remoteException);
                cleanup(true);
            } else {
                SdkLog.w(TAG, "Remote call failed", remoteException);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private synchronized void tearFrameworkConnection() {
        IFrameworkManager iFrameworkManager = this.mServiceProxy;
        if (iFrameworkManager == null) {
            SdkLog.i(TAG, "Binding to framework does not exists");
        } else {
            try {
                try {
                    iFrameworkManager.tearFrameworkConnection(this.mAppConnectionId);
                } catch (RemoteException e) {
                    SdkLog.w(TAG, "Failed to tear framework connection", e);
                }
            } finally {
                cleanup(false);
            }
        }
    }

    public Bundle acceptServiceConnection(String str, PeerAgent peerAgent, long j, IServiceConnectionCallback iServiceConnectionCallback, IServiceChannelCallback iServiceChannelCallback) {
        if (sAdapter.mServiceProxy == null) {
            bindToFramework();
        }
        try {
            Bundle bundleAcceptServiceConnection = this.mServiceProxy.acceptServiceConnection(this.mAppConnectionId, str, peerAgent, j, iServiceConnectionCallback, iServiceChannelCallback);
            if (bundleAcceptServiceConnection == null) {
                SdkLog.e(TAG, "acceptServiceConnection:Invalid response from Accessory Framework:null");
                throw new RuntimeException("acceptServiceConnection:Invalid response from Accessory Framework:");
            }
            if (bundleAcceptServiceConnection.containsKey(AFConstants.EXTRA_ERROR_CODE)) {
                throw new GeneralException(bundleAcceptServiceConnection.getInt(AFConstants.EXTRA_ERROR_CODE), "Failed to accept connection request!");
            }
            if (bundleAcceptServiceConnection.getString(AFConstants.EXTRA_CONNECTION_ID) != null) {
                return bundleAcceptServiceConnection;
            }
            SdkLog.e(TAG, "acceptServiceConnection:Invalid response from Accessory Framework- connectionId: null");
            throw new RuntimeException("acceptServiceConnection:Invalid response from Accessory Framework- connectionId:");
        } catch (RemoteException e) {
            SdkLog.w(TAG, "Failed to accept service connection", e);
            notifyDisconnection(e);
            throw new GeneralException(20001, "acceptServiceConnection:Remote call failed");
        }
    }

    public int authenticatePeeragent(String str, PeerAgent peerAgent, IPeerAgentAuthCallback iPeerAgentAuthCallback, long j) {
        if (sAdapter.mServiceProxy == null) {
            bindToFramework();
        }
        try {
            return this.mServiceProxy.authenticatePeerAgent(this.mAppConnectionId, str, peerAgent, iPeerAgentAuthCallback, j);
        } catch (RemoteException e) {
            SdkLog.w(TAG, "Failed to request peer authentication", e);
            this.notifyDisconnection(e);
            throw new GeneralException(20001, "authenticatePeeragent:Remote call failed");
        }
    }

    public void bindToFramework() {
        if (Looper.getMainLooper() != Looper.myLooper()) {
            try {
                doBindFramework();
                return;
            } catch (GeneralException e) {
                SdkLog.e(TAG, "bindToFramework failed!", e);
                return;
            }
        }
        String str = TAG;
        SdkLog.w(str, "It's in main thread,need to switch to sub thread!");
        Handler handler = this.mBackgroundHandler;
        if (handler == null) {
            SdkLog.d(str, "BackgroundHandler is null, so just return!");
            return;
        }
        BaseAdapter$$ExternalSyntheticLambda0 baseAdapter$$ExternalSyntheticLambda0 = new BaseAdapter$$ExternalSyntheticLambda0();
        baseAdapter$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        handler.post(baseAdapter$$ExternalSyntheticLambda0);
    }

    public synchronized int checkAuthentication() {
        if (sAdapter.mServiceProxy == null) {
            bindToFramework();
        }
        try {
            if (sAdapter.mServiceProxy == null) {
                return 1009;
            }
            return sAdapter.mServiceProxy.handleAuthentication(Config.getSdkVersionCode());
        } catch (RemoteException e) {
            SdkLog.w(TAG, "Service authenticate failed", e);
            notifyDisconnection(e);
            throw new GeneralException(20001, "authenticate:Remote call failed");
        }
    }

    public void cleanupAgent(String str) {
        if (sAdapter.mServiceProxy == null) {
            SdkLog.w(TAG, "Binding to framework does not exists");
            return;
        }
        try {
            this.mServiceProxy.cleanupAgent(this.mAppConnectionId, str);
        } catch (RemoteException e) {
            SdkLog.w(TAG, "Failed to cleanup agent details", e);
        }
    }

    public void cleanupChannel(String str, int i) {
        if (sAdapter.mServiceProxy == null) {
            SdkLog.w(TAG, "cleanupChannel failed, Binding to framework does not exists");
            return;
        }
        try {
            this.mServiceProxy.cleanupChannelCache(this.mAppConnectionId, str, i);
        } catch (RemoteException e) {
            SdkLog.w(TAG, "Failed to cleanupChannelCache", e);
            throw new GeneralException(20001, "authenticatePeeragent:Remote call failed");
        }
    }

    public int closeServiceConnection(String str) {
        if (sAdapter.mServiceProxy == null) {
            return BaseSocket.ERROR_CONNECTION_ALREADY_CLOSED;
        }
        try {
            return this.mServiceProxy.closeServiceConnection(this.mAppConnectionId, str);
        } catch (RemoteException e) {
            SdkLog.w(TAG, "Failed to close service connection", e);
            this.notifyDisconnection(e);
            throw new GeneralException(20001, "closeServiceConnection:Remote call failed");
        }
    }

    public int findPeerAgents(String str, IPeerAgentCallback iPeerAgentCallback) {
        if (sAdapter.mServiceProxy == null) {
            bindToFramework();
        }
        try {
            if (sAdapter.mServiceProxy != null) {
                return sAdapter.mServiceProxy.findPeerAgents(this.mAppConnectionId, -1L, str, iPeerAgentCallback);
            }
            throw new GeneralException(20001, "findPeerAgents:mServiceProxy is null");
        } catch (RemoteException e) {
            SdkLog.w(TAG, "Failed to initiate peer discovery", e);
            notifyDisconnection(e);
            throw new GeneralException(20001, "findPeerAgents:Remote call failed");
        }
    }

    public Bundle getAgentDetails(String str) throws GeneralException {
        if (sAdapter.mServiceProxy == null) {
            bindToFramework();
        }
        try {
            return this.mServiceProxy.getAgentDetails(this.mAppConnectionId, str);
        } catch (RemoteException e) {
            SdkLog.w(TAG, "Failed to get agent details", e);
            this.notifyDisconnection(e);
            throw new GeneralException(20001, "getAgentDetails: Remote call failed");
        }
    }

    public String getAgentId(String str, String str2) throws GeneralException {
        if (sAdapter.mServiceProxy == null) {
            bindToFramework();
        }
        try {
            if (sAdapter.mServiceProxy != null) {
                return sAdapter.mServiceProxy.getAgentId(this.mAppConnectionId, str, str2);
            }
            throw new GeneralException(20001, "getAgentId:mServiceProxy is null");
        } catch (RemoteException e) {
            SdkLog.w(TAG, "Failed to fetch agent ID", e);
            notifyDisconnection(e);
            throw new GeneralException(20001, "getAgentId:Remote call failed");
        }
    }

    public synchronized String getLocalAgentId(String str) {
        if (sAdapter.mServiceProxy == null) {
            bindToFramework();
        }
        try {
            Bundle localAgentId = sAdapter.mServiceProxy != null ? sAdapter.mServiceProxy.getLocalAgentId(this.mAppConnectionId, str) : null;
            if (localAgentId == null) {
                SdkLog.e(TAG, "getLocalAgentId failed", new RuntimeException("Get Local agent ID:Invalid response from accessory framework - null"));
            } else if (localAgentId.containsKey(AFConstants.EXTRA_ERROR_CODE)) {
                int i = localAgentId.getInt(AFConstants.EXTRA_ERROR_CODE);
                SdkLog.e(TAG, "getLocalAgentId failed", new GeneralException(i, "Failed to fetch localAgent ID, errorCode = " + i));
            } else {
                String string = localAgentId.getString(AFConstants.EXTRA_AGENT_ID);
                if (string != null) {
                    return string;
                }
                SdkLog.e(TAG, "getLocalAgentId failed", new RuntimeException("Get Local agent ID:Invalid response - localAgentID:null"));
            }
            return null;
        } catch (RemoteException e) {
            SdkLog.w(TAG, "Failed to fetch localAgent ID", e);
            notifyDisconnection(e);
            throw new GeneralException(20001, "getLocalAgentId:Remote call failed");
        }
    }

    public String getPackageName() {
        return this.mContext.getPackageName();
    }

    public synchronized int getState() {
        return this.mState;
    }

    public int getVersion() throws GeneralException {
        if (sAdapter.mServiceProxy == null) {
            bindToFramework();
        }
        try {
            if (sAdapter.mServiceProxy != null) {
                return sAdapter.mServiceProxy.getVersion();
            }
            throw new GeneralException(20001, "getVersion:mServiceProxy is null");
        } catch (RemoteException e) {
            SdkLog.w(TAG, "Failed to get version", e);
            notifyDisconnection(e);
            throw new GeneralException(20001, "getVersion:Remote call failed");
        }
    }

    public boolean isSocketConnected(String str) throws GeneralException {
        if (sAdapter.mServiceProxy == null) {
            bindToFramework();
        }
        try {
            return this.mServiceProxy.isSocketConnected(this.mAppConnectionId, str);
        } catch (RemoteException e) {
            SdkLog.w(TAG, "Failed to fetch socket connection status", e);
            this.notifyDisconnection(e);
            throw new GeneralException(20001, "isSocketConnected:Remote call failed");
        }
    }

    public synchronized void recycle(byte[] bArr) {
        if (sAdapter.mProxyReceiver != null) {
            Bundle bundle = new Bundle();
            bundle.putByteArray(AFConstants.EXTRA_READ_BYTES, bArr);
            sAdapter.mProxyReceiver.send(0, bundle);
        }
    }

    public synchronized void registerAgentCallback(d dVar) {
        this.mAgentCallbacks.add(dVar);
        SdkLog.d(TAG, "Agent callback added. Current size - " + this.mAgentCallbacks.size());
    }

    public void registerMexCallback(String str, IMsgExpCallback iMsgExpCallback) throws GeneralException {
        if (sAdapter.mServiceProxy == null) {
            bindToFramework();
        }
        try {
            if (sAdapter.mServiceProxy != null) {
                sAdapter.mServiceProxy.registerMexCallback(this.mAppConnectionId, str, iMsgExpCallback);
            }
        } catch (RemoteException e) {
            SdkLog.w(TAG, "Failed to register mex callback", e);
            notifyDisconnection(e);
            throw new GeneralException(20001, "registerMexCallback: Remote call failed");
        }
    }

    public synchronized void registerServices(byte[] bArr) {
        if (sAdapter.mServiceProxy == null) {
            bindToFramework();
        }
        try {
            if (sAdapter.mServiceProxy != null) {
                sAdapter.mServiceProxy.registerComponent(this.mAppConnectionId, bArr);
            }
            Iterator<d> it = this.mAgentCallbacks.iterator();
            while (it.hasNext()) {
                it.next().a();
            }
        } catch (RemoteException e) {
            SdkLog.w(TAG, "Service registration call failed", e);
            notifyDisconnection(e);
            throw new GeneralException(20001, "registerServices:Remote call failed");
        }
    }

    public void rejectServiceConnection(String str, PeerAgent peerAgent, long j) {
        if (sAdapter.mServiceProxy == null) {
            bindToFramework();
        }
        try {
            this.mServiceProxy.rejectServiceConnection(this.mAppConnectionId, str, peerAgent, j);
        } catch (RemoteException e) {
            SdkLog.w(TAG, "Failed to reject service connection", e);
            notifyDisconnection(e);
            throw new GeneralException(20001, "rejectServiceConnection:Remote call failed");
        }
    }

    public int requestServiceConnection(String str, PeerAgent peerAgent, IServiceConnectionCallback iServiceConnectionCallback, IServiceChannelCallback iServiceChannelCallback) {
        if (sAdapter.mServiceProxy == null) {
            bindToFramework();
        }
        try {
            return this.mServiceProxy.requestServiceConnection(this.mAppConnectionId, str, peerAgent, iServiceConnectionCallback, iServiceChannelCallback);
        } catch (RemoteException e) {
            SdkLog.w(TAG, "Failed to request service connection", e);
            this.notifyDisconnection(e);
            throw new GeneralException(20001, "requestServiceConnection:Remote call failed");
        }
    }

    public int send(com.heytap.accessory.c cVar) {
        if (sAdapter.mServiceProxy == null) {
            bindToFramework();
        }
        try {
            String str = cVar.b;
            int length = cVar.d.length;
            SdkConfig.getCompatibleFrameworkVersion();
            int compatibleFrameworkVersion = SdkConfig.getCompatibleFrameworkVersion();
            IFrameworkManager iFrameworkManager = this.mServiceProxy;
            return compatibleFrameworkVersion >= 1 ? iFrameworkManager.sendV2(cVar.a.getAccessoryId(), cVar.a.getAgentId(), this.mAppConnectionId, cVar.b, cVar.c, cVar.d, cVar.e, cVar.f, cVar.g, cVar.h, cVar.i) : iFrameworkManager.send(this.mAppConnectionId, cVar.b, cVar.c, cVar.d, cVar.e, cVar.f, cVar.g, cVar.h);
        } catch (RemoteException e) {
            SdkLog.w(TAG, "Failed send data for connection:" + cVar.b, e);
            notifyDisconnection(e);
            throw new GeneralException(20001, "send: Remote call failed");
        }
    }

    public int sendMessage(String str, PeerAgent peerAgent, boolean z, Buffer buffer, int i) throws GeneralException {
        String agentId = peerAgent.getAgentId();
        long accessoryId = peerAgent.getAccessoryId();
        byte[] buffer2 = buffer.getBuffer();
        int offset = buffer.getOffset();
        if (sAdapter.mServiceProxy == null) {
            bindToFramework();
        }
        if (sAdapter.mServiceProxy == null) {
            throw new GeneralException(20001, "proxy is null, bind oaf service failed. try agent. ");
        }
        try {
            return sAdapter.mServiceProxy.sendMessage(this.mAppConnectionId, str, agentId, accessoryId, buffer2, z, i, offset);
        } catch (RemoteException e) {
            SdkLog.w(TAG, "Failed to send messages " + e);
            this.notifyDisconnection(e);
            throw new GeneralException(20001, "sendMessage: Remote call failed");
        }
    }

    public void sendMessageDeliveryStatus(long j, String str, int i, int i2) throws GeneralException {
        if (sAdapter.mServiceProxy == null) {
            bindToFramework();
        }
        try {
            if (sAdapter.mServiceProxy != null) {
                sAdapter.mServiceProxy.sendMessageDeliveryStatusV2(this.mAppConnectionId, j, str, i, i2);
            }
        } catch (RemoteException e) {
            SdkLog.w(TAG, "Failed to send message delivery status", e);
            notifyDisconnection(e);
            throw new GeneralException(20001, "sendMessageDeliveryStatus: Remote call failed");
        }
    }

    public synchronized void setState(int i) {
        this.mState = i;
    }

    public synchronized void unbindTransferService() {
        try {
            if (this.mIsFtBounded) {
                this.mIsFtBounded = false;
                SdkLog.d(TAG, "unbindService mFtCConnection");
                this.mContext.unbindService(this.mFtCConnection);
            }
            if (this.mIsStBounded) {
                this.mIsStBounded = false;
                SdkLog.d(TAG, "unbindService mStConnection");
                this.mContext.unbindService(this.mStConnection);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void unregisterAgentCallback(d dVar) {
        this.mAgentCallbacks.remove(dVar);
        String str = TAG;
        SdkLog.d(str, "Agent callback removed. Current size - " + this.mAgentCallbacks.size());
        if (this.mAgentCallbacks.isEmpty()) {
            SdkLog.i(str, "All clients have unregistered.Disconnection from Accessory Framework.");
            cleanup(true);
        }
    }

    public void unregisterMexCallback(String str) throws GeneralException {
        if (sAdapter.mServiceProxy != null) {
            try {
                sAdapter.mServiceProxy.unregisterMexCallback(this.mAppConnectionId, str);
            } catch (RemoteException e) {
                SdkLog.w(TAG, "Failed to unregister mex callback", e);
                notifyDisconnection(e);
                throw new GeneralException(20001, "unregisterMexCallback: Remote call failed");
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class ServiceConnectionIndicationCallback extends IServiceConnectionIndicationCallback.Stub {
        private ServiceConnectionIndicationCallback() {
        }

        private void a(String str, PeerAgent peerAgent, long j, String str2, String str3, int i) {
            SdkLog.i(BaseAdapter.TAG, " onServiceConnectionRequested: agentImplClass=" + str3);
            Intent intent = new Intent("com.heytap.accessory.action.SERVICE_CONNECTION_REQUESTED");
            intent.putExtra("transactionId", j);
            intent.putExtra(AFConstants.EXTRA_AGENT_ID, str2);
            intent.putExtra("peerAgent", peerAgent);
            intent.putExtra(AFConstants.EXTRA_AGENT_IMPL_CLASS, str3);
            intent.setClassName(BaseAdapter.this.mContext, str3);
            if (i < 26) {
                SdkLog.d(BaseAdapter.TAG, "startService");
                BaseAdapter.this.mContext.startService(intent);
                return;
            }
            int uid = PackageUtils.getUid(BaseAdapter.this.mContext);
            if ("com.heytap.accessory".equals(str) || uid == 1000) {
                SdkLog.d(BaseAdapter.TAG, "startService directly in OAF APP or system app");
                BaseAdapter.this.mContext.startService(intent);
                return;
            }
            if (str3.equals(BaseAdapter.INTERNAL_FILE_CONSUMER)) {
                SdkLog.d(BaseAdapter.TAG, "bind file Service");
                intent.setType("file_" + System.currentTimeMillis());
                BaseAdapter.this.mContext.bindService(intent, BaseAdapter.this.mFtCConnection, 1);
                return;
            }
            if (!str3.equals(BaseAdapter.INTERNAL_STREAM_CONSUMER)) {
                SdkLog.d(BaseAdapter.TAG, "startForegroundService");
                BaseAdapter.this.mContext.startForegroundService(intent);
                return;
            }
            SdkLog.d(BaseAdapter.TAG, "bind stream Service");
            intent.setType("stream_" + System.currentTimeMillis());
            BaseAdapter.this.mContext.bindService(intent, BaseAdapter.this.mStConnection, 1);
        }

        @Override // com.heytap.accessory.api.IServiceConnectionIndicationCallback
        @TargetApi(26)
        public void onServiceConnectionRequested(Bundle bundle) throws PackageManager.NameNotFoundException, ClassNotFoundException {
            SdkLog.i(BaseAdapter.TAG, "onServiceConnectionRequested: " + bundle);
            byte[] byteArray = bundle.getByteArray("peerAgent");
            if (byteArray == null) {
                SdkLog.e(BaseAdapter.TAG, "onServiceConnectionRequested receive peerAgents is null!");
                return;
            }
            Parcel parcelObtain = Parcel.obtain();
            parcelObtain.unmarshall(byteArray, 0, byteArray.length);
            parcelObtain.setDataPosition(0);
            PeerAgent peerAgentCreateFromParcel = PeerAgent.CREATOR.createFromParcel(parcelObtain);
            parcelObtain.recycle();
            long j = bundle.getLong("transactionId", 0L);
            String string = bundle.getString(AFConstants.EXTRA_AGENT_ID);
            String string2 = bundle.getString(AFConstants.EXTRA_AGENT_IMPL_CLASS);
            if (string2 == null) {
                SdkLog.e(BaseAdapter.TAG, "Implementation class not available in intent. Ignoring request");
                return;
            }
            try {
                Class<?> cls = Class.forName(string2);
                if (!a(BaseAdapter.this.mContext, cls.getName())) {
                    SdkLog.w(BaseAdapter.TAG, "invalid implClass received");
                    return;
                }
                boolean zIsChildClass = ClassUtils.isChildClass(cls);
                PackageInfo packageInfo = BaseAdapter.this.mContext.getPackageManager().getPackageInfo(BaseAdapter.this.mContext.getPackageName(), 0);
                int i = packageInfo.applicationInfo.targetSdkVersion;
                String unused = BaseAdapter.TAG;
                if (cls.getSuperclass() != null) {
                    cls.getSuperclass().getClass();
                }
                boolean z = i >= 21;
                if (!zIsChildClass || !z) {
                    a(packageInfo.packageName, peerAgentCreateFromParcel, j, string, string2, i);
                    return;
                }
                SdkLog.d(BaseAdapter.TAG, "scheduleSCJob");
                Intent intent = new Intent();
                intent.setPackage(BaseAdapter.this.mContext.getPackageName());
                intent.putExtra("transactionId", j);
                intent.putExtra(AFConstants.EXTRA_AGENT_ID, string);
                intent.putExtra("peerAgent", peerAgentCreateFromParcel);
                intent.setFlags(32);
                BaseAdapter baseAdapter = BaseAdapter.this;
                baseAdapter.handleConnectionRequest(baseAdapter.mContext, intent, string2);
            } catch (PackageManager.NameNotFoundException e) {
                SdkLog.e(BaseAdapter.TAG, "Agent Impl name not found!" + e);
            } catch (ClassNotFoundException e2) {
                SdkLog.e(BaseAdapter.TAG, "Agent Impl class not found!" + e2);
            }
        }

        public /* synthetic */ ServiceConnectionIndicationCallback(BaseAdapter baseAdapter, a aVar) {
            this();
        }

        private synchronized boolean a(Context context, String str) {
            boolean z;
            try {
                ConfigUtil defaultInstance = ConfigUtil.getDefaultInstance(context);
                if (defaultInstance != null) {
                    ServiceProfile serviceProfileFetchServicesDescription = defaultInstance.fetchServicesDescription(str);
                    if (serviceProfileFetchServicesDescription != null) {
                        z = str.equalsIgnoreCase(serviceProfileFetchServicesDescription.getServiceImpl());
                    } else {
                        SdkLog.e(BaseAdapter.TAG, "fetch service profile description failed !!");
                    }
                } else {
                    SdkLog.e(BaseAdapter.TAG, "config  util default instance  creation failed !!");
                }
            } finally {
            }
            return z;
        }
    }

    public static synchronized BaseAdapter getDefaultAdapter(Context context, Handler handler) {
        try {
            Context applicationContext = context.getApplicationContext();
            if (sAdapter == null) {
                sAdapter = new BaseAdapter(applicationContext, handler);
            }
        } catch (Throwable th) {
            throw th;
        }
        return sAdapter;
    }

    public synchronized boolean checkAuthentication(String str) {
        if (sAdapter.mServiceProxy == null) {
            bindToFramework();
        }
        try {
            if (sAdapter.mServiceProxy == null) {
                return false;
            }
            return sAdapter.mServiceProxy.handleAuthenticationWithPermission(Config.getSdkVersionCode(), str);
        } catch (RemoteException e) {
            SdkLog.w(TAG, "Service authenticate failed", e);
            notifyDisconnection(e);
            throw new GeneralException(20001, "authenticate:Remote call failed");
        }
    }
}
