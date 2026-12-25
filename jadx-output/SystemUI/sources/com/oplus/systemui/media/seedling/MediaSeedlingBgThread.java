package com.oplus.systemui.media.seedling;

import android.os.HandlerThread;
import android.os.Looper;
import com.oplusos.systemui.common.concurrency.OplusThreadFactoryImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class MediaSeedlingBgThread {
    public static final MediaSeedlingBgThread INSTANCE = new MediaSeedlingBgThread();
    private static final String TAG = "MediaSeedlingBgThread";
    private static HandlerThread handlerThread = OplusThreadFactoryImpl.INSTANCE.buildNewThread(TAG, -16);

    public final Looper getThreadLooper() {
        return handlerThread.getLooper();
    }

    public final String getThreadName() {
        return TAG;
    }
}
