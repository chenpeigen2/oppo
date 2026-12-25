package com.heytap.accessory;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import com.heytap.accessory.api.IMsgExpCallback;
import com.heytap.accessory.bean.GeneralException;
import com.heytap.accessory.bean.PeerAgent;
import com.heytap.accessory.constant.AFConstants;
import com.heytap.accessory.logging.SdkLog;
import java.io.IOException;
import java.lang.ref.WeakReference;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class BaseMessage {
    public static final String ACTION_ACCESSORY_MESSAGE_DISABLED = "com.heytap.accessory.action.MESSAGE_DISABLED";
    public static final String ACTION_ACCESSORY_MESSAGE_ENABLED = "com.heytap.accessory.action.MESSAGE_ENABLED";
    public static final String ACTION_ACCESSORY_MESSAGE_RECEIVED = "com.heytap.accessory.action.MESSAGE_RECEIVED";
    public static final int ERROR_AUTHENTICATE_FAILED = 10111;
    public static final int ERROR_LOCAL_PEER_AGENT_NOT_SUPPORTED = 10104;
    public static final int ERROR_NONE = 0;
    public static final int ERROR_PEER_AGENT_INVALID = 10109;
    public static final int ERROR_PEER_AGENT_NOT_SUPPORTED = 10105;
    public static final int ERROR_PEER_AGENT_NO_RESPONSE = 10103;
    public static final int ERROR_PEER_AGENT_UNREACHABLE = 10102;
    public static final int ERROR_PEER_SERVICE_NOT_SUPPORTED = 10106;
    public static final int ERROR_SERVICE_NOT_SUPPORTED = 10107;
    public static final int ERROR_TIMED_OUT = 10108;
    public static final int ERROR_TRANSACTION_FAILED = 10110;
    public static final int ERROR_UNKNOWN = 10101;
    public static final String EXTRA_PEER_ACCESSORY = "com.heytap.accessory.device.extra.PeerAccessory";
    private static final String TAG = "BaseMessage";
    private BaseAdapter mAdapter;
    private Handler mHandler;
    private String mLocalAgentId;
    private MexCallback mMexCallback;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class MexCallback extends IMsgExpCallback.Stub {
        private WeakReference<BaseMessage> a;

        public MexCallback(BaseMessage baseMessage) {
            this.a = new WeakReference<>(baseMessage);
        }

        @Override // com.heytap.accessory.api.IMsgExpCallback
        public void onReceived(Bundle bundle) {
            BaseMessage baseMessage = this.a.get();
            if (baseMessage == null) {
                SdkLog.e(BaseMessage.TAG, "onMessageReceived(): BaseMessage referecnce is null!");
            } else {
                baseMessage.postAsync(bundle);
            }
        }

        @Override // com.heytap.accessory.api.IMsgExpCallback
        public void onSent(Bundle bundle) {
            BaseMessage baseMessage = this.a.get();
            if (baseMessage == null) {
                SdkLog.e(BaseMessage.TAG, "onMessageReceived(): BaseMessage referecnce is null!");
            } else {
                baseMessage.postStatusAsynch(bundle);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class a implements Runnable {
        public final WeakReference a;
        public final Bundle b;
        public final boolean c;

        public a(BaseMessage baseMessage, Bundle bundle, boolean z) {
            this.a = new WeakReference(baseMessage);
            this.b = bundle;
            this.c = z;
        }

        @Override // java.lang.Runnable
        public final void run() throws Throwable {
            BaseMessage baseMessage = (BaseMessage) this.a.get();
            if (baseMessage == null) {
                SdkLog.e(BaseMessage.TAG, "run(): BaseMessage reference is null!");
                return;
            }
            boolean z = this.c;
            Bundle bundle = this.b;
            if (z) {
                baseMessage.onMessageReceived(bundle);
            } else {
                baseMessage.onStatusReceived(bundle);
            }
        }
    }

    public BaseMessage(BaseAgent baseAgent) {
        init(baseAgent.getApplicationContext(), baseAgent.getAgentHandler(), baseAgent.registerMessageInstance(this));
    }

    private boolean checkMessageUnSupport(PeerAgent peerAgent) {
        return peerAgent == null || peerAgent.getAccessory() == null || !peerAgent.getAccessory().supportMessage();
    }

    private void init(Context context, Handler handler, String str) {
        this.mAdapter = BaseAdapter.getDefaultAdapter(context);
        this.mMexCallback = new MexCallback(this);
        this.mHandler = handler;
        if (str != null) {
            try {
                registerAgent(str);
            } catch (GeneralException e) {
                SdkLog.e(TAG, "Failed to create BaseMessage instance: " + e.getMessage());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onMessageReceived(Bundle bundle) throws Throwable {
        BaseMessage baseMessage;
        int i;
        if (this.mLocalAgentId == null) {
            SdkLog.e(TAG, "onMessageReceived(): Agent info empty!");
            return;
        }
        bundle.setClassLoader(PeerAgent.class.getClassLoader());
        byte[] byteArray = bundle.getByteArray(AFConstants.EXTRA_READ_BYTES);
        int i2 = bundle.getInt(AFConstants.EXTRA_READ_LENGHT);
        int i3 = bundle.getInt(AFConstants.EXTRA_READ_OFFSET);
        PeerAgent peerAgent = (PeerAgent) bundle.getParcelable("peerAgent");
        int i4 = bundle.getInt("transactionId");
        if (peerAgent == null || peerAgent.getAccessory() == null) {
            SdkLog.e(TAG, "onMessageReceived(): PeerAgent is null!");
            return;
        }
        long id = peerAgent.getAccessory().getId();
        if (byteArray == null) {
            i = 10101;
        } else {
            try {
                SdkLog.d(TAG, "onMessageReceived data:" + i2 + " bytes length:" + byteArray.length + " bytes: " + new String(byteArray));
                byte[] bArr = new byte[i2];
                System.arraycopy(byteArray, i3, bArr, 0, i2);
                onReceive(peerAgent, bArr);
                i = 0;
            } catch (Exception e) {
                baseMessage = this;
                try {
                    e.printStackTrace();
                    baseMessage.mAdapter.recycle(byteArray);
                    return;
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    baseMessage.mAdapter.recycle(byteArray);
                    throw th2;
                }
            } catch (Throwable th3) {
                th = th3;
                baseMessage = this;
                Throwable th22 = th;
                baseMessage.mAdapter.recycle(byteArray);
                throw th22;
            }
        }
        this.mAdapter.recycle(byteArray);
        try {
            SdkLog.d(TAG, "onMessageReceived, sendMessageDeliveryStatus");
            sendMessageDeliveryStatus(id, peerAgent.getAgentId(), i4, i);
        } catch (IOException e2) {
            SdkLog.e(TAG, "Failed to send message status! " + e2.getLocalizedMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onStatusReceived(Bundle bundle) {
        bundle.setClassLoader(PeerAgent.class.getClassLoader());
        PeerAgent peerAgent = (PeerAgent) bundle.getParcelable("peerAgent");
        int i = bundle.getInt("transactionId");
        int i2 = bundle.getInt(AFConstants.EXTRA_ERROR_CODE);
        if (i2 == 0) {
            onSent(peerAgent, i);
        } else {
            onError(peerAgent, i, i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void postStatusAsynch(Bundle bundle) {
        Handler handler = this.mHandler;
        if (handler != null) {
            handler.post(new a(this, bundle, false));
        }
    }

    /*  JADX ERROR: Types fix failed
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "changeArg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:439)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:232)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:212)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:183)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:112)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:83)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:56)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:183)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:242)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:221)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:91)
        */
    /* JADX WARN: Not initialized variable reg: 16, insn: 0x008d: MOVE (r9 I:??[OBJECT, ARRAY]) = (r16 I:??[OBJECT, ARRAY]), block:B:30:0x008d */
    /* JADX WARN: Not initialized variable reg: 16, insn: 0x0092: MOVE (r9 I:??[OBJECT, ARRAY]) = (r16 I:??[OBJECT, ARRAY]), block:B:32:0x0092 */
    /* JADX WARN: Not initialized variable reg: 16, insn: 0x0096: MOVE (r9 I:??[OBJECT, ARRAY]) = (r16 I:??[OBJECT, ARRAY]), block:B:34:0x0096 */
    private int sendMessage(com.heytap.accessory.bean.PeerAgent r19, byte[] r20, boolean r21) {
        /*
            Method dump skipped, instructions count: 381
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.heytap.accessory.BaseMessage.sendMessage(com.heytap.accessory.bean.PeerAgent, byte[], boolean):int");
    }

    private void sendMessageDeliveryStatus(long j, String str, int i, int i2) throws IOException {
        try {
            this.mAdapter.sendMessageDeliveryStatus(j, str, i, i2);
        } catch (GeneralException e) {
            SdkLog.e(TAG, "Ack failed! " + e);
            throw new IOException("Send Failed", e);
        }
    }

    public abstract void onError(PeerAgent peerAgent, int i, int i2);

    public abstract void onReceive(PeerAgent peerAgent, byte[] bArr);

    public abstract void onSent(PeerAgent peerAgent, int i);

    public void postAsync(Bundle bundle) {
        Handler handler = this.mHandler;
        if (handler != null) {
            handler.post(new a(this, bundle, true));
        }
    }

    public void registerAgent(String str) {
        String str2 = this.mLocalAgentId;
        if (str2 != null && !str.equalsIgnoreCase(str2)) {
            this.mAdapter.unregisterMexCallback(this.mLocalAgentId);
        }
        this.mLocalAgentId = str;
        this.mAdapter.registerMexCallback(str, this.mMexCallback);
    }

    public int secureSend(PeerAgent peerAgent, byte[] bArr) {
        return sendMessage(peerAgent, bArr, true);
    }

    public int send(PeerAgent peerAgent, byte[] bArr) {
        return sendMessage(peerAgent, bArr, false);
    }

    public void unregisterAgent() {
        try {
            String str = this.mLocalAgentId;
            if (str != null) {
                this.mAdapter.unregisterMexCallback(str);
            }
        } catch (GeneralException e) {
            SdkLog.e(TAG, "Failed to un-register Mex callback! " + e.getLocalizedMessage());
        }
    }

    public BaseMessage(BaseJobAgent baseJobAgent) {
        init(baseJobAgent.getApplicationContext(), baseJobAgent.getAgentHandler(), baseJobAgent.registerMessageInstance(this));
    }
}
