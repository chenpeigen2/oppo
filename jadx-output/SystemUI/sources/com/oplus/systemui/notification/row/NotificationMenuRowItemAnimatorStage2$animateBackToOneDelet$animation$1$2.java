package com.oplus.systemui.notification.row;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.oplus.systemui.keyguard.clock.WeatherInfoParseHelper$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class NotificationMenuRowItemAnimatorStage2$animateBackToOneDelet$animation$1$2 implements COUIDynamicAnimation.OnAnimationEndListener {
    public /* synthetic */ View $child;
    public /* synthetic */ Object $parent;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NotificationMenuRowItemAnimatorStage2 this$0;

    public /* synthetic */ NotificationMenuRowItemAnimatorStage2$animateBackToOneDelet$animation$1$2(int i) {
        this.$r8$classId = i;
    }

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        switch (this.$r8$classId) {
            case 0:
                NotificationMenuRowItemAnimatorStage2 notificationMenuRowItemAnimatorStage2 = this.this$0;
                notificationMenuRowItemAnimatorStage2.animMap.remove(this.$child);
                NotificationMenuViewHorizontalState notificationMenuViewHorizontalStateResolveWidthState = notificationMenuRowItemAnimatorStage2.deviceParams.resolveWidthState(((View) this.$parent).getWidth(), this.$child.getRight(), notificationMenuRowItemAnimatorStage2.getTranslationDelete() + (notificationMenuRowItemAnimatorStage2.getGridWidth() * notificationMenuRowItemAnimatorStage2.deleteProgress) + notificationMenuRowItemAnimatorStage2.getChildrenWidth(), notificationMenuRowItemAnimatorStage2.getSpaceExtra());
                this.$child.setTranslationX(notificationMenuViewHorizontalStateResolveWidthState.getTranslationX());
                this.$child.layout(notificationMenuViewHorizontalStateResolveWidthState.getLeft(), this.$child.getTop(), notificationMenuViewHorizontalStateResolveWidthState.getRight(), this.$child.getBottom());
                View view = this.$child;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                    WeatherInfoParseHelper$$ExternalSyntheticOutline0.m("translationXCharge-", "animateBackToOneDelet： translationX=" + view.getTranslationX() + " ,translationDelete=" + notificationMenuRowItemAnimatorStage2.getTranslationDelete(), "NotificationMenuRowMetaBall-->", "SystemUi--Notification");
                }
                View view2 = this.$child;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                    WeatherInfoParseHelper$$ExternalSyntheticOutline0.m("widthCharge-", ListPopupWindow$$ExternalSyntheticOutline0.m(view2.getWidth(), "animateBackToOneDelet： width="), "NotificationMenuRowMetaBall-->", "SystemUi--Notification");
                    break;
                }
                break;
            default:
                NotificationMenuRowItemAnimatorStage2 notificationMenuRowItemAnimatorStage22 = this.this$0;
                View view3 = this.$child;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                    WeatherInfoParseHelper$$ExternalSyntheticOutline0.m("translationXCharge-", "animateBackToOneSetting: translationX=" + view3.getTranslationX() + " ,translationDelete=" + notificationMenuRowItemAnimatorStage22.getTranslationDelete(), "NotificationMenuRowMetaBall-->", "SystemUi--Notification");
                }
                notificationMenuRowItemAnimatorStage22.animMap.remove(this.$child);
                Log.d("NotificationMenuRowItemAnimatorStage2", "animateBackToOneSetting: 动画结束 ");
                notificationMenuRowItemAnimatorStage22.getMetaBallController().clearMetaBall((ViewGroup) this.$parent);
                break;
        }
    }
}
