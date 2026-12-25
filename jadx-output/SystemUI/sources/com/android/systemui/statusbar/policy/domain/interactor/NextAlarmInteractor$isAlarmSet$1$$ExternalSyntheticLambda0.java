package com.android.systemui.statusbar.policy.domain.interactor;

import com.android.systemui.statusbar.policy.NextAlarmControllerImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class NextAlarmInteractor$isAlarmSet$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ NextAlarmInteractor f$0;
    public /* synthetic */ NextAlarmInteractor$isAlarmSet$1$callback$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        NextAlarmInteractor nextAlarmInteractor = this.f$0;
        ((NextAlarmControllerImpl) nextAlarmInteractor.nextAlarmController).removeCallback(this.f$1);
        return Unit.INSTANCE;
    }
}
