package androidx.media3.datasource;

import com.google.common.base.Supplier;
import com.google.common.util.concurrent.ListeningExecutorService;
import com.google.common.util.concurrent.MoreExecutors;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class DataSourceBitmapLoader$$ExternalSyntheticLambda0 implements Supplier {
    @Override // com.google.common.base.Supplier
    public final Object get() {
        Supplier supplier = DataSourceBitmapLoader.DEFAULT_EXECUTOR_SERVICE;
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        return executorServiceNewSingleThreadExecutor instanceof ListeningExecutorService ? (ListeningExecutorService) executorServiceNewSingleThreadExecutor : executorServiceNewSingleThreadExecutor instanceof ScheduledExecutorService ? new MoreExecutors.ScheduledListeningDecorator((ScheduledExecutorService) executorServiceNewSingleThreadExecutor) : new MoreExecutors.ListeningDecorator(executorServiceNewSingleThreadExecutor);
    }
}
