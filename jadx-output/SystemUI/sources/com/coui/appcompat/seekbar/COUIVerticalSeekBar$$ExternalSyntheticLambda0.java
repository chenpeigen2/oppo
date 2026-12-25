package com.coui.appcompat.seekbar;

import android.animation.ValueAnimator;
import com.coui.appcompat.animation.COUIMoveEaseInterpolator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class COUIVerticalSeekBar$$ExternalSyntheticLambda0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ COUIVerticalSeekBar f$0;

    public /* synthetic */ COUIVerticalSeekBar$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.$r8$classId;
        COUIVerticalSeekBar cOUIVerticalSeekBar = this.f$0;
        switch (i) {
            case 0:
                COUIVerticalSeekBar.$r8$lambda$62iRjWsF06s8u09LDk0zqg1Pjic(cOUIVerticalSeekBar, valueAnimator);
                break;
            case 1:
                if (cOUIVerticalSeekBar.mPixPerProgress > 0.0f) {
                    float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    cOUIVerticalSeekBar.setLocalProgress((int) (fFloatValue / cOUIVerticalSeekBar.mPixPerProgress));
                    cOUIVerticalSeekBar.mScale = cOUIVerticalSeekBar.getSeekBarHeightFloat() > 0.0f ? (fFloatValue - (cOUIVerticalSeekBar.mMin * cOUIVerticalSeekBar.mPixPerProgress)) / cOUIVerticalSeekBar.getSeekBarHeightFloat() : 0.0f;
                    cOUIVerticalSeekBar.invalidate();
                    break;
                }
                break;
            case 2:
                COUIMoveEaseInterpolator cOUIMoveEaseInterpolator = COUIVerticalSeekBar.THUMB_ANIMATE_INTERPOLATOR;
                cOUIVerticalSeekBar.getCurAnimatorValues(valueAnimator);
                cOUIVerticalSeekBar.invalidate();
                break;
            default:
                COUIMoveEaseInterpolator cOUIMoveEaseInterpolator2 = COUIVerticalSeekBar.THUMB_ANIMATE_INTERPOLATOR;
                cOUIVerticalSeekBar.getCurAnimatorValues(valueAnimator);
                cOUIVerticalSeekBar.invalidate();
                break;
        }
    }
}
