package com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel;

import com.android.systemui.kairos.State;
import com.android.systemui.kairos.StateKt;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class StackedMobileIconViewModelKairos$$ExternalSyntheticLambda1 implements Function2 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ StackedMobileIconViewModelKairos$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        List list = (List) obj2;
        switch (this.$r8$classId) {
            case 0:
                List<MobileIconViewModelKairos> list2 = list;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                for (MobileIconViewModelKairos mobileIconViewModelKairos : list2) {
                    State icon = mobileIconViewModelKairos.getIcon();
                    StackedMobileIconViewModelKairos$$ExternalSyntheticLambda2 stackedMobileIconViewModelKairos$$ExternalSyntheticLambda2 = new StackedMobileIconViewModelKairos$$ExternalSyntheticLambda2(3);
                    stackedMobileIconViewModelKairos$$ExternalSyntheticLambda2.f$0 = mobileIconViewModelKairos;
                    VarHandle.storeStoreFence();
                    arrayList.add(StateKt.map(icon, stackedMobileIconViewModelKairos$$ExternalSyntheticLambda2));
                }
                break;
            case 1:
                break;
            case 2:
                MobileIconViewModelKairos mobileIconViewModelKairos2 = (MobileIconViewModelKairos) CollectionsKt___CollectionsKt.firstOrNull(list);
                if (mobileIconViewModelKairos2 == null || (r3 = mobileIconViewModelKairos2.getNetworkTypeIcon()) == null) {
                    break;
                }
                break;
            case 3:
                MobileIconViewModelKairos mobileIconViewModelKairos3 = (MobileIconViewModelKairos) CollectionsKt___CollectionsKt.firstOrNull(list);
                if (mobileIconViewModelKairos3 == null || (r3 = mobileIconViewModelKairos3.getActivityInVisible()) == null) {
                    break;
                }
                break;
            case 4:
                MobileIconViewModelKairos mobileIconViewModelKairos4 = (MobileIconViewModelKairos) CollectionsKt___CollectionsKt.firstOrNull(list);
                if (mobileIconViewModelKairos4 == null || (r3 = mobileIconViewModelKairos4.getActivityOutVisible()) == null) {
                    break;
                }
                break;
            case 5:
                MobileIconViewModelKairos mobileIconViewModelKairos5 = (MobileIconViewModelKairos) CollectionsKt___CollectionsKt.firstOrNull(list);
                if (mobileIconViewModelKairos5 == null || (r3 = mobileIconViewModelKairos5.getActivityContainerVisible()) == null) {
                    break;
                }
                break;
            default:
                MobileIconViewModelKairos mobileIconViewModelKairos6 = (MobileIconViewModelKairos) CollectionsKt___CollectionsKt.firstOrNull(list);
                if (mobileIconViewModelKairos6 == null || (r3 = mobileIconViewModelKairos6.getRoaming()) == null) {
                    break;
                }
                break;
        }
        return StateKt.stateOf(Boolean.FALSE);
    }
}
