package com.oplus.flashback.manager.panel;

import com.oplus.flashback.animation.IOnAnimationEnd;
import com.oplus.flashback.manager.FlashBackManager;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class FlashViewsWindowManager$$ExternalSyntheticLambda19 implements IOnAnimationEnd {
    public /* synthetic */ FlashViewsWindowManager f$0;
    public /* synthetic */ boolean f$1;

    @Override // com.oplus.flashback.animation.IOnAnimationEnd
    public final void onAnimationEnd() {
        FlashViewsWindowManager flashViewsWindowManager = this.f$0;
        boolean z = this.f$1;
        flashViewsWindowManager.mWindowManager.removeView(flashViewsWindowManager.mStackContainerLayout);
        flashViewsWindowManager.mWindowExitAnimationRunning = false;
        int i = 1;
        flashViewsWindowManager.mIsSteady = true;
        flashViewsWindowManager.mPanelArrowLayoutPort.setVisibility(8);
        flashViewsWindowManager.mPanelArrowLayoutLand.setVisibility(4);
        flashViewsWindowManager.mPanelArrowLayoutLandLeft.setVisibility(4);
        if (z) {
            flashViewsWindowManager.mRecyclerViewList.clear();
            FlashBackManager.INSTANCE.forAllElementsWithRemove(new FlashViewsWindowManager$$ExternalSyntheticLambda23());
            flashViewsWindowManager.mLastPanelViewPosition = null;
        } else if (!flashViewsWindowManager.mOplusModeObserver.checkIfNeedHideFlashViews()) {
            flashViewsWindowManager.mRecyclerViewList.clear();
            FlashBackManager.INSTANCE.forAllElements(new FlashViewsWindowManager$$ExternalSyntheticLambda2(2));
            flashViewsWindowManager.releaseResource();
        }
        ArrayList arrayList = flashViewsWindowManager.mPendingRemoveViewList;
        ArrayList arrayList2 = flashViewsWindowManager.mRecyclerViewList;
        Objects.requireNonNull(arrayList2);
        FlashViewsWindowManager$$ExternalSyntheticLambda0 flashViewsWindowManager$$ExternalSyntheticLambda0 = new FlashViewsWindowManager$$ExternalSyntheticLambda0(i);
        flashViewsWindowManager$$ExternalSyntheticLambda0.f$0 = arrayList2;
        VarHandle.storeStoreFence();
        arrayList.forEach(flashViewsWindowManager$$ExternalSyntheticLambda0);
        flashViewsWindowManager.mPendingRemoveViewList.clear();
        if (flashViewsWindowManager.mRecyclerViewList.isEmpty()) {
            flashViewsWindowManager.releaseResource();
        }
        flashViewsWindowManager.executeNextPendingAnimation();
    }
}
