package com.android.settingslib.volume.data.repository;

import android.view.KeyEvent;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface AudioRepository {
    void dispatchMediaKeyEvent(KeyEvent keyEvent);

    /* renamed from: getAudioStream-tLTdkI8, reason: not valid java name */
    Flow mo5378getAudioStreamtLTdkI8(int i);

    Object getBluetoothAudioDeviceCategory(String str, Continuation continuation);

    StateFlow getCommunicationDevice();

    /* renamed from: getLastAudibleVolume-VrMivd8, reason: not valid java name */
    Object mo5379getLastAudibleVolumeVrMivd8(int i, Continuation continuation);

    StateFlow getMode();

    StateFlow getRingerMode();

    Flow getVolumeControllerEvents();

    Object notifyVolumeControllerVisible(boolean z, Continuation continuation);

    /* renamed from: setMuted-ZdW0WiI, reason: not valid java name */
    Object mo5380setMutedZdW0WiI(int i, boolean z, Continuation continuation);

    /* renamed from: setRingerModeInternal-2JRsiQU, reason: not valid java name */
    Object mo5381setRingerModeInternal2JRsiQU(int i, int i2, Continuation continuation);

    /* renamed from: setVolume-ZdW0WiI, reason: not valid java name */
    Object mo5382setVolumeZdW0WiI(int i, int i2, Continuation continuation);
}
