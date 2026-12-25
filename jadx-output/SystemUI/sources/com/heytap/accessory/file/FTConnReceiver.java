package com.heytap.accessory.file;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.heytap.accessory.logging.SdkLog;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class FTConnReceiver extends BroadcastReceiver {
    private String TAG = "FTConnReceiver";

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        SdkLog.d(this.TAG, "onReceive");
        if (intent != null) {
            try {
                if (intent.getAction() == null || !FileTransfer.ACTION_AFP_FILE_TRANSFER_REQUESTED.equalsIgnoreCase(intent.getAction())) {
                    return;
                }
                SdkLog.i(this.TAG, "Intent action is " + intent.getAction());
                String stringExtra = intent.getStringExtra("agentClass");
                Log.d(this.TAG, "onReceive: implClass" + stringExtra);
                FileTransfer fileTransfer = (FileTransfer) FileTransferManager.a(context).b.get(stringExtra);
                if (fileTransfer != null) {
                    fileTransfer.informIncomingFTRequest(intent);
                } else {
                    Log.e(this.TAG, "onReceive:fileTransfer is null");
                }
            } catch (Exception e) {
                SdkLog.e(this.TAG, "FTConnReceiver receive exception", e);
            }
        }
    }
}
