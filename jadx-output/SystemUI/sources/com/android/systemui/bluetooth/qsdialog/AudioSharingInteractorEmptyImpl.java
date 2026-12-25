package com.android.systemui.bluetooth.qsdialog;

import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class AudioSharingInteractorEmptyImpl implements AudioSharingInteractor {
    private final Flow isAudioSharingOn = FlowKt.flowOf(Boolean.FALSE);
    private final Flow audioSourceStateUpdate = FlowKt.emptyFlow();

    @Override // com.android.systemui.bluetooth.qsdialog.AudioSharingInteractor
    public Object audioSharingAvailable(Continuation continuation) {
        return Boxing.boxBoolean(false);
    }

    @Override // com.android.systemui.bluetooth.qsdialog.AudioSharingInteractor
    public Flow getAudioSourceStateUpdate() {
        return this.audioSourceStateUpdate;
    }

    @Override // com.android.systemui.bluetooth.qsdialog.AudioSharingInteractor
    public Object handleAudioSourceWhenReady(Continuation continuation) {
        return Unit.INSTANCE;
    }

    @Override // com.android.systemui.bluetooth.qsdialog.AudioSharingInteractor
    public Flow isAudioSharingOn() {
        return this.isAudioSharingOn;
    }

    @Override // com.android.systemui.bluetooth.qsdialog.AudioSharingInteractor
    public Object isAvailableAudioSharingMediaBluetoothDevice(CachedBluetoothDevice cachedBluetoothDevice, Continuation continuation) {
        return Boxing.boxBoolean(false);
    }

    @Override // com.android.systemui.bluetooth.qsdialog.AudioSharingInteractor
    public Object qsDialogImprovementAvailable(Continuation continuation) {
        return Boxing.boxBoolean(false);
    }

    @Override // com.android.systemui.bluetooth.qsdialog.AudioSharingInteractor
    public Object startAudioSharing(Continuation continuation) {
        return Unit.INSTANCE;
    }

    @Override // com.android.systemui.bluetooth.qsdialog.AudioSharingInteractor
    public Object stopAudioSharing(Continuation continuation) {
        return Unit.INSTANCE;
    }

    @Override // com.android.systemui.bluetooth.qsdialog.AudioSharingInteractor
    public Object switchActive(CachedBluetoothDevice cachedBluetoothDevice, Continuation continuation) {
        return Unit.INSTANCE;
    }
}
