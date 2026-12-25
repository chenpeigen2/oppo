package com.oplus.systemui.seedlingservice.utils;

import android.os.Handler;
import android.os.HandlerThread;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ThreadUtil {
    public static final ThreadUtil INSTANCE = new ThreadUtil();
    private static final String TAG = "ThreadUtil";
    private static final Handler workHandler;
    private static final HandlerThread workThread;

    static {
        HandlerThread handlerThreadBuildNewThread = buildNewThread(TAG, 0);
        workThread = handlerThreadBuildNewThread;
        workHandler = new Handler(handlerThreadBuildNewThread.getLooper());
    }

    private ThreadUtil() {
    }

    public static final HandlerThread buildNewThread(String str, int i) {
        ThreadUtil$$ExternalSyntheticLambda0 threadUtil$$ExternalSyntheticLambda0 = new ThreadUtil$$ExternalSyntheticLambda0();
        threadUtil$$ExternalSyntheticLambda0.f$0 = str;
        threadUtil$$ExternalSyntheticLambda0.f$1 = i;
        VarHandle.storeStoreFence();
        LogUtil.d(TAG, threadUtil$$ExternalSyntheticLambda0);
        HandlerThread handlerThread = new HandlerThread(str, i);
        handlerThread.start();
        return handlerThread;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String buildNewThread$lambda$0(String str, int i) {
        return KeyguardLogger$$ExternalSyntheticOutline0.m("buildNewThread ", str, " with priority=", i);
    }

    public final Handler getWorkHandler() {
        return workHandler;
    }

    public final HandlerThread getWorkThread() {
        return workThread;
    }
}
