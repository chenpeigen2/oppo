package com.oplus.pantaconnect.sdk.extensions.internal.networkmgr;

import com.oplus.pantaconnect.sdk.extensions.networkmgr.Options;
import java.util.function.Supplier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class RealTimeSync$$ExternalSyntheticLambda0 implements Supplier {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ RealTimeSync f$0;
    public /* synthetic */ Options f$1;

    public /* synthetic */ RealTimeSync$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.$r8$classId) {
            case 0:
                return RealTimeSync.start$lambda$0(this.f$0, this.f$1);
            default:
                return RealTimeSync.stop$lambda$1(this.f$0, this.f$1);
        }
    }
}
