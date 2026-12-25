package com.android.wm.shell.fullscreen;

import com.oplus.animation.DynamicAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class OplusDragTaskAnimationController$$ExternalSyntheticLambda2 implements DynamicAnimation.OnAnimationEndListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusDragTaskAnimationController f$0;

    public /* synthetic */ OplusDragTaskAnimationController$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    public final void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
        int i = this.$r8$classId;
        OplusDragTaskAnimationController oplusDragTaskAnimationController = this.f$0;
        switch (i) {
            case 0:
                oplusDragTaskAnimationController.lambda$initSpringAnimationOnVertical$4(dynamicAnimation, z, f, f2);
                break;
            default:
                oplusDragTaskAnimationController.lambda$initSpringAnimationOnHorizontal$2(dynamicAnimation, z, f, f2);
                break;
        }
    }
}
