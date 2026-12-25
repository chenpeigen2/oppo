package com.android.systemui.statusbar.policy.domain.interactor;

import com.android.systemui.statusbar.policy.HotspotControllerImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class HotspotStatusInteractor$isEnabled$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ HotspotStatusInteractor f$0;
    public /* synthetic */ HotspotStatusInteractor$isEnabled$1$callback$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        HotspotStatusInteractor hotspotStatusInteractor = this.f$0;
        ((HotspotControllerImpl) hotspotStatusInteractor.controller).removeCallback(this.f$1);
        return Unit.INSTANCE;
    }
}
