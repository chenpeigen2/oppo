package com.android.systemui.dreams.complication;

import android.util.Log;
import com.android.systemui.ambient.touch.TouchHandler;
import com.android.systemui.ambient.touch.TouchMonitor;
import com.android.systemui.complication.Complication;
import com.android.systemui.dreams.DreamOverlayStateController;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
import com.android.systemui.touch.TouchInsetManager;
import com.android.systemui.util.concurrency.DelayableExecutor;
import java.util.ArrayDeque;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class HideComplicationTouchHandler implements TouchHandler {
    public static final boolean DEBUG = Log.isLoggable("HideComplicationHandler", 3);
    public final StatusBarKeyguardViewManager mStatusBarKeyguardViewManager;

    public HideComplicationTouchHandler(Complication.VisibilityController visibilityController, int i, int i2, TouchInsetManager touchInsetManager, StatusBarKeyguardViewManager statusBarKeyguardViewManager, DelayableExecutor delayableExecutor, DreamOverlayStateController dreamOverlayStateController) {
        new ArrayDeque();
        this.mStatusBarKeyguardViewManager = statusBarKeyguardViewManager;
    }

    @Override // com.android.systemui.ambient.touch.TouchHandler
    public final void onSessionStart(TouchHandler.TouchSession touchSession) {
        boolean z = DEBUG;
        if (z) {
            Log.d("HideComplicationHandler", "onSessionStart");
        }
        boolean zIsBouncerShowing = this.mStatusBarKeyguardViewManager.isBouncerShowing();
        if (z) {
            Log.d("HideComplicationHandler", "not fading. Active session count: " + ((TouchMonitor.TouchSessionImpl) touchSession).getActiveSessionCount() + ". Bouncer showing: " + zIsBouncerShowing);
        }
        ((TouchMonitor.TouchSessionImpl) touchSession).pop();
    }

    @Override // com.android.systemui.ambient.touch.TouchHandler
    public /* bridge */ /* synthetic */ void setIsEnabled(Boolean bool) {
        super.setIsEnabled(bool);
    }
}
