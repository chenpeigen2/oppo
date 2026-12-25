package com.android.wm.shell.pip2.phone.transition;

import android.content.Context;
import android.view.SurfaceControl;
import com.android.wm.shell.pip2.PipSurfaceTransactionHelper;
import com.android.wm.shell.pip2.animation.PipAlphaAnimator;
import com.android.wm.shell.pip2.phone.transition.PipRemoveHandler;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class PipRemoveHandler$$ExternalSyntheticLambda1 implements PipRemoveHandler.PipAlphaAnimatorSupplier {
    @Override // com.android.wm.shell.pip2.phone.transition.PipRemoveHandler.PipAlphaAnimatorSupplier
    public final PipAlphaAnimator get(Context context, PipSurfaceTransactionHelper pipSurfaceTransactionHelper, SurfaceControl surfaceControl, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, int i) {
        return new PipAlphaAnimator(context, pipSurfaceTransactionHelper, surfaceControl, transaction, transaction2, i);
    }
}
