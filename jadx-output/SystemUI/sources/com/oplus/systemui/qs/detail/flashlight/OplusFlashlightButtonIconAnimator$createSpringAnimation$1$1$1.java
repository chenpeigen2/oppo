package com.oplus.systemui.qs.detail.flashlight;

import android.view.View;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusFlashlightButtonIconAnimator$createSpringAnimation$1$1$1 implements COUIDynamicAnimation.OnAnimationEndListener {
    public /* synthetic */ Function3 $listener;
    public /* synthetic */ View $view;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        this.$listener.invoke(this.$view, Boolean.valueOf(z), Float.valueOf(f));
    }
}
