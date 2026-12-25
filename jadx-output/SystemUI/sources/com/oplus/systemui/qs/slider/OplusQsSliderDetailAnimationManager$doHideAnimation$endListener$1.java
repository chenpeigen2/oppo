package com.oplus.systemui.qs.slider;

import com.oplus.systemui.qs.base.seek.OplusQsBaseToggleSliderLayout;
import com.oplus.systemui.qs.base.springtransition.ITransitionAnimationListener;
import com.oplus.systemui.qs.slider.OplusQsSliderDetailAnimationManager;
import com.oplusos.systemui.common.viewdialog.model.ViewDialogAnimationManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQsSliderDetailAnimationManager$doHideAnimation$endListener$1 implements ITransitionAnimationListener {
    public /* synthetic */ OplusQsSliderDetailAnimationManager.AnimationViews $animaViews;
    public /* synthetic */ OplusQsBaseToggleSliderLayout $fromSlider;
    public /* synthetic */ OplusQsSliderDetailAnimationManager$doHideAnimation$updateListener$1 $updateListener;
    public /* synthetic */ OplusQsSliderDetailAnimationManager this$0;

    @Override // com.oplus.systemui.qs.base.springtransition.ITransitionAnimationListener
    public final void onAnimationEnd(boolean z) {
        OplusQsSliderDetailAnimationManager oplusQsSliderDetailAnimationManager = this.this$0;
        OplusQsSliderDetailAnimationManager.Companion companion = OplusQsSliderDetailAnimationManager.Companion;
        oplusQsSliderDetailAnimationManager.getTargetView().setVisibility(4);
        OplusQsBaseToggleSliderLayout oplusQsBaseToggleSliderLayout = this.$fromSlider;
        OplusQsSliderDetailAnimationManager.access$resetFromSlider(oplusQsSliderDetailAnimationManager, oplusQsBaseToggleSliderLayout);
        if (oplusQsSliderDetailAnimationManager.isGlobalTheme) {
            OplusQsSliderDetailAnimationManager.access$removeFromSliderGhost(oplusQsSliderDetailAnimationManager, oplusQsBaseToggleSliderLayout, this.$animaViews.getFromToggle());
        }
        ViewDialogAnimationManager.AnimationCallBack animationCallBack = oplusQsSliderDetailAnimationManager.getAnimationCallBack();
        if (animationCallBack != null) {
            animationCallBack.onAnimationEnd(oplusQsSliderDetailAnimationManager.isLaunching, z);
        }
        oplusQsSliderDetailAnimationManager.boundsTransition.removeUpdateListener(this.$updateListener);
        oplusQsSliderDetailAnimationManager.manager.setAnimationListener(null);
    }
}
