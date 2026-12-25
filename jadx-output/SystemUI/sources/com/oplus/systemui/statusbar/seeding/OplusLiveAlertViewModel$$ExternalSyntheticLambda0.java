package com.oplus.systemui.statusbar.seeding;

import java.util.Collection;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class OplusLiveAlertViewModel$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ OplusLiveAlertViewModel f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        boolean z;
        List<Pair> listZip = CollectionsKt___CollectionsKt.zip((List) obj, (List) obj2);
        if ((listZip instanceof Collection) && listZip.isEmpty()) {
            z = true;
        } else {
            for (Pair pair : listZip) {
                LiveAlertChipModel liveAlertChipModel = (LiveAlertChipModel) pair.component1();
                LiveAlertChipModel liveAlertChipModel2 = (LiveAlertChipModel) pair.component2();
                if (liveAlertChipModel.getChipType() != liveAlertChipModel2.getChipType() || !Intrinsics.areEqual(liveAlertChipModel.getModel(), liveAlertChipModel2.getModel()) || !Intrinsics.areEqual(OplusLiveAlertViewModel.chipCardStopId(liveAlertChipModel), OplusLiveAlertViewModel.chipCardStopId(liveAlertChipModel2))) {
                    z = false;
                    break;
                }
            }
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
