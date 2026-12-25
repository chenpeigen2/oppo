package com.oplus.systemui.notification.row;

import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.insets.Protection$$ExternalSyntheticOutline0;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.oplus.systemui.keyguard.clock.WeatherInfoParseHelper$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class NotificationMenuRowItemAnimatorStage2$animateBackToOneSetting$animation$1$1 implements COUIDynamicAnimation.OnAnimationUpdateListener {
    public /* synthetic */ Drawable $background;
    public /* synthetic */ View $child;
    public /* synthetic */ ViewGroup $container;
    public /* synthetic */ float $defaultTranslationDelta;
    public /* synthetic */ NotificationMenuRowItemAnimatorStage2 this$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
    public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        NotificationMenuRowItemAnimatorStage2 notificationMenuRowItemAnimatorStage2 = this.this$0;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            WeatherInfoParseHelper$$ExternalSyntheticOutline0.m("animatorCharge-", Protection$$ExternalSyntheticOutline0.m(f, "animateBackToOneSetting: value="), "NotificationMenuRowMetaBall-->", "SystemUi--Notification");
        }
        notificationMenuRowItemAnimatorStage2.settingProgress = f / 100.0f;
        View view = this.$child;
        NotificationMenuViewMetaBallDeviceParams notificationMenuViewMetaBallDeviceParams = notificationMenuRowItemAnimatorStage2.deviceParams;
        float f3 = this.$defaultTranslationDelta;
        float translationDelete = notificationMenuRowItemAnimatorStage2.getTranslationDelete();
        view.setTranslationX(notificationMenuViewMetaBallDeviceParams.isRtl ? f3 + translationDelete : f3 - translationDelete);
        float fMax = Math.max(1.0f - notificationMenuRowItemAnimatorStage2.settingProgress, 0.0f);
        float f4 = notificationMenuRowItemAnimatorStage2.settingProgress * 20.0f;
        notificationMenuRowItemAnimatorStage2.updateIconScale(notificationMenuRowItemAnimatorStage2.getScaleProgress(), this.$child);
        NotificationMenuRowItemAnimatorStage2.updateDrawableAlpha(fMax, this.$child);
        KeyEvent.Callback callback = this.$child;
        IOplusMenuRowItemView iOplusMenuRowItemView = callback instanceof IOplusMenuRowItemView ? (IOplusMenuRowItemView) callback : null;
        if (iOplusMenuRowItemView != null) {
            iOplusMenuRowItemView.updateBlurRatio(f4);
        }
        this.$background.setBounds((int) (notificationMenuRowItemAnimatorStage2.settingProgress * 0.4f * notificationMenuRowItemAnimatorStage2.getChildrenWidth()), (int) (notificationMenuRowItemAnimatorStage2.settingProgress * 0.4f * notificationMenuRowItemAnimatorStage2.getChildrenHeight()), (int) ((1.0f - (notificationMenuRowItemAnimatorStage2.settingProgress * 0.4f)) * notificationMenuRowItemAnimatorStage2.getChildrenWidth()), (int) ((1.0f - (notificationMenuRowItemAnimatorStage2.settingProgress * 0.4f)) * notificationMenuRowItemAnimatorStage2.getChildrenHeight()));
        notificationMenuRowItemAnimatorStage2.getMetaBallController().updateMetaBallPosition(this.$container, notificationMenuRowItemAnimatorStage2.getScaleProgress());
    }
}
