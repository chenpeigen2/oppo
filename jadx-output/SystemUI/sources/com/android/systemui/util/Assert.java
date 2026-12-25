package com.android.systemui.util;

import android.os.Looper;
import io.grpc.Status$$ExternalSyntheticBUOutline0;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class Assert {
    public static final Looper sMainLooper = Looper.getMainLooper();
    public static Thread sTestThread = null;

    public static void isMainThread() {
        Looper looper = sMainLooper;
        if (looper.isCurrentThread()) {
            return;
        }
        Thread thread = sTestThread;
        if (thread == null || thread != Thread.currentThread()) {
            Status$$ExternalSyntheticBUOutline0.m("should be called from the main thread. sMainLooper.threadName=", looper.getThread().getName(), " Thread.currentThread()=", Thread.currentThread().getName());
        }
    }

    public static void isNotMainThread() {
        if (sMainLooper.isCurrentThread()) {
            Thread thread = sTestThread;
            if (thread == null || thread == Thread.currentThread()) {
                Path$$ExternalSyntheticBUOutline0.m$1("should not be called from the main thread.");
            }
        }
    }

    public static void runWithCurrentThreadAsMainThread(Runnable runnable) {
        if (sMainLooper.isCurrentThread()) {
            runnable.run();
            return;
        }
        Thread threadCurrentThread = Thread.currentThread();
        Thread thread = sTestThread;
        if (thread == threadCurrentThread) {
            runnable.run();
            return;
        }
        if (thread == null) {
            sTestThread = threadCurrentThread;
            runnable.run();
            sTestThread = null;
        } else {
            throw new AssertionError("Can't run with current thread (" + threadCurrentThread + ") as main thread; test thread is already set to " + thread);
        }
    }

    public static void setTestThread(Thread thread) {
        sTestThread = thread;
    }

    public static void setTestableLooper(Looper looper) {
        setTestThread(looper == null ? null : looper.getThread());
    }
}
