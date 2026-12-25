package androidx.transition;

import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.transition.Transition;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class Transition$SeekController$$ExternalSyntheticLambda0 implements DynamicAnimation.OnAnimationEndListener {
    public /* synthetic */ Transition.SeekController f$0;

    @Override // androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
        Transition.SeekController seekController = this.f$0;
        Transition transition = seekController.this$0;
        if (z) {
            return;
        }
        Transition$TransitionNotification$$ExternalSyntheticLambda0 transition$TransitionNotification$$ExternalSyntheticLambda0 = Transition.TransitionNotification.ON_END;
        if (f >= 1.0f) {
            transition.notifyListeners(transition$TransitionNotification$$ExternalSyntheticLambda0, false);
            return;
        }
        long durationMillis = seekController.getDurationMillis();
        Transition transitionAt = ((TransitionSet) transition).getTransitionAt(0);
        Transition transition2 = transitionAt.mCloneParent;
        transitionAt.mCloneParent = null;
        transition.setCurrentPlayTimeMillis(-1L, seekController.mCurrentPlayTime);
        transition.setCurrentPlayTimeMillis(durationMillis, -1L);
        seekController.mCurrentPlayTime = durationMillis;
        Runnable runnable = seekController.mResetToStartState;
        if (runnable != null) {
            runnable.run();
        }
        transition.mAnimators.clear();
        if (transition2 != null) {
            transition2.notifyListeners(transition$TransitionNotification$$ExternalSyntheticLambda0, true);
        }
    }
}
