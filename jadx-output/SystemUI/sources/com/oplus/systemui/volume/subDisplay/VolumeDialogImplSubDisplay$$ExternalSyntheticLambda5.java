package com.oplus.systemui.volume.subDisplay;

import android.animation.ValueAnimator;
import android.view.WindowManager;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.systemui.volume.subDisplay.VolumeDialogImplSubDisplay;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class VolumeDialogImplSubDisplay$$ExternalSyntheticLambda5 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ VolumeDialogImplSubDisplay f$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i;
        int i2;
        VolumeDialogImplSubDisplay volumeDialogImplSubDisplay = this.f$0;
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        int i3 = 0;
        if (volumeDialogImplSubDisplay.mShowAnimPlaying) {
            i = (int) (volumeDialogImplSubDisplay.mBlurRadius * fFloatValue);
            i2 = (int) (255.0f * fFloatValue);
            if (fFloatValue == 1.0f) {
                volumeDialogImplSubDisplay.mShowAnimPlaying = false;
            }
        } else {
            if (!volumeDialogImplSubDisplay.mDismissAnimPlaying) {
                i = 0;
                volumeDialogImplSubDisplay.mBackgroundColorDrawable.setAlpha(i3);
                volumeDialogImplSubDisplay.mParams.setBlurBehindRadius(i);
                ((WindowManager) volumeDialogImplSubDisplay.mWindowContext.getSystemService(WindowManager.class)).updateViewLayout(volumeDialogImplSubDisplay.mDialogView, volumeDialogImplSubDisplay.mParams);
            }
            float f = 1.0f - fFloatValue;
            i = (int) (volumeDialogImplSubDisplay.mBlurRadius * f);
            i2 = (int) (f * 255.0f);
            if (fFloatValue == 1.0f) {
                volumeDialogImplSubDisplay.mShowing = false;
                volumeDialogImplSubDisplay.mDismissAnimPlaying = false;
                for (VolumeDialogImplSubDisplay.VolumeRow volumeRow : volumeDialogImplSubDisplay.mRows) {
                    int i4 = volumeRow.stream;
                    if (i4 == 3 || i4 == 2) {
                        if (volumeRow.icon.effectiveDrawable.isAnimating()) {
                            float speed = volumeRow.icon.getSpeed();
                            EffectiveAnimationView effectiveAnimationView = volumeRow.icon;
                            if (speed > 0.0f) {
                                effectiveAnimationView.setFrame((int) effectiveAnimationView.getMaxFrame());
                            } else {
                                effectiveAnimationView.setFrame((int) effectiveAnimationView.getMinFrame());
                            }
                        }
                    }
                }
                volumeDialogImplSubDisplay.mVolumeRowAnimSubDisplay.setEnter(false);
                volumeDialogImplSubDisplay.mDialogView.setVisibility(8);
                volumeDialogImplSubDisplay.mController.notifyVisible(false);
            }
        }
        i3 = i2;
        volumeDialogImplSubDisplay.mBackgroundColorDrawable.setAlpha(i3);
        volumeDialogImplSubDisplay.mParams.setBlurBehindRadius(i);
        ((WindowManager) volumeDialogImplSubDisplay.mWindowContext.getSystemService(WindowManager.class)).updateViewLayout(volumeDialogImplSubDisplay.mDialogView, volumeDialogImplSubDisplay.mParams);
    }
}
