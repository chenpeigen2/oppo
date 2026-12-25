package com.android.settingslib.avatarpicker;

import android.os.Handler;
import android.os.Looper;
import com.google.common.util.concurrent.ListeningExecutorService;
import com.google.common.util.concurrent.MoreExecutors;
import com.oplus.dispatch.DispatchQueue;
import com.oplus.dispatch.OCDExecutorService;
import com.oplus.dispatch.QueueAttr;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class ThreadUtils {
    public static volatile MoreExecutors.ScheduledListeningDecorator sListeningService;
    public static volatile Handler sMainThreadHandler;

    public static synchronized ListeningExecutorService getBackgroundExecutor() {
        try {
            if (sListeningService == null) {
                sListeningService = new MoreExecutors.ScheduledListeningDecorator(new OCDExecutorService("SettingsLibAvatarPickerUtilsBgService", QueueAttr.QUEUE_CONCURRENT_BG, (DispatchQueue) null));
            }
        } catch (Throwable th) {
            throw th;
        }
        return sListeningService;
    }

    public static Handler getUiThreadHandler() {
        if (sMainThreadHandler == null) {
            sMainThreadHandler = new Handler(Looper.getMainLooper());
        }
        return sMainThreadHandler;
    }
}
