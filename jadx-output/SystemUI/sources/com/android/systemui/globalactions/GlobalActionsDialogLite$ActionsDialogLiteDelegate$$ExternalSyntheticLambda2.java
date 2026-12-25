package com.android.systemui.globalactions;

import android.view.MotionEvent;
import android.view.View;
import com.android.systemui.globalactions.GlobalActionsDialogLite;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class GlobalActionsDialogLite$ActionsDialogLiteDelegate$$ExternalSyntheticLambda2 implements View.OnTouchListener {
    public /* synthetic */ GlobalActionsDialogLite.ActionsDialogLiteDelegate f$0;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        this.f$0.mGestureDetector.onTouchEvent(motionEvent);
        return view.onTouchEvent(motionEvent);
    }
}
