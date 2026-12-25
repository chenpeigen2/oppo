package com.oplus.systemui.notification.lockscreen.statemanager;

import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotificationDisplayRectCallbackWrapper$dispatchRunnable$1 implements Runnable {
    public /* synthetic */ NotificationDisplayRectCallbackWrapper this$0;

    @Override // java.lang.Runnable
    public final void run() {
        float f = this.this$0.lastTop;
        float f2 = this.this$0.lastBottom;
        int size = this.this$0.callbacks.size();
        StringBuilder sbM = MonoSpline$$ExternalSyntheticOutline0.m("[dispatchDisplayRect] top=", f, ", bottom=", f2, ", callbacks=");
        sbM.append(size);
        LogUtil.i$default(LogUtil.TAG_NOTIFICATION, "NotificationDisplayRectCallbackWrapper", sbM.toString(), null, 8);
        NotificationDisplayRectCallbackWrapper notificationDisplayRectCallbackWrapper = this.this$0;
        NotificationDisplayRectCallbackWrapper$dispatchRunnable$1$$ExternalSyntheticLambda0 notificationDisplayRectCallbackWrapper$dispatchRunnable$1$$ExternalSyntheticLambda0 = new NotificationDisplayRectCallbackWrapper$dispatchRunnable$1$$ExternalSyntheticLambda0();
        notificationDisplayRectCallbackWrapper$dispatchRunnable$1$$ExternalSyntheticLambda0.f$0 = f;
        notificationDisplayRectCallbackWrapper$dispatchRunnable$1$$ExternalSyntheticLambda0.f$1 = f2;
        VarHandle.storeStoreFence();
        NotificationDisplayRectCallbackWrapper.access$notifyCallbacks(notificationDisplayRectCallbackWrapper, notificationDisplayRectCallbackWrapper$dispatchRunnable$1$$ExternalSyntheticLambda0);
    }
}
