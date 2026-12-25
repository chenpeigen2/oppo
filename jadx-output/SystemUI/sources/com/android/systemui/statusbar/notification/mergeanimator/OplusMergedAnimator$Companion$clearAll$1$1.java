package com.android.systemui.statusbar.notification.mergeanimator;

import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class OplusMergedAnimator$Companion$clearAll$1$1 implements COUIDynamicAnimation.OnAnimationEndListener {
    public /* synthetic */ Function0 $isShadeShowing;
    public /* synthetic */ int $key;
    public /* synthetic */ OplusMergedAnimator $value;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        if (!((Boolean) this.$isShadeShowing.invoke()).booleanValue()) {
            OplusMergedAnimator.Companion.getAllMergedAnimators().set(this.$key, null);
        }
        this.$value.getAnimation().removeEndListener(this);
    }
}
