package com.android.systemui.animation.back;

import android.window.BackEvent;
import com.android.internal.dynamicanimation.animation.DynamicAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class FlingOnBackAnimationCallback$backInvokedFlingUpdateListener$1 implements DynamicAnimation.OnAnimationUpdateListener {
    public /* synthetic */ FlingOnBackAnimationCallback this$0;

    public final void onAnimationUpdate(DynamicAnimation dynamicAnimation, float f, float f2) {
        BackEvent backEvent = this.this$0.lastBackEvent;
        if (backEvent != null) {
            this.this$0.onBackProgressedCompat(new BackEvent(backEvent.getTouchX(), backEvent.getTouchY(), f / 100.0f, backEvent.getSwipeEdge(), backEvent.getFrameTimeMillis()));
        }
    }
}
