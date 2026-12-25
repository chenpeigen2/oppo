package com.android.wm.shell.windowdecor.viewholder;

import android.view.MotionEvent;
import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class FullscreenCaptionHandleViewHolder$$ExternalSyntheticLambda5 implements View.OnHoverListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ FullscreenCaptionHandleViewHolder f$0;

    public /* synthetic */ FullscreenCaptionHandleViewHolder$$ExternalSyntheticLambda5(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnHoverListener
    public final boolean onHover(View view, MotionEvent motionEvent) {
        int i = this.$r8$classId;
        FullscreenCaptionHandleViewHolder fullscreenCaptionHandleViewHolder = this.f$0;
        switch (i) {
            case 0:
                return fullscreenCaptionHandleViewHolder.lambda$new$2(view, motionEvent);
            default:
                return fullscreenCaptionHandleViewHolder.lambda$createStatusBarInputLayer$8(view, motionEvent);
        }
    }
}
