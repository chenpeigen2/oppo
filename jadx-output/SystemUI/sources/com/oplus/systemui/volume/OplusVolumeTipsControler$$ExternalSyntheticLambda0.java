package com.oplus.systemui.volume;

import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class OplusVolumeTipsControler$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ OplusVolumeTipsControler f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        OplusVolumeTipsControler oplusVolumeTipsControler = this.f$0;
        OplusVolumeTipsControler$hideRunnable$2$1 oplusVolumeTipsControler$hideRunnable$2$1 = new OplusVolumeTipsControler$hideRunnable$2$1();
        oplusVolumeTipsControler$hideRunnable$2$1.this$0 = oplusVolumeTipsControler;
        VarHandle.storeStoreFence();
        return oplusVolumeTipsControler$hideRunnable$2$1;
    }
}
