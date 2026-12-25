package com.oplus.systemui.statusbar.policy;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import com.android.systemui.R;
import com.android.systemui.qs.brightness.IBrightnessSliderController;
import com.oplus.systemui.qs.base.seek.OplusQsBaseToggleSliderLayout;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusQsBrightnessSliderMirrorController$preDrawListener$1 implements ViewTreeObserver.OnPreDrawListener {
    public /* synthetic */ OplusQsBrightnessSliderMirrorController this$0;

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        Rect backgroundRect;
        Float backgroundRadius;
        IBrightnessSliderController iBrightnessSliderController = this.this$0.mToggleSliderController;
        View view = iBrightnessSliderController != null ? iBrightnessSliderController.getView() : null;
        OplusQsBaseToggleSliderLayout oplusQsBaseToggleSliderLayout = view instanceof OplusQsBaseToggleSliderLayout ? (OplusQsBaseToggleSliderLayout) view : null;
        if (oplusQsBaseToggleSliderLayout != null && (backgroundRect = oplusQsBaseToggleSliderLayout.getBackgroundRect()) != null && (backgroundRadius = oplusQsBaseToggleSliderLayout.getBackgroundRadius()) != null) {
            float fFloatValue = backgroundRadius.floatValue();
            Float backgroundCornerWeight = oplusQsBaseToggleSliderLayout.getBackgroundCornerWeight();
            if (backgroundCornerWeight != null) {
                float fFloatValue2 = backgroundCornerWeight.floatValue();
                if (!Intrinsics.areEqual(this.this$0.getShadowConfig().getSliderBackgroundRect(), backgroundRect) || this.this$0.getShadowConfig().getRadius() != fFloatValue || this.this$0.getShadowConfig().getWeight() != fFloatValue2) {
                    this.this$0.getShadowConfig().getSliderBackgroundRect().set(backgroundRect);
                    this.this$0.getShadowConfig().setRadius(fFloatValue);
                    this.this$0.getShadowConfig().setWeight(fFloatValue2);
                    int dimension = (int) this.this$0.mBrightnessMirror.getContext().getResources().getDimension(R.dimen.brightness_mirror_container_padding_top);
                    this.this$0.getShadowConfig().getRect().set(backgroundRect.left, backgroundRect.top + dimension, backgroundRect.right, dimension + backgroundRect.bottom);
                    this.this$0.mBrightnessMirror.invalidateOutline();
                }
            }
        }
        return true;
    }
}
