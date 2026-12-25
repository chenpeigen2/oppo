package com.oplus.systemui.shade;

import android.util.MathUtils;
import android.view.View;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class NotificationPanelChildAppearAnimationManagerImpl$animateTo$springAnimation$1$1 implements COUIDynamicAnimation.OnAnimationUpdateListener {
    public /* synthetic */ float $endAlpha;
    public /* synthetic */ float $endScale;
    public /* synthetic */ float $startAlpha;
    public /* synthetic */ float $startScale;
    public /* synthetic */ Function2 $update;
    public /* synthetic */ View $view;
    public /* synthetic */ NotificationPanelChildAppearAnimationManagerImpl this$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
    public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        float fLerp = MathUtils.lerp(this.$startAlpha, this.$endAlpha, f);
        float fLerp2 = MathUtils.lerp(this.$startScale, this.$endScale, f);
        Function2 function2 = this.$update;
        if (function2 != null) {
            function2.invoke(Float.valueOf(fLerp), Float.valueOf(fLerp2));
            return;
        }
        View view = this.$view;
        view.setScaleX(fLerp2);
        view.setScaleY(fLerp2);
        view.setTransitionAlpha(fLerp);
    }
}
