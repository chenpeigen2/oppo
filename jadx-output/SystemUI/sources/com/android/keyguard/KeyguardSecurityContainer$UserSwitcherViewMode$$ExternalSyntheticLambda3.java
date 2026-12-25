package com.android.keyguard;

import android.animation.ValueAnimator;
import com.android.keyguard.KeyguardSecurityContainer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class KeyguardSecurityContainer$UserSwitcherViewMode$$ExternalSyntheticLambda3 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ KeyguardSecurityContainer.UserSwitcherViewMode f$0;
    public /* synthetic */ int f$1;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        KeyguardSecurityContainer.UserSwitcherViewMode userSwitcherViewMode = this.f$0;
        int i = this.f$1;
        if (userSwitcherViewMode.mUserSwitcherViewGroup != null) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            userSwitcherViewMode.mUserSwitcherViewGroup.setAlpha(fFloatValue);
            float f = i;
            userSwitcherViewMode.mUserSwitcherViewGroup.setTranslationY(f - (fFloatValue * f));
        }
    }
}
