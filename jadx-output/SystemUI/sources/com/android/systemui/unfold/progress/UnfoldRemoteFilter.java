package com.android.systemui.unfold.progress;

import android.util.Log;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.dynamicanimation.animation.SpringForce;
import com.android.systemui.unfold.UnfoldTransitionProgressProvider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class UnfoldRemoteFilter implements UnfoldTransitionProgressProvider.TransitionProgressListener {
    public boolean inProgress;
    private final UnfoldTransitionProgressProvider.TransitionProgressListener listener;
    public float processedProgress;
    public boolean receivedProgressEvent;
    private final SpringAnimation springAnimation;

    public UnfoldRemoteFilter(UnfoldTransitionProgressProvider.TransitionProgressListener transitionProgressListener) {
        this.listener = transitionProgressListener;
        SpringAnimation springAnimation = new SpringAnimation(AnimationProgressProperty.INSTANCE, this);
        SpringForce springForce = new SpringForce();
        springForce.setDampingRatio(1.0f);
        springForce.setStiffness(100000.0f);
        springForce.setFinalPosition(1.0f);
        springAnimation.setSpring(springForce);
        springAnimation.setMinValue(0.0f);
        springAnimation.setMaxValue(1.0f);
        springAnimation.setMinimumVisibleChange(0.001f);
        this.springAnimation = springAnimation;
        this.processedProgress = 1.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setProcessedProgress(float f) {
        if (this.inProgress) {
            this.listener.onTransitionProgress(f);
        }
        this.processedProgress = f;
    }

    @Override // com.android.systemui.unfold.UnfoldTransitionProgressProvider.TransitionProgressListener
    public final void onTransitionFinished() {
        this.inProgress = false;
        this.receivedProgressEvent = false;
        this.listener.onTransitionFinished();
    }

    @Override // com.android.systemui.unfold.UnfoldTransitionProgressProvider.TransitionProgressListener
    public final void onTransitionProgress(float f) {
        if (!this.inProgress) {
            Log.e(UnfoldRemoteFilterKt.TAG, "Progress received while not in progress.");
        } else if (this.receivedProgressEvent) {
            this.springAnimation.animateToFinalPosition(f);
        } else {
            setProcessedProgress(f);
            this.receivedProgressEvent = true;
        }
    }

    @Override // com.android.systemui.unfold.UnfoldTransitionProgressProvider.TransitionProgressListener
    public final void onTransitionStarted() {
        this.listener.onTransitionStarted();
        this.inProgress = true;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AnimationProgressProperty extends FloatPropertyCompat {
        public static final AnimationProgressProperty INSTANCE = new AnimationProgressProperty("UnfoldRemoteFilter");

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public void setValue(UnfoldRemoteFilter unfoldRemoteFilter, float f) {
            unfoldRemoteFilter.setProcessedProgress(f);
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        public float getValue(UnfoldRemoteFilter unfoldRemoteFilter) {
            return unfoldRemoteFilter.processedProgress;
        }
    }
}
