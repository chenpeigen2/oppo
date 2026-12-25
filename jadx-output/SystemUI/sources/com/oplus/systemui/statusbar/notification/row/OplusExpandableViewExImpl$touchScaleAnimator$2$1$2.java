package com.oplus.systemui.statusbar.notification.row;

import androidx.core.view.insets.Protection$$ExternalSyntheticOutline0;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusExpandableViewExImpl$touchScaleAnimator$2$1$2 implements COUIDynamicAnimation.OnAnimationEndListener {
    public /* synthetic */ COUISpringAnimation $this_apply;
    public /* synthetic */ OplusExpandableViewExImpl this$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        COUISpringAnimation cOUISpringAnimation = this.$this_apply;
        LogUtil.i$default(LogUtil.TAG_NOTIFICATION, "ExpandableViewExtImpl", Protection$$ExternalSyntheticOutline0.m(cOUISpringAnimation.getSpring().getFinalPosition(), "tryStartScaleAnimation end, finalPosition="), null, 8);
        if (cOUISpringAnimation.getSpring().getFinalPosition() == 1.0f) {
            OplusExpandableViewExImpl.access$runAnimationFinishedRunnables(this.this$0);
        }
    }
}
