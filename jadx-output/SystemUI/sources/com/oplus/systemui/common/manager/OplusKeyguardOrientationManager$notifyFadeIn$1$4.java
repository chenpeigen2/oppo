package com.oplus.systemui.common.manager;

import android.animation.ValueAnimator;
import com.oplus.systemui.common.manager.OplusKeyguardOrientationManager;
import java.util.Iterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusKeyguardOrientationManager$notifyFadeIn$1$4 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ OplusKeyguardOrientationManager this$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        Object animatedValue = valueAnimator.getAnimatedValue();
        Float f = animatedValue instanceof Float ? (Float) animatedValue : null;
        float fFloatValue = f != null ? f.floatValue() : 1.0f;
        Iterator it = this.this$0.callbacks.iterator();
        while (it.hasNext()) {
            ((OplusKeyguardOrientationManager.OrientationAnimationListener) it.next()).onAppearAnimationProgress(fFloatValue);
        }
    }
}
