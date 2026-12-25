package com.oplus.pantaconnect.sdk.extensions;

import com.oplus.pantaconnect.sdk.extensions.internal.RealDataBusSubscriber;
import java.util.concurrent.CompletableFuture;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface DataBusSubscriber {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final DataBusSubscriber build(Topic topic) {
            return new RealDataBusSubscriber(topic, null, 2, 0 == true ? 1 : 0);
        }
    }

    static DataBusSubscriber build(Topic topic) {
        return Companion.build(topic);
    }

    Topic getTopic();

    CompletableFuture<Boolean> release();

    CompletableFuture<DataBusSubscriber> subscribe(MessageCallback messageCallback);

    CompletableFuture<DataBusSubscriber> subscribe(MessageExtensionCallback messageExtensionCallback);
}
