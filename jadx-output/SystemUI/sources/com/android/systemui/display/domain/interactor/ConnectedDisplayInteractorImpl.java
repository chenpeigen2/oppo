package com.android.systemui.display.domain.interactor;

import android.companion.virtual.VirtualDeviceManager;
import android.view.Display;
import com.android.systemui.display.data.repository.DeviceStateRepository;
import com.android.systemui.display.data.repository.DisplayRepository;
import com.android.systemui.display.domain.interactor.ConnectedDisplayInteractor;
import com.android.systemui.keyguard.data.repository.KeyguardRepository;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ConnectedDisplayInteractorImpl implements ConnectedDisplayInteractor {
    private final Flow concurrentDisplaysInProgress;
    private final Flow connectedDisplayAddition;
    private final Flow connectedDisplayRemoval;
    private final StateFlow connectedDisplayState;
    private final Flow pendingDisplay;
    private final VirtualDeviceManager virtualDeviceManager;

    public ConnectedDisplayInteractorImpl(VirtualDeviceManager virtualDeviceManager, KeyguardRepository keyguardRepository, DisplayRepository displayRepository, DeviceStateRepository deviceStateRepository, CoroutineDispatcher coroutineDispatcher, CoroutineScope coroutineScope) {
        this.virtualDeviceManager = virtualDeviceManager;
        this.connectedDisplayState = FlowKt.stateIn(FlowKt.combine(displayRepository.getDisplays(), displayRepository.getDefaultDisplayType(), new ConnectedDisplayInteractorImpl$connectedDisplayState$1(this, null)), coroutineScope, SharingStarted.Companion.getEagerly(), ConnectedDisplayInteractor.State.DISCONNECTED);
        Flow displayAdditionEvent = displayRepository.getDisplayAdditionEvent();
        ConnectedDisplayInteractorImpl$special$$inlined$filter$1 connectedDisplayInteractorImpl$special$$inlined$filter$1 = new ConnectedDisplayInteractorImpl$special$$inlined$filter$1();
        connectedDisplayInteractorImpl$special$$inlined$filter$1.$this_unsafeTransform$inlined = displayAdditionEvent;
        connectedDisplayInteractorImpl$special$$inlined$filter$1.this$0 = this;
        VarHandle.storeStoreFence();
        Flow flowFlowOn = FlowKt.flowOn(connectedDisplayInteractorImpl$special$$inlined$filter$1, coroutineDispatcher);
        ConnectedDisplayInteractorImpl$special$$inlined$map$1 connectedDisplayInteractorImpl$special$$inlined$map$1 = new ConnectedDisplayInteractorImpl$special$$inlined$map$1(0);
        connectedDisplayInteractorImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = flowFlowOn;
        VarHandle.storeStoreFence();
        this.connectedDisplayAddition = connectedDisplayInteractorImpl$special$$inlined$map$1;
        this.connectedDisplayRemoval = displayRepository.getDisplayRemovalEvent();
        this.pendingDisplay = FlowKt.flowCombine(displayRepository.getPendingDisplay(), keyguardRepository.isKeyguardShowing(), new ConnectedDisplayInteractorImpl$pendingDisplay$1(this, null));
        StateFlow state = deviceStateRepository.getState();
        ConnectedDisplayInteractorImpl$special$$inlined$map$1 connectedDisplayInteractorImpl$special$$inlined$map$12 = new ConnectedDisplayInteractorImpl$special$$inlined$map$1(1);
        connectedDisplayInteractorImpl$special$$inlined$map$12.$this_unsafeTransform$inlined = state;
        VarHandle.storeStoreFence();
        this.concurrentDisplaysInProgress = FlowKt.flowOn(FlowKt.distinctUntilChanged(connectedDisplayInteractorImpl$special$$inlined$map$12), coroutineDispatcher);
    }

    public static final boolean access$isVirtualDeviceOwnedMirrorDisplay(ConnectedDisplayInteractorImpl connectedDisplayInteractorImpl, Display display) {
        VirtualDeviceManager virtualDeviceManager = connectedDisplayInteractorImpl.virtualDeviceManager;
        return virtualDeviceManager != null && virtualDeviceManager.isVirtualDeviceOwnedMirrorDisplay(display.getDisplayId());
    }

    @Override // com.android.systemui.display.domain.interactor.ConnectedDisplayInteractor
    public Flow getConcurrentDisplaysInProgress() {
        return this.concurrentDisplaysInProgress;
    }

    @Override // com.android.systemui.display.domain.interactor.ConnectedDisplayInteractor
    public Flow getConnectedDisplayAddition() {
        return this.connectedDisplayAddition;
    }

    @Override // com.android.systemui.display.domain.interactor.ConnectedDisplayInteractor
    public Flow getConnectedDisplayRemoval() {
        return this.connectedDisplayRemoval;
    }

    @Override // com.android.systemui.display.domain.interactor.ConnectedDisplayInteractor
    public StateFlow getConnectedDisplayState() {
        return this.connectedDisplayState;
    }

    @Override // com.android.systemui.display.domain.interactor.ConnectedDisplayInteractor
    public Flow getPendingDisplay() {
        return this.pendingDisplay;
    }
}
