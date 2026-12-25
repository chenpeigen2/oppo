package com.oplus.flashback.manager;

import android.view.Choreographer;
import com.oplus.flashback.manager.panel.FlashViewsWindowManager;
import com.oplus.flashback.manager.panel.StackContainerLayout;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class DragViewHelper$$ExternalSyntheticLambda1 implements Choreographer.FrameCallback {
    public /* synthetic */ DragViewHelper f$0;

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        StackContainerLayout stackContainerLayout;
        DragViewHelper dragViewHelper = this.f$0;
        FlashViewsWindowManager flashViewsWindowManager = dragViewHelper.mFlashViewsWindowManager;
        if (!dragViewHelper.isDragging || (stackContainerLayout = flashViewsWindowManager.getStackContainerLayout()) == null) {
            return;
        }
        stackContainerLayout.getFadeImageLayout().showFadeView(flashViewsWindowManager.getRecyclerViewList().size());
    }
}
