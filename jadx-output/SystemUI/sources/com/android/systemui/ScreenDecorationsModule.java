package com.android.systemui;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import com.android.systemui.decor.FaceScanningProviderFactory;
import com.android.systemui.decor.FaceScanningProviderFactoryImpl;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.android.systemui.util.concurrency.ThreadFactory;
import com.android.systemui.util.concurrency.ThreadFactoryImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface ScreenDecorationsModule {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final FaceScanningProviderFactory faceScanningProviderFactory(FaceScanningProviderFactoryImpl.Creator creator, Context context) {
            return creator.create(context);
        }

        public final DelayableExecutor screenDecorationsDelayableExecutor(Handler handler, ThreadFactory threadFactory) {
            ((ThreadFactoryImpl) threadFactory).getClass();
            return new ExecutorImpl(handler.getLooper());
        }

        public final Handler screenDecorationsHandler(ThreadFactory threadFactory) {
            ((ThreadFactoryImpl) threadFactory).getClass();
            HandlerThread handlerThread = new HandlerThread("ScreenDecorations");
            handlerThread.start();
            return new Handler(handlerThread.getLooper());
        }
    }
}
