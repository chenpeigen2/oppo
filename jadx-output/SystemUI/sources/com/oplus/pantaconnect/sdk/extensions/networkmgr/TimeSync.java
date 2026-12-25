package com.oplus.pantaconnect.sdk.extensions.networkmgr;

import com.oplus.pantaconnect.sdk.extensions.internal.networkmgr.RealTimeSync;
import java.util.concurrent.CompletableFuture;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface TimeSync {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public final TimeSync create() {
            return new RealTimeSync();
        }
    }

    static TimeSync create() {
        return Companion.create();
    }

    CompletableFuture<Offset> calibrate(Options options, boolean z);

    CompletableFuture<Options> start(Options options);

    CompletableFuture<Boolean> stop(Options options);
}
