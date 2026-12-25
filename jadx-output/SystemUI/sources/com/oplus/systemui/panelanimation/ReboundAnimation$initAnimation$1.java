package com.oplus.systemui.panelanimation;

import android.animation.ValueAnimator;
import com.android.systemui.DependencyEx;
import com.android.systemui.panelanimation.LevelPositionAlgorithm;
import com.android.systemui.statusbar.notification.OplusPhysicsPropertyAnimator$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.android.systemui.util.LargeScreenUtils;
import com.oplus.systemui.qs.OplusQSContainerImpl;
import com.oplus.systemui.qs.OplusQSContainerImplController;
import com.oplus.systemui.qs.helper.QSFragmentHelper;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ReboundAnimation$initAnimation$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ ReboundAnimation this$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
            OplusPhysicsPropertyAnimator$$ExternalSyntheticOutline0.m("update animationFraction: ", fFloatValue, "ReboundAnimation-->", "SystemUi--Common");
        }
        ((LevelPositionAlgorithm) DependencyEx.sDependency.getDependency(LevelPositionAlgorithm.class)).updateFraction(fFloatValue, true, false);
        NotificationStackScrollLayout notificationStackScrollLayout = this.this$0.stackScrollLayout;
        if (notificationStackScrollLayout != null) {
            notificationStackScrollLayout.requestChildrenAndTopPaddingUpdate();
        }
        OplusQSContainerImpl oplusQSContainerImpl = QSFragmentHelper.getInstance().mContainer;
        if (oplusQSContainerImpl == null) {
            return;
        }
        OplusQSContainerImplController controller = oplusQSContainerImpl.getController();
        controller.getClass();
        if (!((LevelPositionAlgorithm) DependencyEx.sDependency.getDependency(LevelPositionAlgorithm.class)).isInPanelAnimation() || LargeScreenUtils.shouldUseSplitNotificationShade(controller.getResources())) {
            return;
        }
        controller.updatePosition$2();
    }
}
