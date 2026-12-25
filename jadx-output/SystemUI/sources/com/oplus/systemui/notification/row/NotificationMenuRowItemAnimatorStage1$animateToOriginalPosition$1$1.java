package com.oplus.systemui.notification.row;

import android.view.View;
import android.view.ViewGroup;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class NotificationMenuRowItemAnimatorStage1$animateToOriginalPosition$1$1 implements COUIDynamicAnimation.OnAnimationUpdateListener {
    public /* synthetic */ View $child;
    public /* synthetic */ int $childIndex;
    public /* synthetic */ ViewGroup $container;
    public /* synthetic */ View $parent;
    public /* synthetic */ float $toX;
    public /* synthetic */ NotificationMenuRowItemAnimatorStage1 this$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
    public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        NotificationMenuRowItemAnimatorStage1 notificationMenuRowItemAnimatorStage1 = this.this$0;
        NotificationMenuViewMetaBallDeviceParams notificationMenuViewMetaBallDeviceParams = notificationMenuRowItemAnimatorStage1.deviceParams;
        float f3 = this.$toX;
        float translationDelete = notificationMenuRowItemAnimatorStage1.getTranslationDelete() + f;
        boolean z = notificationMenuViewMetaBallDeviceParams.isRtl;
        float f4 = z ? f3 + translationDelete : f3 - translationDelete;
        if (!z ? f4 < 0.0f : f4 > 0.0f) {
            f4 = 0.0f;
        }
        this.$child.setTranslationX(f4);
        if (this.$childIndex == 0) {
            notificationMenuRowItemAnimatorStage1.childChangeShape(this.$container, this.$parent, this.$child);
        }
        notificationMenuRowItemAnimatorStage1.viewInfo.updateMetaBall();
    }
}
