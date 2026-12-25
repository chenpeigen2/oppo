package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.EvalScope;
import com.android.systemui.kairos.internal.PullNode;
import com.android.systemui.kairos.internal.store.ArrayMapK;
import com.android.systemui.kairos.internal.store.MapK;
import com.android.systemui.kairos.internal.store.NoValue;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MergeKt$mergeWith$$inlined$mergeNodes$2 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function3 $transformCoincidence$inlined;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                EvalScope evalScope = (EvalScope) obj;
                Object[] objArrM5846unboximpl = ((ArrayMapK) ((MapK) obj2)).m5846unboximpl();
                PullNode pullNode = (PullNode) ArrayMapK.m5839getimpl(objArrM5846unboximpl, 0);
                PullNode pullNode2 = (PullNode) ArrayMapK.m5839getimpl(objArrM5846unboximpl, 1);
                if (pullNode == null) {
                    if (pullNode2 != null) {
                        return pullNode2.getPushEvent(0, evalScope);
                    }
                    Path$$ExternalSyntheticBUOutline0.m$1("unexpected missing merge result");
                    return null;
                }
                Object pushEvent = pullNode.getPushEvent(0, evalScope);
                if (pullNode2 == null) {
                    return pushEvent;
                }
                return this.$transformCoincidence$inlined.invoke(evalScope, pushEvent, pullNode2.getPushEvent(0, evalScope));
            default:
                EvalScope evalScope2 = (EvalScope) obj;
                Object obj3 = NoValue.INSTANCE;
                for (Object obj4 : ((ArrayMapK) ((MapK) obj2)).m5846unboximpl()) {
                    Object obj5 = NoValue.INSTANCE;
                    if (obj4 != obj5) {
                        Object pushEvent2 = ((PullNode) obj4).getPushEvent(0, evalScope2);
                        Object objInvoke = pushEvent2;
                        if (obj3 != obj5) {
                            objInvoke = this.$transformCoincidence$inlined.invoke(evalScope2, obj3, pushEvent2);
                        }
                        obj3 = objInvoke;
                    }
                }
                return obj3;
        }
    }
}
