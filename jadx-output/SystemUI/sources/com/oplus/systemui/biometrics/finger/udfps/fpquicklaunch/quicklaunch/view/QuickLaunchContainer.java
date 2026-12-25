package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.view;

import android.content.Context;
import android.os.Handler;
import android.os.SystemProperties;
import android.util.Log;
import android.view.MotionEvent;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.QuickLaunchData;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.QuickLaunchManager;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.QuickLaunchManager$eventListener$1;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.helper.InputEventHelper;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.utils.DataStorageHelper;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.utils.GraphicsUtils;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class QuickLaunchContainer extends QuickLaunchBaseContainer {
    public static final Companion Companion = new Companion();
    public static final String DEBUG_LOG_PROP = "debug.fpql.distance";
    private final InputEventHelper.IQuickLaunchEventCallback callbacks;
    public final boolean debugFpql;
    public int eventDownX;
    public int eventDownY;
    private IQuickLaunchListener listener;
    public int primaryPointerId;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public QuickLaunchContainer(Context context, QuickLaunchManager quickLaunchManager, Handler handler) {
        super(context, quickLaunchManager, handler);
        this.primaryPointerId = -1;
        this.debugFpql = SystemProperties.getInt(DEBUG_LOG_PROP, -1) == 1;
        QuickLaunchContainer$callbacks$1 quickLaunchContainer$callbacks$1 = new QuickLaunchContainer$callbacks$1();
        quickLaunchContainer$callbacks$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.callbacks = quickLaunchContainer$callbacks$1;
        InputEventHelper.INSTANCE.addEventListener(quickLaunchContainer$callbacks$1);
    }

    public static final void access$dispatchCancelEvent(QuickLaunchContainer quickLaunchContainer) {
        if (quickLaunchContainer.getTouchDownOrMove()) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("dispatchCancelEvent, isKeyguardShowing=", ",isFingerprintAuthSucceed=", "QuickLaunchContainer-->", ((KeyguardStateControllerImpl) quickLaunchContainer.getKeyguardStateController()).mShowing, quickLaunchContainer.getUpdateMonitor().isFingerprintAuthenticated()));
            }
            quickLaunchContainer.setTouchDownOrMove(false);
            boolean z = !((KeyguardStateControllerImpl) quickLaunchContainer.getKeyguardStateController()).mShowing || quickLaunchContainer.getUpdateMonitor().isFingerprintAuthenticated();
            IQuickLaunchListener iQuickLaunchListener = quickLaunchContainer.listener;
            if (iQuickLaunchListener != null) {
                QuickLaunchManager quickLaunchManager = ((QuickLaunchManager$eventListener$1) iQuickLaunchListener).this$0;
                quickLaunchManager.alreadySentFastGlidedDelay = false;
                if (z) {
                    quickLaunchManager.removeAllMessages();
                    quickLaunchManager.unregisterInputEvent(false);
                }
            }
            quickLaunchContainer.setCanSelected(false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0124  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void access$dispatchMoveEvent(com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.view.QuickLaunchContainer r6, android.view.MotionEvent r7) {
        /*
            Method dump skipped, instructions count: 333
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.view.QuickLaunchContainer.access$dispatchMoveEvent(com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.quicklaunch.view.QuickLaunchContainer, android.view.MotionEvent):void");
    }

    public final void doDispatchUpEvent(MotionEvent motionEvent) {
        int iInValidRegion;
        int iFindPointerIndex = motionEvent.findPointerIndex(this.primaryPointerId);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("QuickLaunchContainer-->", "SystemUi--Keyguard", FloatList$$ExternalSyntheticOutline0.m("dispatchUpEvent, primaryPointerId = ", this.primaryPointerId, iFindPointerIndex, ", pointerIndex = ", ", touchDownOrMove = "), getTouchDownOrMove());
        }
        if (iFindPointerIndex == -1) {
            return;
        }
        setFastGlided(false);
        setTouchUp(true);
        if (getTouchDownOrMove()) {
            setTouchDownOrMove(false);
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("QuickLaunchContainer-->", "SystemUi--Keyguard", TextFieldImplKt$$ExternalSyntheticOutline0.m("dispatchUpEvent, isFingerprintIconShow=, isKeyguardShowing=", ", isFingerprintAuthSucceed=", ", canSelected=", ((KeyguardStateControllerImpl) getKeyguardStateController()).mShowing, getUpdateMonitor().isFingerprintAuthenticated()), getCanSelected());
            }
            if (!((KeyguardStateControllerImpl) getKeyguardStateController()).mShowing || getUpdateMonitor().isFingerprintAuthenticated()) {
                float x = motionEvent.getX(iFindPointerIndex);
                float y = motionEvent.getY(iFindPointerIndex);
                stopAllAnimators();
                if (getCanSelected()) {
                    iInValidRegion = GraphicsUtils.INSTANCE.inValidRegion((int) x, (int) y, getItemList());
                    if (iInValidRegion != -1) {
                        startOpenActivityAnim(iInValidRegion);
                    }
                } else {
                    iInValidRegion = -1;
                }
                if (iInValidRegion != -1) {
                    boolean z = iInValidRegion >= 0 && iInValidRegion < QuickLaunchData.INSTANCE.getMaxItems() && !getItemList().get(iInValidRegion).isItemEmpty;
                    boolean z2 = this.isAllAppEmpty;
                    if (!z2 && z) {
                        DataStorageHelper.Companion.getInstance(getContext()).updateGuideMessageShow();
                    } else if (!z2 && iInValidRegion == 101) {
                        DataStorageHelper.Companion.getInstance(getContext()).updateDownToEditShow();
                    }
                } else if (getCanSelected()) {
                    startViewFadeOutAnim();
                } else {
                    startLongPressRevokeAnim();
                }
                IQuickLaunchListener iQuickLaunchListener = this.listener;
                if (iQuickLaunchListener != null) {
                    ((QuickLaunchManager$eventListener$1) iQuickLaunchListener).touchUp(iInValidRegion, (iInValidRegion < 0 || iInValidRegion >= 5) ? null : getItemList().get(iInValidRegion), this.isAllAppEmpty);
                }
            }
            setCanSelected(false);
            setLastIndex(-1);
        }
    }

    public final InputEventHelper.IQuickLaunchEventCallback getCallbacks() {
        return this.callbacks;
    }

    public final void registerListener(IQuickLaunchListener iQuickLaunchListener) {
        this.listener = iQuickLaunchListener;
    }
}
