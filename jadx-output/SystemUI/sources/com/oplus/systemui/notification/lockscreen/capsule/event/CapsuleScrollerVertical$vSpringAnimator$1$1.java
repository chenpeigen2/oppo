package com.oplus.systemui.notification.lockscreen.capsule.event;

import android.util.Log;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.oplus.systemui.notification.lockscreen.config.CapsuleConfig;
import com.oplus.systemui.notification.lockscreen.config.CapsuleDebug;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class CapsuleScrollerVertical$vSpringAnimator$1$1 implements COUIDynamicAnimation.OnAnimationUpdateListener {
    public /* synthetic */ CapsuleScrollerVertical this$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
    public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        CapsuleScrollerVertical capsuleScrollerVertical = this.this$0;
        capsuleScrollerVertical.lastVSpringVelocity = f2;
        if (CapsuleDebug.INSTANCE.getLogSwitchItemViewUpdate() && LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "CapsuleScrollerVertical-->".concat("V_SPRING," + capsuleScrollerVertical.isDragger + " NewValue=" + f));
        }
        if (!capsuleScrollerVertical.isDragger) {
            CapsuleConfig.INSTANCE.getClass();
            if (!CapsuleConfig.isLightOs || !capsuleScrollerVertical.isLightOsFling) {
                capsuleScrollerVertical.capsuleContainerController.customOverScrollToY(-f);
                return;
            }
        }
        CapsuleScrollerVertical.access$scrollToDiff(capsuleScrollerVertical, f);
    }
}
