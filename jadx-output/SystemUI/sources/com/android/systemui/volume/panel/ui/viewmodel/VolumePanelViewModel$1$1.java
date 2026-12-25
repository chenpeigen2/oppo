package com.android.systemui.volume.panel.ui.viewmodel;

import kotlinx.coroutines.DisposableHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class VolumePanelViewModel$1$1 implements DisposableHandle {
    public /* synthetic */ VolumePanelViewModel this$0;

    @Override // kotlinx.coroutines.DisposableHandle
    public final void dispose() {
        this.this$0.dumpManager.unregisterDumpable("VolumePanelViewModel");
    }
}
