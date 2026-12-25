package com.android.wm.shell.windowdecor.additionalviewcontainer;

import android.view.SurfaceControl;
import android.view.SurfaceControlViewHost;
import android.view.View;
import java.util.function.Supplier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class AdditionalViewHostViewContainer extends AdditionalViewContainer {
    private final Supplier<SurfaceControl.Transaction> transactionSupplier;
    private final SurfaceControl windowSurface;
    private final SurfaceControlViewHost windowViewHost;

    public AdditionalViewHostViewContainer(SurfaceControl surfaceControl, SurfaceControlViewHost surfaceControlViewHost, Supplier<SurfaceControl.Transaction> supplier) {
        this.windowSurface = surfaceControl;
        this.windowViewHost = surfaceControlViewHost;
        this.transactionSupplier = supplier;
    }

    @Override // com.android.wm.shell.windowdecor.additionalviewcontainer.AdditionalViewContainer
    public View getView() {
        return this.windowViewHost.getView();
    }

    @Override // com.android.wm.shell.windowdecor.additionalviewcontainer.AdditionalViewContainer
    public void releaseView() {
        this.windowViewHost.release();
        SurfaceControl.Transaction transaction = this.transactionSupplier.get();
        transaction.remove(this.windowSurface);
        transaction.apply();
    }

    @Override // com.android.wm.shell.windowdecor.additionalviewcontainer.AdditionalViewContainer
    public void setPosition(SurfaceControl.Transaction transaction, float f, float f2) {
        transaction.setPosition(this.windowSurface, f, f2);
    }
}
