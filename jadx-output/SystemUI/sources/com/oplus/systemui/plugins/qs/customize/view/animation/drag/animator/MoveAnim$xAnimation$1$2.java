package com.oplus.systemui.plugins.qs.customize.view.animation.drag.animator;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.oplus.systemui.qs.base.widget.recyclerview.ParallelCOUIRecyclerView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class MoveAnim$xAnimation$1$2 implements COUIDynamicAnimation.OnAnimationEndListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MoveAnim this$0;

    public /* synthetic */ MoveAnim$xAnimation$1$2(int i) {
        this.$r8$classId = i;
    }

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        View view;
        View view2;
        switch (this.$r8$classId) {
            case 0:
                MoveAnim moveAnim = this.this$0;
                RecyclerView.ViewHolder viewHolder = moveAnim.viewHolder;
                if (viewHolder != null && (view = viewHolder.itemView) != null) {
                    ParallelCOUIRecyclerView.Companion.ignoreParentBounds(view, moveAnim.yAnimation.mRunning);
                    break;
                }
                break;
            default:
                MoveAnim moveAnim2 = this.this$0;
                RecyclerView.ViewHolder viewHolder2 = moveAnim2.viewHolder;
                if (viewHolder2 != null && (view2 = viewHolder2.itemView) != null) {
                    ParallelCOUIRecyclerView.Companion.ignoreParentBounds(view2, moveAnim2.xAnimation.mRunning);
                    break;
                }
                break;
        }
    }
}
