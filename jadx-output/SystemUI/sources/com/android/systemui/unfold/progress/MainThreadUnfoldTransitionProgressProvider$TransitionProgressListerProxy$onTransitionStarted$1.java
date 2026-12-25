package com.android.systemui.unfold.progress;

import com.android.systemui.unfold.progress.MainThreadUnfoldTransitionProgressProvider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class MainThreadUnfoldTransitionProgressProvider$TransitionProgressListerProxy$onTransitionStarted$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MainThreadUnfoldTransitionProgressProvider.TransitionProgressListerProxy this$0;

    public /* synthetic */ MainThreadUnfoldTransitionProgressProvider$TransitionProgressListerProxy$onTransitionStarted$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.this$0.listener.onTransitionStarted();
                break;
            case 1:
                this.this$0.listener.onTransitionFinished();
                break;
            default:
                this.this$0.listener.onTransitionFinishing();
                break;
        }
    }
}
