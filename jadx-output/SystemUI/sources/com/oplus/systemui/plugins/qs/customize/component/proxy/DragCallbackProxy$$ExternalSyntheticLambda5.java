package com.oplus.systemui.plugins.qs.customize.component.proxy;

import com.oplus.systemui.plugins.qs.customize.component.proxy.DragCallbackProxy;
import com.oplus.systemui.plugins.qs.customize.view.animation.drag.data.CrossRegionDragData;
import com.oplus.systemui.plugins.qs.customize.view.animation.drag.data.OutputDragData;
import com.oplusos.systemui.common.model.Loc;
import com.oplusos.systemui.common.viewholder.GridData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$BooleanRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class DragCallbackProxy$$ExternalSyntheticLambda5 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ DragCallbackProxy f$1;
    public /* synthetic */ Object f$2;

    public /* synthetic */ DragCallbackProxy$$ExternalSyntheticLambda5(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return DragCallbackProxy.$r8$lambda$z858DC86rL7K2_vvkvDBIJivul4((OutputDragData) this.f$0, this.f$1, (Ref$BooleanRef) this.f$2, ((Boolean) obj).booleanValue());
            default:
                DragCallbackProxy dragCallbackProxy = this.f$1;
                Loc loc = (Loc) this.f$0;
                GridData gridData = (GridData) this.f$2;
                CrossRegionDragData crossRegionDragData = (CrossRegionDragData) obj;
                DragCallbackProxy.Companion companion = DragCallbackProxy.Companion;
                crossRegionDragData.setCurrentDragIntent(dragCallbackProxy.getIntentTarget());
                crossRegionDragData.setLocInPersonalArea(loc);
                crossRegionDragData.setSwapDataInPersonalArea(gridData);
                crossRegionDragData.setInsertSpecInOtherArea(null);
                return Unit.INSTANCE;
        }
    }
}
