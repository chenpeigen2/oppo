package com.oplus.systemui.subdisplay.aod.fullscreen;

import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class AodSubFullscreenPolicy$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AodSubFullscreenPolicy f$0;

    public /* synthetic */ AodSubFullscreenPolicy$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        AodSubFullscreenPolicy aodSubFullscreenPolicy = this.f$0;
        switch (i) {
            case 0:
                return AodSubFullscreenPolicy.$r8$lambda$nfbNS5N5pd3WTbeO9aOluxQYg80(aodSubFullscreenPolicy);
            case 1:
                AodSubFullscreenPolicy$timeUpdateReceiver$2$1 aodSubFullscreenPolicy$timeUpdateReceiver$2$1 = new AodSubFullscreenPolicy$timeUpdateReceiver$2$1();
                aodSubFullscreenPolicy$timeUpdateReceiver$2$1.this$0 = aodSubFullscreenPolicy;
                VarHandle.storeStoreFence();
                return aodSubFullscreenPolicy$timeUpdateReceiver$2$1;
            default:
                return AodSubFullscreenPolicy.$r8$lambda$ayFmuB3NXbt9lG6J24aCJGEwUNQ(aodSubFullscreenPolicy);
        }
    }
}
