package com.android.systemui.statusbar.notification.stack;

import android.view.MotionEvent;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import java.util.function.Supplier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class NotificationStackScrollLayoutController$TouchHandler$$ExternalSyntheticLambda2 implements Supplier {
    public /* synthetic */ NotificationStackScrollLayoutController.TouchHandler f$0;
    public /* synthetic */ MotionEvent f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ boolean f$4;
    public /* synthetic */ boolean f$5;

    @Override // java.util.function.Supplier
    public final Object get() {
        MotionEvent motionEvent = this.f$1;
        boolean z = this.f$2;
        boolean z2 = this.f$3;
        boolean z3 = this.f$4;
        boolean z4 = this.f$5;
        StringBuilder sb = new StringBuilder("onInterceptTouchEvent: ");
        sb.append(NotificationStackScrollLayoutController.TouchHandler.motionEventToDebugString(motionEvent));
        sb.append(", swipeWantsIt: ");
        sb.append(z);
        sb.append(", scrollWantsIt: ");
        KeyguardLogger$$ExternalSyntheticOutline0.m(", expandWantsIt: ", ", longPressWantsIt: ", sb, z2, z3);
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(", hunWantsIt: false, lockscreenExpandWantsIt: false", sb, z4);
    }
}
