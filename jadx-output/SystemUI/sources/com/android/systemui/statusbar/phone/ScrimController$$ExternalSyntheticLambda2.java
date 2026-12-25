package com.android.systemui.statusbar.phone;

import android.animation.ValueAnimator;
import android.util.MathUtils;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable$$ExternalSyntheticOutline0;
import com.android.internal.graphics.ColorUtils;
import com.android.systemui.scrim.ScrimView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class ScrimController$$ExternalSyntheticLambda2 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ ScrimController f$0;
    public /* synthetic */ ScrimView f$1;
    public /* synthetic */ int f$2;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fM;
        ScrimController scrimController = this.f$0;
        ScrimView scrimView = this.f$1;
        int i = this.f$2;
        float fFloatValue = ((Float) scrimView.getTag(ScrimController.TAG_START_ALPHA)).floatValue();
        float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        int currentScrimTint = scrimController.getCurrentScrimTint(scrimView);
        float currentScrimAlpha = scrimController.getCurrentScrimAlpha(scrimView);
        if (valueAnimator.getInterpolator() == scrimController.mInterpolator) {
            fM = MathUtils.constrain(MathUtils.lerp(fFloatValue, currentScrimAlpha, fFloatValue2), 0.0f, 1.0f);
            currentScrimTint = ColorUtils.blendARGB(i, currentScrimTint, fFloatValue2);
        } else {
            fM = DrawerArrowDrawable$$ExternalSyntheticOutline0.m(currentScrimAlpha, fFloatValue, fFloatValue2, fFloatValue);
        }
        if (scrimView != scrimController.mScrimInFront) {
            scrimController.updateScrimColor(scrimView, currentScrimTint, fM);
        }
        if (scrimController.mExt.getOplusLogic()) {
            ScrimState scrimState = scrimController.mState;
            if (scrimState == ScrimState.SHADE_LOCKED) {
                scrimController.mExt.handleGaussBlur(scrimState, true, fFloatValue2);
            } else if (scrimState == ScrimState.BOUNCER_SCRIMMED && scrimView == scrimController.mScrimInFront) {
                ((ScrimBlurStateUtilEx) scrimController.mScrimBlurStateUtilEx.get()).setFrontScrimBlurAmount(fFloatValue2, "startScrimAnimation");
                ((ScrimBlurStateUtilEx) scrimController.mScrimBlurStateUtilEx.get()).setKeyguardPanelAlpha(1.0f - fFloatValue2);
            }
        }
        scrimController.dispatchScrimsVisible();
    }
}
