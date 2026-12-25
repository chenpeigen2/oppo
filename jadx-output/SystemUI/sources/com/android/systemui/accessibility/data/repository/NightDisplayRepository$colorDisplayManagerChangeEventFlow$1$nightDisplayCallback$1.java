package com.android.systemui.accessibility.data.repository;

import android.hardware.display.NightDisplayListener;
import com.android.systemui.accessibility.data.model.NightDisplayChangeEvent;
import java.time.LocalTime;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class NightDisplayRepository$colorDisplayManagerChangeEventFlow$1$nightDisplayCallback$1 implements NightDisplayListener.Callback {
    public /* synthetic */ ProducerScope $$this$callbackFlow;

    public final void onActivated(boolean z) {
        this.$$this$callbackFlow.mo11133trySendJP2dKIU(new NightDisplayChangeEvent.OnActivatedChanged(z));
    }

    public final void onAutoModeChanged(int i) {
        this.$$this$callbackFlow.mo11133trySendJP2dKIU(new NightDisplayChangeEvent.OnAutoModeChanged(i));
    }

    public final void onCustomEndTimeChanged(LocalTime localTime) {
        this.$$this$callbackFlow.mo11133trySendJP2dKIU(new NightDisplayChangeEvent.OnCustomEndTimeChanged(localTime));
    }

    public final void onCustomStartTimeChanged(LocalTime localTime) {
        this.$$this$callbackFlow.mo11133trySendJP2dKIU(new NightDisplayChangeEvent.OnCustomStartTimeChanged(localTime));
    }
}
