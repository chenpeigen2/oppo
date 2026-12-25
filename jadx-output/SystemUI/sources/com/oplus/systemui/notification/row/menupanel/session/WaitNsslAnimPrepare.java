package com.oplus.systemui.notification.row.menupanel.session;

import android.os.Handler;
import android.os.Looper;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class WaitNsslAnimPrepare implements OverlayMenuPrepare {
    public boolean cancelled;
    private final Handler mainHandler = new Handler(Looper.getMainLooper());
    private final NotificationStackScrollLayout nssl;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.row.menupanel.session.WaitNsslAnimPrepare$start$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ WaitNsslAnimPrepare$start$ready$1 $ready;
        public /* synthetic */ NotificationStackScrollLayout $stack;
        public /* synthetic */ WaitNsslAnimPrepare this$0;

        @Override // java.lang.Runnable
        public final void run() {
            if (this.this$0.cancelled) {
                return;
            }
            this.$stack.post(this.$ready);
        }
    }

    public WaitNsslAnimPrepare(NotificationStackScrollLayout notificationStackScrollLayout) {
        this.nssl = notificationStackScrollLayout;
    }

    @Override // com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPrepare
    public final void cancel() {
        this.cancelled = true;
    }

    @Override // com.oplus.systemui.notification.row.menupanel.session.OverlayMenuPrepare
    public void start(OverlayMenuPrepareCallback overlayMenuPrepareCallback) {
        this.cancelled = false;
        WaitNsslAnimPrepare$start$ready$1 waitNsslAnimPrepare$start$ready$1 = new WaitNsslAnimPrepare$start$ready$1();
        waitNsslAnimPrepare$start$ready$1.this$0 = this;
        waitNsslAnimPrepare$start$ready$1.$callback = overlayMenuPrepareCallback;
        VarHandle.storeStoreFence();
        NotificationStackScrollLayout notificationStackScrollLayout = this.nssl;
        if (notificationStackScrollLayout == null || !notificationStackScrollLayout.mStateAnimator.isRunning()) {
            if (notificationStackScrollLayout != null) {
                notificationStackScrollLayout.post(waitNsslAnimPrepare$start$ready$1);
                return;
            } else {
                this.mainHandler.post(waitNsslAnimPrepare$start$ready$1);
                return;
            }
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$stack = notificationStackScrollLayout;
        anonymousClass1.$ready = waitNsslAnimPrepare$start$ready$1;
        VarHandle.storeStoreFence();
        notificationStackScrollLayout.runAfterAnimationFinished$1(anonymousClass1);
    }
}
