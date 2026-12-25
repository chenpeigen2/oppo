package com.oplus.systemui.volume;

import android.animation.ValueAnimator;
import android.view.animation.Interpolator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class OplusVolumeSeekBar$$ExternalSyntheticLambda1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusVolumeSeekBar f$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.$r8$classId;
        OplusVolumeSeekBar oplusVolumeSeekBar = this.f$0;
        switch (i) {
            case 0:
                Interpolator interpolator = OplusVolumeSeekBar.VOLUME_SCALE_WIDTH_INTERPOLATOR;
                ((Integer) valueAnimator.getAnimatedValue()).getClass();
                oplusVolumeSeekBar.invalidate();
                break;
            case 1:
                Interpolator interpolator2 = OplusVolumeSeekBar.VOLUME_SCALE_WIDTH_INTERPOLATOR;
                oplusVolumeSeekBar.getClass();
                ((Float) valueAnimator.getAnimatedValue()).getClass();
                oplusVolumeSeekBar.invalidate();
                break;
            default:
                Interpolator interpolator3 = OplusVolumeSeekBar.VOLUME_SCALE_WIDTH_INTERPOLATOR;
                ((Float) valueAnimator.getAnimatedValue()).getClass();
                oplusVolumeSeekBar.invalidate();
                break;
        }
    }
}
