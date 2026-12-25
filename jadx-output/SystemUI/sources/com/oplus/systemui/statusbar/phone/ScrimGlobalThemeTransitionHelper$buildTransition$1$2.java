package com.oplus.systemui.statusbar.phone;

import android.graphics.drawable.Drawable;
import com.android.systemui.statusbar.phone.ScrimController;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.oplusos.systemui.common.blurability.ViewBlurProxy;
import com.oplusos.systemui.common.blurability.drawable.AutoBlurDrawable;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ScrimGlobalThemeTransitionHelper$buildTransition$1$2 implements COUIDynamicAnimation.OnAnimationUpdateListener {
    public /* synthetic */ AutoBlurDrawable $cloneDrawable;
    public /* synthetic */ ScrimGlobalThemeTransitionHelper this$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
    public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        ScrimGlobalThemeTransitionHelper scrimGlobalThemeTransitionHelper = this.this$0;
        scrimGlobalThemeTransitionHelper.curTransitionProgress = f;
        scrimGlobalThemeTransitionHelper.curVelocity = f2;
        AutoBlurDrawable autoBlurDrawable = this.$cloneDrawable;
        ViewBlurProxy viewBlurProxy = autoBlurDrawable.getViewBlurProxy();
        ViewBlurProxy.Companion companion = ViewBlurProxy.Companion;
        Drawable blurDrawable = viewBlurProxy.getBlurDrawable(null);
        if (blurDrawable != null) {
            blurDrawable.setAlpha(MathKt.roundToInt((1.0f - f) * 255.0f));
        }
        autoBlurDrawable.getViewBlurProxy().applyBlurConfig();
        ScrimController scrimController = scrimGlobalThemeTransitionHelper.scrimController;
        (scrimController != null ? scrimController : null).getScrimBehind().setAlpha(f);
    }
}
