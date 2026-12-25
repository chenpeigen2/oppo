package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.MergeKt$$ExternalSyntheticOutline0;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.TaggingKt;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CachedNode implements PullNode {
    private final NameData nameData;
    private final TransactionCache transactionCache;
    private final PullNode upstream;

    public CachedNode(NameData nameData, TransactionCache transactionCache, PullNode pullNode) {
        this.nameData = nameData;
        this.transactionCache = transactionCache;
        this.upstream = pullNode;
        TaggingKt.forceInit(nameData);
    }

    public final NameData getNameData() {
        return this.nameData;
    }

    @Override // com.android.systemui.kairos.internal.PullNode
    public Object getPushEvent(int i, EvalScope evalScope) {
        TransactionCache transactionCache = this.transactionCache;
        CachedNode$getPushEvent$2$deferred$2$1 cachedNode$getPushEvent$2$deferred$2$1 = new CachedNode$getPushEvent$2$deferred$2$1(0);
        cachedNode$getPushEvent$2$deferred$2$1.$evalScope = evalScope;
        cachedNode$getPushEvent$2$deferred$2$1.this$0 = this;
        VarHandle.storeStoreFence();
        return ((Lazy) transactionCache.getOrPut(evalScope, cachedNode$getPushEvent$2$deferred$2$1)).getValue();
    }

    public final PullNode getUpstream() {
        return this.upstream;
    }

    public String toString() {
        return MergeKt$$ExternalSyntheticOutline0.m(super.toString(), "[", this.nameData, "]");
    }
}
