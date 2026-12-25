package com.android.systemui.dump;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Trace;
import android.os.UserHandle;
import android.util.Log;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.util.concurrency.DelayableExecutor;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class LogBufferFreezer {
    private final DumpManager dumpManager;
    private final DelayableExecutor executor;
    public final long freezeDuration;
    private Runnable pendingToken;

    public LogBufferFreezer(DumpManager dumpManager, DelayableExecutor delayableExecutor, long j) {
        this.dumpManager = dumpManager;
        this.executor = delayableExecutor;
        this.freezeDuration = j;
    }

    public static final void access$onBugreportStarted(LogBufferFreezer logBufferFreezer) {
        Trace.instantForTrack(4096L, "bugreport", "BUGREPORT_STARTED broadcast received");
        Runnable runnable = logBufferFreezer.pendingToken;
        if (runnable != null) {
            runnable.run();
        }
        Log.i("LogBufferFreezer", "Freezing log buffers");
        ((DumpManagerImpl) logBufferFreezer.dumpManager).freezeBuffers();
        DelayableExecutor delayableExecutor = logBufferFreezer.executor;
        LogBufferFreezer$onBugreportStarted$1 logBufferFreezer$onBugreportStarted$1 = new LogBufferFreezer$onBugreportStarted$1();
        logBufferFreezer$onBugreportStarted$1.this$0 = logBufferFreezer;
        VarHandle.storeStoreFence();
        logBufferFreezer.pendingToken = delayableExecutor.executeDelayed(logBufferFreezer$onBugreportStarted$1, logBufferFreezer.freezeDuration);
    }

    public final void attach(BroadcastDispatcher broadcastDispatcher) {
        BroadcastDispatcher.registerReceiver$default(broadcastDispatcher, new BroadcastReceiver() { // from class: com.android.systemui.dump.LogBufferFreezer.attach.1
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                LogBufferFreezer.access$onBugreportStarted(LogBufferFreezer.this);
            }
        }, new IntentFilter("com.android.internal.intent.action.BUGREPORT_STARTED"), this.executor, UserHandle.ALL, 0, 48);
    }

    public LogBufferFreezer(DumpManager dumpManager, DelayableExecutor delayableExecutor) {
        this(dumpManager, delayableExecutor, 300000L);
    }
}
