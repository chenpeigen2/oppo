package com.oplus.keyguard.folder;

import android.view.MotionEvent;
import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusBouncerLocationController$touchListener$1 implements View.OnTouchListener {
    public /* synthetic */ OplusBouncerLocationController this$0;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            OplusBouncerLocationController.access$doActionDown(this.this$0, view);
            return false;
        }
        if (action != 1 && action != 3) {
            return false;
        }
        OplusBouncerLocationController.access$doActionUpOrCancel(this.this$0, view);
        return false;
    }
}
