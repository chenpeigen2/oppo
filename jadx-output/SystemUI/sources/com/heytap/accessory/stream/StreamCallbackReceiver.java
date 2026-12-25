package com.heytap.accessory.stream;

import android.os.Bundle;
import android.os.ResultReceiver;
import com.heytap.accessory.constant.AFConstants;
import com.heytap.accessory.file.model.TransferProgress;
import com.heytap.accessory.logging.SdkLog;
import com.heytap.accessory.stream.StreamTransfer;
import com.heytap.accessory.stream.model.MultiTransferErrorMsg;
import com.heytap.accessory.stream.model.TransferErrorMsg;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class StreamCallbackReceiver extends ResultReceiver {
    public StreamTransfer.b a;

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i, Bundle bundle) throws JSONException {
        String string = bundle.getString("CallBackJson");
        switch (i) {
            case AFConstants.RESULT_FILE_TRANSFER_SETUP_RSP /* 99 */:
                TransferProgress transferProgress = new TransferProgress();
                try {
                    transferProgress.fromJSON(string);
                    SdkLog.i("StreamCallbackReceiver", "onReceiveResult mConnectionId:" + transferProgress.getConnectionId() + " mTransactionId:" + transferProgress.getTransactionId());
                    this.a.getClass();
                    break;
                } catch (Exception e) {
                    SdkLog.e("StreamCallbackReceiver", "onTransferSetupRsp ex:" + e);
                    return;
                }
            case 100:
            default:
                SdkLog.e("StreamCallbackReceiver", "Wrong resultCode");
                break;
            case 101:
                int i2 = bundle.getInt("transactionId");
                long j = bundle.getLong(AFConstants.EXTRA_CONNECTION_ID);
                SdkLog.i("StreamCallbackReceiver", "Transfer Complete,transactionId:" + i2);
                ((StreamTransfer.a) this.a).onTransferCompleted(j, i2, 0);
                break;
            case 102:
                SdkLog.e("StreamCallbackReceiver", "ST Error");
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
                    long connectionId = transferErrorMsg.getConnectionId();
                    int transactionId = transferErrorMsg.getTransactionId();
                    int errorCode = transferErrorMsg.getErrorCode();
                    SdkLog.w("StreamCallbackReceiver", "transactionId:" + transactionId + " errorCode:" + errorCode);
                    ((StreamTransfer.a) this.a).onTransferCompleted(connectionId, transactionId, errorCode);
                    break;
                } catch (JSONException e2) {
                    SdkLog.e("StreamCallbackReceiver", "onTransferError ex:" + e2);
                    return;
                }
            case 103:
                MultiTransferErrorMsg multiTransferErrorMsg = new MultiTransferErrorMsg();
                multiTransferErrorMsg.a = null;
                multiTransferErrorMsg.b = -1;
                try {
                    multiTransferErrorMsg.fromJSON(string);
                    int[] transactionIds = multiTransferErrorMsg.getTransactionIds();
                    int errorCode2 = multiTransferErrorMsg.getErrorCode();
                    SdkLog.w("StreamCallbackReceiver", "onCancelAllCompleted  errorCode:" + errorCode2);
                    ((StreamTransfer.a) this.a).a(errorCode2, transactionIds);
                    break;
                } catch (JSONException e3) {
                    SdkLog.e("StreamCallbackReceiver", "onMultiTransferError ex:" + e3);
                    return;
                }
        }
    }
}
