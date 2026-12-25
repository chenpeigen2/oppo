package com.oplus.flashback.manager.panel;

import com.oplus.flashback.model.data.ViewState;
import com.oplus.flashback.utils.LogUtils;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class FlashViewsWindowManager$$ExternalSyntheticLambda3 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ FlashViewsWindowManager f$0;
    public /* synthetic */ ViewState f$1;
    public /* synthetic */ String f$2;

    public /* synthetic */ FlashViewsWindowManager$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                FlashViewsWindowManager flashViewsWindowManager = this.f$0;
                ViewState viewState = this.f$1;
                String str = this.f$2;
                if (flashViewsWindowManager.mRecyclerViewList.contains(viewState)) {
                    LogUtils.d("FlashViewsWindowManager", "destroy to call hideViews view : " + viewState + ", reason : " + str);
                    flashViewsWindowManager.hideViews(viewState, str);
                    break;
                }
                break;
            default:
                FlashViewsWindowManager flashViewsWindowManager2 = this.f$0;
                ViewState viewState2 = this.f$1;
                String str2 = this.f$2;
                if (flashViewsWindowManager2.mOplusModeObserver.checkIfCanAddPanelView()) {
                    if (!flashViewsWindowManager2.mDragViewHelper.isDragging) {
                        if (flashViewsWindowManager2.isResourceReleased()) {
                            flashViewsWindowManager2.initResource$3();
                        }
                        viewState2.setState(2, str2);
                        if (!flashViewsWindowManager2.mIsPanelAdding) {
                            flashViewsWindowManager2.showViews(viewState2, str2);
                            break;
                        } else if (flashViewsWindowManager2.mRecyclerViewList.size() <= 0) {
                            LogUtils.e("FlashViewsWindowManager", "requestFocus exception");
                            break;
                        } else {
                            int iIndexOf = flashViewsWindowManager2.mRecyclerViewList.indexOf(viewState2);
                            if (iIndexOf != -1) {
                                if (!((ViewState) flashViewsWindowManager2.mRecyclerViewList.get(0)).equals(viewState2) && (!((ViewState) flashViewsWindowManager2.mRecyclerViewList.get(0)).isTop() || iIndexOf != 1)) {
                                    if (!((ViewState) flashViewsWindowManager2.mRecyclerViewList.get(0)).isTop()) {
                                        if (!((ViewState) flashViewsWindowManager2.mRecyclerViewList.get(0)).isTop()) {
                                            LogUtils.d("FlashViewsWindowManager", "requestFocus " + viewState2 + " to 0");
                                            if (!flashViewsWindowManager2.mIsExpand) {
                                                flashViewsWindowManager2.mRecyclerViewList.remove(viewState2);
                                                flashViewsWindowManager2.mRecyclerViewList.add(0, viewState2);
                                                flashViewsWindowManager2.notifyDataSetChanged();
                                                flashViewsWindowManager2.mViewAnimationRunning = true;
                                                ViewHolderAnimator viewHolderAnimator = flashViewsWindowManager2.mViewHolderAnimator;
                                                FlashViewsWindowManager$$ExternalSyntheticLambda9 flashViewsWindowManager$$ExternalSyntheticLambda9 = new FlashViewsWindowManager$$ExternalSyntheticLambda9(3);
                                                flashViewsWindowManager$$ExternalSyntheticLambda9.f$0 = flashViewsWindowManager2;
                                                VarHandle.storeStoreFence();
                                                viewHolderAnimator.switchAnimator(flashViewsWindowManager$$ExternalSyntheticLambda9);
                                                break;
                                            } else {
                                                flashViewsWindowManager2.moveViewToTop(iIndexOf, false);
                                                break;
                                            }
                                        }
                                    } else {
                                        LogUtils.d("FlashViewsWindowManager", "requestFocus " + viewState2 + " to 1");
                                        if (!flashViewsWindowManager2.mIsExpand) {
                                            flashViewsWindowManager2.mRecyclerViewList.remove(viewState2);
                                            flashViewsWindowManager2.mRecyclerViewList.add(1, viewState2);
                                            flashViewsWindowManager2.notifyDataSetChanged();
                                            break;
                                        } else {
                                            ViewHolderAnimator viewHolderAnimator2 = flashViewsWindowManager2.mViewHolderAnimator;
                                            FlashViewsWindowManager$$ExternalSyntheticLambda9 flashViewsWindowManager$$ExternalSyntheticLambda92 = new FlashViewsWindowManager$$ExternalSyntheticLambda9(2);
                                            flashViewsWindowManager$$ExternalSyntheticLambda92.f$0 = flashViewsWindowManager2;
                                            VarHandle.storeStoreFence();
                                            viewHolderAnimator2.moveViewAnimator(iIndexOf, 1, flashViewsWindowManager$$ExternalSyntheticLambda92);
                                            break;
                                        }
                                    }
                                } else {
                                    LogUtils.i("FlashViewsWindowManager", "already focusing...");
                                    break;
                                }
                            } else {
                                flashViewsWindowManager2.showViews(viewState2, str2);
                                break;
                            }
                        }
                    } else {
                        LogUtils.i("FlashViewsWindowManager", "ignore requestFocus when dragging.");
                        break;
                    }
                }
                break;
        }
    }
}
