package com.oplus.systemui.aod.scene;

import android.content.Context;
import android.graphics.Rect;
import com.android.keyguard.OplusBlackScreenGestureControllEx;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.android.systemui.keyguard.OplusBlackScreenGestureCallback;
import com.android.systemui.keyguard.OplusBlackScreenGestureEvent;
import com.oplus.systemui.aod.aodclock.constant.AodData;
import com.oplus.systemui.aod.utils.OplusOSAodManager;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AodViewSingleClickWakeUpHolder {
    public static final AodViewSingleClickWakeUpHolder INSTANCE = new AodViewSingleClickWakeUpHolder();
    private static final String TAG = "AodViewSingleClickWakeUpHolder";
    private static AodSingleClickWakeUpCallback aodBlackClickWakeUpGestureCallback;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AodSingleClickWakeUpCallback extends OplusBlackScreenGestureCallback {
        private static final String TAG = "AodBlackClickWakeUpCallback";
        private final Context mContext;
        public static final Companion Companion = new Companion();
        private static final Rect rect = new Rect(0, 0, 60000, 60000);

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
        }

        public AodSingleClickWakeUpCallback(Context context) {
            this.mContext = context;
        }

        @Override // com.android.systemui.keyguard.OplusBlackScreenGestureCallback
        public Rect getCallbackRect() {
            return rect;
        }

        @Override // com.android.systemui.keyguard.OplusBlackScreenGestureCallback
        public final boolean isDoubleTapCompatible() {
            return true;
        }

        @Override // com.android.systemui.keyguard.OplusBlackScreenGestureCallback
        public final boolean isEnable() {
            return AodData.getInstance(this.mContext).mAodOptionsMgr.isCurrentAodSwitchEnable() && !AodData.getInstance(this.mContext).mAodIsInShow;
        }

        @Override // com.android.systemui.keyguard.OplusBlackScreenGestureCallback
        public final boolean isSupportGesture(int i) {
            return i == 16;
        }

        @Override // com.android.systemui.keyguard.OplusBlackScreenGestureCallback
        public void onClick(OplusBlackScreenGestureEvent oplusBlackScreenGestureEvent) {
            LogUtil.i$default(LogUtil.TAG_AOD, TAG, KeyguardLogger$$ExternalSyntheticOutline0.m("onClick isAodIsInShow:", AodData.getInstance(this.mContext).mAodIsInShow), null, 8);
            if (AodData.getInstance(this.mContext).mAodIsInShow) {
                return;
            }
            AodData.getInstance(this.mContext).setUserTrigger(true);
            AodData.getInstance(this.mContext).setHideFromReset(false);
            OplusOSAodManager.getInstance().setAodNearState(107);
        }

        @Override // com.android.systemui.keyguard.OplusBlackScreenGestureCallback
        public void onDoubleClick(OplusBlackScreenGestureEvent oplusBlackScreenGestureEvent) {
        }

        @Override // com.android.systemui.keyguard.OplusBlackScreenGestureCallback
        public void onGesture(OplusBlackScreenGestureEvent oplusBlackScreenGestureEvent) {
            if (oplusBlackScreenGestureEvent.getGesture() == 1) {
                onDoubleClick(oplusBlackScreenGestureEvent);
            } else if (oplusBlackScreenGestureEvent.getGesture() == 16) {
                onClick(oplusBlackScreenGestureEvent);
            }
        }

        @Override // com.android.systemui.keyguard.OplusBlackScreenGestureCallback
        public void onSwipeUp(OplusBlackScreenGestureEvent oplusBlackScreenGestureEvent) {
        }
    }

    public static void unregisterAodViewWakeUpEventCallback() {
        if (aodBlackClickWakeUpGestureCallback != null) {
            LogUtil.i$default(LogUtil.TAG_AOD, TAG, "unregisterAodViewingleClickEventCallback", null, 8);
            OplusBlackScreenGestureControllEx oplusBlackScreenGestureControll = ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBlackScreenGestureControll();
            AodSingleClickWakeUpCallback aodSingleClickWakeUpCallback = aodBlackClickWakeUpGestureCallback;
            aodSingleClickWakeUpCallback.getClass();
            oplusBlackScreenGestureControll.unregisterBlackScreenGestureCallback(aodSingleClickWakeUpCallback);
            aodBlackClickWakeUpGestureCallback = null;
        }
    }

    public final void registerAodViewWakeUpEventCallback(Context context) {
        OplusBlackScreenGestureControllEx oplusBlackScreenGestureControll = ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBlackScreenGestureControll();
        if (aodBlackClickWakeUpGestureCallback == null) {
            LogUtil.i$default(LogUtil.TAG_AOD, TAG, "registerAodViewWakeUpEventCallback", null, 8);
            AodSingleClickWakeUpCallback aodSingleClickWakeUpCallback = context != null ? new AodSingleClickWakeUpCallback(context) : null;
            aodBlackClickWakeUpGestureCallback = aodSingleClickWakeUpCallback;
            if (aodSingleClickWakeUpCallback != null) {
                oplusBlackScreenGestureControll.registerBlackScreenGestureCallback(aodSingleClickWakeUpCallback);
            }
        }
        oplusBlackScreenGestureControll.requestGestureMode(16, "registerAodViewSingleClickEventCallback");
    }
}
