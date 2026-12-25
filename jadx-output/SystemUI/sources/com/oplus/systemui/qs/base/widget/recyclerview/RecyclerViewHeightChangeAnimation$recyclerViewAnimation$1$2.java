package com.oplus.systemui.qs.base.widget.recyclerview;

import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class RecyclerViewHeightChangeAnimation$recyclerViewAnimation$1$2 implements COUIDynamicAnimation.OnAnimationEndListener {
    public /* synthetic */ RecyclerViewHeightChangeAnimation this$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        this.this$0.recyclerView.setTransitionAlpha(1.0f);
        LogUtil.i$default(LogUtil.TAG_QS, "OplusItemShowHideAnimator", "recyclerViewAnimation onAnimationEnd, value=" + f, null, 8);
    }
}
