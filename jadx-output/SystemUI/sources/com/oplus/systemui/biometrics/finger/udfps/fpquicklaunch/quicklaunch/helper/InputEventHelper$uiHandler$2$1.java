package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.helper;

import android.os.Handler;
import android.os.Message;
import android.view.MotionEvent;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.helper.InputEventHelper;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.view.QuickLaunchContainer$callbacks$1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class InputEventHelper$uiHandler$2$1 extends Handler {
    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        InputEventHelper.IQuickLaunchEventCallback iQuickLaunchEventCallback;
        MotionEvent motionEvent = (MotionEvent) message.obj;
        int i = message.what;
        if (i == 0) {
            InputEventHelper.IQuickLaunchEventCallback iQuickLaunchEventCallback2 = InputEventHelper.callback;
            if (iQuickLaunchEventCallback2 != null) {
                ((QuickLaunchContainer$callbacks$1) iQuickLaunchEventCallback2).onTouchDown(motionEvent);
                return;
            }
            return;
        }
        if (i == 1) {
            InputEventHelper.IQuickLaunchEventCallback iQuickLaunchEventCallback3 = InputEventHelper.callback;
            if (iQuickLaunchEventCallback3 != null) {
                ((QuickLaunchContainer$callbacks$1) iQuickLaunchEventCallback3).onTouchUp(motionEvent);
                return;
            }
            return;
        }
        if (i != 2) {
            if (i == 3 && (iQuickLaunchEventCallback = InputEventHelper.callback) != null) {
                ((QuickLaunchContainer$callbacks$1) iQuickLaunchEventCallback).onTouchMove(motionEvent);
                return;
            }
            return;
        }
        InputEventHelper.IQuickLaunchEventCallback iQuickLaunchEventCallback4 = InputEventHelper.callback;
        if (iQuickLaunchEventCallback4 != null) {
            ((QuickLaunchContainer$callbacks$1) iQuickLaunchEventCallback4).onTouchCancel(motionEvent);
        }
    }
}
