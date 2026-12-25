package com.oplus.systemui.statusbar.pipeline.mobile.domain.interactor;

import com.android.systemui.statusbar.pipeline.mobile.domain.interactor.OplusMobileIconsInteractorEx;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusMobileIconsInteractorExImpl extends OplusMobileIconsInteractorEx {
    private final StateFlow isStackableMode;
    private final CoroutineScope scope;

    public OplusMobileIconsInteractorExImpl(OplusMobileIconsInteractor oplusMobileIconsInteractor, CoroutineScope coroutineScope) {
        this.scope = coroutineScope;
        StateFlow signalIconDisplayMode = oplusMobileIconsInteractor.getSignalIconDisplayMode();
        OplusMobileIconsInteractorExImpl$special$$inlined$map$1 oplusMobileIconsInteractorExImpl$special$$inlined$map$1 = new OplusMobileIconsInteractorExImpl$special$$inlined$map$1();
        oplusMobileIconsInteractorExImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = signalIconDisplayMode;
        VarHandle.storeStoreFence();
        this.isStackableMode = FlowKt.stateIn(oplusMobileIconsInteractorExImpl$special$$inlined$map$1, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), Boolean.TRUE);
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.OplusMobileIconsInteractorEx
    public StateFlow isStackableMode() {
        return this.isStackableMode;
    }
}
