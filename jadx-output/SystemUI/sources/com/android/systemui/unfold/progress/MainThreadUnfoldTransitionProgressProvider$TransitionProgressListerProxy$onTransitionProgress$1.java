package com.android.systemui.unfold.progress;

import com.android.systemui.unfold.progress.MainThreadUnfoldTransitionProgressProvider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class MainThreadUnfoldTransitionProgressProvider$TransitionProgressListerProxy$onTransitionProgress$1 implements Runnable {
    public /* synthetic */ float $progress;
    public /* synthetic */ MainThreadUnfoldTransitionProgressProvider.TransitionProgressListerProxy this$0;

    @Override // java.lang.Runnable
    public final void run() {
        this.this$0.listener.onTransitionProgress(this.$progress);
    }
}
