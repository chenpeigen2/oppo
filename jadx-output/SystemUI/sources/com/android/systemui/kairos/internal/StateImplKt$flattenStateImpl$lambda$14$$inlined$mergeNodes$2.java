package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.internal.store.ArrayMapK;
import com.android.systemui.kairos.internal.store.MapK;
import kotlin.jvm.functions.Function2;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class StateImplKt$flattenStateImpl$lambda$14$$inlined$mergeNodes$2 implements Function2 {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        EvalScope evalScope = (EvalScope) obj;
        Object[] objArrM5846unboximpl = ((ArrayMapK) ((MapK) obj2)).m5846unboximpl();
        PullNode pullNode = (PullNode) ArrayMapK.m5839getimpl(objArrM5846unboximpl, 0);
        PullNode pullNode2 = (PullNode) ArrayMapK.m5839getimpl(objArrM5846unboximpl, 1);
        if (pullNode != null) {
            return pullNode2 == null ? pullNode.getPushEvent(0, evalScope) : pullNode2.getPushEvent(0, evalScope);
        }
        if (pullNode2 != null) {
            return pullNode2.getPushEvent(0, evalScope);
        }
        Path$$ExternalSyntheticBUOutline0.m$1("unexpected missing merge result");
        return null;
    }
}
