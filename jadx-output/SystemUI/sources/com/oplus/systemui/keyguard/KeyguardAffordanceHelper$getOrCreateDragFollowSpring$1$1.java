package com.oplus.systemui.keyguard;

import android.view.View;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.oplus.animation.OplusAsyncAnimatorUtils;
import java.lang.invoke.VarHandle;
import kotlin.TuplesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class KeyguardAffordanceHelper$getOrCreateDragFollowSpring$1$1 implements COUIDynamicAnimation.OnAnimationUpdateListener {
    public /* synthetic */ boolean $isX;
    public /* synthetic */ long $sessionId;
    public /* synthetic */ View $view;
    public /* synthetic */ KeyguardAffordanceHelper this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.KeyguardAffordanceHelper$getOrCreateDragFollowSpring$1$1$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass1 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ long $sessionId;
        public /* synthetic */ View $view;
        public /* synthetic */ KeyguardAffordanceHelper this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    if (this.this$0.isActiveQuickAffordanceSession(this.$sessionId, this.$view)) {
                        KeyguardAffordanceHelper.renderTargetToSurface$default(this.this$0, this.$view, false, null, 14);
                        break;
                    }
                    break;
                default:
                    if (this.this$0.isActiveQuickAffordanceSession(this.$sessionId, this.$view)) {
                        this.this$0.showOriginalTargetView(false);
                        break;
                    }
                    break;
            }
        }
    }

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
    public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        if (this.this$0.isActiveQuickAffordanceSession(this.$sessionId, this.$view)) {
            boolean z = this.$isX;
            View view = this.$view;
            if (z) {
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
            if (this.$view == this.this$0.mTargetedView) {
                int i = 0;
                if (this.this$0.hasDrawDragIcon) {
                    KeyguardAffordanceHelper keyguardAffordanceHelper3 = this.this$0;
                    KeyguardAffordanceHelper.renderTargetToSurface$default(keyguardAffordanceHelper3, this.$view, false, keyguardAffordanceHelper3.dragFollowRtAnimatorX, 6);
                } else {
                    View view2 = this.$view;
                    KeyguardAffordanceHelper keyguardAffordanceHelper4 = this.this$0;
                    long j = this.$sessionId;
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(i);
                    anonymousClass1.this$0 = keyguardAffordanceHelper4;
                    anonymousClass1.$sessionId = j;
                    anonymousClass1.$view = view2;
                    VarHandle.storeStoreFence();
                    view2.postOnAnimation(anonymousClass1);
                }
                KeyguardAffordanceHelper keyguardAffordanceHelper5 = this.this$0;
                keyguardAffordanceHelper5.setIconAnimationVelocity(TuplesKt.to(Float.valueOf(keyguardAffordanceHelper5.dragVelocityX), Float.valueOf(this.this$0.dragVelocityY)));
            }
        }
    }
}
