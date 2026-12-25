package com.oplusos.systemui.common.util;

import android.os.HandlerThread;
import android.os.Looper;
import com.oplusos.systemui.common.concurrency.OplusThreadFactoryImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class QsBgThread {
    public static final QsBgThread INSTANCE = new QsBgThread();
    private static final String QS = "SysUiQsBg";
    private static HandlerThread handlerThread;

    static {
        HandlerThread handlerThreadBuildNewThread = OplusThreadFactoryImpl.INSTANCE.buildNewThread(QS);
        handlerThread = handlerThreadBuildNewThread;
        if (handlerThreadBuildNewThread != null) {
            handlerThreadBuildNewThread.getThreadHandler().post(QsBgThread$1$1.INSTANCE);
        }
    }

    public final Looper getThreadLooper() {
        return handlerThread.getLooper();
    }
}
