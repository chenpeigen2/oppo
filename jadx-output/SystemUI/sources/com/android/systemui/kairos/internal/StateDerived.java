package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.util.Maybe;
import com.android.systemui.kairos.util.MaybeKt;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.Pair;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class StateDerived extends CachedStateStore {
    public long invalidatedEpoch = Long.MIN_VALUE;
    public long validatedEpoch = Long.MIN_VALUE;
    private Object cache = EmptyCache.INSTANCE;
    private final TransactionCache transactionCache = new TransactionCache();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class EmptyCache {
        public static final EmptyCache INSTANCE = new EmptyCache();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof EmptyCache);
        }

        public final int hashCode() {
            return 2079003090;
        }

        public String toString() {
            return "EmptyCache";
        }
    }

    public final Object getCache() {
        return this.cache;
    }

    /* renamed from: getCachedUnsafe-f9iE5qs, reason: not valid java name */
    public final Object m5831getCachedUnsafef9iE5qs() {
        Object obj = this.cache;
        return obj == EmptyCache.INSTANCE ? MaybeKt.maybeOf() : Maybe.Companion.m5873presentae06X6M(obj);
    }

    @Override // com.android.systemui.kairos.internal.StateStore
    public Pair<Object, Long> getCurrentWithEpoch(EvalScope evalScope) {
        TransactionCache transactionCache = this.transactionCache;
        StateDerived$$ExternalSyntheticLambda0 stateDerived$$ExternalSyntheticLambda0 = new StateDerived$$ExternalSyntheticLambda0(0);
        stateDerived$$ExternalSyntheticLambda0.f$0 = evalScope;
        stateDerived$$ExternalSyntheticLambda0.f$1 = this;
        VarHandle.storeStoreFence();
        return (Pair) ((Lazy) transactionCache.getOrPut(evalScope, stateDerived$$ExternalSyntheticLambda0)).getValue();
    }

    public final long getValidatedEpoch() {
        return this.validatedEpoch;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Pair<java.lang.Object, java.lang.Long> pull(com.android.systemui.kairos.internal.EvalScope r6) {
        /*
            r5 = this;
            kotlin.Pair r6 = r5.recalc(r6)
            if (r6 == 0) goto L2a
            java.lang.Object r0 = r6.component1()
            java.lang.Object r6 = r6.component2()
            java.lang.Number r6 = (java.lang.Number) r6
            long r1 = r6.longValue()
            long r3 = r5.validatedEpoch
            int r6 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r6 <= 0) goto L28
            r5.validatedEpoch = r1
            java.lang.Object r6 = r5.cache
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r6 != 0) goto L28
            r5.cache = r0
            r5.invalidatedEpoch = r1
        L28:
            if (r0 != 0) goto L2c
        L2a:
            java.lang.Object r0 = r5.cache
        L2c:
            long r5 = r5.invalidatedEpoch
            java.lang.Long r5 = java.lang.Long.valueOf(r5)
            kotlin.Pair r5 = kotlin.TuplesKt.to(r0, r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.kairos.internal.StateDerived.pull(com.android.systemui.kairos.internal.EvalScope):kotlin.Pair");
    }

    public abstract Pair<Object, Long> recalc(EvalScope evalScope);

    @Override // com.android.systemui.kairos.internal.CachedStateStore
    public final void setCacheFromPush(long j, Object obj) {
        this.cache = obj;
        long j2 = j + 1;
        this.validatedEpoch = j2;
        this.invalidatedEpoch = j2;
    }
}
