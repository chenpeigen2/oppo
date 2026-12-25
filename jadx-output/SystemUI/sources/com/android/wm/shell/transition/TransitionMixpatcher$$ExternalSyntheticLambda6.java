package com.android.wm.shell.transition;

import android.view.SurfaceControl;
import com.android.wm.shell.transition.ITransitionAnimation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class TransitionMixpatcher$$ExternalSyntheticLambda6 implements ITransitionAnimation.IFinishedCallback {
    public /* synthetic */ TransitionMixpatcher f$0;
    public /* synthetic */ ITransitionAnimation f$1;

    @Override // com.android.wm.shell.transition.ITransitionAnimation.IFinishedCallback
    public final void onFinished(SurfaceControl.Transaction transaction) {
        this.f$0.lambda$startAnimations$5(this.f$1, transaction);
    }
}
