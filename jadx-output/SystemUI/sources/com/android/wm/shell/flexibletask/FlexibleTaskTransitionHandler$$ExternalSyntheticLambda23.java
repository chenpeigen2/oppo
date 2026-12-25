package com.android.wm.shell.flexibletask;

import android.window.TransitionInfo;
import com.android.wm.shell.flexibletask.FlexibleTaskTransitionHandler;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class FlexibleTaskTransitionHandler$$ExternalSyntheticLambda23 implements FlexibleTaskTransitionHandler.ITransitionProgressCallback {
    public /* synthetic */ FlexibleTaskTransitionHandler f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ FlexibleTaskTransitionHandler.ReverseAnimationSession f$2;
    public /* synthetic */ TransitionInfo.Change f$3;

    @Override // com.android.wm.shell.flexibletask.FlexibleTaskTransitionHandler.ITransitionProgressCallback
    public final void onProgressThresholdReached() {
        this.f$0.lambda$tryReverseSpringAnimation$18(this.f$1, this.f$2, this.f$3);
    }
}
