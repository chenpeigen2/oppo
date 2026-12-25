package com.google.android.material.sidesheet;

import androidx.customview.widget.ViewDragHelper;
import com.google.android.material.sidesheet.SideSheetBehavior;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class SideSheetBehavior$StateSettlingTracker$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ SideSheetBehavior.StateSettlingTracker f$0;

    @Override // java.lang.Runnable
    public final void run() {
        SideSheetBehavior.StateSettlingTracker stateSettlingTracker = this.f$0;
        stateSettlingTracker.isContinueSettlingRunnablePosted = false;
        SideSheetBehavior sideSheetBehavior = SideSheetBehavior.this;
        ViewDragHelper viewDragHelper = sideSheetBehavior.viewDragHelper;
        if (viewDragHelper != null && viewDragHelper.continueSettling()) {
            stateSettlingTracker.continueSettlingToState(stateSettlingTracker.targetState);
        } else if (sideSheetBehavior.state == 2) {
            sideSheetBehavior.setStateInternal(stateSettlingTracker.targetState);
        }
    }
}
