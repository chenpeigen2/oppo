package com.android.wm.shell.back;

import android.view.SurfaceControl;
import com.android.internal.dynamicanimation.animation.DynamicAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class CrossBackAnimationExt$$ExternalSyntheticLambda0 implements DynamicAnimation.OnAnimationUpdateListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ CrossBackAnimationExt f$0;
    public /* synthetic */ SurfaceControl f$1;
    public /* synthetic */ SurfaceControl f$2;
    public /* synthetic */ SurfaceControl f$3;

    public /* synthetic */ CrossBackAnimationExt$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    public final void onAnimationUpdate(DynamicAnimation dynamicAnimation, float f, float f2) {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.lambda$initSpringAnimationOnProgress$0(this.f$1, this.f$2, this.f$3, dynamicAnimation, f, f2);
                break;
            default:
                this.f$0.lambda$initSpringAnimationOnCancelProgress$2(this.f$1, this.f$2, this.f$3, dynamicAnimation, f, f2);
                break;
        }
    }
}
