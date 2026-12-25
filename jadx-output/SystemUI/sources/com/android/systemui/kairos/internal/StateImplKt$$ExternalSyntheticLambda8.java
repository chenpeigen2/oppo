package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.MergeKt$$ExternalSyntheticOutline0;
import com.android.systemui.kairos.internal.store.ArrayMapK;
import com.android.systemui.kairos.internal.store.MapK;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class StateImplKt$$ExternalSyntheticLambda8 implements Function2 {
    public /* synthetic */ Init f$0;
    public /* synthetic */ DerivedZippedList f$1;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Init init = this.f$0;
        DerivedZippedList derivedZippedList = this.f$1;
        EvalScope evalScope = (EvalScope) obj;
        Object[] objArrM5846unboximpl = ((ArrayMapK) ((MapK) obj2)).m5846unboximpl();
        List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
        List list = (List) init.connect(evalScope);
        int size = list.size();
        for (int i = 0; i < size; i++) {
            listCreateListBuilder.add(ArrayMapK.m5837containsKeyimpl(i, objArrM5846unboximpl) ? ((PullNode) ArrayMapK.m5841getValueimpl(i, objArrM5846unboximpl)).getPushEvent(0, evalScope) : MergeKt$$ExternalSyntheticOutline0.m((StateImpl) list.get(i), evalScope));
        }
        List listBuild = CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder);
        derivedZippedList.getCurrentWithEpoch(evalScope);
        derivedZippedList.setCacheFromPush(evalScope.getEpoch(), listBuild);
        return listBuild;
    }
}
