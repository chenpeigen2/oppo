package com.android.wm.shell.pip2.phone.transition;

import android.content.Context;
import android.graphics.Rect;
import android.view.SurfaceControl;
import com.android.wm.shell.pip2.PipSurfaceTransactionHelper;
import com.android.wm.shell.pip2.animation.PipAlphaAnimator;
import com.android.wm.shell.pip2.animation.PipExpandAnimator;
import com.android.wm.shell.pip2.phone.transition.PipExpandHandler;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class PipExpandHandler$$ExternalSyntheticLambda0 implements PipExpandHandler.PipExpandAnimatorSupplier, PipExpandHandler.PipExpandAlphaAnimatorSupplier {
    @Override // com.android.wm.shell.pip2.phone.transition.PipExpandHandler.PipExpandAnimatorSupplier
    public PipExpandAnimator get(Context context, PipSurfaceTransactionHelper pipSurfaceTransactionHelper, SurfaceControl surfaceControl, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Rect rect, Rect rect2, Rect rect3, Rect rect4, int i, Boolean bool) {
        return new PipExpandAnimator(context, pipSurfaceTransactionHelper, surfaceControl, transaction, transaction2, rect, rect2, rect3, rect4, i, bool.booleanValue());
    }

    @Override // com.android.wm.shell.pip2.phone.transition.PipExpandHandler.PipExpandAlphaAnimatorSupplier
    public PipAlphaAnimator get(Context context, PipSurfaceTransactionHelper pipSurfaceTransactionHelper, SurfaceControl surfaceControl, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, int i) {
        return new PipAlphaAnimator(context, pipSurfaceTransactionHelper, surfaceControl, transaction, transaction2, i);
    }
}
