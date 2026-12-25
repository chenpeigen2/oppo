package com.oplus.systemui.plugins.qs.customize.view.animation.drag.animator;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class PressAnim$scaleAnimation$1$1 implements COUIDynamicAnimation.OnAnimationUpdateListener {
    public /* synthetic */ PressAnim this$0;

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationUpdateListener
    public final void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2) {
        View view;
        PressAnim pressAnim = this.this$0;
        RecyclerView.ViewHolder viewHolder = pressAnim.viewHolder;
        if (viewHolder == null || (view = viewHolder.itemView) == null) {
            return;
        }
        float f3 = f / 1000.0f;
        pressAnim.updateScale(view, f3, f3);
    }
}
