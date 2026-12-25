package com.android.systemui.dreams.touch;

import android.view.InputEvent;
import android.view.MotionEvent;
import com.android.systemui.ambient.touch.TouchHandler;
import com.android.systemui.ambient.touch.TouchMonitor;
import com.android.systemui.shade.GlanceableHubContainerController;
import com.android.systemui.shared.system.InputChannelCompat$InputEventListener;
import com.android.systemui.statusbar.phone.CentralSurfaces;
import com.android.systemui.statusbar.phone.CentralSurfacesImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CommunalTouchHandler$$ExternalSyntheticLambda3 implements InputChannelCompat$InputEventListener {
    public /* synthetic */ CentralSurfaces f$0;
    public /* synthetic */ TouchHandler.TouchSession f$1;

    @Override // com.android.systemui.shared.system.InputChannelCompat$InputEventListener
    public final void onInputEvent(InputEvent inputEvent) {
        CentralSurfaces centralSurfaces = this.f$0;
        TouchHandler.TouchSession touchSession = this.f$1;
        if (inputEvent != null) {
            MotionEvent motionEvent = (MotionEvent) inputEvent;
            GlanceableHubContainerController glanceableHubContainerController = ((CentralSurfacesImpl) centralSurfaces).mGlanceableHubContainerController;
            if (glanceableHubContainerController != null) {
                glanceableHubContainerController.onTouchEvent(motionEvent);
            }
            if (motionEvent.getAction() == 1) {
                ((TouchMonitor.TouchSessionImpl) touchSession).pop();
            }
        }
    }
}
