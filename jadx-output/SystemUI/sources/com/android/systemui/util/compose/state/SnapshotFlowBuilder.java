package com.android.systemui.util.compose.state;

import androidx.compose.ui.platform.AndroidUiDispatcher;
import java.lang.invoke.VarHandle;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface SnapshotFlowBuilder {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final SnapshotFlowBuilder Main = new SnapshotFlowBuilderImpl(AndroidUiDispatcher.Companion.getMain(), null);

        public final SnapshotFlowBuilder createOnNewBackgroundThread() {
            ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
            executorServiceNewSingleThreadExecutor.getClass();
            ExecutorCoroutineDispatcher executorCoroutineDispatcherFrom = ExecutorsKt.from(executorServiceNewSingleThreadExecutor);
            SnapshotFlowBuilder$Companion$$ExternalSyntheticLambda0 snapshotFlowBuilder$Companion$$ExternalSyntheticLambda0 = new SnapshotFlowBuilder$Companion$$ExternalSyntheticLambda0();
            snapshotFlowBuilder$Companion$$ExternalSyntheticLambda0.f$0 = executorServiceNewSingleThreadExecutor;
            VarHandle.storeStoreFence();
            return new SnapshotFlowBuilderImpl(executorCoroutineDispatcherFrom, snapshotFlowBuilder$Companion$$ExternalSyntheticLambda0);
        }

        public final SnapshotFlowBuilder getMain() {
            return Main;
        }
    }

    <R> Flow snapshotFlow(Function0 function0);
}
