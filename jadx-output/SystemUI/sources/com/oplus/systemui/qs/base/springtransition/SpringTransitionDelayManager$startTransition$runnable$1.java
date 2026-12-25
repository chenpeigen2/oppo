package com.oplus.systemui.qs.base.springtransition;

import java.util.List;
import kotlin.Pair;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SpringTransitionDelayManager$startTransition$runnable$1 implements Runnable {
    public /* synthetic */ long $delay;
    public /* synthetic */ Pair $pair;
    public /* synthetic */ SpringTransitionDelayManager this$0;

    @Override // java.lang.Runnable
    public final void run() {
        List<SpringTransition> list;
        Pair pair = (Pair) this.this$0.delayRunnables.get(Long.valueOf(this.$delay));
        if (pair != null && (list = (List) pair.getSecond()) != null) {
            SpringTransitionDelayManager springTransitionDelayManager = this.this$0;
            Pair pair2 = this.$pair;
            for (SpringTransition springTransition : list) {
                if (super/*com.oplus.systemui.qs.base.springtransition.SpringTransitionManager*/.startTransition(springTransition, pair2)) {
                    springTransition.addOnEndListener(springTransitionDelayManager);
                }
            }
        }
        this.this$0.delayRunnables.remove(Long.valueOf(this.$delay));
    }
}
