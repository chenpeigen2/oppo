package com.oplus.systemui.notification.stackednotification.transformer;

import android.view.View;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class StackedProgressSpringAnimator$getOrCreateAnimator$2$1 implements COUIDynamicAnimation.OnAnimationUpdateListener {
    public /* synthetic */ View $view;
    public /* synthetic */ StackedProgressSpringAnimator this$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
    public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        this.this$0.onProgressUpdated.invoke(this.$view, Float.valueOf(f));
    }
}
