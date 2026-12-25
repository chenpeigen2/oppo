package com.heytap.accessory.file;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.RemoteException;
import com.heytap.accessory.BaseAdapter;
import com.heytap.accessory.api.IDeathCallback;
import com.heytap.accessory.bean.GeneralException;
import com.heytap.accessory.constant.AFConstants;
import com.heytap.accessory.core.IFileManager;
import com.heytap.accessory.file.FileTransfer;
import com.heytap.accessory.file.a;
import com.heytap.accessory.file.model.FTOperateEntity;
import com.heytap.accessory.file.model.FileReceiveEntity;
import com.heytap.accessory.logging.SdkLog;
import com.oplus.systemui.keyguard.wallpaper.pictorial.app.PictorialAppInfo;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import okio.Path$$ExternalSyntheticBUOutline0;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class FileTransferManager {
    public static volatile FileTransferManager i;
    public static boolean j;
    public static b k;
    public final List a = new CopyOnWriteArrayList();
    public final Map b = new ConcurrentHashMap();
    public final ConcurrentHashMap c = new ConcurrentHashMap();
    public IFileManager d;
    public Context e;
    public final a f;
    public IDeathCallback g;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class DeathCallbackStub extends IDeathCallback.Stub {
        private final String a;

        public DeathCallbackStub(String str) {
            if (str != null) {
                this.a = str;
            } else {
                Path$$ExternalSyntheticBUOutline0.m("Invalid packageName:null");
                throw null;
            }
        }

        @Override // com.heytap.accessory.api.IDeathCallback
        public String getAppName() {
            return this.a;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class a implements ServiceConnection {
        public /* synthetic */ FileTransferManager a;

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (iBinder == null) {
                SdkLog.e("FileTransferManager", "onServiceConnected: File Transfer service not created");
                return;
            }
            SdkLog.i("FileTransferManager", "inside onServiceConnected mFTServiceConn");
            this.a.d = IFileManager.Stub.asInterface(iBinder);
            HandlerThread handlerThread = new HandlerThread("FileUpdateReceiverThread");
            handlerThread.start();
            if (handlerThread.getLooper() != null) {
                FileTransferManager.k = new b(handlerThread.getLooper());
            }
            synchronized (FileTransferManager.i) {
                FileTransferManager.j = true;
                FileTransferManager.i.notifyAll();
                SdkLog.i("FileTransferManager", "onServiceConnected: File Transfer service connected");
            }
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            SdkLog.d("FileTransferManager", "onServiceDisconnected: File Transfer service disconnected");
            if (FileTransferManager.i != null) {
                FileTransferManager.i.e.unbindService(this);
                FileTransferManager.i.d = null;
            }
            FileTransferManager.j = false;
            b bVar = FileTransferManager.k;
            if (bVar != null) {
                bVar.getLooper().quit();
                FileTransferManager.k = null;
            }
            Iterator it = this.a.c.entrySet().iterator();
            while (it.hasNext()) {
                com.heytap.accessory.file.a aVar = (com.heytap.accessory.file.a) ((Map.Entry) it.next()).getValue();
                if (aVar != null) {
                    ConcurrentHashMap concurrentHashMap = aVar.e;
                    Iterator it2 = concurrentHashMap.entrySet().iterator();
                    while (it2.hasNext()) {
                        for (a.C0651a c0651a : ((ConcurrentHashMap) ((Map.Entry) it2.next()).getValue()).values()) {
                            ((FileTransfer.a) aVar.b).onTransferCompleted(c0651a.a, c0651a.b, c0651a.c, 20001);
                        }
                    }
                    concurrentHashMap.clear();
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class b extends Handler {
    }

    public FileTransferManager() {
        a aVar = new a();
        aVar.a = this;
        VarHandle.storeStoreFence();
        this.f = aVar;
    }

    public final void a(FileTransfer.c cVar, long j2, int i2, Uri uri, boolean z) {
        FTOperateEntity fTOperateEntity;
        Bundle bundleSendCommand;
        if (z) {
            try {
                if (!a(cVar, i2)) {
                    SdkLog.d("FileTransferManager", "Could not register file event callback. Declining transfer.");
                    ((FileTransfer.a) cVar).onTransferCompleted(j2, i2, uri.toString(), 3);
                    return;
                }
            } catch (RemoteException e) {
                e.printStackTrace();
                return;
            }
        }
        if (!a(0L, j2)) {
            SdkLog.d("FileTransferManager", "Register death callback fail.");
        }
        try {
            if (uri != null) {
                String string = uri.toString();
                String string2 = uri.toString();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(PictorialAppInfo.ID, i2);
                jSONObject.put("path", string);
                jSONObject.put("fileuri", string2);
                jSONObject.put("accepted", z);
                jSONObject.put(AFConstants.EXTRA_CONNECTION_ID, j2);
                fTOperateEntity = new FTOperateEntity(jSONObject);
            } else {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(PictorialAppInfo.ID, i2);
                jSONObject2.put("path", "");
                jSONObject2.put("fileuri", "");
                jSONObject2.put("accepted", false);
                jSONObject2.put(AFConstants.EXTRA_CONNECTION_ID, j2);
                fTOperateEntity = new FTOperateEntity(jSONObject2);
            }
            IFileManager iFileManager = this.d;
            if (iFileManager != null) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("OpCode", 5);
                jSONObject3.put("Parameters", fTOperateEntity.b);
                bundleSendCommand = iFileManager.sendCommand(jSONObject3.toString());
            } else {
                bundleSendCommand = null;
            }
            if (bundleSendCommand == null) {
                SdkLog.i("FileTransferManager", "File Transfer Daemon could not queue request");
                return;
            }
            SdkLog.i("FileTransferManager", "receiveStatus:" + bundleSendCommand.getInt("receiveStatus"));
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    public final synchronized void d() {
        if (i.d == null) {
            Intent intent = new Intent(FTInitializer.FILE_TRANSFER_SERVICE_INTENT);
            intent.setPackage(FTInitializer.getFileTransferPackageName(i.e));
            SdkLog.i("FileTransferManager", "getInstance: bindService before" + intent);
            if (i.e.bindService(intent, i.f, 1)) {
                try {
                    SdkLog.i("FileTransferManager", "SAFTAdapter: About start waiting");
                    i.wait(10000L);
                } catch (InterruptedException e) {
                    SdkLog.e("FileTransferManager", "bindOafFileService InterruptedException:" + e);
                }
                if (!j) {
                    throw new GeneralException(20001, "Timed out trying to bind to FT Service!");
                }
                SdkLog.i("FileTransferManager", "getInstance: Woken up , FTService Connected");
            } else {
                SdkLog.e("FileTransferManager", "[FileTransfer] bindService Failed");
            }
        }
    }

    public static String a(Context context, String str) {
        String localAgentId;
        try {
            localAgentId = BaseAdapter.getDefaultAdapter(context.getApplicationContext()).getLocalAgentId(str);
        } catch (GeneralException unused) {
            SdkLog.e("FileTransferManager", "Fetching from framework failed ");
            localAgentId = "";
        }
        SdkLog.d("FileTransferManager", "getAgentId :" + localAgentId);
        return localAgentId;
    }

    public final void a(FileTransfer.c cVar, long j2, int i2, String str, String str2) throws JSONException {
        FileReceiveEntity fileReceiveEntity;
        Bundle bundleSendCommand;
        try {
            if (!a(cVar, i2)) {
                SdkLog.d("FileTransferManager", "Could not register file event callback. Declining transfer.");
                ((FileTransfer.a) cVar).onTransferCompleted(j2, i2, str, 3);
                return;
            }
            if (!a(0L, j2)) {
                SdkLog.d("FileTransferManager", "Register death callback fail.");
            }
            try {
                if (str2 != null) {
                    fileReceiveEntity = new FileReceiveEntity();
                    fileReceiveEntity.e = j2;
                    fileReceiveEntity.a = i2;
                    fileReceiveEntity.b = str;
                    fileReceiveEntity.d = true;
                    fileReceiveEntity.c = str2;
                } else {
                    FileReceiveEntity fileReceiveEntity2 = new FileReceiveEntity();
                    fileReceiveEntity2.e = j2;
                    fileReceiveEntity2.a = i2;
                    fileReceiveEntity2.b = "";
                    fileReceiveEntity2.d = false;
                    fileReceiveEntity2.c = "";
                    fileReceiveEntity = fileReceiveEntity2;
                }
                JSONObject json = fileReceiveEntity.toJSON();
                IFileManager iFileManager = this.d;
                if (iFileManager != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("OpCode", 5);
                    jSONObject.put("Parameters", json);
                    bundleSendCommand = iFileManager.sendCommand(jSONObject.toString());
                } else {
                    bundleSendCommand = null;
                }
                if (bundleSendCommand != null) {
                    SdkLog.i("FileTransferManager", "receiveStatus:" + bundleSendCommand.getInt("receiveStatus"));
                    return;
                }
                SdkLog.i("FileTransferManager", "File Transfer Daemon could not queue request");
            } catch (JSONException e) {
                e.printStackTrace();
            }
        } catch (RemoteException e2) {
            e2.printStackTrace();
        }
    }

    public final boolean a(FileTransfer.c cVar, int i2) {
        if (cVar == null) {
            return false;
        }
        try {
            IFileManager iFileManager = this.d;
            if (iFileManager == null) {
                return false;
            }
            FileCallbackReceiver fileCallbackReceiver = new FileCallbackReceiver(k);
            fileCallbackReceiver.a = cVar;
            return iFileManager.registerCallbackFacilitator(i2, fileCallbackReceiver);
        } catch (RemoteException e) {
            e.printStackTrace();
            return false;
        }
    }

    public final boolean a(long j2, long j3) {
        if (this.g == null) {
            this.g = new DeathCallbackStub(i.e.getPackageName());
        }
        try {
            IFileManager iFileManager = this.d;
            if (iFileManager != null) {
                return iFileManager.registerDeathCallback(this.g, j2, j3);
            }
            return false;
        } catch (RemoteException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static FileTransferManager a(Context context) {
        if (i == null) {
            synchronized (FileTransferManager.class) {
                try {
                    if (i == null) {
                        i = new FileTransferManager();
                        i.e = context;
                    }
                } finally {
                }
            }
        }
        return i;
    }
}
