package com.oplus.systemui.statusbar.notification;

import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class OplusCloseAllController$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ OplusCloseAllController f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        OplusCloseAllController oplusCloseAllController = this.f$0;
        OplusCloseAllController$materialColorChangeCallback$2$1 oplusCloseAllController$materialColorChangeCallback$2$1 = new OplusCloseAllController$materialColorChangeCallback$2$1();
        oplusCloseAllController$materialColorChangeCallback$2$1.this$0 = oplusCloseAllController;
        VarHandle.storeStoreFence();
        return oplusCloseAllController$materialColorChangeCallback$2$1;
    }
}
