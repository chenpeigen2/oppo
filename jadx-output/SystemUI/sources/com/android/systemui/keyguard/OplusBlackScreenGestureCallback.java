package com.android.systemui.keyguard;

import android.graphics.Rect;
import com.oplus.systemui.aod.display.OplusWakeUpController;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class OplusBlackScreenGestureCallback {
    public static final Companion Companion = new Companion();
    public static final String TAG = "OplusBlackScreenGestureCallback";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public abstract Rect getCallbackRect();

    public boolean isDoubleTapCompatible() {
        return this instanceof OplusWakeUpController.AodSingleClickWakeUpCallback;
    }

    public abstract boolean isEnable();

    public boolean isInCallbackRegion(OplusBlackScreenGestureEvent oplusBlackScreenGestureEvent) {
        Rect callbackRect = getCallbackRect();
        if (callbackRect != null) {
            return callbackRect.contains(oplusBlackScreenGestureEvent.getX(), oplusBlackScreenGestureEvent.getY());
        }
        return false;
    }

    public abstract boolean isSupportGesture(int i);

    public abstract void onClick(OplusBlackScreenGestureEvent oplusBlackScreenGestureEvent);

    public abstract void onDoubleClick(OplusBlackScreenGestureEvent oplusBlackScreenGestureEvent);

    public void onGesture(OplusBlackScreenGestureEvent oplusBlackScreenGestureEvent) {
        if (!isSupportGesture(oplusBlackScreenGestureEvent.getGesture())) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                KeyguardService$$ExternalSyntheticOutline0.m(oplusBlackScreenGestureEvent.getGesture(), "onGesture receive unacceptedGesture = ", "OplusBlackScreenGestureCallback-->", "SystemUi--Keyguard");
                return;
            }
            return;
        }
        int gesture = oplusBlackScreenGestureEvent.getGesture();
        if (gesture == 1) {
            onDoubleClick(oplusBlackScreenGestureEvent);
            return;
        }
        if (gesture == 16) {
            onClick(oplusBlackScreenGestureEvent);
            return;
        }
        if (gesture == 23) {
            onSwipeUp(oplusBlackScreenGestureEvent);
        } else if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            KeyguardService$$ExternalSyntheticOutline0.m(oplusBlackScreenGestureEvent.getGesture(), "onGesture receive unknownGesture = ", "OplusBlackScreenGestureCallback-->", "SystemUi--Keyguard");
        }
    }

    public abstract void onSwipeUp(OplusBlackScreenGestureEvent oplusBlackScreenGestureEvent);
}
