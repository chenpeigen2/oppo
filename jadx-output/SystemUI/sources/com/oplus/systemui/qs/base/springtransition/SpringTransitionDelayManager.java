package com.oplus.systemui.qs.base.springtransition;

import android.os.Handler;
import android.os.Looper;
import android.view.ViewGroup;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SpringTransitionDelayManager extends SpringTransitionManager {
    private final Map<Long, Pair<Runnable, List<SpringTransition>>> delayRunnables;
    private final Map<SpringTransition, Long> delayTransitions;
    private final Handler handler;

    public SpringTransitionDelayManager(ViewGroup viewGroup) {
        super(viewGroup);
        this.delayTransitions = new LinkedHashMap();
        this.delayRunnables = new LinkedHashMap();
        this.handler = new Handler(Looper.getMainLooper());
    }

    public final boolean addTransition(SpringTransition springTransition, long j) {
        Map<SpringTransition, Long> map = this.delayTransitions;
        if (j > 0) {
            map.put(springTransition, Long.valueOf(j));
        } else {
            map.remove(springTransition);
        }
        return super.addTransition(springTransition);
    }

    @Override // com.oplus.systemui.qs.base.springtransition.SpringTransitionManager
    public final void cancelTransition() {
        super.cancelTransition();
        Iterator<Map.Entry<Long, Pair<Runnable, List<SpringTransition>>>> it = this.delayRunnables.entrySet().iterator();
        while (it.hasNext()) {
            this.handler.removeCallbacks(it.next().getValue().getFirst());
        }
        this.delayRunnables.clear();
    }

    @Override // com.oplus.systemui.qs.base.springtransition.SpringTransitionManager
    public boolean removeTransition(SpringTransition springTransition) {
        this.delayTransitions.remove(springTransition);
        return super.removeTransition(springTransition);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
    @Override // com.oplus.systemui.qs.base.springtransition.SpringTransitionManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean startTransition(com.oplus.systemui.qs.base.springtransition.SpringTransition r6, kotlin.Pair<java.lang.Float, java.lang.Float> r7) {
        /*
            r5 = this;
            java.util.Map<com.oplus.systemui.qs.base.springtransition.SpringTransition, java.lang.Long> r0 = r5.delayTransitions
            java.lang.Object r0 = r0.get(r6)
            java.lang.Long r0 = (java.lang.Long) r0
            r1 = 0
            if (r0 == 0) goto L11
            long r3 = r0.longValue()
            goto L12
        L11:
            r3 = r1
        L12:
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L1b
            boolean r5 = super.startTransition(r6, r7)
            return r5
        L1b:
            java.util.Map<java.lang.Long, kotlin.Pair<java.lang.Runnable, java.util.List<com.oplus.systemui.qs.base.springtransition.SpringTransition>>> r0 = r5.delayRunnables
            java.lang.Long r1 = java.lang.Long.valueOf(r3)
            java.lang.Object r0 = r0.get(r1)
            kotlin.Pair r0 = (kotlin.Pair) r0
            if (r0 == 0) goto L31
            java.lang.Object r0 = r0.getFirst()
            java.lang.Runnable r0 = (java.lang.Runnable) r0
            if (r0 != 0) goto L44
        L31:
            com.oplus.systemui.qs.base.springtransition.SpringTransitionDelayManager$startTransition$runnable$1 r0 = new com.oplus.systemui.qs.base.springtransition.SpringTransitionDelayManager$startTransition$runnable$1
            r0.<init>()
            r0.this$0 = r5
            r0.$delay = r3
            r0.$pair = r7
            java.lang.invoke.VarHandle.storeStoreFence()
            android.os.Handler r7 = r5.handler
            r7.postDelayed(r0, r3)
        L44:
            r6.releaseInvalidProperty()
            java.util.Iterator r7 = r6.getAllTargetProperties()
        L4b:
            boolean r1 = r7.hasNext()
            if (r1 == 0) goto L5c
            java.lang.Object r1 = r7.next()
            com.oplus.systemui.qs.base.springtransition.TransitionProperty r1 = (com.oplus.systemui.qs.base.springtransition.TransitionProperty) r1
            r2 = 0
            r1.setProgress(r2)
            goto L4b
        L5c:
            java.util.Map<java.lang.Long, kotlin.Pair<java.lang.Runnable, java.util.List<com.oplus.systemui.qs.base.springtransition.SpringTransition>>> r7 = r5.delayRunnables
            java.lang.Long r1 = java.lang.Long.valueOf(r3)
            java.lang.Object r7 = r7.get(r1)
            kotlin.Pair r7 = (kotlin.Pair) r7
            if (r7 == 0) goto L72
            java.lang.Object r7 = r7.getSecond()
            java.util.List r7 = (java.util.List) r7
            if (r7 != 0) goto L85
        L72:
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.Map<java.lang.Long, kotlin.Pair<java.lang.Runnable, java.util.List<com.oplus.systemui.qs.base.springtransition.SpringTransition>>> r5 = r5.delayRunnables
            java.lang.Long r1 = java.lang.Long.valueOf(r3)
            kotlin.Pair r2 = new kotlin.Pair
            r2.<init>(r0, r7)
            r5.put(r1, r2)
        L85:
            r7.add(r6)
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.qs.base.springtransition.SpringTransitionDelayManager.startTransition(com.oplus.systemui.qs.base.springtransition.SpringTransition, kotlin.Pair):boolean");
    }

    @Override // com.oplus.systemui.qs.base.springtransition.SpringTransitionManager
    public boolean addTransition(SpringTransition springTransition) {
        return addTransition(springTransition, 0L);
    }
}
