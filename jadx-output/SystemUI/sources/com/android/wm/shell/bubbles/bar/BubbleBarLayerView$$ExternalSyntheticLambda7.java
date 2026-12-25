package com.android.wm.shell.bubbles.bar;

import com.android.wm.shell.bubbles.bar.BubbleBarExpandedViewDragController;
import com.android.wm.shell.bubbles.bar.BubbleEducationViewController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class BubbleBarLayerView$$ExternalSyntheticLambda7 implements BubbleBarExpandedViewDragController.DragListener, BubbleEducationViewController.Listener {
    public /* synthetic */ BubbleBarLayerView f$0;

    @Override // com.android.wm.shell.bubbles.bar.BubbleEducationViewController.Listener
    public void onEducationVisibilityChanged(boolean z) {
        this.f$0.lambda$new$0(z);
    }

    @Override // com.android.wm.shell.bubbles.bar.BubbleBarExpandedViewDragController.DragListener
    public void onReleased(boolean z) {
        this.f$0.lambda$prepareExpandedView$3(z);
    }
}
