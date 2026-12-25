package com.oplus.systemui.statusbar.seeding.livealert;

import com.oplus.systemui.statusbar.seeding.livealert.LiteUmsLoader.NetworkMonitor;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class LiteUmsLoader$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LiteUmsLoader f$0;

    public /* synthetic */ LiteUmsLoader$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        LiteUmsLoader liteUmsLoader = this.f$0;
        switch (i) {
            case 0:
                return liteUmsLoader.new NetworkMonitor();
            default:
                LiteUmsLoader$userListener$2$1 liteUmsLoader$userListener$2$1 = new LiteUmsLoader$userListener$2$1();
                liteUmsLoader$userListener$2$1.this$0 = liteUmsLoader;
                VarHandle.storeStoreFence();
                return liteUmsLoader$userListener$2$1;
        }
    }
}
