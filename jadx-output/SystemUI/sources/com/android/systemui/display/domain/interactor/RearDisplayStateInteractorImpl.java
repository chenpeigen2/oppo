package com.android.systemui.display.domain.interactor;

import com.android.systemui.display.data.repository.DeviceStateRepository;
import com.android.systemui.display.data.repository.DisplayRepository;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class RearDisplayStateInteractorImpl implements RearDisplayStateInteractor {
    private final Flow state;

    public RearDisplayStateInteractorImpl(DisplayRepository displayRepository, DeviceStateRepository deviceStateRepository, CoroutineDispatcher coroutineDispatcher) {
        this.state = FlowKt.flowOn(FlowKt.distinctUntilChanged(FlowKt.flowCombineTransform(deviceStateRepository.getState(), displayRepository.getDisplays(), new RearDisplayStateInteractorImpl$state$1(4, null))), coroutineDispatcher);
    }

    @Override // com.android.systemui.display.domain.interactor.RearDisplayStateInteractor
    public Flow getState() {
        return this.state;
    }
}
