package com.android.systemui.bluetooth.qsdialog;

import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import com.android.settingslib.bluetooth.LocalBluetoothLeBroadcast;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface AudioSharingRepository {
    Object addSource(Continuation continuation);

    Object audioSharingAvailable(Continuation continuation);

    Flow getAudioSourceStateUpdate();

    StateFlow getInAudioSharing();

    LocalBluetoothLeBroadcast getLeAudioBroadcastProfile();

    StateFlow isAudioSharingProfilesReady();

    Object setActive(CachedBluetoothDevice cachedBluetoothDevice, Continuation continuation);

    Object startAudioSharing(Continuation continuation);

    Object stopAudioSharing(Continuation continuation);
}
