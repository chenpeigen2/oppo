package com.oplus.systemui.keyguard.anim;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.os.Handler;
import android.os.RemoteException;
import android.util.Log;
import android.view.IRemoteAnimationFinishedCallback;
import android.view.IRemoteAnimationRunner;
import android.view.RemoteAnimationTarget;
import android.view.SurfaceControl;
import android.view.SyncRtSurfaceTransactionApplier;
import android.view.ViewGroup;
import android.view.ViewRootImpl;
import android.window.OplusTransitionExtendedInfo;
import android.window.TransitionInfo;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.launcher3.icons.IconProvider$$ExternalSyntheticOutline0;
import com.android.systemui.biometrics.ui.PromptIconState$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.KeyguardViewMediator;
import com.android.systemui.keyguard.anim.IOplusKeyguardAppearAnimController;
import com.android.systemui.keyguard.anim.transition.OplusKgdRemoteAnimationRunner;
import com.android.systemui.keyguard.anim.transition.OplusTransitionExtendedInfoUtil;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.power.shared.model.WakeSleepReason;
import com.android.systemui.power.shared.model.WakefulnessModel;
import com.android.systemui.statusbar.NotificationShadeWindowController;
import com.oplus.charge.viewmodel.OplusChargeAnimController$$ExternalSyntheticOutline0;
import com.oplus.keyguard.OplusKeyguardUnlockAnimationControllerExImpl;
import com.oplus.keyguard.settings.KeyguardSettingProvider$$ExternalSyntheticOutline0;
import com.oplus.systemui.KeyguardRotationTransitionController;
import com.oplus.systemui.aod.anim.OplusAODMaskAnimController;
import com.oplus.systemui.aod.aodclock.constant.AodData;
import com.oplus.systemui.aod.aodclock.util.CommonUtils;
import com.oplus.systemui.aod.display.AODDisplayUtil;
import com.oplus.systemui.aod.display.AODDisplayUtil$$ExternalSyntheticLambda0;
import com.oplus.systemui.aod.display.SmoothTransitionController;
import com.oplus.systemui.biometrics.OplusBiometricAuthController;
import com.oplus.systemui.keyguard.OplusKeyguardViewMediatorExImpl;
import com.oplus.systemui.keyguard.anim.OplusKgdAnimParams;
import com.oplus.systemui.keyguard.oneshot.OneShotAnimController;
import com.oplus.systemui.keyguard.ui.interactor.OplusKgdMaskInteractor;
import com.oplus.systemui.keyguard.wallpaper.OplusLockScreenWallpaperController;
import com.oplus.systemui.keyguard.watcher.OplusKgdImmersiveController;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.ScrimUtil;
import java.lang.invoke.VarHandle;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusKeyguardAppearAnimControllerImpl extends IOplusKeyguardAppearAnimController {
    private static final String CANCEL_REASON_MASK_DIMMING_END = "maskDimmingEnd";
    private static final String TAG = "OplusKeyguardAppearAnimControllerImpl";
    private final Lazy aodDisplayUtil$delegate;
    public volatile boolean appearAnimStarted;
    private final AppearAnimRunnerWrapper appearRunnerWrapper = new AppearAnimRunnerWrapper();
    private String cancelReason;
    private final Context context;
    private Boolean isHasStartingSurfaceOnBottom;
    private Boolean isInRecentTransition;
    private final dagger.Lazy keyguardStyleClockControllerImpl;
    private final dagger.Lazy keyguardUpdateMonitor;
    private final dagger.Lazy mKeyguardViewMediator;
    private final Handler mainHandler;
    private final dagger.Lazy nswc;
    private final dagger.Lazy oneShotAnimControllerLazy;
    private final dagger.Lazy oplusBiometricAuthController;
    private final dagger.Lazy oplusKeyguardViewMediatorExImpl;
    private final dagger.Lazy oplusKgdImmersiveController;
    private final dagger.Lazy oplusKgdMaskInteractor;
    private final dagger.Lazy oplusLockScreenWallpaperController;
    private final dagger.Lazy oplusNotificationShadeWindowControllerExImpl;
    public boolean pendingDimmingEndCancel;
    private final dagger.Lazy powerInteractor;
    private final Lazy syncFrameApplier$delegate;
    public static final Companion Companion = new Companion();
    private static final List<String> APPEAR_ONE_SHOT_COMPONENT_LIST = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"com.tencent.qqlive/com.tencent.qqlive.kmm.VideoDetailKmmActivityBk", "com.netease.cloudmusic/com.netease.cloudmusic.activity.PlayerActivity", "com.ss.android.ugc.aweme/com.ss.android.ugc.aweme.main.MainActivity", "com.tencent.mm/com.tencent.mm.plugin.sns.ui.SnsBrowseUI"});
    private static final List<String> APPEAR_ONE_SHOT_PACKAGE_PREFIX_LIST = CollectionsKt__CollectionsJVMKt.listOf("com.dongqiudi.news/com.dongqiudi.news");

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class AppearPanoramicAnimRule {
        public final boolean delayOneShotCut;
        public final boolean oneShotAnim;

        public AppearPanoramicAnimRule(boolean z, boolean z2) {
            this.oneShotAnim = z;
            this.delayOneShotCut = z2;
        }

        public final AppearPanoramicAnimRule copy(boolean z, boolean z2) {
            return new AppearPanoramicAnimRule(z, z2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AppearPanoramicAnimRule)) {
                return false;
            }
            AppearPanoramicAnimRule appearPanoramicAnimRule = (AppearPanoramicAnimRule) obj;
            return this.oneShotAnim == appearPanoramicAnimRule.oneShotAnim && this.delayOneShotCut == appearPanoramicAnimRule.delayOneShotCut;
        }

        public final boolean getDelayOneShotCut() {
            return this.delayOneShotCut;
        }

        public final boolean getOneShotAnim() {
            return this.oneShotAnim;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.delayOneShotCut) + (Boolean.hashCode(this.oneShotAnim) * 31);
        }

        public String toString() {
            return IconProvider$$ExternalSyntheticOutline0.m("AppearPanoramicAnimRule(oneShotAnim=", ", delayOneShotCut=", ")", this.oneShotAnim, this.delayOneShotCut);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class PanoramicAodAppearAnimRunner extends IRemoteAnimationRunner.Stub {
        private boolean cancelled;
        private Runnable endTask;
        private Animator panoramicAnimator;
        private IRemoteAnimationFinishedCallback pendingFinishedCallback;
        private Runnable startTask;

        public PanoramicAodAppearAnimRunner() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void applyOneShotLeashAlpha(SurfaceControl.Transaction transaction, RemoteAnimationTarget[] remoteAnimationTargetArr, RemoteAnimationTarget[] remoteAnimationTargetArr2) {
            for (RemoteAnimationTarget remoteAnimationTarget : remoteAnimationTargetArr) {
                transaction.setAlpha(remoteAnimationTarget.leash, 0.0f);
            }
            for (RemoteAnimationTarget remoteAnimationTarget2 : remoteAnimationTargetArr2) {
                transaction.setAlpha(remoteAnimationTarget2.leash, remoteAnimationTarget2.mode == 0 ? 1.0f : 0.0f);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void finishCancelledStart() {
            IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback = this.pendingFinishedCallback;
            this.pendingFinishedCallback = null;
            if (iRemoteAnimationFinishedCallback != null) {
                iRemoteAnimationFinishedCallback.onAnimationFinished();
            }
        }

        private final boolean isNeedOneShotAnim(boolean z, RemoteAnimationTarget[] remoteAnimationTargetArr, RemoteAnimationTarget[] remoteAnimationTargetArr2, RemoteAnimationTarget[] remoteAnimationTargetArr3) {
            ActivityManager.RunningTaskInfo runningTaskInfo;
            ComponentName componentName;
            String strFlattenToString;
            boolean z2 = ((KeyguardUpdateMonitor) OplusKeyguardAppearAnimControllerImpl.this.keyguardUpdateMonitor.get()).mKeyguardOccluded;
            if (z && OplusKeyguardUnlockAnimationControllerExImpl.Companion.isUnlockToLauncherMultiLayerByRemoteTarget(remoteAnimationTargetArr)) {
                return true;
            }
            OplusKeyguardAppearAnimControllerImpl.Companion.getClass();
            if (remoteAnimationTargetArr != null && remoteAnimationTargetArr.length != 0 && remoteAnimationTargetArr.length >= 2 && remoteAnimationTargetArr[0].isTranslucent && !z) {
                return true;
            }
            RemoteAnimationTarget remoteAnimationTarget = (RemoteAnimationTarget) ArraysKt___ArraysKt.lastOrNull(remoteAnimationTargetArr);
            if (remoteAnimationTarget != null && (runningTaskInfo = remoteAnimationTarget.taskInfo) != null && (componentName = runningTaskInfo.topActivity) != null && (strFlattenToString = componentName.flattenToString()) != null) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    KeyguardSettingProvider$$ExternalSyntheticOutline0.m("topActivityName=", strFlattenToString, "OplusKeyguardAppearAnimControllerImpl-->", "SystemUi--Keyguard");
                }
                List list = OplusKeyguardAppearAnimControllerImpl.APPEAR_ONE_SHOT_PACKAGE_PREFIX_LIST;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (StringsKt__StringsJVMKt.startsWith(strFlattenToString, (String) it.next(), false)) {
                            return true;
                        }
                    }
                }
                if (OplusKeyguardAppearAnimControllerImpl.APPEAR_ONE_SHOT_COMPONENT_LIST.contains(strFlattenToString)) {
                    return true;
                }
            }
            if (z2) {
                return true;
            }
            if (ScrimUtil.isLightOsGaussianLevel()) {
                FeatureOption.INSTANCE.getClass();
                if (FeatureOption.isLightOs()) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void onAnimationStartInner(int i, RemoteAnimationTarget[] remoteAnimationTargetArr, RemoteAnimationTarget[] remoteAnimationTargetArr2, RemoteAnimationTarget[] remoteAnimationTargetArr3, IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "OplusKeyguardAppearAnimControllerImpl-->PanoramicAodAppearAnimRunner onAnimationStart");
            }
            ((OplusKgdImmersiveController) OplusKeyguardAppearAnimControllerImpl.this.oplusKgdImmersiveController.get()).tryRunPendingMusicScreenOffEnter(true);
            AppearPanoramicAnimRule appearPanoramicAnimRulePlayPanoramicRemoteAnimation = playPanoramicRemoteAnimation(i, remoteAnimationTargetArr, remoteAnimationTargetArr2, remoteAnimationTargetArr3, iRemoteAnimationFinishedCallback);
            boolean oneShotAnim = appearPanoramicAnimRulePlayPanoramicRemoteAnimation.getOneShotAnim();
            ((OplusKgdImmersiveController) OplusKeyguardAppearAnimControllerImpl.this.oplusKgdImmersiveController.get()).updateUiSate(SmoothTransitionController.SmoothTransitionUiState.PANORAMIC_AOD);
            if (appearPanoramicAnimRulePlayPanoramicRemoteAnimation.getDelayOneShotCut()) {
                return;
            }
            ((OplusKgdMaskInteractor) OplusKeyguardAppearAnimControllerImpl.this.oplusKgdMaskInteractor.get()).updateMaskState(OplusKgdMaskInteractor.MaskState.PANORAMIC, "appear", !oneShotAnim);
            Handler handler = OplusKeyguardAppearAnimControllerImpl.this.mainHandler;
            OplusKeyguardAppearAnimControllerImpl oplusKeyguardAppearAnimControllerImpl = OplusKeyguardAppearAnimControllerImpl.this;
            OplusKeyguardAppearAnimControllerImpl$handleAppearAnimationEnd$2 oplusKeyguardAppearAnimControllerImpl$handleAppearAnimationEnd$2 = new OplusKeyguardAppearAnimControllerImpl$handleAppearAnimationEnd$2(2);
            oplusKeyguardAppearAnimControllerImpl$handleAppearAnimationEnd$2.$finishedCallback = this;
            oplusKeyguardAppearAnimControllerImpl$handleAppearAnimationEnd$2.this$0 = oplusKeyguardAppearAnimControllerImpl;
            VarHandle.storeStoreFence();
            handler.post(oplusKeyguardAppearAnimControllerImpl$handleAppearAnimationEnd$2);
        }

        private final AppearPanoramicAnimRule playPanoramicRemoteAnimation(int i, RemoteAnimationTarget[] remoteAnimationTargetArr, RemoteAnimationTarget[] remoteAnimationTargetArr2, RemoteAnimationTarget[] remoteAnimationTargetArr3, IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback) {
            boolean z;
            long j;
            long j2;
            SurfaceControl surfaceControl;
            PanoramicAodAppearAnimRunner panoramicAodAppearAnimRunner;
            RemoteAnimationTarget[] remoteAnimationTargetArr4;
            OplusKgdAnimParams.PanelPanoramic panelPanoramic;
            boolean z2;
            long j3;
            SurfaceControl surfaceControl2;
            RemoteAnimationTarget[] remoteAnimationTargetArr5;
            ViewRootImpl viewRootImpl;
            boolean zIsUnlockToLauncherByRemoteTarget = OplusKeyguardUnlockAnimationControllerExImpl.Companion.isUnlockToLauncherByRemoteTarget(remoteAnimationTargetArr);
            OplusLockScreenWallpaperController oplusLockScreenWallpaperController = (OplusLockScreenWallpaperController) OplusKeyguardAppearAnimControllerImpl.this.oplusLockScreenWallpaperController.get();
            boolean z3 = oplusLockScreenWallpaperController.isLiveWallpaper && !oplusLockScreenWallpaperController.isSystemLiveWallpaper && oplusLockScreenWallpaperController.isLockScreenWallpaperEnable;
            boolean z4 = ((OplusLockScreenWallpaperController) OplusKeyguardAppearAnimControllerImpl.this.oplusLockScreenWallpaperController.get()).isThirdLiveWallpaperForLockscreenScene() && !((OplusLockScreenWallpaperController) OplusKeyguardAppearAnimControllerImpl.this.oplusLockScreenWallpaperController.get()).isLockScreenWallpaperEnable;
            boolean z5 = OplusKeyguardAppearAnimControllerImpl.this.getAodDisplayUtil().mThermalLevel >= 9;
            boolean z6 = (z5 || isNeedOneShotAnim(zIsUnlockToLauncherByRemoteTarget, remoteAnimationTargetArr, remoteAnimationTargetArr2, remoteAnimationTargetArr3) || Intrinsics.areEqual(OplusKeyguardAppearAnimControllerImpl.this.isHasStartingSurfaceOnBottom, Boolean.TRUE)) && !(zIsUnlockToLauncherByRemoteTarget && ((OneShotAnimController) OplusKeyguardAppearAnimControllerImpl.this.oneShotAnimControllerLazy.get()).isOneShotEnabled());
            ViewGroup windowRootView = ((NotificationShadeWindowController) OplusKeyguardAppearAnimControllerImpl.this.nswc.get()).getWindowRootView();
            SurfaceControl surfaceControl3 = (windowRootView == null || (viewRootImpl = windowRootView.getViewRootImpl()) == null) ? null : viewRootImpl.getSurfaceControl();
            boolean z7 = zIsUnlockToLauncherByRemoteTarget && ((OplusLockScreenWallpaperController) OplusKeyguardAppearAnimControllerImpl.this.oplusLockScreenWallpaperController.get()).isDarkWallpaper();
            boolean z8 = AodData.getInstance(OplusKeyguardAppearAnimControllerImpl.this.context).mAodOptionsMgr.isCurrentAodEnableTimeOpen() && !CommonUtils.checkInDuration(OplusKeyguardAppearAnimControllerImpl.this.context) && SmoothTransitionController.Companion.getInstance(OplusKeyguardAppearAnimControllerImpl.this.context).isSupportPanoramicAllDay;
            int animLevel = ScrimUtil.getAnimLevel(true);
            if (z6) {
                z = z5;
                j = animLevel >= 3 ? 32L : 16L;
            } else {
                z = z5;
                j = 0;
            }
            boolean z9 = j > 0;
            OplusKeyguardAppearAnimControllerImpl oplusKeyguardAppearAnimControllerImpl = OplusKeyguardAppearAnimControllerImpl.this;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                int length = remoteAnimationTargetArr.length;
                int length2 = remoteAnimationTargetArr2.length;
                surfaceControl = surfaceControl3;
                Boolean bool = oplusKeyguardAppearAnimControllerImpl.isInRecentTransition;
                Boolean bool2 = oplusKeyguardAppearAnimControllerImpl.isHasStartingSurfaceOnBottom;
                StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("playPanoramicRemoteAnimation apps=", length, length2, " wps=", " isDesktop=");
                KeyguardLogger$$ExternalSyntheticOutline0.m(" isThirdLiveWallpaperOnlyLockscreenScene=", " isThirdLiveWallpaperInOneComponent=", sbM, zIsUnlockToLauncherByRemoteTarget, z3);
                KeyguardLogger$$ExternalSyntheticOutline0.m(" isDarkModeInDesktop=", " oneShotAnim=", sbM, z4, z7);
                KeyguardLogger$$ExternalSyntheticOutline0.m(" isNotInDuration=", " isInRecentTransition=", sbM, z6, z8);
                sbM.append(bool);
                sbM.append(" isHasStartingSurfaceOnBottom=");
                sbM.append(bool2);
                sbM.append(" isThermalLevelHigh=");
                PromptIconState$$ExternalSyntheticOutline0.m(animLevel, " animLevel=", " delayOneShotCut=", sbM, z);
                sbM.append(z9);
                sbM.append(" oneShotCutDelayMs=");
                j2 = j;
                sbM.append(j2);
                Log.d("SystemUi--Keyguard", "OplusKeyguardAppearAnimControllerImpl-->".concat(sbM.toString()));
            } else {
                j2 = j;
                surfaceControl = surfaceControl3;
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            OplusKgdAnimParams.PanelPanoramic panelPanoramic2 = OplusKgdAnimParams.PanelPanoramic.INSTANCE;
            long jIntValue = panelPanoramic2.getUNLOCK_TO_PANORAMIC_AOD_APPEARING_DURATION().get().intValue();
            if (z9) {
                panoramicAodAppearAnimRunner = this;
                OplusKeyguardAppearAnimControllerImpl oplusKeyguardAppearAnimControllerImpl2 = OplusKeyguardAppearAnimControllerImpl.this;
                OplusKeyguardAppearAnimControllerImpl$PanoramicAodAppearAnimRunner$playPanoramicRemoteAnimation$cutTask$1 oplusKeyguardAppearAnimControllerImpl$PanoramicAodAppearAnimRunner$playPanoramicRemoteAnimation$cutTask$1 = new OplusKeyguardAppearAnimControllerImpl$PanoramicAodAppearAnimRunner$playPanoramicRemoteAnimation$cutTask$1();
                oplusKeyguardAppearAnimControllerImpl$PanoramicAodAppearAnimRunner$playPanoramicRemoteAnimation$cutTask$1.this$0 = panoramicAodAppearAnimRunner;
                oplusKeyguardAppearAnimControllerImpl$PanoramicAodAppearAnimRunner$playPanoramicRemoteAnimation$cutTask$1.this$1 = oplusKeyguardAppearAnimControllerImpl2;
                oplusKeyguardAppearAnimControllerImpl$PanoramicAodAppearAnimRunner$playPanoramicRemoteAnimation$cutTask$1.$oneShotCutDelayMs = j2;
                panelPanoramic = panelPanoramic2;
                remoteAnimationTargetArr5 = remoteAnimationTargetArr;
                oplusKeyguardAppearAnimControllerImpl$PanoramicAodAppearAnimRunner$playPanoramicRemoteAnimation$cutTask$1.$apps = remoteAnimationTargetArr5;
                remoteAnimationTargetArr4 = remoteAnimationTargetArr2;
                oplusKeyguardAppearAnimControllerImpl$PanoramicAodAppearAnimRunner$playPanoramicRemoteAnimation$cutTask$1.$wallpapers = remoteAnimationTargetArr4;
                z2 = z9;
                surfaceControl2 = surfaceControl;
                oplusKeyguardAppearAnimControllerImpl$PanoramicAodAppearAnimRunner$playPanoramicRemoteAnimation$cutTask$1.$mainLeash = surfaceControl2;
                VarHandle.storeStoreFence();
                panoramicAodAppearAnimRunner.endTask = oplusKeyguardAppearAnimControllerImpl$PanoramicAodAppearAnimRunner$playPanoramicRemoteAnimation$cutTask$1;
                j3 = jIntValue;
                if (!panoramicAodAppearAnimRunner.cancelled) {
                    oplusKeyguardAppearAnimControllerImpl2.mainHandler.postDelayed(oplusKeyguardAppearAnimControllerImpl$PanoramicAodAppearAnimRunner$playPanoramicRemoteAnimation$cutTask$1, j2);
                }
            } else {
                panoramicAodAppearAnimRunner = this;
                remoteAnimationTargetArr4 = remoteAnimationTargetArr2;
                panelPanoramic = panelPanoramic2;
                z2 = z9;
                j3 = jIntValue;
                surfaceControl2 = surfaceControl;
                remoteAnimationTargetArr5 = remoteAnimationTargetArr;
            }
            valueAnimatorOfFloat.getClass();
            OplusKeyguardAppearAnimControllerImpl$PanoramicAodAppearAnimRunner$playPanoramicRemoteAnimation$$inlined$addListener$default$1 oplusKeyguardAppearAnimControllerImpl$PanoramicAodAppearAnimRunner$playPanoramicRemoteAnimation$$inlined$addListener$default$1 = new OplusKeyguardAppearAnimControllerImpl$PanoramicAodAppearAnimRunner$playPanoramicRemoteAnimation$$inlined$addListener$default$1();
            oplusKeyguardAppearAnimControllerImpl$PanoramicAodAppearAnimRunner$playPanoramicRemoteAnimation$$inlined$addListener$default$1.$finishedCallback$inlined = iRemoteAnimationFinishedCallback;
            oplusKeyguardAppearAnimControllerImpl$PanoramicAodAppearAnimRunner$playPanoramicRemoteAnimation$$inlined$addListener$default$1.this$0 = panoramicAodAppearAnimRunner;
            oplusKeyguardAppearAnimControllerImpl$PanoramicAodAppearAnimRunner$playPanoramicRemoteAnimation$$inlined$addListener$default$1.$mainLeash$inlined = surfaceControl2;
            oplusKeyguardAppearAnimControllerImpl$PanoramicAodAppearAnimRunner$playPanoramicRemoteAnimation$$inlined$addListener$default$1.$oneShotAnim$inlined = z6;
            oplusKeyguardAppearAnimControllerImpl$PanoramicAodAppearAnimRunner$playPanoramicRemoteAnimation$$inlined$addListener$default$1.$apps$inlined = remoteAnimationTargetArr5;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat.addListener(oplusKeyguardAppearAnimControllerImpl$PanoramicAodAppearAnimRunner$playPanoramicRemoteAnimation$$inlined$addListener$default$1);
            OplusKeyguardAppearAnimControllerImpl oplusKeyguardAppearAnimControllerImpl3 = OplusKeyguardAppearAnimControllerImpl.this;
            OplusKeyguardAppearAnimControllerImpl$PanoramicAodAppearAnimRunner$playPanoramicRemoteAnimation$4 oplusKeyguardAppearAnimControllerImpl$PanoramicAodAppearAnimRunner$playPanoramicRemoteAnimation$4 = new OplusKeyguardAppearAnimControllerImpl$PanoramicAodAppearAnimRunner$playPanoramicRemoteAnimation$4();
            oplusKeyguardAppearAnimControllerImpl$PanoramicAodAppearAnimRunner$playPanoramicRemoteAnimation$4.$oneShotAnim = z6;
            oplusKeyguardAppearAnimControllerImpl$PanoramicAodAppearAnimRunner$playPanoramicRemoteAnimation$4.$isNotInDuration = z8;
            oplusKeyguardAppearAnimControllerImpl$PanoramicAodAppearAnimRunner$playPanoramicRemoteAnimation$4.$apps = remoteAnimationTargetArr5;
            oplusKeyguardAppearAnimControllerImpl$PanoramicAodAppearAnimRunner$playPanoramicRemoteAnimation$4.$nonApps = remoteAnimationTargetArr3;
            oplusKeyguardAppearAnimControllerImpl$PanoramicAodAppearAnimRunner$playPanoramicRemoteAnimation$4.$isThirdLiveWallpaperInOneComponent = z4;
            oplusKeyguardAppearAnimControllerImpl$PanoramicAodAppearAnimRunner$playPanoramicRemoteAnimation$4.$isDesktopScene = zIsUnlockToLauncherByRemoteTarget;
            oplusKeyguardAppearAnimControllerImpl$PanoramicAodAppearAnimRunner$playPanoramicRemoteAnimation$4.$wallpapers = remoteAnimationTargetArr4;
            oplusKeyguardAppearAnimControllerImpl$PanoramicAodAppearAnimRunner$playPanoramicRemoteAnimation$4.$isThirdLiveWallpaperOnlyLockscreenScene = z3;
            oplusKeyguardAppearAnimControllerImpl$PanoramicAodAppearAnimRunner$playPanoramicRemoteAnimation$4.this$0 = oplusKeyguardAppearAnimControllerImpl3;
            oplusKeyguardAppearAnimControllerImpl$PanoramicAodAppearAnimRunner$playPanoramicRemoteAnimation$4.$isDarkModeInDesktop = z7;
            oplusKeyguardAppearAnimControllerImpl$PanoramicAodAppearAnimRunner$playPanoramicRemoteAnimation$4.this$1 = panoramicAodAppearAnimRunner;
            oplusKeyguardAppearAnimControllerImpl$PanoramicAodAppearAnimRunner$playPanoramicRemoteAnimation$4.$mainLeash = surfaceControl2;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat.addUpdateListener(oplusKeyguardAppearAnimControllerImpl$PanoramicAodAppearAnimRunner$playPanoramicRemoteAnimation$4);
            valueAnimatorOfFloat.setInterpolator(OplusKgdAnimParams.INSTANCE.toCOUIStiffnessSpring(panelPanoramic.getPANORAMIC_ALPHA_OSPRING_DATA()));
            valueAnimatorOfFloat.setDuration(j3);
            valueAnimatorOfFloat.start();
            panoramicAodAppearAnimRunner.panoramicAnimator = valueAnimatorOfFloat;
            return new AppearPanoramicAnimRule(z6, z2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void submitMerged(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl) {
            if (surfaceControl == null) {
                transaction.apply();
                return;
            }
            OplusKeyguardAppearAnimControllerImpl.Companion.getClass();
            OplusKeyguardAppearAnimControllerImpl.this.getSyncFrameApplier().scheduleApply(new SyncRtSurfaceTransactionApplier.SurfaceParams[]{new SyncRtSurfaceTransactionApplier.SurfaceParams.Builder(surfaceControl).withMergeTransaction(transaction).build()});
        }

        public void onAnimationCancelled() {
            Handler handler = OplusKeyguardAppearAnimControllerImpl.this.mainHandler;
            OplusKeyguardAppearAnimControllerImpl oplusKeyguardAppearAnimControllerImpl = OplusKeyguardAppearAnimControllerImpl.this;
            OplusKeyguardAppearAnimControllerImpl$handleAppearAnimationEnd$2 oplusKeyguardAppearAnimControllerImpl$handleAppearAnimationEnd$2 = new OplusKeyguardAppearAnimControllerImpl$handleAppearAnimationEnd$2(1);
            oplusKeyguardAppearAnimControllerImpl$handleAppearAnimationEnd$2.$finishedCallback = this;
            oplusKeyguardAppearAnimControllerImpl$handleAppearAnimationEnd$2.this$0 = oplusKeyguardAppearAnimControllerImpl;
            VarHandle.storeStoreFence();
            handler.post(oplusKeyguardAppearAnimControllerImpl$handleAppearAnimationEnd$2);
        }

        public void onAnimationStart(int i, RemoteAnimationTarget[] remoteAnimationTargetArr, RemoteAnimationTarget[] remoteAnimationTargetArr2, RemoteAnimationTarget[] remoteAnimationTargetArr3, IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback) {
            this.pendingFinishedCallback = iRemoteAnimationFinishedCallback;
            OplusKeyguardAppearAnimControllerImpl$PanoramicAodAppearAnimRunner$onAnimationStart$task$1 oplusKeyguardAppearAnimControllerImpl$PanoramicAodAppearAnimRunner$onAnimationStart$task$1 = new OplusKeyguardAppearAnimControllerImpl$PanoramicAodAppearAnimRunner$onAnimationStart$task$1();
            oplusKeyguardAppearAnimControllerImpl$PanoramicAodAppearAnimRunner$onAnimationStart$task$1.this$0 = this;
            oplusKeyguardAppearAnimControllerImpl$PanoramicAodAppearAnimRunner$onAnimationStart$task$1.$transit = i;
            oplusKeyguardAppearAnimControllerImpl$PanoramicAodAppearAnimRunner$onAnimationStart$task$1.$apps = remoteAnimationTargetArr;
            oplusKeyguardAppearAnimControllerImpl$PanoramicAodAppearAnimRunner$onAnimationStart$task$1.$wallpapers = remoteAnimationTargetArr2;
            oplusKeyguardAppearAnimControllerImpl$PanoramicAodAppearAnimRunner$onAnimationStart$task$1.$nonApps = remoteAnimationTargetArr3;
            oplusKeyguardAppearAnimControllerImpl$PanoramicAodAppearAnimRunner$onAnimationStart$task$1.$finishedCallback = iRemoteAnimationFinishedCallback;
            VarHandle.storeStoreFence();
            this.startTask = oplusKeyguardAppearAnimControllerImpl$PanoramicAodAppearAnimRunner$onAnimationStart$task$1;
            OplusKeyguardAppearAnimControllerImpl.this.mainHandler.post(oplusKeyguardAppearAnimControllerImpl$PanoramicAodAppearAnimRunner$onAnimationStart$task$1);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class WorkShopAodAppearAnimRunner extends IRemoteAnimationRunner.Stub {
        private Runnable endTask;

        public WorkShopAodAppearAnimRunner() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void finishAnimation(IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "OplusKeyguardAppearAnimControllerImpl-->WorkShopAodAppearAnimRunner onAnimationFinished");
            }
            if (iRemoteAnimationFinishedCallback != null) {
                iRemoteAnimationFinishedCallback.onAnimationFinished();
            }
        }

        public void onAnimationCancelled() {
            Runnable runnable = this.endTask;
            if (runnable != null) {
                OplusKeyguardAppearAnimControllerImpl oplusKeyguardAppearAnimControllerImpl = OplusKeyguardAppearAnimControllerImpl.this;
                if (oplusKeyguardAppearAnimControllerImpl.mainHandler.hasCallbacks(runnable)) {
                    oplusKeyguardAppearAnimControllerImpl.mainHandler.removeCallbacks(runnable);
                    runnable.run();
                }
            }
        }

        public void onAnimationStart(int i, RemoteAnimationTarget[] remoteAnimationTargetArr, RemoteAnimationTarget[] remoteAnimationTargetArr2, RemoteAnimationTarget[] remoteAnimationTargetArr3, IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "OplusKeyguardAppearAnimControllerImpl-->".concat(MutableVectorKt$$ExternalSyntheticOutline0.m("WorkShopAodAppearAnimRunner start apps=", remoteAnimationTargetArr.length, remoteAnimationTargetArr2.length, " wps=", " ")));
            }
            if (((OplusKeyguardViewMediatorExImpl) OplusKeyguardAppearAnimControllerImpl.this.oplusKeyguardViewMediatorExImpl.get()).oneShotAnimRunning() && !OplusKeyguardAppearAnimControllerImpl.this.getAodDisplayUtil().isOffWhileDreaming()) {
                SmoothTransitionController.Companion.getInstance(OplusKeyguardAppearAnimControllerImpl.this.context).setPowerOffUiStateFromRemoteTransition();
            }
            int aODProcessType = AODDisplayUtil.getInstance(OplusKeyguardAppearAnimControllerImpl.this.context).getAODProcessType();
            OplusKeyguardAppearAnimControllerImpl oplusKeyguardAppearAnimControllerImpl = OplusKeyguardAppearAnimControllerImpl.this;
            OplusKeyguardAppearAnimControllerImpl$WorkShopAodAppearAnimRunner$onAnimationStart$endTask$1 oplusKeyguardAppearAnimControllerImpl$WorkShopAodAppearAnimRunner$onAnimationStart$endTask$1 = new OplusKeyguardAppearAnimControllerImpl$WorkShopAodAppearAnimRunner$onAnimationStart$endTask$1();
            oplusKeyguardAppearAnimControllerImpl$WorkShopAodAppearAnimRunner$onAnimationStart$endTask$1.this$0 = oplusKeyguardAppearAnimControllerImpl;
            oplusKeyguardAppearAnimControllerImpl$WorkShopAodAppearAnimRunner$onAnimationStart$endTask$1.this$1 = this;
            oplusKeyguardAppearAnimControllerImpl$WorkShopAodAppearAnimRunner$onAnimationStart$endTask$1.$finishedCallback = iRemoteAnimationFinishedCallback;
            VarHandle.storeStoreFence();
            this.endTask = oplusKeyguardAppearAnimControllerImpl$WorkShopAodAppearAnimRunner$onAnimationStart$endTask$1;
            if (aODProcessType == 2002 && (!AodData.getInstance(oplusKeyguardAppearAnimControllerImpl.context).mAodOptionsMgr.isCurrentAodEnableTimeOpen() || (AodData.getInstance(OplusKeyguardAppearAnimControllerImpl.this.context).mAodOptionsMgr.isCurrentAodEnableTimeOpen() && CommonUtils.checkInDuration(OplusKeyguardAppearAnimControllerImpl.this.context)))) {
                OplusKeyguardAppearAnimControllerImpl.this.mainHandler.postDelayed(oplusKeyguardAppearAnimControllerImpl$WorkShopAodAppearAnimRunner$onAnimationStart$endTask$1, 16L);
                return;
            }
            if (KeyguardRotationTransitionController.getInstance(OplusKeyguardAppearAnimControllerImpl.this.context).mKeyguardScreenRotationAllowed.booleanValue() && OplusAODMaskAnimController.Companion.getInstance(OplusKeyguardAppearAnimControllerImpl.this.context).getDimmingPausedForRotation()) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", "OplusKeyguardAppearAnimControllerImpl-->WorkShopAodAppearAnimRunner onAnimationStart, dimming paused for rotation anim.");
                }
                oplusKeyguardAppearAnimControllerImpl$WorkShopAodAppearAnimRunner$onAnimationStart$endTask$1.run();
                return;
            }
            OplusKeyguardAppearAnimControllerImpl oplusKeyguardAppearAnimControllerImpl2 = OplusKeyguardAppearAnimControllerImpl.this;
            if (oplusKeyguardAppearAnimControllerImpl2.pendingDimmingEndCancel) {
                oplusKeyguardAppearAnimControllerImpl2.pendingDimmingEndCancel = false;
                if (aODProcessType == 2001) {
                    KgdLogUtil.i(OplusKeyguardAppearAnimControllerImpl.TAG, "WorkShopAodAppearAnimRunner start after dimming end cancel, finish immediately");
                    oplusKeyguardAppearAnimControllerImpl$WorkShopAodAppearAnimRunner$onAnimationStart$endTask$1.run();
                    return;
                }
                KgdLogUtil.i(OplusKeyguardAppearAnimControllerImpl.TAG, "WorkShopAodAppearAnimRunner start, discard stale pendingDimmingEndCancel");
            }
            OplusKeyguardAppearAnimControllerImpl.this.mainHandler.postDelayed(oplusKeyguardAppearAnimControllerImpl$WorkShopAodAppearAnimRunner$onAnimationStart$endTask$1, (aODProcessType == 1001 || aODProcessType == -1 || aODProcessType == 2001) ? 500L : SmoothTransitionController.Companion.getInstance(OplusKeyguardAppearAnimControllerImpl.this.context).getDurationOfAodMaskSmtAnim());
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.anim.OplusKeyguardAppearAnimControllerImpl$handleAppearAnimationEndInner$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ Object this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    boolean z = ((KeyguardUpdateMonitor) ((OplusKeyguardAppearAnimControllerImpl) this.this$0).keyguardUpdateMonitor.get()).mKeyguardShowing;
                    boolean z2 = ((KeyguardViewMediator) ((OplusKeyguardAppearAnimControllerImpl) this.this$0).mKeyguardViewMediator.get()).mDeviceInteractive;
                    int i = 1;
                    boolean z3 = z2 && ((OplusKeyguardAppearAnimControllerImpl) this.this$0).isWakingUpFromFingerprint(false);
                    StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("onAnimationFinishedCallback call isKgdShowing=", " deviceInteractive=", " isWakingFromFingerprint=", z, z2);
                    sbM.append(z3);
                    sbM.append(" ");
                    KgdLogUtil.i(OplusKeyguardAppearAnimControllerImpl.TAG, sbM.toString());
                    if (z) {
                        if (z2 && !z3) {
                            SmoothTransitionController.Companion.getInstance(((OplusKeyguardAppearAnimControllerImpl) this.this$0).context).notifyStartedWakingUpUiStateOfSmoothTransition(false);
                        } else if (!((OplusKeyguardAppearAnimControllerImpl) this.this$0).getAodDisplayUtil().isOffWhileDreaming()) {
                            SmoothTransitionController.Companion.getInstance(((OplusKeyguardAppearAnimControllerImpl) this.this$0).context).setPowerOffUiStateFromRemoteTransition();
                        }
                        int i2 = 2;
                        if (((OplusKeyguardAppearAnimControllerImpl) this.this$0).getAodDisplayUtil().isWorkshopProcessType()) {
                            AODDisplayUtil aodDisplayUtil = ((OplusKeyguardAppearAnimControllerImpl) this.this$0).getAodDisplayUtil();
                            if (aodDisplayUtil.mOplusAODMaskAnimController.getDimmingPausedForRotation() && aodDisplayUtil.mOplusAODMaskAnimController.isAnimatorPaused()) {
                                LogUtil.i(LogUtil.TAG_AOD, "AODDisplayUtil", "updatePlayDimmingAnimForWorkshopAOD when dimming paused by WMS rotation anim.");
                                aodDisplayUtil.mOplusAODMaskAnimController.setDimmingPausedForRotation(false);
                                Handler handler = aodDisplayUtil.mMainHandler;
                                AODDisplayUtil$$ExternalSyntheticLambda0 aODDisplayUtil$$ExternalSyntheticLambda0 = new AODDisplayUtil$$ExternalSyntheticLambda0(i);
                                aODDisplayUtil$$ExternalSyntheticLambda0.f$0 = aodDisplayUtil;
                                VarHandle.storeStoreFence();
                                handler.post(aODDisplayUtil$$ExternalSyntheticLambda0);
                            } else if (aodDisplayUtil.mAODProcessType == 2001 && aodDisplayUtil.mWindowAlreadyShown) {
                                LogUtil.i(LogUtil.TAG_AOD, "AODDisplayUtil", "updatePlayDimmingAnimForWorkshopAOD when keyguard appear animation finish");
                                if (!aodDisplayUtil.isDreaming()) {
                                    Handler handler2 = aodDisplayUtil.mMainHandler;
                                    AODDisplayUtil$$ExternalSyntheticLambda0 aODDisplayUtil$$ExternalSyntheticLambda02 = new AODDisplayUtil$$ExternalSyntheticLambda0(i2);
                                    aODDisplayUtil$$ExternalSyntheticLambda02.f$0 = aodDisplayUtil;
                                    VarHandle.storeStoreFence();
                                    handler2.post(aODDisplayUtil$$ExternalSyntheticLambda02);
                                }
                                if (aodDisplayUtil.mOplusAODMaskAnimController.isAnimatorPaused()) {
                                    Handler handler3 = aodDisplayUtil.mMainHandler;
                                    AODDisplayUtil$$ExternalSyntheticLambda0 aODDisplayUtil$$ExternalSyntheticLambda03 = new AODDisplayUtil$$ExternalSyntheticLambda0(3);
                                    aODDisplayUtil$$ExternalSyntheticLambda03.f$0 = aodDisplayUtil;
                                    VarHandle.storeStoreFence();
                                    handler3.post(aODDisplayUtil$$ExternalSyntheticLambda03);
                                }
                            }
                        }
                        ((NotificationShadeWindowController) ((OplusKeyguardAppearAnimControllerImpl) this.this$0).nswc.get()).setShadeFadingIn(false);
                        ((KeyguardUpdateMonitor) ((OplusKeyguardAppearAnimControllerImpl) this.this$0).keyguardUpdateMonitor.get()).updateFingerprintListeningState(2);
                        ((OplusKeyguardViewMediatorExImpl) ((OplusKeyguardAppearAnimControllerImpl) this.this$0).oplusKeyguardViewMediatorExImpl.get()).notifyWallpaperKeyguardShowCallbacks(true);
                    }
                    ((OplusKeyguardAppearAnimControllerImpl) this.this$0).cancelReason = null;
                    ((OplusKeyguardAppearAnimControllerImpl) this.this$0).appearAnimStarted = false;
                    ((OplusKeyguardAppearAnimControllerImpl) this.this$0).pendingDimmingEndCancel = false;
                    break;
                default:
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                        Log.d("SystemUi--Keyguard", "OplusKeyguardAppearAnimControllerImpl-->runRunnableAlreadyShown - timeout");
                    }
                    ((OplusKeyguardAppearAnimControllerImpl$handleAppearAnimationEnd$2) this.this$0).run();
                    break;
            }
        }
    }

    /* renamed from: $r8$lambda$tzJtOcY5_m7azJGSextbY-p8i9g, reason: not valid java name */
    public static SyncRtSurfaceTransactionApplier m10237$r8$lambda$tzJtOcY5_m7azJGSextbYp8i9g(OplusKeyguardAppearAnimControllerImpl oplusKeyguardAppearAnimControllerImpl) {
        return new SyncRtSurfaceTransactionApplier(((NotificationShadeWindowController) oplusKeyguardAppearAnimControllerImpl.nswc.get()).getWindowRootView());
    }

    public OplusKeyguardAppearAnimControllerImpl(Context context, Handler handler, dagger.Lazy lazy, dagger.Lazy lazy2, dagger.Lazy lazy3, dagger.Lazy lazy4, dagger.Lazy lazy5, dagger.Lazy lazy6, dagger.Lazy lazy7, dagger.Lazy lazy8, dagger.Lazy lazy9, dagger.Lazy lazy10, dagger.Lazy lazy11, dagger.Lazy lazy12) {
        this.context = context;
        this.mainHandler = handler;
        this.mKeyguardViewMediator = lazy;
        this.oplusKgdMaskInteractor = lazy2;
        this.powerInteractor = lazy3;
        this.nswc = lazy4;
        this.oplusKeyguardViewMediatorExImpl = lazy5;
        this.keyguardUpdateMonitor = lazy6;
        this.oplusLockScreenWallpaperController = lazy7;
        this.oplusBiometricAuthController = lazy8;
        this.oplusNotificationShadeWindowControllerExImpl = lazy9;
        this.keyguardStyleClockControllerImpl = lazy10;
        this.oneShotAnimControllerLazy = lazy11;
        this.oplusKgdImmersiveController = lazy12;
        OplusKeyguardAppearAnimControllerImpl$$ExternalSyntheticLambda0 oplusKeyguardAppearAnimControllerImpl$$ExternalSyntheticLambda0 = new OplusKeyguardAppearAnimControllerImpl$$ExternalSyntheticLambda0(0);
        oplusKeyguardAppearAnimControllerImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.aodDisplayUtil$delegate = LazyKt__LazyJVMKt.lazy(oplusKeyguardAppearAnimControllerImpl$$ExternalSyntheticLambda0);
        OplusKeyguardAppearAnimControllerImpl$$ExternalSyntheticLambda0 oplusKeyguardAppearAnimControllerImpl$$ExternalSyntheticLambda02 = new OplusKeyguardAppearAnimControllerImpl$$ExternalSyntheticLambda0(1);
        oplusKeyguardAppearAnimControllerImpl$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.syncFrameApplier$delegate = LazyKt__LazyJVMKt.lazy(oplusKeyguardAppearAnimControllerImpl$$ExternalSyntheticLambda02);
        Boolean bool = Boolean.FALSE;
        this.isInRecentTransition = bool;
        this.isHasStartingSurfaceOnBottom = bool;
    }

    public static final void access$handleAppearAnimationEnd(OplusKeyguardAppearAnimControllerImpl oplusKeyguardAppearAnimControllerImpl, IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback) {
        ViewGroup windowRootView = ((NotificationShadeWindowController) oplusKeyguardAppearAnimControllerImpl.nswc.get()).getWindowRootView();
        if (windowRootView != null && windowRootView.getVisibility() == 0) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "OplusKeyguardAppearAnimControllerImpl-->handleAppearAnimationEnd immediately");
            }
            oplusKeyguardAppearAnimControllerImpl.handleAppearAnimationEndInner(iRemoteAnimationFinishedCallback);
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "OplusKeyguardAppearAnimControllerImpl-->handleAppearAnimationEnd by global layout");
        }
        OplusKeyguardAppearAnimControllerImpl$handleAppearAnimationEnd$2 oplusKeyguardAppearAnimControllerImpl$handleAppearAnimationEnd$2 = new OplusKeyguardAppearAnimControllerImpl$handleAppearAnimationEnd$2(0);
        oplusKeyguardAppearAnimControllerImpl$handleAppearAnimationEnd$2.this$0 = oplusKeyguardAppearAnimControllerImpl;
        oplusKeyguardAppearAnimControllerImpl$handleAppearAnimationEnd$2.$finishedCallback = iRemoteAnimationFinishedCallback;
        VarHandle.storeStoreFence();
        ViewGroup windowRootView2 = ((NotificationShadeWindowController) oplusKeyguardAppearAnimControllerImpl.nswc.get()).getWindowRootView();
        if (windowRootView2 == null) {
            oplusKeyguardAppearAnimControllerImpl$handleAppearAnimationEnd$2.run();
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "OplusKeyguardAppearAnimControllerImpl-->runRunnableAlreadyShown - waitGlobalLayout");
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(1);
        anonymousClass1.this$0 = oplusKeyguardAppearAnimControllerImpl$handleAppearAnimationEnd$2;
        VarHandle.storeStoreFence();
        OplusKeyguardAppearAnimControllerImpl$runRunnableAfterGlobalLayoutOrAlreadyShown$globalLayoutListener$1 oplusKeyguardAppearAnimControllerImpl$runRunnableAfterGlobalLayoutOrAlreadyShown$globalLayoutListener$1 = new OplusKeyguardAppearAnimControllerImpl$runRunnableAfterGlobalLayoutOrAlreadyShown$globalLayoutListener$1();
        oplusKeyguardAppearAnimControllerImpl$runRunnableAfterGlobalLayoutOrAlreadyShown$globalLayoutListener$1.$view = windowRootView2;
        oplusKeyguardAppearAnimControllerImpl$runRunnableAfterGlobalLayoutOrAlreadyShown$globalLayoutListener$1.this$0 = oplusKeyguardAppearAnimControllerImpl;
        oplusKeyguardAppearAnimControllerImpl$runRunnableAfterGlobalLayoutOrAlreadyShown$globalLayoutListener$1.$timeoutRunnable = anonymousClass1;
        oplusKeyguardAppearAnimControllerImpl$runRunnableAfterGlobalLayoutOrAlreadyShown$globalLayoutListener$1.$runnable = oplusKeyguardAppearAnimControllerImpl$handleAppearAnimationEnd$2;
        VarHandle.storeStoreFence();
        windowRootView2.getViewTreeObserver().addOnGlobalLayoutListener(oplusKeyguardAppearAnimControllerImpl$runRunnableAfterGlobalLayoutOrAlreadyShown$globalLayoutListener$1);
        oplusKeyguardAppearAnimControllerImpl.mainHandler.postDelayed(anonymousClass1, 800L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AODDisplayUtil getAodDisplayUtil() {
        return (AODDisplayUtil) this.aodDisplayUtil$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SyncRtSurfaceTransactionApplier getSyncFrameApplier() {
        return (SyncRtSurfaceTransactionApplier) this.syncFrameApplier$delegate.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x009a  */
    @Override // com.android.systemui.keyguard.anim.IOplusKeyguardAppearAnimController
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void cancelAppearAnim(java.lang.String r7) {
        /*
            r6 = this;
            r6.cancelReason = r7
            android.content.Context r0 = r6.context
            com.oplus.systemui.aod.display.AODDisplayUtil r0 = com.oplus.systemui.aod.display.AODDisplayUtil.getInstance(r0)
            int r0 = r0.getAODProcessType()
            r1 = 0
            r2 = 1
            r3 = 2001(0x7d1, float:2.804E-42)
            if (r0 != r3) goto L38
            java.lang.String r0 = "FINGERPRINT_WAKING_UP"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r0)
            if (r0 == 0) goto L38
            com.oplus.systemui.aod.anim.OplusAODMaskAnimController$Companion r0 = com.oplus.systemui.aod.anim.OplusAODMaskAnimController.Companion
            android.content.Context r4 = r6.context
            com.oplus.systemui.aod.anim.OplusAODMaskAnimController r0 = r0.getInstance(r4)
            boolean r0 = r0.isAnimatorRunning()
            if (r0 == 0) goto L38
            com.oplus.systemui.aod.display.SmoothTransitionController$Companion r0 = com.oplus.systemui.aod.display.SmoothTransitionController.Companion
            android.content.Context r4 = r6.context
            com.oplus.systemui.aod.display.SmoothTransitionController r0 = r0.getInstance(r4)
            boolean r0 = r0.shouldWindowBeTransparent()
            if (r0 != 0) goto L38
            r0 = r2
            goto L39
        L38:
            r0 = r1
        L39:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "cancelAppearAnim reason="
            r4.<init>(r5)
            r4.append(r7)
            java.lang.String r5 = " isWakingUpFromFingerprintInFakeAOD="
            r4.append(r5)
            r4.append(r0)
            java.lang.String r4 = r4.toString()
            java.lang.String r5 = "OplusKeyguardAppearAnimControllerImpl"
            com.oplusos.keyguard.utils.KgdLogUtil.i(r5, r4)
            if (r0 == 0) goto L66
            dagger.Lazy r6 = r6.oplusKgdMaskInteractor
            java.lang.Object r6 = r6.get()
            com.oplus.systemui.keyguard.ui.interactor.OplusKgdMaskInteractor r6 = (com.oplus.systemui.keyguard.ui.interactor.OplusKgdMaskInteractor) r6
            com.oplus.systemui.keyguard.ui.interactor.OplusKgdMaskInteractor$MaskState r7 = com.oplus.systemui.keyguard.ui.interactor.OplusKgdMaskInteractor.MaskState.WORKSHOP_AOD
            java.lang.String r0 = "fpInFakeAOD"
            r6.updateMaskState(r7, r0, r2)
            return
        L66:
            java.lang.String r0 = "maskDimmingEnd"
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r0)
            if (r7 == 0) goto Lb8
            boolean r7 = r6.appearAnimStarted
            if (r7 != 0) goto Lb8
            android.content.Context r7 = r6.context
            com.oplus.systemui.aod.display.AODDisplayUtil r7 = com.oplus.systemui.aod.display.AODDisplayUtil.getInstance(r7)
            int r7 = r7.getAODProcessType()
            if (r7 != r3) goto Lb8
            com.oplus.systemui.keyguard.ui.interactor.OplusKgdMaskInteractor$Companion r7 = com.oplus.systemui.keyguard.ui.interactor.OplusKgdMaskInteractor.Companion
            r7.getClass()
            com.oplusos.systemui.common.feature.FlavorOneFeatureOption r7 = com.oplusos.systemui.common.feature.FlavorOneFeatureOption.INSTANCE
            r7.getClass()
            boolean r7 = com.oplusos.systemui.common.feature.FlavorOneFeatureOption.isFlavorOneDevice()
            if (r7 != 0) goto L9a
            com.oplusos.systemui.common.feature.FeatureOption r7 = com.oplusos.systemui.common.feature.FeatureOption.INSTANCE
            r7.getClass()
            boolean r7 = com.oplusos.systemui.common.feature.FeatureOption.isWhiteSwanFoldDevice()
            if (r7 == 0) goto Lb8
        L9a:
            com.oplus.systemui.aod.display.SmoothTransitionController$Companion r7 = com.oplus.systemui.aod.display.SmoothTransitionController.Companion
            android.content.Context r0 = r6.context
            com.oplus.systemui.aod.display.SmoothTransitionController r7 = r7.getInstance(r0)
            boolean r7 = r7.shouldWindowBeTransparent()
            if (r7 != 0) goto Lb8
            com.oplus.systemui.aod.display.AODDisplayUtil r7 = r6.getAodDisplayUtil()
            boolean r7 = r7.mKgShowingWhileGoingToSleep
            if (r7 != 0) goto Lb8
            r6.pendingDimmingEndCancel = r2
            java.lang.String r6 = "cancelAppearAnim before start, pendingDimmingEndCancel=true"
            com.oplusos.keyguard.utils.KgdLogUtil.i(r5, r6)
            return
        Lb8:
            r6.pendingDimmingEndCancel = r1
            com.oplus.systemui.keyguard.anim.OplusKeyguardAppearAnimControllerImpl$AppearAnimRunnerWrapper r6 = r6.appearRunnerWrapper
            r6.onAnimationCancelled()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.anim.OplusKeyguardAppearAnimControllerImpl.cancelAppearAnim(java.lang.String):void");
    }

    @Override // com.android.systemui.keyguard.anim.IOplusKeyguardAppearAnimController
    public IRemoteAnimationRunner getAppearRunner() {
        return this.appearRunnerWrapper;
    }

    public final void handleAppearAnimationEndInner(IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback) {
        OplusKeyguardViewMediatorExImpl oplusKeyguardViewMediatorExImpl = (OplusKeyguardViewMediatorExImpl) this.oplusKeyguardViewMediatorExImpl.get();
        int i = 0;
        if (oplusKeyguardViewMediatorExImpl.oneShotAnimRunning()) {
            oplusKeyguardViewMediatorExImpl.tryStartOneShotLock();
        } else {
            oplusKeyguardViewMediatorExImpl.sendMsgToLauncher("remoteAnimFinish", false);
        }
        boolean z = ((KeyguardUpdateMonitor) this.keyguardUpdateMonitor.get()).mKeyguardShowing;
        boolean z2 = ((KeyguardViewMediator) this.mKeyguardViewMediator.get()).mDeviceInteractive;
        if (z && !z2 && !isWakingUpFromFingerprint(false) && !getAodDisplayUtil().isOffWhileDreaming() && getAodDisplayUtil().isWorkshopProcessType()) {
            SmoothTransitionController.Companion.getInstance(this.context).setPowerOffUiStateFromRemoteTransition();
        }
        KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(i);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        companion.postOnMainThreadImmediately(anonymousClass1);
        if (iRemoteAnimationFinishedCallback != null) {
            try {
                iRemoteAnimationFinishedCallback.onAnimationFinished();
            } catch (RemoteException unused) {
            }
        }
    }

    @Override // com.android.systemui.keyguard.anim.IOplusKeyguardAppearAnimController
    public final boolean isAppearAnimStarted() {
        return this.appearAnimStarted;
    }

    public final boolean isWakingUpFromFingerprint(boolean z) {
        WakefulnessModel wakefulnessModel = (WakefulnessModel) ((PowerInteractor) this.powerInteractor.get()).getDetailedWakefulness().getValue();
        boolean zIsTouchDownNow = ((OplusBiometricAuthController) this.oplusBiometricAuthController.get()).isTouchDownNow();
        boolean z2 = wakefulnessModel.isAwake() && wakefulnessModel.getLastWakeReason() == WakeSleepReason.OTHER && wakefulnessModel.getLastWakeReason().getPowerManagerWakeReason() == 98;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            String str = this.cancelReason;
            StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("isWakingUpFromFingerprint: touchNow=", " isWakingFromFingerprint=", " isNeedTouchNow=", zIsTouchDownNow, z2);
            sbM.append(z);
            sbM.append("cancelReason=");
            sbM.append(str);
            Log.d("SystemUi--Keyguard", "OplusKeyguardAppearAnimControllerImpl-->".concat(sbM.toString()));
        }
        return !z ? !(z2 || Intrinsics.areEqual(this.cancelReason, IOplusKeyguardAppearAnimController.CANCEL_REASON_FINGERPRINT_WAKING_UP)) : !(zIsTouchDownNow && (z2 || Intrinsics.areEqual(this.cancelReason, IOplusKeyguardAppearAnimController.CANCEL_REASON_FINGERPRINT_WAKING_UP)));
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AppearAnimRunnerWrapper extends OplusKgdRemoteAnimationRunner {
        private IRemoteAnimationRunner curRunner;

        public AppearAnimRunnerWrapper() {
        }

        public void onAnimationCancelled() {
            IRemoteAnimationRunner iRemoteAnimationRunner = this.curRunner;
            if (iRemoteAnimationRunner != null) {
                iRemoteAnimationRunner.onAnimationCancelled();
            }
            this.curRunner = null;
            OplusKeyguardAppearAnimControllerImpl.this.appearAnimStarted = false;
        }

        public void onAnimationStart(int i, RemoteAnimationTarget[] remoteAnimationTargetArr, RemoteAnimationTarget[] remoteAnimationTargetArr2, RemoteAnimationTarget[] remoteAnimationTargetArr3, final IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback) {
            OplusKeyguardAppearAnimControllerImpl.this.cancelReason = null;
            OplusKeyguardAppearAnimControllerImpl.this.appearAnimStarted = true;
            int aODProcessType = AODDisplayUtil.getInstance(OplusKeyguardAppearAnimControllerImpl.this.context).getAODProcessType();
            boolean z = ((KeyguardViewMediator) OplusKeyguardAppearAnimControllerImpl.this.mKeyguardViewMediator.get()).mDeviceInteractive;
            boolean zIsWakingUpFromFingerprint = OplusKeyguardAppearAnimControllerImpl.this.isWakingUpFromFingerprint(true);
            OplusChargeAnimController$$ExternalSyntheticOutline0.m(OplusKeyguardAppearAnimControllerImpl.TAG, KeyguardLogger$$ExternalSyntheticOutline0.m("AppearAnim onAnimationStart aodType=", aODProcessType, " interactive=", " wakingUpByFP=", z), zIsWakingUpFromFingerprint);
            if (z && !zIsWakingUpFromFingerprint) {
                OplusKeyguardAppearAnimControllerImpl.access$handleAppearAnimationEnd(OplusKeyguardAppearAnimControllerImpl.this, iRemoteAnimationFinishedCallback);
                return;
            }
            boolean z2 = AODDisplayUtil.getInstance(OplusKeyguardAppearAnimControllerImpl.this.context).mWindowAlreadyShown;
            OplusKeyguardAppearAnimControllerImpl oplusKeyguardAppearAnimControllerImpl = OplusKeyguardAppearAnimControllerImpl.this;
            if (z2) {
                OplusKeyguardAppearAnimControllerImpl.access$handleAppearAnimationEnd(oplusKeyguardAppearAnimControllerImpl, iRemoteAnimationFinishedCallback);
                return;
            }
            ((OplusKeyguardViewMediatorExImpl) oplusKeyguardAppearAnimControllerImpl.oplusKeyguardViewMediatorExImpl.get()).tryStartOneShotLock();
            IRemoteAnimationRunner panoramicAodAppearAnimRunner = (aODProcessType == 4001 || aODProcessType == 5002) ? OplusKeyguardAppearAnimControllerImpl.this.new PanoramicAodAppearAnimRunner() : OplusKeyguardAppearAnimControllerImpl.this.new WorkShopAodAppearAnimRunner();
            this.curRunner = panoramicAodAppearAnimRunner;
            final OplusKeyguardAppearAnimControllerImpl oplusKeyguardAppearAnimControllerImpl2 = OplusKeyguardAppearAnimControllerImpl.this;
            panoramicAodAppearAnimRunner.onAnimationStart(i, remoteAnimationTargetArr, remoteAnimationTargetArr2, remoteAnimationTargetArr3, new IRemoteAnimationFinishedCallback.Stub() { // from class: com.oplus.systemui.keyguard.anim.OplusKeyguardAppearAnimControllerImpl$AppearAnimRunnerWrapper$onAnimationStart$1
                public void onAnimationFinished() {
                    this.this$0.curRunner = null;
                    OplusKeyguardAppearAnimControllerImpl.access$handleAppearAnimationEnd(oplusKeyguardAppearAnimControllerImpl2, iRemoteAnimationFinishedCallback);
                }
            });
        }

        @Override // com.android.systemui.keyguard.anim.transition.OplusKgdRemoteAnimationRunner
        public void onAnimationStart(TransitionInfo transitionInfo, int i, RemoteAnimationTarget[] remoteAnimationTargetArr, RemoteAnimationTarget[] remoteAnimationTargetArr2, RemoteAnimationTarget[] remoteAnimationTargetArr3, IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback) {
            if (AODDisplayUtil.getInstance(OplusKeyguardAppearAnimControllerImpl.this.context).isPanoramicProcessType() && !AODDisplayUtil.getInstance(OplusKeyguardAppearAnimControllerImpl.this.context).isNoneLocalHbmPanoramicTypeHasMask() && transitionInfo.getType() == 6 && (transitionInfo.getFlags() & 2048) != 0) {
                KgdLogUtil.w(OplusKeyguardAppearAnimControllerImpl.TAG, "AppearAnim onAnimationStart in change type, oneShot!");
                OplusKeyguardAppearAnimControllerImpl.access$handleAppearAnimationEnd(OplusKeyguardAppearAnimControllerImpl.this, iRemoteAnimationFinishedCallback);
                return;
            }
            OplusTransitionExtendedInfo extendedInfo = OplusTransitionExtendedInfoUtil.getExtendedInfo(transitionInfo);
            OplusKeyguardAppearAnimControllerImpl.this.isInRecentTransition = extendedInfo != null ? Boolean.valueOf(Integer.valueOf(extendedInfo.getFlags() & 131072).equals(131072)) : null;
            OplusKeyguardAppearAnimControllerImpl.this.isHasStartingSurfaceOnBottom = extendedInfo != null ? Boolean.valueOf(Integer.valueOf(extendedInfo.getFlags() & 2097152).equals(2097152)) : null;
            onAnimationStart(i, remoteAnimationTargetArr, remoteAnimationTargetArr2, remoteAnimationTargetArr3, iRemoteAnimationFinishedCallback);
        }
    }
}
