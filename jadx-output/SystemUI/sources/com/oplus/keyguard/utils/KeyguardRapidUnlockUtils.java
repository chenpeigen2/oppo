package com.oplus.keyguard.utils;

import android.content.Context;
import android.os.Debug;
import android.os.Handler;
import android.os.SystemProperties;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.view.SurfaceControl;
import android.view.SyncRtSurfaceTransactionApplier;
import android.view.View;
import android.view.ViewRootImpl;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.settingslib.utils.ThreadUtils;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.android.systemui.keyguard.KeyguardViewMediator;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.OlockStateUtil$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.oplus.channel.client.data.Action;
import com.oplus.charge.viewmodel.OplusChargeAnimController$$ExternalSyntheticOutline0;
import com.oplus.keyguard.KeyguardVFXController;
import com.oplus.keyguard.KeyguardVFXController$$ExternalSyntheticOutline0;
import com.oplus.keyguard.OplusKeyguardUnlockAnimationControllerExImpl;
import com.oplus.keyguard.OplusPowerBlockController;
import com.oplus.keyguard.OplusPowerBlockController$resumeActivityListener$1;
import com.oplus.keyguard.OplusPowerBlockController$resumeActivityListener$1$onResumeActivityStatusUpdate$1;
import com.oplus.systemui.aod.aodclock.constant.AodData;
import com.oplus.systemui.aod.aodclock.util.CommonUtils;
import com.oplus.systemui.aod.common.AodManager;
import com.oplus.systemui.aod.display.AODDisplayUtil;
import com.oplus.systemui.aod.display.SmoothTransitionController;
import com.oplus.systemui.biometrics.finger.FingerPrintTimeStat;
import com.oplus.systemui.biometrics.finger.FingerSwitchHelper;
import com.oplus.systemui.keyguard.OplusKeyguardViewMediatorExImpl;
import com.oplusos.keyguard.statistic.UnlockTimeStat;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class KeyguardRapidUnlockUtils {
    private static final String APPLY_VISIBILITY_HIDE = "applyVisibility_hide";
    public static final Companion Companion = new Companion();
    private static final String DEBUG_SYSTEMUI_KEYGUARDRAPIDUNLOCK = "debug.systemui.keyguardrapidunlock";
    public static final String FPP_LAYER_NAME = "OnScreenFingerprintPressedIcon";
    public static final String FP_LAYER_NAME = "OnScreenFingerprintIcon";
    public static final String HANDLE_START_KEYGUARD_EXIT = "handleStartKeyguardExitAnimation";
    public static final String KEYGUARD_HANDLE_SHOW_REASON = "handleShow";
    public static final String KEYGUARD_LAYER_NAME = "NotificationShade";
    private static final String REASON_LANDSCAPE_AOD_RAPID_UNLOCK = "landscape_aod_rapid_unlock";
    private static final String REASON_SEPARATE_QS_ON_TRACKING_STARTED = "separate qs onTrackingStarted";
    private static final String REASON_SHADE_VISIBLE = "shade_visible";
    private static final String RESHOW = "reshow";
    private static final String SCREEN_OF = "screen off";
    private static final String WALLPAPER_PERSONAL_ACTIVITY = "com.oplus.wallpapers.personal.PersonalActivity";
    private static final String WALLPAPER_THEME_EDIT_ACTIVITY = "com.oplus.wallpapers.themes.edit.ThemeEditActivity";
    public static volatile boolean fpComposed;
    public static volatile boolean fppComposed;
    private static KeyguardRapidUnlockUtils instance;
    public static volatile boolean keyguardComposed;
    public static volatile boolean keyguardComposedWithGaussFlag;
    public int appSwitchRegisterRetryCount;
    private Runnable appSwitchRegisterRunnable;
    public volatile boolean cachedLandscapeAodShadeHideAllowed;
    private Context context;
    public volatile boolean hasFinishWakingUp;
    public volatile boolean hasResume;
    public boolean isNeedHide;
    public boolean isPanoramicAodFpUnlock;
    public volatile boolean isPanoramicAodGestureUnlock;
    public volatile long lastKeyguardExitFinishedTime;
    private final Runnable reshowRunnable;
    private final WakefulnessLifecycle.Observer wakefulnessObserver;
    private final KeyguardRapidUnlockUtils$wallpaperPersonalizationSwitchObserver$1 wallpaperPersonalizationSwitchObserver;
    private volatile String wallpaperPersonalizationTopActivity;
    private final KeyguardUpdateMonitor updateMonitor = (KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class);
    private final ArrayList<IKeyguardExitCallback> keyguardExitCallbacks = new ArrayList<>();
    private final ArrayList<IResumeActivityStatusListener> resumeActivityListeners = new ArrayList<>();
    public final boolean isDebugLog = SystemProperties.getBoolean(DEBUG_SYSTEMUI_KEYGUARDRAPIDUNLOCK, false);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static void setVisibilityBySurfaceControl(View view, boolean z, String str, String str2) {
            String strM = FileProvider$$ExternalSyntheticOutline0.m(z ? "show " : "hide ", str);
            if (view == null) {
                KgdLogUtil.w("KeyguardRapidUnlockUtils", "setVisibilityBySurfaceControl view is null, want ".concat(strM));
                return;
            }
            ViewRootImpl viewRootImpl = view.getViewRootImpl();
            if (viewRootImpl == null) {
                KgdLogUtil.w("KeyguardRapidUnlockUtils", "setVisibilityBySurfaceControl viewRoot is null, want ".concat(strM));
                return;
            }
            SurfaceControl surfaceControl = viewRootImpl.getSurfaceControl();
            if (surfaceControl == null || !surfaceControl.isValid()) {
                KgdLogUtil.w("KeyguardRapidUnlockUtils", "setVisibilityBySurfaceControl surface is not valid, want ".concat(strM));
                return;
            }
            KgdLogUtil.i("KeyguardRapidUnlockUtils", "setVisibilityBySurfaceControl isShow: " + z + ", view: " + view + "， reason: " + str2);
            SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
            if (z) {
                if (Intrinsics.areEqual(str, KeyguardRapidUnlockUtils.KEYGUARD_LAYER_NAME)) {
                    transaction.setAlpha(surfaceControl, 1.0f);
                }
                transaction.show(surfaceControl);
            } else {
                transaction.hide(surfaceControl);
            }
            if (!z || (!Intrinsics.areEqual(str2, KeyguardRapidUnlockUtils.REASON_SHADE_VISIBLE) && !Intrinsics.areEqual(str2, KeyguardRapidUnlockUtils.REASON_SEPARATE_QS_ON_TRACKING_STARTED))) {
                transaction.apply();
                return;
            }
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("setVisibilityBySurfaceControl, scheduleApply for ", str2, "KeyguardRapidUnlockUtils-->", "SystemUi--Keyguard");
            }
            SyncRtSurfaceTransactionApplier.SurfaceParams.Builder builder = new SyncRtSurfaceTransactionApplier.SurfaceParams.Builder(surfaceControl);
            builder.withVisibility(true);
            new SyncRtSurfaceTransactionApplier(view).scheduleApply(new SyncRtSurfaceTransactionApplier.SurfaceParams[]{builder.build()});
        }

        public final void checkNotificationShadeSurface(View view, boolean z) {
            if (view == null) {
                KgdLogUtil.w("KeyguardRapidUnlockUtils", "checkNotificationShadeSurface view is null");
                return;
            }
            if (!view.isAttachedToWindow()) {
                KgdLogUtil.w("KeyguardRapidUnlockUtils", "checkNotificationShadeSurface view is not attached");
                return;
            }
            if (view.getVisibility() != 0) {
                KgdLogUtil.w("KeyguardRapidUnlockUtils", "checkNotificationShadeSurface view is not visible");
                return;
            }
            if (z) {
                KgdLogUtil.w("KeyguardRapidUnlockUtils", "checkNotificationShadeSurface isAnimatingBetweenKeyguardAndSurfaceBehind");
                return;
            }
            if (getInstance().shouldHideShadeForLandscapeAodUnlock(view.getContext())) {
                KgdLogUtil.i("KeyguardRapidUnlockUtils", "checkNotificationShadeSurface skip force show, landscape aod rapid unlock");
                return;
            }
            KgdLogUtil.i("KeyguardRapidUnlockUtils", "checkNotificationShadeSurface force show again, sKeyguardComposed " + getKeyguardComposed() + ",view alpha:" + view.getAlpha());
            KeyguardUpdateMonitor keyguardUpdateMonitor = getInstance().updateMonitor;
            if (keyguardUpdateMonitor != null && keyguardUpdateMonitor.isKeyguardVisible$1() && view.getAlpha() == 0.0f) {
                view.setAlpha(1.0f);
                KgdLogUtil.i("KeyguardRapidUnlockUtils", "checkNotificationShadeSurface view alpha is error, we reset it to 1f");
            }
            if (getKeyguardComposed()) {
                setVisibilityBySurfaceControl(view, true, KeyguardRapidUnlockUtils.KEYGUARD_LAYER_NAME, null);
            }
        }

        public final KeyguardRapidUnlockUtils getInstance() {
            KeyguardRapidUnlockUtils keyguardRapidUnlockUtils = KeyguardRapidUnlockUtils.instance;
            if (keyguardRapidUnlockUtils != null) {
                return keyguardRapidUnlockUtils;
            }
            KeyguardRapidUnlockUtils keyguardRapidUnlockUtils2 = new KeyguardRapidUnlockUtils();
            KeyguardRapidUnlockUtils.instance = keyguardRapidUnlockUtils2;
            return keyguardRapidUnlockUtils2;
        }

        public final boolean getKeyguardComposed() {
            return KeyguardRapidUnlockUtils.keyguardComposed;
        }

        public final boolean getKeyguardComposedWithGaussFlag() {
            return KeyguardRapidUnlockUtils.keyguardComposedWithGaussFlag;
        }

        public final void hideShadeForLandscapeAodUnlockIfNeeded(Context context) {
            if (getInstance().shouldHideShadeForLandscapeAodUnlock(context)) {
                OplusLockIconView$$ExternalSyntheticOutline0.m5137m("hideShadeForLandscapeAodUnlock hide shade, keyguardComposed=", "KeyguardRapidUnlockUtils", KeyguardRapidUnlockUtils.keyguardComposed);
                KeyguardRapidUnlockUtils.Companion.talkToSurfaceFlingerForLayer(KeyguardRapidUnlockUtils.KEYGUARD_LAYER_NAME, false, KeyguardRapidUnlockUtils.REASON_LANDSCAPE_AOD_RAPID_UNLOCK);
            }
        }

        public final void setKeyguardComposed(boolean z) {
            KeyguardRapidUnlockUtils.keyguardComposed = z;
        }

        public final void setKeyguardComposedWithGaussFlag(boolean z) {
            KeyguardRapidUnlockUtils.keyguardComposedWithGaussFlag = z;
        }

        /* JADX WARN: Removed duplicated region for block: B:51:0x00d6 A[Catch: all -> 0x003d, TryCatch #0 {all -> 0x003d, blocks: (B:4:0x0004, B:31:0x006c, B:11:0x0018, B:14:0x0021, B:18:0x0027, B:49:0x00be, B:51:0x00d6, B:54:0x00df, B:55:0x00e3, B:21:0x0040, B:24:0x0049, B:28:0x004f, B:29:0x0064, B:34:0x0084, B:38:0x008c, B:40:0x0099, B:45:0x00a6, B:48:0x00ad), top: B:60:0x0004 }] */
        /* JADX WARN: Removed duplicated region for block: B:55:0x00e3 A[Catch: all -> 0x003d, TRY_LEAVE, TryCatch #0 {all -> 0x003d, blocks: (B:4:0x0004, B:31:0x006c, B:11:0x0018, B:14:0x0021, B:18:0x0027, B:49:0x00be, B:51:0x00d6, B:54:0x00df, B:55:0x00e3, B:21:0x0040, B:24:0x0049, B:28:0x004f, B:29:0x0064, B:34:0x0084, B:38:0x008c, B:40:0x0099, B:45:0x00a6, B:48:0x00ad), top: B:60:0x0004 }] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final synchronized void talkToSurfaceFlingerForLayer(java.lang.String r5, boolean r6, java.lang.String r7) {
            /*
                Method dump skipped, instructions count: 234
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.keyguard.utils.KeyguardRapidUnlockUtils.Companion.talkToSurfaceFlingerForLayer(java.lang.String, boolean, java.lang.String):void");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface IKeyguardExitCallback {
        void keyguardGoingAway(String str);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface IResumeActivityStatusListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.keyguard.utils.KeyguardRapidUnlockUtils$resumeActivityForBiometricsUnlock$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 implements Runnable {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        @Override // java.lang.Runnable
        public final void run() {
            KeyguardViewMediator keyguardViewMediator = ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusKeyguardViewMediatorEx().getKeyguardViewMediator();
            if (keyguardViewMediator != null) {
                keyguardViewMediator.customPlaySoundsForUnlock();
            }
        }
    }

    public KeyguardRapidUnlockUtils() {
        KeyguardRapidUnlockUtils$wakefulnessObserver$1 keyguardRapidUnlockUtils$wakefulnessObserver$1 = new KeyguardRapidUnlockUtils$wakefulnessObserver$1();
        keyguardRapidUnlockUtils$wakefulnessObserver$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.wakefulnessObserver = keyguardRapidUnlockUtils$wakefulnessObserver$1;
        this.reshowRunnable = KeyguardRapidUnlockUtils$reshowRunnable$1.INSTANCE;
        KeyguardRapidUnlockUtils$wallpaperPersonalizationSwitchObserver$1 keyguardRapidUnlockUtils$wallpaperPersonalizationSwitchObserver$1 = new KeyguardRapidUnlockUtils$wallpaperPersonalizationSwitchObserver$1();
        keyguardRapidUnlockUtils$wallpaperPersonalizationSwitchObserver$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.wallpaperPersonalizationSwitchObserver = keyguardRapidUnlockUtils$wallpaperPersonalizationSwitchObserver$1;
        ((WakefulnessLifecycle) Dependency.sDependency.getDependencyInner(WakefulnessLifecycle.class)).mObservers.add(keyguardRapidUnlockUtils$wakefulnessObserver$1);
    }

    public static boolean computePanoramicAodFpUnlock(Context context) {
        if (!AodData.getInstance(context).isPanoramicAodInShow()) {
            return false;
        }
        KeyguardFeatureOption.INSTANCE.getClass();
        return (KeyguardFeatureOption.isLocalHBM() || !KeyguardFeatureOption.isSupportOpticalFps()) && !AodManager.getInstance(context).shouldRapidUnlockWhilePanoramicAOD();
    }

    private final String getTopActivityForLog() {
        return this.wallpaperPersonalizationTopActivity;
    }

    public final void addKeyguardExitCallback(IKeyguardExitCallback iKeyguardExitCallback) {
        if (iKeyguardExitCallback == null || this.keyguardExitCallbacks.contains(iKeyguardExitCallback)) {
            return;
        }
        this.keyguardExitCallbacks.add(iKeyguardExitCallback);
    }

    public final void addResumeActivityListener(IResumeActivityStatusListener iResumeActivityStatusListener) {
        synchronized (this.resumeActivityListeners) {
            if (!this.resumeActivityListeners.contains(iResumeActivityStatusListener)) {
                this.resumeActivityListeners.add(iResumeActivityStatusListener);
            }
        }
    }

    public final void clearPanoramicAodFpUnlockIfAuthAbandoned(String str) {
        if (this.isPanoramicAodFpUnlock && !this.hasResume) {
            this.isPanoramicAodFpUnlock = false;
            KeyguardVFXController$$ExternalSyntheticOutline0.m("clearPanoramicAodFpUnlockIfAuthAbandoned reason=", str, "KeyguardRapidUnlockUtils");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void composeKeyguard(boolean r14, java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 267
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.keyguard.utils.KeyguardRapidUnlockUtils.composeKeyguard(boolean, java.lang.String):void");
    }

    public final void init(Context context) {
        this.context = context;
        if (context != null) {
            KeyguardRapidUnlockUtils$registerWallpaperPersonalizationSwitchObserver$1 keyguardRapidUnlockUtils$registerWallpaperPersonalizationSwitchObserver$1 = new KeyguardRapidUnlockUtils$registerWallpaperPersonalizationSwitchObserver$1(0);
            keyguardRapidUnlockUtils$registerWallpaperPersonalizationSwitchObserver$1.$context = context;
            keyguardRapidUnlockUtils$registerWallpaperPersonalizationSwitchObserver$1.this$0 = this;
            VarHandle.storeStoreFence();
            ThreadUtils.postOnBackgroundThread(keyguardRapidUnlockUtils$registerWallpaperPersonalizationSwitchObserver$1);
        }
    }

    public final void markPanoramicAodFpUnlockOnScreenOffAuth(Context context) {
        boolean zComputePanoramicAodFpUnlock = computePanoramicAodFpUnlock(context);
        if (zComputePanoramicAodFpUnlock) {
            this.isPanoramicAodFpUnlock = true;
        }
        OlockStateUtil$$ExternalSyntheticOutline0.m("markPanoramicAodFpUnlockOnScreenOffAuth panoramic=", " isPanoramicAodFpUnlock=", "KeyguardRapidUnlockUtils", zComputePanoramicAodFpUnlock, this.isPanoramicAodFpUnlock);
    }

    public final void refreshPanoramicAodFpUnlockIfNeeded(Context context, String str) {
        if (this.isPanoramicAodFpUnlock) {
            KgdLogUtil.i("KeyguardRapidUnlockUtils", "refreshPanoramicAodFpUnlock keep true, reason=".concat(str));
            return;
        }
        boolean zComputePanoramicAodFpUnlock = computePanoramicAodFpUnlock(context);
        this.isPanoramicAodFpUnlock = zComputePanoramicAodFpUnlock;
        KgdLogUtil.i("KeyguardRapidUnlockUtils", "refreshPanoramicAodFpUnlock reason=" + str + " isPanoramicAodFpUnlock=" + zComputePanoramicAodFpUnlock);
    }

    public final void resetRapidUnlocking() {
        if (this.isDebugLog) {
            KeyguardVFXController$$ExternalSyntheticOutline0.m("resetRapidUnlocking isNeedHide setFalse: ", Debug.getCallers(5), "KeyguardRapidUnlockUtils");
        }
        this.isNeedHide = false;
    }

    public final void resumeActivityForBiometricsUnlock(Context context, boolean z, int i) {
        if (this.hasResume == z) {
            if (z) {
                refreshPanoramicAodFpUnlockIfNeeded(context, "duplicateResume");
                return;
            }
            return;
        }
        int i2 = 0;
        if (!z) {
            this.hasResume = false;
            this.cachedLandscapeAodShadeHideAllowed = false;
        } else if (((KeyguardStateControllerImpl) ((KeyguardStateController) Dependency.sDependency.getDependencyInner(KeyguardStateController.class))).mShowing) {
            this.hasResume = true;
            boolean z2 = AodData.getInstance(context).mAodIsInShow;
            refreshPanoramicAodFpUnlockIfNeeded(context, Action.LIFE_CIRCLE_VALUE_RESUME);
            SmoothTransitionController.Companion companion = SmoothTransitionController.Companion;
            companion.getClass();
            boolean z3 = SmoothTransitionController.isScreenON && AODDisplayUtil.getInstance(context).getAODProcessType() == 2001 && !companion.getInstance(context).shouldWindowBeTransparent() && !this.hasFinishWakingUp;
            OplusChargeAnimController$$ExternalSyntheticOutline0.m("KeyguardRapidUnlockUtils", TextFieldImplKt$$ExternalSyntheticOutline0.m("resumeActivityForBiometricsUnlock hasFinishWakingUp=", " isPanoramicAodFpUnlock=", " isWorkShopDimmingFpUnlock=", this.hasFinishWakingUp, this.isPanoramicAodFpUnlock), z3);
            if (!this.hasFinishWakingUp && !this.isPanoramicAodFpUnlock && !z3) {
                KeyguardVFXController.Companion.getInstance(context).startVFXAnimation(KeyguardVFXController.ANIMATION_SOA, 0, 0, null, 4, new float[]{0.0f, 0.0f}, 0.0f, 0.0f);
                if (!((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusSwitchUserUtil().onUserSwitchingByFp()) {
                    if (!AODDisplayUtil.getInstance(context).isPanoramicProcessType() && i != 2) {
                        Handler.getMain().postDelayed(AnonymousClass1.INSTANCE, 0L);
                    }
                    FingerPrintTimeStat.Companion.getInstance(context).getClass();
                    FingerPrintTimeStat.mWakeupFromSleep = true;
                    if (UnlockTimeStat.Companion.getInstance(context) != null) {
                        UnlockTimeStat.mWakeupFromSleep = true;
                        int i3 = UnlockTimeStat.mUnlockType;
                        if (i3 == 2 || i3 == 5) {
                            UnlockTimeStat.mUnlockType = 1;
                        }
                    }
                    CommonUtils.notifyAodMode(context, 0, false);
                }
            }
            boolean z4 = !(i == 2 ? ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBiometricAuthController().isFaceGoingToSleep() : this.updateMonitor.mGoingToSleep) && (!((KeyguardStateControllerImpl) ((KeyguardStateController) Dependency.sDependency.getDependencyInner(KeyguardStateController.class))).mOccluded || AODDisplayUtil.getInstance(context).isPanoramicProcessType());
            FeatureOption.INSTANCE.getClass();
            this.cachedLandscapeAodShadeHideAllowed = FeatureOption.isDragonfly() && z4 && !OplusKeyguardUnlockAnimationControllerExImpl.Companion.isUnlockToLauncher() && z2;
            if (z4) {
                ArrayList<IKeyguardExitCallback> arrayList = this.keyguardExitCallbacks;
                int size = arrayList.size();
                int i4 = 0;
                while (i4 < size) {
                    IKeyguardExitCallback iKeyguardExitCallback = arrayList.get(i4);
                    i4++;
                    ((OplusKeyguardViewMediatorExImpl.C20431) iKeyguardExitCallback).keyguardGoingAway("BiometricsUnlock");
                }
            }
        } else {
            OplusLockIconView$$ExternalSyntheticOutline0.m5137m("resumeActivityForBiometricsUnlock after keyguardDone ", "KeyguardRapidUnlockUtils", this.hasResume);
        }
        synchronized (this.resumeActivityListeners) {
            ArrayList<IResumeActivityStatusListener> arrayList2 = this.resumeActivityListeners;
            int size2 = arrayList2.size();
            while (i2 < size2) {
                IResumeActivityStatusListener iResumeActivityStatusListener = arrayList2.get(i2);
                i2++;
                OplusPowerBlockController$resumeActivityListener$1 oplusPowerBlockController$resumeActivityListener$1 = (OplusPowerBlockController$resumeActivityListener$1) iResumeActivityStatusListener;
                oplusPowerBlockController$resumeActivityListener$1.getClass();
                OplusPowerBlockController oplusPowerBlockController = oplusPowerBlockController$resumeActivityListener$1.this$0;
                OplusPowerBlockController$resumeActivityListener$1$onResumeActivityStatusUpdate$1 oplusPowerBlockController$resumeActivityListener$1$onResumeActivityStatusUpdate$1 = new OplusPowerBlockController$resumeActivityListener$1$onResumeActivityStatusUpdate$1();
                oplusPowerBlockController$resumeActivityListener$1$onResumeActivityStatusUpdate$1.$resume = z;
                oplusPowerBlockController$resumeActivityListener$1$onResumeActivityStatusUpdate$1.this$0 = oplusPowerBlockController;
                VarHandle.storeStoreFence();
                SystemUIThreadUtil.runOnUiThreadAtFront(oplusPowerBlockController$resumeActivityListener$1$onResumeActivityStatusUpdate$1);
            }
        }
    }

    public final void setNeedHide(boolean z) {
        this.isNeedHide = z;
    }

    public final void setPanoramicAodGestureUnlock(boolean z) {
        this.isPanoramicAodGestureUnlock = z;
    }

    public final boolean shouldHideShadeForLandscapeAodUnlock(Context context) {
        if (!this.cachedLandscapeAodShadeHideAllowed) {
            return false;
        }
        AodData aodData = AodData.getInstance(context);
        return aodData.mAodOptionsMgr.isCurrentAodSwitchEnable() && !aodData.isPanoramicAodInShow() && !AodManager.getInstance(context).isPortraitWhilePowerOff() && FingerSwitchHelper.Companion.getInstance(context).isFingerprintUnlockEnterDesktop();
    }

    public final boolean unlockWithoutTransition() {
        KeyguardUpdateMonitor keyguardUpdateMonitor = this.updateMonitor;
        return !this.hasFinishWakingUp && ((keyguardUpdateMonitor != null && keyguardUpdateMonitor.mKeyguardGoingAway) || this.hasResume);
    }
}
