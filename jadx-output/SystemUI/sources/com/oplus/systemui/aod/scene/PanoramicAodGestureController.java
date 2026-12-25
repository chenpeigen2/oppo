package com.oplus.systemui.aod.scene;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Rect;
import android.os.PowerManager;
import android.os.RemoteException;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.Log;
import android.view.OplusWindowManager;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.OplusBlackScreenGestureControllEx;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.android.systemui.keyguard.OplusBlackScreenGestureCallback;
import com.android.systemui.keyguard.OplusBlackScreenGestureEvent;
import com.oplus.systemui.aod.aodclock.constant.AodData;
import com.oplus.systemui.aod.aodclock.util.AodThreadUtil;
import com.oplus.systemui.aod.aodclock.util.CommonUtils;
import com.oplus.systemui.aod.display.AODDisplayUtil;
import com.oplus.systemui.aod.display.SmoothTransitionController;
import com.oplus.systemui.keyguard.OplusKeyguardViewMediatorExImpl;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class PanoramicAodGestureController {
    private static final String REQUEST_COMMAND_UNLOCK_OR_SHOW_SECURITY = "unlockOrShowSecurity";
    private static final String TAG = "PanoramicAodGestureController";

    @SuppressLint({"StaticFieldLeak"})
    private static volatile PanoramicAodGestureController instance;
    private final Context context;
    public boolean hasRegistered;
    private PanoramicAodGestureCallback panoramicAodGestureCallback;
    private PowerManager powerManager;
    public static final Companion Companion = new Companion();
    private static AtomicBoolean requestKeyguardByPanoramicSwipeUp = new AtomicBoolean(false);
    private static AtomicBoolean blurGone = new AtomicBoolean(true);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class PanoramicAodGestureCallback extends OplusBlackScreenGestureCallback {
        private static final String TAG = "PanoramicAodGestureCallback";
        private final Context context;
        public static final Companion Companion = new Companion();
        private static final Rect rect = new Rect(0, 0, 60000, 60000);

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
        }

        public PanoramicAodGestureCallback(Context context) {
            this.context = context;
        }

        @Override // com.android.systemui.keyguard.OplusBlackScreenGestureCallback
        public Rect getCallbackRect() {
            return rect;
        }

        @Override // com.android.systemui.keyguard.OplusBlackScreenGestureCallback
        public final boolean isEnable() {
            return SmoothTransitionController.Companion.isPanoramicAodEnable(this.context);
        }

        @Override // com.android.systemui.keyguard.OplusBlackScreenGestureCallback
        public final boolean isSupportGesture(int i) {
            return i == 16 || i == 23;
        }

        @Override // com.android.systemui.keyguard.OplusBlackScreenGestureCallback
        public void onClick(OplusBlackScreenGestureEvent oplusBlackScreenGestureEvent) {
            PowerManager powerManager;
            OplusKeyguardDependencyEx oplusKeyguardDependencyEx = (OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class);
            PowerManager.WakeLock wakeLockNewWakeLock = null;
            if (oplusKeyguardDependencyEx.getOplusDoubleClickSleep().isProximityNear()) {
                LogUtil.i$default(LogUtil.TAG_AOD, TAG, "onClick, proximity near!", null, 8);
                return;
            }
            if (oplusKeyguardDependencyEx.getOplusBlackScreenGestureControll().isScreenOn()) {
                LogUtil.i$default(LogUtil.TAG_AOD, TAG, "onClick, is screen on!", null, 8);
                return;
            }
            if (!AODDisplayUtil.getInstance(this.context).isPanoramicProcessType() || !AodData.getInstance(this.context).mAodIsInShow) {
                LogUtil.i$default(LogUtil.TAG_AOD, TAG, "onClick, panoramic aod is not showing", null, 8);
                return;
            }
            LogUtil.i$default(LogUtil.TAG_AOD, TAG, "onClick, wake up while panoramic aod is showing", null, 8);
            PanoramicAodGestureController$PanoramicAodGestureCallback$onClick$1 panoramicAodGestureController$PanoramicAodGestureCallback$onClick$1 = new PanoramicAodGestureController$PanoramicAodGestureCallback$onClick$1();
            panoramicAodGestureController$PanoramicAodGestureCallback$onClick$1.this$0 = this;
            VarHandle.storeStoreFence();
            AodThreadUtil.runOnWorkThread(panoramicAodGestureController$PanoramicAodGestureCallback$onClick$1);
            PanoramicAodGestureController panoramicAodGestureController = PanoramicAodGestureController.instance;
            if (panoramicAodGestureController != null && (powerManager = panoramicAodGestureController.powerManager) != null) {
                wakeLockNewWakeLock = powerManager.newWakeLock(805306394, OplusKeyguardViewMediatorExImpl.REQUEST_COMMAND_SINGLE_TAP_ON_PANORAMIC);
            }
            if (wakeLockNewWakeLock != null) {
                wakeLockNewWakeLock.acquire(5000L);
            }
            if (wakeLockNewWakeLock != null) {
                wakeLockNewWakeLock.release();
            }
        }

        @Override // com.android.systemui.keyguard.OplusBlackScreenGestureCallback
        public void onDoubleClick(OplusBlackScreenGestureEvent oplusBlackScreenGestureEvent) {
        }

        @Override // com.android.systemui.keyguard.OplusBlackScreenGestureCallback
        public void onSwipeUp(OplusBlackScreenGestureEvent oplusBlackScreenGestureEvent) {
            PowerManager powerManager;
            LogUtil.i$default(LogUtil.TAG_AOD, TAG, "onSwipeUp, event = " + oplusBlackScreenGestureEvent, null, 8);
            OplusKeyguardDependencyEx oplusKeyguardDependencyEx = (OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class);
            if (oplusKeyguardDependencyEx.getOplusDoubleClickSleep().isProximityNear()) {
                LogUtil.i$default(LogUtil.TAG_AOD, TAG, "onSwipeUp, proximity near!", null, 8);
                return;
            }
            if (oplusKeyguardDependencyEx.getOplusBlackScreenGestureControll().isScreenOn()) {
                LogUtil.i$default(LogUtil.TAG_AOD, TAG, "onSwipeUp, is screen on!", null, 8);
                return;
            }
            if (!AODDisplayUtil.getInstance(this.context).isPanoramicProcessType() || !AodData.getInstance(this.context).mAodIsInShow) {
                LogUtil.i$default(LogUtil.TAG_AOD, TAG, "onSwipeUp, panoramic aod is not showing", null, 8);
                return;
            }
            PanoramicAodGestureController.Companion.setRequestKeyguardByPanoramicSwipeUp(true);
            PanoramicAodGestureController panoramicAodGestureController = PanoramicAodGestureController.instance;
            PowerManager.WakeLock wakeLockNewWakeLock = (panoramicAodGestureController == null || (powerManager = panoramicAodGestureController.powerManager) == null) ? null : powerManager.newWakeLock(805306394, OplusKeyguardViewMediatorExImpl.REQUEST_COMMAND_SWIPE_UP_ON_PANORAMIC);
            if (wakeLockNewWakeLock != null) {
                wakeLockNewWakeLock.acquire(5000L);
            }
            if (wakeLockNewWakeLock != null) {
                wakeLockNewWakeLock.release();
            }
            ((KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class)).setWakeupReason(OplusKeyguardViewMediatorExImpl.REQUEST_COMMAND_SWIPE_UP_ON_PANORAMIC);
            try {
                new OplusWindowManager().requestKeyguard(PanoramicAodGestureController.REQUEST_COMMAND_UNLOCK_OR_SHOW_SECURITY);
            } catch (RemoteException e) {
                LogUtil.w$default(LogUtil.TAG_AOD, TAG, FileProvider$$ExternalSyntheticOutline0.m("onSwipeUp unlockOrShowSecurity error: ", e.getMessage()), null, 8);
            }
        }
    }

    public PanoramicAodGestureController(Context context) {
        this.context = context;
        Object systemService = context.getSystemService("power");
        this.powerManager = systemService instanceof PowerManager ? (PowerManager) systemService : null;
    }

    public static final PanoramicAodGestureController getInstance(Context context) {
        return Companion.getInstance(context);
    }

    public final void registerPanoramicAodGestureMonitor(boolean z) {
        if (!AODDisplayUtil.getInstance(this.context).isPanoramicProcessType()) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                Log.d("SystemUi--Aod", "PanoramicAodGestureController-->registerPanoramicAodGestureMonitor, not panoramic aod");
                return;
            }
            return;
        }
        if (SmoothTransitionController.Companion.getInstance(this.context).isSupportPanoramicAllDay && AodData.getInstance(this.context).mAodOptionsMgr.isCurrentAodEnableTimeOpen() && !CommonUtils.checkInDuration(this.context)) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                Log.d("SystemUi--Aod", "PanoramicAodGestureController-->registerPanoramicAodGestureMonitor, not in duration");
                return;
            }
            return;
        }
        if (this.hasRegistered && !z) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                Log.d("SystemUi--Aod", "PanoramicAodGestureController-->registerPanoramicAodGestureMonitor, has registered!");
                return;
            }
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("registerPanoramicAodGestureMonitor, refreshConfig=", "PanoramicAodGestureController-->", "SystemUi--Aod", z);
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
            Log.d("SystemUi--Aod", "PanoramicAodGestureController-->registerBlackScreenGestureCallback!");
        }
        OplusBlackScreenGestureControllEx oplusBlackScreenGestureControll = ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBlackScreenGestureControll();
        if (this.panoramicAodGestureCallback == null) {
            PanoramicAodGestureCallback panoramicAodGestureCallback = new PanoramicAodGestureCallback(this.context);
            this.panoramicAodGestureCallback = panoramicAodGestureCallback;
            oplusBlackScreenGestureControll.registerBlackScreenGestureCallback(panoramicAodGestureCallback);
        }
        oplusBlackScreenGestureControll.requestGestureMode(16, "registerPanoramicAodGestureMonitor");
        oplusBlackScreenGestureControll.requestGestureMode(23, "registerPanoramicAodGestureMonitor");
        this.hasRegistered = true;
    }

    public final void unregisterPanoramicAodGestureMonitor() {
        if (!AODDisplayUtil.getInstance(this.context).isPanoramicProcessType()) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                Log.d("SystemUi--Aod", "PanoramicAodGestureController-->unregisterPanoramicAodGestureMonitor, not panoramic aod");
                return;
            }
            return;
        }
        if (!this.hasRegistered) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
                Log.d("SystemUi--Aod", "PanoramicAodGestureController-->unregisterPanoramicAodGestureMonitor, not registered!");
                return;
            }
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
            Log.d("SystemUi--Aod", "PanoramicAodGestureController-->unregisterPanoramicAodGestureMonitor!");
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_AOD)) {
            Log.d("SystemUi--Aod", "PanoramicAodGestureController-->unregisterBlackScreenGestureCallback!");
        }
        OplusBlackScreenGestureControllEx oplusBlackScreenGestureControll = ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBlackScreenGestureControll();
        PanoramicAodGestureCallback panoramicAodGestureCallback = this.panoramicAodGestureCallback;
        if (panoramicAodGestureCallback != null) {
            oplusBlackScreenGestureControll.unregisterBlackScreenGestureCallback(panoramicAodGestureCallback);
            this.panoramicAodGestureCallback = null;
        }
        this.hasRegistered = false;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final AtomicBoolean getBlurGone() {
            return PanoramicAodGestureController.blurGone;
        }

        public final PanoramicAodGestureController getInstance(Context context) {
            PanoramicAodGestureController panoramicAodGestureController;
            PanoramicAodGestureController panoramicAodGestureController2 = PanoramicAodGestureController.instance;
            if (panoramicAodGestureController2 != null) {
                return panoramicAodGestureController2;
            }
            synchronized (this) {
                panoramicAodGestureController = PanoramicAodGestureController.instance;
                if (panoramicAodGestureController == null) {
                    panoramicAodGestureController = new PanoramicAodGestureController(context);
                    PanoramicAodGestureController.instance = panoramicAodGestureController;
                }
            }
            return panoramicAodGestureController;
        }

        public final AtomicBoolean getRequestKeyguardByPanoramicSwipeUp() {
            return PanoramicAodGestureController.requestKeyguardByPanoramicSwipeUp;
        }

        public final void setBlurGone(boolean z) {
            getBlurGone().set(z);
        }

        public final void setRequestKeyguardByPanoramicSwipeUp(boolean z) {
            getRequestKeyguardByPanoramicSwipeUp().set(z);
        }

        public final void setBlurGone(AtomicBoolean atomicBoolean) {
            PanoramicAodGestureController.blurGone = atomicBoolean;
        }

        public final void setRequestKeyguardByPanoramicSwipeUp(AtomicBoolean atomicBoolean) {
            PanoramicAodGestureController.requestKeyguardByPanoramicSwipeUp = atomicBoolean;
        }
    }
}
