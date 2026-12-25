package com.android.systemui.statusbar.notification.stack;

import android.view.MotionEvent;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import java.util.function.Supplier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class NotificationStackScrollLayoutController$TouchHandler$$ExternalSyntheticLambda0 implements Supplier {
    public /* synthetic */ NotificationStackScrollLayoutController.TouchHandler f$0;
    public /* synthetic */ MotionEvent f$1;

    @Override // java.util.function.Supplier
    public final Object get() {
        return "onTouchEvent: expansion finished, ev: ".concat(NotificationStackScrollLayoutController.TouchHandler.motionEventToDebugString(this.f$1));
    }
}
