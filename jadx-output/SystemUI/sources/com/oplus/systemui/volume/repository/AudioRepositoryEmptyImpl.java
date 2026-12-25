package com.oplus.systemui.volume.repository;

import android.view.KeyEvent;
import com.android.settingslib.volume.data.repository.AudioRepository;
import com.android.settingslib.volume.shared.model.RingerMode;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AudioRepositoryEmptyImpl implements AudioRepository {
    public static final Companion Companion = new Companion();
    private final MutableStateFlow _communicationDevice;
    private final MutableStateFlow _mode;
    private final MutableStateFlow _ringerMode;
    private final StateFlow communicationDevice;
    private final StateFlow mode;
    private final StateFlow ringerMode;
    private final Flow volumeControllerEvents;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public AudioRepositoryEmptyImpl() {
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(0);
        this._mode = MutableStateFlow;
        this.mode = MutableStateFlow;
        RingerMode.m5400constructorimpl(2);
        MutableStateFlow MutableStateFlow2 = StateFlowKt.MutableStateFlow(RingerMode.m5399boximpl(2));
        this._ringerMode = MutableStateFlow2;
        this.ringerMode = MutableStateFlow2;
        MutableStateFlow MutableStateFlow3 = StateFlowKt.MutableStateFlow(null);
        this._communicationDevice = MutableStateFlow3;
        this.communicationDevice = MutableStateFlow3;
        this.volumeControllerEvents = FlowKt.emptyFlow();
    }

    @Override // com.android.settingslib.volume.data.repository.AudioRepository
    public void dispatchMediaKeyEvent(KeyEvent keyEvent) {
    }

    @Override // com.android.settingslib.volume.data.repository.AudioRepository
    /* renamed from: getAudioStream-tLTdkI8 */
    public Flow mo5378getAudioStreamtLTdkI8(int i) {
        return FlowKt.emptyFlow();
    }

    @Override // com.android.settingslib.volume.data.repository.AudioRepository
    public Object getBluetoothAudioDeviceCategory(String str, Continuation continuation) {
        return Boxing.boxInt(0);
    }

    @Override // com.android.settingslib.volume.data.repository.AudioRepository
    public StateFlow getCommunicationDevice() {
        return this.communicationDevice;
    }

    @Override // com.android.settingslib.volume.data.repository.AudioRepository
    /* renamed from: getLastAudibleVolume-VrMivd8 */
    public Object mo5379getLastAudibleVolumeVrMivd8(int i, Continuation continuation) {
        return Boxing.boxInt(0);
    }

    @Override // com.android.settingslib.volume.data.repository.AudioRepository
    public StateFlow getMode() {
        return this.mode;
    }

    @Override // com.android.settingslib.volume.data.repository.AudioRepository
    public StateFlow getRingerMode() {
        return this.ringerMode;
    }

    @Override // com.android.settingslib.volume.data.repository.AudioRepository
    public Flow getVolumeControllerEvents() {
        return this.volumeControllerEvents;
    }

    @Override // com.android.settingslib.volume.data.repository.AudioRepository
    public Object notifyVolumeControllerVisible(boolean z, Continuation continuation) {
        return Unit.INSTANCE;
    }

    @Override // com.android.settingslib.volume.data.repository.AudioRepository
    /* renamed from: setMuted-ZdW0WiI */
    public Object mo5380setMutedZdW0WiI(int i, boolean z, Continuation continuation) {
        return Boxing.boxBoolean(false);
    }

    @Override // com.android.settingslib.volume.data.repository.AudioRepository
    /* renamed from: setRingerModeInternal-2JRsiQU */
    public Object mo5381setRingerModeInternal2JRsiQU(int i, int i2, Continuation continuation) {
        return Unit.INSTANCE;
    }

    @Override // com.android.settingslib.volume.data.repository.AudioRepository
    /* renamed from: setVolume-ZdW0WiI */
    public Object mo5382setVolumeZdW0WiI(int i, int i2, Continuation continuation) {
        return Unit.INSTANCE;
    }
}
