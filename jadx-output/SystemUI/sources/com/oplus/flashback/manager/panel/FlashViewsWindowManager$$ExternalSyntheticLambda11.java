package com.oplus.flashback.manager.panel;

import com.oplus.flashback.animation.IOnAnimationEnd;
import com.oplus.flashback.model.data.ViewState;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class FlashViewsWindowManager$$ExternalSyntheticLambda11 implements IOnAnimationEnd {
    public /* synthetic */ FlashViewsWindowManager f$0;
    public /* synthetic */ ViewState f$1;

    @Override // com.oplus.flashback.animation.IOnAnimationEnd
    public final void onAnimationEnd() {
        FlashViewsWindowManager flashViewsWindowManager = this.f$0;
        ViewState viewState = this.f$1;
        flashViewsWindowManager.mPendingRemoveViewList.remove(viewState);
        flashViewsWindowManager.mRecyclerViewList.remove(viewState);
        if (flashViewsWindowManager.mRecyclerViewList.size() <= 1) {
            flashViewsWindowManager.setExpanded(false);
        }
        if (!flashViewsWindowManager.isResourceReleased()) {
            boolean z = !flashViewsWindowManager.mIsExpand;
            FlashBackViewAdapter.mFakeSize = 1;
            FlashBackViewAdapter.mUseFake = z;
        }
        flashViewsWindowManager.notifyDataSetChanged();
        if (!flashViewsWindowManager.isResourceReleased()) {
            if (flashViewsWindowManager.mRecyclerViewList.size() <= 1) {
                flashViewsWindowManager.mPanelArrowLayoutPort.setVisibility(8);
                flashViewsWindowManager.mPanelArrowLayoutLand.setVisibility(4);
                flashViewsWindowManager.mPanelArrowLayoutLandLeft.setVisibility(4);
            }
            flashViewsWindowManager.showPanelArrowIfNeed();
            flashViewsWindowManager.onPanelViewSizeChanged();
        }
        flashViewsWindowManager.executeNextPendingAnimation();
    }
}
