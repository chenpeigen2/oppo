package com.oplus.systemui.notification.lockscreen.capsule;

import com.oplusos.systemui.common.util.GlobalUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class NotificationCapsuleContainerTouchHandler$checkIfNeedCancelTouchEvent$cancelTouchEvent$1$1 implements Runnable {
    public /* synthetic */ String $reason;
    public /* synthetic */ NotificationCapsuleContainer $this_apply;
    public /* synthetic */ NotificationCapsuleContainerTouchHandler this$0;

    @Override // java.lang.Runnable
    public final void run() {
        this.this$0.dataChangeInterceptor.unIntercept();
        GlobalUtils.sendCancelMotionEvent(this.$this_apply, this.$reason);
    }
}
