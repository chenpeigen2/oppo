package com.android.systemui.screenshot;

import android.view.InputEvent;
import android.view.MotionEvent;
import com.android.systemui.screenshot.ScreenshotShelfViewProxy;
import com.android.systemui.shared.system.InputChannelCompat$InputEventListener;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenshotShelfViewProxy$startInputListening$1$1 implements InputChannelCompat$InputEventListener {
    public /* synthetic */ ScreenshotShelfViewProxy this$0;

    @Override // com.android.systemui.shared.system.InputChannelCompat$InputEventListener
    public final void onInputEvent(InputEvent inputEvent) {
        ScreenshotShelfViewProxy.ScreenshotViewCallback callbacks;
        ScreenshotShelfViewProxy screenshotShelfViewProxy = this.this$0;
        if (inputEvent instanceof MotionEvent) {
            MotionEvent motionEvent = (MotionEvent) inputEvent;
            if (motionEvent.getActionMasked() != 0 || screenshotShelfViewProxy.getView().getObservedRegion().contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY()) || (callbacks = screenshotShelfViewProxy.getCallbacks()) == null) {
                return;
            }
            ((ScreenshotController$reloadAssets$1) callbacks).this$0.window.setFocusable(false);
        }
    }
}
