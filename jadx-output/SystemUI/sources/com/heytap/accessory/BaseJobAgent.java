package com.heytap.accessory;

import android.annotation.TargetApi;
import android.app.job.JobParameters;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.PersistableBundle;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.media3.session.MediaControllerImplLegacy$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.recordissue.IssueRecordingState;
import com.google.gson.Gson$$ExternalSyntheticBUOutline0;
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
import com.heytap.accessory.utils.SdkConfig;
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
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.locks.ReentrantLock;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class BaseJobAgent {
    public static final String ACTION_REGISTRATION_REQUIRED = "com.heytap.accessory.action.REGISTER_AGENT";
    public static final String ACTION_SERVICE_CONNECTION_REQUESTED = "com.heytap.accessory.action.SERVICE_CONNECTION_REQUESTED";
    public static final int AUTHENTICATION_FAILURE_PEER_AGENT_NOT_SUPPORTED = 1546;
    public static final int AUTHENTICATION_FAILURE_TOKEN_NOT_GENERATED = 1545;
    public static final int AUTHENTICATION_SUCCESS = 0;
    private static final int CLEANUP_WAIT_MAX_RETRY = 4;
    private static final long CLEANUP_WAIT_TIME = 500;
    public static final int CONNECTION_ALREADY_EXIST = 10005;
    public static final int CONNECTION_DUPLICATE_REQUEST = 10009;
    public static final int CONNECTION_FAILURE_ACC_DORMANT = 10014;
    public static final int CONNECTION_FAILURE_DEVICE_UNREACHABLE = 10004;
    public static final int CONNECTION_FAILURE_INVALID_PEER_AGENT = 10008;
    private static final int CONNECTION_FAILURE_LOCAL_AGENT_NOT_FOUND = 1034;
    public static final int CONNECTION_FAILURE_NETWORK = 10012;
    public static final int CONNECTION_FAILURE_PEERAGENT_NO_RESPONSE = 10006;
    public static final int CONNECTION_FAILURE_PEERAGENT_REJECTED = 10007;
    public static final int CONNECTION_FAILURE_SERVICE_LIMIT_REACHED = 10010;
    public static final int CONNECTION_SUCCESS = 0;
    private static final int DEFAULT_GET_AGENT_ID_RETRY_COUNT = 2;
    public static final int ERROR_AGENT_REQUEST_IN_PROGRESS = 2564;
    public static final int ERROR_CLASS_NOT_FOUND = 2561;
    public static final int ERROR_CONNECTION_INVALID_PARAM = 1025;
    public static final int ERROR_CONSTRUCTOR_EXCEPTION = 2563;
    public static final int ERROR_CONSTRUCTOR_NOT_FOUND = 2562;
    public static final int ERROR_FATAL = 20001;
    public static final int ERROR_SDK_NOT_INITIALIZED = 20002;
    public static final int FIND_PEER_DEVICE_NOT_CONNECTED = 10001;
    public static final int FIND_PEER_DUPLICATE_REQUEST = 10003;
    public static final int FIND_PEER_SERVICE_NOT_FOUND = 10002;
    public static final int FIND_PEER_TIMEOUT = 10010;
    public static final int PEER_AGENT_AVAILABLE = 1;
    private static final int PEER_AGENT_AVAILABLE_THIN = 105;
    public static final int PEER_AGENT_FOUND = 0;
    public static final int PEER_AGENT_UNAVAILABLE = 2;
    private static final int PEER_AGENT_UNAVAILABLE_THIN = 106;
    private static final int SERVICE_RECORD_NOT_FOUND = 10016;
    private static final String TAG = "BaseJobAgent";
    private static InstanceHandler sInstanceHandler;
    BaseAdapter mAdapter;
    private AgentCallbackImpl mAgentCallback;
    private String mAgentId;
    AgentHandler mBackgroundWorker;
    private ConnectionCallback mConnectionCallback;
    private Context mContext;
    private BaseMessage mMessage;
    private String mName;
    private PeerAgentCallback mPeerAgentCallback;
    private AuthenticationCallback mPeerAuthCallback;
    private Set<PeerAgent> mPendingRequests;
    private volatile boolean mProcessingCleanup;
    private Class<? extends BaseSocket> mSocketImpl;
    private List<BaseSocket> mSuccessfulConnections;
    private static final ReentrantLock INSTANCE_LOCK = new ReentrantLock();
    private static final Map<String, BaseJobAgent> BASE_JOB_AGENT_MAP = new ConcurrentHashMap();
    private final Object mLock = new Object();
    private ServiceProfile mServiceProfile = null;
    private int mGetAgentIdRetryCount = 0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class AgentCallbackImpl implements BaseAdapter.d {
        public final BaseJobAgent a;

        public AgentCallbackImpl(BaseJobAgent baseJobAgent) {
            this.a = baseJobAgent;
        }

        @Override // com.heytap.accessory.BaseAdapter.d
        public final void a() {
            this.a.mBackgroundWorker.sendEmptyMessage(15);
        }

        @Override // com.heytap.accessory.BaseAdapter.d
        public final void b() {
            try {
                this.a.registerMexAgent();
            } catch (GeneralException e) {
                SdkLog.e(BaseJobAgent.TAG, "onFrameworkConnected() - Failed to register agent with message! " + e.getMessage());
            }
        }

        @Override // com.heytap.accessory.BaseAdapter.d
        public final void c() {
            BaseJobAgent baseJobAgent = this.a;
            AgentHandler agentHandler = baseJobAgent.mBackgroundWorker;
            if (agentHandler == null) {
                SdkLog.w(BaseJobAgent.TAG, "onFrameworkDisconnected: mBackgroundWorker is null!");
                return;
            }
            Message messageObtainMessage = agentHandler.obtainMessage(12);
            messageObtainMessage.arg1 = 20001;
            baseJobAgent.mBackgroundWorker.sendMessage(messageObtainMessage);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class AgentHandler extends Handler {
        public BaseJobAgent a;

        @Override // android.os.Handler
        public final void handleMessage(Message message) throws ExecutionException, InterruptedException {
            BaseJobAgent baseJobAgent = this.a;
            if (baseJobAgent.mAdapter == null) {
                SdkLog.w(BaseJobAgent.TAG, "BaseAdapter is null, return!");
            }
            switch (message.what) {
                case 0:
                    try {
                        baseJobAgent.bindToFramework();
                        break;
                    } catch (GeneralException e) {
                        SdkLog.e(BaseJobAgent.TAG, "Binding to Accessory Framework failed", e);
                        this.a.handleError(e.getErrorCode(), null);
                        return;
                    }
                case 1:
                    baseJobAgent.registerService();
                    break;
                case 2:
                    baseJobAgent.requestPeerAgents();
                    break;
                case 3:
                    int i = message.arg1;
                    if (i != 0) {
                        baseJobAgent.handleFindPeerErrorCode(i);
                        this.a.onFindPeerAgentsResponse(null, message.arg1);
                        break;
                    } else {
                        baseJobAgent.handleFindPeerErrorCode(0);
                        this.a.onFindPeerAgentsResponse((PeerAgent[]) message.obj, 0);
                        break;
                    }
                case 4:
                    baseJobAgent.onPeerAgentsUpdated((PeerAgent[]) message.obj, message.arg1);
                    this.a.handlePeerAgentUpdateErrorCode(message.arg1);
                    break;
                case 5:
                    baseJobAgent.notifyConnectionRequest((Intent) message.obj);
                    break;
                case 6:
                    SdkLog.d(BaseJobAgent.TAG, "MESSAGE_CONNECTION_INDICATION_JOB");
                    IJobListener iJobListener = (IJobListener) message.obj;
                    JobParameters jobParameters = (JobParameters) message.getData().get("params");
                    this.a.notifyConnectionRequest(jobParameters.getExtras());
                    iJobListener.onJobFinished(jobParameters);
                    break;
                case 7:
                    baseJobAgent.requestConnection((PeerAgent) message.obj);
                    break;
                case 8:
                    baseJobAgent.acceptServiceConnectionInternal((PeerAgent) message.obj);
                    break;
                case 9:
                    baseJobAgent.rejectServiceConnectionInternal((PeerAgent) message.obj);
                    break;
                case 10:
                    baseJobAgent.requestPeerAuthInternal((PeerAgent) message.obj);
                    break;
                case 11:
                    baseJobAgent.handleAuthResponse(message.getData());
                    break;
                case 12:
                    Object obj = message.obj;
                    baseJobAgent.handleError(message.arg1, obj instanceof PeerAgent ? (PeerAgent) obj : null);
                    break;
                case 13:
                    Object obj2 = message.obj;
                    baseJobAgent.onServiceConnectionResponse(obj2 instanceof PeerAgent ? (PeerAgent) obj2 : null, null, message.arg1);
                    this.a.handleServiceConnectionErrorCode(message.arg1);
                    break;
                case 14:
                    baseJobAgent.cleanup();
                    break;
                case 15:
                    try {
                        baseJobAgent.loadAgentId();
                        break;
                    } catch (GeneralException e2) {
                        SdkLog.e(BaseJobAgent.TAG, "Retrieving agent id failed", e2);
                        this.a.handleError(e2.getErrorCode(), null);
                        return;
                    }
                default:
                    SdkLog.w(BaseJobAgent.TAG, "Invalid msg received: " + message.what);
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class AuthenticationCallback extends IPeerAgentAuthCallback.Stub {
        private AuthenticationCallback() {
        }

        @Override // com.heytap.accessory.api.IPeerAgentAuthCallback
        public void onPeerAgentAuthenticated(Bundle bundle) {
            AgentHandler agentHandler = BaseJobAgent.this.mBackgroundWorker;
            if (agentHandler == null) {
                SdkLog.w(BaseJobAgent.TAG, "onPeerAgentAuthenticated: mBackgroundWorker is null!");
                return;
            }
            Message messageObtainMessage = agentHandler.obtainMessage(11);
            messageObtainMessage.setData(bundle);
            BaseJobAgent.this.mBackgroundWorker.sendMessage(messageObtainMessage);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class InstanceCreator {
        public Context a;
        public String b;
        public RequestAgentCallback c;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class InstanceHandler extends Handler {
        public InstanceHandler(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int i = message.what;
            if (i != 1) {
                if (i != 2) {
                    return;
                }
                BaseJobAgent baseJobAgent = (BaseJobAgent) message.obj;
                if (BaseJobAgent.BASE_JOB_AGENT_MAP.get(baseJobAgent.getClass().getName()) == baseJobAgent) {
                    baseJobAgent.destroy();
                    return;
                } else {
                    SdkLog.w(BaseJobAgent.TAG, "Stale agent entry. Agent already destroyed. Ignoring...");
                    return;
                }
            }
            InstanceCreator instanceCreator = (InstanceCreator) message.obj;
            Context context = instanceCreator.a;
            String str = instanceCreator.b;
            RequestAgentCallback requestAgentCallback = instanceCreator.c;
            SdkLog.d(BaseJobAgent.TAG, "CREATE_AGENT: " + str);
            int i2 = message.arg1;
            BaseJobAgent baseJobAgent2 = (BaseJobAgent) BaseJobAgent.BASE_JOB_AGENT_MAP.get(str);
            if (baseJobAgent2 != null) {
                SdkLog.d(BaseJobAgent.TAG, "CREATE_AGENT, but sAgentMap already exist");
                if (!baseJobAgent2.isProcessingCleanup()) {
                    if (requestAgentCallback != null) {
                        requestAgentCallback.onAgentAvailable(baseJobAgent2);
                        return;
                    }
                    return;
                } else {
                    if (i2 == 4) {
                        requestAgentCallback.onError(BaseJobAgent.ERROR_AGENT_REQUEST_IN_PROGRESS, "Class could not be initialized: " + str + ". Error occurred while releasing agent.");
                        return;
                    }
                    Message messageObtainMessage = obtainMessage(1);
                    messageObtainMessage.arg1 = i2 + 1;
                    messageObtainMessage.obj = instanceCreator;
                    sendMessageDelayed(messageObtainMessage, 500L);
                    return;
                }
            }
            BaseJobAgent.INSTANCE_LOCK.lock();
            SdkLog.d(BaseJobAgent.TAG, "CREATE_AGENT, create it by reflection: " + str);
            try {
                try {
                    try {
                        Constructor<?> declaredConstructor = Class.forName(str).getDeclaredConstructor(Context.class);
                        declaredConstructor.setAccessible(true);
                        declaredConstructor.newInstance(context);
                        BaseJobAgent.INSTANCE_LOCK.unlock();
                        BaseJobAgent baseJobAgent3 = (BaseJobAgent) BaseJobAgent.BASE_JOB_AGENT_MAP.get(str);
                        if (baseJobAgent3 != null) {
                            if (requestAgentCallback != null) {
                                requestAgentCallback.onAgentAvailable(baseJobAgent3);
                            }
                        } else {
                            requestAgentCallback.onError(BaseJobAgent.ERROR_CONSTRUCTOR_EXCEPTION, "Class could not be initialized: " + str + ". Call super inside constructor.");
                        }
                    } catch (ClassNotFoundException e) {
                        e.printStackTrace();
                        requestAgentCallback.onError(BaseJobAgent.ERROR_CLASS_NOT_FOUND, "Class not found: " + str);
                    }
                } catch (NoSuchMethodException e2) {
                    e2.printStackTrace();
                    requestAgentCallback.onError(BaseJobAgent.ERROR_CONSTRUCTOR_NOT_FOUND, "Constructor with Context argument not found: " + str);
                } catch (Exception e3) {
                    SdkLog.w(BaseJobAgent.TAG, "CREATE_AGENT failed", e3);
                    requestAgentCallback.onError(BaseJobAgent.ERROR_CONSTRUCTOR_EXCEPTION, "Class instantiation error: " + str);
                }
            } finally {
                BaseJobAgent.INSTANCE_LOCK.unlock();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class PeerAgentCallback extends IPeerAgentCallback.Stub {
        private PeerAgentCallback() {
        }

        @Override // com.heytap.accessory.api.IPeerAgentCallback
        public void onPeerAgentUpdated(Bundle bundle) {
            bundle.setClassLoader(PeerAgent.class.getClassLoader());
            if (!bundle.containsKey(AFConstants.EXTRA_PEER_AGENTS)) {
                SdkLog.e(BaseJobAgent.TAG, "No peer agents in PeerAgent update callback!");
                return;
            }
            ArrayList parcelableArrayList = bundle.getParcelableArrayList(AFConstants.EXTRA_PEER_AGENTS);
            int i = bundle.getInt(AFConstants.EXTRA_PEER_AGENT_STATUS);
            if (parcelableArrayList == null) {
                SdkLog.e(BaseJobAgent.TAG, "Peer Update - invalid peer agent list from Accessory Framework");
                return;
            }
            if (i != 105 && i != 106) {
                SdkLog.e(BaseJobAgent.TAG, "Peer Update - invalid peer status from Accessory Framework:" + i);
                return;
            }
            SdkLog.i(BaseJobAgent.TAG, parcelableArrayList.size() + " Peer agent(s) updated for:" + getClass().getName());
            int size = parcelableArrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = parcelableArrayList.get(i2);
                i2++;
                PeerAgent peerAgent = (PeerAgent) obj;
                SdkLog.i(BaseJobAgent.TAG, "Peer ID:" + peerAgent.getAgentId() + "Container Id:" + peerAgent.getAppName() + " Accessory" + peerAgent.getAccessory().getPeerId());
            }
            AgentHandler agentHandler = BaseJobAgent.this.mBackgroundWorker;
            if (agentHandler == null) {
                SdkLog.w(BaseJobAgent.TAG, "onPeerAgentUpdated: mBackgroundWorker is null!");
                return;
            }
            Message messageObtainMessage = agentHandler.obtainMessage();
            messageObtainMessage.what = 4;
            if (i == 105) {
                messageObtainMessage.arg1 = 1;
            } else {
                messageObtainMessage.arg1 = 2;
            }
            messageObtainMessage.obj = parcelableArrayList.toArray(new PeerAgent[0]);
            BaseJobAgent.this.mBackgroundWorker.sendMessage(messageObtainMessage);
        }

        @Override // com.heytap.accessory.api.IPeerAgentCallback
        public void onPeerAgentsFound(Bundle bundle) {
            bundle.setClassLoader(PeerAgent.class.getClassLoader());
            if (bundle.containsKey(AFConstants.EXTRA_ERROR_CODE)) {
                int i = bundle.getInt(AFConstants.EXTRA_ERROR_CODE);
                StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(i, "Peer Not Found(", ") for: ");
                sbM.append(getClass().getName());
                SdkLog.e(BaseJobAgent.TAG, sbM.toString());
                AgentHandler agentHandler = BaseJobAgent.this.mBackgroundWorker;
                if (agentHandler == null) {
                    SdkLog.w(BaseJobAgent.TAG, "onPeersAgentsFound: mBackgroundWorker is null!");
                    return;
                }
                Message messageObtainMessage = agentHandler.obtainMessage();
                messageObtainMessage.what = 3;
                messageObtainMessage.arg1 = i;
                BaseJobAgent.this.mBackgroundWorker.sendMessage(messageObtainMessage);
                return;
            }
            ArrayList parcelableArrayList = bundle.getParcelableArrayList(AFConstants.EXTRA_PEER_AGENTS);
            if (parcelableArrayList == null) {
                SdkLog.e(BaseJobAgent.TAG, "Find Peer - invalid response from Accessory Framework");
                return;
            }
            SdkLog.i(BaseJobAgent.TAG, parcelableArrayList.size() + " Peer agent(s) found for:" + getClass().getName());
            int size = parcelableArrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = parcelableArrayList.get(i2);
                i2++;
                PeerAgent peerAgent = (PeerAgent) obj;
                SdkLog.i(BaseJobAgent.TAG, "Peer ID:" + peerAgent.getAgentId() + "Container Id:" + peerAgent.getAppName() + " Accessory" + peerAgent.getAccessory().getPeerId() + " Transport:" + peerAgent.getAccessory().getTransportType());
            }
            AgentHandler agentHandler2 = BaseJobAgent.this.mBackgroundWorker;
            if (agentHandler2 == null) {
                SdkLog.w(BaseJobAgent.TAG, "onPeerAgentsFound: mBackgroundWorker is null!");
                return;
            }
            Message messageObtainMessage2 = agentHandler2.obtainMessage();
            messageObtainMessage2.what = 3;
            messageObtainMessage2.arg1 = 0;
            messageObtainMessage2.obj = parcelableArrayList.toArray(new PeerAgent[0]);
            BaseJobAgent.this.mBackgroundWorker.sendMessage(messageObtainMessage2);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface RequestAgentCallback {
        void onAgentAvailable(BaseJobAgent baseJobAgent);

        void onError(int i, String str);
    }

    public BaseJobAgent(String str, Context context, Class<? extends BaseSocket> cls) throws NoSuchMethodException, SecurityException {
        if (!INSTANCE_LOCK.isHeldByCurrentThread()) {
            Path$$ExternalSyntheticBUOutline0.m(Bundler$$ExternalSyntheticOutline0.m("Constructor should not be called for initializing ", str, ". Call requestAgent API instead"));
            throw null;
        }
        this.mName = str;
        this.mContext = context;
        validateSocketImplementation(cls);
        this.mSocketImpl = cls;
        SdkLog.d(TAG, "Thread Name:" + this.mName + "BaseSocket Imple class:" + cls.getName());
        initializeAgent();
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

    /* JADX INFO: Access modifiers changed from: private */
    public void destroy() {
        SdkLog.d(TAG, "BaseJobAgent - onDestroy:".concat(getClass().getSimpleName()));
        synchronized (this.mLock) {
            this.mProcessingCleanup = true;
        }
        AgentHandler agentHandler = this.mBackgroundWorker;
        if (agentHandler != null) {
            agentHandler.obtainMessage(14).sendToTarget();
        }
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

    private void handleAuthErrorCode(int i) {
        if (i == 0) {
            SdkLog.i(TAG, "onAuthenticationResponse() -> AUTHENTICATION_SUCCESS");
            return;
        }
        if (i == 1545) {
            SdkLog.i(TAG, "onAuthenticationResponse() -> AUTHENTICATION_FAILURE_TOKEN_NOT_GENERATED");
        } else if (i != 1546) {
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
            SdkLog.e(TAG, "Authentication failed error:1545 Peer Id:" + peerAgent.getAgentId());
            i = AUTHENTICATION_FAILURE_TOKEN_NOT_GENERATED;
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
        if (i == 10010) {
            SdkLog.i(TAG, "onFindPeerAgentsResponse() -> FIND_PEER_TIMEOUT");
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
                AgentHandler agentHandler = this.mBackgroundWorker;
                if (agentHandler != null) {
                    Message messageObtainMessage = agentHandler.obtainMessage(12);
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

    public static void handleLowMemory() {
        Map<String, BaseJobAgent> map = BASE_JOB_AGENT_MAP;
        synchronized (map) {
            try {
                Iterator<BaseJobAgent> it = map.values().iterator();
                while (it.hasNext()) {
                    it.next().handleAgentLowMemory();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void handleOnErrorCode(int i) {
        if (i == 1025) {
            SdkLog.i(TAG, "onError() -> ERROR_CONNECTION_INVALID_PARAM");
            return;
        }
        if (i == 20001) {
            SdkLog.i(TAG, "onError() -> ERROR_FATAL");
        } else if (i != 20002) {
            BaseAgent$$ExternalSyntheticOutline0.m(i, "onError() errorCode: ", TAG);
        } else {
            SdkLog.i(TAG, "onError() -> ERROR_SDK_NOT_INITIALIZED");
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

    private void initializeAgent() {
        try {
            new SdkConfig(getApplicationContext());
        } catch (GeneralException e) {
            e.printStackTrace();
        }
        SdkLog.d(TAG, "BaseJobAgent - initialize:".concat(getClass().getSimpleName()));
        this.mSuccessfulConnections = Collections.synchronizedList(new ArrayList());
        this.mPendingRequests = Collections.synchronizedSet(new HashSet());
        HandlerThread handlerThread = new HandlerThread(this.mName);
        handlerThread.start();
        Looper looper = handlerThread.getLooper();
        if (looper == null) {
            SdkLog.e(TAG, "Unable to start Agent thread.");
            a$$ExternalSyntheticBUOutline0.m("Unable to start Agent.Worker thread creation failed");
            return;
        }
        AgentHandler agentHandler = new AgentHandler(looper);
        agentHandler.a = this;
        this.mBackgroundWorker = agentHandler;
        try {
            Initializer.initBufferPool(getApplicationContext());
        } catch (SdkUnsupportedException e2) {
            SdkLog.e(TAG, "SDK initialization failed!", e2);
            Message messageObtainMessage = this.mBackgroundWorker.obtainMessage(12);
            messageObtainMessage.arg1 = 20002;
            this.mBackgroundWorker.sendMessage(messageObtainMessage);
        }
        putAgent(getClass().getName(), this);
        this.mAdapter = BaseAdapter.getDefaultAdapter(getApplicationContext(), this.mBackgroundWorker);
        this.mPeerAuthCallback = new AuthenticationCallback();
        this.mPeerAgentCallback = new PeerAgentCallback();
        this.mConnectionCallback = new ConnectionCallback(this, 0);
        this.mAgentCallback = new AgentCallbackImpl(this);
        this.mBackgroundWorker.sendEmptyMessage(0);
        fetchServiceProfile();
    }

    private BaseSocket instantiateSocket() throws NoSuchMethodException, SecurityException {
        validateSocketImplementation(this.mSocketImpl);
        try {
            SdkLog.d(TAG, "Instantiating BaseSocket: ".concat(this.mSocketImpl.getName()));
            if (Modifier.toString(this.mSocketImpl.getModifiers()).contains("static") || this.mSocketImpl.getEnclosingClass() == null || !BaseJobAgent.class.isAssignableFrom(this.mSocketImpl.getEnclosingClass())) {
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
    public boolean isProcessingCleanup() {
        boolean z;
        synchronized (this.mLock) {
            z = this.mProcessingCleanup;
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadAgentId() throws ExecutionException, InterruptedException {
        String localAgentId = getLocalAgentId();
        if (localAgentId == null) {
            handleError(20001, null);
            return;
        }
        SharedPreferences.Editor editorEdit = this.mContext.createDeviceProtectedStorageContext().getSharedPreferences("AccessoryPreferences", 0).edit();
        editorEdit.putString(localAgentId, getClass().getName());
        editorEdit.putString(getClass().getName(), localAgentId);
        editorEdit.apply();
        SdkLog.d(TAG, "save AgentId className:" + getClass().getName() + ",agentId: " + localAgentId);
        this.mAgentId = localAgentId;
        registerMexAgent();
    }

    private void notifyConnectionRequest(long j, String str, PeerAgent peerAgent) {
        if (peerAgent == null) {
            SdkLog.e(TAG, "Invalid initiator peer agent:null. Ignoring connection request");
            return;
        }
        if (str == null) {
            SdkLog.e(TAG, "Invalid local agent Id:null .Ignoring connection request");
            return;
        }
        peerAgent.setTransactionId(j);
        SdkLog.i(TAG, "Connection initiated by peer: " + peerAgent.getAgentId() + " on Accessory: " + peerAgent.getAccessory().getPeerId() + " Transaction: " + j);
        this.mPendingRequests.add(peerAgent);
        onServiceConnectionRequested(peerAgent);
    }

    private static void putAgent(String str, BaseJobAgent baseJobAgent) {
        Map<String, BaseJobAgent> map = BASE_JOB_AGENT_MAP;
        if (map.containsKey(str)) {
            return;
        }
        map.put(str, baseJobAgent);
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
        b bVar = new b(getApplicationContext());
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

    public static void requestAgent(Context context, String str, RequestAgentCallback requestAgentCallback) {
        SdkLog.d(TAG, "requestAgent");
        InstanceCreator instanceCreator = new InstanceCreator();
        instanceCreator.a = context;
        instanceCreator.b = str;
        instanceCreator.c = requestAgentCallback;
        if (sInstanceHandler == null) {
            HandlerThread handlerThread = new HandlerThread("instance");
            handlerThread.start();
            InstanceHandler unused = sInstanceHandler = new InstanceHandler(handlerThread.getLooper());
        }
        Message messageObtainMessage = sInstanceHandler.obtainMessage(1);
        messageObtainMessage.obj = instanceCreator;
        messageObtainMessage.sendToTarget();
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
        if (cls == null) {
            Path$$ExternalSyntheticBUOutline0.m("Invalid socketClass param");
            return;
        }
        try {
            if (!Modifier.toString(cls.getModifiers()).contains("static") && cls.getEnclosingClass() != null) {
                cls.getDeclaredConstructor(cls.getEnclosingClass());
            } else {
                Class[] clsArr = new Class[0];
                cls.getDeclaredConstructor(null);
            }
        } catch (NoSuchMethodException e) {
            SdkLog.e(TAG, "exception: " + e.getMessage(), e);
            a$$ExternalSyntheticBUOutline0.m("Invalid implementation of BaseSocket. Provider a public default constructor in the implementation class");
        }
    }

    public void acceptServiceConnectionRequest(PeerAgent peerAgent) {
        try {
            Initializer.initBufferPool(getApplicationContext());
            if (this.mPendingRequests.remove(peerAgent)) {
                SdkLog.i(TAG, "Trying to Accept service connection request from peer:" + peerAgent.getAgentId() + " Transaction:" + peerAgent.getTransactionId());
                AgentHandler agentHandler = this.mBackgroundWorker;
                if (agentHandler == null) {
                    SdkLog.w(TAG, "acceptServiceConnection: mBackgroundWorker is null!");
                    return;
                }
                Message messageObtainMessage = agentHandler.obtainMessage(8);
                messageObtainMessage.obj = peerAgent;
                this.mBackgroundWorker.sendMessage(messageObtainMessage);
            }
        } catch (SdkUnsupportedException e) {
            SdkLog.e(TAG, "exception: " + e.getMessage());
            handleError(20002, peerAgent);
        }
    }

    public void authenticatePeerAgent(PeerAgent peerAgent) {
        if (peerAgent == null) {
            Gson$$ExternalSyntheticBUOutline0.m(peerAgent, "Illegal argument peerAgent:");
            return;
        }
        try {
            Initializer.initBufferPool(getApplicationContext());
            SdkLog.i(TAG, "Authentication requested for peer:" + peerAgent.getAgentId());
            AgentHandler agentHandler = this.mBackgroundWorker;
            if (agentHandler == null) {
                SdkLog.w(TAG, "authenticatePeerAgent: mBackgroundWorker is null!");
                return;
            }
            Message messageObtainMessage = agentHandler.obtainMessage(10);
            messageObtainMessage.obj = peerAgent;
            this.mBackgroundWorker.sendMessage(messageObtainMessage);
        } catch (SdkUnsupportedException e) {
            SdkLog.e(TAG, "exception: " + e.getMessage());
            handleError(20002, peerAgent);
        }
    }

    public void cleanup() throws ExecutionException, InterruptedException {
        SdkLog.w(TAG, "Performing agent cleanup");
        if (this.mAdapter != null) {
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
        }
        AgentHandler agentHandler = this.mBackgroundWorker;
        if (agentHandler != null) {
            agentHandler.getLooper().quit();
            agentHandler.a = null;
            this.mBackgroundWorker = null;
        }
        BASE_JOB_AGENT_MAP.remove(getClass().getName());
        synchronized (this.mLock) {
            this.mProcessingCleanup = false;
        }
    }

    public final synchronized void findPeerAgents() {
        try {
            SdkLog.d(TAG, "findPeer request received by:".concat(getClass().getName()));
            try {
                Initializer.initBufferPool(getApplicationContext());
                AgentHandler agentHandler = this.mBackgroundWorker;
                if (agentHandler != null) {
                    Message messageObtainMessage = agentHandler.obtainMessage();
                    messageObtainMessage.what = 2;
                    this.mBackgroundWorker.sendMessage(messageObtainMessage);
                } else {
                    SdkLog.w(TAG, "findPeerAgents: mBackgroundWorker is null!");
                }
            } catch (SdkUnsupportedException e) {
                SdkLog.e(TAG, "exception: ", e);
                handleError(20002, null);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public Handler getAgentHandler() {
        return this.mBackgroundWorker;
    }

    public Context getApplicationContext() {
        return this.mContext.getApplicationContext();
    }

    public String getId() throws ExecutionException, InterruptedException {
        String localAgentId = getLocalAgentId();
        if (localAgentId == null) {
            handleError(20001, null);
        }
        return localAgentId;
    }

    public String getLocalAgentId() throws ExecutionException, InterruptedException {
        if (this.mAdapter == null) {
            SdkLog.w(TAG, "BaseAdapter is null,just return!");
            return null;
        }
        SdkLog.d(TAG, "mGetAgentIdRetryCount = " + this.mGetAgentIdRetryCount);
        if (this.mGetAgentIdRetryCount >= 2) {
            this.mGetAgentIdRetryCount = 0;
            SdkLog.e(TAG, "Failed to retrieve service record, retry 2");
            return null;
        }
        try {
            String localAgentId = this.mAdapter.getLocalAgentId(getClass().getName());
            SdkLog.i(TAG, "Agent ID retrieved successfully for " + getClass().getName() + " Agent ID:" + localAgentId);
            return localAgentId;
        } catch (GeneralException e) {
            if (e.getErrorCode() != 10016) {
                SdkLog.e(TAG, "Failed to retrieve service record", e);
                return null;
            }
            this.mGetAgentIdRetryCount++;
            SdkLog.w(TAG, "Service record was not found in Accessory Framework.Registering service again!");
            try {
                registerService();
                SdkLog.i(TAG, "Trying to fetch agent ID after re-registration");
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

    public void handleAgentLowMemory() {
        this.mBackgroundWorker.sendEmptyMessage(18);
    }

    @TargetApi(21)
    public void handleConnectionRequest(JobParameters jobParameters, IJobListener iJobListener) {
        Message messageObtainMessage = this.mBackgroundWorker.obtainMessage();
        messageObtainMessage.what = 6;
        messageObtainMessage.obj = iJobListener;
        Bundle bundle = new Bundle();
        bundle.putParcelable("params", jobParameters);
        messageObtainMessage.setData(bundle);
        this.mBackgroundWorker.sendMessage(messageObtainMessage);
    }

    public void handleError(int i, PeerAgent peerAgent) {
        if (i == 10008) {
            onServiceConnectionResponse(peerAgent, null, 10008);
            handleServiceConnectionErrorCode(10008);
            return;
        }
        if (i == 20001) {
            cleanupConnections(true);
            onError(null, "Oplus Accessory Framework has died!!", i);
            handleOnErrorCode(i);
        } else {
            if (i != 20002) {
                BaseAgent$$ExternalSyntheticOutline0.m(i, "Unknown error: ", TAG);
                return;
            }
            SdkLog.e(TAG, "Oplus Accessory SDK cannot be initialized");
            onError(null, "Oplus Accessory SDK cannot be initialized. Device or Build not compatible.", i);
            handleOnErrorCode(i);
        }
    }

    public void onAuthenticationResponse(PeerAgent peerAgent, AuthenticationToken authenticationToken, int i) {
        SdkLog.d(TAG, "Peer authentication response received:" + i);
    }

    public void onError(PeerAgent peerAgent, String str, int i) {
        if (peerAgent == null) {
            SdkLog.e(TAG, MediaControllerImplLegacy$$ExternalSyntheticOutline0.m(i, "ACCEPT_STATE_ERROR: ", IssueRecordingState.TAG_TITLE_DELIMITER, str, " PeerAgent: null"));
            return;
        }
        StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m(i, "ACCEPT_STATE_ERROR: ", IssueRecordingState.TAG_TITLE_DELIMITER, str, " PeerAgent: ");
        sbM.append(peerAgent.getAgentId());
        SdkLog.e(TAG, sbM.toString());
    }

    public void onFindPeerAgentsResponse(PeerAgent[] peerAgentArr, int i) {
        SdkLog.e(TAG, "Invalid implementation of BaseJobAgent.onFindPeerAgentsResponse(PeerAgent[], int) should be overrided!");
    }

    public void onLowMemory() {
        SdkLog.d(TAG, "Service Low Memory");
    }

    public void onPeerAgentsUpdated(PeerAgent[] peerAgentArr, int i) {
        SdkLog.e(TAG, "Invalid implementation of BaseJobAgent.onPeerAgentsUpdated(PeerAgent[], int) should be overrided!");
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

    public String registerMessageInstance(BaseMessage baseMessage) {
        this.mMessage = baseMessage;
        return this.mAgentId;
    }

    public void rejectServiceConnectionRequest(PeerAgent peerAgent) {
        if (peerAgent == null) {
            Gson$$ExternalSyntheticBUOutline0.m(peerAgent, "Illegal argument peerAgent:");
            return;
        }
        try {
            Initializer.initBufferPool(getApplicationContext());
            if (!this.mPendingRequests.remove(peerAgent)) {
                SdkLog.w(TAG, "Rejecting service connection with invalid peer agent:" + peerAgent);
                handleInvalidPeerAction(peerAgent);
                return;
            }
            SdkLog.i(TAG, "Trying to reject connection request from peer:" + peerAgent.getAgentId() + " Transaction:" + peerAgent.getTransactionId());
            AgentHandler agentHandler = this.mBackgroundWorker;
            if (agentHandler == null) {
                SdkLog.w(TAG, "rejectServiceConnection: mBackgroundWorker is null!");
                return;
            }
            Message messageObtainMessage = agentHandler.obtainMessage(9);
            messageObtainMessage.obj = peerAgent;
            this.mBackgroundWorker.sendMessage(messageObtainMessage);
        } catch (SdkUnsupportedException e) {
            SdkLog.e(TAG, "exception: " + e.getMessage());
            handleError(20002, peerAgent);
        }
    }

    public void releaseAgent() {
        Message messageObtainMessage = sInstanceHandler.obtainMessage(2);
        messageObtainMessage.obj = this;
        messageObtainMessage.sendToTarget();
    }

    public final void requestServiceConnection(PeerAgent peerAgent) {
        try {
            Initializer.initBufferPool(getApplicationContext());
            SdkLog.i(TAG, "Service connection requested for peer:" + peerAgent.getAgentId());
            AgentHandler agentHandler = this.mBackgroundWorker;
            if (agentHandler == null) {
                SdkLog.w(TAG, "requestServiceConection: mBackgroundWorker is null!");
                return;
            }
            Message messageObtainMessage = agentHandler.obtainMessage(7);
            messageObtainMessage.obj = peerAgent;
            this.mBackgroundWorker.sendMessage(messageObtainMessage);
        } catch (SdkUnsupportedException e) {
            SdkLog.e(TAG, "exception: " + e.getMessage());
            handleError(20002, peerAgent);
        }
    }

    public boolean runOnBackgroundThread(Runnable runnable) {
        return this.mBackgroundWorker.post(runnable);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class ConnectionCallback implements BaseSocket.b {
        private ConnectionCallback() {
        }

        @Override // com.heytap.accessory.BaseSocket.b
        public final void a(PeerAgent peerAgent, int i) {
            BaseJobAgent baseJobAgent = BaseJobAgent.this;
            if (i == 20001) {
                SdkLog.w(BaseJobAgent.TAG, "Framework disconnected during connection process!");
                baseJobAgent.handleError(i, peerAgent);
                return;
            }
            AgentHandler agentHandler = baseJobAgent.mBackgroundWorker;
            if (agentHandler == null) {
                SdkLog.w(BaseJobAgent.TAG, "onConnectionFailure: mBackgroundWorker is null!");
                return;
            }
            if (i == BaseJobAgent.CONNECTION_FAILURE_LOCAL_AGENT_NOT_FOUND) {
                baseJobAgent.mBackgroundWorker.sendMessage(agentHandler.obtainMessage(1));
                i = 10008;
            }
            SdkLog.e(BaseJobAgent.TAG, "Connection attempt failed wih peer:" + peerAgent.getAgentId() + " reason:" + i);
            Message messageObtainMessage = baseJobAgent.mBackgroundWorker.obtainMessage(13);
            messageObtainMessage.arg1 = i;
            messageObtainMessage.obj = peerAgent;
            baseJobAgent.mBackgroundWorker.sendMessage(messageObtainMessage);
        }

        public /* synthetic */ ConnectionCallback(BaseJobAgent baseJobAgent, int i) {
            this();
        }

        @Override // com.heytap.accessory.BaseSocket.b
        public final void a(PeerAgent peerAgent, BaseSocket baseSocket) {
            BaseJobAgent baseJobAgent = BaseJobAgent.this;
            baseJobAgent.mSuccessfulConnections.add(baseSocket);
            SdkLog.i(BaseJobAgent.TAG, "Connection success with peer:" + peerAgent.getAgentId());
            baseJobAgent.onServiceConnectionResponse(peerAgent, baseSocket, 0);
            baseJobAgent.handleServiceConnectionErrorCode(0);
        }
    }

    public void handleConnectionRequest(Intent intent) {
        Message messageObtainMessage = this.mBackgroundWorker.obtainMessage();
        messageObtainMessage.what = 5;
        messageObtainMessage.obj = intent;
        this.mBackgroundWorker.sendMessage(messageObtainMessage);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(21)
    public void notifyConnectionRequest(PersistableBundle persistableBundle) {
        if (persistableBundle == null) {
            SdkLog.e(TAG, "Invalid service connection indication.Intent:null.Ignoring reqeuset");
            return;
        }
        long j = persistableBundle.getLong("transactionId", 0L);
        String[] stringArray = persistableBundle.getStringArray("peerAgent");
        if (stringArray == null) {
            SdkLog.e(TAG, "Invalid initiator peer agent. Ignoring connection request");
        } else {
            notifyConnectionRequest(j, persistableBundle.getString(AFConstants.EXTRA_AGENT_ID), new PeerAgent((List<String>) Arrays.asList(stringArray)));
        }
    }

    public BaseJobAgent(String str, Context context) {
        if (INSTANCE_LOCK.isHeldByCurrentThread()) {
            this.mName = str;
            this.mContext = context;
            initializeAgent();
            return;
        }
        Path$$ExternalSyntheticBUOutline0.m(Bundler$$ExternalSyntheticOutline0.m("Constructor should not be called for initializing ", str, ". Call requestAgent API instead"));
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyConnectionRequest(Intent intent) {
        if (intent == null) {
            SdkLog.e(TAG, "Invalid service connection indication.Intent:null.Ignoring reqeuset");
            return;
        }
        notifyConnectionRequest(intent.getLongExtra("transactionId", 0L), intent.getStringExtra(AFConstants.EXTRA_AGENT_ID), (PeerAgent) intent.getParcelableExtra("peerAgent"));
    }
}
