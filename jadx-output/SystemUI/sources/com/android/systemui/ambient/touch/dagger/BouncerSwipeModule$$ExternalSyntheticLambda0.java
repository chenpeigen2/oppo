package com.android.systemui.ambient.touch.dagger;

import android.animation.ValueAnimator;
import android.view.VelocityTracker;
import com.android.systemui.ambient.touch.BouncerSwipeTouchHandler;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BouncerSwipeModule$$ExternalSyntheticLambda0 implements BouncerSwipeTouchHandler.ValueAnimatorCreator, BouncerSwipeTouchHandler.VelocityTrackerFactory {
    @Override // com.android.systemui.ambient.touch.BouncerSwipeTouchHandler.ValueAnimatorCreator
    public ValueAnimator create(float f, float f2) {
        return ValueAnimator.ofFloat(f, f2);
    }

    @Override // com.android.systemui.ambient.touch.BouncerSwipeTouchHandler.VelocityTrackerFactory
    public VelocityTracker obtain() {
        return VelocityTracker.obtain();
    }
}
