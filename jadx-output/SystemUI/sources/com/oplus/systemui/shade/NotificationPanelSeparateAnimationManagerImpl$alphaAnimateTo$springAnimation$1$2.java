package com.oplus.systemui.shade;

import android.view.View;
import com.android.systemui.R;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotificationPanelSeparateAnimationManagerImpl$alphaAnimateTo$springAnimation$1$2 implements COUIDynamicAnimation.OnAnimationEndListener {
    public /* synthetic */ Function3 $onAnimationEnd;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ View $view;
    public /* synthetic */ NotificationPanelSeparateAnimationManagerImpl this$0;

    public /* synthetic */ NotificationPanelSeparateAnimationManagerImpl$alphaAnimateTo$springAnimation$1$2(int i) {
        this.$r8$classId = i;
    }

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        switch (this.$r8$classId) {
            case 0:
                View view = this.$view;
                COUISpringAnimation showAlphaAnimation = NotificationPanelSeparateAnimationManagerImpl.getShowAlphaAnimation(view);
                if (showAlphaAnimation != null && showAlphaAnimation.mRunning) {
                    showAlphaAnimation.cancel();
                }
                COUISpringAnimation hideAlphaAnimation = NotificationPanelSeparateAnimationManagerImpl.getHideAlphaAnimation(view);
                if (hideAlphaAnimation != null && hideAlphaAnimation.mRunning) {
                    hideAlphaAnimation.cancel();
                }
                view.setTag(R.id.tag_notification_show_alpha_animation, null);
                view.setTag(R.id.tag_notification_hide_alpha_animation, null);
                Function3 function3 = this.$onAnimationEnd;
                if (function3 != null) {
                    function3.invoke(this.$view, AnimationType.ALPHA, Float.valueOf(f));
                }
                LogUtil.i$default(LogUtil.TAG_NOTIFICATION, "NotificationPanelSeparateAnimation", "alphaAnimateTo end canceled=" + z + ", value=" + f, null, 8);
                break;
            default:
                View view2 = this.$view;
                COUISpringAnimation showScaleAnimation = NotificationPanelSeparateAnimationManagerImpl.getShowScaleAnimation(view2);
                if (showScaleAnimation != null && showScaleAnimation.mRunning) {
                    showScaleAnimation.cancel();
                }
                COUISpringAnimation hideScaleAnimation = NotificationPanelSeparateAnimationManagerImpl.getHideScaleAnimation(view2);
                if (hideScaleAnimation != null && hideScaleAnimation.mRunning) {
                    hideScaleAnimation.cancel();
                }
                view2.setTag(R.id.tag_notification_show_scale_animation, null);
                view2.setTag(R.id.tag_notification_hide_scale_animation, null);
                Function3 function32 = this.$onAnimationEnd;
                if (function32 != null) {
                    function32.invoke(this.$view, AnimationType.SCALE, Float.valueOf(f));
                }
                LogUtil.i$default(LogUtil.TAG_NOTIFICATION, "NotificationPanelSeparateAnimation", "scaleAnimateTo end canceled=" + z + ", value=" + f, null, 8);
                break;
        }
    }
}
