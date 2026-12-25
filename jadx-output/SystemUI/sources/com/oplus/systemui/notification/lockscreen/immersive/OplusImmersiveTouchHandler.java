package com.oplus.systemui.notification.lockscreen.immersive;

import android.util.Log;
import android.view.MotionEvent;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.DependencyEx;
import com.android.systemui.keyguard.OplusKeyguardBottomAreaControllerEx;
import com.android.systemui.shade.NotificationPanelViewController;
import com.heytap.accessory.constant.AFConstants;
import com.oplus.keyguard.KeyguardVFXController$$ExternalSyntheticOutline0;
import com.oplus.systemui.navigationbar.utils.DisplaySizeUtils;
import com.oplus.systemui.navigationbar.utils.NavBarUtils;
import com.oplus.systemui.notification.lockscreen.ILockScreenExtStateController;
import com.oplus.systemui.notification.lockscreen.capsule.CapsuleCardControl;
import com.oplus.systemui.notification.lockscreen.capsule.NotificationCapsuleContainerTouchHandler;
import com.oplus.systemui.notification.lockscreen.statemanager.LockScreenNotificationExtStateDecider;
import com.oplus.systemui.notification.lockscreen.statemanager.LockScreenNotificationViewBinder;
import com.oplus.systemui.notification.lockscreen.statemanager.LockScreenNotificationViewBinder$initCapsule$1;
import com.oplus.systemui.notification.lockscreen.statemanager.touch.ExtStateTouchHandlerEx;
import com.oplus.systemui.notification.lockscreen.statemanager.touch.ExtStateTouchSwipeTransition;
import com.oplusos.systemui.common.util.LogUtil;
import dagger.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusImmersiveTouchHandler {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusImmersiveTouchHandler";
    private final OplusImmersiveBgContainer bgContainer;
    private final CapsuleCardControl capsuleCardControl;
    private final ExtStateTouchHandlerEx continuousSwipeHandler;
    private final LockScreenNotificationExtStateDecider extStateDecider;
    private final ExtStateTouchSwipeTransition extStateTouchSwipeTransition;
    private final ImmersiveTouchCallback immersiveTouchCallback;
    public float initialX;
    public float initialY;
    public boolean isGestureRecognized;
    private final Lazy keyguardUpdateMonitor;
    private final Lazy lockScreenExtStateController;
    private GestureType gestureType = GestureType.NONE;
    private final kotlin.Lazy keyguardBottomAreaController$delegate = LazyKt__LazyJVMKt.lazy(new OplusImmersiveTouchHandler$$ExternalSyntheticLambda0());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    final class GestureType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ GestureType[] $VALUES;
        public static final GestureType CLICK;
        public static final GestureType IMMER_TO_IMMER_CLICK;
        public static final GestureType NONE;
        public static final GestureType SWIPE_DOWN;
        public static final GestureType SWIPE_LEFT;
        public static final GestureType SWIPE_RIGHT;

        static {
            GestureType gestureType = new GestureType("NONE", 0);
            NONE = gestureType;
            GestureType gestureType2 = new GestureType("CLICK", 1);
            CLICK = gestureType2;
            GestureType gestureType3 = new GestureType("SWIPE_DOWN", 2);
            SWIPE_DOWN = gestureType3;
            GestureType gestureType4 = new GestureType("SWIPE_LEFT", 3);
            SWIPE_LEFT = gestureType4;
            GestureType gestureType5 = new GestureType("SWIPE_RIGHT", 4);
            SWIPE_RIGHT = gestureType5;
            GestureType gestureType6 = new GestureType("IMMER_TO_IMMER_CLICK", 5);
            IMMER_TO_IMMER_CLICK = gestureType6;
            GestureType[] gestureTypeArr = {gestureType, gestureType2, gestureType3, gestureType4, gestureType5, gestureType6};
            $VALUES = gestureTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(gestureTypeArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static GestureType valueOf(String str) {
            return (GestureType) Enum.valueOf(GestureType.class, str);
        }

        public static GestureType[] values() {
            return (GestureType[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface ImmersiveTouchCallback {
    }

    public OplusImmersiveTouchHandler(OplusImmersiveBgContainer oplusImmersiveBgContainer, ImmersiveTouchCallback immersiveTouchCallback, Lazy lazy, CapsuleCardControl capsuleCardControl, LockScreenNotificationExtStateDecider lockScreenNotificationExtStateDecider, Lazy lazy2) {
        this.bgContainer = oplusImmersiveBgContainer;
        this.immersiveTouchCallback = immersiveTouchCallback;
        this.lockScreenExtStateController = lazy;
        this.capsuleCardControl = capsuleCardControl;
        this.extStateDecider = lockScreenNotificationExtStateDecider;
        this.keyguardUpdateMonitor = lazy2;
        ExtStateTouchHandlerEx.ExtStateTouchHandlerType extStateTouchHandlerType = ExtStateTouchHandlerEx.ExtStateTouchHandlerType.IMMERSIVE;
        ExtStateTouchSwipeTransition extStateTouchSwipeTransition = new ExtStateTouchSwipeTransition(extStateTouchHandlerType, (ILockScreenExtStateController) lazy.get(), (ImmersiveCardControl) DependencyEx.sDependency.getDependency(ImmersiveCardControl.class), lockScreenNotificationExtStateDecider);
        this.extStateTouchSwipeTransition = extStateTouchSwipeTransition;
        this.continuousSwipeHandler = new ExtStateTouchHandlerEx(extStateTouchHandlerType, (ILockScreenExtStateController) lazy.get(), extStateTouchSwipeTransition);
    }

    private final GestureType getClickType() {
        return (NotificationCapsuleContainerTouchHandler.Companion.isQuickImmerToImmer((ILockScreenExtStateController) this.lockScreenExtStateController.get()) && this.capsuleCardControl.isInCapsuleArea(this.initialX, this.initialY)) ? GestureType.IMMER_TO_IMMER_CLICK : GestureType.CLICK;
    }

    private final OplusKeyguardBottomAreaControllerEx getKeyguardBottomAreaController() {
        return (OplusKeyguardBottomAreaControllerEx) this.keyguardBottomAreaController$delegate.getValue();
    }

    public final void handleGesture(GestureType gestureType, float f, float f2) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            StringBuilder sb = new StringBuilder("handleGesture: performing ");
            sb.append(gestureType);
            sb.append(" action, deltaX=");
            sb.append(f);
            sb.append(", deltaY=");
            KeyguardVFXController$$ExternalSyntheticOutline0.m(sb, f2, "OplusImmersiveTouchHandler-->", "SystemUi--Notification");
        }
        int iOrdinal = gestureType.ordinal();
        if (iOrdinal == 1) {
            ((NotificationPanelViewController) ((LockScreenNotificationViewBinder$initCapsule$1) this.immersiveTouchCallback).this$0.notificationPanelViewController.get()).onEmptySpaceClick(this.initialX, this.initialY);
            return;
        }
        if (iOrdinal == 2) {
            this.bgContainer.requestDisallowInterceptTouchEvent(true);
            ILockScreenExtStateController iLockScreenExtStateController = ((LockScreenNotificationViewBinder$initCapsule$1) this.immersiveTouchCallback).this$0.lockScreenExtStateController;
            ILockScreenExtStateController.Companion companion = ILockScreenExtStateController.Companion;
            iLockScreenExtStateController.goToExtState(true, 1, "ImmersiveGoCapsule", AFConstants.ACTION_DEVICE_RECONNECT, null);
            return;
        }
        if (iOrdinal != 3 && iOrdinal != 4) {
            if (iOrdinal != 5) {
                return;
            }
            LockScreenNotificationViewBinder.access$immerToImmer(((LockScreenNotificationViewBinder$initCapsule$1) this.immersiveTouchCallback).this$0, "immerBg");
            return;
        }
        if (NavBarUtils.isVirtualKeyMode()) {
            if (Math.abs(f) <= DisplaySizeUtils.convertDpToPixel(this.bgContainer.getContext(), 45.0f)) {
                return;
            }
            float f3 = this.bgContainer.getContext().getResources().getDisplayMetrics().widthPixels;
            int iOrdinal2 = gestureType.ordinal();
            if (iOrdinal2 != 3) {
                if (iOrdinal2 != 4 || this.initialX > 72.0f) {
                    return;
                }
            } else if (this.initialX < f3 - 72.0f) {
                return;
            }
            LockScreenNotificationViewBinder lockScreenNotificationViewBinder = ((LockScreenNotificationViewBinder$initCapsule$1) this.immersiveTouchCallback).this$0;
            lockScreenNotificationViewBinder.lockScreenExtStateController.goToExtState(true, lockScreenNotificationViewBinder.lockScreenExtStateController.getLastExtState(), "ImmersiveGoBack", AFConstants.ACTION_DEVICE_RECONNECT, null);
        }
    }

    public final void onBackInvoked() {
        if (((KeyguardUpdateMonitor) this.keyguardUpdateMonitor.get()).mKeyguardOccluded) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "OplusImmersiveTouchHandler-->onBackInvoked: ignore while keyguard occluded");
                return;
            }
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "OplusImmersiveTouchHandler-->onBackInvoked");
        }
        LockScreenNotificationViewBinder lockScreenNotificationViewBinder = ((LockScreenNotificationViewBinder$initCapsule$1) this.immersiveTouchCallback).this$0;
        lockScreenNotificationViewBinder.lockScreenExtStateController.goToExtState(true, lockScreenNotificationViewBinder.lockScreenExtStateController.getLastExtState(), "ImmersiveGoBack", AFConstants.ACTION_DEVICE_RECONNECT, null);
    }

    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.isGestureRecognized = false;
        }
        return this.isGestureRecognized;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0070, code lost:
    
        if (r0 != 3) goto L70;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r15) {
        /*
            Method dump skipped, instructions count: 470
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.lockscreen.immersive.OplusImmersiveTouchHandler.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
