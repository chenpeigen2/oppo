package com.oplus.systemui.volume.view;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusVolumeDialogView$setExpandSuperVolumeAnim$1$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ OplusVolumeRow $activeRow;
    public /* synthetic */ FrameLayout $it;
    public /* synthetic */ ConstraintLayout.LayoutParams $slideParams;
    public /* synthetic */ OplusVolumeDialogView this$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        ConstraintLayout.LayoutParams layoutParams = this.$slideParams;
        layoutParams.setMargins(((ViewGroup.MarginLayoutParams) layoutParams).leftMargin, iIntValue, ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin);
        this.$it.requestLayout();
        if (this.this$0.visibleSlideList.size() > 1) {
            int size = this.this$0.visibleSlideList.size();
            for (int i = 0; i < size; i++) {
                if (!((OplusVolumeRow) this.this$0.visibleRowList.get(i)).isSuperVolume && !Intrinsics.areEqual(this.this$0.visibleRowList.get(i), this.$activeRow)) {
                    ((ConstraintLayout.LayoutParams) this.this$0.visibleSlideList.get(i)).setMargins(((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) this.this$0.visibleSlideList.get(i))).leftMargin, iIntValue, ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) this.this$0.visibleSlideList.get(i))).rightMargin, ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) this.this$0.visibleSlideList.get(i))).bottomMargin);
                    FrameLayout sliderFrame = ((OplusVolumeRow) this.this$0.visibleRowList.get(i)).getSliderFrame();
                    if (sliderFrame != null) {
                        sliderFrame.requestLayout();
                    }
                }
            }
        }
    }
}
