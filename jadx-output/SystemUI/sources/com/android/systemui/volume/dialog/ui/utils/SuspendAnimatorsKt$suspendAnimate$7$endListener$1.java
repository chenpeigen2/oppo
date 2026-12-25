package com.android.systemui.volume.dialog.ui.utils;

import androidx.dynamicanimation.animation.DynamicAnimation;
import kotlin.Unit;
import kotlinx.coroutines.CancellableContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class SuspendAnimatorsKt$suspendAnimate$7$endListener$1 implements DynamicAnimation.OnAnimationEndListener {
    public /* synthetic */ CancellableContinuationImpl $continuation;

    @Override // androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
        SuspendAnimatorsKt.access$resumeIfCan(this.$continuation, Unit.INSTANCE);
    }
}
