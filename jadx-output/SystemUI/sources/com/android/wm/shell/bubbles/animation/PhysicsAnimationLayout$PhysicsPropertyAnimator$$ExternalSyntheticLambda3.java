package com.android.wm.shell.bubbles.animation;

import com.android.wm.shell.bubbles.animation.PhysicsAnimationLayout;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class PhysicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda3 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ PhysicsAnimationLayout$PhysicsPropertyAnimator$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                PhysicsAnimationLayout.PhysicsPropertyAnimator.lambda$start$0((Runnable[]) obj);
                break;
            case 1:
                PhysicsAnimationLayout.PhysicsAnimationController.lambda$animationsForChildrenFromIndex$0((Runnable[]) obj);
                break;
            default:
                ((PhysicsAnimationLayout.PhysicsPropertyAnimator) obj).lambda$startPathAnimation$3();
                break;
        }
    }
}
