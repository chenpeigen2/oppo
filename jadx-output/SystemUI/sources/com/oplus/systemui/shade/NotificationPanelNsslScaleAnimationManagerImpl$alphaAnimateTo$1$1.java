package com.oplus.systemui.shade;

import android.util.MathUtils;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotificationPanelNsslScaleAnimationManagerImpl$alphaAnimateTo$1$1 implements COUIDynamicAnimation.OnAnimationUpdateListener {
    public /* synthetic */ float $endAlpha;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ float $startAlpha;
    public /* synthetic */ Function1 $update;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
    public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        switch (this.$r8$classId) {
            case 0:
                this.$update.invoke(Float.valueOf(MathUtils.lerp(this.$startAlpha, this.$endAlpha, f)));
                break;
            default:
                this.$update.invoke(Float.valueOf(MathUtils.lerp(this.$startAlpha, this.$endAlpha, f)));
                break;
        }
    }
}
