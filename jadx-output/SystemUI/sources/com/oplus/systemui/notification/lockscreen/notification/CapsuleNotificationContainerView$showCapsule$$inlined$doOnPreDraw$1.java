package com.oplus.systemui.notification.lockscreen.notification;

import android.util.Log;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class CapsuleNotificationContainerView$showCapsule$$inlined$doOnPreDraw$1 implements Runnable {
    public /* synthetic */ CapsuleNotificationCardView $hiddenView$inlined;
    public /* synthetic */ CapsuleNotificationCardView $shownView$inlined;
    public /* synthetic */ CapsuleNotificationCardView $this_doOnPreDraw;
    public /* synthetic */ CapsuleNotificationContainerView this$0;

    @Override // java.lang.Runnable
    public final void run() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "CapsuleNotificationContainerView-->".concat("showCapsule step2 doOnPreDraw by " + this.$shownView$inlined));
        }
        this.$shownView$inlined.transformFrom(this.$hiddenView$inlined);
        CapsuleNotificationContainerView capsuleNotificationContainerView = this.this$0;
        capsuleNotificationContainerView.isPreparingTransform = false;
        CapsuleNotificationCardView capsuleNotificationCardView = this.$hiddenView$inlined;
        CapsuleNotificationCardView capsuleNotificationCardView2 = this.$shownView$inlined;
        CapsuleNotificationContainerView$showCapsule$6$2 capsuleNotificationContainerView$showCapsule$6$2 = new CapsuleNotificationContainerView$showCapsule$6$2();
        capsuleNotificationContainerView$showCapsule$6$2.$hiddenView = capsuleNotificationCardView;
        capsuleNotificationContainerView$showCapsule$6$2.$shownView = capsuleNotificationCardView2;
        capsuleNotificationContainerView$showCapsule$6$2.this$0 = capsuleNotificationContainerView;
        VarHandle.storeStoreFence();
        capsuleNotificationCardView.transformTo(capsuleNotificationCardView2, capsuleNotificationContainerView$showCapsule$6$2);
    }
}
