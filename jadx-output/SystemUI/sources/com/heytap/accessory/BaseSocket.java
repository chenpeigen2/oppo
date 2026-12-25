package com.heytap.accessory;

import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.android.app.displaylib.PerDisplayInstanceRepositoryImpl$$ExternalSyntheticOutline0;
import com.heytap.accessory.api.IServiceChannelCallback;
import com.heytap.accessory.api.IServiceConnectionCallback;
import com.heytap.accessory.bean.GeneralException;
import com.heytap.accessory.bean.PeerAgent;
import com.heytap.accessory.bean.TrafficReport;
import com.heytap.accessory.bean.UnSupportException;
import com.heytap.accessory.constant.AFConstants;
import com.heytap.accessory.logging.SdkLog;
import com.heytap.accessory.utils.SdkConfig;
import com.heytap.accessory.utils.buffer.Buffer;
import com.heytap.accessory.utils.buffer.BufferException;
import com.heytap.accessory.utils.buffer.BufferPoolImpl;
import java.io.IOException;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class BaseSocket {
    public static final int CONNECTION_LOST_DEVICE_DETACHED = 1;
    public static final int CONNECTION_LOST_PEER_DISCONNECTED = 0;
    public static final int CONNECTION_LOST_RETRANSMISSION_FAILED = 2;
    public static final int CONNECTION_LOST_UNKNOWN_REASON = 3;
    private static final String DATA_KEY = "_";
    public static final int ERROR_CANCELLED = 20008;
    public static final int ERROR_CONNECTION_ALREADY_CLOSED = 20005;
    public static final int ERROR_FATAL = 20001;
    public static final int ERROR_INSUFFICIENT_CREDITS = 20011;
    public static final int ERROR_INTERNAL_ERROR = 20003;
    public static final int ERROR_INVALID_CHANNEL = 20006;
    public static final int ERROR_INVALID_PARAMS = 20002;
    public static final int ERROR_INVALID_SESSION = 20009;
    public static final int ERROR_PERR_PEER_STATE_UNAVAILABLE = 20010;
    public static final int ERROR_WRITE_TIMEOUT = 20007;
    public static final int SEND_SUCCESS = 0;
    private static final int SOCKET_CONNECTED = 1;
    private static final int SOCKET_DISCONNECTED = 2;
    private static final int SOCKET_FORCE_CLOSED = 3;
    private static final String TAG = "BaseSocket";
    private BaseAdapter mAdapter;
    private List<Long> mAvailableChannelIdList;
    private PeerAgent mConnectedPeer;
    private String mConnectionId;
    private b mConnectionStatusCallback;
    private int mIsConnected = 2;
    private c mSocketHandler;
    private Map<String, TrafficReport> mTrafficReportMap;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class ServiceChannelCallback extends IServiceChannelCallback.Stub {
        private ServiceChannelCallback() {
        }

        @Override // com.heytap.accessory.api.IServiceChannelCallback
        public void onError(Bundle bundle) {
            if (!bundle.containsKey(AFConstants.EXTRA_ERROR_CODE)) {
                SdkLog.w(BaseSocket.TAG, "onChannelError with no error code!");
                return;
            }
            Message messageObtainMessage = BaseSocket.this.mSocketHandler.obtainMessage(3);
            messageObtainMessage.arg1 = bundle.getInt(AFConstants.EXTRA_ERROR_CODE);
            BaseSocket.this.mSocketHandler.sendMessage(messageObtainMessage);
        }

        @Override // com.heytap.accessory.api.IServiceChannelCallback
        public void onRead(Bundle bundle) {
            long j = bundle.getLong(AFConstants.EXTRA_CHANNEL_ID);
            Message messageObtainMessage = BaseSocket.this.mSocketHandler.obtainMessage(2);
            messageObtainMessage.arg1 = (int) j;
            messageObtainMessage.obj = bundle;
            BaseSocket.this.mSocketHandler.sendMessage(messageObtainMessage);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class ServiceConnectionCallback extends IServiceConnectionCallback.Stub {
        private ServiceConnectionCallback() {
            SdkLog.d(BaseSocket.TAG, "ServiceConnectionCallback new");
        }

        @Override // com.heytap.accessory.api.IServiceConnectionCallback
        public void onConnectionLost(Bundle bundle) {
            if (!bundle.containsKey(AFConstants.EXTRA_ERROR_CODE)) {
                SdkLog.e(BaseSocket.TAG, "onConnectionLost with no error code!");
                return;
            }
            Bundle bundle2 = new Bundle();
            bundle2.putLong(AFConstants.EXTRA_CONNECTION_ID, bundle.getLong(AFConstants.EXTRA_CONNECTION_ID));
            Message messageObtainMessage = BaseSocket.this.mSocketHandler.obtainMessage(1);
            messageObtainMessage.arg1 = bundle.getInt(AFConstants.EXTRA_ERROR_CODE);
            messageObtainMessage.obj = bundle2;
            BaseSocket.this.mSocketHandler.sendMessage(messageObtainMessage);
        }

        @Override // com.heytap.accessory.api.IServiceConnectionCallback
        public void onConnectionResponse(Bundle bundle) {
            Message messageObtainMessage = BaseSocket.this.mSocketHandler.obtainMessage(4);
            messageObtainMessage.arg1 = bundle.getInt(AFConstants.EXTRA_ERROR_CODE, 10012);
            messageObtainMessage.obj = bundle.getString(AFConstants.EXTRA_CONNECTION_ID, null);
            messageObtainMessage.setData(bundle);
            BaseSocket.this.mSocketHandler.sendMessage(messageObtainMessage);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface b {
        void a(PeerAgent peerAgent, int i);

        void a(PeerAgent peerAgent, BaseSocket baseSocket);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class c extends Handler {
        public BaseSocket a;

        @Override // android.os.Handler
        public final synchronized void handleMessage(Message message) {
            try {
                int i = message.what;
                if (i == 1) {
                    Bundle bundle = (Bundle) message.obj;
                    if (bundle != null) {
                        this.a.handleConnectionLoss(bundle.getLong(AFConstants.EXTRA_CONNECTION_ID), message.arg1);
                    } else {
                        SdkLog.e(BaseSocket.TAG, "MESSAGE_SERVICE_CONNECTION_LOSS: (bundle==null)");
                        this.a.handleConnectionLoss(0L, message.arg1);
                    }
                } else if (i == 2) {
                    this.a.handleIncomingData(message.arg1, (Bundle) message.obj);
                } else if (i != 4) {
                    SdkLog.e(BaseSocket.TAG, "Invalid message: " + message.what);
                } else {
                    Bundle data = message.getData();
                    this.a.handleConnectionResponse((String) message.obj, data != null ? data.getLongArray(AFConstants.EXTRA_CHANNEL_ID) : null, message.arg1);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public BaseSocket(String str) {
    }

    private void cacheTrafficReport(String str, int i, TrafficReport trafficReport) {
        if (this.mTrafficReportMap == null) {
            this.mTrafficReportMap = new HashMap();
        }
        this.mTrafficReportMap.put(getDataKey(str, i), trafficReport);
    }

    private boolean checkCompressedUnSupport(PeerAgent peerAgent) {
        return peerAgent == null || peerAgent.getAccessory() == null || !peerAgent.getAccessory().supportCompression();
    }

    private void cleanupSocket() {
        this.mSocketHandler.removeCallbacksAndMessages(null);
        c cVar = this.mSocketHandler;
        synchronized (cVar) {
            cVar.getLooper().quit();
            cVar.a = null;
        }
        SdkLog.d(TAG, "SocketHandler quit");
        unbindTransferServiceWhenDisconnect();
    }

    private void dispatchDataToOAF(int i, byte[] bArr, int i2, boolean z, int i3, boolean z2) throws IOException {
        try {
            if (this.mIsConnected != 1) {
                SdkLog.w(TAG, "Data send failed, connection closed!");
                throw new IOException("Failed to send, connection closed!");
            }
            Buffer bufferObtain = BufferPoolImpl.obtain(SdkConfig.getFrameworkMaxHeaderLength() + bArr.length + i2 + SdkConfig.getFrameworkMaxFooterLength() + 24);
            bufferObtain.setOffset(SdkConfig.getFrameworkMaxHeaderLength());
            bufferObtain.extractFrom(bArr, bArr.length);
            int iSend = this.mAdapter.send(new com.heytap.accessory.c(this.mConnectedPeer, this.mConnectionId, i, bufferObtain.getBuffer(), z, bufferObtain.getPayloadLength(), bufferObtain.getOffset(), i3, z2));
            if (iSend != 0) {
                if (iSend == 20005) {
                    this.mIsConnected = 2;
                    SdkLog.e(TAG, "Write failed: Connection closed");
                    throw new IOException("Write failed:Connection already closed");
                }
                if (iSend == 20008) {
                    SdkLog.e(TAG, "write failed: user cancelled");
                    return;
                }
                if (iSend != 20006) {
                    if (iSend != 20007) {
                        return;
                    }
                    SdkLog.e(TAG, "Write failed: Timed out!");
                    close();
                    throw new IOException("Write failed: Timed out!");
                }
                SdkLog.e(TAG, "Write failed. Attempt to write on invalid channel:" + i);
                throw new IOException("Write failed. Attempt to write on invalid channel:" + i);
            }
        } catch (GeneralException e) {
            SdkLog.e(TAG, "Send failed!", e);
            throw new IOException("Send Failed", e);
        } catch (BufferException e2) {
            SdkLog.e(TAG, "BufferException: " + e2.getLocalizedMessage());
        }
    }

    private static String getDataKey(String str, int i) {
        return PerDisplayInstanceRepositoryImpl$$ExternalSyntheticOutline0.m(i, str, DATA_KEY);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleConnectionLoss(long j, int i) {
        if (i == 20001) {
            this.mIsConnected = 3;
        } else {
            this.mIsConnected = 2;
        }
        onServiceConnectionLost(j, i);
        handleServiceConnectionLostErrorCode(i);
        cleanupSocket();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleConnectionResponse(String str, long[] jArr, int i) {
        ArrayList arrayList;
        if (this.mConnectionStatusCallback == null) {
            SdkLog.w(TAG, "Connection status callback not found! Ignoring response");
            return;
        }
        if (str == null) {
            SdkLog.w(TAG, "connectionId is null so cleaning up");
            this.mConnectionStatusCallback.a(this.mConnectedPeer, i);
            cleanupSocket();
            return;
        }
        this.mConnectionId = str;
        this.mIsConnected = 1;
        SdkLog.i(TAG, "onServiceConnectionResponse:" + this.mConnectedPeer);
        if (jArr == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            for (long j : jArr) {
                arrayList.add(Long.valueOf(j));
            }
        }
        this.mAvailableChannelIdList = arrayList;
        this.mConnectionStatusCallback.a(this.mConnectedPeer, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleIncomingData(int i, Bundle bundle) {
        if (this.mIsConnected != 1) {
            SdkLog.w(TAG, "Ignoring data, socket is not yet established");
            return;
        }
        byte[] byteArray = bundle.getByteArray(AFConstants.EXTRA_READ_BYTES);
        if (byteArray == null) {
            SdkLog.e(TAG, "Failed to reassemble! - null data received!");
            return;
        }
        int i2 = bundle.getInt(AFConstants.EXTRA_READ_LENGHT);
        int i3 = bundle.getInt(AFConstants.EXTRA_READ_OFFSET);
        cacheTrafficReport(this.mConnectionId, i, TrafficReport.createFromBundle(bundle));
        if (!"com.heytap.accessory".equals(this.mAdapter.getPackageName())) {
            String str = TAG;
            StringBuilder sb = new StringBuilder("handleIncomingData: ");
            RectList$$ExternalSyntheticOutline0.m(byteArray.length, i3, " [", ", ", sb);
            sb.append(i2);
            sb.append("]");
            SdkLog.d(str, sb.toString());
        }
        try {
            if (!BufferPoolImpl.isInitialised()) {
                throw new RuntimeException("Bufferpool not initialised!");
            }
            byte[] buffer = BufferPoolImpl.a(i2, true).getBuffer();
            System.arraycopy(byteArray, i3, buffer, 0, i2);
            onReceive(Long.parseLong(this.mConnectionId), i, buffer);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            this.mAdapter.recycle(byteArray);
        }
    }

    private void handleServiceConnectionLostErrorCode(int i) {
        if (i == 20001) {
            SdkLog.i(TAG, "onServiceConnectionLost() -> ERROR_FATAL");
            return;
        }
        if (i == 0) {
            SdkLog.i(TAG, "onServiceConnectionLost() -> CONNECTION_LOST_PEER_DISCONNECTED");
            return;
        }
        if (i == 1) {
            SdkLog.i(TAG, "onServiceConnectionLost() -> CONNECTION_LOST_DEVICE_DETACHED");
            return;
        }
        if (i == 2) {
            SdkLog.i(TAG, "onServiceConnectionLost() -> CONNECTION_LOST_RETRANSMISSION_FAILED");
        } else if (i != 3) {
            BaseAgent$$ExternalSyntheticOutline0.m(i, "onServiceConnectionLost() error_code: ", TAG);
        } else {
            SdkLog.i(TAG, "onServiceConnectionLost() -> CONNECTION_LOST_UNKNOWN_REASON");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$acceptServiceConnection$1(BaseAdapter baseAdapter, String str, PeerAgent peerAgent) {
        try {
            Bundle bundleAcceptServiceConnection = baseAdapter.acceptServiceConnection(str, peerAgent, peerAgent.getTransactionId(), new ServiceConnectionCallback(), new ServiceChannelCallback());
            String string = bundleAcceptServiceConnection.getString(AFConstants.EXTRA_CONNECTION_ID);
            long[] longArray = bundleAcceptServiceConnection.getLongArray(AFConstants.EXTRA_CHANNEL_ID);
            String str2 = TAG;
            StringBuilder sb = new StringBuilder("Connection accepted successfully. connection Id:");
            sb.append(string);
            sb.append(" channel Id count:");
            sb.append(longArray == null ? 0 : longArray.length);
            SdkLog.d(str2, sb.toString());
            handleConnectionResponse(string, longArray, 0);
        } catch (GeneralException e) {
            SdkLog.e(TAG, "Failed to accept service connection: " + e.getMessage());
            handleConnectionResponse(null, null, e.getErrorCode());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initiateServiceConnection$0(String str, PeerAgent peerAgent) {
        int errorCode;
        try {
            errorCode = this.mAdapter.requestServiceConnection(str, peerAgent, new ServiceConnectionCallback(), new ServiceChannelCallback());
        } catch (GeneralException e) {
            SdkLog.e(TAG, "Failed to initiate connection!", e);
            errorCode = e.getErrorCode();
        }
        if (errorCode == 0) {
            SdkLog.i(TAG, "Connection request enqued successfully for peer:" + peerAgent.getAgentId());
            return;
        }
        SdkLog.i(TAG, "Connection request failed for peer:" + peerAgent.getAgentId() + " Reason:" + errorCode + " Cleaning up now");
        b bVar = this.mConnectionStatusCallback;
        if (bVar != null) {
            bVar.a(peerAgent, errorCode);
        }
        cleanupSocket();
    }

    private void requestClose() {
        try {
            int iCloseServiceConnection = this.mAdapter.closeServiceConnection(this.mConnectionId);
            if (iCloseServiceConnection == 20005) {
                SdkLog.i(TAG, "Connection is already closed");
                return;
            }
            if (iCloseServiceConnection == 0) {
                SdkLog.i(TAG, "Connection " + this.mConnectionId + " close requested successfully");
            }
        } catch (GeneralException e) {
            SdkLog.e(TAG, "Failed to close connection!", e);
        }
    }

    private void sendData(int i, Buffer buffer, int i2, boolean z) throws IOException {
        if (i < 0) {
            SdkLog.e(TAG, "Send Failed : there is no service channel at the index");
            Path$$ExternalSyntheticBUOutline0.m$2(ListPopupWindow$$ExternalSyntheticOutline0.m(i, "invalid channelId:"));
            return;
        }
        if (buffer == null || buffer.getBuffer().length == 0) {
            SdkLog.e(TAG, "sendData: data is null");
            Path$$ExternalSyntheticBUOutline0.m$2("Invalid data to send");
            return;
        }
        if (buffer.getBuffer().length > this.mConnectedPeer.getMaxAllowedDataSize()) {
            SdkLog.e(TAG, "Data too long:" + buffer.getBuffer().length);
            throw new IOException("Data Too long! size:" + buffer.getBuffer().length + " Max allowed Size:" + this.mConnectedPeer.getMaxAllowedDataSize() + ". check PeerAgent.getMaxAllowedDataSize()");
        }
        if (this.mIsConnected != 1) {
            Path$$ExternalSyntheticBUOutline0.m$2("Send failed. AF Socket already closed");
            return;
        }
        try {
            int iSend = this.mAdapter.send(new com.heytap.accessory.c(this.mConnectedPeer, this.mConnectionId, i, buffer.getBuffer(), false, buffer.getPayloadLength(), buffer.getOffset(), i2, z));
            if (iSend != 0) {
                if (iSend == 20005) {
                    this.mIsConnected = 2;
                    SdkLog.e(TAG, "Write failed: Connection closed");
                    throw new IOException("Write failed:Connection already closed");
                }
                if (iSend == 20006) {
                    SdkLog.e(TAG, "Write failed. Attempt to write on invalid channel:" + i);
                    throw new IOException("Write failed. Attempt to write on invalid channel:" + i);
                }
                if (iSend == 20007) {
                    SdkLog.e(TAG, "Write failed: Timed out!");
                    close();
                    throw new IOException("Write failed: Timed out!");
                }
                SdkLog.e(TAG, "Write failed. status:" + iSend);
            }
        } catch (GeneralException e) {
            SdkLog.e(TAG, "Send failed!", e);
            throw new IOException("Send Failed", e);
        }
    }

    private boolean startSocketHandler(String str, String str2) {
        HandlerThread handlerThread = new HandlerThread(CursorUtil$$ExternalSyntheticOutline0.m("Socket:", str, DATA_KEY, str2));
        String str3 = TAG;
        SdkLog.d(str3, "socketHandlerThread start");
        handlerThread.start();
        Looper looper = handlerThread.getLooper();
        if (looper != null) {
            c cVar = new c(looper);
            cVar.a = this;
            this.mSocketHandler = cVar;
            return true;
        }
        SdkLog.e(str3, "Failed get Looper for Socket: initiator:" + str + " Peer Id:" + str2);
        return false;
    }

    private void unbindTransferServiceWhenDisconnect() {
        String canonicalName = getClass().getCanonicalName();
        if (this.mAdapter != null) {
            if (BaseAdapter.INTERNAL_FILE_CONSUMER.equals(canonicalName) || BaseAdapter.INTERNAL_STREAM_CONSUMER.equals(canonicalName)) {
                this.mAdapter.unbindTransferService();
            }
        }
    }

    public void acceptServiceConnection(String str, PeerAgent peerAgent, BaseAdapter baseAdapter, b bVar) {
        this.mConnectedPeer = peerAgent;
        this.mAdapter = baseAdapter;
        this.mConnectionStatusCallback = bVar;
        startSocketHandler(str, peerAgent.getAgentId());
        c cVar = this.mSocketHandler;
        BaseSocket$$ExternalSyntheticLambda1 baseSocket$$ExternalSyntheticLambda1 = new BaseSocket$$ExternalSyntheticLambda1();
        baseSocket$$ExternalSyntheticLambda1.f$0 = this;
        baseSocket$$ExternalSyntheticLambda1.f$1 = baseAdapter;
        baseSocket$$ExternalSyntheticLambda1.f$2 = str;
        baseSocket$$ExternalSyntheticLambda1.f$3 = peerAgent;
        VarHandle.storeStoreFence();
        cVar.post(baseSocket$$ExternalSyntheticLambda1);
    }

    public void cleanupChannel(String str, int i) {
        try {
            this.mAdapter.cleanupChannel(str, i);
        } catch (GeneralException e) {
            SdkLog.e(TAG, "cleanupChannel failed." + i, e);
        }
    }

    public void close() {
        if (this.mIsConnected != 1) {
            SdkLog.i(TAG, "Connection is already closed");
            return;
        }
        this.mIsConnected = 2;
        SdkLog.i(TAG, this.mAdapter.getPackageName() + " requested to close socket for Peer:" + this.mConnectedPeer.getAgentId());
        requestClose();
    }

    public void forceClose() {
        if (this.mIsConnected == 1) {
            this.mIsConnected = 3;
            Message messageObtainMessage = this.mSocketHandler.obtainMessage(1);
            messageObtainMessage.arg1 = 20001;
            Bundle bundle = new Bundle();
            try {
                bundle.putLong(AFConstants.EXTRA_CONNECTION_ID, Long.parseLong(this.mConnectionId));
            } catch (NumberFormatException e) {
                Log.w("AF.SDK", TAG, e);
            }
            messageObtainMessage.obj = bundle;
            this.mSocketHandler.sendMessage(messageObtainMessage);
            SdkLog.i(TAG, "Socket:" + this.mConnectionId + " has been force closed!");
        }
    }

    public PeerAgent getConnectedPeerAgent() {
        return this.mConnectedPeer;
    }

    public String getConnectionId() {
        return this.mConnectionId;
    }

    public int getServiceChannelId(int i) {
        if (this.mAvailableChannelIdList == null) {
            SdkLog.e(TAG, "Failed because mAvailableChannelIdList is null");
            return -1;
        }
        if (i >= 0 && i < getServiceChannelSize()) {
            return this.mAvailableChannelIdList.get(i).intValue();
        }
        SdkLog.e(TAG, "Failed because of wrong index");
        return -1;
    }

    public int getServiceChannelSize() {
        List<Long> list = this.mAvailableChannelIdList;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public TrafficReport getTrafficReport(String str, int i) {
        if (this.mTrafficReportMap == null) {
            return null;
        }
        return this.mTrafficReportMap.get(getDataKey(str, i));
    }

    public void initiateServiceConnection(String str, PeerAgent peerAgent, BaseAdapter baseAdapter, b bVar) {
        this.mConnectedPeer = peerAgent;
        this.mConnectionStatusCallback = bVar;
        this.mAdapter = baseAdapter;
        startSocketHandler(str, peerAgent.getAgentId());
        c cVar = this.mSocketHandler;
        BaseSocket$$ExternalSyntheticLambda0 baseSocket$$ExternalSyntheticLambda0 = new BaseSocket$$ExternalSyntheticLambda0();
        baseSocket$$ExternalSyntheticLambda0.f$0 = this;
        baseSocket$$ExternalSyntheticLambda0.f$1 = str;
        baseSocket$$ExternalSyntheticLambda0.f$2 = peerAgent;
        VarHandle.storeStoreFence();
        cVar.post(baseSocket$$ExternalSyntheticLambda0);
    }

    public boolean isConnected() {
        return this.mIsConnected == 1;
    }

    public abstract void onError(int i, String str, int i2);

    public abstract void onReceive(long j, int i, byte[] bArr);

    public abstract void onServiceConnectionLost(long j, int i);

    public synchronized void secureSend(int i, byte[] bArr) throws Throwable {
        try {
            try {
                SdkLog.d(TAG, "secureSend:" + bArr.length + " bytes");
                sendData(i, bArr, 2, getConnectedPeerAgent().getAccessory().getEncryptionPaddingLength(), true, false);
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public void send(int i, byte[] bArr) {
        sendData(i, bArr, 3, 0, false, false);
    }

    public void sendAlign(int i, byte[] bArr) {
        sendData(i, bArr, 1, 0, false, true);
    }

    public void sendCompressed(int i, byte[] bArr) throws UnSupportException {
        if (checkCompressedUnSupport(getConnectedPeerAgent())) {
            SdkLog.i(TAG, "current peer is note supported compression");
            throw new UnSupportException("the peer agent doesn't support the compression feature, please check");
        }
        sendData(i, bArr, 1, 0, false, false);
    }

    public void sendUncompressed(int i, byte[] bArr) {
        sendData(i, bArr, 2, 0, false, false);
    }

    public void send(int i, Buffer buffer) throws IOException {
        sendData(i, buffer, 3, false);
    }

    public void sendAlign(int i, Buffer buffer) throws IOException {
        sendData(i, buffer, 3, true);
    }

    public void sendUncompressed(int i, Buffer buffer) throws IOException {
        sendData(i, buffer, 2, false);
    }

    public void sendCompressed(int i, Buffer buffer) throws IOException {
        sendData(i, buffer, 1, false);
    }

    private synchronized void sendData(int i, byte[] bArr, int i2, int i3, boolean z, boolean z2) {
        if (i >= 0) {
            if (this.mIsConnected == 1) {
                if (bArr != null && bArr.length != 0) {
                    if (bArr.length <= this.mConnectedPeer.getMaxAllowedDataSize()) {
                        dispatchDataToOAF(i, bArr, i3, z, i2, z2);
                    } else {
                        SdkLog.e(TAG, "Data too long:" + bArr.length + " , " + this.mConnectedPeer.getMaxAllowedDataSize());
                        throw new IOException("Data Too long! size:" + bArr.length + " Max allowed Size:" + this.mConnectedPeer.getMaxAllowedDataSize() + ". check PeerAgent.getMaxAllowedDataSize()");
                    }
                } else {
                    SdkLog.e(TAG, "sendData: data is null");
                    throw new IOException("Invalid data to send");
                }
            } else {
                SdkLog.e(TAG, "Send failed. Socket already closed");
                throw new IOException("Send failed. Socket already closed");
            }
        } else {
            SdkLog.e(TAG, "Send Failed : there is no service channel at the index");
            throw new IOException("end Failed : there is no service channel at the index");
        }
    }
}
