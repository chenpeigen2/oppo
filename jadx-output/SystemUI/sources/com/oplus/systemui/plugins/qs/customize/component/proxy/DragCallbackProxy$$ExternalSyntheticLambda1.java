package com.oplus.systemui.plugins.qs.customize.component.proxy;

import com.oplus.systemui.plugins.qs.customize.component.proxy.DragCallbackProxy;
import com.oplus.systemui.plugins.qs.customize.view.animation.drag.data.CrossRegionDragData;
import com.oplusos.systemui.common.model.Loc;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class DragCallbackProxy$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                DragCallbackProxy.Companion companion = DragCallbackProxy.Companion;
                ((CrossRegionDragData) obj).setOriginLoc((Loc) obj2);
                break;
            default:
                CrossRegionDragData crossRegionDragData = (CrossRegionDragData) obj;
                DragCallbackProxy.Companion companion2 = DragCallbackProxy.Companion;
                crossRegionDragData.setCurrentDragIntent(((DragCallbackProxy) obj2).getIntentTarget());
                crossRegionDragData.setInsertSpecInOtherArea(null);
                break;
        }
        return Unit.INSTANCE;
    }
}
