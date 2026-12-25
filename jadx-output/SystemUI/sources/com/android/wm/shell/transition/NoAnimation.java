package com.android.wm.shell.transition;

import android.annotation.NonNull;
import android.graphics.RectF;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import android.window.WindowAnimationState;
import android.window.WindowContainerToken;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.transition.ITransitionAnimation;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class NoAnimation implements ITransitionAnimation {
    private final ShellExecutor mFinishExecutor;
    private TransitionInfo mInfo = null;

    public NoAnimation(@NonNull ShellExecutor shellExecutor) {
        this.mFinishExecutor = shellExecutor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$start$0(ITransitionAnimation.IFinishedCallback iFinishedCallback) {
        this.mInfo = null;
        iFinishedCallback.onFinished(null);
    }

    @Override // com.android.wm.shell.transition.ITransitionAnimation
    @NonNull
    public DetachResult detach(@NonNull List<WindowContainerToken> list, @NonNull SurfaceControl.Transaction transaction) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            WindowAnimationState windowAnimationState = new WindowAnimationState();
            windowAnimationState.bounds = new RectF(this.mInfo.getChange(list.get(i)).getEndAbsBounds());
            windowAnimationState.scale = 1.0f;
            windowAnimationState.timestamp = System.currentTimeMillis();
            arrayList.add(windowAnimationState);
        }
        return new DetachResult(arrayList);
    }

    @Override // com.android.wm.shell.transition.ITransitionAnimation
    @NonNull
    public String getDebugName() {
        return "NoAnim:" + hashCode();
    }

    @Override // com.android.wm.shell.transition.ITransitionAnimation
    public void start(@NonNull TransitionInfo transitionInfo, @NonNull List<WindowAnimationState> list, @NonNull ITransitionAnimation.IFinishedCallback iFinishedCallback) {
        this.mInfo = transitionInfo;
        ShellExecutor shellExecutor = this.mFinishExecutor;
        NoAnimation$$ExternalSyntheticLambda0 noAnimation$$ExternalSyntheticLambda0 = new NoAnimation$$ExternalSyntheticLambda0();
        noAnimation$$ExternalSyntheticLambda0.f$0 = this;
        noAnimation$$ExternalSyntheticLambda0.f$1 = iFinishedCallback;
        VarHandle.storeStoreFence();
        shellExecutor.executeDelayed(noAnimation$$ExternalSyntheticLambda0, 0L);
    }
}
