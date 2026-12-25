package com.android.systemui.statusbar.policy.domain.interactor;

import com.android.systemui.statusbar.policy.DataSaverControllerImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class DataSaverStatusInteractor$isEnabled$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ DataSaverStatusInteractor f$0;
    public /* synthetic */ DataSaverStatusInteractor$isEnabled$1$callback$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        DataSaverStatusInteractor dataSaverStatusInteractor = this.f$0;
        ((DataSaverControllerImpl) dataSaverStatusInteractor.controller).removeCallback(this.f$1);
        return Unit.INSTANCE;
    }
}
