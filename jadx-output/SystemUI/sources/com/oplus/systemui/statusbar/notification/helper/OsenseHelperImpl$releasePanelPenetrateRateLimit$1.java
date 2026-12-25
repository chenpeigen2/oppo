package com.oplus.systemui.statusbar.notification.helper;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.oplus.uah.UAHResClient;
import com.oplus.uah.info.UAHEventRequest;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OsenseHelperImpl$releasePanelPenetrateRateLimit$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OsenseHelperImpl this$0;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                int i = this.this$0.mPenetrateRateLimitHandle;
                if (i > 0) {
                    LogUtil.i$default("OsenseHelper", ListPopupWindow$$ExternalSyntheticOutline0.m(i, "releasePanelPenetrateRateLimit handle: "), null, null, 12);
                    UAHResClient uAHResClient = this.this$0.mUAHResClient;
                    if (uAHResClient != null) {
                        uAHResClient.release(this.this$0.mPenetrateRateLimitHandle);
                    }
                    this.this$0.mPenetrateRateLimitHandle = 0;
                    break;
                } else {
                    LogUtil.i$default("OsenseHelper", ListPopupWindow$$ExternalSyntheticOutline0.m(i, "invalid release handle: "), null, null, 12);
                    break;
                }
            default:
                OsenseHelperImpl osenseHelperImpl = this.this$0;
                if (osenseHelperImpl.mPenetrateRateLimitHandle <= 0) {
                    UAHResClient uAHResClient2 = osenseHelperImpl.mUAHResClient;
                    osenseHelperImpl.mPenetrateRateLimitHandle = uAHResClient2 != null ? uAHResClient2.acquireEvent(new UAHEventRequest(413, "", 3600000, (ArrayList) null)) : 0;
                    int i2 = this.this$0.mPenetrateRateLimitHandle;
                    if (i2 > 0) {
                        LogUtil.i$default("OsenseHelper", ListPopupWindow$$ExternalSyntheticOutline0.m(i2, "requestPanelPenetrateRateLimit success handle:"), null, null, 12);
                        break;
                    }
                }
                break;
        }
    }
}
