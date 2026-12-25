package com.android.systemui.util.kotlin;

import android.os.Handler;
import com.android.systemui.coroutines.TracingKt;
import com.android.systemui.util.compose.state.SnapshotFlowBuilder;
import com.android.systemui.util.kotlin.dispatchers.IntrinsicLockDispatcherKt;
import java.util.concurrent.Executor;
import kotlin.Deprecated;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.android.HandlerDispatcherKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SysUICoroutinesModule {
    public final SnapshotFlowBuilder backgroundSnapshotFlowBuilder() {
        return SnapshotFlowBuilder.Companion.createOnNewBackgroundThread();
    }

    public final CoroutineScope bgApplicationScope(CoroutineScope coroutineScope, CoroutineContext coroutineContext) {
        return CoroutineScopeKt.plus(coroutineScope, coroutineContext);
    }

    public final CoroutineContext bgCoroutineContext(CoroutineDispatcher coroutineDispatcher) {
        return coroutineDispatcher;
    }

    @Deprecated
    public final CoroutineDispatcher bgDispatcher() {
        return IntrinsicLockDispatcherKt.newIntrinsicLockFixedThreadPoolContext(Runtime.getRuntime().availableProcessors(), "SystemUIBg");
    }

    public final CoroutineDispatcher bgIMSDispatcher(Executor executor) {
        return ExecutorsKt.from(executor);
    }

    public final CoroutineDispatcher bgNetworkDispatcher(Executor executor) {
        return ExecutorsKt.from(executor);
    }

    public final CoroutineDispatcher notifInflationCoroutineDispatcher(Executor executor) {
        return ExecutorsKt.from(executor);
    }

    public final CoroutineDispatcher settingsBgDispatcher(Handler handler) {
        return HandlerDispatcherKt.from(handler, "SettingsBg");
    }

    public final CoroutineScope settingsScope(CoroutineDispatcher coroutineDispatcher) {
        return CoroutineScopeKt.CoroutineScope(coroutineDispatcher.plus(TracingKt.newTracingContext("SettingsProxy")));
    }

    public final CoroutineContext uiBgCoroutineContext(CoroutineDispatcher coroutineDispatcher) {
        return coroutineDispatcher;
    }

    @Deprecated
    public final CoroutineDispatcher uiBgDispatcher(Executor executor) {
        return ExecutorsKt.from(executor);
    }
}
