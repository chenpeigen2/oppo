package com.android.systemui.model;

import com.android.systemui.model.SysUiState;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SysUIStateDispatcher {
    private final CopyOnWriteArrayList<SysUiState.SysUiStateCallback> listeners = new CopyOnWriteArrayList<>();

    public final void dispatchSysUIStateChange(int i, long j) {
        Iterator<T> it = this.listeners.iterator();
        while (it.hasNext()) {
            ((SysUiState.SysUiStateCallback) it.next()).onSystemUiStateChanged(j, i);
        }
    }

    public final void registerListener(SysUiState.SysUiStateCallback sysUiStateCallback) {
        this.listeners.add(sysUiStateCallback);
    }

    public final void unregisterListener(SysUiState.SysUiStateCallback sysUiStateCallback) {
        this.listeners.remove(sysUiStateCallback);
    }
}
