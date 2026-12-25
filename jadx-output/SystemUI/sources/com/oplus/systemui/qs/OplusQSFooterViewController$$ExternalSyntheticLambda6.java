package com.oplus.systemui.qs;

import android.view.MotionEvent;
import android.view.View;
import com.oplus.systemui.statusbar.util.StatusbarDetector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusQSFooterViewController$$ExternalSyntheticLambda6 implements View.OnTouchListener {
    public /* synthetic */ StatusbarDetector f$0;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        this.f$0.onTouchEvent(motionEvent);
        return false;
    }
}
