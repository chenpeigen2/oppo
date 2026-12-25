package com.oplus.systemui.media.output.page;

import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusPageManager$showAnimation$1$listener$1 implements COUIDynamicAnimation.OnAnimationEndListener {
    public /* synthetic */ Function0 $it;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        this.$it.invoke();
        cOUIDynamicAnimation.removeEndListener(this);
    }
}
