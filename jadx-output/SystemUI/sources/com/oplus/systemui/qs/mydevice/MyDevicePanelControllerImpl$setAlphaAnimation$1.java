package com.oplus.systemui.qs.mydevice;

import android.animation.Animator;
import com.oplusos.systemui.notification.logger.OplusNotificationLogger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class MyDevicePanelControllerImpl$setAlphaAnimation$1 implements Animator.AnimatorListener {
    public /* synthetic */ MyDevicePanelControllerImpl this$0;

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        OplusNotificationLogger.logDevicePanel("MyDevicePanelControllerImpl", "setAlphaAnimation onAnimationEnd mDevicePanelShowState: " + this.this$0.mDevicePanelShowState);
        MyDevicePanelControllerImpl myDevicePanelControllerImpl = this.this$0;
        if (myDevicePanelControllerImpl.mDevicePanelShowState) {
            myDevicePanelControllerImpl.getView().setVisibility(0);
        } else {
            myDevicePanelControllerImpl.getView().setVisibility(4);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        OplusNotificationLogger.logDevicePanel("MyDevicePanelControllerImpl", "setAlphaAnimation onAnimationStart");
        this.this$0.getView().setVisibility(0);
    }
}
