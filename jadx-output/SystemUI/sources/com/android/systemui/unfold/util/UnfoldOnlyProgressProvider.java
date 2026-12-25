package com.android.systemui.unfold.util;

import com.android.systemui.unfold.UnfoldTransitionProgressProvider;
import com.android.systemui.unfold.updates.FoldProvider;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class UnfoldOnlyProgressProvider implements UnfoldTransitionProgressProvider {
    private final Executor executor;
    public boolean isFolded;
    private final ScopedUnfoldTransitionProgressProvider scopedProvider;
    private final UnfoldTransitionProgressProvider sourceProvider;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class FoldListener implements FoldProvider.FoldCallback {
        public /* synthetic */ UnfoldOnlyProgressProvider this$0;

        @Override // com.android.systemui.unfold.updates.FoldProvider.FoldCallback
        public final void onFoldUpdated(boolean z) {
            UnfoldOnlyProgressProvider unfoldOnlyProgressProvider = this.this$0;
            if (z) {
                unfoldOnlyProgressProvider.scopedProvider.setReadyToHandleTransition(true);
            }
            unfoldOnlyProgressProvider.isFolded = z;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SourceTransitionListener implements UnfoldTransitionProgressProvider.TransitionProgressListener {
        public /* synthetic */ UnfoldOnlyProgressProvider this$0;

        @Override // com.android.systemui.unfold.UnfoldTransitionProgressProvider.TransitionProgressListener
        public final void onTransitionFinished() {
            UnfoldOnlyProgressProvider unfoldOnlyProgressProvider = this.this$0;
            if (unfoldOnlyProgressProvider.isFolded) {
                return;
            }
            unfoldOnlyProgressProvider.scopedProvider.setReadyToHandleTransition(false);
        }
    }

    public UnfoldOnlyProgressProvider(FoldProvider foldProvider, Executor executor, UnfoldTransitionProgressProvider unfoldTransitionProgressProvider, ScopedUnfoldTransitionProgressProvider scopedUnfoldTransitionProgressProvider) {
        this.executor = executor;
        this.sourceProvider = unfoldTransitionProgressProvider;
        this.scopedProvider = scopedUnfoldTransitionProgressProvider;
        FoldListener foldListener = new FoldListener();
        foldListener.this$0 = this;
        VarHandle.storeStoreFence();
        foldProvider.registerCallback(foldListener, executor);
        SourceTransitionListener sourceTransitionListener = new SourceTransitionListener();
        sourceTransitionListener.this$0 = this;
        VarHandle.storeStoreFence();
        unfoldTransitionProgressProvider.addCallback(sourceTransitionListener);
    }

    @Override // com.android.systemui.unfold.util.CallbackController
    public void addCallback(UnfoldTransitionProgressProvider.TransitionProgressListener transitionProgressListener) {
        this.scopedProvider.addCallback(transitionProgressListener);
    }

    @Override // com.android.systemui.unfold.util.CallbackController
    public void removeCallback(UnfoldTransitionProgressProvider.TransitionProgressListener transitionProgressListener) {
        this.scopedProvider.removeCallback(transitionProgressListener);
    }
}
