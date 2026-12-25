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
public final class OplusQsSliderDetailAnimationManager$doStartAnimation$updateListener$1 implements COUIDynamicAnimation.OnAnimationUpdateListener {
    public /* synthetic */ OplusQsSliderDetailAnimationManager.AnimationViews $animViews;
    public /* synthetic */ OplusQsBaseToggleSliderLayout $detailSlider;
    public /* synthetic */ Rect $fromRect;
    public /* synthetic */ Rect $targetRect;
    public /* synthetic */ OplusQsSliderDetailAnimationManager this$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
    public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        OplusQsBaseToggleSliderLayout oplusQsBaseToggleSliderLayout = this.$detailSlider;
        float fCoerceIn = RangesKt___RangesKt.coerceIn(f, 0.0f, 1.0f);
        float f3 = 1.0f - fCoerceIn;
        OplusQsSliderDetailAnimationManager oplusQsSliderDetailAnimationManager = this.this$0;
        OplusQsSliderDetailAnimationManager.Companion companion = OplusQsSliderDetailAnimationManager.Companion;
        ViewDialogAnimationManager.AnimationCallBack animationCallBack = oplusQsSliderDetailAnimationManager.getAnimationCallBack();
        if (animationCallBack != null) {
            animationCallBack.onAnimationUpdate(f3);
        }
        if (oplusQsSliderDetailAnimationManager.isGlobalTheme) {
            float interpolation = DetailAnimationManager.Companion.getEnterInterpolator().getContentBeforeFadeOutInterpolator().getInterpolation(fCoerceIn);
            oplusQsSliderDetailAnimationManager.setFromSliderGhostLocation(this.$animViews, this.$targetRect, this.$fromRect, 1.0f - interpolation);
            oplusQsBaseToggleSliderLayout.setVisibility(0);
            oplusQsBaseToggleSliderLayout.setTransitionAlpha(interpolation);
        }
    }
}
