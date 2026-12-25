package com.oplus.systemui.notification.lockscreen.statemanager.touch;

import android.os.Bundle;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.heytap.accessory.constant.AFConstants;
import com.oplus.systemui.notification.lockscreen.ILockScreenExtStateController;
import com.oplus.systemui.notification.lockscreen.immersive.ImmersiveCardControl;
import com.oplus.systemui.notification.lockscreen.statemanager.FocusCard;
import com.oplus.systemui.notification.lockscreen.statemanager.LockScreenNotificationExtStateDecider;
import com.oplus.systemui.notification.lockscreen.statemanager.touch.ExtStateTouchHandlerEx;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class ExtStateTouchSwipeTransition implements IExtStateTouchSwipeAction {
    public static final Companion Companion = new Companion();
    private static final String TAG = "ExtStateTouchSwipeTransition";
    private final LockScreenNotificationExtStateDecider extStateDecider;
    private final ImmersiveCardControl immersiveCardControl;
    private final ILockScreenExtStateController stateManager;
    private final String tag;
    private final ExtStateTouchHandlerEx.ExtStateTouchHandlerType type;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public ExtStateTouchSwipeTransition(ExtStateTouchHandlerEx.ExtStateTouchHandlerType extStateTouchHandlerType, ILockScreenExtStateController iLockScreenExtStateController, ImmersiveCardControl immersiveCardControl, LockScreenNotificationExtStateDecider lockScreenNotificationExtStateDecider) {
        this.type = extStateTouchHandlerType;
        this.stateManager = iLockScreenExtStateController;
        this.immersiveCardControl = immersiveCardControl;
        this.extStateDecider = lockScreenNotificationExtStateDecider;
        this.tag = extStateTouchHandlerType.getTag();
    }

    private final int getCurrentState() {
        return ((ILockScreenExtStateController.ExtStateEvent) this.stateManager.getExtStateEvent().getValue()).getNewState();
    }

    public static void goToExtState$default(ExtStateTouchSwipeTransition extStateTouchSwipeTransition, int i, String str, int i2) {
        extStateTouchSwipeTransition.stateManager.goToExtState(true, i, str, i2, null);
    }

    public final void swipeDown() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            KeyguardService$$ExternalSyntheticOutline0.m(getCurrentState(), "[swipeDown] currentState=", "ExtStateTouchSwipeTransition-->", "SystemUi--Notification");
        }
        goToExtState$default(this, this.extStateDecider.onNsslSlideToDown(getCurrentState()), this.tag + ":l_swipe_down", 101);
    }

    public final void swipeUp() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            KeyguardService$$ExternalSyntheticOutline0.m(getCurrentState(), "[swipeUp] currentState=", "ExtStateTouchSwipeTransition-->", "SystemUi--Notification");
        }
        ILockScreenExtStateController.ExtStateEvent extStateEvent = (ILockScreenExtStateController.ExtStateEvent) this.stateManager.getExtStateEvent().getValue();
        int currentState = getCurrentState();
        if (currentState != 1) {
            if (currentState != 3) {
                return;
            }
            goToExtState$default(this, 0, this.tag + ":l_swipe_up_sink", AFConstants.ACTION_DEVICE_ERROR);
            return;
        }
        boolean z = extStateEvent.getOldState() == 2;
        if (z) {
            String strM = Bundler$$ExternalSyntheticOutline0.m(this.tag, ":l_swipe_up:isFromImmersive");
            ILockScreenExtStateController.ExtStateEvent.Companion companion = ILockScreenExtStateController.ExtStateEvent.Companion;
            Bundle bundle = new Bundle();
            FocusCard focusCard = this.immersiveCardControl.getFocusCard();
            if (focusCard == null) {
                focusCard = this.immersiveCardControl.getLastFocusCard();
            }
            this.stateManager.goToExtState(true, 2, strM, AFConstants.ACTION_DEVICE_ERROR, companion.withImmersiveKey(bundle, focusCard != null ? focusCard.getKey() : null));
            return;
        }
        Integer numOnCapsuleSlideToUp = this.extStateDecider.onCapsuleSlideToUp();
        if (numOnCapsuleSlideToUp != null) {
            goToExtState$default(this, numOnCapsuleSlideToUp.intValue(), this.tag + ":l_swipe_up:" + z, AFConstants.ACTION_DEVICE_ERROR);
        }
    }
}
