package com.coui.appcompat.toolbar;

import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class ToolbarGroupTransitionController$$ExternalSyntheticLambda0 implements COUIDynamicAnimation.OnAnimationUpdateListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ToolbarGroupTransitionController f$0;

    public /* synthetic */ ToolbarGroupTransitionController$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
    public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        int i = this.$r8$classId;
        ToolbarGroupTransitionController toolbarGroupTransitionController = this.f$0;
        switch (i) {
            case 0:
                toolbarGroupTransitionController.lambda$ensureBlurExitAnim$11(cOUIDynamicAnimation, f, f2);
                break;
            case 1:
                toolbarGroupTransitionController.lambda$ensureScaleExitAnim$7(cOUIDynamicAnimation, f, f2);
                break;
            case 2:
                toolbarGroupTransitionController.lambda$ensureAlphaEnterAnim$1(cOUIDynamicAnimation, f, f2);
                break;
            case 3:
                toolbarGroupTransitionController.lambda$ensureScaleEnterAnim$5(cOUIDynamicAnimation, f, f2);
                break;
            case 4:
                toolbarGroupTransitionController.lambda$ensureAlphaExitAnim$3(cOUIDynamicAnimation, f, f2);
                break;
            default:
                toolbarGroupTransitionController.lambda$ensureBlurEnterAnim$9(cOUIDynamicAnimation, f, f2);
                break;
        }
    }
}
