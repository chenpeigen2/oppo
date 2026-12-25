package com.oplus.systemui.panelanimation;

import com.android.internal.dynamicanimation.animation.DynamicAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class LevelPositionAlgorithmImpl$fractionAnimation$1$1 implements DynamicAnimation.OnAnimationUpdateListener {
    public /* synthetic */ LevelPositionAlgorithmImpl this$0;

    public final void onAnimationUpdate(DynamicAnimation dynamicAnimation, float f, float f2) {
        LevelPositionAlgorithmImpl levelPositionAlgorithmImpl = this.this$0;
        if (levelPositionAlgorithmImpl.inTracking) {
            levelPositionAlgorithmImpl.currentFraction = f;
        }
    }
}
