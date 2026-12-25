package com.oplus.pantaconnect.sdk.extensions.internal;

import com.oplus.pantaconnect.sdk.extensions.PublishEventCallback;
import java.util.function.Supplier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class RealDataBusPublisher$$ExternalSyntheticLambda0 implements Supplier {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ RealDataBusPublisher f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ RealDataBusPublisher$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.$r8$classId) {
            case 0:
                return RealDataBusPublisher.create$lambda$1(this.f$0, (PublishEventCallback) this.f$1);
            default:
                return RealDataBusPublisher.publish$lambda$5(this.f$0, (String) this.f$1);
        }
    }
}
