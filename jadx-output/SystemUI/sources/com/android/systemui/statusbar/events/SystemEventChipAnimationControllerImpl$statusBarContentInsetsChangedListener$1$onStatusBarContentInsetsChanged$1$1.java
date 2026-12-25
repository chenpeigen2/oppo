package com.android.systemui.statusbar.events;

import androidx.core.animation.Animator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SystemEventChipAnimationControllerImpl$statusBarContentInsetsChangedListener$1$onStatusBarContentInsetsChanged$1$1 implements Animator.AnimatorUpdateListener {
    public /* synthetic */ SystemEventChipAnimationControllerImpl this$0;

    @Override // androidx.core.animation.Animator.AnimatorUpdateListener
    public final void onAnimationUpdate(Animator animator) {
        this.this$0.updateCurrentAnimatedView();
    }
}
