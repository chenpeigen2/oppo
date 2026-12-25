package com.oplus.systemui.shade;

import android.util.MathUtils;
import android.view.View;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotificationPanelSeparateAnimationManagerImpl$alphaAnimateTo$springAnimation$1$1 implements COUIDynamicAnimation.OnAnimationUpdateListener {
    public /* synthetic */ float $endAlpha;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ float $startAlpha;
    public /* synthetic */ Function1 $update;
    public /* synthetic */ View $view;
    public /* synthetic */ NotificationPanelSeparateAnimationManagerImpl this$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
    public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        switch (this.$r8$classId) {
            case 0:
                float fLerp = MathUtils.lerp(this.$startAlpha, this.$endAlpha, f);
                Function1 function1 = this.$update;
                if (function1 != null) {
                    function1.invoke(Float.valueOf(fLerp));
                    break;
                } else {
                    this.$view.setTransitionAlpha(fLerp);
                    break;
                }
            default:
                float fLerp2 = MathUtils.lerp(this.$startAlpha, this.$endAlpha, f);
                Function1 function12 = this.$update;
                if (function12 != null) {
                    function12.invoke(Float.valueOf(fLerp2));
                    break;
                } else {
                    View view = this.$view;
                    view.setScaleX(fLerp2);
                    view.setScaleY(fLerp2);
                    break;
                }
        }
    }
}
