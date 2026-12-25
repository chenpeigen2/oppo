package com.heytap.accessory.stream;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import androidx.activity.result.ActivityResultRegistry$$ExternalSyntheticOutline0;
import com.heytap.accessory.BaseAgent;
import com.heytap.accessory.BaseAgent$$ExternalSyntheticOutline0;
import com.heytap.accessory.BaseJobAgent;
import com.heytap.accessory.bean.GeneralException;
import com.heytap.accessory.bean.PeerAgent;
import com.heytap.accessory.bean.UnSupportException;
import com.heytap.accessory.constant.AFConstants;
import com.heytap.accessory.core.IStreamManager;
import com.heytap.accessory.logging.SdkLog;
import com.heytap.accessory.stream.StreamTransferManager;
import com.heytap.accessory.stream.model.CallingAgentInfo;
import com.heytap.accessory.stream.utils.StreamUtils;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.InputStream;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import okio.Path$$ExternalSyntheticBUOutline0;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class StreamTransfer {
    public static final String ACTION_STREAM_TRANSFER_REQUESTED = "com.heytap.accessory.streamconnection";
    public static final int ERROR_CANCEL_ACC_SLEEPING = 17;
    public static final int ERROR_CHANNEL_IO = 1;
    public static final int ERROR_COMMAND_DROPPED = 3;
    public static final int ERROR_CONNECTION_LOST = 5;
    public static final int ERROR_FATAL = 20001;
    public static final int ERROR_FILE_IO = 2;
    public static final int ERROR_NONE = 0;
    public static final int ERROR_NOT_SUPPORTED = 12;
    public static final int ERROR_PEER_AGENT_BUSY = 8;
    public static final int ERROR_PEER_AGENT_NO_RESPONSE = 4;
    public static final int ERROR_PEER_AGENT_REJECTED = 9;
    public static final int ERROR_RECEIVER_MEMORY_LACKING = 15;
    public static final int ERROR_RECEIVER_WAIT_TILL_TIMEOUT = 16;
    public static final int ERROR_REQUEST_NOT_QUEUED = -1;
    public static final int ERROR_SPACE_NOT_AVAILABLE = 11;
    public static final int ERROR_TRANSACTION_NOT_FOUND = 13;
    public static final String RECEIVE_PFD = "receivePfd";
    private static final int ST_CANCEL_TRANS_ID = -1;
    private static final int ST_DEFAULT_CONNECTION_ID = 0;
    private static final int ST_DEFAULT_TRANS_ID = 0;
    private static final String TAG = "StreamTransfer";
    private String mAgentName;
    private Object mCallingAgent;
    private CallingAgentInfo mCallingAgentInfo;
    private Context mContext;
    private EventListener mEventListener;
    private c mHandler;
    private b mLocalCallback;
    private HandlerThread mStreamTransferHandlerThread;
    private final StreamTransferManager mStreamTransferManager;
    private ConcurrentHashMap<Long, ConcurrentHashMap<Integer, CallingAgentInfo.TransactionDetails>> mTransactionsMap;
    private final ConcurrentHashMap<Long, ConcurrentHashMap<Integer, Boolean>> mTransferRequestMap;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface EventListener {
        void onCancelAllCompleted(int i, int i2);

        void onStreamReceived(long j, int i, InputStream inputStream);

        void onTransferCompleted(long j, int i, int i2);

        void onTransferRequested(long j, int i, int i2);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class a implements b {
        public /* synthetic */ StreamTransfer a;

        public final void a(int i, int[] iArr) {
            CallingAgentInfo.TransactionDetails transactionDetails;
            StreamTransfer streamTransfer = this.a;
            for (int i2 : iArr) {
                for (Long l : streamTransfer.mTransactionsMap.keySet()) {
                    l.getClass();
                    ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) streamTransfer.mTransactionsMap.get(l);
                    if (concurrentHashMap != null && (transactionDetails = (CallingAgentInfo.TransactionDetails) concurrentHashMap.get(Integer.valueOf(i2))) != null) {
                        streamTransfer.removeTransactionByTransId(transactionDetails.mTransactionId);
                    }
                }
            }
            EventListener eventListener = streamTransfer.mEventListener;
            if (eventListener != null) {
                streamTransfer.handleOnCancelAllCompletedErrorCode(i);
                eventListener.onCancelAllCompleted(-1, i);
            }
        }

        public final void onTransferCompleted(long j, int i, int i2) {
            StreamTransfer streamTransfer = this.a;
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) streamTransfer.mTransactionsMap.get(0L);
            if (concurrentHashMap == null && (concurrentHashMap = (ConcurrentHashMap) streamTransfer.mTransactionsMap.get(Long.valueOf(j))) == null) {
                SdkLog.e(StreamTransfer.TAG, "connectionId =" + j + "not exits");
                return;
            }
            if (((CallingAgentInfo.TransactionDetails) concurrentHashMap.get(Integer.valueOf(i))) == null) {
                SdkLog.w(StreamTransfer.TAG, "[StreamTransfer]txId:" + i + " not exist");
                return;
            }
            streamTransfer.handleOnTransferCompletedErrorCode(i2);
            streamTransfer.mEventListener.onTransferCompleted(j, i, i2);
            streamTransfer.removeTransaction(j, i);
            streamTransfer.removeTransactionRequest(j, i);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface b {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class c extends Handler {
    }

    public StreamTransfer(Object obj, Context context, EventListener eventListener) {
        this.mTransferRequestMap = new ConcurrentHashMap<>();
        this.mTransactionsMap = new ConcurrentHashMap<>();
        a aVar = new a();
        aVar.a = this;
        VarHandle.storeStoreFence();
        this.mLocalCallback = aVar;
        if (obj == null || eventListener == null) {
            Path$$ExternalSyntheticBUOutline0.m("StreamEventCallback parameter cannot be null");
            throw null;
        }
        this.mCallingAgent = obj;
        this.mContext = context;
        this.mAgentName = obj.getClass().getName();
        this.mEventListener = eventListener;
        SdkLog.d(TAG, "new StreamTransfer: " + this.mAgentName + ", hashcode:" + hashCode());
        StreamInitializer.initialize(this.mContext);
        Context context2 = this.mContext;
        if (StreamTransferManager.h == null) {
            synchronized (StreamTransferManager.class) {
                try {
                    if (StreamTransferManager.h == null) {
                        StreamTransferManager streamTransferManager = new StreamTransferManager();
                        StreamTransferManager.a aVar2 = new StreamTransferManager.a();
                        aVar2.a = streamTransferManager;
                        VarHandle.storeStoreFence();
                        streamTransferManager.c = aVar2;
                        StreamTransferManager.h = streamTransferManager;
                        StreamTransferManager.h.b = context2;
                    }
                } finally {
                }
            }
        }
        this.mStreamTransferManager = StreamTransferManager.h;
        if (register()) {
            return;
        }
        SdkLog.d(TAG, "Agent already registered");
        CallingAgentInfo callingAgentInfo = (CallingAgentInfo) StreamTransferManager.e.get(this.mAgentName);
        this.mCallingAgentInfo = callingAgentInfo;
        if (callingAgentInfo != null) {
            this.mStreamTransferHandlerThread = callingAgentInfo.getHandlerThread();
            this.mHandler = (c) this.mCallingAgentInfo.getHandler();
            this.mTransactionsMap = this.mCallingAgentInfo.getTransactionsMap();
            this.mCallingAgentInfo.setEventListener(this.mEventListener);
            this.mCallingAgentInfo.setLocalCallback(this.mLocalCallback);
        }
    }

    private boolean checkReceiveParams(long j, int i) {
        if (!containsTransactionKey(j, i)) {
            return true;
        }
        SdkLog.d(TAG, "transactionId already exist");
        return false;
    }

    private boolean checkStreamUnSupport(PeerAgent peerAgent) {
        return peerAgent == null || peerAgent.getAccessory() == null || !peerAgent.getAccessory().supportStream();
    }

    private synchronized boolean containsTransactionKey(long j, int i) {
        ConcurrentHashMap<Long, ConcurrentHashMap<Integer, CallingAgentInfo.TransactionDetails>> concurrentHashMap;
        ConcurrentHashMap<Integer, CallingAgentInfo.TransactionDetails> concurrentHashMap2;
        concurrentHashMap = this.mTransactionsMap;
        return (concurrentHashMap == null || (concurrentHashMap2 = concurrentHashMap.get(Long.valueOf(j))) == null) ? false : concurrentHashMap2.containsKey(Integer.valueOf(i));
    }

    private synchronized boolean containsTransactionRequestKey(long j, int i) {
        boolean zContainsKey;
        try {
            ConcurrentHashMap<Integer, Boolean> concurrentHashMap = this.mTransferRequestMap.get(Long.valueOf(j));
            if (concurrentHashMap != null) {
                zContainsKey = concurrentHashMap.containsKey(Integer.valueOf(i));
            } else {
                SdkLog.e(TAG + hashCode(), "mTransferRequestMap not contains connectionId:" + j + ",transactionId:" + i);
                zContainsKey = false;
            }
        } catch (Throwable th) {
            throw th;
        }
        return zContainsKey;
    }

    private synchronized CallingAgentInfo.TransactionDetails getTransaction(long j, int i) {
        ConcurrentHashMap<Long, ConcurrentHashMap<Integer, CallingAgentInfo.TransactionDetails>> concurrentHashMap;
        ConcurrentHashMap<Integer, CallingAgentInfo.TransactionDetails> concurrentHashMap2;
        concurrentHashMap = this.mTransactionsMap;
        return (concurrentHashMap == null || (concurrentHashMap2 = concurrentHashMap.get(Long.valueOf(j))) == null) ? null : concurrentHashMap2.get(Integer.valueOf(i));
    }

    private synchronized boolean getTransactionRequestState(long j, int i) {
        ConcurrentHashMap<Integer, Boolean> concurrentHashMap = this.mTransferRequestMap.get(Long.valueOf(j));
        boolean z = false;
        if (concurrentHashMap == null) {
            return false;
        }
        Boolean bool = concurrentHashMap.get(Integer.valueOf(i));
        if (bool != null) {
            if (bool.booleanValue()) {
                z = true;
            }
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleOnCancelAllCompletedErrorCode(int i) {
        if (i == 12) {
            SdkLog.i(TAG, "onCancelAllCompleted() -> ERROR_NOT_SUPPORTED");
            return;
        }
        if (i == 13) {
            SdkLog.i(TAG, "onCancelAllCompleted() -> ERROR_TRANSACTION_NOT_FOUND");
        } else if (i != 17) {
            BaseAgent$$ExternalSyntheticOutline0.m(i, "onCancelAllCompleted() error_code: ", TAG);
        } else {
            SdkLog.i(TAG, "onCancelAllCompleted() -> ERROR_CANCEL_ACC_SLEEPING");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleOnTransferCompletedErrorCode(int i) {
        if (i == 8) {
            SdkLog.i(TAG, "onTransferCompleted() -> ERROR_PEER_AGENT_BUSY");
            return;
        }
        if (i == 9) {
            SdkLog.i(TAG, "onTransferCompleted() -> ERROR_PEER_AGENT_REJECTED");
            return;
        }
        if (i == 15) {
            SdkLog.i(TAG, "onTransferCompleted() -> ERROR_RECEIVER_MEMORY_LACKING");
            return;
        }
        if (i == 16) {
            SdkLog.i(TAG, "onTransferCompleted() -> ERROR_RECEIVER_WAIT_TILL_TIMEOUT");
            return;
        }
        if (i == 20001) {
            SdkLog.i(TAG, "onTransferCompleted() -> ERROR_FATAL");
            return;
        }
        switch (i) {
            case -1:
                SdkLog.i(TAG, "onTransferCompleted() -> ERROR_REQUEST_NOT_QUEUED");
                break;
            case 0:
                SdkLog.i(TAG, "onTransferCompleted() -> ERROR_NONE");
                break;
            case 1:
                SdkLog.i(TAG, "onTransferCompleted() -> ERROR_CHANNEL_IO");
                break;
            case 2:
                SdkLog.i(TAG, "onTransferCompleted() -> ERROR_FILE_IO");
                break;
            case 3:
                SdkLog.i(TAG, "onTransferCompleted() -> ERROR_COMMAND_DROPPED");
                break;
            case 4:
                SdkLog.i(TAG, "onTransferCompleted() -> ERROR_PEER_AGENT_NO_RESPONSE");
                break;
            case 5:
                SdkLog.i(TAG, "onTransferCompleted() -> ERROR_CONNECTION_LOST");
                break;
            default:
                BaseAgent$$ExternalSyntheticOutline0.m(i, "onTransferCompleted() error_code: ", TAG);
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$cancelAll$2(String str) {
        try {
            synchronized (this) {
                try {
                    int iA = this.mStreamTransferManager.a(str);
                    EventListener eventListener = this.mEventListener;
                    if (eventListener == null) {
                        SdkLog.w(TAG, "[cancelAll] listener is null.");
                        return;
                    }
                    SdkLog.d(TAG, "[cancelAll] cancel status " + iA);
                    if (iA == 0) {
                        handleOnCancelAllCompletedErrorCode(12);
                        eventListener.onCancelAllCompleted(-1, 12);
                    } else if (iA == 13) {
                        handleOnCancelAllCompletedErrorCode(13);
                        eventListener.onCancelAllCompleted(-1, 13);
                    } else if (iA == 17) {
                        handleOnCancelAllCompletedErrorCode(17);
                        eventListener.onCancelAllCompleted(-1, 17);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Exception e) {
            SdkLog.e(TAG, "[cancelAll]", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$informIncomingSTRequest$4(int i, long j, CallingAgentInfo callingAgentInfo, int i2) {
        this.mStreamTransferManager.a(this.mLocalCallback, i);
        putTransactionRequest(j, i, true);
        callingAgentInfo.getEventListener().onTransferRequested(j, i2, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$receive$0(long j, int i) throws Throwable {
        long j2;
        int i2;
        EventListener eventListener;
        try {
            j2 = j;
            i2 = i;
            try {
                try {
                    ParcelFileDescriptor parcelFileDescriptorA = this.mStreamTransferManager.a(this.mLocalCallback, j2, i2, true);
                    if (parcelFileDescriptorA != null && (eventListener = this.mEventListener) != null) {
                        eventListener.onStreamReceived(j2, i2, new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptorA));
                    }
                    putTransactionRequest(j2, i2, false);
                } catch (Exception e) {
                    e = e;
                    SdkLog.e(TAG, "receive ex:" + e);
                    putTransactionRequest(j2, i2, false);
                }
            } catch (Throwable th) {
                th = th;
                Throwable th2 = th;
                putTransactionRequest(j2, i2, false);
                throw th2;
            }
        } catch (Exception e2) {
            e = e2;
            j2 = j;
            i2 = i;
        } catch (Throwable th3) {
            th = th3;
            j2 = j;
            i2 = i;
            Throwable th22 = th;
            putTransactionRequest(j2, i2, false);
            throw th22;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$register$3() {
        try {
            this.mStreamTransferManager.e();
        } catch (GeneralException e) {
            SdkLog.e(TAG, "register ex:" + e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$reject$1(long j, int i) {
        this.mStreamTransferManager.a(null, j, i, false);
    }

    private synchronized void putTransaction(long j, int i, CallingAgentInfo.TransactionDetails transactionDetails) {
        try {
            SdkLog.i(TAG + hashCode(), "putTransaction: connectionId:" + j + ",transactionId:" + i);
            ConcurrentHashMap<Long, ConcurrentHashMap<Integer, CallingAgentInfo.TransactionDetails>> concurrentHashMap = this.mTransactionsMap;
            if (concurrentHashMap != null) {
                ConcurrentHashMap<Integer, CallingAgentInfo.TransactionDetails> concurrentHashMap2 = concurrentHashMap.get(Long.valueOf(j));
                if (concurrentHashMap2 == null) {
                    concurrentHashMap2 = new ConcurrentHashMap<>();
                    this.mTransactionsMap.put(Long.valueOf(j), concurrentHashMap2);
                }
                if (transactionDetails != null) {
                    concurrentHashMap2.put(Integer.valueOf(i), transactionDetails);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private synchronized void putTransactionRequest(long j, int i, boolean z) {
        try {
            ConcurrentHashMap<Integer, Boolean> concurrentHashMap = this.mTransferRequestMap.get(Long.valueOf(j));
            if (concurrentHashMap == null) {
                concurrentHashMap = new ConcurrentHashMap<>();
            }
            concurrentHashMap.put(Integer.valueOf(i), Boolean.valueOf(z));
            this.mTransferRequestMap.put(Long.valueOf(j), concurrentHashMap);
            SdkLog.d(TAG + hashCode(), "putTransactionRequest connectionId: " + j + " ,transactionId: " + i + " , " + z + " , " + getTransactionRequestState(j, i));
        } catch (Throwable th) {
            throw th;
        }
    }

    private boolean register() {
        StreamTransferManager streamTransferManager = this.mStreamTransferManager;
        String str = this.mAgentName;
        streamTransferManager.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) StreamTransferManager.f;
        if (!copyOnWriteArrayList.contains(str)) {
            copyOnWriteArrayList.add(str);
        }
        StreamTransferManager.g.put(str, this);
        SdkLog.i("StreamTransferManager", "register agent in map,agentName:" + str + ",streamTransfer:" + hashCode());
        HandlerThread handlerThread = new HandlerThread("StreamTransferHandlerThread");
        this.mStreamTransferHandlerThread = handlerThread;
        handlerThread.start();
        SdkLog.d(TAG, "StreamTransferHandlerThread started");
        Looper looper = this.mStreamTransferHandlerThread.getLooper();
        if (looper != null) {
            this.mHandler = new c(looper);
        }
        if (this.mHandler == null) {
            return false;
        }
        ConcurrentHashMap<Long, ConcurrentHashMap<Integer, CallingAgentInfo.TransactionDetails>> concurrentHashMap = new ConcurrentHashMap<>();
        this.mTransactionsMap = concurrentHashMap;
        EventListener eventListener = this.mEventListener;
        HandlerThread handlerThread2 = this.mStreamTransferHandlerThread;
        c cVar = this.mHandler;
        b bVar = this.mLocalCallback;
        CallingAgentInfo callingAgentInfo = new CallingAgentInfo();
        callingAgentInfo.a = eventListener;
        callingAgentInfo.c = handlerThread2;
        callingAgentInfo.d = cVar;
        callingAgentInfo.e = concurrentHashMap;
        callingAgentInfo.b = bVar;
        this.mCallingAgentInfo = callingAgentInfo;
        StreamTransferManager.e.put(this.mAgentName, callingAgentInfo);
        c cVar2 = this.mHandler;
        StreamTransfer$$ExternalSyntheticLambda4 streamTransfer$$ExternalSyntheticLambda4 = new StreamTransfer$$ExternalSyntheticLambda4();
        streamTransfer$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        cVar2.post(streamTransfer$$ExternalSyntheticLambda4);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void removeTransaction(long j, int i) {
        ConcurrentHashMap<Integer, CallingAgentInfo.TransactionDetails> concurrentHashMap;
        ConcurrentHashMap<Long, ConcurrentHashMap<Integer, CallingAgentInfo.TransactionDetails>> concurrentHashMap2 = this.mTransactionsMap;
        if (concurrentHashMap2 != null && (concurrentHashMap = concurrentHashMap2.get(Long.valueOf(j))) != null) {
            concurrentHashMap.remove(Integer.valueOf(i));
            if (concurrentHashMap.isEmpty()) {
                SdkLog.i(TAG, "removeTransaction:" + j + " " + i);
                this.mTransactionsMap.remove(Long.valueOf(j));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void removeTransactionByTransId(int i) {
        ConcurrentHashMap<Long, ConcurrentHashMap<Integer, CallingAgentInfo.TransactionDetails>> concurrentHashMap = this.mTransactionsMap;
        if (concurrentHashMap != null) {
            Iterator<Long> it = concurrentHashMap.keySet().iterator();
            while (it.hasNext()) {
                removeTransaction(it.next().longValue(), i);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void removeTransactionRequest(long j, int i) {
        ConcurrentHashMap<Integer, Boolean> concurrentHashMap = this.mTransferRequestMap.get(Long.valueOf(j));
        if (concurrentHashMap != null) {
            concurrentHashMap.remove(Integer.valueOf(i));
            if (concurrentHashMap.isEmpty()) {
                this.mTransferRequestMap.remove(Long.valueOf(j));
            }
        }
    }

    private int send(PeerAgent peerAgent, InputStream inputStream, FileDescriptor fileDescriptor) {
        int iA = -1;
        if (validateParam(peerAgent)) {
            if (StreamInitializer.getStreamMsgPackageName(this.mContext) != null && inputStream == null && fileDescriptor == null) {
                SdkLog.e(TAG, "input source is wrong!!");
                return -1;
            }
            CallingAgentInfo.TransactionDetails transactionDetails = new CallingAgentInfo.TransactionDetails();
            StreamTransferManager streamTransferManager = this.mStreamTransferManager;
            Context context = this.mContext;
            if (inputStream == null) {
                String str = this.mAgentName;
                b bVar = this.mLocalCallback;
                streamTransferManager.getClass();
                try {
                    iA = streamTransferManager.a(context, str, bVar, peerAgent, ParcelFileDescriptor.dup(fileDescriptor));
                } catch (IOException e) {
                    e.printStackTrace();
                }
            } else {
                String str2 = this.mAgentName;
                b bVar2 = this.mLocalCallback;
                streamTransferManager.getClass();
                try {
                    iA = streamTransferManager.a(context, str2, bVar2, peerAgent, StreamUtils.pipeFrom(inputStream, peerAgent.getAccessory().getTransportType()));
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
            }
            SdkLog.d(TAG, "received tx from STCore" + iA);
            transactionDetails.mTransactionId = iA;
            putTransaction(0L, iA, transactionDetails);
        }
        return iA;
    }

    private boolean validateParam(PeerAgent peerAgent) throws UnSupportException {
        if (checkStreamUnSupport(peerAgent)) {
            throw new UnSupportException("the peer agent doesn't support the stream feature, please check");
        }
        Object obj = this.mCallingAgent;
        if (obj == null || this.mEventListener == null) {
            SdkLog.e(TAG, "Using invalid instance of StreamTransfer, Please re-register.");
            return false;
        }
        if (obj instanceof BaseJobAgent) {
            if (!((BaseJobAgent) obj).getSuccessfulConnections().isEmpty()) {
                return true;
            }
            SdkLog.e(TAG, "current baseJobAgent has not setup service connection, please connect service first");
            return false;
        }
        if (!(obj instanceof BaseAgent) || !((BaseAgent) obj).getSuccessfulConnections().isEmpty()) {
            return true;
        }
        SdkLog.e(TAG, "current baseAgent has not setup service connection, please connect service first");
        return false;
    }

    public void cancel(long j, int i) throws JSONException {
        if (this.mCallingAgent == null || this.mEventListener == null) {
            SdkLog.d(TAG, "Using invalid instance of StreamTransfer(). Please re-register.");
            return;
        }
        if (!containsTransactionKey(j, i)) {
            SdkLog.e(TAG, "Wrong transaction id used for cancel");
            return;
        }
        CallingAgentInfo.TransactionDetails transaction = getTransaction(j, i);
        if (transaction == null) {
            SdkLog.d(TAG, "cancelStream aborted because service connection or transaction already closed.");
            return;
        }
        int i2 = transaction.mTransactionId;
        if (i2 == 0) {
            transaction.mTransactionId = -1;
            SdkLog.d(TAG, "Cancel called before transaction id is genereated" + i);
            return;
        }
        if (i2 == -1) {
            SdkLog.d(TAG, "Cancel called again before transaction id is genereated" + i);
            return;
        }
        StreamTransferManager streamTransferManager = this.mStreamTransferManager;
        streamTransferManager.getClass();
        try {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(AFConstants.EXTRA_CONNECTION_ID, j);
                jSONObject.put("TransactionId", i2);
                IStreamManager iStreamManager = streamTransferManager.a;
                if (iStreamManager != null) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("OpCode", 3);
                    jSONObject2.put("Parameters", jSONObject);
                    iStreamManager.sendCommand(jSONObject2.toString(), new Bundle());
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
        } catch (RemoteException e2) {
            e2.printStackTrace();
        }
    }

    public void cancelAll() {
        SdkLog.d(TAG, "[StreamTransfer] cancelAll Stream");
        if (this.mCallingAgent == null || this.mEventListener == null) {
            SdkLog.d(TAG, "[cancelAll] Using invalid instance of Please re-register.");
            return;
        }
        String string = this.mContext.createDeviceProtectedStorageContext().getSharedPreferences("AccessoryPreferences", 0).getString(this.mAgentName, null);
        if (string == null) {
            SdkLog.e(TAG, "[cancelAll] Your service was not found. Please check your service config");
            return;
        }
        c cVar = this.mHandler;
        StreamTransfer$$ExternalSyntheticLambda3 streamTransfer$$ExternalSyntheticLambda3 = new StreamTransfer$$ExternalSyntheticLambda3();
        streamTransfer$$ExternalSyntheticLambda3.f$0 = this;
        streamTransfer$$ExternalSyntheticLambda3.f$1 = string;
        VarHandle.storeStoreFence();
        cVar.post(streamTransfer$$ExternalSyntheticLambda3);
    }

    public void close() {
        if (this.mCallingAgent == null || this.mEventListener == null) {
            SdkLog.d(TAG, "Using invalid instance of StreamTransfer(). Please re-register.");
            return;
        }
        SdkLog.d(TAG, "stopStreamTransferService() called by : " + this.mAgentName);
        cancelAll();
        String str = this.mAgentName;
        this.mStreamTransferManager.getClass();
        SdkLog.i("StreamTransferManager", "unregister: remove agent in map:" + str);
        StreamTransferManager.g.remove(str);
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) StreamTransferManager.f;
        copyOnWriteArrayList.remove(str);
        if (StreamTransferManager.h == null) {
            SdkLog.e("StreamTransferManager", "FT already unbound for this package. Please check whether the calling agent was registered");
        } else if (copyOnWriteArrayList.isEmpty()) {
            try {
                StreamTransferManager.h.b.unbindService(StreamTransferManager.h.c);
                StreamTransferManager.h.a = null;
            } catch (Exception e) {
                SdkLog.e("StreamTransferManager", "unbindService failed，error:" + e);
            }
            StreamTransferManager.i = false;
            StreamTransferManager.b bVar = StreamTransferManager.j;
            if (bVar != null) {
                bVar.getLooper().quit();
                StreamTransferManager.j = null;
            }
            SdkLog.d("StreamTransferManager", "Stream transfer service disconnected");
        } else {
            SdkLog.e("StreamTransferManager", "Other applications are still using this FT binding");
        }
        ConcurrentHashMap<Long, ConcurrentHashMap<Integer, CallingAgentInfo.TransactionDetails>> concurrentHashMap = this.mTransactionsMap;
        if (concurrentHashMap != null) {
            concurrentHashMap.clear();
        }
        c cVar = this.mHandler;
        if (cVar != null) {
            cVar.removeCallbacksAndMessages(null);
            this.mHandler.getLooper().quit();
        }
    }

    public void informIncomingSTRequest(Context context, Intent intent) throws NumberFormatException {
        int intExtra = intent.getIntExtra("transId", -1);
        String stringExtra = intent.getStringExtra("agentClass");
        long longExtra = intent.getLongExtra(AFConstants.EXTRA_CONNECTION_ID, 0L);
        int i = Integer.parseInt(intent.getStringExtra("contId"));
        if (stringExtra == null) {
            stringExtra = this.mContext.createDeviceProtectedStorageContext().getSharedPreferences("AccessoryPreferences", 0).getString(intent.getStringExtra("peerId"), null);
        }
        StringBuilder sbM = ActivityResultRegistry$$ExternalSyntheticOutline0.m("class now:", stringExtra, " , ");
        sbM.append(hashCode());
        SdkLog.d(TAG, sbM.toString());
        if (stringExtra == null) {
            SdkLog.e(TAG, "Target agent was cleared. Re-registering");
            String packageName = context.getPackageName();
            Intent intent2 = new Intent(BaseJobAgent.ACTION_REGISTRATION_REQUIRED);
            intent2.setPackage(packageName);
            intent2.addFlags(32);
            intent2.addFlags(536870912);
            context.sendBroadcast(intent2);
            return;
        }
        if (this.mCallingAgent == null) {
            SdkLog.e(TAG, "Calling agent was cleared");
            return;
        }
        if (!stringExtra.equalsIgnoreCase(this.mAgentName)) {
            SdkLog.e(TAG, "Class name not matched with " + this.mAgentName);
            return;
        }
        CallingAgentInfo callingAgentInfo = (CallingAgentInfo) StreamTransferManager.e.get(stringExtra);
        if (callingAgentInfo == null) {
            SdkLog.e(TAG, "AgentInfo is NULL! Re-Registering");
            register();
            informIncomingSTRequest(context, intent);
            return;
        }
        if (callingAgentInfo.getEventListener() == null) {
            SdkLog.e(TAG, "callback is not registered for ".concat(stringExtra));
            return;
        }
        SdkLog.d(TAG, "Informsing app of incoming stream transfer request on registered callback-tid: " + intExtra);
        c cVar = this.mHandler;
        StreamTransfer$$ExternalSyntheticLambda2 streamTransfer$$ExternalSyntheticLambda2 = new StreamTransfer$$ExternalSyntheticLambda2();
        streamTransfer$$ExternalSyntheticLambda2.f$0 = this;
        streamTransfer$$ExternalSyntheticLambda2.f$1 = intExtra;
        streamTransfer$$ExternalSyntheticLambda2.f$2 = longExtra;
        streamTransfer$$ExternalSyntheticLambda2.f$3 = callingAgentInfo;
        streamTransfer$$ExternalSyntheticLambda2.f$4 = i;
        VarHandle.storeStoreFence();
        cVar.post(streamTransfer$$ExternalSyntheticLambda2);
    }

    public void receive(long j, int i) {
        SdkLog.i(TAG, "receive task connectionId: " + j + " ,transactionId:" + i + ",hashCode:, " + hashCode());
        int i2 = 0;
        if (this.mCallingAgent == null || this.mEventListener == null) {
            SdkLog.d(TAG, "Using invalid instance of StreamTransfer(). Please re-register.");
            putTransactionRequest(j, i, false);
            return;
        }
        if (!checkReceiveParams(j, i) || !containsTransactionRequestKey(j, i)) {
            SdkLog.d(TAG, "TransactionId: Given[" + i + "] not exist");
            putTransactionRequest(j, i, false);
            Path$$ExternalSyntheticBUOutline0.m("Wrong filepath or transaction id used");
            return;
        }
        CallingAgentInfo.TransactionDetails transactionDetails = new CallingAgentInfo.TransactionDetails();
        transactionDetails.mConnectionId = j;
        transactionDetails.mTransactionId = i;
        putTransaction(j, i, transactionDetails);
        StreamInitializer.getStreamMsgPackageName(this.mContext);
        c cVar = this.mHandler;
        StreamTransfer$$ExternalSyntheticLambda0 streamTransfer$$ExternalSyntheticLambda0 = new StreamTransfer$$ExternalSyntheticLambda0(i2);
        streamTransfer$$ExternalSyntheticLambda0.f$0 = this;
        streamTransfer$$ExternalSyntheticLambda0.f$1 = j;
        streamTransfer$$ExternalSyntheticLambda0.f$2 = i;
        VarHandle.storeStoreFence();
        cVar.post(streamTransfer$$ExternalSyntheticLambda0);
    }

    public void reject(long j, int i) {
        if (this.mCallingAgent == null || this.mEventListener == null) {
            SdkLog.d(TAG, "Using invalid instance of StreamTransfer(). Please re-register.");
            return;
        }
        if (!checkReceiveParams(j, i) || !containsTransactionRequestKey(j, i)) {
            Path$$ExternalSyntheticBUOutline0.m("Wrong transaction id used in reject()");
            return;
        }
        removeTransaction(j, i);
        c cVar = this.mHandler;
        StreamTransfer$$ExternalSyntheticLambda0 streamTransfer$$ExternalSyntheticLambda0 = new StreamTransfer$$ExternalSyntheticLambda0(1);
        streamTransfer$$ExternalSyntheticLambda0.f$0 = this;
        streamTransfer$$ExternalSyntheticLambda0.f$1 = j;
        streamTransfer$$ExternalSyntheticLambda0.f$2 = i;
        VarHandle.storeStoreFence();
        cVar.post(streamTransfer$$ExternalSyntheticLambda0);
    }

    @Deprecated
    public int send(PeerAgent peerAgent, FileDescriptor fileDescriptor, int i) {
        return send(peerAgent, (InputStream) null, fileDescriptor);
    }

    public int send(PeerAgent peerAgent, InputStream inputStream) {
        return send(peerAgent, inputStream, (FileDescriptor) null);
    }

    public int send(PeerAgent peerAgent, FileDescriptor fileDescriptor) {
        return send(peerAgent, (InputStream) null, fileDescriptor);
    }

    @Deprecated
    public int send(PeerAgent peerAgent, InputStream inputStream, int i) {
        return send(peerAgent, inputStream, (FileDescriptor) null);
    }

    public StreamTransfer(BaseJobAgent baseJobAgent, EventListener eventListener) {
        this(baseJobAgent, baseJobAgent.getApplicationContext(), eventListener);
    }

    public StreamTransfer(BaseAgent baseAgent, EventListener eventListener) {
        this(baseAgent, baseAgent.getApplicationContext(), eventListener);
    }
}
