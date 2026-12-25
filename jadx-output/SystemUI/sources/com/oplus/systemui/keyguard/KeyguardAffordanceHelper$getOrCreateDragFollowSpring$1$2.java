package com.oplus.systemui.keyguard;

import android.view.View;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.oplus.animation.OplusAsyncAnimatorUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class KeyguardAffordanceHelper$getOrCreateDragFollowSpring$1$2 implements COUIDynamicAnimation.OnAnimationEndListener {
    public /* synthetic */ boolean $isX;
    public /* synthetic */ long $sessionId;
    public /* synthetic */ View $view;
    public /* synthetic */ KeyguardAffordanceHelper this$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        if (this.this$0.isActiveQuickAffordanceSession(this.$sessionId, this.$view)) {
            boolean z2 = this.$isX;
            View view = this.$view;
            if (z2) {
                OplusAsyncAnimatorUtils.setTranslationX(view, f);
                KeyguardAffordanceHelper keyguardAffordanceHelper = this.this$0;
                keyguardAffordanceHelper.dragTranslationX = f;
                keyguardAffordanceHelper.rtDragTranslationX = f;
                this.this$0.dragVelocityX = 0.0f;
                this.this$0.dragFollowSpringX = null;
                this.this$0.dragFollowRtAnimatorX = null;
            } else {
                OplusAsyncAnimatorUtils.setTranslationY(view, f);
                KeyguardAffordanceHelper keyguardAffordanceHelper2 = this.this$0;
                keyguardAffordanceHelper2.dragTranslationY = f;
                keyguardAffordanceHelper2.rtDragTranslationY = f;
                this.this$0.dragVelocityY = 0.0f;
                this.this$0.dragFollowSpringY = null;
                this.this$0.dragFollowRtAnimatorY = null;
            }
            if (this.$view == this.this$0.mTargetedView) {
                KeyguardAffordanceHelper keyguardAffordanceHelper3 = this.this$0;
                keyguardAffordanceHelper3.markDragUpdateAndMaybeRender(this.$view, this.$isX ? 1 : 2, true, false, keyguardAffordanceHelper3.dragFollowRtAnimatorX);
            }
        }
    }
}
