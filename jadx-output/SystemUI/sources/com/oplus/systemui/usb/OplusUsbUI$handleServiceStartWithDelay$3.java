package com.oplus.systemui.usb;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusUsbUI$handleServiceStartWithDelay$3 implements Runnable {
    public /* synthetic */ Context $context;
    public /* synthetic */ Intent $serverIntent;
    public /* synthetic */ OplusUsbUI this$0;

    @Override // java.lang.Runnable
    public final void run() {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.this$0.mLastValidVdmDataTime;
        boolean z = !this.this$0.mReceivedVdmData.get() && jCurrentTimeMillis >= 300;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
            Log.d("SystemUi--Common", "OplusUsbUI-->".concat("handleServiceStartWithDelay: delay timeout, shouldStartService: " + z + ", timeSinceLastValidVdm: " + jCurrentTimeMillis));
        }
        if (z) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                Log.d("SystemUi--Common", "OplusUsbUI-->handleServiceStartWithDelay: start UsbService");
            }
            OplusUsbBackend.getInstance(this.$context).setIsServiceRunning(true);
            this.$context.startService(this.$serverIntent);
        }
    }
}
