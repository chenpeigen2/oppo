package com.coui.appcompat.stepper;

import android.view.MotionEvent;
import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class LongPressProxy$$ExternalSyntheticLambda0 implements View.OnTouchListener {
    public /* synthetic */ LongPressProxy f$0;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        LongPressProxy longPressProxy = this.f$0;
        View.OnTouchListener onTouchListener = longPressProxy.mOnTouchListener;
        if (onTouchListener != null) {
            onTouchListener.onTouch(view, motionEvent);
        }
        longPressProxy.mGestureDetectorCompat.mDetector.onTouchEvent(motionEvent);
        if (motionEvent.getActionMasked() != 3 && motionEvent.getActionMasked() != 1) {
            return true;
        }
        longPressProxy.mHandler.removeMessages(2);
        return true;
    }
}
