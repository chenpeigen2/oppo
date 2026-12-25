package com.oplus.systemui.shade;

import android.view.View;
import com.android.systemui.R;
import com.android.systemui.shade.NotificationPanelViewController$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class NotificationPanelSeparateAnimationManagerImpl$spacingAnimateTo$springAnimation$1$2 implements COUIDynamicAnimation.OnAnimationEndListener {
    public /* synthetic */ View $view;
    public /* synthetic */ NotificationPanelSeparateAnimationManagerImpl this$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        View view = this.$view;
        COUISpringAnimation showSpacingAnimation = NotificationPanelSeparateAnimationManagerImpl.getShowSpacingAnimation(view);
        if (showSpacingAnimation != null && showSpacingAnimation.mRunning) {
            showSpacingAnimation.cancel();
        }
        COUISpringAnimation hideSpacingAnimation = NotificationPanelSeparateAnimationManagerImpl.getHideSpacingAnimation(view);
        if (hideSpacingAnimation != null && hideSpacingAnimation.mRunning) {
            hideSpacingAnimation.cancel();
        }
        view.setTag(R.id.tag_notification_show_expand_spacing_animation, null);
        view.setTag(R.id.tag_notification_hide_expand_spacing_animation, null);
        View view2 = this.$view;
        if (view2 instanceof ExpandableNotificationRow) {
            Object tag = view2.getTag(R.id.tag_notification_view_spacing);
            Float f3 = tag instanceof Float ? (Float) tag : null;
            float fFloatValue = f3 != null ? f3.floatValue() : 0.0f;
            String key = ((ExpandableNotificationRow) this.$view).getKey();
            StringBuilder sbM = NotificationPanelViewController$$ExternalSyntheticOutline0.m("spacingAnimateTo end canceled=", z, ", value=", f, " negSpacing=");
            sbM.append(fFloatValue);
            sbM.append(" ");
            sbM.append(key);
            LogUtil.i$default(LogUtil.TAG_NOTIFICATION, "NotificationPanelSeparateAnimation", sbM.toString(), null, 8);
        }
    }
}
