package com.android.systemui.controls.controller;

import android.util.Log;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ControlsControllerImpl$restoreFinishedReceiver$1$onReceive$1 implements Runnable {
    public /* synthetic */ ControlsControllerImpl this$0;

    @Override // java.lang.Runnable
    public final void run() {
        Log.d("ControlsControllerImpl", "Restore finished, storing auxiliary favorites");
        this.this$0.getAuxiliaryPersistenceWrapper$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core().initialize();
        this.this$0.persistenceWrapper.storeFavorites(this.this$0.getAuxiliaryPersistenceWrapper$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core().getFavorites());
        this.this$0.resetFavorites();
    }
}
