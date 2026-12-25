package com.android.systemui.display.data.repository;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class KioskModeRepositoryImpl$isInKioskMode$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ KioskModeRepositoryImpl f$0;
    public /* synthetic */ KioskModeRepositoryImpl$isInKioskMode$1$listener$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        KioskModeRepositoryImpl kioskModeRepositoryImpl = this.f$0;
        kioskModeRepositoryImpl.taskStackChangeListeners.unregisterTaskStackListener(this.f$1);
        return Unit.INSTANCE;
    }
}
