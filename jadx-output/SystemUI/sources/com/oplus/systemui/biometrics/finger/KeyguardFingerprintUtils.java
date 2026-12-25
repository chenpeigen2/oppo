package com.oplus.systemui.biometrics.finger;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemProperties;
import android.provider.Settings;
import android.util.Log;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import com.android.keyguard.base.OplusKeyguardCtrl$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.anim.transition.OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionRepositoryImpl$callbackEvents$1$1$$ExternalSyntheticOutline0;
import com.oplus.keyguard.KeyguardVFXController;
import com.oplus.onehanded.OneHandedConstant;
import com.oplus.systemui.aod.display.AODDisplayUtil;
import com.oplus.systemui.keyguard.helper.ScreenResolutionHelper;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.concurrency.OplusThreadFactoryImpl;
import com.oplusos.systemui.common.feature.AodFeatureOption;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import com.oplusos.systemui.common.sched.OplusSysUiSchedMgr;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class KeyguardFingerprintUtils {
    private static final String DEBUG_SYS_PROP_FINGERPRINT_ICON_HEIGHT_TYPE = "debug.fingerprint.height.type";
    private static final String FP_ICON_MARGIN_BOTTOM_KEY = "fingerprint_icon_margin_bottom";
    private static final String FP_PRESSED_ICON_SIZE_KEY = "fingerprint_pressed_icon_size";
    public static final String TAG = "KeyguardFingerprintUtils";
    private static final String UI_UPDATE_THREAD_NAME = "OnScreenFingerprint OpticalUIUpdateThread";
    private static final String WORKER_THREAD_NAME = "OnScreenFingerprint WorkerThread";
    public static long fadeOutAnimTime;
    public static boolean isInit;
    private static Handler opticalUiUpdateHandler;
    private static HandlerThread opticalUiUpdateThread;
    private static Handler workHandler;
    private static HandlerThread workThread;
    public static final KeyguardFingerprintUtils INSTANCE = new KeyguardFingerprintUtils();
    public static final boolean IS_RELEASE_VERSION = SystemProperties.getBoolean("ro.build.release_type", false);
    public static int iconMarginBottom = 278;
    public static int iconMarginBottomProp = 278;
    public static int pressedIconSize = 196;
    public static int pressedIconSizeProp = 196;
    public static int animIconSize = OneHandedConstant.DEFAULT_SCREEN_WIDTH;
    public static int gestureHotAreaHeight = 230;
    public static float zoomOut = 1.0f;
    public static int iconMarginBottomSettingsRecord = -1;
    public static int pressedIconSizeSettingsRecord = -1;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.biometrics.finger.KeyguardFingerprintUtils$initNavigationBarAdjust$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ Context $context;

        @Override // java.lang.Runnable
        public final void run() {
            int stableDisplayWidth = ScreenResolutionHelper.Companion.getInstance(this.$context).getStableDisplayWidth();
            if (stableDisplayWidth > 1080) {
                KeyguardFingerprintUtils.INSTANCE.setGestureHotAreaHeight((int) ((stableDisplayWidth / 1080.0f) * 230.0f));
            }
        }
    }

    static {
        OplusThreadFactoryImpl oplusThreadFactoryImpl = OplusThreadFactoryImpl.INSTANCE;
        HandlerThread handlerThreadBuildNewThread = oplusThreadFactoryImpl.buildNewThread(WORKER_THREAD_NAME, 10);
        workThread = handlerThreadBuildNewThread;
        if (handlerThreadBuildNewThread != null) {
            workHandler = new Handler(handlerThreadBuildNewThread.getLooper());
            OplusSysUiSchedMgr.Companion.getInstance().reportKeyThread(WORKER_THREAD_NAME, handlerThreadBuildNewThread.getThreadId(), OplusSysUiSchedMgr.UafSceneEvent.FINGERPRINT_UNLOCK, true);
        }
        HandlerThread handlerThreadBuildNewThread2 = oplusThreadFactoryImpl.buildNewThread(UI_UPDATE_THREAD_NAME, 10);
        opticalUiUpdateThread = handlerThreadBuildNewThread2;
        if (handlerThreadBuildNewThread2 != null) {
            opticalUiUpdateHandler = new Handler(handlerThreadBuildNewThread2.getLooper());
            OplusSysUiSchedMgr.Companion.getInstance().reportKeyThread(UI_UPDATE_THREAD_NAME, handlerThreadBuildNewThread2.getThreadId(), OplusSysUiSchedMgr.UafSceneEvent.FINGERPRINT_UNLOCK, true);
        }
    }

    public static final void calculateFpIconSizeParams(Context context) {
        if (context == null) {
            return;
        }
        ScreenResolutionHelper.Companion companion = ScreenResolutionHelper.Companion;
        int stableDisplayWidth = companion.getInstance(context).getStableDisplayWidth();
        int baseDisplayWidth = companion.getInstance(context).getBaseDisplayWidth();
        zoomOut = 1.0f;
        OplusKeyguardCtrl$$ExternalSyntheticOutline0.m("updateFpIconSize stableWidth = ", stableDisplayWidth, baseDisplayWidth, " baseWidth=", TAG);
        if (!IS_RELEASE_VERSION) {
            int i = SystemProperties.getInt(DEBUG_SYS_PROP_FINGERPRINT_ICON_HEIGHT_TYPE, 0);
            if (i == 1) {
                iconMarginBottomProp = 815;
                pressedIconSizeProp = 221;
            } else if (i == 2) {
                iconMarginBottomProp = 276;
                pressedIconSizeProp = 199;
            } else if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                MobileConnectionRepositoryImpl$callbackEvents$1$1$$ExternalSyntheticOutline0.m(i, "Debug unknown fingerprint icon height type: ", ", no update", "KeyguardFingerprintUtils-->", "SystemUi--Keyguard");
            }
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                MobileInputLogger$$ExternalSyntheticOutline0.m(pressedIconSizeProp, "KeyguardFingerprintUtils-->", "SystemUi--Keyguard", FloatList$$ExternalSyntheticOutline0.m("Debug fingerprint icon height type: ", i, iconMarginBottomProp, ", iconMarginBottomProp:", ", pressedIconSizeProp:"));
            }
        }
        if (stableDisplayWidth > 1080) {
            if (stableDisplayWidth <= baseDisplayWidth) {
                KgdLogUtil.i(TAG, "2k in 2k -> do nothing");
                pressedIconSize = pressedIconSizeProp;
                iconMarginBottom = iconMarginBottomProp;
                animIconSize = baseDisplayWidth;
                zoomOut = baseDisplayWidth / 1080.0f;
                return;
            }
            float f = baseDisplayWidth / stableDisplayWidth;
            KgdLogUtil.i(TAG, " zoom = " + f + " 1080P in 2k -> zoomIn");
            pressedIconSize = (int) (((float) pressedIconSizeProp) * f);
            iconMarginBottom = (int) (((float) iconMarginBottomProp) * f);
            animIconSize = OneHandedConstant.DEFAULT_SCREEN_WIDTH;
            return;
        }
        if (stableDisplayWidth == 0 || stableDisplayWidth <= baseDisplayWidth) {
            KgdLogUtil.i(TAG, "take 1080P as default");
            animIconSize = OneHandedConstant.DEFAULT_SCREEN_WIDTH;
            pressedIconSize = pressedIconSizeProp;
            iconMarginBottom = iconMarginBottomProp;
            return;
        }
        float f2 = baseDisplayWidth;
        float f3 = f2 / stableDisplayWidth;
        KgdLogUtil.i(TAG, " zoom = " + f3 + " 720p in 1080p -> zoomIn");
        pressedIconSize = (int) (((float) pressedIconSizeProp) * f3);
        iconMarginBottom = (int) (((float) iconMarginBottomProp) * f3);
        animIconSize = baseDisplayWidth;
        zoomOut = f2 / 1080.0f;
    }

    public static final int getDreamingDelay(Context context) {
        AodFeatureOption.INSTANCE.getClass();
        if (AodFeatureOption.isSupportRamLessAod()) {
            return 0;
        }
        if ((AODDisplayUtil.getInstance(context).isPanoramicProcessType() && !AODDisplayUtil.getInstance(context).isNoneLocalHbmPanoramicTypeHasMask()) || AODDisplayUtil.getInstance(context).isOffWhileDreaming()) {
            return 0;
        }
        KeyguardVFXController.Companion.getInstance(context).getClass();
        if (KeyguardVFXController.shouldDisableSOAVFX()) {
            AODDisplayUtil aODDisplayUtil = AODDisplayUtil.getInstance(context);
            if (aODDisplayUtil.mAODProcessType == -1 || aODDisplayUtil.mAODProcessType == -2) {
                return 0;
            }
        }
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isPlatformMTK()) {
            return 500;
        }
        KeyguardFeatureOption.INSTANCE.getClass();
        KeyguardFeatureOption.isTpProximitySensor();
        return 500;
    }

    public static final int getIconLocationProp() {
        return iconMarginBottomProp;
    }

    public static final Handler getWorkerHandler() {
        return workHandler;
    }

    public static final HandlerThread getWorkerThread() {
        return workThread;
    }

    public static final void initFingerSizeProp() {
        if (isInit) {
            return;
        }
        try {
            String str = SystemProperties.get("persist.vendor.fingerprint.optical.iconsize");
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "KeyguardFingerprintUtils-->".concat("iconsize =" + str));
            }
            pressedIconSizeProp = Integer.parseInt(str);
        } catch (Exception e) {
            KgdLogUtil.e(TAG, "get iconsize exception : " + e.getStackTrace());
            pressedIconSizeProp = 196;
        }
        try {
            String str2 = SystemProperties.get("persist.vendor.fingerprint.optical.iconlocation");
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "KeyguardFingerprintUtils-->".concat("icon-loc=" + str2));
            }
            iconMarginBottomProp = Integer.parseInt(str2);
        } catch (Exception e2) {
            OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0.m("get icon-loc exception : ", e2.getMessage(), TAG);
        }
        isInit = true;
        OplusKeyguardCtrl$$ExternalSyntheticOutline0.m("loadDefaultProp: marginBottomProp= ", iconMarginBottomProp, pressedIconSizeProp, ", pressedIconSizeProp= ", TAG);
    }

    public static final void initFpIconInfoSettings(Context context) {
        if (context == null) {
            return;
        }
        initFingerSizeProp();
        calculateFpIconSizeParams(context);
        if (pressedIconSizeSettingsRecord != pressedIconSize) {
            Settings.Secure.putIntForUser(context.getContentResolver(), FP_PRESSED_ICON_SIZE_KEY, pressedIconSize, 0);
            pressedIconSizeSettingsRecord = pressedIconSize;
        }
        if (iconMarginBottomSettingsRecord != iconMarginBottom) {
            Settings.Secure.putIntForUser(context.getContentResolver(), FP_ICON_MARGIN_BOTTOM_KEY, iconMarginBottom, 0);
            iconMarginBottomSettingsRecord = iconMarginBottom;
        }
    }

    public static final void initNavigationBarAdjust(Context context) {
        Handler handler;
        if (context == null || (handler = workHandler) == null) {
            return;
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$context = context;
        VarHandle.storeStoreFence();
        handler.post(anonymousClass1);
    }

    public static final void runOnWorkThread(Runnable runnable) {
        Looper looperMyLooper = Looper.myLooper();
        Handler handler = workHandler;
        if (Intrinsics.areEqual(looperMyLooper, handler != null ? handler.getLooper() : null)) {
            runnable.run();
            return;
        }
        Handler handler2 = workHandler;
        if (handler2 != null) {
            handler2.post(runnable);
        }
    }

    public static final void updateOpticalUI(Runnable runnable) {
        Looper looperMyLooper = Looper.myLooper();
        Handler handler = opticalUiUpdateHandler;
        if (Intrinsics.areEqual(looperMyLooper, handler != null ? handler.getLooper() : null)) {
            runnable.run();
            return;
        }
        Handler handler2 = opticalUiUpdateHandler;
        if (handler2 != null) {
            handler2.post(runnable);
        }
    }

    public final int getAnimIconSize() {
        return animIconSize;
    }

    public final long getFadeOutAnimTime() {
        return fadeOutAnimTime;
    }

    public final int getGestureHotAreaHeight() {
        return gestureHotAreaHeight;
    }

    public final int getIconMarginBottom() {
        return iconMarginBottom;
    }

    public final int getIconMarginBottomProp() {
        return iconMarginBottomProp;
    }

    public final Handler getOpticalUiUpdateHandler() {
        return opticalUiUpdateHandler;
    }

    public final HandlerThread getOpticalUiUpdateThread() {
        return opticalUiUpdateThread;
    }

    public final int getPressedIconSize() {
        return pressedIconSize;
    }

    public final int getPressedIconSizeProp() {
        return pressedIconSizeProp;
    }

    public final Handler getWorkHandler() {
        return workHandler;
    }

    public final HandlerThread getWorkThread() {
        return workThread;
    }

    public final float getZoomOut() {
        return zoomOut;
    }

    public final void setAnimIconSize(int i) {
        animIconSize = i;
    }

    public final void setFadeOutAnimTime(long j) {
        fadeOutAnimTime = j;
    }

    public final void setGestureHotAreaHeight(int i) {
        gestureHotAreaHeight = i;
    }

    public final void setIconMarginBottom(int i) {
        iconMarginBottom = i;
    }

    public final void setIconMarginBottomProp(int i) {
        iconMarginBottomProp = i;
    }

    public final void setInit(boolean z) {
        isInit = z;
    }

    public final void setOpticalUiUpdateHandler(Handler handler) {
        opticalUiUpdateHandler = handler;
    }

    public final void setOpticalUiUpdateThread(HandlerThread handlerThread) {
        opticalUiUpdateThread = handlerThread;
    }

    public final void setPressedIconSize(int i) {
        pressedIconSize = i;
    }

    public final void setPressedIconSizeProp(int i) {
        pressedIconSizeProp = i;
    }

    public final void setWorkHandler(Handler handler) {
        workHandler = handler;
    }

    public final void setWorkThread(HandlerThread handlerThread) {
        workThread = handlerThread;
    }

    public final void setZoomOut(float f) {
        zoomOut = f;
    }
}
