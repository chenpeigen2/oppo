package com.android.wm.shell.back;

import com.android.internal.dynamicanimation.animation.DynamicAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class CrossBackAnimationExt$$ExternalSyntheticLambda1 implements DynamicAnimation.OnAnimationEndListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ CrossBackAnimationExt f$0;

    public /* synthetic */ CrossBackAnimationExt$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    public final void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
        int i = this.$r8$classId;
        CrossBackAnimationExt crossBackAnimationExt = this.f$0;
        switch (i) {
            case 0:
                crossBackAnimationExt.lambda$initSpringAnimationOnProgress$1(dynamicAnimation, z, f, f2);
                break;
            case 1:
                crossBackAnimationExt.lambda$initSpringAnimationOnCommit$5(dynamicAnimation, z, f, f2);
                break;
            default:
                crossBackAnimationExt.lambda$initSpringAnimationOnCancelProgress$3(dynamicAnimation, z, f, f2);
                break;
        }
    }
}
