package com.oplus.systemui.keyguard;

import android.view.View;
import com.coui.appcompat.animation.blendanimation.COUIProperty;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.oplus.animation.OplusAsyncAnimatorUtils;
import com.oplus.systemui.keyguard.anim.RtCOUIPropertyTransX;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class KeyguardAffordanceHelper$createAndStartSnapBackSpring$2$2 implements COUIDynamicAnimation.OnAnimationUpdateListener {
    public /* synthetic */ COUIProperty $property;
    public /* synthetic */ long $sessionId;
    public /* synthetic */ View $view;
    public /* synthetic */ KeyguardAffordanceHelper this$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
    public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        if (this.this$0.isActiveQuickAffordanceSession(this.$sessionId, this.$view)) {
            COUIProperty cOUIProperty = this.$property;
            RtCOUIPropertyTransX.Companion companion = RtCOUIPropertyTransX.Companion;
            boolean zAreEqual = Intrinsics.areEqual(cOUIProperty, companion.getInstance());
            View view = this.$view;
            if (zAreEqual) {
                OplusAsyncAnimatorUtils.setTranslationX(view, f);
                KeyguardAffordanceHelper keyguardAffordanceHelper = this.this$0;
                keyguardAffordanceHelper.dragTranslationX = f;
                keyguardAffordanceHelper.rtDragTranslationX = f;
                this.this$0.dragVelocityX = f2;
            } else {
                OplusAsyncAnimatorUtils.setTranslationY(view, f);
                KeyguardAffordanceHelper keyguardAffordanceHelper2 = this.this$0;
                keyguardAffordanceHelper2.dragTranslationY = f;
                keyguardAffordanceHelper2.rtDragTranslationY = f;
                this.this$0.dragVelocityY = f2;
            }
            this.this$0.markDragUpdateAndMaybeRender(this.$view, Intrinsics.areEqual(this.$property, companion.getInstance()) ? 1 : 2, false, true, this.this$0.snapBackRtAnimatorX);
        }
    }
}
