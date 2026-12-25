package com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel;

import com.android.systemui.statusbar.pipeline.airplane.domain.interactor.AirplaneModeInteractor;
import com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class MobileIconViewModel$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ MobileIconViewModel f$0;
    public /* synthetic */ AirplaneModeInteractor f$1;
    public /* synthetic */ MobileIconInteractor f$2;
    public /* synthetic */ CoroutineScope f$3;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        MobileIconViewModel mobileIconViewModel = this.f$0;
        return new CarrierBasedSatelliteViewModelImpl(mobileIconViewModel.getSubscriptionId(), this.f$1, this.f$2, this.f$3);
    }
}
