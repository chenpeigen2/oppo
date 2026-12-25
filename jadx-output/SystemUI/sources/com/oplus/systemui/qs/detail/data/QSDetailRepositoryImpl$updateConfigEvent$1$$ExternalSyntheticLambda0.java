package com.oplus.systemui.qs.detail.data;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class QSDetailRepositoryImpl$updateConfigEvent$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ QSDetailRepositoryImpl f$0;
    public /* synthetic */ QSDetailRepositoryImpl$updateConfigEvent$1$configurationListener$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        QSDetailRepositoryImpl qSDetailRepositoryImpl = this.f$0;
        qSDetailRepositoryImpl.configurationController.removeCallback(this.f$1);
        return Unit.INSTANCE;
    }
}
