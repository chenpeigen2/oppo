package com.oplus.systemui.keyguard;

import android.view.View;
import com.coui.appcompat.animation.blendanimation.COUIProperty;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.oplus.animation.OplusAsyncAnimatorUtils;
import com.oplus.systemui.keyguard.anim.RtCOUIPropertyTransX;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class KeyguardAffordanceHelper$createAndStartSnapBackSpring$2$1 implements COUIDynamicAnimation.OnAnimationEndListener {
    public /* synthetic */ Function0 $onEnd;
    public /* synthetic */ COUIProperty $property;
    public /* synthetic */ long $sessionId;
    public /* synthetic */ View $view;
    public /* synthetic */ KeyguardAffordanceHelper this$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        if (this.this$0.isActiveQuickAffordanceSession(this.$sessionId, this.$view)) {
            this.$onEnd.invoke();
            COUIProperty cOUIProperty = this.$property;
            RtCOUIPropertyTransX.Companion companion = RtCOUIPropertyTransX.Companion;
            boolean zAreEqual = Intrinsics.areEqual(cOUIProperty, companion.getInstance());
            View view = this.$view;
            if (zAreEqual) {
                OplusAsyncAnimatorUtils.setTranslationX(view, f);
                this.this$0.dragTranslationX = this.$view.getTranslationX();
                this.this$0.rtDragTranslationX = this.$view.getTranslationX();
                this.this$0.dragVelocityX = 0.0f;
            } else {
                OplusAsyncAnimatorUtils.setTranslationY(view, f);
                this.this$0.dragTranslationY = this.$view.getTranslationY();
                this.this$0.rtDragTranslationY = this.$view.getTranslationY();
                this.this$0.dragVelocityY = 0.0f;
            }
            this.this$0.markDragUpdateAndMaybeRender(this.$view, Intrinsics.areEqual(this.$property, companion.getInstance()) ? 1 : 2, true, true, this.this$0.snapBackRtAnimatorX);
            if (this.this$0.snapBackSpringX == null && this.this$0.snapBackSpringY == null) {
                KeyguardAffordanceHelper keyguardAffordanceHelper = this.this$0;
                keyguardAffordanceHelper.dragTranslationX = 0.0f;
                keyguardAffordanceHelper.dragTranslationY = 0.0f;
                keyguardAffordanceHelper.rtDragTranslationX = 0.0f;
                this.this$0.rtDragTranslationY = 0.0f;
                this.this$0.setIconAnimationVelocity(null);
            }
        }
    }
}
