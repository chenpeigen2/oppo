package com.android.app.displaylib;

import android.hardware.display.DisplayManager;
import com.android.app.displaylib.DisplayEvent;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class DisplayRepositoryImpl$allDisplayEvents$1$callback$1 implements DisplayManager.DisplayListener {
    public /* synthetic */ ProducerScope $$this$callbackFlow;

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayAdded(int i) {
        this.$$this$callbackFlow.mo11133trySendJP2dKIU(new DisplayEvent.Added(i));
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayChanged(int i) {
        this.$$this$callbackFlow.mo11133trySendJP2dKIU(new DisplayEvent.Changed(i));
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayRemoved(int i) {
        this.$$this$callbackFlow.mo11133trySendJP2dKIU(new DisplayEvent.Removed(i));
    }
}
