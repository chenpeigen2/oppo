package com.android.systemui.bluetooth.qsdialog;

import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import com.android.settingslib.bluetooth.LocalBluetoothLeBroadcast;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class AudioSharingRepositoryEmptyImpl implements AudioSharingRepository {
    private final Flow audioSourceStateUpdate;
    private final StateFlow inAudioSharing;
    private final StateFlow isAudioSharingProfilesReady;
    private final LocalBluetoothLeBroadcast leAudioBroadcastProfile;

    public AudioSharingRepositoryEmptyImpl() {
        Boolean bool = Boolean.FALSE;
        this.isAudioSharingProfilesReady = StateFlowKt.MutableStateFlow(bool);
        this.audioSourceStateUpdate = FlowKt.emptyFlow();
        this.inAudioSharing = StateFlowKt.MutableStateFlow(bool);
    }

    @Override // com.android.systemui.bluetooth.qsdialog.AudioSharingRepository
    public Object addSource(Continuation continuation) {
        return Unit.INSTANCE;
    }

    @Override // com.android.systemui.bluetooth.qsdialog.AudioSharingRepository
    public Object audioSharingAvailable(Continuation continuation) {
        return Boxing.boxBoolean(false);
    }

    @Override // com.android.systemui.bluetooth.qsdialog.AudioSharingRepository
    public Flow getAudioSourceStateUpdate() {
        return this.audioSourceStateUpdate;
    }

    @Override // com.android.systemui.bluetooth.qsdialog.AudioSharingRepository
    public StateFlow getInAudioSharing() {
        return this.inAudioSharing;
    }

    @Override // com.android.systemui.bluetooth.qsdialog.AudioSharingRepository
    public LocalBluetoothLeBroadcast getLeAudioBroadcastProfile() {
        return this.leAudioBroadcastProfile;
    }

    @Override // com.android.systemui.bluetooth.qsdialog.AudioSharingRepository
    public StateFlow isAudioSharingProfilesReady() {
        return this.isAudioSharingProfilesReady;
    }

    @Override // com.android.systemui.bluetooth.qsdialog.AudioSharingRepository
    public Object setActive(CachedBluetoothDevice cachedBluetoothDevice, Continuation continuation) {
        return Unit.INSTANCE;
    }

    @Override // com.android.systemui.bluetooth.qsdialog.AudioSharingRepository
    public Object startAudioSharing(Continuation continuation) {
        return Unit.INSTANCE;
    }

    @Override // com.android.systemui.bluetooth.qsdialog.AudioSharingRepository
    public Object stopAudioSharing(Continuation continuation) {
        return Unit.INSTANCE;
    }
}
