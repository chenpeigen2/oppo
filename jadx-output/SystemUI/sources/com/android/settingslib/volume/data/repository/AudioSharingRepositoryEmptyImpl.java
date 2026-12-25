package com.android.settingslib.volume.data.repository;

import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class AudioSharingRepositoryEmptyImpl implements AudioSharingRepository {
    private final StateFlow inAudioSharing = StateFlowKt.MutableStateFlow(Boolean.FALSE);
    private final StateFlow primaryGroupId = StateFlowKt.MutableStateFlow(-1);
    private final StateFlow secondaryGroupId = StateFlowKt.MutableStateFlow(-1);
    private final StateFlow volumeMap = StateFlowKt.MutableStateFlow(MapsKt__MapsKt.emptyMap());

    @Override // com.android.settingslib.volume.data.repository.AudioSharingRepository
    public Object audioSharingAvailable(Continuation continuation) {
        return Boxing.boxBoolean(false);
    }

    @Override // com.android.settingslib.volume.data.repository.AudioSharingRepository
    public StateFlow getInAudioSharing() {
        return this.inAudioSharing;
    }

    @Override // com.android.settingslib.volume.data.repository.AudioSharingRepository
    public StateFlow getPrimaryDevice() {
        return StateFlowKt.MutableStateFlow(null);
    }

    @Override // com.android.settingslib.volume.data.repository.AudioSharingRepository
    public StateFlow getPrimaryGroupId() {
        return this.primaryGroupId;
    }

    @Override // com.android.settingslib.volume.data.repository.AudioSharingRepository
    /* renamed from: getSecondaryDevice */
    public StateFlow mo5384getSecondaryDevice() {
        return StateFlowKt.MutableStateFlow(null);
    }

    @Override // com.android.settingslib.volume.data.repository.AudioSharingRepository
    public StateFlow getSecondaryGroupId() {
        return this.secondaryGroupId;
    }

    @Override // com.android.settingslib.volume.data.repository.AudioSharingRepository
    public StateFlow getVolumeMap() {
        return this.volumeMap;
    }

    @Override // com.android.settingslib.volume.data.repository.AudioSharingRepository
    public Object setSecondaryVolume(int i, Continuation continuation) {
        return Unit.INSTANCE;
    }
}
