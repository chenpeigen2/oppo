package com.heytap.accessory.stream;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import com.heytap.accessory.BaseAdapter;
import com.heytap.accessory.bean.GeneralException;
import com.heytap.accessory.bean.PeerAgent;
import com.heytap.accessory.constant.AFConstants;
import com.heytap.accessory.core.IStreamManager;
import com.heytap.accessory.logging.SdkLog;
import com.heytap.accessory.stream.StreamTransfer;
import com.heytap.accessory.stream.model.CallingAgentInfo;
import com.heytap.accessory.stream.model.STOperateEntity;
import com.oplus.systemui.keyguard.wallpaper.pictorial.app.PictorialAppInfo;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class StreamTransferManager {
    public static volatile StreamTransferManager h;
    public static b j;
    public IStreamManager a;
    public Context b;
    public a c;
    public static final ConcurrentHashMap e = new ConcurrentHashMap();
    public static final List f = new CopyOnWriteArrayList();
    public static final Map g = new ConcurrentHashMap();
    public static boolean i = false;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class a implements ServiceConnection {
        public /* synthetic */ StreamTransferManager a;

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (iBinder == null) {
                ConcurrentHashMap concurrentHashMap = StreamTransferManager.e;
                SdkLog.e("StreamTransferManager", "onServiceConnected: Stream Transfer service not created");
                return;
            }
            ConcurrentHashMap concurrentHashMap2 = StreamTransferManager.e;
            SdkLog.i("StreamTransferManager", "inside onServiceConnected mSTServiceConn");
            this.a.a = IStreamManager.Stub.asInterface(iBinder);
            HandlerThread handlerThread = new HandlerThread("StreamUpdateReceiverThread");
            handlerThread.start();
            if (handlerThread.getLooper() != null) {
                StreamTransferManager.j = new b(handlerThread.getLooper());
            }
            if (StreamTransferManager.h != null) {
                synchronized (StreamTransferManager.h) {
                    StreamTransferManager.i = true;
                    StreamTransferManager.h.notifyAll();
                    SdkLog.i("StreamTransferManager", "onServiceConnected: Stream Transfer service connected");
                }
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            ConcurrentHashMap concurrentHashMap = StreamTransferManager.e;
            SdkLog.d("StreamTransferManager", "onServiceDisconnected: Stream Transfer service disconnected");
            if (StreamTransferManager.h != null) {
                StreamTransferManager.h.b.unbindService(this);
                StreamTransferManager.h.a = null;
                StreamTransferManager.h = null;
            }
            StreamTransferManager.i = false;
            b bVar = StreamTransferManager.j;
            if (bVar != null) {
                bVar.getLooper().quit();
                StreamTransferManager.j = null;
            }
            Iterator it = StreamTransferManager.e.entrySet().iterator();
            while (it.hasNext()) {
                CallingAgentInfo callingAgentInfo = (CallingAgentInfo) ((Map.Entry) it.next()).getValue();
                if (callingAgentInfo != null) {
                    ConcurrentHashMap<Long, ConcurrentHashMap<Integer, CallingAgentInfo.TransactionDetails>> transactionsMap = callingAgentInfo.getTransactionsMap();
                    Iterator<Map.Entry<Long, ConcurrentHashMap<Integer, CallingAgentInfo.TransactionDetails>>> it2 = transactionsMap.entrySet().iterator();
                    while (it2.hasNext()) {
                        for (CallingAgentInfo.TransactionDetails transactionDetails : it2.next().getValue().values()) {
                            ((StreamTransfer.a) callingAgentInfo.getLocalCallback()).onTransferCompleted(transactionDetails.mConnectionId, transactionDetails.mTransactionId, 20001);
                        }
                    }
                    transactionsMap.clear();
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class b extends Handler {
    }

    public final int a(Context context, String str, StreamTransfer.b bVar, PeerAgent peerAgent, ParcelFileDescriptor parcelFileDescriptor) {
        String localAgentId;
        STOperateEntity sTOperateEntity;
        boolean z;
        try {
            localAgentId = BaseAdapter.getDefaultAdapter(context.getApplicationContext()).getLocalAgentId(str);
        } catch (GeneralException unused) {
            SdkLog.e("StreamTransferManager", "Fetching from framework failed ");
            localAgentId = "";
        }
        SdkLog.w("StreamTransferManager", "getAgentId :" + localAgentId);
        String agentId = peerAgent.getAgentId();
        long accessoryId = peerAgent.getAccessoryId();
        String packageName = context.getPackageName();
        Bundle bundleSendCommand = null;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("PeerId", agentId);
            jSONObject.put("ContainerId", localAgentId);
            jSONObject.put("AccessoryId", accessoryId);
            jSONObject.put("PackageName", packageName);
            jSONObject.put("AgentClassName", str);
            sTOperateEntity = new STOperateEntity();
            sTOperateEntity.b = jSONObject;
        } catch (JSONException e2) {
            e2.printStackTrace();
            sTOperateEntity = null;
        }
        try {
            if (this.a == null || sTOperateEntity == null) {
                SdkLog.e("StreamTransferManager", "sendInputStream: invalid state or req is null");
            } else {
                Bundle bundle = new Bundle();
                bundle.putParcelable("BUNDLE_KEY_SOURCE", parcelFileDescriptor);
                IStreamManager iStreamManager = this.a;
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("OpCode", 4);
                jSONObject2.put("Parameters", sTOperateEntity.b);
                bundleSendCommand = iStreamManager.sendCommand(jSONObject2.toString(), bundle);
            }
        } catch (RemoteException | JSONException e3) {
            e3.printStackTrace();
        }
        int i2 = -1;
        if (bundleSendCommand != null) {
            z = bundleSendCommand.getBoolean("STATUS");
            i2 = bundleSendCommand.getInt("ID", -1);
        } else {
            z = false;
        }
        if (z && a(bVar, i2)) {
            SdkLog.d("StreamTransferManager", "Stream Pushed and Callback registered");
        }
        return i2;
    }

    public final synchronized void e() {
        if (h.a == null) {
            Intent intent = new Intent(StreamInitializer.STREAM_TRANSFER_SERVICE_INTENT);
            intent.setPackage(StreamInitializer.getStreamMsgPackageName(h.b));
            SdkLog.i("StreamTransferManager", "getInstance: bindService before" + intent);
            if (h.b.bindService(intent, h.c, 1)) {
                try {
                    SdkLog.i("StreamTransferManager", "SAFTAdapter: About start waiting");
                    h.wait(10000L);
                } catch (InterruptedException e2) {
                    SdkLog.e("StreamTransferManager", "bindOafStreamService:" + e2);
                }
                if (!i) {
                    throw new GeneralException(20001, "Timed out trying to bind to FT Service!");
                }
                SdkLog.i("StreamTransferManager", "getInstance: Woken up , FTService Connected");
            } else {
                SdkLog.e("StreamTransferManager", "[FileTransfer] bindService Failed");
            }
        }
    }

    public final boolean a(StreamTransfer.b bVar, int i2) {
        if (bVar == null) {
            return false;
        }
        try {
            IStreamManager iStreamManager = this.a;
            if (iStreamManager == null) {
                return false;
            }
            StreamCallbackReceiver streamCallbackReceiver = new StreamCallbackReceiver(j);
            streamCallbackReceiver.a = bVar;
            return iStreamManager.registerCallbackFacilitator(i2, streamCallbackReceiver);
        } catch (RemoteException e2) {
            e2.printStackTrace();
            return false;
        }
    }

    public final ParcelFileDescriptor a(StreamTransfer.b bVar, long j2, int i2, boolean z) {
        Bundle bundleSendCommand;
        SdkLog.d("StreamTransferManager", "receiveStream connectionId:" + j2 + " +transId:" + i2 + " isAccept:" + z);
        if (z) {
            try {
                if (!a(bVar, i2)) {
                    SdkLog.d("StreamTransferManager", "Could not register stream event callback. Declining transfer.");
                    ((StreamTransfer.a) bVar).onTransferCompleted(j2, i2, 3);
                    return null;
                }
            } catch (RemoteException e2) {
                e2.printStackTrace();
                return null;
            }
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(PictorialAppInfo.ID, i2);
            jSONObject.put(AFConstants.EXTRA_CONNECTION_ID, j2);
            jSONObject.put("accepted", z);
            jSONObject.put("reason", 0);
            IStreamManager iStreamManager = this.a;
            if (iStreamManager != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("OpCode", 5);
                jSONObject2.put("Parameters", jSONObject);
                bundleSendCommand = iStreamManager.sendCommand(jSONObject2.toString(), new Bundle());
            } else {
                bundleSendCommand = null;
            }
            if (bundleSendCommand != null) {
                SdkLog.i("StreamTransferManager", "receiveStatus:" + bundleSendCommand.getInt("receiveStatus"));
                return (ParcelFileDescriptor) bundleSendCommand.getParcelable(StreamTransfer.RECEIVE_PFD);
            }
            SdkLog.i("StreamTransferManager", "Stream Transfer Daemon could not queue request");
            return null;
        } catch (JSONException e3) {
            e3.printStackTrace();
            return null;
        }
    }

    public final int a(String str) throws JSONException {
        Bundle bundleSendCommand;
        JSONObject jSONObject;
        IStreamManager iStreamManager;
        SdkLog.d("StreamTransferManager", "[cancelAll] cancelAllTransactions, agentId:" + str + ",connectionId:0");
        try {
            try {
                jSONObject = new JSONObject();
                jSONObject.put("AgentId", str);
                jSONObject.put("ConnectionId", 0L);
                iStreamManager = this.a;
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
            if (iStreamManager != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("OpCode", 6);
                jSONObject2.put("Parameters", jSONObject);
                bundleSendCommand = iStreamManager.sendCommand(jSONObject2.toString(), new Bundle());
            } else {
                bundleSendCommand = null;
            }
            if (bundleSendCommand != null) {
                return bundleSendCommand.getInt("receiveStatus", -1);
            }
            SdkLog.i("StreamTransferManager", "Stream Transfer Daemon could not queue request");
            return 1;
        } catch (RemoteException e3) {
            e3.printStackTrace();
            return 1;
        }
    }
}
