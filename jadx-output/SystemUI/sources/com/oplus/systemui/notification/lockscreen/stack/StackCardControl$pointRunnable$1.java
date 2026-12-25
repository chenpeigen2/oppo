package com.oplus.systemui.notification.lockscreen.stack;

import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.oplus.systemui.notification.lockscreen.statistic.LockScreenStatisticUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class StackCardControl$pointRunnable$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ StackCardControl this$0;

    public /* synthetic */ StackCardControl$pointRunnable$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                NotificationStackScrollLayout view = ((NotificationStackScrollLayoutController) this.this$0.nsslController.get()).getView();
                if (view != null) {
                    StackCardControl stackCardControl = this.this$0;
                    StackCardControl$pointRunnable$1$1$1 stackCardControl$pointRunnable$1$1$1 = new StackCardControl$pointRunnable$1$1$1();
                    stackCardControl$pointRunnable$1$1$1.$it = view;
                    stackCardControl$pointRunnable$1$1$1.this$0 = stackCardControl;
                    VarHandle.storeStoreFence();
                    view.postOnAnimation(stackCardControl$pointRunnable$1$1$1);
                    break;
                }
                break;
            default:
                LockScreenStatisticUtil.incrementOneCounter(this.this$0.getHasNotificationStacked() ? LockScreenStatisticUtil.KEY_STACK_EXPAND_WITH_TAIL_COUNT : LockScreenStatisticUtil.KEY_STACK_EXPAND_FLAT_COUNT);
                break;
        }
    }
}
