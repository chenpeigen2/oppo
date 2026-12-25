package com.oplus.systemui.navigationbar.gesture.sidegesture.animator;

import androidx.dynamicanimation.animation.FloatPropertyCompat;
import com.oplus.systemui.navigationbar.gesture.sidegesture.OplusNavigationHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusHandleFadedAnimator$alphaChangeAnimator$1 extends FloatPropertyCompat {
    @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
    public final float getValue(Object obj) {
        return ((OplusNavigationHandle) obj).getFadedAnimProgress();
    }

    @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
    public final void setValue(Object obj, float f) {
        ((OplusNavigationHandle) obj).setFadedAnimProgress(f);
    }
}
