package com.android.wm.shell.pip2.tv;

import android.graphics.Rect;
import android.view.SurfaceControl;
import com.android.wm.shell.pip2.animation.PipResizeAnimator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class TvPipTransition$$ExternalSyntheticLambda4 implements PipResizeAnimator.SyncMenuListener {
    public /* synthetic */ TvPipTransition f$0;

    @Override // com.android.wm.shell.pip2.animation.PipResizeAnimator.SyncMenuListener
    public final void onSync(SurfaceControl.Transaction transaction, Rect rect) {
        this.f$0.lambda$startBoundsChangeAnimation$5(transaction, rect);
    }
}
