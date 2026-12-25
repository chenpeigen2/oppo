package com.oplus.systemui.qs.slider;

import android.graphics.Rect;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.oplus.systemui.qs.base.seek.OplusQsBaseToggleSliderLayout;
import com.oplus.systemui.qs.slider.OplusQsSliderDetailAnimationManager;
import com.oplus.systemui.viewdialog.ui.animation.DetailAnimationManager;
import com.oplusos.systemui.common.viewdialog.model.ViewDialogAnimationManager;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQsSliderDetailAnimationManager$doHideAnimation$updateListener$1 implements COUIDynamicAnimation.OnAnimationUpdateListener {
    public /* synthetic */ OplusQsSliderDetailAnimationManager.AnimationViews $animaViews;
    public /* synthetic */ OplusQsBaseToggleSliderLayout $detailSlider;
    public /* synthetic */ Rect $fromRect;
    public /* synthetic */ OplusQsBaseToggleSliderLayout $fromSlider;
    public /* synthetic */ Rect $targetRect;
    public /* synthetic */ OplusQsSliderDetailAnimationManager this$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
    public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        OplusQsBaseToggleSliderLayout oplusQsBaseToggleSliderLayout = this.$fromSlider;
        OplusQsBaseToggleSliderLayout oplusQsBaseToggleSliderLayout2 = this.$detailSlider;
        float fCoerceIn = RangesKt___RangesKt.coerceIn(f, 0.0f, 1.0f);
        OplusQsSliderDetailAnimationManager oplusQsSliderDetailAnimationManager = this.this$0;
        if (oplusQsSliderDetailAnimationManager.isGlobalTheme) {
            float f3 = oplusQsSliderDetailAnimationManager.currentGhostAlpha;
            float interpolation = (DetailAnimationManager.Companion.getExitInterpolator().getContentBeforeFadeOutInterpolator().getInterpolation(fCoerceIn) * (1.0f - f3)) + f3;
            oplusQsBaseToggleSliderLayout2.setTransitionAlpha(1.0f - interpolation);
            oplusQsSliderDetailAnimationManager.setFromSliderGhostLocation(this.$animaViews, this.$targetRect, this.$fromRect, interpolation);
        } else if (fCoerceIn > 0.98f) {
            oplusQsBaseToggleSliderLayout2.setVisibility(4);
            oplusQsBaseToggleSliderLayout.setVisibility(0);
            Rect rect = this.$fromRect;
            Rect rect2 = this.$targetRect;
            float translationX = oplusQsBaseToggleSliderLayout2.getTranslationX() + rect2.exactCenterX();
            float translationY = oplusQsBaseToggleSliderLayout2.getTranslationY() + rect2.exactCenterY();
            oplusQsBaseToggleSliderLayout.setTranslationX(translationX - rect.exactCenterX());
            oplusQsBaseToggleSliderLayout.setTranslationY(translationY - rect.exactCenterY());
            oplusQsBaseToggleSliderLayout.setScaleX((oplusQsBaseToggleSliderLayout2.getScaleX() * oplusQsBaseToggleSliderLayout2.getWidth()) / oplusQsBaseToggleSliderLayout.getWidth());
            oplusQsBaseToggleSliderLayout.setScaleY((oplusQsBaseToggleSliderLayout2.getScaleY() * oplusQsBaseToggleSliderLayout2.getHeight()) / oplusQsBaseToggleSliderLayout.getHeight());
        }
        ViewDialogAnimationManager.AnimationCallBack animationCallBack = oplusQsSliderDetailAnimationManager.getAnimationCallBack();
        if (animationCallBack != null) {
            animationCallBack.onAnimationUpdate(fCoerceIn);
        }
    }
}
