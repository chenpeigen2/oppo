package com.google.android.setupcompat.internal;

import android.content.Context;
import android.os.Bundle;
import com.google.android.setupcompat.util.Logger;
import java.lang.invoke.VarHandle;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class SetupCompatServiceInvoker {
    public static final Logger LOG = new Logger("SetupCompatServiceInvoker");
    public static final long MAX_WAIT_TIME_FOR_CONNECTION_MS = 10000;
    public static SetupCompatServiceInvoker instance;
    public Context context;
    public ExecutorService loggingExecutor;
    public long waitTimeInMillisForServiceConnection;

    public static synchronized SetupCompatServiceInvoker get(Context context) {
        try {
            if (instance == null) {
                Context applicationContext = context.getApplicationContext();
                SetupCompatServiceInvoker setupCompatServiceInvoker = new SetupCompatServiceInvoker();
                setupCompatServiceInvoker.context = applicationContext;
                setupCompatServiceInvoker.loggingExecutor = (ExecutorService) ExecutorProvider.setupCompatServiceInvoker.get();
                setupCompatServiceInvoker.waitTimeInMillisForServiceConnection = MAX_WAIT_TIME_FOR_CONNECTION_MS;
                VarHandle.storeStoreFence();
                instance = setupCompatServiceInvoker;
            }
        } catch (Throwable th) {
            throw th;
        }
        return instance;
    }

    public static void setInstanceForTesting(SetupCompatServiceInvoker setupCompatServiceInvoker) {
        instance = setupCompatServiceInvoker;
    }

    public final void logMetricEvent(int i, Bundle bundle) {
        try {
            ExecutorService executorService = this.loggingExecutor;
            SetupCompatServiceInvoker$$ExternalSyntheticLambda0 setupCompatServiceInvoker$$ExternalSyntheticLambda0 = new SetupCompatServiceInvoker$$ExternalSyntheticLambda0();
            setupCompatServiceInvoker$$ExternalSyntheticLambda0.f$0 = this;
            setupCompatServiceInvoker$$ExternalSyntheticLambda0.f$1 = i;
            setupCompatServiceInvoker$$ExternalSyntheticLambda0.f$2 = bundle;
            VarHandle.storeStoreFence();
            executorService.execute(setupCompatServiceInvoker$$ExternalSyntheticLambda0);
        } catch (RejectedExecutionException e) {
            LOG.e(String.format("Metric of type %d dropped since queue is full.", Integer.valueOf(i)), e);
        }
    }
}
