package com.oplus.systemui.util;

import android.view.Choreographer;
import com.android.internal.dynamicanimation.animation.SpringAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class OplusSpringAnimationExtKt {
    public static final void resetTo(SpringAnimation springAnimation, float f) {
        springAnimation.setStartValue(f);
        springAnimation.animateToFinalPosition(f);
        springAnimation.skipToEnd();
        springAnimation.doAnimationFrame((Choreographer.getInstance().getLastFrameTimeNanos() == Long.MIN_VALUE ? Choreographer.getInstance().getLastFrameTimeNanos() : System.nanoTime()) / 1000000);
        springAnimation.doAnimationFrame(0L);
    }
}
