package com.oplus.systemui.plugins.qs.customize.component.proxy;

import com.oplus.systemui.plugins.qs.customize.component.proxy.DragCallbackProxy;
import com.oplus.systemui.plugins.qs.customize.view.animation.drag.data.CrossRegionDragData;
import com.oplus.systemui.plugins.qs.customize.view.animation.drag.data.OutputDragData;
import com.oplus.systemui.plugins.qs.customize.view.viewholder.TileViewModel;
import com.oplusos.systemui.common.viewholder.GridData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class DragCallbackProxy$$ExternalSyntheticLambda7 implements Function1 {
    public /* synthetic */ DragCallbackProxy f$0;
    public /* synthetic */ OutputDragData f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String spec;
        DragCallbackProxy dragCallbackProxy = this.f$0;
        OutputDragData outputDragData = this.f$1;
        CrossRegionDragData crossRegionDragData = (CrossRegionDragData) obj;
        DragCallbackProxy.Companion companion = DragCallbackProxy.Companion;
        crossRegionDragData.setCurrentDragIntent(dragCallbackProxy.getIntentTarget());
        Object data = ((GridData) outputDragData.getDragItemInfo()).getData();
        TileViewModel tileViewModel = data instanceof TileViewModel ? (TileViewModel) data : null;
        if (tileViewModel == null || (spec = tileViewModel.getSpec()) == null) {
            spec = "";
        }
        crossRegionDragData.setInsertSpecInOtherArea(spec);
        crossRegionDragData.setSwapDataInPersonalArea(null);
        crossRegionDragData.setLocInPersonalArea(null);
        return Unit.INSTANCE;
    }
}
