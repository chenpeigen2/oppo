package com.oplus.systemui.statusbar.shared.lifecycle;

import android.animation.Animator;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusStatusBarViewLifecycleListenerImpl$expandStatusBarInit$updatePhoneStatusBarViewShownState$lambda$11$$inlined$doOnEnd$1 implements Animator.AnimatorListener {
    public /* synthetic */ Ref$ObjectRef $phoneStatusBarViewShownAnimator$inlined;

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.$phoneStatusBarViewShownAnimator$inlined.element = null;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
