package com.android.systemui.kairos.internal;

import androidx.collection.MutableScatterMap;
import com.android.systemui.kairos.MergeKt$$ExternalSyntheticOutline0;
import com.android.systemui.kairos.internal.store.ArrayMapK;
import com.android.systemui.kairos.internal.store.HashMapK;
import com.android.systemui.kairos.internal.store.MapK;
import com.android.systemui.kairos.internal.store.NoValue;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class StateImplKt$$ExternalSyntheticLambda25 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Object f$2;

    public /* synthetic */ StateImplKt$$ExternalSyntheticLambda25(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                Init init = (Init) this.f$0;
                Init init2 = (Init) this.f$1;
                Function3 function3 = (Function3) this.f$2;
                EvalScope evalScope = (EvalScope) obj;
                Object[] objArrM5846unboximpl = ((ArrayMapK) ((MapK) obj2)).m5846unboximpl();
                return function3.invoke(evalScope, ArrayMapK.m5837containsKeyimpl(0, objArrM5846unboximpl) ? ((PullNode) ArrayMapK.m5841getValueimpl(0, objArrM5846unboximpl)).getPushEvent(0, evalScope) : MergeKt$$ExternalSyntheticOutline0.m((StateImpl) init.connect(evalScope), evalScope), objArrM5846unboximpl[1] != NoValue.INSTANCE ? ((PullNode) ArrayMapK.m5841getValueimpl(1, objArrM5846unboximpl)).getPushEvent(0, evalScope) : MergeKt$$ExternalSyntheticOutline0.m((StateImpl) init2.connect(evalScope), evalScope));
            default:
                MutableScatterMap mutableScatterMap = (MutableScatterMap) this.f$0;
                MutableScatterMap mutableScatterMap2 = (MutableScatterMap) this.f$1;
                EvalScope evalScope2 = (EvalScope) this.f$2;
                mutableScatterMap.put(obj, mutableScatterMap2.containsKey(obj) ? ((PullNode) HashMapK.m5852getValueimpl(mutableScatterMap2, obj)).getPushEvent(0, evalScope2) : MergeKt$$ExternalSyntheticOutline0.m((StateImpl) obj2, evalScope2));
                return Unit.INSTANCE;
        }
    }
}
