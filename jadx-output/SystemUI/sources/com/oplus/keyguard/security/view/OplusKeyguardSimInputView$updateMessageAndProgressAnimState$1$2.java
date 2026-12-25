package com.oplus.keyguard.security.view;

import android.view.View;
import android.view.ViewTreeObserver;
import com.oplus.anim.EffectiveAnimationView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusKeyguardSimInputView$updateMessageAndProgressAnimState$1$2 implements ViewTreeObserver.OnWindowAttachListener {
    public /* synthetic */ EffectiveAnimationView $rotatingView;
    public /* synthetic */ View $this_apply;
    public /* synthetic */ OplusKeyguardSimInputView this$0;

    @Override // android.view.ViewTreeObserver.OnWindowAttachListener
    public final void onWindowAttached() {
        OplusKeyguardSimInputView oplusKeyguardSimInputView = this.this$0;
        if (oplusKeyguardSimInputView.isProgressAnimPlaying) {
            return;
        }
        oplusKeyguardSimInputView.isProgressAnimPlaying = true;
        EffectiveAnimationView effectiveAnimationView = this.$rotatingView;
        if (effectiveAnimationView != null) {
            effectiveAnimationView.playAnimation();
        }
    }

    @Override // android.view.ViewTreeObserver.OnWindowAttachListener
    public final void onWindowDetached() {
        this.this$0.isProgressAnimPlaying = false;
        EffectiveAnimationView effectiveAnimationView = this.$rotatingView;
        if (effectiveAnimationView != null) {
            effectiveAnimationView.pauseAnimation();
        }
        ViewTreeObserver viewTreeObserver = this.$this_apply.getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.removeOnWindowAttachListener(this);
        }
    }
}
