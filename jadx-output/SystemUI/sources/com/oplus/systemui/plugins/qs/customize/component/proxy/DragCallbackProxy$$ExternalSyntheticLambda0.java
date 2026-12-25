package com.oplus.systemui.plugins.qs.customize.component.proxy;

import androidx.recyclerview.widget.RecyclerView;
import com.oplus.systemui.plugins.qs.customize.component.proxy.DragCallbackProxy;
import com.oplus.systemui.plugins.qs.customize.view.animation.drag.ISwapOrMove;
import com.oplus.systemui.plugins.qs.customize.view.animation.drag.helper.RecyclerViewDragHelper$notifyDragStart$1$1;
import com.oplusos.systemui.common.viewholder.GridData;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class DragCallbackProxy$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ GridData f$0;
    public /* synthetic */ ISwapOrMove f$1;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        GridData gridData = this.f$0;
        ISwapOrMove iSwapOrMove = this.f$1;
        GridData gridData2 = (GridData) obj;
        RecyclerView.ViewHolder viewHolder = (RecyclerView.ViewHolder) obj2;
        DragCallbackProxy.Companion companion = DragCallbackProxy.Companion;
        boolean z = false;
        if (gridData2 == null || gridData2.getUniqueId() != gridData.getUniqueId()) {
            if (gridData2 != null && iSwapOrMove != null && ((RecyclerViewDragHelper$notifyDragStart$1$1) iSwapOrMove).onAfterSwap(gridData2)) {
                z = true;
            }
        } else if (iSwapOrMove != null) {
            ((RecyclerViewDragHelper$notifyDragStart$1$1) iSwapOrMove).onAnimateAdd(gridData2, viewHolder);
        }
        return Boolean.valueOf(z);
    }
}
