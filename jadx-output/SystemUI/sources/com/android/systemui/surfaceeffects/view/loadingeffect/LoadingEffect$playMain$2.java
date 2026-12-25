package com.android.systemui.surfaceeffects.view.loadingeffect;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.android.systemui.surfaceeffects.view.loadingeffect.LoadingEffect;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class LoadingEffect$playMain$2 extends AnimatorListenerAdapter {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ LoadingEffect this$0;

    public /* synthetic */ LoadingEffect$playMain$2(LoadingEffect loadingEffect, int i) {
        this.$r8$classId = i;
        this.this$0 = loadingEffect;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.$r8$classId) {
            case 0:
                this.this$0.currentAnimator = null;
                this.this$0.playFadeOut();
                break;
            case 1:
                this.this$0.currentAnimator = null;
                LoadingEffect.access$playMain(this.this$0);
                break;
            default:
                this.this$0.currentAnimator = null;
                LoadingEffect loadingEffect = this.this$0;
                LoadingEffect.AnimationState animationState = LoadingEffect.AnimationState.FADE_IN;
                loadingEffect.setState(LoadingEffect.AnimationState.NOT_PLAYING);
                break;
        }
    }
}
