package com.heytap.accessory.stream;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.heytap.accessory.logging.SdkLog;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class StreamConnReceiver extends BroadcastReceiver {
    private String TAG = "StreamConnReceiver";

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        SdkLog.d(this.TAG, "onReceive");
        if (intent != null) {
            try {
                if (intent.getAction() == null || !StreamTransfer.ACTION_STREAM_TRANSFER_REQUESTED.equalsIgnoreCase(intent.getAction())) {
                    return;
                }
                SdkLog.i(this.TAG, "Intent action is " + intent.getAction());
                try {
                    String stringExtra = intent.getStringExtra("agentClass");
                    SdkLog.d(this.TAG, "onReceive: implClass" + stringExtra);
                    StreamTransfer streamTransfer = (StreamTransfer) StreamTransferManager.g.get(stringExtra);
                    if (streamTransfer != null) {
                        streamTransfer.informIncomingSTRequest(context, intent);
                    } else {
                        SdkLog.e(this.TAG, "onReceive:streamTransfer is null");
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } catch (Exception e2) {
                SdkLog.e(this.TAG, "StreamConnReceiver receive exception", e2);
            }
        }
    }
}
