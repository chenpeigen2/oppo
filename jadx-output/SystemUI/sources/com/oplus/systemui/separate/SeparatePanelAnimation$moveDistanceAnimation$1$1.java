package com.oplus.systemui.separate;

import com.android.internal.dynamicanimation.animation.DynamicAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class SeparatePanelAnimation$moveDistanceAnimation$1$1 implements DynamicAnimation.OnAnimationUpdateListener {
    public /* synthetic */ SeparatePanelAnimation this$0;

    public final void onAnimationUpdate(DynamicAnimation dynamicAnimation, float f, float f2) {
        if (this.this$0.getInTracking()) {
            SeparatePanelAnimation.access$updatePosition(this.this$0, f);
        }
    }
}
