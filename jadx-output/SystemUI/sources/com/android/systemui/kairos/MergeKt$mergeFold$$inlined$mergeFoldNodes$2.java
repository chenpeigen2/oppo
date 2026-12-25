package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.EvalScope;
import com.android.systemui.kairos.internal.PullNode;
import com.android.systemui.kairos.internal.store.ArrayMapK;
import com.android.systemui.kairos.internal.store.MapK;
import com.android.systemui.kairos.internal.store.NoValue;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MergeKt$mergeFold$$inlined$mergeFoldNodes$2 implements Function2 {
    public /* synthetic */ Function3 $fold$inlined;
    public /* synthetic */ Object $initialValue;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        EvalScope evalScope = (EvalScope) obj;
        Object objInvoke = this.$initialValue;
        for (Object obj3 : ((ArrayMapK) ((MapK) obj2)).m5846unboximpl()) {
            if (obj3 != NoValue.INSTANCE) {
                objInvoke = this.$fold$inlined.invoke(evalScope, ((PullNode) obj3).getPushEvent(0, evalScope), objInvoke);
            }
        }
        return objInvoke;
    }
}
