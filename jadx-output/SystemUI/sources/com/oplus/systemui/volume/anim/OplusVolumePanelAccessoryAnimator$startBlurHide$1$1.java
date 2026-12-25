package com.oplus.systemui.volume.anim;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import com.oplus.systemui.volume.utils.material.OplusVolumeAutoBlurAnimHelper;
import com.oplusos.systemui.common.blurability.drawable.AutoBlurDrawable;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusVolumePanelAccessoryAnimator$startBlurHide$1$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ boolean $dispatchPanelBackgroundProgress;
    public /* synthetic */ OplusVolumePanelAccessoryAnimator this$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        Function1 onPanelBackgroundProgress;
        Float f = (Float) valueAnimator.getAnimatedValue();
        float fFloatValue = f.floatValue();
        Drawable drawable = (Drawable) this.this$0.backgroundDrawableProvider.invoke();
        if (drawable instanceof AutoBlurDrawable) {
            OplusVolumeAutoBlurAnimHelper.applyBlurAmount((AutoBlurDrawable) drawable, fFloatValue);
        }
        if (!this.$dispatchPanelBackgroundProgress || (onPanelBackgroundProgress = this.this$0.getOnPanelBackgroundProgress()) == null) {
            return;
        }
        onPanelBackgroundProgress.invoke(f);
    }
}
