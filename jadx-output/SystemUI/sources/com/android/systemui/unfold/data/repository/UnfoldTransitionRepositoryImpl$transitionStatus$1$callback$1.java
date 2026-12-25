package com.android.systemui.unfold.data.repository;

import com.android.systemui.unfold.UnfoldTransitionProgressProvider;
import com.android.systemui.unfold.data.repository.UnfoldTransitionStatus;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class UnfoldTransitionRepositoryImpl$transitionStatus$1$callback$1 implements UnfoldTransitionProgressProvider.TransitionProgressListener {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;

    @Override // com.android.systemui.unfold.UnfoldTransitionProgressProvider.TransitionProgressListener
    public final void onTransitionFinished() {
        this.$$this$conflatedCallbackFlow.mo11133trySendJP2dKIU(UnfoldTransitionStatus.TransitionFinished.INSTANCE);
    }

    @Override // com.android.systemui.unfold.UnfoldTransitionProgressProvider.TransitionProgressListener
    public final void onTransitionProgress(float f) {
        this.$$this$conflatedCallbackFlow.mo11133trySendJP2dKIU(new UnfoldTransitionStatus.TransitionInProgress(f));
    }

    @Override // com.android.systemui.unfold.UnfoldTransitionProgressProvider.TransitionProgressListener
    public final void onTransitionStarted() {
        this.$$this$conflatedCallbackFlow.mo11133trySendJP2dKIU(UnfoldTransitionStatus.TransitionStarted.INSTANCE);
    }
}
