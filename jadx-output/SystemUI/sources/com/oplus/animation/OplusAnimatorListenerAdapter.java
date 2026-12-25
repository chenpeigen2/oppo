package com.oplus.animation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.android.wm.shell.transition.TransitionAnimationUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class OplusAnimatorListenerAdapter extends AnimatorListenerAdapter {
    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        TransitionAnimationUtil.setAnimationThreadUx(false);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        TransitionAnimationUtil.setAnimationThreadUx(false);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        TransitionAnimationUtil.setAnimationThreadUx(true);
    }
}
