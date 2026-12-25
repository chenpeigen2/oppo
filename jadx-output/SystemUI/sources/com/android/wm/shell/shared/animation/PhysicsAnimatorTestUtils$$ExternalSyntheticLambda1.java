package com.android.wm.shell.shared.animation;

import com.android.wm.shell.shared.animation.PhysicsAnimator;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class PhysicsAnimatorTestUtils$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ float f$0;

    public /* synthetic */ PhysicsAnimatorTestUtils$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean zVerifyAnimationUpdateFrames$lambda$3;
        int i = this.$r8$classId;
        float f = this.f$0;
        PhysicsAnimator.AnimationUpdate animationUpdate = (PhysicsAnimator.AnimationUpdate) obj;
        switch (i) {
            case 0:
                zVerifyAnimationUpdateFrames$lambda$3 = PhysicsAnimatorTestUtils.verifyAnimationUpdateFrames$lambda$3(f, animationUpdate);
                break;
            default:
                zVerifyAnimationUpdateFrames$lambda$3 = PhysicsAnimatorTestUtils.verifyAnimationUpdateFrames$lambda$4(f, animationUpdate);
                break;
        }
        return Boolean.valueOf(zVerifyAnimationUpdateFrames$lambda$3);
    }
}
