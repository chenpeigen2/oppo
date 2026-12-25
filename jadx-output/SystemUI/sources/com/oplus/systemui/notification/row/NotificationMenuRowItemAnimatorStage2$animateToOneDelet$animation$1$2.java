package com.oplus.systemui.notification.row;

import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import com.android.systemui.shade.NotificationPanelViewController$$ExternalSyntheticOutline0;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.oplus.systemui.keyguard.clock.WeatherInfoParseHelper$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class NotificationMenuRowItemAnimatorStage2$animateToOneDelet$animation$1$2 implements COUIDynamicAnimation.OnAnimationEndListener {
    public /* synthetic */ View $child;
    public /* synthetic */ ViewGroup $container;
    public /* synthetic */ View $parent;
    public /* synthetic */ NotificationMenuRowItemAnimatorStage2 this$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        NotificationMenuRowItemAnimatorStage2 notificationMenuRowItemAnimatorStage2 = this.this$0;
        notificationMenuRowItemAnimatorStage2.animMap.remove(this.$child);
        View view = this.$child;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            WeatherInfoParseHelper$$ExternalSyntheticOutline0.m("translationXCharge-", "animateToOneDelet： translationX=" + view.getTranslationX() + " ,translationDelete=" + notificationMenuRowItemAnimatorStage2.getTranslationDelete(), "NotificationMenuRowMetaBall-->", "SystemUi--Notification");
        }
        View view2 = this.$child;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            WeatherInfoParseHelper$$ExternalSyntheticOutline0.m("widthCharge-", ListPopupWindow$$ExternalSyntheticOutline0.m(view2.getWidth(), "animateToOneDelet： width="), "NotificationMenuRowMetaBall-->", "SystemUi--Notification");
        }
        NotificationMenuViewHorizontalState notificationMenuViewHorizontalStateResolveWidthState = notificationMenuRowItemAnimatorStage2.deviceParams.resolveWidthState(this.$parent.getWidth(), this.$child.getRight(), notificationMenuRowItemAnimatorStage2.getTranslationDelete() + (notificationMenuRowItemAnimatorStage2.getGridWidth() * notificationMenuRowItemAnimatorStage2.deleteProgress) + notificationMenuRowItemAnimatorStage2.getChildrenWidth(), notificationMenuRowItemAnimatorStage2.getSpaceExtra());
        this.$child.setTranslationX(notificationMenuViewHorizontalStateResolveWidthState.getTranslationX());
        this.$child.layout(notificationMenuViewHorizontalStateResolveWidthState.getLeft(), this.$child.getTop(), notificationMenuViewHorizontalStateResolveWidthState.getRight(), this.$child.getBottom());
        int width = this.$container.getChildAt(0).getWidth();
        int height = this.$container.getChildAt(0).getHeight();
        float translationX = this.$container.getChildAt(0).getTranslationX();
        StringBuilder sbM = NotificationPanelViewController$$ExternalSyntheticOutline0.m("animateToOne: 动画结束 canceled=", z, ", finalValue=", f, ", width=");
        RectList$$ExternalSyntheticOutline0.m(width, height, ", height=", ", translationX=", sbM);
        ChildHelper$$ExternalSyntheticOutline0.m(translationX, "NotificationMenuRowItemAnimatorStage2", sbM);
    }
}
