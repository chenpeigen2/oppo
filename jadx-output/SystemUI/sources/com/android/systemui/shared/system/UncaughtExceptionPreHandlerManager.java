package com.android.systemui.shared.system;

import android.util.Log;
import java.lang.Thread;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class UncaughtExceptionPreHandlerManager {
    private final GlobalUncaughtExceptionHandler globalUncaughtExceptionPreHandler;
    private final List<Thread.UncaughtExceptionHandler> handlers = new CopyOnWriteArrayList();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class GlobalUncaughtExceptionHandler implements Thread.UncaughtExceptionHandler {
        public /* synthetic */ UncaughtExceptionPreHandlerManager this$0;

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public void uncaughtException(Thread thread, Throwable th) {
            this.this$0.handleUncaughtException(thread, th);
        }
    }

    public UncaughtExceptionPreHandlerManager() {
        GlobalUncaughtExceptionHandler globalUncaughtExceptionHandler = new GlobalUncaughtExceptionHandler();
        globalUncaughtExceptionHandler.this$0 = this;
        VarHandle.storeStoreFence();
        this.globalUncaughtExceptionPreHandler = globalUncaughtExceptionHandler;
    }

    public final void handleUncaughtException(Thread thread, Throwable th) {
        Iterator<Thread.UncaughtExceptionHandler> it = this.handlers.iterator();
        while (it.hasNext()) {
            try {
                it.next().uncaughtException(thread, th);
            } catch (Exception e) {
                Log.wtf("Uncaught exception pre-handler error", e);
            }
        }
    }

    public final void registerHandler(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        Thread.UncaughtExceptionHandler uncaughtExceptionPreHandler = Thread.getUncaughtExceptionPreHandler();
        if (!Intrinsics.areEqual(uncaughtExceptionPreHandler, this.globalUncaughtExceptionPreHandler)) {
            if (uncaughtExceptionPreHandler instanceof GlobalUncaughtExceptionHandler) {
                Path$$ExternalSyntheticBUOutline0.m$1("Two UncaughtExceptionPreHandlerManagers created");
                return;
            }
            if (uncaughtExceptionPreHandler != null && !this.handlers.contains(uncaughtExceptionPreHandler)) {
                this.handlers.add(uncaughtExceptionPreHandler);
            }
            Thread.setUncaughtExceptionPreHandler(this.globalUncaughtExceptionPreHandler);
        }
        if (this.handlers.contains(uncaughtExceptionHandler)) {
            return;
        }
        this.handlers.add(uncaughtExceptionHandler);
    }
}
