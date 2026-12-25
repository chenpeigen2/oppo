package com.oplus.systemui.statusbar.phone.dynamic;

import android.animation.Animator;
import android.widget.TextView;
import com.oplus.systemui.statusbar.phone.dynamic.icon.OplusStatusBarIconView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class DynamicIconAnimationController$show$lambda$4$$inlined$doOnStart$1 implements Animator.AnimatorListener {
    public /* synthetic */ DynamicIconAnimationController this$0;

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        OplusStatusBarIconView oplusStatusBarIconView = this.this$0.icon;
        if (oplusStatusBarIconView != null) {
            oplusStatusBarIconView.setAlpha(0.0f);
        }
        TextView textView = this.this$0.textView;
        if (textView != null) {
            textView.setAlpha(0.0f);
        }
    }
}
