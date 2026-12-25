package com.android.wm.shell.windowdecor.viewholder;

import com.android.wm.shell.windowdecor.viewholder.FullscreenCaptionHandleViewHolder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class FullscreenCaptionHandleViewHolder$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ FullscreenCaptionHandleViewHolder.HandleViewAnimator f$0;

    public /* synthetic */ FullscreenCaptionHandleViewHolder$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        FullscreenCaptionHandleViewHolder.HandleViewAnimator handleViewAnimator = this.f$0;
        switch (i) {
            case 0:
                handleViewAnimator.start();
                break;
            case 1:
                ((FullscreenCaptionHandleViewHolder.SplitStrongHintAnimator) handleViewAnimator).stopInner();
                break;
            default:
                ((FullscreenCaptionHandleViewHolder.SplitWeakHintAnimator) handleViewAnimator).stopInner();
                break;
        }
    }
}
