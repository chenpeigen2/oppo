package com.oplus.systemui.qs.slider;

import android.view.View;
import com.oplus.systemui.qs.base.seek.OplusQsBaseToggleSliderLayout;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQsSliderDetailAnimationManager$special$$inlined$doOnDetach$1 implements View.OnAttachStateChangeListener {
    public /* synthetic */ View $this_doOnDetach;
    public /* synthetic */ OplusQsSliderDetailAnimationManager this$0;

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.$this_doOnDetach.removeOnAttachStateChangeListener(this);
        OplusQsBaseToggleSliderLayout oplusQsBaseToggleSliderLayout = this.this$0.fromSlider;
        if (oplusQsBaseToggleSliderLayout != null) {
            OplusQsSliderDetailAnimationManager.access$removeFromSliderGhost(this.this$0, oplusQsBaseToggleSliderLayout, oplusQsBaseToggleSliderLayout.getToggleView());
            OplusQsSliderDetailAnimationManager.access$resetFromSlider(this.this$0, oplusQsBaseToggleSliderLayout);
        }
        this.this$0.fromSlider = null;
    }
}
