package com.android.systemui.animation.back;

import com.android.internal.dynamicanimation.animation.DynamicAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class FlingOnBackAnimationCallback$backInvokedFlingEndListener$1 implements DynamicAnimation.OnAnimationEndListener {
    public /* synthetic */ FlingOnBackAnimationCallback this$0;

    public final void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
        this.this$0.onBackInvokedCompat();
        this.this$0.reset();
    }
}
