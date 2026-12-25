package com.android.wm.shell.pip2.phone;

import android.content.Context;
import android.graphics.Rect;
import android.view.SurfaceControl;
import com.android.wm.shell.pip2.PipSurfaceTransactionHelper;
import com.android.wm.shell.pip2.animation.PipResizeAnimator;
import com.android.wm.shell.pip2.phone.PipDisplayTransferHandler;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class PipDisplayTransferHandler$$ExternalSyntheticLambda0 implements PipDisplayTransferHandler.PipResizeAnimatorSupplier {
    @Override // com.android.wm.shell.pip2.phone.PipDisplayTransferHandler.PipResizeAnimatorSupplier
    public final PipResizeAnimator get(Context context, PipSurfaceTransactionHelper pipSurfaceTransactionHelper, SurfaceControl surfaceControl, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Rect rect, Rect rect2, Rect rect3, int i, float f) {
        return new PipResizeAnimator(context, pipSurfaceTransactionHelper, surfaceControl, transaction, transaction2, rect, rect2, rect3, i, f);
    }
}
