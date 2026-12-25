package com.android.settingslib.volume.data.repository;

import com.android.settingslib.media.LocalMediaManager;
import com.android.settingslib.volume.shared.AudioManagerEventsReceiver;
import com.android.settingslib.volume.shared.model.AudioManagerEvent;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class LocalMediaRepositoryImpl implements LocalMediaRepository {
    private final StateFlow currentConnectedDevice;
    private final Flow devicesChanges;
    private final LocalMediaManager localMediaManager;
    private final Flow mediaDevicesUpdates;

    public LocalMediaRepositoryImpl(AudioManagerEventsReceiver audioManagerEventsReceiver, LocalMediaManager localMediaManager, CoroutineScope coroutineScope) {
        this.localMediaManager = localMediaManager;
        Flow flowFilterIsInstance = FlowKt.filterIsInstance(audioManagerEventsReceiver.getEvents(), Reflection.getOrCreateKotlinClass(AudioManagerEvent.StreamDevicesChanged.class));
        this.devicesChanges = flowFilterIsInstance;
        Flow flowCallbackFlow = FlowKt.callbackFlow(new LocalMediaRepositoryImpl$mediaDevicesUpdates$1(this, null));
        SharingStarted.Companion companion = SharingStarted.Companion;
        SharedFlow sharedFlowShareIn = FlowKt.shareIn(flowCallbackFlow, coroutineScope, companion.getEagerly(), 0);
        this.mediaDevicesUpdates = sharedFlowShareIn;
        Flow flowMerge = FlowKt.merge(flowFilterIsInstance, sharedFlowShareIn);
        LocalMediaRepositoryImpl$special$$inlined$map$1 localMediaRepositoryImpl$special$$inlined$map$1 = new LocalMediaRepositoryImpl$special$$inlined$map$1();
        localMediaRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = flowMerge;
        localMediaRepositoryImpl$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.currentConnectedDevice = FlowKt.stateIn(FlowKt.onStart(localMediaRepositoryImpl$special$$inlined$map$1, new LocalMediaRepositoryImpl$currentConnectedDevice$2(this, null)), coroutineScope, companion.getEagerly(), localMediaManager.getCurrentConnectedDevice());
    }

    @Override // com.android.settingslib.volume.data.repository.LocalMediaRepository
    public StateFlow getCurrentConnectedDevice() {
        return this.currentConnectedDevice;
    }
}
