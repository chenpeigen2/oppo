package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.internal.util.LogIndent;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$IntRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SchedulerImpl$drain$1 implements Function2 {
    public final /* synthetic */ int $maxDepth;
    public final /* synthetic */ Ref$IntRef $total;
    public final /* synthetic */ SchedulerImpl this$0;

    public SchedulerImpl$drain$1(int i, SchedulerImpl schedulerImpl, Ref$IntRef ref$IntRef) {
        this.$maxDepth = i;
        this.this$0 = schedulerImpl;
        this.$total = ref$IntRef;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = ((LogIndent) obj).currentLogIndent;
        Function2 function2 = (Function2) obj2;
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (true) {
            SchedulerImpl schedulerImpl = this.this$0;
            Pair pair = (Pair) schedulerImpl.scheduledQ.peek();
            if (pair == null || ((Number) pair.getFirst()).intValue() > this.$maxDepth) {
                break;
            }
            Pair pair2 = (Pair) schedulerImpl.scheduledQ.remove();
            int iIntValue = ((Number) pair2.component1()).intValue();
            MuxNode muxNode = (MuxNode) pair2.component2();
            if (!muxNode.getDepthTracker().dirty_depthIsDirect || iIntValue >= muxNode.getDepthTracker().getDirty_directDepth()) {
                i2++;
                arrayList.add(muxNode);
            } else {
                schedulerImpl.scheduledQ.add(TuplesKt.to(Integer.valueOf(muxNode.getDepthTracker().getDirty_directDepth()), muxNode));
            }
        }
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            function2.invoke(LogIndent.m5864boximpl(0), (MuxNode) arrayList.get(i3));
        }
        this.$total.element += i2;
        return Unit.INSTANCE;
    }
}
