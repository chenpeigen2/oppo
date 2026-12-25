package com.android.systemui.statusbar.pipeline.mobile.domain.interactor;

import com.android.keyguard.CarrierTextManager;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class CarrierTextInteractorImpl implements CarrierTextInteractor {
    private final StateFlow carrierText;
    public final CarrierTextManager carrierTextManager;
    private final CarrierTextManager.Builder carrierTextManagerBuilder;
    private final CharSequence initialValue;
    private final CoroutineScope scope;

    public CarrierTextInteractorImpl(CarrierTextManager.Builder builder, CoroutineScope coroutineScope) {
        this.carrierTextManagerBuilder = builder;
        this.scope = coroutineScope;
        this.carrierTextManager = builder.setShowAirplaneMode(false).setShowMissingSim(false).setDebugLocationString("Interactor").build();
        this.carrierText = FlowKt.stateIn(FlowConflatedKt.conflatedCallbackFlow(new CarrierTextInteractorImpl$carrierText$1(this, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), getInitialValue());
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.CarrierTextInteractor
    public StateFlow getCarrierText() {
        return this.carrierText;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.CarrierTextInteractor
    public CharSequence getInitialValue() {
        return this.initialValue;
    }
}
