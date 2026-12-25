package com.android.systemui.statusbar.pipeline.mobile.domain.interactor;

import com.android.systemui.statusbar.pipeline.mobile.data.repository.CarrierConfigRepository;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class CarrierConfigInteractor {
    private final StateFlow defaultDataSubscriptionCarrierConfig;

    public CarrierConfigInteractor(CarrierConfigRepository carrierConfigRepository, MobileIconsInteractor mobileIconsInteractor, CoroutineScope coroutineScope) {
        Flow defaultDataSubId = mobileIconsInteractor.getDefaultDataSubId();
        CarrierConfigInteractor$special$$inlined$map$1 carrierConfigInteractor$special$$inlined$map$1 = new CarrierConfigInteractor$special$$inlined$map$1();
        carrierConfigInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = defaultDataSubId;
        carrierConfigInteractor$special$$inlined$map$1.$repo$inlined = carrierConfigRepository;
        VarHandle.storeStoreFence();
        this.defaultDataSubscriptionCarrierConfig = FlowKt.stateIn(carrierConfigInteractor$special$$inlined$map$1, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), null);
    }

    public final StateFlow getDefaultDataSubscriptionCarrierConfig() {
        return this.defaultDataSubscriptionCarrierConfig;
    }
}
