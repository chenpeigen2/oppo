package com.oplus.systemui.statusbar.notification.helper;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.oplus.uah.UAHResClient;
import com.oplus.uah.info.UAHEventRequest;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OsenseHelperImpl$requestQsScrollBoost$1 implements Runnable {
    public /* synthetic */ boolean $enable;
    public /* synthetic */ OsenseHelperImpl this$0;

    @Override // java.lang.Runnable
    public final void run() {
        boolean z = this.$enable;
        OsenseHelperImpl osenseHelperImpl = this.this$0;
        int i = osenseHelperImpl.qsScrollBoostHandle;
        if (z) {
            if (i > 0) {
                return;
            }
            UAHResClient uAHResClient = osenseHelperImpl.mUAHResClient;
            osenseHelperImpl.qsScrollBoostHandle = uAHResClient != null ? uAHResClient.acquireEvent(new UAHEventRequest(448, "", 3000, (ArrayList) null)) : 0;
        } else {
            if (i <= 0) {
                LogUtil.i$default("OsenseHelper", ListPopupWindow$$ExternalSyntheticOutline0.m(i, "invalid release handle: "), null, null, 12);
                return;
            }
            UAHResClient uAHResClient2 = osenseHelperImpl.mUAHResClient;
            if (uAHResClient2 != null) {
                uAHResClient2.release(this.this$0.qsScrollBoostHandle);
            }
            this.this$0.qsScrollBoostHandle = 0;
        }
        LogUtil.i$default("OsenseHelper", KeyguardLogger$$ExternalSyntheticOutline0.m("requestQsScrollBoost handle: ", this.this$0.qsScrollBoostHandle, " enable:", this.$enable), null, null, 12);
    }
}
