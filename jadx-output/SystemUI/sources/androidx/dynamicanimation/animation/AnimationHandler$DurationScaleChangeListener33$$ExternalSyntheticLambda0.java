package androidx.dynamicanimation.animation;

import android.animation.ValueAnimator;
import androidx.dynamicanimation.animation.AnimationHandler;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class AnimationHandler$DurationScaleChangeListener33$$ExternalSyntheticLambda0 implements ValueAnimator.DurationScaleChangeListener {
    public /* synthetic */ AnimationHandler.FrameCallbackScheduler16 f$0;

    @Override // android.animation.ValueAnimator.DurationScaleChangeListener
    public final void onChanged(float f) {
        ((AnimationHandler) this.f$0.mLooper).mDurationScale = f;
    }
}
