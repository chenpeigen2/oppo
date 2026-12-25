package com.android.systemui.volume.dialog.sliders.ui;

import android.view.View;
import androidx.dynamicanimation.animation.DynamicAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class VolumeDialogOverscrollViewBinder$bind$animation$2 implements DynamicAnimation.OnAnimationUpdateListener {
    public /* synthetic */ View[] $viewsToAnimate;
    public /* synthetic */ VolumeDialogOverscrollViewBinder this$0;

    @Override // androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationUpdateListener
    public final void onAnimationUpdate(DynamicAnimation dynamicAnimation, float f, float f2) {
        for (View view : this.$viewsToAnimate) {
            view.setTranslationY(f);
        }
    }
}
