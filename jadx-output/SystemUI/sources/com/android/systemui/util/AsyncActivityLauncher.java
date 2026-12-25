package com.android.systemui.util;

import android.app.IActivityTaskManager;
import android.app.IApplicationThread;
import android.app.ProfilerInfo;
import android.app.WaitResult;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.UserHandle;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class AsyncActivityLauncher {
    private final IActivityTaskManager activityTaskManager;
    private final Executor backgroundExecutor;
    private final Context context;
    private final Executor mainExecutor;
    private Function1 pendingCallback;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.AsyncActivityLauncher$startActivityAsUser$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ Bundle $activityOptions;
        public /* synthetic */ Intent $intent;
        public /* synthetic */ UserHandle $userHandle;
        public /* synthetic */ AsyncActivityLauncher this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.util.AsyncActivityLauncher$startActivityAsUser$1$1, reason: invalid class name and collision with other inner class name */
        public final class RunnableC06051 implements Runnable {
            public /* synthetic */ WaitResult $waitResult;
            public /* synthetic */ AsyncActivityLauncher this$0;

            @Override // java.lang.Runnable
            public final void run() {
                Function1 function1 = this.this$0.pendingCallback;
                if (function1 != null) {
                    WaitResult waitResult = this.$waitResult;
                    waitResult.getClass();
                    function1.invoke(waitResult);
                }
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            WaitResult waitResultStartActivityAndWait = this.this$0.activityTaskManager.startActivityAndWait((IApplicationThread) null, this.this$0.context.getPackageName(), this.this$0.context.getAttributionTag(), this.$intent, (String) null, (IBinder) null, (String) null, 0, 0, (ProfilerInfo) null, this.$activityOptions, this.$userHandle.getIdentifier());
            Executor executor = this.this$0.mainExecutor;
            AsyncActivityLauncher asyncActivityLauncher = this.this$0;
            RunnableC06051 runnableC06051 = new RunnableC06051();
            runnableC06051.this$0 = asyncActivityLauncher;
            runnableC06051.$waitResult = waitResultStartActivityAndWait;
            VarHandle.storeStoreFence();
            executor.execute(runnableC06051);
        }
    }

    public AsyncActivityLauncher(Context context, IActivityTaskManager iActivityTaskManager, Executor executor, Executor executor2) {
        this.context = context;
        this.activityTaskManager = iActivityTaskManager;
        this.backgroundExecutor = executor;
        this.mainExecutor = executor2;
    }

    public final void destroy() {
        this.pendingCallback = null;
    }

    public final boolean startActivityAsUser(Intent intent, UserHandle userHandle, Bundle bundle, Function1 function1) {
        if (this.pendingCallback != null) {
            return false;
        }
        this.pendingCallback = function1;
        intent.setFlags(intent.getFlags() | 268435456);
        Executor executor = this.backgroundExecutor;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$intent = intent;
        anonymousClass1.$activityOptions = bundle;
        anonymousClass1.$userHandle = userHandle;
        VarHandle.storeStoreFence();
        executor.execute(anonymousClass1);
        return true;
    }
}
