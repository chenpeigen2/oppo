package com.oplus.systemui.biometrics.finger.udfps;

import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.oplusos.keyguard.utils.KgdLogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OnScreenFingerprintUiMech$initWindow$endListener$1 implements COUIDynamicAnimation.OnAnimationEndListener {
    public /* synthetic */ OnScreenFingerprintUiMech this$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        KgdLogUtil.i("OnScreenFingerprintUiMech", "updateFpIconAlpha end");
        if (z) {
            return;
        }
        COUISpringAnimation cOUISpringAnimation = (COUISpringAnimation) cOUIDynamicAnimation;
        OnScreenFingerprintIcon onScreenFingerprintIcon = this.this$0.fpIcon;
        if (onScreenFingerprintIcon != null) {
            onScreenFingerprintIcon.setAlpha(cOUISpringAnimation.getSpring().getFinalPosition());
        }
    }
}
