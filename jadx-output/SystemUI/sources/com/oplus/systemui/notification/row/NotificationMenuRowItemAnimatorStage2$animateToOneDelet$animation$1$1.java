package com.oplus.systemui.notification.row;

import android.view.View;
import androidx.core.view.insets.Protection$$ExternalSyntheticOutline0;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.oplus.systemui.keyguard.clock.WeatherInfoParseHelper$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class NotificationMenuRowItemAnimatorStage2$animateToOneDelet$animation$1$1 implements COUIDynamicAnimation.OnAnimationUpdateListener {
    public /* synthetic */ View $child;
    public /* synthetic */ View $parent;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NotificationMenuRowItemAnimatorStage2 this$0;

    public /* synthetic */ NotificationMenuRowItemAnimatorStage2$animateToOneDelet$animation$1$1(int i) {
        this.$r8$classId = i;
    }

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
    public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        switch (this.$r8$classId) {
            case 0:
                NotificationMenuRowItemAnimatorStage2 notificationMenuRowItemAnimatorStage2 = this.this$0;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                    WeatherInfoParseHelper$$ExternalSyntheticOutline0.m("animatorCharge-", Protection$$ExternalSyntheticOutline0.m(f, "animateToOneDelet： value="), "NotificationMenuRowMetaBall-->", "SystemUi--Notification");
                }
                notificationMenuRowItemAnimatorStage2.deleteProgress = f / 100.0f;
                NotificationMenuViewHorizontalState notificationMenuViewHorizontalStateResolveWidthState = notificationMenuRowItemAnimatorStage2.deviceParams.resolveWidthState(this.$parent.getWidth(), this.$child.getRight(), notificationMenuRowItemAnimatorStage2.getTranslationDelete() + (notificationMenuRowItemAnimatorStage2.getGridWidth() * notificationMenuRowItemAnimatorStage2.deleteProgress) + notificationMenuRowItemAnimatorStage2.getChildrenWidth(), notificationMenuRowItemAnimatorStage2.getSpaceExtra());
                this.$child.setTranslationX(notificationMenuViewHorizontalStateResolveWidthState.getTranslationX());
                this.$child.layout(notificationMenuViewHorizontalStateResolveWidthState.getLeft(), this.$child.getTop(), notificationMenuViewHorizontalStateResolveWidthState.getRight(), this.$child.getBottom());
                break;
            default:
                NotificationMenuRowItemAnimatorStage2 notificationMenuRowItemAnimatorStage22 = this.this$0;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                    WeatherInfoParseHelper$$ExternalSyntheticOutline0.m("animatorCharge-", Protection$$ExternalSyntheticOutline0.m(f, "animateBackToOneDelet: value="), "NotificationMenuRowMetaBall-->", "SystemUi--Notification");
                }
                notificationMenuRowItemAnimatorStage22.deleteProgress = f / 100.0f;
                float translationDelete = notificationMenuRowItemAnimatorStage22.getTranslationDelete() + (notificationMenuRowItemAnimatorStage22.getGridWidth() * notificationMenuRowItemAnimatorStage22.deleteProgress) + notificationMenuRowItemAnimatorStage22.getChildrenWidth();
                NotificationMenuViewHorizontalState notificationMenuViewHorizontalStateResolveWidthState2 = notificationMenuRowItemAnimatorStage22.deviceParams.resolveWidthState(this.$parent.getWidth(), this.$child.getRight(), translationDelete, notificationMenuRowItemAnimatorStage22.getSpaceExtra());
                this.$child.setTranslationX(notificationMenuViewHorizontalStateResolveWidthState2.getTranslationX());
                this.$child.layout(notificationMenuViewHorizontalStateResolveWidthState2.getLeft(), this.$child.getTop(), notificationMenuViewHorizontalStateResolveWidthState2.getRight(), this.$child.getBottom());
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                    WeatherInfoParseHelper$$ExternalSyntheticOutline0.m("animatorCharge-", Protection$$ExternalSyntheticOutline0.m(translationDelete, "animateBackToOneDelet: newWidth="), "NotificationMenuRowMetaBall-->", "SystemUi--Notification");
                    break;
                }
                break;
        }
    }
}
