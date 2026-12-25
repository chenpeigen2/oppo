package com.oplus.systemui.plugins.qs.dagger;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.oplus.systemui.plugins.qs.util.DelayableExecutor;
import com.oplus.systemui.plugins.qs.util.ExecutorImpl;
import com.oplus.systemui.plugins.qs.util.ExecutorImpl$$ExternalSyntheticLambda0;
import com.oplus.systemui.plugins.qs.util.QSThreadUtil;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.android.HandlerDispatcherKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class GlobalConcurrencyModule {
    public static final GlobalConcurrencyModule INSTANCE = new GlobalConcurrencyModule();

    public final CoroutineScope provideBgCoroutineScope(CoroutineDispatcher coroutineDispatcher) {
        return CoroutineScopeKt.CoroutineScope(coroutineDispatcher);
    }

    public final CoroutineDispatcher provideBgDispatcher() {
        return HandlerDispatcherKt.from(QSThreadUtil.getWorkHandler(), null);
    }

    public final CoroutineScope provideMainCoroutineScope() {
        return CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().getImmediate());
    }

    public final DelayableExecutor provideMainDelayableExecutor(Looper looper) {
        ExecutorImpl executorImpl = new ExecutorImpl();
        ExecutorImpl$$ExternalSyntheticLambda0 executorImpl$$ExternalSyntheticLambda0 = new ExecutorImpl$$ExternalSyntheticLambda0();
        executorImpl$$ExternalSyntheticLambda0.f$0 = executorImpl;
        VarHandle.storeStoreFence();
        executorImpl.mHandler = new Handler(looper, executorImpl$$ExternalSyntheticLambda0);
        VarHandle.storeStoreFence();
        return executorImpl;
    }

    public final Executor provideMainExecutor(Context context) {
        return context.getMainExecutor();
    }

    public final Handler provideMainHandler(Looper looper) {
        return new Handler(looper);
    }

    public final Looper provideMainLooper() {
        return Looper.getMainLooper();
    }
}
