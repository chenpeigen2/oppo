package com.oplus.systemui.notification.lockscreen.capsule.event;

import com.android.systemui.statusbar.notification.OplusPhysicsPropertyAnimator$$ExternalSyntheticOutline0;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.oplus.systemui.notification.lockscreen.config.CapsuleConfig;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class CapsuleScrollerHorizontal$springAnimator$1$1 implements COUIDynamicAnimation.OnAnimationUpdateListener {
    public /* synthetic */ CapsuleScrollerHorizontal this$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
    public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        CapsuleScrollerHorizontal capsuleScrollerHorizontal = this.this$0;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            OplusPhysicsPropertyAnimator$$ExternalSyntheticOutline0.m("springAnimator hScrollSpring, NewValue=", f, "CapsuleScrollerHorizontal-->", "SystemUi--Notification");
        }
        if (Math.abs(f) >= CapsuleConfig.INSTANCE.getItemWidthMultiCard()) {
            capsuleScrollerHorizontal.getHostLayoutHelper().getAmbientState().setHorizontalBackFling(true);
        }
        int i = (int) f;
        if (i != ((int) capsuleScrollerHorizontal.finalXAmount)) {
            capsuleScrollerHorizontal.capsuleContainer.customOverScrollToX(i);
        }
    }
}
