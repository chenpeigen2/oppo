package com.oplus.systemui.statusbar.notification.helper;

import android.util.Log;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger$$ExternalSyntheticOutline0;
import com.oplus.uah.UAHResClient;
import com.oplus.uah.info.UAHEventRequest;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OsenseHelperImpl$requestSystemUiSwipeBoost$1 implements Runnable {
    public /* synthetic */ boolean $enable;
    public /* synthetic */ int $timeout;
    public /* synthetic */ OsenseHelperImpl this$0;

    @Override // java.lang.Runnable
    public final void run() {
        if (this.$enable) {
            int i = this.$timeout;
            if (i <= 0) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                    KeyguardService$$ExternalSyntheticOutline0.m(i, "requestSystemUiSwipeBoost invalid time: ", "OsenseHelper-->", "SystemUi--Notification");
                    return;
                }
                return;
            }
            OsenseHelperImpl osenseHelperImpl = this.this$0;
            if (osenseHelperImpl.systemUiSwipeBoostHandle > 0) {
                return;
            }
            UAHResClient uAHResClient = osenseHelperImpl.mUAHResClient;
            osenseHelperImpl.systemUiSwipeBoostHandle = uAHResClient != null ? uAHResClient.acquireEvent(new UAHEventRequest(97, "", this.$timeout, (ArrayList) null)) : 0;
        } else {
            OsenseHelperImpl osenseHelperImpl2 = this.this$0;
            if (osenseHelperImpl2.systemUiSwipeBoostHandle <= 0) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                    KeyguardService$$ExternalSyntheticOutline0.m(osenseHelperImpl2.systemUiSwipeBoostHandle, "invalid release handle: ", "OsenseHelper-->", "SystemUi--Notification");
                    return;
                }
                return;
            }
            UAHResClient uAHResClient2 = osenseHelperImpl2.mUAHResClient;
            if (uAHResClient2 != null) {
                uAHResClient2.release(this.this$0.systemUiSwipeBoostHandle);
            }
            this.this$0.systemUiSwipeBoostHandle = 0;
        }
        OsenseHelperImpl osenseHelperImpl3 = this.this$0;
        boolean z = this.$enable;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", MobileInputLogger$$ExternalSyntheticOutline0.m("requestSystemUiSwipeBoost handle: ", osenseHelperImpl3.systemUiSwipeBoostHandle, " enable:", "OsenseHelper-->", z));
        }
    }
}
