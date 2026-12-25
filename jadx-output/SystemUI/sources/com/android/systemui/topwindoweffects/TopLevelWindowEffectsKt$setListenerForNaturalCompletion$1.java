package com.android.systemui.topwindoweffects;

import androidx.core.animation.Animator;
import androidx.core.animation.AnimatorListenerAdapter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class TopLevelWindowEffectsKt$setListenerForNaturalCompletion$1 extends AnimatorListenerAdapter {
    public /* synthetic */ TopLevelWindowEffects$$ExternalSyntheticLambda0 $onNaturallyCompletedAction;
    public boolean wasCancelled;

    @Override // androidx.core.animation.AnimatorListenerAdapter, androidx.core.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.wasCancelled = true;
    }

    @Override // androidx.core.animation.AnimatorListenerAdapter, androidx.core.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        if (this.wasCancelled) {
            return;
        }
        this.$onNaturallyCompletedAction.invoke();
    }
}
