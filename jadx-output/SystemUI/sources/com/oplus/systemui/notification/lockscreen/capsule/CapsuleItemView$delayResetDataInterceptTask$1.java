package com.oplus.systemui.notification.lockscreen.capsule;

import com.oplus.systemui.notification.lockscreen.capsule.CapsuleItemView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class CapsuleItemView$delayResetDataInterceptTask$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object this$0;

    public /* synthetic */ CapsuleItemView$delayResetDataInterceptTask$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                if (((CapsuleItemView) this.this$0).bindStackView == null) {
                    ((CapsuleItemView) this.this$0).getBindDataInterceptor().unIntercept();
                    break;
                }
                break;
            default:
                CapsuleItemView.CapsuleItemProxy.ExtStateUnbindWatchdog.access$handleUnbindTimeout((CapsuleItemView.CapsuleItemProxy.ExtStateUnbindWatchdog) this.this$0);
                break;
        }
    }
}
