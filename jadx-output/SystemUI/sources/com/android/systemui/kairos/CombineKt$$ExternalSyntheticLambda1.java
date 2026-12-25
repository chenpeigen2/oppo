package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.Init;
import com.android.systemui.kairos.internal.StateImplKt;
import com.android.systemui.kairos.util.NameData;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CombineKt$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ NameData f$1;

    public /* synthetic */ CombineKt$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                Iterable iterable = (Iterable) this.f$0;
                NameData nameData = this.f$1;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(((State) it.next()).getInit$vendor__oplus__packages__apps__systemui__utils__kairos__android_common__kairos());
                }
                CombineKt$$ExternalSyntheticLambda9 combineKt$$ExternalSyntheticLambda9 = new CombineKt$$ExternalSyntheticLambda9();
                combineKt$$ExternalSyntheticLambda9.f$0 = arrayList;
                VarHandle.storeStoreFence();
                return StateImplKt.zipStateList(nameData, new Init(nameData, combineKt$$ExternalSyntheticLambda9));
            default:
                NameData nameData2 = this.f$1;
                Map map = (Map) this.f$0;
                int size = map.size();
                CombineKt$combine$2$1 combineKt$combine$2$1 = new CombineKt$combine$2$1();
                combineKt$combine$2$1.$this_combine = map;
                VarHandle.storeStoreFence();
                return StateImplKt.zipStateMap(nameData2, size, new Init(nameData2, combineKt$combine$2$1));
        }
    }
}
