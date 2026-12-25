package com.oplus.systemui.statusbar.pipeline.shared.domain.interactor;

import com.android.systemui.statusbar.phone.StatusBarLocation;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class StatClockSeedlingInteractor$createSeedlingStateFlow$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ StatClockSeedlingInteractor f$0;
    public /* synthetic */ StatClockSeedlingInteractor$createSeedlingStateFlow$1$receiver$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        StatClockSeedlingInteractor statClockSeedlingInteractor = this.f$0;
        statClockSeedlingInteractor.hiddenIconDispatcher.removeHiddenReceiver(StatusBarLocation.HOME, this.f$1);
        return Unit.INSTANCE;
    }
}
