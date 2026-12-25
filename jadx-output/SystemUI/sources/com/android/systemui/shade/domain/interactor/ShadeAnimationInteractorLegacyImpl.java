package com.android.systemui.shade.domain.interactor;

import com.android.systemui.shade.ShadeWindowLogger;
import com.android.systemui.shade.data.repository.ShadeAnimationRepository;
import com.android.systemui.shade.data.repository.ShadeRepository;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ShadeAnimationInteractorLegacyImpl extends ShadeAnimationInteractor {
    private final StateFlow isAnyCloseAnimationRunning;
    private final Flow isAnyFlingAnimationRunning;

    public ShadeAnimationInteractorLegacyImpl(ShadeAnimationRepository shadeAnimationRepository, ShadeRepository shadeRepository, ShadeWindowLogger shadeWindowLogger) {
        super(shadeAnimationRepository, shadeWindowLogger);
        this.isAnyCloseAnimationRunning = shadeRepository.getLegacyIsClosing();
        SharedFlow currentFling = shadeRepository.getCurrentFling();
        ShadeAnimationInteractorLegacyImpl$special$$inlined$map$1 shadeAnimationInteractorLegacyImpl$special$$inlined$map$1 = new ShadeAnimationInteractorLegacyImpl$special$$inlined$map$1();
        shadeAnimationInteractorLegacyImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = currentFling;
        VarHandle.storeStoreFence();
        this.isAnyFlingAnimationRunning = shadeAnimationInteractorLegacyImpl$special$$inlined$map$1;
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeAnimationInteractor
    public StateFlow isAnyCloseAnimationRunning() {
        return this.isAnyCloseAnimationRunning;
    }

    @Override // com.android.systemui.shade.domain.interactor.ShadeAnimationInteractor
    public Flow isAnyFlingAnimationRunning() {
        return this.isAnyFlingAnimationRunning;
    }
}
