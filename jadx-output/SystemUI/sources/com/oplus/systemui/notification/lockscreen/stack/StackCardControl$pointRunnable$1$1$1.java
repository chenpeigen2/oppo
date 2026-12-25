package com.oplus.systemui.notification.lockscreen.stack;

import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class StackCardControl$pointRunnable$1$1$1 implements Runnable {
    public /* synthetic */ NotificationStackScrollLayout $it;
    public /* synthetic */ StackCardControl this$0;

    @Override // java.lang.Runnable
    public final void run() {
        NotificationStackScrollLayout notificationStackScrollLayout = this.$it;
        StackCardControl stackCardControl = this.this$0;
        StackCardControl$pointRunnable$1 stackCardControl$pointRunnable$1 = new StackCardControl$pointRunnable$1(1);
        stackCardControl$pointRunnable$1.this$0 = stackCardControl;
        VarHandle.storeStoreFence();
        notificationStackScrollLayout.post(stackCardControl$pointRunnable$1);
    }
}
