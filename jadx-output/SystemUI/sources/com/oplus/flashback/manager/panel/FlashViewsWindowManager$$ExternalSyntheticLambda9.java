package com.oplus.flashback.manager.panel;

import com.oplus.flashback.animation.IOnAnimationEnd;
import com.oplus.flashback.manager.panel.FlashViewsWindowManager;
import com.oplus.flashback.manager.panel.StackContainerLayout;
import com.oplus.flashback.manager.panel.ViewHolderAnimator;
import com.oplus.flashback.model.data.ViewState;
import com.oplus.flashback.observer.OplusModeObserver;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class FlashViewsWindowManager$$ExternalSyntheticLambda9 implements OplusModeObserver.IModeStateListener, ViewHolderAnimator.IOnMoveAnimationEnd, IOnAnimationEnd, StackContainerLayout.OnOutSideTouchListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ FlashViewsWindowManager f$0;

    public /* synthetic */ FlashViewsWindowManager$$ExternalSyntheticLambda9(int i) {
        this.$r8$classId = i;
    }

    private final void onAnimationEnd$com$oplus$flashback$manager$panel$FlashViewsWindowManager$$ExternalSyntheticLambda1() {
    }

    @Override // com.oplus.flashback.animation.IOnAnimationEnd
    public void onAnimationEnd() {
        switch (this.$r8$classId) {
            case 3:
                this.f$0.executeNextPendingAnimation();
                break;
            case 4:
                break;
            case 5:
                FlashViewsWindowManager flashViewsWindowManager = this.f$0;
                flashViewsWindowManager.mWindowEnterAnimationRunning = false;
                flashViewsWindowManager.executeNextPendingAnimation();
                break;
            default:
                this.f$0.onPanelViewSizeChanged();
                break;
        }
    }

    public void stateChanged(boolean z) {
        FlashViewsWindowManager flashViewsWindowManager = this.f$0;
        FlashViewsWindowManager.AnonymousClass3 anonymousClass3 = flashViewsWindowManager.mHandler;
        FlashViewsWindowManager$$ExternalSyntheticLambda16 flashViewsWindowManager$$ExternalSyntheticLambda16 = new FlashViewsWindowManager$$ExternalSyntheticLambda16(0);
        flashViewsWindowManager$$ExternalSyntheticLambda16.f$0 = flashViewsWindowManager;
        flashViewsWindowManager$$ExternalSyntheticLambda16.f$1 = z;
        VarHandle.storeStoreFence();
        anonymousClass3.post(flashViewsWindowManager$$ExternalSyntheticLambda16);
    }

    @Override // com.oplus.flashback.manager.panel.ViewHolderAnimator.IOnMoveAnimationEnd
    public void onAnimationEnd(int i, int i2) {
        FlashViewsWindowManager flashViewsWindowManager = this.f$0;
        ViewState viewState = (ViewState) flashViewsWindowManager.mRecyclerViewList.get(i);
        flashViewsWindowManager.mRecyclerViewList.remove(i);
        flashViewsWindowManager.mRecyclerViewList.add(i2, viewState);
        flashViewsWindowManager.notifyDataSetChanged();
    }
}
