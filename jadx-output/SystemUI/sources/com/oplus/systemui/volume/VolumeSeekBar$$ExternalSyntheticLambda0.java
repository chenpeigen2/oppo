package com.oplus.systemui.volume;

import android.animation.ValueAnimator;
import android.view.animation.Interpolator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class VolumeSeekBar$$ExternalSyntheticLambda0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ VolumeSeekBar f$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.$r8$classId;
        VolumeSeekBar volumeSeekBar = this.f$0;
        switch (i) {
            case 0:
                Interpolator interpolator = VolumeSeekBar.VOLUME_SCALE_WIDTH_INTERPOLATOR;
                volumeSeekBar.mSuperVolumeAlpha = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                volumeSeekBar.invalidate();
                break;
            case 1:
                Interpolator interpolator2 = VolumeSeekBar.VOLUME_SCALE_WIDTH_INTERPOLATOR;
                volumeSeekBar.mOffsetExpandWidth = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                volumeSeekBar.invalidate();
                break;
            default:
                Interpolator interpolator3 = VolumeSeekBar.VOLUME_SCALE_WIDTH_INTERPOLATOR;
                volumeSeekBar.mOffsetExpandWidth = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                volumeSeekBar.invalidate();
                break;
        }
    }
}
