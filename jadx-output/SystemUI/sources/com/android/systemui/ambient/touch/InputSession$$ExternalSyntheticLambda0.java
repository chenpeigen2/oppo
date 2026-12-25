package com.android.systemui.ambient.touch;

import android.view.InputEvent;
import android.view.MotionEvent;
import com.android.systemui.shared.system.InputChannelCompat$InputEventListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class InputSession$$ExternalSyntheticLambda0 implements InputChannelCompat$InputEventListener {
    public /* synthetic */ InputSession f$0;
    public /* synthetic */ InputChannelCompat$InputEventListener f$1;
    public /* synthetic */ boolean f$2;

    @Override // com.android.systemui.shared.system.InputChannelCompat$InputEventListener
    public final void onInputEvent(InputEvent inputEvent) {
        InputSession inputSession = this.f$0;
        InputChannelCompat$InputEventListener inputChannelCompat$InputEventListener = this.f$1;
        boolean z = this.f$2;
        inputChannelCompat$InputEventListener.onInputEvent(inputEvent);
        if ((inputEvent instanceof MotionEvent) && inputSession.mGestureDetector.onTouchEvent((MotionEvent) inputEvent) && z && !inputSession.mPilfering) {
            inputSession.mPilfering = true;
            inputSession.mInputMonitor.mInputMonitor.pilferPointers();
        }
    }
}
