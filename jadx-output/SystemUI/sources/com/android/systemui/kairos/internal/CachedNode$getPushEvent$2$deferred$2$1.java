package com.android.systemui.kairos.internal;

import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CachedNode$getPushEvent$2$deferred$2$1 implements Function0 {
    public /* synthetic */ EvalScope $evalScope;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ CachedNode this$0;

    public /* synthetic */ CachedNode$getPushEvent$2$deferred$2$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                EvalScope evalScope = this.$evalScope;
                CachedNode cachedNode = this.this$0;
                CachedNode$getPushEvent$2$deferred$2$1 cachedNode$getPushEvent$2$deferred$2$1 = new CachedNode$getPushEvent$2$deferred$2$1(1);
                cachedNode$getPushEvent$2$deferred$2$1.this$0 = cachedNode;
                cachedNode$getPushEvent$2$deferred$2$1.$evalScope = evalScope;
                VarHandle.storeStoreFence();
                return evalScope.deferAsync(cachedNode$getPushEvent$2$deferred$2$1);
            default:
                CachedNode cachedNode2 = this.this$0;
                return cachedNode2.getUpstream().getPushEvent(0, this.$evalScope);
        }
    }
}
