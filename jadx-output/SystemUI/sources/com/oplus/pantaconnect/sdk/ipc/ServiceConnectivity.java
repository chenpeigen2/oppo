package com.oplus.pantaconnect.sdk.ipc;

import carambola.carambola;
import carambola.cherry;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface ServiceConnectivity {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final Lazy instance$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.oplus.pantaconnect.sdk.ipc.ServiceConnectivity$Companion$instance$2
            @Override // kotlin.jvm.functions.Function0
            public final ServiceConnectivityImpl invoke() {
                return new ServiceConnectivityImpl();
            }
        });

        private Companion() {
        }

        private final ServiceConnectivityImpl getInstance() {
            return (ServiceConnectivityImpl) instance$delegate.getValue();
        }

        public final ServiceConnectivity create() {
            return getInstance();
        }
    }

    boolean bind();

    carambola getIpcCallback(String str, Function2 function2);

    cherry getIpcInterface();

    boolean isConnected();

    boolean unbind();
}
