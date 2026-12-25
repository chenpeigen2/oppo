package com.heytap.accessory;

import android.app.Service;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.media3.session.MediaControllerImplLegacy$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.recordissue.IssueRecordingState;
import com.heytap.accessory.BaseAdapter;
import com.heytap.accessory.BaseSocket;
import com.heytap.accessory.api.IPeerAgentAuthCallback;
import com.heytap.accessory.api.IPeerAgentCallback;
import com.heytap.accessory.bean.AuthenticationToken;
import com.heytap.accessory.bean.GeneralException;
import com.heytap.accessory.bean.PeerAgent;
import com.heytap.accessory.bean.SdkUnsupportedException;
import com.heytap.accessory.bean.ServiceProfile;
import com.heytap.accessory.constant.AFConstants;
import com.heytap.accessory.logging.SdkLog;
import com.heytap.accessory.utils.ConfigUtil;
import com.oplus.ocs.icdf.utils.a$$ExternalSyntheticBUOutline0;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class BaseAgent extends Service {
    public static final int AUTHENTICATION_FAILURE_PEER_AGENT_NOT_SUPPORTED = 10015;
    public static final int AUTHENTICATION_FAILURE_TOKEN_NOT_GENERATED = 10014;
    public static final int AUTHENTICATION_SUCCESS = 0;
    public static final int CONNECTION_ALREADY_EXIST = 10005;
    public static final int CONNECTION_DUPLICATE_REQUEST = 10009;
    public static final int CONNECTION_FAILURE_ACC_DORMANT = 10018;
    public static final int CONNECTION_FAILURE_CHANNELID_MISMATCH = 10011;
    public static final int CONNECTION_FAILURE_DEVICE_UNREACHABLE = 10004;
    public static final int CONNECTION_FAILURE_INVALID_PEERAGENT = 10008;
    public static final int CONNECTION_FAILURE_LOCAL_AGENT_NOT_FOUND = 10017;
    public static final int CONNECTION_FAILURE_NETWORK = 10012;
    public static final int CONNECTION_FAILURE_PEERAGENT_NO_RESPONSE = 10006;
    public static final int CONNECTION_FAILURE_PEERAGENT_REJECTED = 10007;
    public static final int CONNECTION_FAILURE_SERVICE_LIMIT_REACHED = 10010;
    public static final int CONNECTION_SUCCESS = 0;
    private static final int DEFAULT_GET_AGENT_ID_RETRY_COUNT = 2;
    public static final int ERROR_CONNECTION_INVALID_PARAM = 10013;
    public static final int ERROR_FATAL = 20001;
    public static final int ERROR_PERMISSION_DENIED = 20003;
    public static final int ERROR_PERMISSION_FAILED = 20004;
    public static final int ERROR_SDK_NOT_INITIALIZED = 20002;
    public static final int FIND_PEER_DEVICE_NOT_CONNECTED = 10001;
    public static final int FIND_PEER_DUPLICATE_REQUEST = 10003;
    public static final int FIND_PEER_SERVICE_NOT_FOUND = 10002;
    public static final int FIND_PEER_TIMEOUT = 10010;
    public static final int ON_PEER_INSTALLED = 0;
    public static final int ON_PEER_UNINSTALLED = 1;
    public static final int PEER_AGENT_AVAILABLE = 1;
    public static final int PEER_AGENT_FOUND = 0;
    public static final int PEER_AGENT_UNAVAILABLE = 2;
    public static final int SERVICE_RECORD_NOT_FOUND = 10016;
    private static final String TAG = "BaseAgent";
    BaseAdapter mAdapter;
    private b mAgentCallback;
    private String mAgentId;
    c mBackgroundWorker;
    private d mConnectionCallback;
    private BaseMessage mMessage;
    private String mName;
    private PeerAgentCallback mPeerAgentCallback;
    private AuthenticationCallback mPeerAuthCallback;
    private Set<PeerAgent> mPendingRequests;
    private Class<? extends BaseSocket> mSocketImpl;
    private List<BaseSocket> mSuccessfulConnections;
    private ServiceProfile mServiceProfile = null;
    private int mGetAgentIdRetryCount = 0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class AuthenticationCallback extends IPeerAgentAuthCallback.Stub {
        private AuthenticationCallback() {
        }

        @Override // com.heytap.accessory.api.IPeerAgentAuthCallback
        public void onPeerAgentAuthenticated(Bundle bundle) {
            String unused = BaseAgent.TAG;
            c cVar = BaseAgent.this.mBackgroundWorker;
            if (cVar == null) {
                SdkLog.w(BaseAgent.TAG, "onPeerAgentAuthenticated: mBackgroundWorker is null!");
                return;
            }
            Message messageObtainMessage = cVar.obtainMessage(10);
            messageObtainMessage.setData(bundle);
            BaseAgent.this.mBackgroundWorker.sendMessage(messageObtainMessage);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class PeerAgentCallback extends IPeerAgentCallback.Stub {
        private PeerAgentCallback() {
        }

        @Override // com.heytap.accessory.api.IPeerAgentCallback
        public void onPeerAgentUpdated(Bundle bundle) {
            String unused = BaseAgent.TAG;
            bundle.setClassLoader(PeerAgent.class.getClassLoader());
            if (!bundle.containsKey(AFConstants.EXTRA_PEER_AGENTS)) {
                SdkLog.e(BaseAgent.TAG, "No peer agents in PeerAgent update callback!");
                return;
            }
            ArrayList parcelableArrayList = bundle.getParcelableArrayList(AFConstants.EXTRA_PEER_AGENTS);
            int i = bundle.getInt(AFConstants.EXTRA_PEER_AGENT_STATUS);
            if (parcelableArrayList == null) {
                SdkLog.e(BaseAgent.TAG, "Peer Update - invalid peer agent list from Accessory Framework");
                return;
            }
            if (i != 0 && i != 1) {
                SdkLog.e(BaseAgent.TAG, "Peer Update - invalid peer status from Accessory Framework:" + i);
                return;
            }
            SdkLog.i(BaseAgent.TAG, parcelableArrayList.size() + " Peer agent(s) updated for:" + getClass().getName());
            int size = parcelableArrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = parcelableArrayList.get(i2);
                i2++;
                PeerAgent peerAgent = (PeerAgent) obj;
                SdkLog.i(BaseAgent.TAG, "Peer ID:" + peerAgent.getAgentId() + "Container Id:" + peerAgent.getAppName() + " Accessory" + peerAgent.getAccessory().getPeerId());
            }
            c cVar = BaseAgent.this.mBackgroundWorker;
            if (cVar == null) {
                SdkLog.w(BaseAgent.TAG, "onPeerAgentUpdated: mBackgroundWorker is null!");
                return;
            }
            Message messageObtainMessage = cVar.obtainMessage();
            messageObtainMessage.what = 4;
            if (i == 0) {
                messageObtainMessage.arg1 = 1;
            } else {
                messageObtainMessage.arg1 = 2;
            }
            messageObtainMessage.obj = parcelableArrayList.toArray(new PeerAgent[0]);
            BaseAgent.this.mBackgroundWorker.sendMessage(messageObtainMessage);
        }

        @Override // com.heytap.accessory.api.IPeerAgentCallback
        public void onPeerAgentsFound(Bundle bundle) {
            String unused = BaseAgent.TAG;
            bundle.setClassLoader(PeerAgent.class.getClassLoader());
            if (bundle.containsKey(AFConstants.EXTRA_ERROR_CODE)) {
                int i = bundle.getInt(AFConstants.EXTRA_ERROR_CODE);
                String str = BaseAgent.TAG;
                StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(i, "Peer Not Found(", ") for: ");
                sbM.append(getClass().getName());
                SdkLog.e(str, sbM.toString());
                c cVar = BaseAgent.this.mBackgroundWorker;
                if (cVar == null) {
                    SdkLog.w(BaseAgent.TAG, "onPeersAgentsFound: mBackgroundWorker is null!");
                    return;
                }
                Message messageObtainMessage = cVar.obtainMessage();
                messageObtainMessage.what = 3;
                messageObtainMessage.arg1 = i;
                BaseAgent.this.mBackgroundWorker.sendMessage(messageObtainMessage);
                return;
            }
            ArrayList parcelableArrayList = bundle.getParcelableArrayList(AFConstants.EXTRA_PEER_AGENTS);
            if (parcelableArrayList == null) {
                SdkLog.e(BaseAgent.TAG, "Find Peer - invalid response from Accessory Framework");
                return;
            }
            SdkLog.i(BaseAgent.TAG, parcelableArrayList.size() + " Peer agent(s) found for:" + getClass().getName());
            String str2 = BaseAgent.TAG;
            StringBuilder sb = new StringBuilder("Peer agent(s) ");
            sb.append(parcelableArrayList);
            SdkLog.i(str2, sb.toString());
            c cVar2 = BaseAgent.this.mBackgroundWorker;
            if (cVar2 == null) {
                SdkLog.w(BaseAgent.TAG, "onPeerAgentsFound: mBackgroundWorker is null!");
                return;
            }
            Message messageObtainMessage2 = cVar2.obtainMessage();
            messageObtainMessage2.what = 3;
            messageObtainMessage2.arg1 = 0;
            messageObtainMessage2.obj = parcelableArrayList.toArray(new PeerAgent[parcelableArrayList.size()]);
            BaseAgent.this.mBackgroundWorker.sendMessage(messageObtainMessage2);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class b implements BaseAdapter.d {
        public final BaseAgent a;

        public b(BaseAgent baseAgent) {
            this.a = baseAgent;
        }

        @Override // com.heytap.accessory.BaseAdapter.d
        public final void a() {
            c cVar = this.a.mBackgroundWorker;
            if (cVar != null) {
                cVar.sendEmptyMessage(14);
            } else {
                SdkLog.w(BaseAgent.TAG, "onAgentRegistered: mBackgroundWorker is null!");
            }
        }

        @Override // com.heytap.accessory.BaseAdapter.d
        public final void b() {
            try {
                this.a.registerMexAgent();
            } catch (GeneralException e) {
                SdkLog.e(BaseAgent.TAG, "onFrameworkConnected() - Failed to register agent with message! " + e.getMessage());
            }
        }

        @Override // com.heytap.accessory.BaseAdapter.d
        public final void c() {
            BaseAgent baseAgent = this.a;
            c cVar = baseAgent.mBackgroundWorker;
            if (cVar == null) {
                SdkLog.w(BaseAgent.TAG, "onFrameworkDisconnected: mBackgroundWorker is null!");
                return;
            }
            Message messageObtainMessage = cVar.obtainMessage(11);
            messageObtainMessage.arg1 = 20001;
            baseAgent.mBackgroundWorker.sendMessage(messageObtainMessage);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class c extends Handler {
        public BaseAgent a;

        @Override // android.os.Handler
        public final void handleMessage(Message message) throws ExecutionException, InterruptedException {
            switch (message.what) {
                case 0:
                    try {
                        this.a.bindToFramework();
                        break;
                    } catch (GeneralException e) {
                        SdkLog.e(BaseAgent.TAG, "Binding to Accessory Framework failed", e);
                        this.a.handleError(e.getErrorCode(), null);
                        return;
                    }
                case 1:
                    this.a.registerService();
                    break;
                case 2:
                    this.a.requestPeerAgents();
                    break;
                case 3:
                    int i = message.arg1;
                    BaseAgent baseAgent = this.a;
                    if (i != 0) {
                        baseAgent.onFindPeerAgentsResponse(null, i);
                        this.a.handleFindPeerErrorCode(message.arg1);
                        break;
                    } else if (!(baseAgent instanceof NativeAgent)) {
                        baseAgent.onFindPeerAgentsResponse((PeerAgent[]) message.obj, 0);
                        this.a.handleFindPeerErrorCode(0);
                        break;
                    } else {
                        Arrays.asList((PeerAgent[]) message.obj);
                        break;
                    }
                case 4:
                    this.a.onPeerAgentsUpdated((PeerAgent[]) message.obj, message.arg1);
                    this.a.handlePeerAgentUpdateErrorCode(message.arg1);
                    break;
                case 5:
                    this.a.notifyConnectionRequest((Intent) message.obj);
                    break;
                case 6:
                    this.a.requestConnection((PeerAgent) message.obj);
                    break;
                case 7:
                    this.a.acceptServiceConnectionInternal((PeerAgent) message.obj);
                    break;
                case 8:
                    this.a.rejectServiceConnectionInternal((PeerAgent) message.obj);
                    break;
                case 9:
                    this.a.requestPeerAuthInternal((PeerAgent) message.obj);
                    break;
                case 10:
                    this.a.handleAuthResponse(message.getData());
                    break;
                case 11:
                    Object obj = message.obj;
                    this.a.handleError(message.arg1, obj instanceof PeerAgent ? (PeerAgent) obj : null);
                    break;
                case 12:
                    Object obj2 = message.obj;
                    this.a.onServiceConnectionResponse(obj2 instanceof PeerAgent ? (PeerAgent) obj2 : null, null, message.arg1);
                    this.a.handleServiceConnectionErrorCode(message.arg1);
                    break;
                case 13:
                    this.a.cleanup();
                    break;
                case 14:
                    try {
                        this.a.loadAgentId();
                        break;
                    } catch (GeneralException e2) {
                        SdkLog.e(BaseAgent.TAG, "Retrieving agent id failed", e2);
                        this.a.handleError(e2.getErrorCode(), null);
                        return;
                    }
                case 15:
                    this.a.handleAccessoryStatusChanged((Intent) message.obj);
                    break;
                default:
                    SdkLog.w(BaseAgent.TAG, "Invalid msg received: " + message.what);
                    break;
            }
        }
    }

    public BaseAgent(String str, Class<? extends BaseSocket> cls) throws NoSuchMethodException, SecurityException {
        validateSocketImplementation(cls);
        this.mName = str;
        this.mSocketImpl = cls;
        SdkLog.d(TAG, "Thread Name:" + this.mName + "BaseSocket Imple class:" + cls.getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void acceptServiceConnectionInternal(PeerAgent peerAgent) throws ExecutionException, InterruptedException {
        String localAgentId = getLocalAgentId();
        if (localAgentId == null) {
            handleError(20001, peerAgent);
        } else {
            instantiateSocket().acceptServiceConnection(localAgentId, peerAgent, this.mAdapter, this.mConnectionCallback);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bindToFramework() throws ExecutionException, InterruptedException {
        this.mAdapter.registerAgentCallback(this.mAgentCallback);
        this.mAdapter.bindToFramework();
        loadAgentId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cleanup() throws ExecutionException, InterruptedException {
        SdkLog.w(TAG, "Performing agent cleanup");
        cleanupConnections(false);
        String localAgentId = getLocalAgentId();
        if (localAgentId != null) {
            this.mAdapter.cleanupAgent(localAgentId);
        }
        this.mAdapter.unregisterAgentCallback(this.mAgentCallback);
        BaseMessage baseMessage = this.mMessage;
        if (baseMessage != null) {
            baseMessage.unregisterAgent();
        }
        c cVar = this.mBackgroundWorker;
        if (cVar != null) {
            cVar.getLooper().quit();
            cVar.a = null;
            this.mBackgroundWorker = null;
        }
    }

    private void cleanupConnections(boolean z) {
        synchronized (this.mSuccessfulConnections) {
            try {
                for (BaseSocket baseSocket : this.mSuccessfulConnections) {
                    if (z) {
                        baseSocket.forceClose();
                    } else {
                        baseSocket.close();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.mSuccessfulConnections.clear();
        Initializer.clearSdkConfig();
    }

    private synchronized void fetchServiceProfile() {
        try {
            ConfigUtil defaultInstance = ConfigUtil.getDefaultInstance(getApplicationContext());
            if (defaultInstance != null) {
                ServiceProfile serviceProfileFetchServicesDescription = defaultInstance.fetchServicesDescription(getClass().getName());
                this.mServiceProfile = serviceProfileFetchServicesDescription;
                if (serviceProfileFetchServicesDescription == null) {
                    SdkLog.e(TAG, "fetch service profile description failed !!");
                }
            } else {
                SdkLog.e(TAG, "config  util defualt instance  creation failed !!");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void handleAccessoryStatusChanged(Intent intent) {
        intent.getIntExtra("accessoryStatus", 0);
    }

    private void handleAuthErrorCode(int i) {
        if (i == 0) {
            SdkLog.i(TAG, "onAuthenticationResponse() -> AUTHENTICATION_SUCCESS");
            return;
        }
        if (i == 10014) {
            SdkLog.i(TAG, "onAuthenticationResponse() -> AUTHENTICATION_FAILURE_TOKEN_NOT_GENERATED");
        } else if (i != 10015) {
            BaseAgent$$ExternalSyntheticOutline0.m(i, "onAuthenticationResponse() errorCode: ", TAG);
        } else {
            SdkLog.i(TAG, "onAuthenticationResponse() -> AUTHENTICATION_FAILURE_PEER_AGENT_NOT_SUPPORTED");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleAuthResponse(Bundle bundle) {
        int i;
        bundle.setClassLoader(PeerAgent.class.getClassLoader());
        byte[] byteArray = bundle.getByteArray(AFConstants.EXTRA_PEER_AUTH_KEY);
        int i2 = bundle.getInt(AFConstants.EXTRA_CERTIFICATE_TYPE);
        PeerAgent peerAgent = (PeerAgent) bundle.getParcelable("peerAgent");
        long j = bundle.getLong("transactionId");
        if (peerAgent == null) {
            SdkLog.e(TAG, "Invalid response from framework! No peer agent in auth response.Ignoring response");
            return;
        }
        peerAgent.setTransactionId(j);
        if (byteArray == null) {
            SdkLog.e(TAG, "Authentication failed error:10014 Peer Id:" + peerAgent.getAgentId());
            i = 10014;
        } else {
            SdkLog.i(TAG, "Authentication success status: 0 for peer: " + peerAgent.getAgentId());
            i = 0;
        }
        onAuthenticationResponse(peerAgent, new AuthenticationToken(i2, byteArray), i);
        handleAuthErrorCode(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleFindPeerErrorCode(int i) {
        if (i == 0) {
            SdkLog.i(TAG, "onFindPeerAgentsResponse() -> PEER_AGENT_FOUND");
            return;
        }
        switch (i) {
            case 10001:
                SdkLog.i(TAG, "onFindPeerAgentsResponse() -> FIND_PEER_DEVICE_NOT_CONNECTED");
                break;
            case 10002:
                SdkLog.i(TAG, "onFindPeerAgentsResponse() -> FIND_PEER_SERVICE_NOT_FOUND");
                break;
            case 10003:
                SdkLog.i(TAG, "onFindPeerAgentsResponse() -> FIND_PEER_DUPLICATE_REQUEST");
                break;
            default:
                BaseAgent$$ExternalSyntheticOutline0.m(i, "onFindPeerAgentsResponse() errorCode: ", TAG);
                break;
        }
    }

    private void handleInvalidPeerAction(PeerAgent peerAgent) {
        synchronized (this.mPendingRequests) {
            try {
                Iterator<PeerAgent> it = this.mPendingRequests.iterator();
                while (it.hasNext()) {
                    rejectServiceConnectionInternal(it.next());
                }
                c cVar = this.mBackgroundWorker;
                if (cVar != null) {
                    Message messageObtainMessage = cVar.obtainMessage(11);
                    messageObtainMessage.arg1 = 10008;
                    messageObtainMessage.obj = peerAgent;
                    this.mBackgroundWorker.sendMessage(messageObtainMessage);
                } else {
                    SdkLog.w(TAG, "handle Invalid PeerAction: mBackgroundWorker is null!");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void handleOnErrorCode(int i) {
        if (i == 10013) {
            SdkLog.i(TAG, "onError() -> ERROR_CONNECTION_INVALID_PARAM");
            return;
        }
        switch (i) {
            case 20001:
                SdkLog.i(TAG, "onError() -> ERROR_FATAL");
                break;
            case 20002:
                SdkLog.i(TAG, "onError() -> ERROR_SDK_NOT_INITIALIZED");
                break;
            case 20003:
                SdkLog.i(TAG, "onError() -> ERROR_PERMISSION_DENIED");
                break;
            case ERROR_PERMISSION_FAILED /* 20004 */:
                SdkLog.i(TAG, "onError() -> ERROR_PERMISSION_FAILED");
                break;
            default:
                BaseAgent$$ExternalSyntheticOutline0.m(i, "onError() errorCode: ", TAG);
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handlePeerAgentUpdateErrorCode(int i) {
        if (i == 1) {
            SdkLog.i(TAG, "onPeerAgentUpdated() -> PEER_AGENT_AVAILABLE");
        } else if (i != 2) {
            BaseAgent$$ExternalSyntheticOutline0.m(i, "onPeerAgentUpdated() errorCode: ", TAG);
        } else {
            SdkLog.i(TAG, "onPeerAgentUpdated() -> PEER_AGENT_UNAVAILABLE");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleServiceConnectionErrorCode(int i) {
        if (i == 0) {
            SdkLog.i(TAG, "onServiceConnectionResponse() -> CONNECTION_SUCCESS");
            return;
        }
        if (i == 10012) {
            SdkLog.i(TAG, "onServiceConnectionResponse() -> CONNECTION_FAILURE_NETWORK");
            return;
        }
        if (i == 10018) {
            SdkLog.i(TAG, "onServiceConnectionResponse() -> CONNECTION_FAILURE_ACC_DORMANT");
            return;
        }
        switch (i) {
            case 10004:
                SdkLog.i(TAG, "onServiceConnectionResponse() -> CONNECTION_FAILURE_DEVICE_UNREACHABLE");
                break;
            case 10005:
                SdkLog.i(TAG, "onServiceConnectionResponse() -> CONNECTION_ALREADY_EXIST");
                break;
            case 10006:
                SdkLog.i(TAG, "onServiceConnectionResponse() -> CONNECTION_FAILURE_PEERAGENT_NO_RESPONSE");
                break;
            case 10007:
                SdkLog.i(TAG, "onServiceConnectionResponse() -> CONNECTION_FAILURE_PEERAGENT_REJECTED");
                break;
            case 10008:
                SdkLog.i(TAG, "onServiceConnectionResponse() -> CONNECTION_FAILURE_INVALID_PEER_AGENT");
                break;
            case 10009:
                SdkLog.i(TAG, "onServiceConnectionResponse() -> CONNECTION_DUPLICATE_REQUEST");
                break;
            case 10010:
                SdkLog.i(TAG, "onServiceConnectionResponse() -> CONNECTION_FAILURE_SERVICE_LIMIT_REACHED");
                break;
            default:
                BaseAgent$$ExternalSyntheticOutline0.m(i, "onServiceConnectionResponse() errorCode: ", TAG);
                break;
        }
    }

    private BaseSocket instantiateSocket() throws NoSuchMethodException, SecurityException {
        validateSocketImplementation(this.mSocketImpl);
        try {
            SdkLog.d(TAG, "Instantiating BaseSocket: ".concat(this.mSocketImpl.getName()));
            if (Modifier.toString(this.mSocketImpl.getModifiers()).contains("static") || this.mSocketImpl.getEnclosingClass() == null || !BaseAgent.class.isAssignableFrom(this.mSocketImpl.getEnclosingClass())) {
                Class[] clsArr = new Class[0];
                Constructor<? extends BaseSocket> declaredConstructor = this.mSocketImpl.getDeclaredConstructor(null);
                declaredConstructor.setAccessible(true);
                return declaredConstructor.newInstance(null);
            }
            Class<? extends BaseSocket> cls = this.mSocketImpl;
            Constructor<? extends BaseSocket> declaredConstructor2 = cls.getDeclaredConstructor(cls.getEnclosingClass());
            declaredConstructor2.setAccessible(true);
            return declaredConstructor2.newInstance(this);
        } catch (IllegalAccessException | IllegalArgumentException | InstantiationException | NoSuchMethodException | InvocationTargetException e) {
            SdkLog.e(TAG, "Invalid implementation of BaseSocket. Provider a public default constructor." + e.getClass().getSimpleName() + " " + e.getMessage());
            a$$ExternalSyntheticBUOutline0.m("Invalid implementation of BaseSocket. Provider a public default constructor.");
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadAgentId() throws ExecutionException, InterruptedException {
        String localAgentId = getLocalAgentId();
        if (localAgentId == null) {
            handleError(20001, null);
            return;
        }
        SharedPreferences.Editor editorEdit = createDeviceProtectedStorageContext().getSharedPreferences("AccessoryPreferences", 0).edit();
        editorEdit.putString(localAgentId, getClass().getName());
        editorEdit.putString(getClass().getName(), localAgentId);
        SdkLog.d(TAG, "save AgentId className:" + getClass().getName() + ",agentId: " + localAgentId);
        editorEdit.apply();
        this.mAgentId = localAgentId;
        registerMexAgent();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyConnectionRequest(Intent intent) {
        if (intent == null) {
            SdkLog.e(TAG, "Invalid service connection indication.Intent:null.Ignoring reqeuset");
            return;
        }
        long longExtra = intent.getLongExtra("transactionId", 0L);
        PeerAgent peerAgent = (PeerAgent) intent.getParcelableExtra("peerAgent");
        String stringExtra = intent.getStringExtra(AFConstants.EXTRA_AGENT_ID);
        if (peerAgent == null) {
            SdkLog.e(TAG, "Invalid initiator peer agent: null. Ignoring connection request");
            return;
        }
        if (stringExtra == null) {
            SdkLog.e(TAG, "Invalid local agentId,Ignoring connection request");
            return;
        }
        peerAgent.setTransactionId(longExtra);
        SdkLog.i(TAG, "Connection initiated by peer: " + peerAgent.getAgentId() + " on Accessory: " + peerAgent.getAccessory().getPeerId() + " Transaction: " + longExtra);
        this.mPendingRequests.add(peerAgent);
        onServiceConnectionRequested(peerAgent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void registerMexAgent() {
        String str;
        BaseMessage baseMessage = this.mMessage;
        if (baseMessage == null || (str = this.mAgentId) == null) {
            return;
        }
        baseMessage.registerAgent(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void registerService() throws ExecutionException, InterruptedException {
        com.heytap.accessory.b bVar = new com.heytap.accessory.b(getApplicationContext());
        Future futureB = bVar.b();
        bVar.c();
        try {
            ((FutureTask) futureB).get();
        } catch (InterruptedException unused) {
            SdkLog.e(TAG, "Regisration failed! : InterruptedException");
        } catch (ExecutionException unused2) {
            SdkLog.e(TAG, "Registration failed! : ExecutionException");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void rejectServiceConnectionInternal(PeerAgent peerAgent) throws ExecutionException, InterruptedException {
        String localAgentId = getLocalAgentId();
        if (localAgentId == null) {
            handleError(20001, peerAgent);
            return;
        }
        try {
            this.mAdapter.rejectServiceConnection(localAgentId, peerAgent, peerAgent.getTransactionId());
        } catch (GeneralException e) {
            SdkLog.e(TAG, "Failed to reject Service connection!", e);
            handleError(e.getErrorCode(), peerAgent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void requestConnection(PeerAgent peerAgent) throws ExecutionException, InterruptedException {
        String localAgentId = getLocalAgentId();
        if (localAgentId != null) {
            instantiateSocket().initiateServiceConnection(localAgentId, peerAgent, this.mAdapter, this.mConnectionCallback);
        } else {
            SdkLog.e(TAG, "Failed to retrieve service description.Ignoring service connection request");
            handleError(20001, peerAgent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void requestPeerAgents() throws ExecutionException, InterruptedException {
        String localAgentId = getLocalAgentId();
        if (localAgentId == null) {
            SdkLog.w(TAG, "getLocalAgentId failed!");
            onFindPeerAgentsResponse(null, 10004);
            return;
        }
        try {
            int iFindPeerAgents = this.mAdapter.findPeerAgents(localAgentId, this.mPeerAgentCallback);
            if (iFindPeerAgents == 0) {
                SdkLog.d(TAG, "Find peer request successfully enqueued.");
                return;
            }
            SdkLog.w(TAG, "Find peer request failed:" + iFindPeerAgents + " for service " + getClass().getName());
            onFindPeerAgentsResponse(null, iFindPeerAgents);
            handleFindPeerErrorCode(iFindPeerAgents);
        } catch (GeneralException e) {
            SdkLog.e(TAG, "Find Peer request failed!");
            handleError(e.getErrorCode(), null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void requestPeerAuthInternal(PeerAgent peerAgent) throws ExecutionException, InterruptedException {
        PeerAgent peerAgent2;
        String localAgentId = getLocalAgentId();
        if (localAgentId == null) {
            handleError(20001, peerAgent);
            return;
        }
        try {
            peerAgent2 = peerAgent;
            try {
                int iAuthenticatePeeragent = this.mAdapter.authenticatePeeragent(localAgentId, peerAgent2, this.mPeerAuthCallback, peerAgent.getTransactionId());
                if (iAuthenticatePeeragent == 0) {
                    SdkLog.i(TAG, "Auth. request for peer: " + peerAgent2.getAgentId() + " done successfully");
                    return;
                }
                SdkLog.e(TAG, "Auth. request for peer: " + peerAgent2.getAgentId() + " failed as reason: " + iAuthenticatePeeragent);
                onAuthenticationResponse(peerAgent2, null, iAuthenticatePeeragent);
                handleAuthErrorCode(iAuthenticatePeeragent);
            } catch (GeneralException e) {
                e = e;
                GeneralException generalException = e;
                SdkLog.e(TAG, "Failed to request peer authentication!", generalException);
                handleError(generalException.getErrorCode(), peerAgent2);
            }
        } catch (GeneralException e2) {
            e = e2;
            peerAgent2 = peerAgent;
        }
    }

    private void validateSocketImplementation(Class<? extends BaseSocket> cls) throws NoSuchMethodException, SecurityException {
        try {
            if (!Modifier.toString(cls.getModifiers()).contains("static") && cls.getEnclosingClass() != null) {
                cls.getDeclaredConstructor(cls.getEnclosingClass());
            } else {
                Class[] clsArr = new Class[0];
                cls.getDeclaredConstructor(null);
            }
        } catch (NoSuchMethodException e) {
            SdkLog.e(TAG, "exception: " + e.getMessage(), e);
            a$$ExternalSyntheticBUOutline0.m("Invalid implemetation of BaseSocket. Provider a public default constructor in the implementation class.");
        }
    }

    public void acceptServiceConnectionRequest(PeerAgent peerAgent) {
        try {
            Initializer.initBufferPool(getApplicationContext());
            if (!this.mPendingRequests.remove(peerAgent)) {
                SdkLog.w(TAG, "Accepting service connection with invalid peer agent:" + peerAgent.toString());
                handleInvalidPeerAction(peerAgent);
                return;
            }
            String str = TAG;
            SdkLog.i(str, "Trying to Accept service connection request from peer:" + peerAgent.getAgentId() + " Transaction:" + peerAgent.getTransactionId());
            c cVar = this.mBackgroundWorker;
            if (cVar == null) {
                SdkLog.w(str, "acceptServiceConnection: mBackgroundWorker is null!");
                return;
            }
            Message messageObtainMessage = cVar.obtainMessage(7);
            messageObtainMessage.obj = peerAgent;
            this.mBackgroundWorker.sendMessage(messageObtainMessage);
        } catch (SdkUnsupportedException e) {
            SdkLog.e(TAG, "exception: " + e.getMessage());
            handleError(20002, peerAgent);
        }
    }

    public void authenticatePeerAgent(PeerAgent peerAgent) {
        try {
            Initializer.initBufferPool(getApplicationContext());
            String str = TAG;
            SdkLog.i(str, "Authentication requested for peer:" + peerAgent.getAgentId());
            c cVar = this.mBackgroundWorker;
            if (cVar == null) {
                SdkLog.w(str, "authenticatePeerAgent: mBackgroundWorker is null!");
                return;
            }
            Message messageObtainMessage = cVar.obtainMessage(9);
            messageObtainMessage.obj = peerAgent;
            this.mBackgroundWorker.sendMessage(messageObtainMessage);
        } catch (SdkUnsupportedException e) {
            SdkLog.e(TAG, "exception: " + e.getMessage());
            handleError(20002, peerAgent);
        }
    }

    public int checkAuthentication() {
        try {
            BaseAdapter baseAdapter = this.mAdapter;
            if (baseAdapter != null) {
                return baseAdapter.checkAuthentication();
            }
            return 1009;
        } catch (GeneralException e) {
            SdkLog.e(TAG, "check authentication error " + e);
            return 1009;
        }
    }

    public void dispatchStartCommand(Intent intent, int i, int i2) {
        c cVar = this.mBackgroundWorker;
        if (cVar == null) {
            SdkLog.w(TAG, "onStartCommand: mBackgroundWorker is null!");
            return;
        }
        Message messageObtainMessage = cVar.obtainMessage();
        messageObtainMessage.what = i2;
        messageObtainMessage.arg1 = i;
        messageObtainMessage.obj = intent;
        this.mBackgroundWorker.sendMessage(messageObtainMessage);
    }

    public final synchronized void findPeerAgents() {
        try {
            String str = TAG;
            SdkLog.d(str, "findPeer request received by:".concat(getClass().getName()));
            try {
                Initializer.initBufferPool(getApplicationContext());
                c cVar = this.mBackgroundWorker;
                if (cVar != null) {
                    Message messageObtainMessage = cVar.obtainMessage();
                    messageObtainMessage.what = 2;
                    this.mBackgroundWorker.sendMessage(messageObtainMessage);
                } else {
                    SdkLog.w(str, "findPeerAgents: mBackgroundWorker is null!");
                }
            } catch (SdkUnsupportedException e) {
                SdkLog.e(TAG, "exception: " + e.getMessage());
                handleError(20002, null);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public Handler getAgentHandler() {
        return this.mBackgroundWorker;
    }

    public String getId() throws ExecutionException, InterruptedException {
        String localAgentId = getLocalAgentId();
        if (localAgentId == null) {
            handleError(20001, null);
        }
        return localAgentId;
    }

    public String getLocalAgentId() throws ExecutionException, InterruptedException {
        String str = TAG;
        SdkLog.d(str, "mGetAgentIdRetryCount = " + this.mGetAgentIdRetryCount);
        if (this.mGetAgentIdRetryCount >= 2) {
            this.mGetAgentIdRetryCount = 0;
            SdkLog.e(str, "Failed to retrieve service record, retry 2");
            return null;
        }
        try {
            String localAgentId = this.mAdapter.getLocalAgentId(getClass().getName());
            SdkLog.i(str, "Agent ID retrieved successfully for " + getClass().getName() + " Agent ID:" + localAgentId);
            return localAgentId;
        } catch (GeneralException e) {
            if (e.getErrorCode() != 10016) {
                SdkLog.e(TAG, "Failed to retrieve service record", e);
                return null;
            }
            String str2 = TAG;
            SdkLog.w(str2, "Service record was not found in Accessory Framework.Registering service again!");
            this.mGetAgentIdRetryCount++;
            try {
                registerService();
                SdkLog.i(str2, "Trying to fetch agent ID after re-registration");
                return this.mAdapter.getLocalAgentId(getClass().getName());
            } catch (GeneralException unused) {
                SdkLog.e(TAG, "Failed to retrieve service record after re-registration", e);
                return null;
            }
        }
    }

    public int getServiceChannelId(int i) {
        if (this.mServiceProfile == null) {
            SdkLog.e(TAG, "Failed because Service Profile is null");
            return -1;
        }
        if (i >= 0 && i < getServiceChannelSize()) {
            return this.mServiceProfile.getServiceChannelList().get(i).getChannelId();
        }
        SdkLog.e(TAG, "Failed because of wrong index");
        return -1;
    }

    public int getServiceChannelSize() {
        ServiceProfile serviceProfile = this.mServiceProfile;
        if (serviceProfile != null) {
            return serviceProfile.getServiceChannelList().size();
        }
        SdkLog.e(TAG, "Failed because Service Profile is null");
        return -1;
    }

    public ServiceProfile getServiceProfile() {
        return this.mServiceProfile;
    }

    public String getServiceProfileId() {
        ServiceProfile serviceProfile = this.mServiceProfile;
        if (serviceProfile != null) {
            return serviceProfile.getId();
        }
        SdkLog.e(TAG, "Failed because Service Profile is null");
        return null;
    }

    public String getServiceProfileName() {
        ServiceProfile serviceProfile = this.mServiceProfile;
        if (serviceProfile != null) {
            return serviceProfile.getName();
        }
        SdkLog.e(TAG, "Failed because Service Profile is null");
        return null;
    }

    public List<BaseSocket> getSuccessfulConnections() {
        return this.mSuccessfulConnections;
    }

    public int getVersion() {
        try {
            BaseAdapter baseAdapter = this.mAdapter;
            if (baseAdapter != null) {
                return baseAdapter.getVersion();
            }
            return 0;
        } catch (GeneralException e) {
            SdkLog.e(TAG, "getVersion error " + e);
            return 0;
        }
    }

    public void handleError(int i, PeerAgent peerAgent) {
        if (i == 10008) {
            onServiceConnectionResponse(peerAgent, null, 10008);
            handleServiceConnectionErrorCode(10008);
            return;
        }
        switch (i) {
            case 20001:
                cleanupConnections(true);
                onError(null, "Accessory Framework has died!!", i);
                handleOnErrorCode(i);
                break;
            case 20002:
                SdkLog.e(TAG, "Accessory SDK cannot be initialized");
                onError(null, "Accessory SDK cannot be initialized. Device or Build not compatible.", i);
                handleOnErrorCode(i);
                break;
            case 20003:
            case ERROR_PERMISSION_FAILED /* 20004 */:
                onError(null, "Permission error!", i);
                handleOnErrorCode(i);
                break;
            default:
                BaseAgent$$ExternalSyntheticOutline0.m(i, "Unknown error: ", TAG);
                break;
        }
    }

    public void onAuthenticationResponse(PeerAgent peerAgent, AuthenticationToken authenticationToken, int i) {
        SdkLog.d(TAG, "Peer authentication response received:" + i);
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        String str = TAG;
        SdkLog.d(str, "BaseAgent - onCreate:".concat(getClass().getSimpleName()));
        this.mSuccessfulConnections = Collections.synchronizedList(new ArrayList());
        this.mPendingRequests = Collections.synchronizedSet(new HashSet());
        HandlerThread handlerThread = new HandlerThread(this.mName);
        handlerThread.start();
        Looper looper = handlerThread.getLooper();
        if (looper == null) {
            SdkLog.e(str, "Unable to start Agent thread.");
            a$$ExternalSyntheticBUOutline0.m("Unable to start Agent.Worker thread creation failed");
            return;
        }
        c cVar = new c(looper);
        cVar.a = this;
        this.mBackgroundWorker = cVar;
        try {
            Initializer.initBufferPool(getApplicationContext());
        } catch (SdkUnsupportedException e) {
            SdkLog.e(TAG, "SDK initialization failed!", e);
            Message messageObtainMessage = this.mBackgroundWorker.obtainMessage(11);
            messageObtainMessage.arg1 = 20002;
            this.mBackgroundWorker.sendMessage(messageObtainMessage);
        }
        this.mAdapter = BaseAdapter.getDefaultAdapter(getApplicationContext(), this.mBackgroundWorker);
        this.mPeerAuthCallback = new AuthenticationCallback();
        this.mPeerAgentCallback = new PeerAgentCallback();
        this.mConnectionCallback = new d(this, 0);
        this.mAgentCallback = new b(this);
        this.mBackgroundWorker.sendEmptyMessage(0);
        fetchServiceProfile();
    }

    @Override // android.app.Service
    public void onDestroy() {
        SdkLog.d(TAG, "BaseAgent - onDestroy:".concat(getClass().getSimpleName()));
        c cVar = this.mBackgroundWorker;
        if (cVar != null) {
            cVar.obtainMessage(13).sendToTarget();
        }
        super.onDestroy();
    }

    public void onError(PeerAgent peerAgent, String str, int i) {
        if (peerAgent == null) {
            SdkLog.e(TAG, MediaControllerImplLegacy$$ExternalSyntheticOutline0.m(i, "ACCEPT_STATE_ERROR: ", IssueRecordingState.TAG_TITLE_DELIMITER, str, " PeerAgent: null"));
            return;
        }
        String str2 = TAG;
        StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m(i, "ACCEPT_STATE_ERROR: ", IssueRecordingState.TAG_TITLE_DELIMITER, str, " PeerAgent: ");
        sbM.append(peerAgent.getAgentId());
        SdkLog.e(str2, sbM.toString());
    }

    public void onFindPeerAgentsResponse(PeerAgent[] peerAgentArr, int i) {
        SdkLog.e(TAG, "Invalid implementation of BaseAgent.onFindPeerAgentsResponse(PeerAgent[], int) should be overrided!");
    }

    public void onPeerAgentsUpdated(PeerAgent[] peerAgentArr, int i) {
        SdkLog.e(TAG, "Invalid implementation of BaseAgent.onPeerAgentsUpdated(PeerAgent[], int) should be overrided!");
    }

    public void onServiceConnectionRequested(PeerAgent peerAgent) {
        if (peerAgent == null) {
            SdkLog.w(TAG, "onServiceConnectionRequested but peerAgent null!");
            return;
        }
        peerAgent.getAgentId();
        peerAgent.getTransactionId();
        acceptServiceConnectionRequest(peerAgent);
    }

    public void onServiceConnectionResponse(PeerAgent peerAgent, BaseSocket baseSocket, int i) {
        SdkLog.w(TAG, "No Implementaion for onServiceConnectionResponse(PeerAgent peerAgent, BaseSocket socket, int result)!");
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        String action;
        if (intent == null || (action = intent.getAction()) == null) {
            return 2;
        }
        if ("com.heytap.accessory.action.SERVICE_CONNECTION_REQUESTED".equalsIgnoreCase(action)) {
            SdkLog.d(TAG, "Received incoming connection request");
            dispatchStartCommand(intent, i2, 5);
            return 2;
        }
        if (BaseAdapter.ACTION_ACCESSORY_STATUS_CHANGED.equalsIgnoreCase(action)) {
            SdkLog.d(TAG, "Received accessory status changed");
            dispatchStartCommand(intent, i2, 15);
            return 2;
        }
        if (!BaseMessage.ACTION_ACCESSORY_MESSAGE_RECEIVED.equalsIgnoreCase(action)) {
            SdkLog.d(TAG, "ignore action:".concat(action));
            return 2;
        }
        SdkLog.d(TAG, "Received push msg action");
        try {
            registerMexAgent();
            return 2;
        } catch (GeneralException e) {
            SdkLog.w(TAG, "registerMexAgent failed:" + e);
            return 2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x003f A[Catch: all -> 0x002f, TryCatch #1 {all -> 0x002f, blocks: (B:19:0x002c, B:26:0x0039, B:28:0x003f, B:29:0x004e, B:31:0x0050, B:33:0x0058, B:34:0x0060, B:36:0x0063, B:38:0x0066, B:40:0x006c, B:42:0x0070, B:43:0x007d, B:49:0x0087, B:50:0x0088, B:51:0x00a0, B:24:0x0034, B:25:0x0037, B:35:0x0061), top: B:58:0x0016 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0050 A[Catch: all -> 0x002f, TryCatch #1 {all -> 0x002f, blocks: (B:19:0x002c, B:26:0x0039, B:28:0x003f, B:29:0x004e, B:31:0x0050, B:33:0x0058, B:34:0x0060, B:36:0x0063, B:38:0x0066, B:40:0x006c, B:42:0x0070, B:43:0x007d, B:49:0x0087, B:50:0x0088, B:51:0x00a0, B:24:0x0034, B:25:0x0037, B:35:0x0061), top: B:58:0x0016 }] */
    @Override // android.app.Service, android.content.ComponentCallbacks2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onTrimMemory(int r8) {
        /*
            r7 = this;
            java.lang.String r0 = "ClearCache : Current cache size is lesser than the threshold of "
            boolean r1 = com.heytap.accessory.utils.buffer.BufferPoolImpl.isInitialised()
            if (r1 != 0) goto L11
            java.lang.String r0 = "BufferPoolImpl"
            java.lang.String r1 = "Failed to clear cache - Bufferpool not initialised!"
            android.util.Log.w(r0, r1)
            goto La1
        L11:
            java.lang.Object r1 = com.heytap.accessory.utils.buffer.BufferPoolImpl.d
            monitor-enter(r1)
            r2 = 5
            r3 = 0
            if (r8 == r2) goto L37
            r2 = 10
            if (r8 == r2) goto L34
            r2 = 15
            if (r8 == r2) goto L32
            r2 = 40
            if (r8 == r2) goto L37
            r2 = 60
            if (r8 == r2) goto L34
            r2 = 80
            if (r8 == r2) goto L32
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L2f
            goto La1
        L2f:
            r7 = move-exception
            goto La5
        L32:
            r2 = r3
            goto L39
        L34:
            int r2 = com.heytap.accessory.utils.buffer.BufferPoolImpl.h     // Catch: java.lang.Throwable -> L2f
            goto L39
        L37:
            int r2 = com.heytap.accessory.utils.buffer.BufferPoolImpl.g     // Catch: java.lang.Throwable -> L2f
        L39:
            java.lang.String r4 = "BufferPoolImpl"
            int r5 = com.heytap.accessory.utils.buffer.BufferPoolImpl.i     // Catch: java.lang.Throwable -> L2f
            if (r5 > r2) goto L50
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L2f
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L2f
            r3.append(r2)     // Catch: java.lang.Throwable -> L2f
            java.lang.String r0 = r3.toString()     // Catch: java.lang.Throwable -> L2f
            android.util.Log.w(r4, r0)     // Catch: java.lang.Throwable -> L2f
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L2f
            goto La1
        L50:
            android.util.SparseArray r0 = com.heytap.accessory.utils.buffer.BufferPoolImpl.c     // Catch: java.lang.Throwable -> L2f
            int r0 = r0.size()     // Catch: java.lang.Throwable -> L2f
        L56:
            if (r3 >= r0) goto L88
            android.util.SparseArray r4 = com.heytap.accessory.utils.buffer.BufferPoolImpl.c     // Catch: java.lang.Throwable -> L2f
            java.lang.Object r4 = r4.valueAt(r3)     // Catch: java.lang.Throwable -> L2f
            com.heytap.accessory.utils.buffer.BufferPoolImpl$Chunk r4 = (com.heytap.accessory.utils.buffer.BufferPoolImpl.Chunk) r4     // Catch: java.lang.Throwable -> L2f
            monitor-enter(r4)     // Catch: java.lang.Throwable -> L2f
            java.util.LinkedList r5 = r4.b     // Catch: java.lang.Throwable -> L85
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L2f
            if (r5 == 0) goto L7d
        L66:
            boolean r4 = r5.isEmpty()     // Catch: java.lang.Throwable -> L2f
            if (r4 != 0) goto L7d
            int r4 = com.heytap.accessory.utils.buffer.BufferPoolImpl.i     // Catch: java.lang.Throwable -> L2f
            if (r4 <= r2) goto L7d
            java.lang.Object r4 = r5.removeLast()     // Catch: java.lang.Throwable -> L2f
            byte[] r4 = (byte[]) r4     // Catch: java.lang.Throwable -> L2f
            int r6 = com.heytap.accessory.utils.buffer.BufferPoolImpl.i     // Catch: java.lang.Throwable -> L2f
            int r4 = r4.length     // Catch: java.lang.Throwable -> L2f
            int r6 = r6 - r4
            com.heytap.accessory.utils.buffer.BufferPoolImpl.i = r6     // Catch: java.lang.Throwable -> L2f
            goto L66
        L7d:
            int r4 = com.heytap.accessory.utils.buffer.BufferPoolImpl.i     // Catch: java.lang.Throwable -> L2f
            if (r4 > r2) goto L82
            goto L88
        L82:
            int r3 = r3 + 1
            goto L56
        L85:
            r7 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L85
            throw r7     // Catch: java.lang.Throwable -> L2f
        L88:
            java.lang.String r0 = "BufferPoolImpl"
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L2f
            r2.<init>()     // Catch: java.lang.Throwable -> L2f
            java.lang.String r3 = "ClearCache : Cache Size AFTER = "
            r2.append(r3)     // Catch: java.lang.Throwable -> L2f
            int r3 = com.heytap.accessory.utils.buffer.BufferPoolImpl.i     // Catch: java.lang.Throwable -> L2f
            r2.append(r3)     // Catch: java.lang.Throwable -> L2f
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> L2f
            android.util.Log.d(r0, r2)     // Catch: java.lang.Throwable -> L2f
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L2f
        La1:
            super.onTrimMemory(r8)
            return
        La5:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L2f
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.heytap.accessory.BaseAgent.onTrimMemory(int):void");
    }

    public String registerMessageInstance(BaseMessage baseMessage) {
        this.mMessage = baseMessage;
        return this.mAgentId;
    }

    public void rejectServiceConnectionRequest(PeerAgent peerAgent) {
        try {
            Initializer.initBufferPool(getApplicationContext());
            if (!this.mPendingRequests.remove(peerAgent)) {
                SdkLog.w(TAG, "Rejecting service connection with invalid peer agent:" + peerAgent.toString());
                handleInvalidPeerAction(peerAgent);
                return;
            }
            String str = TAG;
            SdkLog.i(str, "Trying to reject connection request from peer:" + peerAgent.getAgentId() + " Transaction:" + peerAgent.getTransactionId());
            c cVar = this.mBackgroundWorker;
            if (cVar == null) {
                SdkLog.w(str, "rejectServiceConnection: mBackgroundWorker is null!");
                return;
            }
            Message messageObtainMessage = cVar.obtainMessage(8);
            messageObtainMessage.obj = peerAgent;
            this.mBackgroundWorker.sendMessage(messageObtainMessage);
        } catch (SdkUnsupportedException e) {
            SdkLog.e(TAG, "exception: " + e.getMessage());
            handleError(20002, peerAgent);
        }
    }

    public final void requestServiceConnection(PeerAgent peerAgent) {
        try {
            Initializer.initBufferPool(getApplicationContext());
            String str = TAG;
            SdkLog.i(str, "Service connection requested for peer:" + peerAgent.getAgentId());
            c cVar = this.mBackgroundWorker;
            if (cVar == null) {
                SdkLog.w(str, "requestServiceConection: mBackgroundWorker is null!");
                return;
            }
            Message messageObtainMessage = cVar.obtainMessage(6);
            messageObtainMessage.obj = peerAgent;
            this.mBackgroundWorker.sendMessage(messageObtainMessage);
        } catch (SdkUnsupportedException e) {
            SdkLog.e(TAG, "exception: " + e.getMessage());
            handleError(20002, peerAgent);
        }
    }

    public boolean runOnBackgroundThread(Runnable runnable) {
        c cVar = this.mBackgroundWorker;
        if (cVar != null) {
            return cVar.post(runnable);
        }
        SdkLog.w(TAG, "runOnBackgroundThread: mBackgroundWorker is null!");
        return false;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class d implements BaseSocket.b {
        private d() {
        }

        @Override // com.heytap.accessory.BaseSocket.b
        public final void a(PeerAgent peerAgent, int i) {
            BaseAgent baseAgent = BaseAgent.this;
            if (i == 20001) {
                SdkLog.w(BaseAgent.TAG, "Framework disconnected during connection process!");
                baseAgent.handleError(i, peerAgent);
                return;
            }
            c cVar = baseAgent.mBackgroundWorker;
            if (cVar == null) {
                SdkLog.w(BaseAgent.TAG, "onConnectionFailure: mBackgroundWorker is null!");
                return;
            }
            if (i == 10017) {
                baseAgent.mBackgroundWorker.sendMessage(cVar.obtainMessage(1));
                i = 10008;
            }
            SdkLog.e(BaseAgent.TAG, "Connection attempt failed wih peer:" + peerAgent.getAgentId() + " reason:" + i);
            Message messageObtainMessage = baseAgent.mBackgroundWorker.obtainMessage(12);
            messageObtainMessage.arg1 = i;
            messageObtainMessage.obj = peerAgent;
            baseAgent.mBackgroundWorker.sendMessage(messageObtainMessage);
        }

        public /* synthetic */ d(BaseAgent baseAgent, int i) {
            this();
        }

        @Override // com.heytap.accessory.BaseSocket.b
        public final void a(PeerAgent peerAgent, BaseSocket baseSocket) {
            BaseAgent baseAgent = BaseAgent.this;
            baseAgent.mSuccessfulConnections.add(baseSocket);
            SdkLog.d(BaseAgent.TAG, "Connection success with peer:" + peerAgent.getAgentId());
            baseAgent.onServiceConnectionResponse(peerAgent, baseSocket, 0);
            baseAgent.handleServiceConnectionErrorCode(0);
        }
    }

    public boolean checkAuthentication(String str) {
        try {
            return this.mAdapter.checkAuthentication(str);
        } catch (GeneralException e) {
            SdkLog.e(TAG, "check authentication method error " + e);
            return false;
        }
    }

    public BaseAgent(String str) {
        this.mName = str;
    }
}
