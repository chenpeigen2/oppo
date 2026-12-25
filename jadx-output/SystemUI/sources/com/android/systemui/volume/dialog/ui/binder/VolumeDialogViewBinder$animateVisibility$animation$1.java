package com.android.systemui.volume.dialog.ui.binder;

import android.view.View;
import androidx.compose.ui.util.MathHelpersKt;
import androidx.dynamicanimation.animation.DynamicAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class VolumeDialogViewBinder$animateVisibility$animation$1 implements DynamicAnimation.OnAnimationUpdateListener {
    public /* synthetic */ View $view;
    public /* synthetic */ VolumeDialogViewBinder this$0;

    @Override // androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationUpdateListener
    public final void onAnimationUpdate(DynamicAnimation dynamicAnimation, float f, float f2) {
        View view = this.$view;
        view.setAlpha((float) Math.ceil(f));
        view.setTranslationX(MathHelpersKt.lerp(f, view.getWidth(), 0));
    }
}
