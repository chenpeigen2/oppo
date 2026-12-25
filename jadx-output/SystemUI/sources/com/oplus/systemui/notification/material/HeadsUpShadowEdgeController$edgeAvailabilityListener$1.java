package com.oplus.systemui.notification.material;

import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class HeadsUpShadowEdgeController$edgeAvailabilityListener$1 implements Runnable {
    public /* synthetic */ HeadsUpShadowEdgeController this$0;

    @Override // java.lang.Runnable
    public final void run() {
        boolean currentAvailableState = this.this$0.getCurrentAvailableState();
        if (currentAvailableState != this.this$0.isShadowEdgeEnabled) {
            this.this$0.isShadowEdgeEnabled = currentAvailableState;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                OplusLockIconView$$ExternalSyntheticOutline0.m("onMaterialStateChange: curState=", "HeadsUpShadowEdgeController-->", "SystemUi--Notification", currentAvailableState);
            }
            this.this$0.refreshInternal(currentAvailableState);
        }
    }
}
