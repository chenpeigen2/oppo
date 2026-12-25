package kotlinx.coroutines.selects;

import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.DelayKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class OnTimeoutKt {
    public static final <R> void onTimeout(SelectBuilder selectBuilder, long j, Function1 function1) {
        OnTimeout onTimeout = new OnTimeout();
        onTimeout.timeMillis = j;
        VarHandle.storeStoreFence();
        selectBuilder.invoke(onTimeout.getSelectClause(), function1);
    }

    /* renamed from: onTimeout-8Mi8wO0, reason: not valid java name */
    public static final <R> void m11165onTimeout8Mi8wO0(SelectBuilder selectBuilder, long j, Function1 function1) {
        onTimeout(selectBuilder, DelayKt.m11126toDelayMillisLRDsOJo(j), function1);
    }
}
