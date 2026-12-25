package com.android.systemui.animation;

import android.view.SurfaceControl;
import com.oplus.wrapper.view.SurfaceControl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class OplusSmoothCornerRadiusUtil {
    public static final OplusSmoothCornerRadiusUtil INSTANCE = new OplusSmoothCornerRadiusUtil();

    public final SurfaceControl.Transaction applySmoothCornerRadius(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, float f, float f2) {
        if (transaction == null) {
            transaction = new SurfaceControl.Transaction();
        }
        new SurfaceControl.Transaction(transaction).setSmoothCornerRadius(surfaceControl, f, f2);
        return transaction;
    }
}
