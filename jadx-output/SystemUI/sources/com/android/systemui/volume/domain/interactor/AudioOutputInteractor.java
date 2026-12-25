package com.android.systemui.volume.domain.interactor;

import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import android.media.AudioDeviceInfo;
import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import com.android.settingslib.bluetooth.LocalBluetoothManager;
import com.android.settingslib.media.PhoneMediaDevice;
import com.android.settingslib.volume.data.repository.AudioRepository;
import com.android.settingslib.volume.domain.interactor.AudioModeInteractor;
import com.android.systemui.volume.domain.model.AudioOutputDevice;
import com.android.systemui.volume.panel.component.mediaoutput.domain.interactor.MediaOutputInteractor;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class AudioOutputInteractor {
    private final AudioSharingInteractor audioSharingInteractor;
    private final BluetoothAdapter bluetoothAdapter;
    private final Context context;
    private final StateFlow currentAudioDevice;
    private final DeviceIconInteractor deviceIconInteractor;
    private final LocalBluetoothManager localBluetoothManager;
    private final MediaOutputInteractor mediaOutputInteractor;

    public AudioOutputInteractor(Context context, AudioRepository audioRepository, AudioModeInteractor audioModeInteractor, CoroutineScope coroutineScope, CoroutineContext coroutineContext, LocalBluetoothManager localBluetoothManager, BluetoothAdapter bluetoothAdapter, DeviceIconInteractor deviceIconInteractor, MediaOutputInteractor mediaOutputInteractor, AudioSharingInteractor audioSharingInteractor) {
        this.context = context;
        this.localBluetoothManager = localBluetoothManager;
        this.bluetoothAdapter = bluetoothAdapter;
        this.deviceIconInteractor = deviceIconInteractor;
        this.mediaOutputInteractor = mediaOutputInteractor;
        this.audioSharingInteractor = audioSharingInteractor;
        Flow flowTransformLatest = FlowKt.transformLatest(audioModeInteractor.isOngoingCall(), new AudioOutputInteractor$special$$inlined$flatMapLatest$1(null, audioRepository, this));
        AudioOutputInteractor$special$$inlined$map$1 audioOutputInteractor$special$$inlined$map$1 = new AudioOutputInteractor$special$$inlined$map$1();
        audioOutputInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = flowTransformLatest;
        VarHandle.storeStoreFence();
        this.currentAudioDevice = FlowKt.stateIn(FlowKt.flowOn(audioOutputInteractor$special$$inlined$map$1, coroutineContext), coroutineScope, SharingStarted.Companion.getEagerly(), AudioOutputDevice.Unavailable.INSTANCE);
    }

    public static final AudioOutputDevice access$toAudioOutputDevice(AudioOutputInteractor audioOutputInteractor, AudioDeviceInfo audioDeviceInfo) {
        BluetoothAdapter bluetoothAdapter;
        audioOutputInteractor.getClass();
        if (BluetoothAdapter.checkBluetoothAddress(audioDeviceInfo.getAddress()) && audioOutputInteractor.localBluetoothManager != null && (bluetoothAdapter = audioOutputInteractor.bluetoothAdapter) != null) {
            CachedBluetoothDevice cachedBluetoothDeviceFindDevice = audioOutputInteractor.localBluetoothManager.getCachedDeviceManager().findDevice(bluetoothAdapter.getRemoteDevice(audioDeviceInfo.getAddress()));
            if (cachedBluetoothDeviceFindDevice != null) {
                return new AudioOutputDevice.Bluetooth(cachedBluetoothDeviceFindDevice.getName(), audioOutputInteractor.deviceIconInteractor.loadIcon(cachedBluetoothDeviceFindDevice), cachedBluetoothDeviceFindDevice);
            }
        }
        return audioDeviceInfo.getAddress().length() > 0 ? new AudioOutputDevice.Wired(audioDeviceInfo.getProductName().toString(), audioOutputInteractor.deviceIconInteractor.loadIcon(audioDeviceInfo.getType())) : new AudioOutputDevice.BuiltIn(PhoneMediaDevice.getMediaTransferThisDeviceName(audioOutputInteractor.context), audioOutputInteractor.deviceIconInteractor.loadIcon(audioDeviceInfo.getType()));
    }

    public final StateFlow getCurrentAudioDevice() {
        return this.currentAudioDevice;
    }

    public static final AudioOutputDevice.Bluetooth access$toAudioOutputDevice(AudioOutputInteractor audioOutputInteractor, CachedBluetoothDevice cachedBluetoothDevice) {
        audioOutputInteractor.getClass();
        return new AudioOutputDevice.Bluetooth(cachedBluetoothDevice.getName(), audioOutputInteractor.deviceIconInteractor.loadIcon(cachedBluetoothDevice), cachedBluetoothDevice);
    }
}
