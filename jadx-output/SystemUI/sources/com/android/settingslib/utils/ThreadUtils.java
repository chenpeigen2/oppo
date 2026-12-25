package com.android.settingslib.utils;

import android.os.Handler;
import android.os.Looper;
import com.google.common.util.concurrent.ListeningExecutorService;
import com.google.common.util.concurrent.MoreExecutors;
import com.oplus.dispatch.DispatchQueue;
import com.oplus.dispatch.OCDExecutorService;
import com.oplus.dispatch.QueueAttr;
import com.oplus.settingslib.utils.ThreadUtilsProxy;
import java.util.concurrent.ExecutorService;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class ThreadUtils {
    public static volatile MoreExecutors.ScheduledListeningDecorator sListeningService;
    public static volatile Thread sMainThread;
    public static volatile Handler sMainThreadHandler;
    public static volatile ExecutorService sThreadExecutor;

    public static synchronized ListeningExecutorService getBackgroundExecutor() {
        try {
            if (sListeningService == null && sThreadExecutor == null) {
                sListeningService = new MoreExecutors.ScheduledListeningDecorator(new OCDExecutorService("SettingsLibUtilsExecutorService", QueueAttr.QUEUE_CONCURRENT_BG, (DispatchQueue) null));
            }
        } catch (Throwable th) {
            throw th;
        }
        return sListeningService;
    }

    private static synchronized ExecutorService getThreadExecutor() {
        try {
            ThreadUtilsProxy.getProxy();
            if (sThreadExecutor == null) {
                sThreadExecutor = new OCDExecutorService("SettingsLibUtilsBgService", QueueAttr.QUEUE_CONCURRENT_BG, (DispatchQueue) null);
            }
        } catch (Throwable th) {
            throw th;
        }
        return sThreadExecutor;
    }

    public static Handler getUiThreadHandler() {
        if (sMainThreadHandler == null) {
            sMainThreadHandler = new Handler(Looper.getMainLooper());
        }
        return sMainThreadHandler;
    }

    public static boolean isMainThread() {
        if (sMainThread == null) {
            sMainThread = Looper.getMainLooper().getThread();
        }
        return Thread.currentThread() == sMainThread;
    }

    public static void postOnBackgroundThread(Runnable runnable) {
        ((MoreExecutors.ListeningDecorator) getBackgroundExecutor()).submit(runnable);
    }

    public static void postOnMainThread(Runnable runnable) {
        getUiThreadHandler().post(runnable);
    }
}
