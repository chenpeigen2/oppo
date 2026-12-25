package com.oplus.systemui.media.seedling.utils;

import android.os.Handler;
import android.os.Looper;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class HandlerExtKt {
    public static final void removeTaskIfExist(Handler handler, Runnable runnable) {
        if (handler.hasCallbacks(runnable)) {
            handler.removeCallbacks(runnable);
        }
    }

    public static final void runTask(Handler handler, Runnable runnable) {
        if (Intrinsics.areEqual(Looper.myLooper(), handler.getLooper())) {
            removeTaskIfExist(handler, runnable);
            runnable.run();
        } else {
            if (handler.hasCallbacks(runnable)) {
                return;
            }
            handler.post(runnable);
        }
    }

    public static final void runTaskDelayed(Handler handler, Runnable runnable, long j) {
        if (j <= 0) {
            runTask(handler, runnable);
        } else {
            removeTaskIfExist(handler, runnable);
            handler.postDelayed(runnable, j);
        }
    }

    public static final void runTaskImmediately(Handler handler, Runnable runnable) {
        if (Intrinsics.areEqual(Looper.myLooper(), handler.getLooper())) {
            removeTaskIfExist(handler, runnable);
            runnable.run();
        } else {
            if (handler.hasCallbacks(runnable)) {
                removeTaskIfExist(handler, runnable);
            }
            handler.post(runnable);
        }
    }
}
