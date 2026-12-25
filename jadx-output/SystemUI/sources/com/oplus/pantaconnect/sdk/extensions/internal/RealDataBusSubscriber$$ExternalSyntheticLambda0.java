package com.oplus.pantaconnect.sdk.extensions.internal;

import com.oplus.pantaconnect.sdk.extensions.MessageCallback;
import com.oplus.pantaconnect.sdk.extensions.MessageExtensionCallback;
import java.util.function.Supplier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class RealDataBusSubscriber$$ExternalSyntheticLambda0 implements Supplier {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ RealDataBusSubscriber f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ RealDataBusSubscriber$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.$r8$classId) {
            case 0:
                return RealDataBusSubscriber.subscribe$lambda$1(this.f$0, (MessageCallback) this.f$1);
            default:
                return RealDataBusSubscriber.subscribe$lambda$3(this.f$0, (MessageExtensionCallback) this.f$1);
        }
    }
}
