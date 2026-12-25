package com.oplus.systemui.navigationbar.gesture.sidegesture;

import android.os.RemoteException;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class SideGestureDetector$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ SideGestureDetector f$0;
    public /* synthetic */ boolean f$1;

    @Override // java.lang.Runnable
    public final void run() {
        SideGestureDetector sideGestureDetector = this.f$0;
        boolean z = this.f$1;
        if (sideGestureDetector.mNotificationManager != null && sideGestureDetector.mContext.checkSelfPermission("android.permission.MANAGE_TOAST_RATE_LIMITING") == 0) {
            try {
                sideGestureDetector.mNotificationManager.setToastRateLimitingEnabled(z);
            } catch (RemoteException e) {
                LogUtil.e(LogUtil.TAG_NAVBAR, "SideGestureDetector", "setToastRateLimitingEnabled error", e);
            }
        }
    }
}
