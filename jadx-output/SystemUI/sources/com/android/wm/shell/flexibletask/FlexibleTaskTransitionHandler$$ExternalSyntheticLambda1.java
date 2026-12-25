package com.android.wm.shell.flexibletask;

import android.window.TransitionInfo;
import com.android.wm.shell.flexibletask.FlexibleTaskTransitionHandler;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class FlexibleTaskTransitionHandler$$ExternalSyntheticLambda1 implements FlexibleTaskTransitionHandler.ITransitionProgressCallback {
    public /* synthetic */ FlexibleTaskTransitionHandler f$0;
    public /* synthetic */ TransitionInfo f$1;

    @Override // com.android.wm.shell.flexibletask.FlexibleTaskTransitionHandler.ITransitionProgressCallback
    public final void onProgressThresholdReached() {
        this.f$0.lambda$startSpringFlexibleTaskMaximizedAnimation$30(this.f$1);
    }
}
