package com.android.systemui.unfold.system;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.concurrent.Executor;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.android.HandlerDispatcherKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class SystemUnfoldSharedModule {
    public static final Companion Companion = new Companion();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final Looper provideBgLooper() {
            HandlerThread handlerThread = new HandlerThread("UnfoldBg", -2);
            handlerThread.start();
            return handlerThread.getLooper();
        }

        public final CoroutineDispatcher unfoldBgDispatcher(Handler handler) {
            return HandlerDispatcherKt.from(handler, "@UnfoldBg Dispatcher");
        }

        public final Handler unfoldBgProgressHandler(Looper looper) {
            return new Handler(looper);
        }

        public final CoroutineScope unfoldTrackingContext(Executor executor, CoroutineScope coroutineScope) {
            return CoroutineScopeKt.plus(coroutineScope, ExecutorsKt.from(executor));
        }
    }
}
