package com.android.wm.shell.compatui.letterbox;

import android.view.SurfaceControl;
import com.android.wm.shell.common.suppliers.SurfaceBuilderSupplier;
import com.android.wm.shell.dagger.WMSingleton;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@WMSingleton
/* loaded from: classes4.dex */
public final class LetterboxInputSurfaceBuilder {
    private final SurfaceBuilderSupplier surfaceBuilderSupplier;

    public LetterboxInputSurfaceBuilder(SurfaceBuilderSupplier surfaceBuilderSupplier) {
        this.surfaceBuilderSupplier = surfaceBuilderSupplier;
    }

    public final SurfaceControl createInputSurface(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, String str, String str2) {
        SurfaceControl surfaceControlBuild = this.surfaceBuilderSupplier.get().setName(str).setContainerLayer().setParent(surfaceControl).setCallsite(str2).build();
        transaction.setLayer(surfaceControlBuild, 1000).setTrustedOverlay(surfaceControlBuild, true).show(surfaceControlBuild);
        return surfaceControlBuild;
    }
}
