package com.android.systemui.keyguard;

import android.os.Trace;
import com.android.app.tracing.TraceUtilsKt;
import com.android.systemui.keyguard.ScreenLifecycle;
import com.android.systemui.unfold.updates.DeviceFoldStateProvider;
import com.android.systemui.unfold.updates.DeviceFoldStateProvider$ScreenStatusListener$$ExternalSyntheticLambda0;
import com.android.systemui.unfold.updates.screen.ScreenStatusProvider;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class LifecycleScreenStatusProvider implements ScreenStatusProvider, ScreenLifecycle.Observer {
    private final List<ScreenStatusProvider.ScreenListener> listeners;

    public LifecycleScreenStatusProvider(ScreenLifecycle screenLifecycle) {
        screenLifecycle.mObservers.add(this);
        this.listeners = new CopyOnWriteArrayList();
    }

    public void addCallback(ScreenStatusProvider.ScreenListener screenListener) {
        this.listeners.add(screenListener);
    }

    @Override // com.android.systemui.unfold.util.CallbackController
    public final /* bridge */ /* synthetic */ void addCallback(Object obj) {
        throw null;
    }

    @Override // com.android.systemui.keyguard.ScreenLifecycle.Observer
    public final void onScreenTurnedOn() {
        String str = Trace.isTagEnabled(4096L) ? "LifecycleScreenStatusProvider#onScreenTurnedOn" : null;
        int i = 0;
        boolean z = str != null;
        if (z) {
            TraceUtilsKt.beginSlice(4096L, str);
        }
        try {
            Iterator<T> it = this.listeners.iterator();
            while (it.hasNext()) {
                DeviceFoldStateProvider.ScreenStatusListener screenStatusListener = (DeviceFoldStateProvider.ScreenStatusListener) ((ScreenStatusProvider.ScreenListener) it.next());
                DeviceFoldStateProvider deviceFoldStateProvider = screenStatusListener.this$0;
                DeviceFoldStateProvider$ScreenStatusListener$$ExternalSyntheticLambda0 deviceFoldStateProvider$ScreenStatusListener$$ExternalSyntheticLambda0 = new DeviceFoldStateProvider$ScreenStatusListener$$ExternalSyntheticLambda0(i);
                deviceFoldStateProvider$ScreenStatusListener$$ExternalSyntheticLambda0.f$0 = deviceFoldStateProvider;
                VarHandle.storeStoreFence();
                screenStatusListener.executeInProgressThread(deviceFoldStateProvider$ScreenStatusListener$$ExternalSyntheticLambda0);
            }
        } finally {
            if (z) {
                Trace.traceEnd(4096L);
            }
        }
    }

    @Override // com.android.systemui.keyguard.ScreenLifecycle.Observer
    public final void onScreenTurningOff() {
        String str = Trace.isTagEnabled(4096L) ? "LifecycleScreenStatusProvider#onScreenTurningOff" : null;
        int i = 1;
        boolean z = str != null;
        if (z) {
            TraceUtilsKt.beginSlice(4096L, str);
        }
        try {
            Iterator<T> it = this.listeners.iterator();
            while (it.hasNext()) {
                DeviceFoldStateProvider.ScreenStatusListener screenStatusListener = (DeviceFoldStateProvider.ScreenStatusListener) ((ScreenStatusProvider.ScreenListener) it.next());
                DeviceFoldStateProvider deviceFoldStateProvider = screenStatusListener.this$0;
                DeviceFoldStateProvider$ScreenStatusListener$$ExternalSyntheticLambda0 deviceFoldStateProvider$ScreenStatusListener$$ExternalSyntheticLambda0 = new DeviceFoldStateProvider$ScreenStatusListener$$ExternalSyntheticLambda0(i);
                deviceFoldStateProvider$ScreenStatusListener$$ExternalSyntheticLambda0.f$0 = deviceFoldStateProvider;
                VarHandle.storeStoreFence();
                screenStatusListener.executeInProgressThread(deviceFoldStateProvider$ScreenStatusListener$$ExternalSyntheticLambda0);
            }
        } finally {
            if (z) {
                Trace.traceEnd(4096L);
            }
        }
    }

    @Override // com.android.systemui.keyguard.ScreenLifecycle.Observer
    public final void onScreenTurningOn() {
        String str = Trace.isTagEnabled(4096L) ? "LifecycleScreenStatusProvider#onScreenTurningOn" : null;
        boolean z = str != null;
        if (z) {
            TraceUtilsKt.beginSlice(4096L, str);
        }
        try {
            Iterator<T> it = this.listeners.iterator();
            while (it.hasNext()) {
                DeviceFoldStateProvider.ScreenStatusListener screenStatusListener = (DeviceFoldStateProvider.ScreenStatusListener) ((ScreenStatusProvider.ScreenListener) it.next());
                DeviceFoldStateProvider deviceFoldStateProvider = screenStatusListener.this$0;
                DeviceFoldStateProvider$ScreenStatusListener$$ExternalSyntheticLambda0 deviceFoldStateProvider$ScreenStatusListener$$ExternalSyntheticLambda0 = new DeviceFoldStateProvider$ScreenStatusListener$$ExternalSyntheticLambda0(2);
                deviceFoldStateProvider$ScreenStatusListener$$ExternalSyntheticLambda0.f$0 = deviceFoldStateProvider;
                VarHandle.storeStoreFence();
                screenStatusListener.executeInProgressThread(deviceFoldStateProvider$ScreenStatusListener$$ExternalSyntheticLambda0);
            }
        } finally {
            if (z) {
                Trace.traceEnd(4096L);
            }
        }
    }

    public void removeCallback(ScreenStatusProvider.ScreenListener screenListener) {
        this.listeners.remove(screenListener);
    }
}
