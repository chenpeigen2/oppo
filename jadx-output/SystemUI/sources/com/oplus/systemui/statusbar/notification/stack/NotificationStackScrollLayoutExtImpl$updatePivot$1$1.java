package com.oplus.systemui.statusbar.notification.stack;

import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotificationStackScrollLayoutExtImpl$updatePivot$1$1 implements Runnable {
    public /* synthetic */ NotificationStackScrollLayout $it;

    @Override // java.lang.Runnable
    public final void run() {
        this.$it.setPivotX(r0.getWidth() / 2.0f);
        this.$it.setPivotY(r3.getHeight() / 2.0f);
    }
}
