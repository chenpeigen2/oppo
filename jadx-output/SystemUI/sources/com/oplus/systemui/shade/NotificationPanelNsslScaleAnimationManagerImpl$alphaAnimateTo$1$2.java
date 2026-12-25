package com.oplus.systemui.shade;

import android.view.View;
import com.android.systemui.R;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotificationPanelNsslScaleAnimationManagerImpl$alphaAnimateTo$1$2 implements COUIDynamicAnimation.OnAnimationEndListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ View $view;
    public /* synthetic */ NotificationPanelNsslScaleAnimationManagerImpl this$0;

    public /* synthetic */ NotificationPanelNsslScaleAnimationManagerImpl$alphaAnimateTo$1$2(int i) {
        this.$r8$classId = i;
    }

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        switch (this.$r8$classId) {
            case 0:
                NotificationPanelNsslScaleAnimationManagerImpl notificationPanelNsslScaleAnimationManagerImpl = this.this$0;
                View view = this.$view;
                COUISpringAnimation showAlphaAnimation = NotificationPanelNsslScaleAnimationManagerImpl.getShowAlphaAnimation(view);
                if (showAlphaAnimation != null) {
                    showAlphaAnimation.cancel();
                }
                COUISpringAnimation hideAlphaAnimation = NotificationPanelNsslScaleAnimationManagerImpl.getHideAlphaAnimation(view);
                if (hideAlphaAnimation != null) {
                    hideAlphaAnimation.cancel();
                }
                view.setTag(R.id.tag_notification_show_alpha_animation, null);
                view.setTag(R.id.tag_notification_hide_alpha_animation, null);
                notificationPanelNsslScaleAnimationManagerImpl.endOverlappingOptimizationIfIdle(this.$view);
                LogUtil.i$default(LogUtil.TAG_NOTIFICATION, "NotificationPanelNsslScaleAnimationManager", "alphaAnimateTo end canceled=" + z + ", value=" + f, null, 8);
                break;
            default:
                View view2 = this.$view;
                COUISpringAnimation showScaleAnimation = NotificationPanelNsslScaleAnimationManagerImpl.getShowScaleAnimation(view2);
                if (showScaleAnimation != null) {
                    showScaleAnimation.cancel();
                }
                COUISpringAnimation hideScaleAnimation = NotificationPanelNsslScaleAnimationManagerImpl.getHideScaleAnimation(view2);
                if (hideScaleAnimation != null) {
                    hideScaleAnimation.cancel();
                }
                view2.setTag(R.id.tag_notification_show_scale_animation, null);
                view2.setTag(R.id.tag_notification_hide_scale_animation, null);
                LogUtil.i$default(LogUtil.TAG_NOTIFICATION, "NotificationPanelNsslScaleAnimationManager", "scaleAnimateTo end canceled=" + z + ", value=" + f, null, 8);
                break;
        }
    }
}
