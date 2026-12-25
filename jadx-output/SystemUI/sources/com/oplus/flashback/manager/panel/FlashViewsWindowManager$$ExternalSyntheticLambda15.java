package com.oplus.flashback.manager.panel;

import android.view.Choreographer;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class FlashViewsWindowManager$$ExternalSyntheticLambda15 implements Choreographer.FrameCallback {
    public /* synthetic */ FlashViewsWindowManager f$0;

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        FlashViewsWindowManager flashViewsWindowManager = this.f$0;
        if (flashViewsWindowManager.isResourceReleased()) {
            return;
        }
        if (flashViewsWindowManager.mRecyclerViewList.size() == 1 || !flashViewsWindowManager.mIsExpand) {
            flashViewsWindowManager.mViewAnimationRunning = true;
            ViewHolderAnimator viewHolderAnimator = flashViewsWindowManager.mViewHolderAnimator;
            FlashViewsWindowManager$$ExternalSyntheticLambda9 flashViewsWindowManager$$ExternalSyntheticLambda9 = new FlashViewsWindowManager$$ExternalSyntheticLambda9(3);
            flashViewsWindowManager$$ExternalSyntheticLambda9.f$0 = flashViewsWindowManager;
            VarHandle.storeStoreFence();
            viewHolderAnimator.switchAnimator(flashViewsWindowManager$$ExternalSyntheticLambda9);
        }
    }
}
