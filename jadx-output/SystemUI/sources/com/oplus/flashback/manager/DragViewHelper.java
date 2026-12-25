package com.oplus.flashback.manager;

import android.view.Choreographer;
import com.oplus.flashback.manager.panel.FadeImageLayout;
import com.oplus.flashback.manager.panel.FlashViewsWindowManager;
import com.oplus.flashback.manager.panel.FlashViewsWindowManager$$ExternalSyntheticLambda9;
import com.oplus.flashback.manager.panel.StackContainerLayout;
import com.oplus.flashback.manager.panel.ViewHolderAnimator;
import com.oplus.flashback.view.widget.FlashViewsImageView;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DragViewHelper {
    public static final int[] DURATIONS = {0, 2, 4, 6, 8, 10, 12};
    public boolean isDragging;
    public FlashViewsWindowManager$$ExternalSyntheticLambda9 listener;
    public FlashViewsWindowManager mFlashViewsWindowManager;

    public final void hideDragView() {
        StackContainerLayout stackContainerLayout = this.mFlashViewsWindowManager.getStackContainerLayout();
        if (stackContainerLayout != null) {
            FadeImageLayout fadeImageLayout = stackContainerLayout.getFadeImageLayout();
            if (fadeImageLayout.mFadeViewList.size() <= 0) {
                return;
            }
            ArrayList arrayList = fadeImageLayout.mFadeViewList;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                FlashViewsImageView flashViewsImageView = (FlashViewsImageView) obj;
                if (flashViewsImageView.getVisibility() == 0) {
                    flashViewsImageView.setVisibility(4);
                }
            }
        }
    }

    public final void scaleDragView(boolean z) {
        StackContainerLayout stackContainerLayout;
        FlashViewsWindowManager flashViewsWindowManager = this.mFlashViewsWindowManager;
        if (flashViewsWindowManager.mIsExpand || flashViewsWindowManager.getViewHolderAnimator() == null || (stackContainerLayout = flashViewsWindowManager.getStackContainerLayout()) == null) {
            return;
        }
        Iterator<FlashViewsImageView> it = stackContainerLayout.getFadeImageLayout().getFadeViewList().iterator();
        while (it.hasNext()) {
            ViewHolderAnimator.playItemZoomAnimation(it.next(), z);
        }
    }

    public final void updateDragViewPositionIfVisible(float f, boolean z, boolean z2, float f2) {
        StackContainerLayout stackContainerLayout = this.mFlashViewsWindowManager.getStackContainerLayout();
        if (stackContainerLayout == null) {
            return;
        }
        List<FlashViewsImageView> fadeViewList = stackContainerLayout.getFadeImageLayout().getFadeViewList();
        int size = fadeViewList.size();
        int i = 0;
        for (int i2 = size - 1; i2 >= 0; i2--) {
            FlashViewsImageView flashViewsImageView = fadeViewList.get(i2);
            if (!z2 || flashViewsImageView.getVisibility() == 0) {
                int i3 = size - i2;
                if (i3 >= 7) {
                    i3 = 6;
                }
                if (!z) {
                    i = (DURATIONS[i3] * 8) - 3;
                }
                DragViewHelper$$ExternalSyntheticLambda0 dragViewHelper$$ExternalSyntheticLambda0 = new DragViewHelper$$ExternalSyntheticLambda0();
                dragViewHelper$$ExternalSyntheticLambda0.f$0 = flashViewsImageView;
                dragViewHelper$$ExternalSyntheticLambda0.f$1 = f;
                dragViewHelper$$ExternalSyntheticLambda0.f$2 = f2;
                VarHandle.storeStoreFence();
                Choreographer choreographer = Choreographer.getInstance();
                if (choreographer != null) {
                    choreographer.postFrameCallbackDelayed(dragViewHelper$$ExternalSyntheticLambda0, i);
                }
            }
        }
    }
}
