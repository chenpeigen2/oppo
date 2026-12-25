package com.android.systemui.statusbar.notification;

import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusPhysicsPropertyAnimator$startAnimation$2$1 implements COUIDynamicAnimation.OnAnimationEndListener {
    public /* synthetic */ COUISpringAnimation $animator;
    public /* synthetic */ COUIDynamicAnimation.OnAnimationEndListener $it;
    public final /* synthetic */ int $r8$classId;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        switch (this.$r8$classId) {
            case 0:
                this.$it.onAnimationEnd(cOUIDynamicAnimation, z, f, f2);
                this.$animator.removeEndListener(this);
                break;
            default:
                this.$it.onAnimationEnd(cOUIDynamicAnimation, z, f, f2);
                this.$animator.removeEndListener(this);
                break;
        }
    }
}
