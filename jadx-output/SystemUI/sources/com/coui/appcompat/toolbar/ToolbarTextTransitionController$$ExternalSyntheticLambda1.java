package com.coui.appcompat.toolbar;

import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class ToolbarTextTransitionController$$ExternalSyntheticLambda1 implements COUIDynamicAnimation.OnAnimationEndListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ToolbarTextTransitionController f$0;
    public /* synthetic */ COUISpringAnimation f$1;

    public /* synthetic */ ToolbarTextTransitionController$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.lambda$obtainTextAlphaSpring$2(this.f$1, cOUIDynamicAnimation, z, f, f2);
                break;
            default:
                this.f$0.lambda$obtainTextAlphaSpring$3(this.f$1, cOUIDynamicAnimation, z, f, f2);
                break;
        }
    }
}
