package com.android.systemui.statusbar.domain.interactor;

import com.android.systemui.statusbar.data.repository.RemoteInputRepository;
import com.android.systemui.statusbar.data.repository.RemoteInputRepositoryImpl;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class RemoteInputInteractor {
    private final Flow isRemoteInputActive;
    private final RemoteInputRepository remoteInputRepository;
    private final Flow remoteInputRowBottomBound;

    public RemoteInputInteractor(RemoteInputRepository remoteInputRepository) {
        this.remoteInputRepository = remoteInputRepository;
        this.isRemoteInputActive = remoteInputRepository.isRemoteInputActive();
        Flow remoteInputRowBottomBound = remoteInputRepository.getRemoteInputRowBottomBound();
        RemoteInputInteractor$special$$inlined$mapNotNull$1 remoteInputInteractor$special$$inlined$mapNotNull$1 = new RemoteInputInteractor$special$$inlined$mapNotNull$1();
        remoteInputInteractor$special$$inlined$mapNotNull$1.$this_unsafeTransform$inlined = remoteInputRowBottomBound;
        VarHandle.storeStoreFence();
        this.remoteInputRowBottomBound = remoteInputInteractor$special$$inlined$mapNotNull$1;
    }

    public final void closeRemoteInputs() {
        ((RemoteInputRepositoryImpl) this.remoteInputRepository).closeRemoteInputs();
    }

    public final Flow getRemoteInputRowBottomBound() {
        return this.remoteInputRowBottomBound;
    }

    public final Flow isRemoteInputActive() {
        return this.isRemoteInputActive;
    }

    public final void setRemoteInputRowBottomBound(Float f) {
        this.remoteInputRepository.setRemoteInputRowBottomBound(f);
    }
}
