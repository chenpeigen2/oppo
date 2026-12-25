package com.oplusos.systemui.common.util;

import android.os.HandlerThread;
import android.os.Looper;
import com.oplusos.systemui.common.concurrency.OplusThreadFactoryImpl;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class TileHandlerThread {
    public static final Companion Companion = new Companion();
    private static final Lazy sInstance$delegate = LazyKt__LazyJVMKt.lazy(new TileHandlerThread$$ExternalSyntheticLambda0());
    private final HandlerThread mSysUiTileBgThread;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        private final TileHandlerThread getSInstance() {
            return (TileHandlerThread) TileHandlerThread.sInstance$delegate.getValue();
        }

        public final TileHandlerThread getInstance() {
            return getSInstance();
        }
    }

    public TileHandlerThread() {
        HandlerThread handlerThreadBuildNewThread = OplusThreadFactoryImpl.INSTANCE.buildNewThread("SysUiTileBg", 0);
        this.mSysUiTileBgThread = handlerThreadBuildNewThread;
        if (handlerThreadBuildNewThread != null) {
            handlerThreadBuildNewThread.getThreadHandler().post(TileHandlerThread$1$1.INSTANCE);
        }
    }

    public static final TileHandlerThread getInstance() {
        return Companion.getInstance();
    }

    public final Looper getLooper() {
        return this.mSysUiTileBgThread.getLooper();
    }
}
