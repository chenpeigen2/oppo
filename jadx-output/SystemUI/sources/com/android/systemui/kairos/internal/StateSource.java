package com.android.systemui.kairos.internal;

import android.support.v4.media.session.MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0;
import com.android.systemui.kairos.util.Maybe;
import com.android.systemui.kairos.util.MaybeKt;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.TaggingKt;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyKt;
import kotlin.Pair;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class StateSource extends CachedStateStore {
    private Lazy _current;
    private final NameData nameData;
    private final TransactionCache transactionCache;
    private NodeConnection upstreamConnection;
    public long writeEpoch;

    public StateSource(Lazy lazy, NameData nameData) {
        this.nameData = nameData;
        TaggingKt.forceInit(nameData);
        this.transactionCache = new TransactionCache();
        this._current = lazy;
    }

    @Override // com.android.systemui.kairos.internal.StateStore
    public Pair<Object, Long> getCurrentWithEpoch(EvalScope evalScope) {
        TransactionCache transactionCache = this.transactionCache;
        StateSource$$ExternalSyntheticLambda0 stateSource$$ExternalSyntheticLambda0 = new StateSource$$ExternalSyntheticLambda0();
        stateSource$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        return (Pair) transactionCache.getOrPut(evalScope, stateSource$$ExternalSyntheticLambda0);
    }

    public final NameData getNameData() {
        return this.nameData;
    }

    /* renamed from: getStorageUnsafe-f9iE5qs, reason: not valid java name */
    public final Object m5833getStorageUnsafef9iE5qs() {
        return this._current.isInitialized() ? Maybe.Companion.m5873presentae06X6M(this._current.getValue()) : MaybeKt.maybeOf();
    }

    public final NodeConnection getUpstreamConnection() {
        return this.upstreamConnection;
    }

    public final void kill() {
        this.upstreamConnection = null;
    }

    public final void schedule(int i, EvalScope evalScope) {
        NodeConnection nodeConnection = this.upstreamConnection;
        nodeConnection.getClass();
        EventsImplKt.getPushEvent(nodeConnection, i, evalScope);
    }

    @Override // com.android.systemui.kairos.internal.CachedStateStore
    public final void setCacheFromPush(long j, Object obj) {
        this._current = LazyKt__LazyKt.lazyOf(obj);
        this.writeEpoch = j + 1;
    }

    public final void setUpstreamConnection(NodeConnection nodeConnection) {
        this.upstreamConnection = nodeConnection;
    }

    public String toString() {
        NameData nameData = this.nameData;
        Lazy lazy = this._current;
        long j = this.writeEpoch;
        StringBuilder sb = new StringBuilder("StateImpl(nameTag=");
        sb.append(nameData);
        sb.append(", current=");
        sb.append(lazy);
        sb.append(", writeEpoch=");
        return MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0.m(j, ")", sb);
    }

    public StateSource(Object obj, NameData nameData) {
        this(LazyKt__LazyKt.lazyOf(obj), nameData);
    }
}
