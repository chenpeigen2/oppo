package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.util.NameData;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class PullNodesKt {
    private static final EventsImpl neverImpl = new PullNodesKt$special$$inlined$EventsImplCheap$1();

    public static final <A> EventsImpl cached(EventsImpl eventsImpl, NameData nameData) {
        TransactionCache transactionCache = new TransactionCache();
        PullNodesKt$cached$$inlined$EventsImplCheap$1 pullNodesKt$cached$$inlined$EventsImplCheap$1 = new PullNodesKt$cached$$inlined$EventsImplCheap$1();
        pullNodesKt$cached$$inlined$EventsImplCheap$1.$this_cached$inlined = eventsImpl;
        pullNodesKt$cached$$inlined$EventsImplCheap$1.$nameData$inlined = nameData;
        pullNodesKt$cached$$inlined$EventsImplCheap$1.$key$inlined = transactionCache;
        VarHandle.storeStoreFence();
        return pullNodesKt$cached$$inlined$EventsImplCheap$1;
    }

    public static final EventsImpl getNeverImpl() {
        return neverImpl;
    }

    public static final <A, B> EventsImpl mapImpl(Function1 function1, NameData nameData, Function3 function3) {
        return new PullNodesKt$cached$$inlined$EventsImplCheap$1(function1, nameData, function3);
    }
}
