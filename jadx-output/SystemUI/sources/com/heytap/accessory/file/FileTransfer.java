package com.heytap.accessory.file;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Process;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.heytap.accessory.BaseAgent;
import com.heytap.accessory.BaseAgent$$ExternalSyntheticOutline0;
import com.heytap.accessory.BaseJobAgent;
import com.heytap.accessory.bean.GeneralException;
import com.heytap.accessory.bean.PeerAgent;
import com.heytap.accessory.constant.AFConstants;
import com.heytap.accessory.core.IFileManager;
import com.heytap.accessory.file.FileTransferManager;
import com.heytap.accessory.file.a;
import com.heytap.accessory.file.model.FileDescription;
import com.heytap.accessory.logging.SdkLog;
import java.io.File;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import okio.Path$$ExternalSyntheticBUOutline0;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class FileTransfer {
    public static final String ACTION_AFP_FILE_TRANSFER_REQUESTED = "com.heytap.accessory.ftconnection";
    private static final boolean COVERED_MODE = true;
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
    public static final int ERROR_REQUEST_NOT_QUEUED = -1;
    public static final int ERROR_SPACE_NOT_AVAILABLE = 11;
    public static final int ERROR_TRANSACTION_NOT_FOUND = 13;
    private static final String FILE_PROVIDER = "androidx.core.content.FileProvider";
    private static final String FILE_PROVIDER_V4 = "android.support.v4.content.FileProvider";
    private static final int FT_CANCEL_TRANS_ID = -1;
    private static final int FT_DEFAULT_CONNECTION_ID = 0;
    private static final int FT_DEFAULT_TRANS_ID = 0;
    private static final String TAG = "FileTransfer";
    private String mAgentName;
    private Object mCallingAgent;
    private com.heytap.accessory.file.a mCallingAgentInfo;
    private Context mContext;
    private EventListener mEventListener;
    private HandlerThread mFileTransferHandlerThread;
    private FileTransferManager mFileTransferManager;
    private b mHandler;
    c mLocalCallback;
    private final ConcurrentHashMap<Integer, Uri> mTransactionUriMap;
    private ConcurrentHashMap<Long, ConcurrentHashMap<Integer, a.C0651a>> mTransactionsMap;
    private ConcurrentHashMap<Long, ConcurrentHashMap<Integer, Boolean>> mTransferRequestMap;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface EventListener {
        void onCancelAllCompleted(int i, int i2);

        void onProgressChanged(long j, int i, int i2);

        void onTransferCompleted(long j, int i, String str, int i2);

        void onTransferRequested(long j, int i, int i2, FileDescription fileDescription);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class a implements c {
        public /* synthetic */ FileTransfer a;

        public final void a(int i, int[] iArr) {
            FileTransfer fileTransfer = this.a;
            for (int i2 : iArr) {
                for (Long l : fileTransfer.mTransactionsMap.keySet()) {
                    l.getClass();
                    ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) fileTransfer.mTransactionsMap.get(l);
                    if (concurrentHashMap != null && ((a.C0651a) concurrentHashMap.get(Integer.valueOf(i2))) != null) {
                        fileTransfer.removeTransactionByTransId(i2);
                        fileTransfer.revokeUriPermission(i2);
                    }
                }
            }
            if (fileTransfer.mEventListener != null) {
                fileTransfer.handleOnCancelAllCompletedErrorCode(i);
                fileTransfer.mEventListener.onCancelAllCompleted(-1, i);
            }
        }

        public final void onProgressChanged(long j, int i, int i2) {
            FileTransfer fileTransfer = this.a;
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) fileTransfer.mTransactionsMap.get(Long.valueOf(j));
            if (concurrentHashMap == null) {
                SdkLog.w(FileTransfer.TAG, "onProgressChanged invalid connectionId:" + j);
            } else if (((a.C0651a) concurrentHashMap.get(Integer.valueOf(i))) == null) {
                BaseAgent$$ExternalSyntheticOutline0.m(i, "onProgressChanged invalid transactionId:", FileTransfer.TAG);
            } else {
                fileTransfer.mEventListener.onProgressChanged(j, i, i2);
            }
        }

        public final void onTransferCompleted(long j, int i, String str, int i2) {
            FileTransfer fileTransfer = this.a;
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) fileTransfer.mTransactionsMap.get(Long.valueOf(j));
            if (concurrentHashMap == null) {
                SdkLog.w(FileTransfer.TAG, "onTransferCompleted detailsMap == null");
                return;
            }
            if (((a.C0651a) concurrentHashMap.get(Integer.valueOf(i))) == null) {
                SdkLog.w(FileTransfer.TAG, "[FileTransfer]txId:" + i + " not exist");
                return;
            }
            EventListener eventListener = fileTransfer.mEventListener;
            if (eventListener == null) {
                SdkLog.w(FileTransfer.TAG, "[FileTransfer]txId:" + i + " not exist");
                return;
            }
            fileTransfer.handleOnTransferCompletedErrorCode(i2);
            SdkLog.w(FileTransfer.TAG, "[FileTransfer]txId:" + i + " onTransferCompleted");
            eventListener.onTransferCompleted(j, i, str, i2);
            fileTransfer.removeTransaction(j, i);
            fileTransfer.removeTransactionRequest(j, i);
            fileTransfer.revokeUriPermission(i);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class b extends Handler {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface c {
    }

    public FileTransfer(Object obj, Context context, EventListener eventListener) {
        this.mTransactionUriMap = new ConcurrentHashMap<>();
        this.mTransactionsMap = new ConcurrentHashMap<>();
        this.mTransferRequestMap = new ConcurrentHashMap<>();
        a aVar = new a();
        aVar.a = this;
        VarHandle.storeStoreFence();
        this.mLocalCallback = aVar;
        this.mContext = context;
        this.mCallingAgent = obj;
        this.mEventListener = eventListener;
        this.mAgentName = obj.getClass().getName();
        FTInitializer.init(this.mContext);
        this.mFileTransferManager = FileTransferManager.a(this.mContext);
        if (register()) {
            return;
        }
        SdkLog.d(TAG, "Agent already registered");
        FileTransferManager fileTransferManager = this.mFileTransferManager;
        com.heytap.accessory.file.a aVar2 = (com.heytap.accessory.file.a) fileTransferManager.c.get(this.mAgentName);
        this.mCallingAgentInfo = aVar2;
        if (aVar2 != null) {
            this.mFileTransferHandlerThread = aVar2.c;
            this.mHandler = (b) aVar2.d;
            this.mTransactionsMap = aVar2.e;
            aVar2.a = this.mEventListener;
            aVar2.b = this.mLocalCallback;
        }
    }

    private boolean checkPeerAgentValid(PeerAgent peerAgent) {
        if (peerAgent == null) {
            SdkLog.e(TAG, "peerAgent cannot be null");
            return false;
        }
        Object obj = this.mCallingAgent;
        if (obj == null || this.mEventListener == null) {
            SdkLog.e(TAG, "Using invalid instance of FileTransfer(). Please re-register.");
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

    private boolean checkReceiveParams(String str, long j, int i) {
        boolean zExists;
        if (TextUtils.isEmpty(str)) {
            SdkLog.e(TAG, "filepath empty!");
        } else {
            if (!checkPathPermission(str)) {
                SdkLog.e(TAG, "checkReceiveParams return false, cannot save file in third internal path!");
                return false;
            }
            File file = new File(str);
            if (file.isDirectory()) {
                SdkLog.e(TAG, "given path is a directory");
            } else {
                File parentFile = file.getParentFile();
                if (parentFile != null) {
                    zExists = parentFile.exists();
                    if (!zExists) {
                        SdkLog.e(TAG, "Parent Directory does not exist!");
                    }
                    if (zExists || !containsTransactionKey(j, i)) {
                        return zExists;
                    }
                    SdkLog.e(TAG, "transactionId already exist");
                    return false;
                }
                SdkLog.e(TAG, "getParentFile() is null ");
            }
        }
        zExists = false;
        if (zExists) {
        }
        return zExists;
    }

    private void checkSource(String str) {
        if (TextUtils.isEmpty(str) || !checkPathPermission(str)) {
            Path$$ExternalSyntheticBUOutline0.m("Wrong file path");
            return;
        }
        Uri uri = Uri.parse(str);
        if ("file".equalsIgnoreCase(uri.getScheme())) {
            str = uri.getPath();
        } else if ("content".equalsIgnoreCase(uri.getScheme())) {
            Cursor cursorQuery = this.mContext.getContentResolver().query(uri, new String[]{"_data"}, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToFirst()) {
                        str = cursorQuery.getString(0);
                    }
                } finally {
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        }
        if (str == null) {
            SdkLog.e(TAG, "srcToSend is null");
            return;
        }
        File file = new File(str);
        if (!file.exists()) {
            Path$$ExternalSyntheticBUOutline0.m("File not exist");
        } else if (file.isDirectory()) {
            Path$$ExternalSyntheticBUOutline0.m("File is a directory");
        } else {
            if (file.length() != 0) {
                return;
            }
            Path$$ExternalSyntheticBUOutline0.m("File length is 0");
        }
    }

    private synchronized boolean containsTransactionKey(long j, int i) {
        ConcurrentHashMap<Long, ConcurrentHashMap<Integer, a.C0651a>> concurrentHashMap;
        ConcurrentHashMap<Integer, a.C0651a> concurrentHashMap2;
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
                SdkLog.d(TAG, "TransferRequest record null");
                zContainsKey = false;
            }
        } catch (Throwable th) {
            throw th;
        }
        return zContainsKey;
    }

    private String getContentURIAuthority() {
        List<ProviderInfo> listQueryContentProviders;
        try {
            listQueryContentProviders = this.mContext.getPackageManager().queryContentProviders(this.mContext.getPackageName(), Process.myUid(), 0);
        } catch (Exception e) {
            SdkLog.e(TAG, "queryContentProviders failed!", e);
            listQueryContentProviders = null;
        }
        if (listQueryContentProviders != null) {
            for (ProviderInfo providerInfo : listQueryContentProviders) {
                if (FILE_PROVIDER.equalsIgnoreCase(providerInfo.name)) {
                    SdkLog.d(TAG, "Authority:" + providerInfo.authority);
                    return providerInfo.authority;
                }
                if (FILE_PROVIDER_V4.equalsIgnoreCase(providerInfo.name)) {
                    SdkLog.d(TAG, "Authority:" + providerInfo.authority);
                    return providerInfo.authority;
                }
            }
        }
        return null;
    }

    private synchronized a.C0651a getTransaction(long j, int i) {
        ConcurrentHashMap<Long, ConcurrentHashMap<Integer, a.C0651a>> concurrentHashMap;
        ConcurrentHashMap<Integer, a.C0651a> concurrentHashMap2;
        concurrentHashMap = this.mTransactionsMap;
        return (concurrentHashMap == null || (concurrentHashMap2 = concurrentHashMap.get(Long.valueOf(j))) == null) ? null : concurrentHashMap2.get(Integer.valueOf(i));
    }

    private synchronized boolean getTransactionRequestState(long j, int i) {
        ConcurrentHashMap<Integer, Boolean> concurrentHashMap = this.mTransferRequestMap.get(Long.valueOf(j));
        if (concurrentHashMap == null) {
            return false;
        }
        Boolean bool = concurrentHashMap.get(Integer.valueOf(i));
        return bool != null ? bool.booleanValue() : false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleOnCancelAllCompletedErrorCode(int i) {
        if (i == 12) {
            SdkLog.i(TAG, "onCancelAllCompleted() -> ERROR_NOT_SUPPORTED");
        } else if (i != 13) {
            BaseAgent$$ExternalSyntheticOutline0.m(i, "onCancelAllCompleted() error_code: ", TAG);
        } else {
            SdkLog.i(TAG, "onCancelAllCompleted() -> ERROR_TRANSACTION_NOT_FOUND");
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
        if (i == 11) {
            SdkLog.i(TAG, "onTransferCompleted() -> ERROR_SPACE_NOT_AVAILABLE");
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
    public void lambda$cancel$3(long j, int i) throws JSONException {
        a.C0651a transaction = getTransaction(j, i);
        if (transaction == null) {
            SdkLog.d(TAG, "cancelFile aborted because service connection or transaction already closed.");
            return;
        }
        int i2 = transaction.b;
        if (i2 == 0) {
            transaction.b = -1;
            SdkLog.d(TAG, "Cancel called before transaction id is generated" + i);
            return;
        }
        if (i2 == -1) {
            SdkLog.d(TAG, "Cancel called again before transaction id is generated" + i);
            return;
        }
        FileTransferManager fileTransferManager = this.mFileTransferManager;
        fileTransferManager.getClass();
        try {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(AFConstants.EXTRA_CONNECTION_ID, j);
                jSONObject.put("TransactionId", i2);
                IFileManager iFileManager = fileTransferManager.d;
                if (iFileManager != null) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("OpCode", 3);
                    jSONObject2.put("Parameters", jSONObject);
                    iFileManager.sendCommand(jSONObject2.toString());
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
        } catch (RemoteException e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void lambda$cancelAll$4(java.lang.String r5) throws org.json.JSONException {
        /*
            r4 = this;
            com.heytap.accessory.file.FileTransferManager r0 = r4.mFileTransferManager
            r0.getClass()
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: android.os.RemoteException -> L2c org.json.JSONException -> L2e
            r1.<init>()     // Catch: android.os.RemoteException -> L2c org.json.JSONException -> L2e
            java.lang.String r2 = "AgentId"
            r1.put(r2, r5)     // Catch: android.os.RemoteException -> L2c org.json.JSONException -> L2e
            com.heytap.accessory.core.IFileManager r5 = r0.d     // Catch: android.os.RemoteException -> L2c org.json.JSONException -> L2e
            if (r5 == 0) goto L32
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: android.os.RemoteException -> L2c org.json.JSONException -> L2e
            r0.<init>()     // Catch: android.os.RemoteException -> L2c org.json.JSONException -> L2e
            java.lang.String r2 = "OpCode"
            r3 = 6
            r0.put(r2, r3)     // Catch: android.os.RemoteException -> L2c org.json.JSONException -> L2e
            java.lang.String r2 = "Parameters"
            r0.put(r2, r1)     // Catch: android.os.RemoteException -> L2c org.json.JSONException -> L2e
            java.lang.String r0 = r0.toString()     // Catch: android.os.RemoteException -> L2c org.json.JSONException -> L2e
            android.os.Bundle r5 = r5.sendCommand(r0)     // Catch: android.os.RemoteException -> L2c org.json.JSONException -> L2e
            goto L33
        L2c:
            r5 = move-exception
            goto L44
        L2e:
            r5 = move-exception
            r5.printStackTrace()     // Catch: android.os.RemoteException -> L2c
        L32:
            r5 = 0
        L33:
            if (r5 == 0) goto L3c
            java.lang.String r0 = "receiveStatus"
            int r5 = r5.getInt(r0)     // Catch: android.os.RemoteException -> L2c
            goto L48
        L3c:
            java.lang.String r5 = "FileTransferManager"
            java.lang.String r0 = "File Transfer Daemon could not queue request"
            com.heytap.accessory.logging.SdkLog.i(r5, r0)     // Catch: android.os.RemoteException -> L2c
            goto L47
        L44:
            r5.printStackTrace()
        L47:
            r5 = 1
        L48:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "cancel status "
            r0.<init>(r1)
            r0.append(r5)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "FileTransfer"
            com.heytap.accessory.logging.SdkLog.d(r1, r0)
            com.heytap.accessory.file.FileTransfer$EventListener r0 = r4.mEventListener
            if (r0 != 0) goto L65
            java.lang.String r4 = "[cancelAll] listener is null."
            com.heytap.accessory.logging.SdkLog.w(r1, r4)
            return
        L65:
            r1 = -1
            if (r5 != 0) goto L71
            r5 = 12
            r4.handleOnCancelAllCompletedErrorCode(r5)
            r0.onCancelAllCompleted(r1, r5)
            goto L7b
        L71:
            r2 = 13
            if (r5 != r2) goto L7b
            r4.handleOnCancelAllCompletedErrorCode(r2)
            r0.onCancelAllCompleted(r1, r2)
        L7b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.heytap.accessory.file.FileTransfer.lambda$cancelAll$4(java.lang.String):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$informIncomingFTRequest$6(int i, long j, String str, long j2, String str2, com.heytap.accessory.file.a aVar, int i2) {
        this.mFileTransferManager.a(this.mLocalCallback, i);
        putTransactionRequest(j, i, true);
        FileDescription.Builder customFileInfo = new FileDescription.Builder().setFileName(str).setFileSize(j2).setCustomFileInfo(str2);
        FileDescription fileDescription = new FileDescription();
        fileDescription.a = customFileInfo.a;
        fileDescription.b = customFileInfo.b;
        fileDescription.c = customFileInfo.c;
        SdkLog.d(TAG, "receive file request");
        aVar.a.onTransferRequested(j, i2, i, fileDescription);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$receive$0(long j, int i, String str, String str2) throws Throwable {
        long j2;
        int i2;
        try {
            j2 = j;
            i2 = i;
        } catch (Throwable th) {
            th = th;
            j2 = j;
            i2 = i;
        }
        try {
            this.mFileTransferManager.a(this.mLocalCallback, j2, i2, str, str2);
            this.mTransactionUriMap.put(Integer.valueOf(i2), Uri.parse(str2));
            putTransactionRequest(j2, i2, false);
        } catch (Throwable th2) {
            th = th2;
            Throwable th3 = th;
            putTransactionRequest(j2, i2, false);
            throw th3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$receive$1(long j, int i, Uri uri) throws Throwable {
        long j2;
        int i2;
        try {
            j2 = j;
            i2 = i;
            try {
                this.mFileTransferManager.a(this.mLocalCallback, j2, i2, uri, true);
                this.mTransactionUriMap.put(Integer.valueOf(i2), uri);
                putTransactionRequest(j2, i2, false);
            } catch (Throwable th) {
                th = th;
                Throwable th2 = th;
                putTransactionRequest(j2, i2, false);
                throw th2;
            }
        } catch (Throwable th3) {
            th = th3;
            j2 = j;
            i2 = i;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$register$5() {
        try {
            this.mFileTransferManager.d();
        } catch (GeneralException e) {
            SdkLog.e(TAG, "register ex:" + e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$reject$2(long j, int i) {
        this.mFileTransferManager.a((c) null, j, i, (Uri) null, false);
    }

    private synchronized void putTransaction(long j, int i, a.C0651a c0651a) {
        try {
            ConcurrentHashMap<Long, ConcurrentHashMap<Integer, a.C0651a>> concurrentHashMap = this.mTransactionsMap;
            if (concurrentHashMap != null) {
                ConcurrentHashMap<Integer, a.C0651a> concurrentHashMap2 = concurrentHashMap.get(Long.valueOf(j));
                if (concurrentHashMap2 == null) {
                    concurrentHashMap2 = new ConcurrentHashMap<>();
                    this.mTransactionsMap.put(Long.valueOf(j), concurrentHashMap2);
                }
                concurrentHashMap2.put(Integer.valueOf(i), c0651a);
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
            SdkLog.d(TAG, "TransferRequest : , connectionId: " + j + ", transactionId: " + i + ", isRequest: " + z + ", state: " + getTransactionRequestState(j, i) + ", hash: " + hashCode());
        } catch (Throwable th) {
            throw th;
        }
    }

    private boolean register() {
        FileTransferManager fileTransferManager = this.mFileTransferManager;
        String str = this.mAgentName;
        if (!((CopyOnWriteArrayList) fileTransferManager.a).contains(str)) {
            ((CopyOnWriteArrayList) fileTransferManager.a).add(str);
        }
        fileTransferManager.b.put(str, this);
        SdkLog.i("FileTransferManager", "register agent in map,agentName:" + str + ",streamTransfer:" + fileTransferManager.b.hashCode());
        HandlerThread handlerThread = new HandlerThread("FileTransferHandlerThread");
        this.mFileTransferHandlerThread = handlerThread;
        handlerThread.start();
        SdkLog.d(TAG, "FileTransferHandlerThread started");
        Looper looper = this.mFileTransferHandlerThread.getLooper();
        if (looper == null) {
            return false;
        }
        this.mHandler = new b(looper);
        ConcurrentHashMap<Long, ConcurrentHashMap<Integer, a.C0651a>> concurrentHashMap = new ConcurrentHashMap<>();
        this.mTransactionsMap = concurrentHashMap;
        EventListener eventListener = this.mEventListener;
        HandlerThread handlerThread2 = this.mFileTransferHandlerThread;
        b bVar = this.mHandler;
        c cVar = this.mLocalCallback;
        com.heytap.accessory.file.a aVar = new com.heytap.accessory.file.a();
        aVar.a = eventListener;
        aVar.c = handlerThread2;
        aVar.d = bVar;
        aVar.e = concurrentHashMap;
        aVar.b = cVar;
        this.mCallingAgentInfo = aVar;
        this.mFileTransferManager.c.put(this.mAgentName, aVar);
        b bVar2 = this.mHandler;
        FileTransfer$$ExternalSyntheticLambda0 fileTransfer$$ExternalSyntheticLambda0 = new FileTransfer$$ExternalSyntheticLambda0();
        fileTransfer$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        bVar2.post(fileTransfer$$ExternalSyntheticLambda0);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void removeTransaction(long j, int i) {
        ConcurrentHashMap<Integer, a.C0651a> concurrentHashMap;
        ConcurrentHashMap<Long, ConcurrentHashMap<Integer, a.C0651a>> concurrentHashMap2 = this.mTransactionsMap;
        if (concurrentHashMap2 != null && (concurrentHashMap = concurrentHashMap2.get(Long.valueOf(j))) != null) {
            concurrentHashMap.remove(Integer.valueOf(i));
            if (concurrentHashMap.isEmpty()) {
                this.mTransactionsMap.remove(Long.valueOf(j));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void removeTransactionByTransId(int i) {
        ConcurrentHashMap<Long, ConcurrentHashMap<Integer, a.C0651a>> concurrentHashMap = this.mTransactionsMap;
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

    private void revokeUriPermission(String str, Uri uri, int i) {
        if (TextUtils.isEmpty(str) || uri == null) {
            Log.w("AF.SDK", "revokeUriPermission failed, params invalid");
            return;
        }
        SdkLog.d(TAG, "revokeUriPermission packageName:" + str + " uri:" + uri);
        this.mContext.revokeUriPermission(str, uri, i);
    }

    public void cancel(long j, int i) {
        if (this.mCallingAgent == null || this.mEventListener == null) {
            SdkLog.d(TAG, "Using invalid instance of FileTransfer(). Please re-register.");
            return;
        }
        if (!containsTransactionKey(j, i)) {
            throw new IllegalArgumentException("Wrong connection(" + j + ") transaction id(" + i + ") used for cancel.");
        }
        b bVar = this.mHandler;
        FileTransfer$$ExternalSyntheticLambda1 fileTransfer$$ExternalSyntheticLambda1 = new FileTransfer$$ExternalSyntheticLambda1(1);
        fileTransfer$$ExternalSyntheticLambda1.f$0 = this;
        fileTransfer$$ExternalSyntheticLambda1.f$1 = j;
        fileTransfer$$ExternalSyntheticLambda1.f$2 = i;
        VarHandle.storeStoreFence();
        bVar.post(fileTransfer$$ExternalSyntheticLambda1);
    }

    public void cancelAll() {
        if (this.mCallingAgent == null || this.mEventListener == null) {
            SdkLog.d(TAG, "Using invalid instance of Please re-register.");
            return;
        }
        String string = this.mContext.createDeviceProtectedStorageContext().getSharedPreferences("AccessoryPreferences", 0).getString(this.mAgentName, null);
        if (string == null) {
            SdkLog.e(TAG, "Your service was not found. Please re-register");
            return;
        }
        b bVar = this.mHandler;
        FileTransfer$$ExternalSyntheticLambda3 fileTransfer$$ExternalSyntheticLambda3 = new FileTransfer$$ExternalSyntheticLambda3();
        fileTransfer$$ExternalSyntheticLambda3.f$0 = this;
        fileTransfer$$ExternalSyntheticLambda3.f$1 = string;
        VarHandle.storeStoreFence();
        bVar.post(fileTransfer$$ExternalSyntheticLambda3);
    }

    public boolean checkPathPermission(String str) {
        SdkLog.d(TAG, "checkPathPermission calling pkg: " + this.mContext.getPackageName() + " file Path:" + str);
        if (str.startsWith("/data/data")) {
            return str.contains(this.mContext.getPackageName());
        }
        return true;
    }

    public void close() {
        if (this.mCallingAgent == null || this.mEventListener == null) {
            SdkLog.d(TAG, "Using invalid instance of FileTransfer(). Please re-register.");
            return;
        }
        SdkLog.d(TAG, "stopFileTransferService() called by : " + this.mAgentName);
        String str = this.mAgentName;
        FileTransferManager fileTransferManager = this.mFileTransferManager;
        ((CopyOnWriteArrayList) fileTransferManager.a).remove(str);
        fileTransferManager.b.remove(str);
        if (FileTransferManager.i == null) {
            SdkLog.e("FileTransferManager", "FT already unbound for this package. Please check whether the calling agent was registered");
        } else if (((CopyOnWriteArrayList) fileTransferManager.a).isEmpty()) {
            FileTransferManager.i.e.unbindService(FileTransferManager.i.f);
            FileTransferManager.i.d = null;
            FileTransferManager.j = false;
            FileTransferManager.b bVar = FileTransferManager.k;
            if (bVar != null) {
                bVar.getLooper().quit();
                FileTransferManager.k = null;
            }
            SdkLog.d("FileTransferManager", "File transfer service disconnected");
        } else {
            SdkLog.e("FileTransferManager", "Other applications are still using this FT binding");
        }
        ConcurrentHashMap<Long, ConcurrentHashMap<Integer, a.C0651a>> concurrentHashMap = this.mTransactionsMap;
        if (concurrentHashMap != null) {
            concurrentHashMap.clear();
        }
        b bVar2 = this.mHandler;
        if (bVar2 != null) {
            bVar2.removeCallbacksAndMessages(null);
            this.mHandler.getLooper().quit();
        }
    }

    public void informIncomingFTRequest(Intent intent) throws NumberFormatException {
        int intExtra = intent.getIntExtra("transId", -1);
        String stringExtra = intent.getStringExtra("agentClass");
        long longExtra = intent.getLongExtra(AFConstants.EXTRA_CONNECTION_ID, 0L);
        int i = Integer.parseInt(intent.getStringExtra("contId"));
        long longExtra2 = intent.getLongExtra("fileSize", 0L);
        SdkLog.d(TAG, "receive incoming FTRequest; transactionId = " + intExtra + "; connectionId = " + longExtra + "; implClass = " + stringExtra + "; fileSize = " + longExtra2 + "; peerAgentId = " + i);
        StringBuilder sb = new StringBuilder("class now:");
        sb.append(stringExtra);
        sb.append(" , ");
        sb.append(hashCode());
        SdkLog.d(TAG, sb.toString());
        if (this.mCallingAgent == null) {
            SdkLog.e(TAG, "Calling agent was cleared");
            return;
        }
        if (!stringExtra.equalsIgnoreCase(this.mAgentName)) {
            SdkLog.e(TAG, "Class name not matched with " + this.mAgentName);
            return;
        }
        com.heytap.accessory.file.a aVar = (com.heytap.accessory.file.a) this.mFileTransferManager.c.get(stringExtra);
        if (aVar == null) {
            SdkLog.e(TAG, "AgentInfo is NULL! Re-Registering");
            register();
            informIncomingFTRequest(intent);
            return;
        }
        if (aVar.a == null) {
            SdkLog.e(TAG, "callback is not registered for ".concat(stringExtra));
            return;
        }
        String stringExtra2 = intent.getStringExtra("filePath");
        String stringExtra3 = intent.getStringExtra("fileName");
        SdkLog.d(TAG, "Informing app of incoming file transfer request on registered callback-tid: " + intExtra);
        b bVar = this.mHandler;
        FileTransfer$$ExternalSyntheticLambda6 fileTransfer$$ExternalSyntheticLambda6 = new FileTransfer$$ExternalSyntheticLambda6();
        fileTransfer$$ExternalSyntheticLambda6.f$0 = this;
        fileTransfer$$ExternalSyntheticLambda6.f$1 = intExtra;
        fileTransfer$$ExternalSyntheticLambda6.f$2 = longExtra;
        fileTransfer$$ExternalSyntheticLambda6.f$3 = stringExtra3;
        fileTransfer$$ExternalSyntheticLambda6.f$4 = longExtra2;
        fileTransfer$$ExternalSyntheticLambda6.f$5 = stringExtra2;
        fileTransfer$$ExternalSyntheticLambda6.f$6 = aVar;
        fileTransfer$$ExternalSyntheticLambda6.f$7 = i;
        VarHandle.storeStoreFence();
        bVar.post(fileTransfer$$ExternalSyntheticLambda6);
    }

    public boolean isInternalPath(String str) {
        return str.startsWith("/data/data");
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void receive(long r9, int r11, java.lang.String r12) {
        /*
            r8 = this;
            java.lang.String r0 = "Temporary File Created for content URI : "
            java.lang.String r1 = "receive path: "
            java.lang.String r2 = ", connectionId"
            java.lang.StringBuilder r1 = com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0.m(r9, r1, r12, r2)
            java.lang.String r2 = ", transactionId"
            r1.append(r2)
            r1.append(r11)
            java.lang.String r2 = ", "
            r1.append(r2)
            int r2 = r8.hashCode()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "FileTransfer"
            com.heytap.accessory.logging.SdkLog.i(r2, r1)
            java.lang.Object r1 = r8.mCallingAgent
            r3 = 0
            if (r1 == 0) goto Ld5
            com.heytap.accessory.file.FileTransfer$EventListener r1 = r8.mEventListener
            if (r1 == 0) goto Ld5
            boolean r1 = r8.checkReceiveParams(r12, r9, r11)
            if (r1 == 0) goto Lcc
            boolean r1 = r8.containsTransactionRequestKey(r9, r11)
            if (r1 == 0) goto Lcc
            com.heytap.accessory.file.a$a r1 = new com.heytap.accessory.file.a$a
            r1.<init>()
            r1.a = r9
            r1.b = r11
            r1.c = r12
            r8.putTransaction(r9, r11, r1)
            android.content.Context r1 = r8.mContext
            java.lang.String r1 = com.heytap.accessory.file.FTInitializer.getFileTransferPackageName(r1)
            java.lang.String r3 = r8.getContentURIAuthority()
            r4 = 0
            if (r3 == 0) goto Lad
            r5 = 2
            java.io.File r6 = new java.io.File     // Catch: java.lang.Exception -> L93
            r6.<init>(r12)     // Catch: java.lang.Exception -> L93
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L93
            r7.<init>(r0)     // Catch: java.lang.Exception -> L93
            boolean r0 = r6.createNewFile()     // Catch: java.lang.Exception -> L93
            r7.append(r0)     // Catch: java.lang.Exception -> L93
            java.lang.String r0 = r7.toString()     // Catch: java.lang.Exception -> L93
            com.heytap.accessory.logging.SdkLog.e(r2, r0)     // Catch: java.lang.Exception -> L93
            android.content.Context r0 = r8.mContext     // Catch: java.lang.Exception -> L93
            android.net.Uri r0 = androidx.core.content.FileProvider.getUriForFile(r0, r3, r6)     // Catch: java.lang.Exception -> L93
            if (r0 != 0) goto L8d
            java.lang.String r3 = "Cannot create the content URI !"
            com.heytap.accessory.logging.SdkLog.e(r2, r3)     // Catch: java.lang.Exception -> L8b
            boolean r3 = r6.delete()     // Catch: java.lang.Exception -> L8b
            if (r3 == 0) goto L84
            goto L9e
        L84:
            java.lang.String r3 = "temp file could not be deleted "
            com.heytap.accessory.logging.SdkLog.e(r2, r3)     // Catch: java.lang.Exception -> L8b
            goto L9e
        L8b:
            r3 = move-exception
            goto L95
        L8d:
            android.content.Context r3 = r8.mContext     // Catch: java.lang.Exception -> L8b
            r3.grantUriPermission(r1, r0, r5)     // Catch: java.lang.Exception -> L8b
            goto L9e
        L93:
            r3 = move-exception
            r0 = r4
        L95:
            r8.revokeUriPermission(r1, r0, r5)
            java.lang.String r0 = "Cannot create the File !"
            com.heytap.accessory.logging.SdkLog.e(r2, r0, r3)
            r0 = r4
        L9e:
            if (r0 != 0) goto Lae
            boolean r1 = r8.isInternalPath(r12)
            if (r1 != 0) goto La7
            goto Lae
        La7:
            java.lang.String r8 = "Content URI needs to be implemented for receiving to internal folders. Please refer to sdk documentation for more details"
            okio.Path$$ExternalSyntheticBUOutline0.m(r8)
            return
        Lad:
            r0 = r4
        Lae:
            if (r0 == 0) goto Lb4
            java.lang.String r4 = r0.toString()
        Lb4:
            com.heytap.accessory.file.FileTransfer$b r0 = r8.mHandler
            com.heytap.accessory.file.FileTransfer$$ExternalSyntheticLambda2 r1 = new com.heytap.accessory.file.FileTransfer$$ExternalSyntheticLambda2
            r1.<init>()
            r1.f$0 = r8
            r1.f$1 = r9
            r1.f$2 = r11
            r1.f$3 = r12
            r1.f$4 = r4
            java.lang.invoke.VarHandle.storeStoreFence()
            r0.post(r1)
            return
        Lcc:
            r8.putTransactionRequest(r9, r11, r3)
            java.lang.String r8 = "Wrong filepath or transaction id used"
            okio.Path$$ExternalSyntheticBUOutline0.m(r8)
            return
        Ld5:
            java.lang.String r12 = "Using invalid instance of FileTransfer(). Please re-register."
            com.heytap.accessory.logging.SdkLog.d(r2, r12)
            r8.putTransactionRequest(r9, r11, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.heytap.accessory.file.FileTransfer.receive(long, int, java.lang.String):void");
    }

    public void reject(long j, int i) {
        SdkLog.d(TAG, "file reject, connId: " + j + ", transId: " + i);
        if (this.mCallingAgent == null || this.mEventListener == null) {
            SdkLog.w(TAG, "Using invalid instance of FileTransfer(). Please re-register.");
            return;
        }
        if (!checkReceiveParams("", j, i) || !containsTransactionRequestKey(j, i)) {
            SdkLog.e(TAG, "Wrong transaction id used in reject");
            return;
        }
        removeTransaction(j, i);
        b bVar = this.mHandler;
        FileTransfer$$ExternalSyntheticLambda1 fileTransfer$$ExternalSyntheticLambda1 = new FileTransfer$$ExternalSyntheticLambda1(0);
        fileTransfer$$ExternalSyntheticLambda1.f$0 = this;
        fileTransfer$$ExternalSyntheticLambda1.f$1 = j;
        fileTransfer$$ExternalSyntheticLambda1.f$2 = i;
        VarHandle.storeStoreFence();
        bVar.post(fileTransfer$$ExternalSyntheticLambda1);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00b4 A[PHI: r21 r22 r23
  0x00b4: PHI (r21v3 java.lang.String) = 
  (r21v1 java.lang.String)
  (r21v1 java.lang.String)
  (r21v7 java.lang.String)
  (r21v7 java.lang.String)
  (r21v9 java.lang.String)
 binds: [B:89:0x020d, B:91:0x0215, B:77:0x01c6, B:75:0x01bf, B:33:0x00b0] A[DONT_GENERATE, DONT_INLINE]
  0x00b4: PHI (r22v3 com.heytap.accessory.file.a$a) = 
  (r22v1 com.heytap.accessory.file.a$a)
  (r22v1 com.heytap.accessory.file.a$a)
  (r22v4 com.heytap.accessory.file.a$a)
  (r22v4 com.heytap.accessory.file.a$a)
  (r22v6 com.heytap.accessory.file.a$a)
 binds: [B:89:0x020d, B:91:0x0215, B:77:0x01c6, B:75:0x01bf, B:33:0x00b0] A[DONT_GENERATE, DONT_INLINE]
  0x00b4: PHI (r23v3 java.lang.String) = 
  (r23v1 java.lang.String)
  (r23v1 java.lang.String)
  (r23v4 java.lang.String)
  (r23v4 java.lang.String)
  (r23v6 java.lang.String)
 binds: [B:89:0x020d, B:91:0x0215, B:77:0x01c6, B:75:0x01bf, B:33:0x00b0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x017e A[Catch: RemoteException | JSONException -> 0x0194, RemoteException | JSONException -> 0x0194, TRY_ENTER, TryCatch #10 {RemoteException | JSONException -> 0x0194, blocks: (B:64:0x013c, B:67:0x017e, B:67:0x017e, B:71:0x0196, B:71:0x0196, B:72:0x019b, B:72:0x019b, B:74:0x01a6, B:74:0x01a6, B:75:0x01bf, B:75:0x01bf, B:77:0x01c6, B:77:0x01c6), top: B:130:0x013c }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0196 A[Catch: RemoteException | JSONException -> 0x0194, RemoteException | JSONException -> 0x0194, TRY_LEAVE, TryCatch #10 {RemoteException | JSONException -> 0x0194, blocks: (B:64:0x013c, B:67:0x017e, B:67:0x017e, B:71:0x0196, B:71:0x0196, B:72:0x019b, B:72:0x019b, B:74:0x01a6, B:74:0x01a6, B:75:0x01bf, B:75:0x01bf, B:77:0x01c6, B:77:0x01c6), top: B:130:0x013c }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0253  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int send(com.heytap.accessory.bean.PeerAgent r26, android.net.Uri r27, java.lang.String r28) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 635
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.heytap.accessory.file.FileTransfer.send(com.heytap.accessory.bean.PeerAgent, android.net.Uri, java.lang.String):int");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void revokeUriPermission(int i) {
        String fileTransferPackageName = FTInitializer.getFileTransferPackageName(this.mContext);
        Uri uri = this.mTransactionUriMap.get(Integer.valueOf(i));
        if (uri != null) {
            revokeUriPermission(fileTransferPackageName, uri, 3);
        } else {
            BaseAgent$$ExternalSyntheticOutline0.m(i, "cannot find transactionId:", TAG);
        }
    }

    public FileTransfer(BaseJobAgent baseJobAgent, EventListener eventListener) {
        this(baseJobAgent, baseJobAgent.getApplicationContext(), eventListener);
    }

    public FileTransfer(BaseAgent baseAgent, EventListener eventListener) {
        this(baseAgent, baseAgent.getApplicationContext(), eventListener);
    }

    public void receive(long j, int i, Uri uri) {
        SdkLog.i(TAG, "receive receiveFileUri: " + uri + ", connectionId:" + j + ", transactionId:" + i + ", " + hashCode());
        if (this.mCallingAgent == null || this.mEventListener == null) {
            SdkLog.d(TAG, "Using invalid instance of FileTransfer(). Please re-register.");
            putTransactionRequest(j, i, false);
            return;
        }
        if (containsTransactionRequestKey(j, i)) {
            a.C0651a c0651a = new a.C0651a();
            c0651a.a = j;
            c0651a.b = i;
            c0651a.c = uri.toString();
            putTransaction(j, i, c0651a);
            String fileTransferPackageName = FTInitializer.getFileTransferPackageName(this.mContext);
            try {
                uri.toString();
                this.mContext.grantUriPermission(fileTransferPackageName, uri, 2);
            } catch (Exception e) {
                revokeUriPermission(fileTransferPackageName, uri, 2);
                SdkLog.e(TAG, "Error grantUriPermission!!", e);
            }
            b bVar = this.mHandler;
            FileTransfer$$ExternalSyntheticLambda4 fileTransfer$$ExternalSyntheticLambda4 = new FileTransfer$$ExternalSyntheticLambda4();
            fileTransfer$$ExternalSyntheticLambda4.f$0 = this;
            fileTransfer$$ExternalSyntheticLambda4.f$1 = j;
            fileTransfer$$ExternalSyntheticLambda4.f$2 = i;
            fileTransfer$$ExternalSyntheticLambda4.f$3 = uri;
            VarHandle.storeStoreFence();
            bVar.post(fileTransfer$$ExternalSyntheticLambda4);
            return;
        }
        SdkLog.d(TAG, "TransactionId: Given[" + i + "] not exist");
        putTransactionRequest(j, i, false);
        Path$$ExternalSyntheticBUOutline0.m("Wrong filepath or transaction id used");
    }

    public int send(PeerAgent peerAgent, Uri uri) {
        return send(peerAgent, uri, "");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int send(com.heytap.accessory.bean.PeerAgent r25, java.lang.String r26) throws org.json.JSONException, com.heytap.accessory.bean.UnSupportException {
        /*
            Method dump skipped, instructions count: 479
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.heytap.accessory.file.FileTransfer.send(com.heytap.accessory.bean.PeerAgent, java.lang.String):int");
    }
}
