package com.android.systemui.lowlight.domain.interactor;

import com.android.systemui.lowlight.data.repository.LowLightRepository;
import com.android.systemui.lowlight.shared.model.LowLightActionEntry;
import com.android.systemui.lowlight.shared.model.LowLightDisplayBehavior;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class LowLightInteractor {
    private final CoroutineDispatcher bgDispatcher;
    private final LowLightSettingsInteractor lowLightSettingsInteractor;
    private final LowLightRepository repository;

    public LowLightInteractor(LowLightRepository lowLightRepository, LowLightSettingsInteractor lowLightSettingsInteractor, CoroutineDispatcher coroutineDispatcher) {
        this.repository = lowLightRepository;
        this.lowLightSettingsInteractor = lowLightSettingsInteractor;
        this.bgDispatcher = coroutineDispatcher;
    }

    public final Flow getActiveLowLightActionEntry() {
        Flow lowLightDisplayBehavior = this.lowLightSettingsInteractor.getLowLightDisplayBehavior();
        LowLightInteractor$getActiveLowLightActionEntry$$inlined$map$1 lowLightInteractor$getActiveLowLightActionEntry$$inlined$map$1 = new LowLightInteractor$getActiveLowLightActionEntry$$inlined$map$1();
        lowLightInteractor$getActiveLowLightActionEntry$$inlined$map$1.$this_unsafeTransform$inlined = lowLightDisplayBehavior;
        lowLightInteractor$getActiveLowLightActionEntry$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        return FlowKt.flowOn(lowLightInteractor$getActiveLowLightActionEntry$$inlined$map$1, this.bgDispatcher);
    }

    public final LowLightActionEntry getLowLightActionEntry(LowLightDisplayBehavior lowLightDisplayBehavior) {
        return this.repository.getEntry(lowLightDisplayBehavior);
    }
}
