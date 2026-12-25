package com.android.settingslib.volume.data.repository;

import android.media.session.MediaSessionManager;
import com.android.settingslib.bluetooth.LocalBluetoothManager;
import com.android.settingslib.bluetooth.LocalBluetoothManagerExtKt;
import com.android.settingslib.media.session.MediaSessionManagerExtKt;
import com.android.settingslib.volume.shared.AudioManagerEventsReceiver;
import com.android.settingslib.volume.shared.model.AudioManagerEvent;
import java.lang.invoke.VarHandle;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class MediaControllerRepositoryImpl implements MediaControllerRepository {
    private final StateFlow activeSessions;
    private final MediaSessionManager mediaSessionManager;

    public MediaControllerRepositoryImpl(AudioManagerEventsReceiver audioManagerEventsReceiver, MediaSessionManager mediaSessionManager, LocalBluetoothManager localBluetoothManager, CoroutineScope coroutineScope, CoroutineContext coroutineContext) {
        Flow flowEmptyFlow;
        Flow headsetAudioModeChanges;
        this.mediaSessionManager = mediaSessionManager;
        Flow defaultRemoteSessionChanged = MediaSessionManagerExtKt.getDefaultRemoteSessionChanged(mediaSessionManager);
        MediaControllerRepositoryImpl$special$$inlined$map$1 mediaControllerRepositoryImpl$special$$inlined$map$1 = new MediaControllerRepositoryImpl$special$$inlined$map$1(0);
        mediaControllerRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = defaultRemoteSessionChanged;
        mediaControllerRepositoryImpl$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        Flow flowFilterNotNull = FlowKt.filterNotNull(MediaSessionManagerExtKt.getActiveMediaChanges(mediaSessionManager));
        if (localBluetoothManager == null || (headsetAudioModeChanges = LocalBluetoothManagerExtKt.getHeadsetAudioModeChanges(localBluetoothManager)) == null) {
            flowEmptyFlow = FlowKt.emptyFlow();
        } else {
            MediaControllerRepositoryImpl$special$$inlined$map$1 mediaControllerRepositoryImpl$special$$inlined$map$12 = new MediaControllerRepositoryImpl$special$$inlined$map$1(1);
            mediaControllerRepositoryImpl$special$$inlined$map$12.$this_unsafeTransform$inlined = headsetAudioModeChanges;
            mediaControllerRepositoryImpl$special$$inlined$map$12.this$0 = this;
            VarHandle.storeStoreFence();
            flowEmptyFlow = mediaControllerRepositoryImpl$special$$inlined$map$12;
        }
        Flow flowFilterIsInstance = FlowKt.filterIsInstance(audioManagerEventsReceiver.getEvents(), Reflection.getOrCreateKotlinClass(AudioManagerEvent.StreamDevicesChanged.class));
        MediaControllerRepositoryImpl$special$$inlined$map$1 mediaControllerRepositoryImpl$special$$inlined$map$13 = new MediaControllerRepositoryImpl$special$$inlined$map$1(2);
        mediaControllerRepositoryImpl$special$$inlined$map$13.$this_unsafeTransform$inlined = flowFilterIsInstance;
        mediaControllerRepositoryImpl$special$$inlined$map$13.this$0 = this;
        VarHandle.storeStoreFence();
        this.activeSessions = FlowKt.stateIn(FlowKt.flowOn(FlowKt.onStart(FlowKt.merge(mediaControllerRepositoryImpl$special$$inlined$map$1, flowFilterNotNull, flowEmptyFlow, mediaControllerRepositoryImpl$special$$inlined$map$13), new MediaControllerRepositoryImpl$activeSessions$4(this, null)), coroutineContext), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), CollectionsKt__CollectionsKt.emptyList());
    }

    @Override // com.android.settingslib.volume.data.repository.MediaControllerRepository
    public StateFlow getActiveSessions() {
        return this.activeSessions;
    }
}
