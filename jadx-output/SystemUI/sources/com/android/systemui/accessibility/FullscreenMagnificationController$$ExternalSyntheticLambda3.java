package com.android.systemui.accessibility;

import android.view.SurfaceControl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class FullscreenMagnificationController$$ExternalSyntheticLambda3 implements SurfaceControl.TransactionCommittedListener {
    public /* synthetic */ FullscreenMagnificationController f$0;

    @Override // android.view.SurfaceControl.TransactionCommittedListener
    public final void onTransactionCommitted() {
        FullscreenMagnificationController fullscreenMagnificationController = this.f$0;
        boolean z = FullscreenMagnificationController.DEBUG;
        if (fullscreenMagnificationController.getState() == 2) {
            fullscreenMagnificationController.mShowBorderRunnable.run();
        }
    }
}
