package com.oplus.zoom.zoommenu;

import android.view.MotionEvent;
import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class SimpleModeControlViewManager$$ExternalSyntheticLambda0 implements View.OnTouchListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SimpleModeControlViewManager f$0;

    public /* synthetic */ SimpleModeControlViewManager$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int i = this.$r8$classId;
        SimpleModeControlViewManager simpleModeControlViewManager = this.f$0;
        switch (i) {
            case 0:
                return simpleModeControlViewManager.lambda$showSimpleModeControlView$0(view, motionEvent);
            default:
                return simpleModeControlViewManager.lambda$showSimpleModeControlView$2(view, motionEvent);
        }
    }
}
