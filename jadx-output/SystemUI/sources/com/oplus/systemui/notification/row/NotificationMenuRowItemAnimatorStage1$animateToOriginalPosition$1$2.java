package com.oplus.systemui.notification.row;

import android.view.View;
import android.view.ViewGroup;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class NotificationMenuRowItemAnimatorStage1$animateToOriginalPosition$1$2 implements COUIDynamicAnimation.OnAnimationEndListener {
    public /* synthetic */ View $child;
    public /* synthetic */ int $childIndex;
    public /* synthetic */ ViewGroup $container;
    public /* synthetic */ View $parent;
    public /* synthetic */ float $toX;
    public /* synthetic */ NotificationMenuRowItemAnimatorStage1 this$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        NotificationMenuRowItemAnimatorStage1 notificationMenuRowItemAnimatorStage1 = this.this$0;
        notificationMenuRowItemAnimatorStage1.animMap.remove(this.$child);
        NotificationMenuViewMetaBallDeviceParams notificationMenuViewMetaBallDeviceParams = notificationMenuRowItemAnimatorStage1.deviceParams;
        float f3 = this.$toX;
        float translationDelete = notificationMenuRowItemAnimatorStage1.getTranslationDelete();
        boolean z2 = notificationMenuViewMetaBallDeviceParams.isRtl;
        float f4 = z2 ? f3 + translationDelete : f3 - translationDelete;
        if (!z2 ? f4 < 0.0f : f4 > 0.0f) {
            f4 = 0.0f;
        }
        if (this.$childIndex == 0) {
            notificationMenuRowItemAnimatorStage1.childChangeShape(this.$container, this.$parent, this.$child);
        }
        NotificationMenuRowItemAnimatorStage1.logAndSetTranslationX(this.$child, f4, "spring success");
        notificationMenuRowItemAnimatorStage1.viewInfo.updateMetaBall();
    }
}
