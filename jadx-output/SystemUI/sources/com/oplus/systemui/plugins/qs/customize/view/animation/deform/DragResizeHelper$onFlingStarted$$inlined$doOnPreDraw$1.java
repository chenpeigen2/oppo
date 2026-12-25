package com.oplus.systemui.plugins.qs.customize.view.animation.deform;

import android.graphics.Rect;
import android.view.ViewGroup;
import com.oplus.systemui.plugins.qs.customize.view.deformation.DeformationFrameLayout$dragResizeHelperCallback$1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class DragResizeHelper$onFlingStarted$$inlined$doOnPreDraw$1 implements Runnable {
    public /* synthetic */ Rect $lastHostViewBounds$inlined;
    public /* synthetic */ DragResizeHelper this$0;

    @Override // java.lang.Runnable
    public final void run() {
        if (((DeformationFrameLayout$dragResizeHelperCallback$1) this.this$0.resizeCallback).isDeforming) {
            ViewGroup viewGroup = this.this$0.currHostView;
            if (viewGroup == null) {
                viewGroup = null;
            }
            Rect rect = this.$lastHostViewBounds$inlined;
            viewGroup.setLeftTopRightBottom(rect.left, rect.top, rect.right, rect.bottom);
            ((DeformationFrameLayout$dragResizeHelperCallback$1) this.this$0.resizeCallback).onSizeChanged(this.$lastHostViewBounds$inlined.width(), this.$lastHostViewBounds$inlined.height());
            this.this$0.cellHostView.suppressLayout(true);
        }
    }
}
