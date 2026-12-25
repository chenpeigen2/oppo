package com.oplus.systemui.shutdown;

import android.view.MotionEvent;
import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OpAssistNavigationDialog$$ExternalSyntheticLambda1 implements View.OnTouchListener {
    public /* synthetic */ OpAssistNavigationDialog f$0;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        OpAssistNavigationDialog opAssistNavigationDialog = this.f$0;
        return opAssistNavigationDialog.mCardBottom.getBottom() < opAssistNavigationDialog.mScrollView.getHeight();
    }
}
