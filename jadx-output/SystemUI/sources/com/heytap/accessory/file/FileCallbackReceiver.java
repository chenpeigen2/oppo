package com.heytap.accessory.file;

import android.os.Bundle;
import android.os.ResultReceiver;
import com.heytap.accessory.constant.AFConstants;
import com.heytap.accessory.file.FileTransfer;
import com.heytap.accessory.file.model.MultiTransferErrorMsg;
import com.heytap.accessory.file.model.TransferCompleteMsg;
import com.heytap.accessory.file.model.TransferErrorMsg;
import com.heytap.accessory.file.model.TransferProgress;
import com.heytap.accessory.logging.SdkLog;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class FileCallbackReceiver extends ResultReceiver {
    public FileTransfer.c a;

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i, Bundle bundle) throws JSONException {
        String string = bundle.getString("CallBackJson");
        if (string != null) {
            switch (i) {
                case AFConstants.RESULT_FILE_TRANSFER_SETUP_RSP /* 99 */:
                    TransferProgress transferProgress = new TransferProgress();
                    try {
                        transferProgress.fromJSON(string);
                        SdkLog.i("FileCallbackReceiver", "onReceiveResult mConnectionId:" + transferProgress.getConnectionId() + " mTransactionId：" + transferProgress.getTransactionId());
                        ((FileTransfer.a) this.a).getClass();
                        SdkLog.d("FileTransfer", "onTransferRequested");
                        break;
                    } catch (Exception e) {
                        SdkLog.e("FileCallbackReceiver", "onSetupRsp ex:" + e);
                        return;
                    }
                case 100:
                    TransferProgress transferProgress2 = new TransferProgress();
                    try {
                        transferProgress2.fromJSON(string);
                        ((FileTransfer.a) this.a).onProgressChanged(transferProgress2.getConnectionId(), transferProgress2.getTransactionId(), (int) transferProgress2.getProgress());
                        break;
                    } catch (JSONException e2) {
                        SdkLog.e("FileCallbackReceiver", "onProgressChange ex:" + e2);
                        return;
                    }
                case 101:
                    TransferCompleteMsg transferCompleteMsg = new TransferCompleteMsg();
                    transferCompleteMsg.a = 0L;
                    transferCompleteMsg.b = 0;
                    transferCompleteMsg.c = "";
                    transferCompleteMsg.d = "";
                    try {
                        SdkLog.i("FileCallbackReceiver", "Transfer Complete:".concat(string));
                        transferCompleteMsg.fromJSON(string);
                        long connectionId = transferCompleteMsg.getConnectionId();
                        int transactionId = transferCompleteMsg.getTransactionId();
                        String sourcePath = transferCompleteMsg.getSourcePath();
                        String destPath = transferCompleteMsg.getDestPath();
                        int length = destPath.length();
                        FileTransfer.c cVar = this.a;
                        if (length == 0) {
                            ((FileTransfer.a) cVar).onTransferCompleted(connectionId, transactionId, sourcePath, 0);
                        } else {
                            ((FileTransfer.a) cVar).onTransferCompleted(connectionId, transactionId, destPath, 0);
                        }
                        break;
                    } catch (JSONException e3) {
                        SdkLog.e("FileCallbackReceiver", "onTransferComplete ex:" + e3);
                        return;
                    }
                case 102:
                    SdkLog.e("FileCallbackReceiver", "RESULT_FILE_TRANSFER_ERROR");
                    TransferErrorMsg transferErrorMsg = new TransferErrorMsg();
                    transferErrorMsg.a = -1L;
                    transferErrorMsg.b = -1;
                    transferErrorMsg.c = -1;
                    try {
                        JSONObject jSONObject = new JSONObject(string);
                        transferErrorMsg.a = jSONObject.getLong(AFConstants.EXTRA_CONNECTION_ID);
                        transferErrorMsg.b = jSONObject.getInt("transactionId");
                        transferErrorMsg.c = jSONObject.getInt("errorCode");
                        jSONObject.getString("errorMsg");
                        ((FileTransfer.a) this.a).onTransferCompleted(transferErrorMsg.getConnectionId(), transferErrorMsg.getTransactionId(), null, transferErrorMsg.getErrorCode());
                        break;
                    } catch (JSONException e4) {
                        SdkLog.e("FileCallbackReceiver", "onTransferError ex:" + e4);
                        return;
                    }
                case 103:
                    SdkLog.e("FileCallbackReceiver", "RESULT_FILE_TRANSFER_CANCEL_ALL");
                    MultiTransferErrorMsg multiTransferErrorMsg = new MultiTransferErrorMsg();
                    multiTransferErrorMsg.a = null;
                    multiTransferErrorMsg.b = -1;
                    try {
                        multiTransferErrorMsg.fromJSON(string);
                        ((FileTransfer.a) this.a).a(multiTransferErrorMsg.getErrorCode(), multiTransferErrorMsg.getTransactionIds());
                        break;
                    } catch (JSONException e5) {
                        SdkLog.e("FileCallbackReceiver", "onCancelAll ex:" + e5);
                        return;
                    }
                default:
                    SdkLog.e("FileCallbackReceiver", "Wrong resultCode:" + i);
                    break;
            }
        }
    }
}
