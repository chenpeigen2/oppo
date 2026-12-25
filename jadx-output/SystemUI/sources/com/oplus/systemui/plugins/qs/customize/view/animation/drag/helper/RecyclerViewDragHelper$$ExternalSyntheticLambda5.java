package com.oplus.systemui.plugins.qs.customize.view.animation.drag.helper;

import com.oplus.systemui.plugins.qs.customize.view.animation.drag.data.CrossRegionDragData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class RecyclerViewDragHelper$$ExternalSyntheticLambda5 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ RecyclerViewDragHelper f$0;

    public /* synthetic */ RecyclerViewDragHelper$$ExternalSyntheticLambda5(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        RecyclerViewDragHelper recyclerViewDragHelper = this.f$0;
        CrossRegionDragData crossRegionDragData = (CrossRegionDragData) obj;
        switch (i) {
            case 0:
                crossRegionDragData.setRegionFirstCrossed(recyclerViewDragHelper.isFirstCrossRegion());
                return Unit.INSTANCE;
            default:
                return RecyclerViewDragHelper.m10384$r8$lambda$iQtQUgLYg9T5Zfdfi9MlwmIKt4(recyclerViewDragHelper, crossRegionDragData);
        }
    }
}
