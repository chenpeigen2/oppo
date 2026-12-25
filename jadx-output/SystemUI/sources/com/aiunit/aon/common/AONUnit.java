package com.aiunit.aon.common;

import android.content.Context;
import android.os.Looper;
import com.aiunit.aon.core.AONManager;
import com.aiunit.aon.utils.IAONService;
import com.aiunit.aon.utils.common.CVLog;
import java.lang.invoke.VarHandle;
import java.nio.charset.StandardCharsets;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class AONUnit {
    public AONManager mAONManager;
    public final ConnectionCallbackInner mConnectionCallbackInner;
    public final ConnectionCallbackNewInner mConnectionCallbackNewInner;
    public volatile ConnectionCallback mConnectionCallbackOut;
    public IAONService service = null;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ConnectionCallbackInner implements ConnectionCallback {
        public AONUnit mAonUnit;
        public volatile boolean needSendConnectMsg;

        @Override // com.aiunit.aon.common.ConnectionCallback
        public final void onServiceConnect() {
            if (this.needSendConnectMsg && this.mAonUnit.mConnectionCallbackOut != null) {
                this.needSendConnectMsg = false;
                this.mAonUnit.mConnectionCallbackOut.onServiceConnect();
            } else {
                if (this.needSendConnectMsg) {
                    return;
                }
                CVLog.i("AONUnit", "service connect msg is send, do nothing");
            }
        }

        @Override // com.aiunit.aon.common.ConnectionCallback
        public final void onServiceDisconnect() {
            this.needSendConnectMsg = true;
            if (this.mAonUnit.mConnectionCallbackOut != null) {
                this.mAonUnit.mConnectionCallbackOut.onServiceDisconnect();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ConnectionCallbackNewInner implements ConnectionCallbackNew {
        public AONUnit mAonUnit;
    }

    public AONUnit(Context context) {
        ConnectionCallbackInner connectionCallbackInner = new ConnectionCallbackInner();
        connectionCallbackInner.needSendConnectMsg = true;
        connectionCallbackInner.mAonUnit = this;
        VarHandle.storeStoreFence();
        this.mConnectionCallbackInner = connectionCallbackInner;
        ConnectionCallbackNewInner connectionCallbackNewInner = new ConnectionCallbackNewInner();
        connectionCallbackNewInner.mAonUnit = this;
        VarHandle.storeStoreFence();
        this.mConnectionCallbackNewInner = connectionCallbackNewInner;
    }

    public final void destroy() {
        CVLog.i("AONUnit", "destroy:" + this);
        AONManager aONManager = this.mAONManager;
        if (aONManager != null) {
            aONManager.removeConnectionCallback(this.mConnectionCallbackInner);
            this.mAONManager.removeConnectionCallbackNew(this.mConnectionCallbackNewInner);
            this.mAONManager.release(false);
            this.mAONManager = null;
        }
        this.mConnectionCallbackOut = null;
        this.mConnectionCallbackInner.needSendConnectMsg = true;
    }

    public final void finalize() throws Throwable {
        destroy();
        super.finalize();
    }

    public abstract int getEngineType();

    public byte[] getServerState() {
        return this.mAONManager.getServerState().getBytes(StandardCharsets.ISO_8859_1);
    }

    public String getVersionInfo() {
        return this.mAONManager.getVersionInfo();
    }

    public final void init(Context context, ConnectionCallback connectionCallback) {
        if (context == null) {
            CVLog.e("AONUnit", "init context is null ");
            return;
        }
        CVLog.i("AONUnit", "init:" + this + ", innerCallback:" + this.mConnectionCallbackInner);
        this.mConnectionCallbackOut = connectionCallback;
        this.mConnectionCallbackInner.needSendConnectMsg = true;
        AONManager aONManager = AONManager.getInstance();
        this.mAONManager = aONManager;
        aONManager.init(context, this.mConnectionCallbackInner);
    }

    public final int prepareService() {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            CVLog.e("AONUnit", "detect should do in work thread");
        }
        AONManager aONManager = this.mAONManager;
        if (aONManager == null) {
            CVLog.e("AONUnit", "mAONManager == null");
            return 12289;
        }
        this.service = aONManager.getAONService();
        CVLog.e("AONUnit", "prepareService: this.service " + this.service);
        if (this.service != null) {
            return 0;
        }
        CVLog.e("AONUnit", "Bind service Failed.");
        return 12289;
    }
}
