package com.oplus.systemui.plugins.qs.customize.view.animation.drag.animator;

import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class PressAnim$endListener$1 implements COUIDynamicAnimation.OnAnimationEndListener {
    public Function0 onAnimationEnd;
    public /* synthetic */ PressAnim this$0;

    public final Function0 getOnAnimationEnd() {
        return this.onAnimationEnd;
    }

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        PressAnim pressAnim = this.this$0;
        if (!z) {
            LogUtil.i$default(LogUtil.TAG_QS, "PressAnim", "endDragAnim onAnimationEnd", null, 8);
            pressAnim.setViewHolder(null);
            Function0 function0 = this.onAnimationEnd;
            if (function0 != null) {
                function0.invoke();
            }
        }
        pressAnim.scaleAnimation.removeEndListener(this);
    }

    public final void setOnAnimationEnd(Function0 function0) {
        this.onAnimationEnd = function0;
    }
}
