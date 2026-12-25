package com.android.systemui.accessibility;

import android.view.MotionEvent;
import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class WindowMagnificationSettings$$ExternalSyntheticLambda0 implements View.OnTouchListener {
    public /* synthetic */ WindowMagnificationSettings f$0;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        WindowMagnificationSettings windowMagnificationSettings = this.f$0;
        if (windowMagnificationSettings.mIsVisible) {
            return windowMagnificationSettings.mGestureDetector.onTouch(view, motionEvent);
        }
        return false;
    }
}
