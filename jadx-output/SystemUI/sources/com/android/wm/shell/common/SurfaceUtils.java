package com.android.wm.shell.common;

import android.view.SurfaceControl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class SurfaceUtils {
    public static SurfaceControl makeColorLayer(SurfaceControl surfaceControl, String str) {
        return new SurfaceControl.Builder().setParent(surfaceControl).setColorLayer().setName(str).setCallsite("SurfaceUtils.makeColorLayer").build();
    }

    public static SurfaceControl makeDimLayer(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, String str) {
        SurfaceControl surfaceControlMakeColorLayer = makeColorLayer(surfaceControl, str);
        transaction.setLayer(surfaceControlMakeColorLayer, Integer.MAX_VALUE).setColor(surfaceControlMakeColorLayer, new float[]{0.0f, 0.0f, 0.0f});
        return surfaceControlMakeColorLayer;
    }
}
