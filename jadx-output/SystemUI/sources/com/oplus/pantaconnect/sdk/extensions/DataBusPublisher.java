package com.oplus.pantaconnect.sdk.extensions;

import com.oplus.pantaconnect.sdk.extensions.internal.RealDataBusPublisher;
import java.util.concurrent.CompletableFuture;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface DataBusPublisher {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final DataBusPublisher build(Topic topic) {
            return new RealDataBusPublisher(topic, null, 2, 0 == true ? 1 : 0);
        }
    }

    static DataBusPublisher build(Topic topic) {
        return Companion.build(topic);
    }

    CompletableFuture<DataBusPublisher> create();

    CompletableFuture<DataBusPublisher> create(PublishEventCallback publishEventCallback);

    Topic getTopic();

    CompletableFuture<Boolean> publish(String str);

    CompletableFuture<Boolean> release();
}
