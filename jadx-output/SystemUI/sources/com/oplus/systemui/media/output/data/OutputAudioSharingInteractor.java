package com.oplus.systemui.media.output.data;

import android.bluetooth.BluetoothDevice;
import com.oplus.systemui.media.output.OplusMediaOutputSwitchingPage;
import java.util.function.Consumer;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OutputAudioSharingInteractor {
    private final StateFlow audioSharingAvailable;
    private final StateFlow audioSharingState;
    private final StateFlow audioSharingTemporary;
    private final CoroutineScope bgScope;
    private final OutputAudioSharingRepository repository;

    public OutputAudioSharingInteractor(OutputAudioSharingRepository outputAudioSharingRepository, CoroutineScope coroutineScope) {
        this.repository = outputAudioSharingRepository;
        this.bgScope = coroutineScope;
        this.audioSharingState = outputAudioSharingRepository.getAudioSharingState();
        this.audioSharingTemporary = outputAudioSharingRepository.getAudioSharingTemporary();
        this.audioSharingAvailable = outputAudioSharingRepository.getAudioSharingAvailable();
    }

    public final void addOnPhoneModeChangedListener(OplusMediaOutputSwitchingPage.OnDataChangeListener onDataChangeListener, Function0 function0) {
        this.repository.addOnPhoneModeChangedListener(onDataChangeListener, function0);
    }

    public final void checkAudioSharingAvailable() {
        this.repository.checkAudioSharingAvailable();
    }

    public final void clearSharingCallback(Consumer<Boolean> consumer) {
        this.repository.clearSharingCallback(consumer);
    }

    public final StateFlow getAudioSharingAvailable() {
        return this.audioSharingAvailable;
    }

    public final StateFlow getAudioSharingState() {
        return this.audioSharingState;
    }

    public final StateFlow getAudioSharingTemporary() {
        return this.audioSharingTemporary;
    }

    public final CoroutineScope getBackgroundScope() {
        return this.bgScope;
    }

    public final int getPhoneMode() {
        return this.repository.getPhoneMode();
    }

    public final StateFlow getScannedDevices() {
        return this.repository.getScannedDevices();
    }

    public final boolean inAudioSharing() {
        return ((Boolean) this.audioSharingState.getValue()).booleanValue();
    }

    public final boolean inAudioSharingTemporary() {
        return ((Boolean) this.audioSharingTemporary.getValue()).booleanValue();
    }

    public final void removeOnPhoneModeChangedListener() {
        this.repository.removeOnPhoneModeChangedListener();
    }

    public final void setIsBluetoothConnected(boolean z) {
        this.repository.setBluetoothConnected(z);
    }

    public final void startScan() {
        this.repository.setScanBluetoothDevice(true);
    }

    public final void startSharing(BluetoothDevice bluetoothDevice, Consumer<Boolean> consumer) {
        this.repository.startSharing(bluetoothDevice, consumer);
    }

    public final void stopScan() {
        this.repository.setScanBluetoothDevice(false);
    }
}
