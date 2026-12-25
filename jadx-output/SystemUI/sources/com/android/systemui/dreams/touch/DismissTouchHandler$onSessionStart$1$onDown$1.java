package com.android.systemui.dreams.touch;

import android.view.InputEvent;
import android.view.MotionEvent;
import com.android.systemui.ambient.touch.TouchHandler;
import com.android.systemui.ambient.touch.TouchMonitor;
import com.android.systemui.dreams.DreamOverlayService;
import com.android.systemui.dreams.DreamOverlayService$3$$ExternalSyntheticLambda0;
import com.android.systemui.shared.system.InputChannelCompat$InputEventListener;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DismissTouchHandler$onSessionStart$1$onDown$1 implements InputChannelCompat$InputEventListener {
    public /* synthetic */ TouchHandler.TouchSession $session;
    public /* synthetic */ DismissTouchHandler this$0;

    @Override // com.android.systemui.shared.system.InputChannelCompat$InputEventListener
    public final void onInputEvent(InputEvent inputEvent) {
        if (inputEvent instanceof MotionEvent) {
            MotionEvent motionEvent = (MotionEvent) inputEvent;
            if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
                ((TouchMonitor.TouchSessionImpl) this.$session).pop();
                if (motionEvent.getAction() == 1) {
                    DreamOverlayService dreamOverlayService = ((DreamOverlayService.AnonymousClass4) this.this$0.getDismissCallback()).this$0;
                    DreamOverlayService$3$$ExternalSyntheticLambda0 dreamOverlayService$3$$ExternalSyntheticLambda0 = new DreamOverlayService$3$$ExternalSyntheticLambda0(1);
                    dreamOverlayService$3$$ExternalSyntheticLambda0.f$0 = dreamOverlayService;
                    VarHandle.storeStoreFence();
                    boolean z = DreamOverlayService.DEBUG;
                    dreamOverlayService.dreamScopedExecute("exiting dream from dismiss touch on preview", dreamOverlayService$3$$ExternalSyntheticLambda0);
                }
            }
        }
    }
}
