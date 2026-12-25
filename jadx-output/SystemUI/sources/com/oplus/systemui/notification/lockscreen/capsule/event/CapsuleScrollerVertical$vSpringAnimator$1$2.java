package com.oplus.systemui.notification.lockscreen.capsule.event;

import android.util.Log;
import com.android.systemui.shade.NotificationPanelViewController$$ExternalSyntheticOutline0;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class CapsuleScrollerVertical$vSpringAnimator$1$2 implements COUIDynamicAnimation.OnAnimationEndListener {
    public /* synthetic */ CapsuleScrollerVertical this$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        CapsuleScrollerVertical capsuleScrollerVertical = this.this$0;
        capsuleScrollerVertical.lastVSpringVelocity = f2;
        if (capsuleScrollerVertical.isDragger) {
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            StringBuilder sbM = NotificationPanelViewController$$ExternalSyntheticOutline0.m("V_SPRING, cancelled:", z, ", EndValue=", f, " velocity=");
            sbM.append(f2);
            sbM.append(" ");
            Log.d("SystemUi--Notification", "CapsuleScrollerVertical-->".concat(sbM.toString()));
        }
        capsuleScrollerVertical.onVerticalFlingEnd();
    }
}
