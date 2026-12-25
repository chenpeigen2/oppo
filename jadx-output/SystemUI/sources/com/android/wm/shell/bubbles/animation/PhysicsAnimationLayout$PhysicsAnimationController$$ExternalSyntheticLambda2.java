package com.android.wm.shell.bubbles.animation;

import com.android.wm.shell.bubbles.animation.PhysicsAnimationLayout;
import java.util.List;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class PhysicsAnimationLayout$PhysicsAnimationController$$ExternalSyntheticLambda2 implements PhysicsAnimationLayout.PhysicsAnimationController.MultiAnimationStarter {
    public /* synthetic */ PhysicsAnimationLayout.PhysicsAnimationController f$0;
    public /* synthetic */ Set f$1;
    public /* synthetic */ List f$2;

    @Override // com.android.wm.shell.bubbles.animation.PhysicsAnimationLayout.PhysicsAnimationController.MultiAnimationStarter
    public final void startAll(Runnable[] runnableArr) {
        this.f$0.lambda$animationsForChildrenFromIndex$1(this.f$1, this.f$2, runnableArr);
    }
}
