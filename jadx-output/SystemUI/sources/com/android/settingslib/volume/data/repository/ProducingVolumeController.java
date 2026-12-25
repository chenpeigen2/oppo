package com.android.settingslib.volume.data.repository;

import android.media.IVolumeController;
import com.android.settingslib.volume.data.model.VolumeControllerEvent;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
final class ProducingVolumeController extends IVolumeController.Stub {
    private final SharedFlow events;
    private final MutableSharedFlow mutableEvents;

    public ProducingVolumeController() {
        MutableSharedFlow mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 32, null, 5);
        this.mutableEvents = mutableSharedFlowMutableSharedFlow$default;
        this.events = FlowKt.asSharedFlow(mutableSharedFlowMutableSharedFlow$default);
    }

    public void dismiss() {
        this.mutableEvents.tryEmit(VolumeControllerEvent.Dismiss.INSTANCE);
    }

    public void displayCsdWarning(int i, int i2) {
        this.mutableEvents.tryEmit(new VolumeControllerEvent.DisplayCsdWarning(i, i2));
    }

    public void displaySafeVolumeWarning(int i) {
        this.mutableEvents.tryEmit(new VolumeControllerEvent.DisplaySafeVolumeWarning(i));
    }

    public final SharedFlow getEvents() {
        return this.events;
    }

    public void masterMuteChanged(int i) {
        this.mutableEvents.tryEmit(new VolumeControllerEvent.MasterMuteChanged(i));
    }

    public void setA11yMode(int i) {
        this.mutableEvents.tryEmit(new VolumeControllerEvent.SetA11yMode(i));
    }

    public void setLayoutDirection(int i) {
        this.mutableEvents.tryEmit(new VolumeControllerEvent.SetLayoutDirection(i));
    }

    public void volumeChanged(int i, int i2) {
        this.mutableEvents.tryEmit(new VolumeControllerEvent.VolumeChanged(i, i2));
    }
}
