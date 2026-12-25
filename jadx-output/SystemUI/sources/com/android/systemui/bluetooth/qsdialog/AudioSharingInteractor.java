package com.android.systemui.bluetooth.qsdialog;

import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface AudioSharingInteractor {
    Object audioSharingAvailable(Continuation continuation);

    Flow getAudioSourceStateUpdate();

    Object handleAudioSourceWhenReady(Continuation continuation);

    Flow isAudioSharingOn();

    Object isAvailableAudioSharingMediaBluetoothDevice(CachedBluetoothDevice cachedBluetoothDevice, Continuation continuation);

    Object qsDialogImprovementAvailable(Continuation continuation);

    Object startAudioSharing(Continuation continuation);

    Object stopAudioSharing(Continuation continuation);

    Object switchActive(CachedBluetoothDevice cachedBluetoothDevice, Continuation continuation);
}
