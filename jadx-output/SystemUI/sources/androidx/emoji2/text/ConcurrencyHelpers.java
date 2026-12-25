package androidx.emoji2.text;

import java.lang.invoke.VarHandle;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class ConcurrencyHelpers {
    public static ThreadPoolExecutor createBackgroundPriorityExecutor(String str) {
        ConcurrencyHelpers$$ExternalSyntheticLambda1 concurrencyHelpers$$ExternalSyntheticLambda1 = new ConcurrencyHelpers$$ExternalSyntheticLambda1();
        concurrencyHelpers$$ExternalSyntheticLambda1.f$0 = str;
        VarHandle.storeStoreFence();
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), concurrencyHelpers$$ExternalSyntheticLambda1);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }
}
