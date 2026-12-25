package com.oplus.pantaconnect.sdk.extensions.internal;

import java.util.function.Supplier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class RealDataBusPublisher$$ExternalSyntheticLambda1 implements Supplier {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ RealDataBusPublisher f$0;

    public /* synthetic */ RealDataBusPublisher$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        int i = this.$r8$classId;
        RealDataBusPublisher realDataBusPublisher = this.f$0;
        switch (i) {
            case 0:
                return RealDataBusPublisher.release$lambda$7(realDataBusPublisher);
            default:
                return RealDataBusPublisher.create$lambda$3(realDataBusPublisher);
        }
    }
}
