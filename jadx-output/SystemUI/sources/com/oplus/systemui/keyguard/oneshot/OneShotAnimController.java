package com.oplus.systemui.keyguard.oneshot;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.os.SystemProperties;
import android.os.Trace;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.Log;
import android.view.SurfaceControl;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.settingslib.metadata.BundlesKt;
import com.android.systemui.bluetooth.qsdialog.DeviceItem$$ExternalSyntheticOutline0;
import com.android.systemui.communal.widgets.CommunalWidgetHost$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.shared.model.TransitionState;
import com.android.systemui.keyguard.shared.model.TransitionStep;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.oplus.charge.viewmodel.OplusChargeAnimController$$ExternalSyntheticOutline0;
import com.oplus.flexibletask.utils.FlexibleUtils;
import com.oplus.keyguard.KeyguardVFXController$$ExternalSyntheticOutline0;
import com.oplus.keyguard.binder.WallpaperHardwareBufferBinder;
import com.oplus.keyguard.binder.WallpaperPeerTransfer;
import com.oplus.keyguard.binder.WallpaperSoftwareBitmapBinder;
import com.oplus.keyguard.plugin.ClockPlugin;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController;
import com.oplus.keyguard.utils.KeyguardRapidUnlockUtils;
import com.oplus.onehanded.OneHandedConstant;
import com.oplus.systemui.FoldExpandedRotationLockController;
import com.oplus.systemui.aod.aodclock.constant.AodData;
import com.oplus.systemui.aod.display.AODDisplayUtil;
import com.oplus.systemui.aod.display.SmoothTransitionController;
import com.oplus.systemui.keyguard.OplusKeyguardViewMediatorExImpl;
import com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockControllerImpl;
import com.oplus.systemui.keyguard.clockstyle.KeyguardWallpaperDeliveryController;
import com.oplus.systemui.keyguard.helper.LauncherMessenger;
import com.oplus.systemui.keyguard.launcher.flag.OplusLauncherFlag;
import com.oplus.systemui.keyguard.oneshot.OneShotSurfaceHelper;
import com.oplus.systemui.keyguard.oneshot.data.ClockStatusData;
import com.oplus.systemui.keyguard.oneshot.data.OneShotRequest;
import com.oplus.systemui.keyguard.oneshot.data.OneShotState;
import com.oplus.systemui.keyguard.wallpaper.OplusLockScreenWallpaperController;
import com.oplus.systemui.keyguard.wallpaper.OplusWallpaperBitmapUtil;
import com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManager;
import com.oplus.systemui.panelanimation.platformblur.PlatformBlurManagerImpl;
import com.oplus.util.OplusPlatformLevelUtils;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OneShotAnimController implements LauncherMessenger.OneShotReplyListener, LauncherMessenger.OnEventListener {
    public static final Companion Companion = new Companion();
    private static final String IS_UNLOCK_ONESHOT = "isUnlockOneShot";
    private static final String KEY_CLOCK_STYLE_CONFIG = "clockStyleConfig";
    private static final String KEY_IS_LAUNCHER_ANIM_RUNNING = "isLauncherAnimRunning";
    private static final String KEY_IS_ONE_SHOT_ANIM = "isOneShotAnim";
    private static final String KEY_STYLE_DATA = "styleData";
    private static final String METHOD_ON_CALL_SET_LAUNCHER_ANIM_RUNNING = "setLauncherAnimToClockPlugin";
    private static final String METHOD_ON_CALL_SET_ONE_SHOT_STATE = "setOneShotState";
    private static final String REASON_NORMAL = "Normal";
    private static final String REASON_OFF_WHILE_DREAMING = "OffWhileDreaming";
    private static final String REASON_TIMEOUT = "Timeout";
    private static final String TAG = "OneShotAnimController";
    public final int animLevel;
    private final Lazy aodDisplayUtil$delegate;
    private Context appContext;
    public volatile boolean awaitingFoldReaskAnswer;
    private Bundle bigClockPositionParamsSendToLauncher;
    private Bitmap cachedWallpaperBitmap;
    public volatile boolean canCleanWillLauncherSupportRapidUnlockOneShot;
    private final dagger.Lazy clockPluginLazy;
    private Context context;
    public boolean currentOccluded;
    private OneShotRequest currentOneShotRequest;
    public volatile boolean discardOneShotAnswers;
    private final Runnable foldReaskRunnable;
    private OneShotRequest headOneShotRequest;
    public volatile boolean isFullyAwake;
    public boolean isLauncherSupportOneShotOnSync;
    public volatile boolean isNeedRefreshOneshotSupport;
    private final dagger.Lazy keyguardClockViewModelLazy;
    private final dagger.Lazy keyguardStateController;
    private final dagger.Lazy keyguardStyleClockControllerImpl;
    private final dagger.Lazy keyguardTransitionInteractorLazy;
    private final dagger.Lazy keyguardUpdateMonitor;
    public long lastGeneratedId;
    public boolean lastLauncherAnimRunning;
    public long lastSoftwareLiveWallpaperSendUptime;
    private Runnable launcherAnimReleaseRunnable;
    private LauncherMessenger launcherMessenger;
    private volatile SurfaceControl launcherTaskSurfaceControl;
    public boolean liveWallpaperSendInFlight;
    private final Object liveWallpaperSendLock;
    private final OneShotAnimController$mainHandler$1 mainHandler;
    private final OneShotAnimState oneShotAnimState;
    private final dagger.Lazy oplusKeyguardViewMediatorExLazy;
    private final dagger.Lazy oplusLockScreenWallpaperController;
    public volatile boolean pendingAodSettleAfterLockStart;
    public volatile boolean pendingBiometricSyncDelay;
    private final dagger.Lazy platformBlurManagerImpl;
    private final OneShotSurfaceHelper surfaceHelper;
    private Runnable trimMemoryRunnable;
    public int uiStateSendToLauncher;
    private volatile Bundle unlockReplyData;
    private Runnable unlockRunnable;
    private final KeyguardUpdateMonitorCallback updateMonitorCallback;
    private final WakefulnessLifecycle.Observer wakeUpObserver;
    private final dagger.Lazy wakefulnessLifecycle;
    private final Object wallpaperBitmapLock;
    private final OneShotAnimController$wallpaperColorManagerCallback$1 wallpaperColorManagerCallback;
    public boolean willLauncherSupportOneShot;
    public boolean willLauncherSupportRapidUnlockOneShot;
    public int workshopAodDuration;
    public int workshopAodTranslateX;
    public int workshopAodTranslateY;
    public final boolean isLockAnimEnabled = SystemProperties.getBoolean("persist.debug.oneshot.lock.enabled", true);
    private final Object idLock = new Object();
    public int clockSizeSendToLauncher = -1;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public abstract /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OneShotState.values().length];
            try {
                OneShotState oneShotState = OneShotState.IDLE;
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                OneShotState oneShotState2 = OneShotState.IDLE;
                iArr[7] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                OneShotState oneShotState3 = OneShotState.IDLE;
                iArr[8] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                OneShotState oneShotState4 = OneShotState.IDLE;
                iArr[6] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                OneShotState oneShotState5 = OneShotState.IDLE;
                iArr[4] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                OneShotState oneShotState6 = OneShotState.IDLE;
                iArr[1] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                OneShotState oneShotState7 = OneShotState.IDLE;
                iArr[3] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                OneShotState oneShotState8 = OneShotState.IDLE;
                iArr[2] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                OneShotState oneShotState9 = OneShotState.IDLE;
                iArr[5] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.oneshot.OneShotAnimController$init$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ Object $context;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ OneShotAnimController this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    this.this$0.readAndCacheWallpaperBitmap((Context) this.$context, false);
                    break;
                case 1:
                    KgdLogUtil.i(OneShotAnimController.TAG, "notifyLauncherSurfaceControl(" + ((SurfaceControl) this.$context) + ")");
                    SurfaceControl launcherTaskSurfaceControl = this.this$0.getLauncherTaskSurfaceControl();
                    if (launcherTaskSurfaceControl != null && launcherTaskSurfaceControl != ((SurfaceControl) this.$context)) {
                        launcherTaskSurfaceControl.release();
                    }
                    this.this$0.setLauncherTaskSurfaceControl((SurfaceControl) this.$context);
                    Bundle bundle = this.this$0.unlockReplyData;
                    this.this$0.unlockReplyData = null;
                    if (bundle != null) {
                        OneShotState oneShotState = this.this$0.getOneShotState();
                        OneShotState oneShotState2 = OneShotState.UNLOCK_PENDING_READY;
                        OneShotAnimController oneShotAnimController = this.this$0;
                        if (oneShotState != oneShotState2) {
                            KgdLogUtil.w(OneShotAnimController.TAG, "notifyLauncherSurfaceControl: drop stale unlock_ready, oneShotState=" + oneShotAnimController.getOneShotState());
                            break;
                        } else {
                            oneShotAnimController.onUnlockReady(bundle, true);
                            break;
                        }
                    }
                    break;
                case 2:
                    if (!Intrinsics.areEqual((String) this.$context, "UnlockAnimEnd_AtKgdShowing") && !Intrinsics.areEqual((String) this.$context, "LockAnimEnd_AtKgdShowing")) {
                        KeyguardVFXController$$ExternalSyntheticOutline0.m("onAnimRelease: keep suppress depth after unlock-to-launcher, reason=", (String) this.$context, OneShotAnimController.TAG);
                        break;
                    } else {
                        ((KeyguardStyleClockControllerImpl) this.this$0.keyguardStyleClockControllerImpl.get()).setSuppressDepthSceneryShowing(false, "unlockOneShot:" + ((String) this.$context), true);
                        break;
                    }
                case 3:
                    LauncherMessenger launcherMessenger = this.this$0.launcherMessenger;
                    if (launcherMessenger != null) {
                        LauncherMessenger.sendOneShotMessage$default(launcherMessenger, 1103, null, 6);
                    }
                    this.this$0.setOneShotState(OneShotState.IDLE, "la_anim_release runnable run from " + ((OneShotState) this.$context));
                    break;
                default:
                    ViewTreeObserver viewTreeObserver = ((View) this.$context).getViewTreeObserver();
                    View view = (View) this.$context;
                    OneShotAnimController oneShotAnimController2 = this.this$0;
                    OneShotAnimController$startLockAnim$3$1$1 oneShotAnimController$startLockAnim$3$1$1 = new OneShotAnimController$startLockAnim$3$1$1();
                    oneShotAnimController$startLockAnim$3$1$1.$it = view;
                    oneShotAnimController$startLockAnim$3$1$1.this$0 = oneShotAnimController2;
                    VarHandle.storeStoreFence();
                    viewTreeObserver.addOnPreDrawListener(oneShotAnimController$startLockAnim$3$1$1);
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.oneshot.OneShotAnimController$startLockAnim$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes4.dex */
    public final class RunnableC20741 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ OneShotAnimController this$0;

        public /* synthetic */ RunnableC20741(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    this.this$0.startLockAnim();
                    break;
                case 1:
                    if (this.this$0.awaitingFoldReaskAnswer) {
                        OneShotAnimController.access$sendMsgAskOneshotSupport(this.this$0);
                        break;
                    }
                    break;
                case 2:
                    if (this.this$0.isOneShotFeatureEnabled()) {
                        KgdLogUtil.i(OneShotAnimController.TAG, "foldReaskRunnable: re-ask oneshot support after fold");
                        this.this$0.awaitingFoldReaskAnswer = true;
                        OneShotAnimController.access$sendMsgAskOneshotSupport(this.this$0);
                        OneShotAnimController$mainHandler$1 oneShotAnimController$mainHandler$1 = this.this$0.mainHandler;
                        OneShotAnimController oneShotAnimController = this.this$0;
                        RunnableC20741 runnableC20741 = new RunnableC20741(1);
                        runnableC20741.this$0 = oneShotAnimController;
                        VarHandle.storeStoreFence();
                        oneShotAnimController$mainHandler$1.postDelayed(runnableC20741, 200L);
                        break;
                    }
                    break;
                case 3:
                    this.this$0.handleFoldModeChanged();
                    break;
                case 4:
                    OneShotAnimController.access$sendMsgAskOneshotSupport(this.this$0);
                    break;
                default:
                    OneShotAnimController.access$sendMsgAskOneshotSupport(this.this$0);
                    sendEmptyMessageDelayed(3000, 200L);
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.oneshot.OneShotAnimController$startUnlockAnim$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    public final class RunnableC20751 implements Runnable {
        public /* synthetic */ float $followHandProgress;
        public /* synthetic */ Runnable $runnable;
        public /* synthetic */ float $velocity;
        public /* synthetic */ OneShotAnimController this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.startUnlockAnim(this.$runnable, this.$velocity, this.$followHandProgress);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.oneshot.OneShotAnimController$updateUiStateToLauncherAsync$1, reason: invalid class name and case insensitive filesystem */
    public final class RunnableC20761 implements Runnable {
        public /* synthetic */ int $clockSize;
        public /* synthetic */ Bundle $keyguardBigClockPositionParams;
        public /* synthetic */ String $reason;
        public /* synthetic */ int $uiState;
        public /* synthetic */ boolean $updateStyleData;
        public /* synthetic */ boolean $updateUiState;
        public /* synthetic */ OneShotAnimController this$0;

        @Override // java.lang.Runnable
        public final void run() {
            if (this.$updateUiState) {
                this.this$0.getKeyguardClockStatusData().update(this.$uiState, this.$clockSize, this.$keyguardBigClockPositionParams, null);
                OneShotAnimController oneShotAnimController = this.this$0;
                oneShotAnimController.uiStateSendToLauncher = this.$uiState;
                oneShotAnimController.clockSizeSendToLauncher = this.$clockSize;
                oneShotAnimController.bigClockPositionParamsSendToLauncher = this.$keyguardBigClockPositionParams;
            }
            Bundle bundle = new Bundle();
            this.this$0.getKeyguardClockStatusData().updateToBundle(bundle, this.$updateUiState, this.$updateStyleData);
            Set<String> setKeySet = bundle.keySet();
            StringBuilder sb = new StringBuilder("updateUiStateToLauncherAsync: Bundle data contents:\n");
            for (String str : setKeySet) {
                sb.append("  " + str + " = " + bundle.get(str) + OplusKeyguardSimInputViewController.LINE_BREAKS);
            }
            KgdLogUtil.i(OneShotAnimController.TAG, sb.toString());
            LauncherMessenger launcherMessenger = this.this$0.launcherMessenger;
            if (launcherMessenger != null) {
                LauncherMessenger.sendOneShotMessage$default(launcherMessenger, 1210, bundle, 4);
            }
            if (this.this$0.getOneShotState() == OneShotState.LOCK_ANIM_KEYGUARD || this.this$0.getOneShotState() == OneShotState.UNLOCK_ANIM_KEYGUARD) {
                this.this$0.sendKeyguardAnimEndTimeoutMessage();
            } else if (this.this$0.getOneShotState() == OneShotState.LOCK_ANIM_LAUNCHER || this.this$0.getOneShotState() == OneShotState.UNLOCK_ANIM_LAUNCHER) {
                this.this$0.sendLauncherAnimEndTimeoutMessage();
            }
            KgdLogUtil.i(OneShotAnimController.TAG, this.$reason + " keyguardClockStatusData = " + this.this$0.getKeyguardClockStatusData());
        }
    }

    public static Unit $r8$lambda$0_br52Gum8DIOARlR0S_iYzJHV4(OneShotAnimController oneShotAnimController) {
        Runnable runnable = oneShotAnimController.unlockRunnable;
        if (runnable != null) {
            runnable.run();
        }
        oneShotAnimController.unlockRunnable = null;
        SurfaceControl keyguardClockSurfaceControl = oneShotAnimController.surfaceHelper.getKeyguardClockSurfaceControl();
        if (keyguardClockSurfaceControl != null) {
            Bundle bundle = new Bundle();
            bundle.putParcelable(LauncherMessenger.KEY_SURFACE_VIEW_HOST_CONTROL, keyguardClockSurfaceControl);
            LauncherMessenger launcherMessenger = oneShotAnimController.launcherMessenger;
            if (launcherMessenger != null) {
                LauncherMessenger.sendOneShotMessage$default(launcherMessenger, 1250, bundle, 4);
            }
        } else {
            KgdLogUtil.e(TAG, "ERROR: unlockReadyOneshot, keyguard clock SurfaceControl null");
        }
        if (oneShotAnimController.pendingBiometricSyncDelay) {
            LauncherMessenger launcherMessenger2 = oneShotAnimController.launcherMessenger;
            if (launcherMessenger2 != null) {
                LauncherMessenger.sendOneShotMessage$default(launcherMessenger2, 1010, null, 6);
            }
            oneShotAnimController.clearPendingBiometricSyncDelay("unlock_start_delay sent");
        }
        oneShotAnimController.sendKeyguardAnimEndTimeoutMessage();
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$Cd3PwJjBp_MHj4MgXCxzcMbXWW8(OneShotAnimController oneShotAnimController, String str) {
        oneShotAnimController.surfaceHelper.clearLauncherVHSC(str);
        oneShotAnimController.sendCancelToLauncher();
        oneShotAnimController.releaseLauncherTaskSurfaceControl();
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$FHlxUMo3YfmZ5TpngHgx2DIkCNI(OneShotAnimController oneShotAnimController, OneShotState oneShotState) {
        OneShotState oneShotState2 = oneShotAnimController.getOneShotState();
        KgdLogUtil.i(TAG, "onLockPendingReleaseSyncComplete, oneShotState = " + oneShotState2 + ", animEndState = " + oneShotState);
        if (oneShotState2 == OneShotState.UNLOCK_ANIM_LAUNCHER) {
            OneShotSurfaceHelper oneShotSurfaceHelper = oneShotAnimController.surfaceHelper;
            OneShotSurfaceHelper.Companion companion = OneShotSurfaceHelper.Companion;
            oneShotSurfaceHelper.showLauncherClockVHSC("onLockPendingReleaseSyncComplete re-interrupt", false);
        } else {
            Runnable runnable = oneShotAnimController.launcherAnimReleaseRunnable;
            if (runnable != null) {
                oneShotAnimController.surfaceHelper.clearLauncherVHSC("onLauncherLockAnimEnd " + oneShotState);
                runnable.run();
                oneShotAnimController.mainHandler.removeMessages(FlexibleUtils.FLEXIBLE_TASK_MINI_EVENT);
            }
            oneShotAnimController.launcherAnimReleaseRunnable = null;
            ((KeyguardStyleClockControllerImpl) oneShotAnimController.keyguardStyleClockControllerImpl.get()).setSuppressDepthSceneryShowing(false, "lockOneShot:" + oneShotAnimController.getOneShotState(), true);
        }
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$V34rLrDz388xDE91ksdwA5RumhY(OneShotAnimController oneShotAnimController) throws Resources.NotFoundException {
        ((KeyguardStyleClockControllerImpl) oneShotAnimController.keyguardStyleClockControllerImpl.get()).flushUnlockUiStateAfterOneShotReparent("startUnlockAnim-LOCK_ANIM_KEYGUARD");
        Runnable runnable = oneShotAnimController.unlockRunnable;
        if (runnable != null) {
            runnable.run();
        }
        oneShotAnimController.unlockRunnable = null;
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$WUW0EzuCDVoo4MTOImhc0ET9YjY(OneShotAnimController oneShotAnimController, String str) {
        String strM = FileProvider$$ExternalSyntheticOutline0.m("onAnimRelease afterSSG, ", str);
        if (((KeyguardUpdateMonitor) oneShotAnimController.keyguardUpdateMonitor.get()).mKeyguardShowing) {
            String strConcat = strM.concat(" keyguardShowing");
            if (oneShotAnimController.trimMemoryRunnable != null) {
                oneShotAnimController.trimMemoryRunnable = null;
                KgdLogUtil.i(TAG, "clearTrimMemoryRunnable: ".concat(strConcat));
            }
        } else {
            String strConcat2 = strM.concat(" unlocked");
            Runnable runnable = oneShotAnimController.trimMemoryRunnable;
            if (runnable != null) {
                oneShotAnimController.trimMemoryRunnable = null;
                KgdLogUtil.i(TAG, "runTrimMemoryRunnable: ".concat(strConcat2));
                runnable.run();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [com.oplus.systemui.keyguard.oneshot.OneShotAnimController$mainHandler$1] */
    public OneShotAnimController(OneShotAnimState oneShotAnimState, OneShotSurfaceHelper oneShotSurfaceHelper, dagger.Lazy lazy, dagger.Lazy lazy2, dagger.Lazy lazy3, dagger.Lazy lazy4, dagger.Lazy lazy5, dagger.Lazy lazy6, dagger.Lazy lazy7, dagger.Lazy lazy8, dagger.Lazy lazy9, dagger.Lazy lazy10) {
        this.oneShotAnimState = oneShotAnimState;
        this.surfaceHelper = oneShotSurfaceHelper;
        this.keyguardStyleClockControllerImpl = lazy;
        this.keyguardClockViewModelLazy = lazy2;
        this.oplusKeyguardViewMediatorExLazy = lazy3;
        this.keyguardTransitionInteractorLazy = lazy4;
        this.clockPluginLazy = lazy5;
        this.oplusLockScreenWallpaperController = lazy6;
        this.wakefulnessLifecycle = lazy7;
        this.keyguardUpdateMonitor = lazy8;
        this.keyguardStateController = lazy9;
        this.platformBlurManagerImpl = lazy10;
        final Looper mainLooper = Looper.getMainLooper();
        this.mainHandler = new Handler(mainLooper) { // from class: com.oplus.systemui.keyguard.oneshot.OneShotAnimController$mainHandler$1
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                int i = message.what;
                OneShotAnimController oneShotAnimController = this.this$0;
                if (i == 3000) {
                    OneShotAnimController.access$sendMsgAskOneshotSupport(oneShotAnimController);
                    return;
                }
                switch (i) {
                    case 1000:
                        if (oneShotAnimController.getOneShotState() != OneShotState.UNLOCK_PENDING_READY) {
                            KgdLogUtil.i("OneShotAnimController", "ERROR: handleMessage(" + message.what + "), should fix when oneShotState = " + oneShotAnimController.getOneShotState());
                            break;
                        } else {
                            oneShotAnimController.unlockReadyNormal("waiting for unlock_ready 200ms timeout");
                            oneShotAnimController.sendErrorMsgToLauncher(100);
                            break;
                        }
                    case 1001:
                        KgdLogUtil.e("OneShotAnimController", "ERROR: handleMessage(" + i + "), oneShotState = " + oneShotAnimController.getOneShotState() + ", ClockView should callback onAnimationEnd()");
                        if (oneShotAnimController.getOneShotState() == OneShotState.UNLOCK_ANIM_KEYGUARD) {
                            oneShotAnimController.onClockViewUnlockAnimEnd("2000ms timeout");
                        } else if (oneShotAnimController.getOneShotState() == OneShotState.LOCK_ANIM_KEYGUARD) {
                            oneShotAnimController.onClockViewLockAnimEnd("2000ms timeout");
                        } else {
                            KgdLogUtil.i("OneShotAnimController", "ERROR: handleMessage(" + message.what + "), should fix when oneShotState = " + oneShotAnimController.getOneShotState());
                        }
                        oneShotAnimController.releaseLauncherTaskSurfaceControl();
                        break;
                    case 1002:
                        KgdLogUtil.e("OneShotAnimController", "ERROR: handleMessage(" + i + "), oneShotState = " + oneShotAnimController.getOneShotState() + ", Launcher should response unlock_anim_release");
                        if (oneShotAnimController.getOneShotState() != OneShotState.UNLOCK_PENDING_RELEASE) {
                            KgdLogUtil.i("OneShotAnimController", "ERROR: handleMessage(" + message.what + "), should fix when oneShotState = " + oneShotAnimController.getOneShotState());
                            break;
                        } else {
                            OneShotAnimController.onAnimRelease$default(oneShotAnimController, "1000ms timeout", 2);
                            break;
                        }
                    default:
                        switch (i) {
                            case 2000:
                                if (oneShotAnimController.getOneShotState() != OneShotState.LOCK_PENDING_READY) {
                                    KgdLogUtil.i("OneShotAnimController", "ERROR: handleMessage(" + message.what + "), should fix when oneShotState = " + oneShotAnimController.getOneShotState());
                                    break;
                                } else {
                                    oneShotAnimController.setOneShotState(OneShotState.IDLE, "waiting for lock_ready 500ms timeout");
                                    oneShotAnimController.sendErrorMsgToLauncher(101);
                                    oneShotAnimController.clearSuppressDepthSceneryIfNeeded("lock_ready timeout");
                                    oneShotAnimController.restoreClockAfterLockOneShotFailed("lock_ready 500ms timeout");
                                    break;
                                }
                            case FlexibleUtils.FLEXIBLE_TASK_FULL_EVENT /* 2001 */:
                                if (oneShotAnimController.getOneShotState() != OneShotState.LOCK_ANIM_LAUNCHER && oneShotAnimController.getOneShotState() != OneShotState.UNLOCK_ANIM_LAUNCHER) {
                                    KgdLogUtil.i("OneShotAnimController", "ERROR: handleMessage(" + message.what + "), should fix when oneShotState = " + oneShotAnimController.getOneShotState());
                                    break;
                                } else {
                                    OneShotState oneShotState = oneShotAnimController.getOneShotState();
                                    oneShotAnimController.setOneShotState(OneShotState.IDLE, "waiting for la_anim_end 2500ms timeout");
                                    if (oneShotState == OneShotState.UNLOCK_ANIM_LAUNCHER) {
                                        ((KeyguardStyleClockControllerImpl) oneShotAnimController.keyguardStyleClockControllerImpl.get()).setKeyguardClockViewRootVisibility(0, "la_anim_end 2500ms timeout");
                                    } else {
                                        OneShotAnimController.access$showClockViewIfNeeded(oneShotAnimController);
                                        oneShotAnimController.clearSuppressDepthSceneryIfNeeded("la_anim_end timeout");
                                    }
                                    oneShotAnimController.sendErrorMsgToLauncher(103);
                                    break;
                                }
                                break;
                            case FlexibleUtils.FLEXIBLE_TASK_MINI_EVENT /* 2002 */:
                                KgdLogUtil.e("OneShotAnimController", "ERROR: handleMessage(" + i + "), oneShotState = " + oneShotAnimController.getOneShotState() + ", wait keyguard change to IDLE");
                                if (oneShotAnimController.getOneShotState() != OneShotState.LOCK_PENDING_RELEASE) {
                                    KgdLogUtil.i("OneShotAnimController", "ERROR: handleMessage(" + message.what + "), should fix when oneShotState = " + oneShotAnimController.getOneShotState());
                                    break;
                                } else {
                                    oneShotAnimController.launcherAnimReleaseRunnable = null;
                                    LauncherMessenger launcherMessenger = oneShotAnimController.launcherMessenger;
                                    if (launcherMessenger != null) {
                                        LauncherMessenger.sendOneShotMessage$default(launcherMessenger, 1103, null, 6);
                                    }
                                    oneShotAnimController.setOneShotState(OneShotState.IDLE, "send la_anim_release 1000ms timeout");
                                    oneShotAnimController.clearSuppressDepthSceneryIfNeeded("la_anim_release timeout");
                                    break;
                                }
                            default:
                                super.handleMessage(message);
                                break;
                        }
                }
            }
        };
        this.wallpaperBitmapLock = new Object();
        this.liveWallpaperSendLock = new Object();
        OneShotAnimController$wallpaperColorManagerCallback$1 oneShotAnimController$wallpaperColorManagerCallback$1 = new OneShotAnimController$wallpaperColorManagerCallback$1();
        oneShotAnimController$wallpaperColorManagerCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.wallpaperColorManagerCallback = oneShotAnimController$wallpaperColorManagerCallback$1;
        RunnableC20741 runnableC20741 = new RunnableC20741(2);
        runnableC20741.this$0 = this;
        VarHandle.storeStoreFence();
        this.foldReaskRunnable = runnableC20741;
        this.animLevel = SystemProperties.getInt("persist.sys.oplus.anim_level", -1);
        OneShotAnimController$$ExternalSyntheticLambda1 oneShotAnimController$$ExternalSyntheticLambda1 = new OneShotAnimController$$ExternalSyntheticLambda1(1);
        oneShotAnimController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.aodDisplayUtil$delegate = LazyKt__LazyJVMKt.lazy(oneShotAnimController$$ExternalSyntheticLambda1);
        this.isLauncherSupportOneShotOnSync = true;
        this.isFullyAwake = true;
        OneShotAnimController$updateMonitorCallback$1 oneShotAnimController$updateMonitorCallback$1 = new OneShotAnimController$updateMonitorCallback$1();
        oneShotAnimController$updateMonitorCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.updateMonitorCallback = oneShotAnimController$updateMonitorCallback$1;
        OneShotAnimController$wakeUpObserver$1 oneShotAnimController$wakeUpObserver$1 = new OneShotAnimController$wakeUpObserver$1();
        oneShotAnimController$wakeUpObserver$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.wakeUpObserver = oneShotAnimController$wakeUpObserver$1;
    }

    public static final void access$sendMsgAskOneshotSupport(OneShotAnimController oneShotAnimController) {
        oneShotAnimController.getClass();
        Bundle bundle = new Bundle();
        oneShotAnimController.getKeyguardClockStatusData().updateToBundle(bundle, false, true);
        LauncherMessenger launcherMessenger = oneShotAnimController.launcherMessenger;
        if (launcherMessenger != null) {
            LauncherMessenger.sendOneShotMessage$default(launcherMessenger, 1240, bundle, 4);
        }
    }

    public static final void access$showClockViewIfNeeded(OneShotAnimController oneShotAnimController) {
        TransitionStep transitionStep = (TransitionStep) ((KeyguardTransitionInteractor) oneShotAnimController.keyguardTransitionInteractorLazy.get()).getTransitionState().getValue();
        if (transitionStep.getTransitionState() == TransitionState.FINISHED) {
            if (transitionStep.getTo() == KeyguardState.LOCKSCREEN || (transitionStep.getTo() == KeyguardState.DOZING && oneShotAnimController.isOneShotAodMode())) {
                KgdLogUtil.w(TAG, "showClockViewIfNeeded(), current is LOCKSCREEN, show Clock View, reason=la_anim_end 2500ms timeout");
                oneShotAnimController.restoreClockAfterLockOneShotFailed("la_anim_end 2500ms timeout");
            }
        }
    }

    private final AODDisplayUtil getAodDisplayUtil() {
        return (AODDisplayUtil) this.aodDisplayUtil$delegate.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x000f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final android.graphics.Bitmap getCachedWallpaperBitmap() {
        /*
            r3 = this;
            java.lang.Object r0 = r3.wallpaperBitmapLock
            monitor-enter(r0)
            android.graphics.Bitmap r3 = r3.cachedWallpaperBitmap     // Catch: java.lang.Throwable -> L11
            r1 = 0
            if (r3 == 0) goto Lf
            boolean r2 = r3.isRecycled()     // Catch: java.lang.Throwable -> L11
            if (r2 != 0) goto Lf
            goto L13
        Lf:
            r3 = r1
            goto L13
        L11:
            r3 = move-exception
            goto L15
        L13:
            monitor-exit(r0)
            return r3
        L15:
            monitor-exit(r0)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.oneshot.OneShotAnimController.getCachedWallpaperBitmap():android.graphics.Bitmap");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OneShotState getOneShotState() {
        return this.oneShotAnimState.getOneShotState();
    }

    public static void interceptStartUnlockAnim$default(OneShotAnimController oneShotAnimController, Runnable runnable) {
        FoldExpandedRotationLockController.Companion.getInstance(oneShotAnimController.context).applyRotationLock(false);
        oneShotAnimController.clearPendingBiometricSyncDelay("interceptStartUnlockAnim");
        if (runnable != null) {
            runnable.run();
        }
    }

    public static /* synthetic */ void onAnimRelease$default(OneShotAnimController oneShotAnimController, String str, int i) {
        if ((i & 1) != 0) {
            str = REASON_NORMAL;
        }
        oneShotAnimController.onAnimRelease(str, false);
    }

    private final void setLauncherSupportOneShotOnSync(boolean z) {
        OplusLockIconView$$ExternalSyntheticOutline0.m5137m("set isLauncherSupportOneShotOnSync=", TAG, z);
        this.isLauncherSupportOneShotOnSync = z;
    }

    private final void setWillLauncherSupportOneShot(boolean z) {
        OplusLockIconView$$ExternalSyntheticOutline0.m5137m("set willLauncherSupportOneShot=", TAG, z);
        this.willLauncherSupportOneShot = z;
    }

    private final void setWillLauncherSupportRapidUnlockOneShot(boolean z) {
        OplusLockIconView$$ExternalSyntheticOutline0.m5137m("set willLauncherSupportRapidUnlockOneShot=", TAG, z);
        this.willLauncherSupportRapidUnlockOneShot = z;
    }

    public static /* synthetic */ void updateUiStateToLauncherAsync$default(OneShotAnimController oneShotAnimController, boolean z, int i, int i2, Bundle bundle, String str, int i3) {
        int i4 = (i3 & 2) != 0 ? -1 : i;
        int i5 = (i3 & 4) != 0 ? -1 : i2;
        if ((i3 & 8) != 0) {
            bundle = null;
        }
        oneShotAnimController.updateUiStateToLauncherAsync(z, i4, i5, bundle, true, 0L, str);
    }

    public final void appendWallpaperTransfer(Bundle bundle, Bitmap bitmap) {
        String packageName;
        WallpaperPeerTransfer.appendHardwareBufferIfPresent(bundle, bitmap);
        IBinder iBinderCreate = WallpaperHardwareBufferBinder.Companion.create(bitmap);
        if (iBinderCreate == null) {
            iBinderCreate = WallpaperSoftwareBitmapBinder.Companion.create(bitmap);
        }
        if (iBinderCreate != null) {
            bundle.putBinder(LauncherMessenger.KEY_WALLPAPER, iBinderCreate);
        } else {
            KgdLogUtil.w(TAG, "appendWallpaperTransfer: failed to create wallpaper binder");
        }
        Context context = this.context;
        if (context == null || (packageName = context.getPackageName()) == null) {
            return;
        }
        bundle.putString(WallpaperPeerTransfer.KEY_CALLING_PKG, packageName);
    }

    public final void bindKeyguardShadeWindowView() {
        this.surfaceHelper.bindKeyguardShadeWindowView(((KeyguardStyleClockControllerImpl) this.keyguardStyleClockControllerImpl.get()).getNotificationShadeWindowView());
    }

    public final Bundle buildStaticWallpaperBundle() {
        Bitmap andCacheWallpaperBitmap = null;
        if (KeyguardWallpaperDeliveryController.Companion.shouldEnableLiveWallpaperMixColorCore(((OplusLockScreenWallpaperController) this.oplusLockScreenWallpaperController.get()).isLiveWallpaper, ((KeyguardStyleClockControllerImpl) this.keyguardStyleClockControllerImpl.get()).getConfigName()).getEnabled()) {
            KgdLogUtil.i(TAG, "buildStaticWallpaperBundle: skip static wallpaper transfer for live wallpaper mix color");
            return null;
        }
        Bundle bundle = new Bundle();
        Bitmap cachedWallpaperBitmap = getCachedWallpaperBitmap();
        if (cachedWallpaperBitmap == null) {
            Context context = this.context;
            if (context != null) {
                andCacheWallpaperBitmap = readAndCacheWallpaperBitmap(context, true);
            }
        } else {
            andCacheWallpaperBitmap = cachedWallpaperBitmap;
        }
        if (andCacheWallpaperBitmap != null) {
            appendWallpaperTransfer(bundle, andCacheWallpaperBitmap);
        }
        bundle.putBoolean("isLiveWallpaper", false);
        bundle.putBoolean("isCacheCommand", false);
        return bundle;
    }

    public final Bitmap cacheWallpaperBitmap(Bitmap bitmap) {
        if (bitmap == null || bitmap.isRecycled()) {
            bitmap = null;
        }
        synchronized (this.wallpaperBitmapLock) {
            this.cachedWallpaperBitmap = bitmap;
        }
        return bitmap;
    }

    public final void clearKeyguardAnimEndTimeoutMessage() {
        removeMessages(1001);
    }

    public final void clearPendingBiometricSyncDelay(String str) {
        if (this.pendingBiometricSyncDelay) {
            this.pendingBiometricSyncDelay = false;
            KeyguardVFXController$$ExternalSyntheticOutline0.m("clearPendingBiometricSyncDelay: ", str, TAG);
        }
    }

    public final void clearSuppressDepthSceneryIfNeeded(String str) {
        ((KeyguardStyleClockControllerImpl) this.keyguardStyleClockControllerImpl.get()).setSuppressDepthSceneryShowing(false, "clearSuppress:".concat(str), true);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0308  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void doStartLockAnim(android.view.SurfaceControl r18) {
        /*
            Method dump skipped, instructions count: 840
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.oneshot.OneShotAnimController.doStartLockAnim(android.view.SurfaceControl):void");
    }

    public final OneShotState getCurrentOneShotState() {
        return this.oneShotAnimState.getOneShotState();
    }

    public final ClockStatusData getKeyguardClockStatusData() {
        return this.oneShotAnimState.getKeyguardClockStatusData();
    }

    public final boolean getLastLauncherAnimRunning() {
        return this.lastLauncherAnimRunning;
    }

    public final ClockStatusData getLauncherClockStatusData() {
        return this.oneShotAnimState.getLauncherClockStatusData();
    }

    public final SurfaceControl getLauncherTaskSurfaceControl() {
        return this.launcherTaskSurfaceControl;
    }

    public final int getPlatformGaussianLevel() {
        return this.oneShotAnimState.getPlatformGaussianLevel();
    }

    public final boolean getShouldBehindShowImmediate() {
        return getOneShotState() != OneShotState.IDLE;
    }

    public final OneShotSurfaceHelper getSurfaceHelper() {
        return this.surfaceHelper;
    }

    public final void handleFoldModeChanged() {
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isLargeScreenFolding()) {
            if (!Intrinsics.areEqual(Looper.myLooper(), getLooper())) {
                OneShotAnimController$mainHandler$1 oneShotAnimController$mainHandler$1 = this.mainHandler;
                RunnableC20741 runnableC20741 = new RunnableC20741(3);
                runnableC20741.this$0 = this;
                VarHandle.storeStoreFence();
                oneShotAnimController$mainHandler$1.post(runnableC20741);
                return;
            }
            KgdLogUtil.i(TAG, "handleFoldModeChanged, oneShotState=" + getOneShotState());
            removeCallbacks(this.foldReaskRunnable);
            this.awaitingFoldReaskAnswer = false;
            this.discardOneShotAnswers = true;
            resetWillLauncherSupportRapidUnlockOneShot();
            OneShotState oneShotState = getOneShotState();
            OneShotState oneShotState2 = OneShotState.IDLE;
            if (oneShotState != oneShotState2) {
                String str = "handleFoldModeChanged " + getOneShotState();
                removeMessages(1000);
                removeMessages(2000);
                clearKeyguardAnimEndTimeoutMessage();
                removeMessages(1002);
                removeMessages(FlexibleUtils.FLEXIBLE_TASK_FULL_EVENT);
                removeMessages(FlexibleUtils.FLEXIBLE_TASK_MINI_EVENT);
                sendCancelToLauncher();
                this.surfaceHelper.reparentToKeyguardWithClockWithoutSync();
                this.surfaceHelper.clearLauncherVHSC(str);
                releaseLauncherTaskSurfaceControl();
                setOneShotStateToClockPlugin(false);
                setOneShotState(oneShotState2, str);
                ((KeyguardStyleClockControllerImpl) this.keyguardStyleClockControllerImpl.get()).setKeyguardClockViewRootVisibility(0, str);
            }
            if (isOneShotFeatureEnabled()) {
                postDelayed(this.foldReaskRunnable, 200L);
            }
        }
    }

    public final void handleOffWhileDreamingIfNeeded(String str) {
        if (getAodDisplayUtil().isOffWhileDreaming()) {
            KgdLogUtil.i(TAG, "handleOffWhileDreamingIfNeeded(" + str + ") unhandled in " + getOneShotState());
            int iOrdinal = getOneShotState().ordinal();
            if (iOrdinal == 2) {
                onClockViewUnlockAnimEnd(REASON_OFF_WHILE_DREAMING + str);
                return;
            }
            if (iOrdinal == 3) {
                setOneShotState(OneShotState.IDLE, "OffWhileDreaming unlock_launcher");
                sendErrorMsgToLauncher(OneHandedConstant.ARROW_BITMAP_WIDTH);
                ((KeyguardStyleClockControllerImpl) this.keyguardStyleClockControllerImpl.get()).setKeyguardClockViewRootVisibility(0, "OffWhileDreaming unlock_launcher");
                clearSuppressDepthSceneryIfNeeded("OffWhileDreaming unlock_launcher");
                return;
            }
            if (iOrdinal == 6) {
                onClockViewLockAnimEnd(REASON_OFF_WHILE_DREAMING + str);
            } else {
                if (iOrdinal != 7) {
                    clearSuppressDepthSceneryIfNeeded("OffWhileDreaming " + getOneShotState());
                    return;
                }
                setOneShotState(OneShotState.IDLE, "OffWhileDreaming unlock_launcher");
                sendErrorMsgToLauncher(OneHandedConstant.ARROW_BITMAP_WIDTH);
                ((KeyguardStyleClockControllerImpl) this.keyguardStyleClockControllerImpl.get()).setKeyguardClockViewRootVisibility(0, "OffWhileDreaming lock_launcher");
                clearSuppressDepthSceneryIfNeeded("OffWhileDreaming lock_launcher");
            }
        }
    }

    public final void handleSleepOrOccluded(String str) {
        boolean z = ((KeyguardStateControllerImpl) ((KeyguardStateController) this.keyguardStateController.get())).mOccluded;
        int i = 0;
        boolean z2 = ((WakefulnessLifecycle) this.wakefulnessLifecycle.get()).getWakefulness() == 2 || ((WakefulnessLifecycle) this.wakefulnessLifecycle.get()).getWakefulness() == 1;
        boolean z3 = !getAodDisplayUtil().isOffWhileDreaming() && (getAodDisplayUtil().mPerformAodType == 2 || getAodDisplayUtil().isPanoramicPerformType());
        OneShotState oneShotState = getOneShotState();
        StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("handleSleepOrOccluded(occluded=", ", awake=", ", willShowPersistentAod=", z, z2);
        DeviceItem$$ExternalSyntheticOutline0.m(", reason=", str, ", oneShotState=", sbM, z3);
        sbM.append(oneShotState);
        KgdLogUtil.i(TAG, sbM.toString());
        if ((z && z2) || ((!z3 && str.equals("onStartedGoingToSleep")) || str.equals("OnOrGoingOrLeavingNtfCenter") || str.equals("PrimaryBouncerShowing"))) {
            OneShotState oneShotState2 = getOneShotState();
            OneShotState oneShotState3 = OneShotState.IDLE;
            if (oneShotState2 != oneShotState3) {
                String str2 = "handleSleepOrOccluded_" + getOneShotState();
                switch (getOneShotState().ordinal()) {
                    case 1:
                        removeMessages(1000);
                        this.unlockReplyData = null;
                        Runnable runnable = this.unlockRunnable;
                        if (runnable != null) {
                            runnable.run();
                        }
                        this.unlockRunnable = null;
                        releaseLauncherTaskSurfaceControl();
                        sendCancelToLauncher();
                        clearSuppressDepthSceneryIfNeeded(str2);
                        setOneShotState(oneShotState3, str2);
                        break;
                    case 2:
                    case 4:
                    case 6:
                        if (!str.equals("PrimaryBouncerShowing")) {
                            OneShotState oneShotState4 = getOneShotState();
                            OneShotState oneShotState5 = OneShotState.LOCK_ANIM_KEYGUARD;
                            boolean z4 = oneShotState4 == oneShotState5 || (getOneShotState() == OneShotState.UNLOCK_PENDING_RELEASE && ((KeyguardUpdateMonitor) this.keyguardUpdateMonitor.get()).mKeyguardShowing);
                            if (getOneShotState() == OneShotState.UNLOCK_PENDING_RELEASE) {
                                removeMessages(1002);
                            } else {
                                clearKeyguardAnimEndTimeoutMessage();
                            }
                            bindKeyguardShadeWindowView();
                            KeyguardStyleClockControllerImpl.setKeyguardStyleClockVisibility$default((KeyguardStyleClockControllerImpl) this.keyguardStyleClockControllerImpl.get(), 1, false, str2, 10);
                            if (z && getOneShotState() == oneShotState5) {
                                SurfaceControl clockSurfaceControl = this.surfaceHelper.getClockSurfaceControl();
                                if (clockSurfaceControl != null && clockSurfaceControl.isValid()) {
                                    new SurfaceControl.Transaction().hide(clockSurfaceControl).apply();
                                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                                        Log.d("SystemUi--Keyguard", "OneShotSurfaceHelper-->hideKeyguardClockVHSC: hidden");
                                    }
                                } else if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                                    Log.d("SystemUi--Keyguard", "OneShotSurfaceHelper-->hideKeyguardClockVHSC: sc is null or not valid, nothing to hide");
                                }
                            }
                            this.surfaceHelper.reparentClockToKeyguard(null);
                            sendCancelToLauncher();
                            FeatureOption.INSTANCE.getClass();
                            if (FeatureOption.isFoldDevice() && getOneShotState() == OneShotState.UNLOCK_ANIM_KEYGUARD) {
                                setOneShotStateToClockPlugin(false);
                            }
                            setOneShotStateToClockPlugin(false);
                            setOneShotState(oneShotState3, str2);
                            ((KeyguardStyleClockControllerImpl) this.keyguardStyleClockControllerImpl.get()).setKeyguardClockViewRootVisibility(0, str2);
                            if (z4) {
                                ((KeyguardStyleClockControllerImpl) this.keyguardStyleClockControllerImpl.get()).setOneShotAnimStateForWeather(11);
                                break;
                            }
                        }
                        break;
                    case 3:
                    case 7:
                    case 8:
                        OneShotState oneShotState6 = getOneShotState();
                        OneShotState oneShotState7 = OneShotState.LOCK_ANIM_LAUNCHER;
                        boolean z5 = oneShotState6 == oneShotState7 || getOneShotState() == OneShotState.LOCK_PENDING_RELEASE;
                        boolean z6 = getOneShotState() == oneShotState7;
                        OneShotState oneShotState8 = getOneShotState();
                        OneShotState oneShotState9 = OneShotState.LOCK_PENDING_RELEASE;
                        OneShotAnimController$mainHandler$1 oneShotAnimController$mainHandler$1 = this.mainHandler;
                        if (oneShotState8 == oneShotState9) {
                            oneShotAnimController$mainHandler$1.removeMessages(FlexibleUtils.FLEXIBLE_TASK_MINI_EVENT);
                        } else {
                            oneShotAnimController$mainHandler$1.removeMessages(FlexibleUtils.FLEXIBLE_TASK_FULL_EVENT);
                        }
                        if (z5) {
                            ((KeyguardStyleClockControllerImpl) this.keyguardStyleClockControllerImpl.get()).setOneShotAnimStateForWeather(11);
                        }
                        if (!z6 || !z) {
                            if (!z6) {
                                this.surfaceHelper.hideLauncherClockVHSC();
                                this.surfaceHelper.clearLauncherVHSC(str2);
                                sendCancelToLauncher();
                                releaseLauncherTaskSurfaceControl();
                                setOneShotState(oneShotState3, str2);
                                ((KeyguardStyleClockControllerImpl) this.keyguardStyleClockControllerImpl.get()).setKeyguardClockViewRootVisibility(0, str2);
                                break;
                            } else {
                                bindKeyguardShadeWindowView();
                                setOneShotState(oneShotState3, str2);
                                OneShotSurfaceHelper oneShotSurfaceHelper = this.surfaceHelper;
                                OneShotAnimController$$ExternalSyntheticLambda0 oneShotAnimController$$ExternalSyntheticLambda0 = new OneShotAnimController$$ExternalSyntheticLambda0(i);
                                oneShotAnimController$$ExternalSyntheticLambda0.f$0 = this;
                                oneShotAnimController$$ExternalSyntheticLambda0.f$1 = str2;
                                VarHandle.storeStoreFence();
                                oneShotSurfaceHelper.syncShowKeyguardClockAndHideLauncherVhsc(str2, oneShotAnimController$$ExternalSyntheticLambda0);
                                break;
                            }
                        } else {
                            this.surfaceHelper.hideLauncherClockVHSC();
                            this.surfaceHelper.clearLauncherVHSC(str2);
                            setOneShotState(oneShotState3, str2);
                            sendCancelToLauncher();
                            releaseLauncherTaskSurfaceControl();
                            ((KeyguardStyleClockControllerImpl) this.keyguardStyleClockControllerImpl.get()).setKeyguardClockViewRootVisibility(0, str2);
                            break;
                        }
                        break;
                    case 5:
                    default:
                        setOneShotState(oneShotState3, str2);
                        break;
                }
            }
        }
    }

    public final void init(Context context) {
        int i;
        this.context = context;
        this.appContext = context.getApplicationContext();
        LauncherMessenger companion = LauncherMessenger.Companion.getInstance(context);
        this.launcherMessenger = companion;
        if (companion != null) {
            companion.setOneShotReplyListener(this);
        }
        LauncherMessenger launcherMessenger = this.launcherMessenger;
        if (launcherMessenger != null) {
            launcherMessenger.registerOnEventListener(this);
        }
        bindKeyguardShadeWindowView();
        this.surfaceHelper.init();
        setPlatformGaussianLevel(OplusPlatformLevelUtils.getInstance(context).getPlatformGaussianLevel());
        if (isOneShotFeatureEnabled() && ((i = this.animLevel) == -1 ? getPlatformGaussianLevel() >= 2 : i <= 2)) {
            KeyguardThreadUtil.Companion companion2 = KeyguardThreadUtil.Companion;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
            anonymousClass1.this$0 = this;
            anonymousClass1.$context = context;
            VarHandle.storeStoreFence();
            companion2.runOnIOThread(anonymousClass1);
            OplusWallpaperColorManager.INSTANCE.addCallback(context, this.wallpaperColorManagerCallback);
        }
        ((KeyguardUpdateMonitor) this.keyguardUpdateMonitor.get()).registerCallback(this.updateMonitorCallback);
        ((WakefulnessLifecycle) this.wakefulnessLifecycle.get()).addObserver(this.wakeUpObserver);
        KgdLogUtil.i(TAG, "init completed");
    }

    public final boolean isLockInterceptScene() {
        return getOneShotState() == OneShotState.UNLOCK_ANIM_LAUNCHER;
    }

    public final boolean isLockOrInterruptScene() {
        OneShotState oneShotState = this.oneShotAnimState.getOneShotState();
        oneShotState.getClass();
        return oneShotState == OneShotState.UNLOCK_ANIM_LAUNCHER || oneShotState == OneShotState.LOCK_ANIM_LAUNCHER;
    }

    public final boolean isOneShotAodMode() {
        Context context = this.appContext;
        if (context == null) {
            return false;
        }
        AodData aodData = AodData.getInstance(context);
        return aodData.isWorkShopAod() || aodData.isPanoramicAod();
    }

    public final boolean isOneShotEnabled() {
        return this.oneShotAnimState.isOneShotEnabled();
    }

    public final boolean isOneShotFeatureEnabled() {
        this.oneShotAnimState.getClass();
        return OplusLauncherFlag.isOneShotEnabled();
    }

    public final boolean isUnlockOneShotFromClockReady() {
        int realUiState;
        return !this.pendingAodSettleAfterLockStart || !isOneShotAodMode() || (realUiState = ((KeyguardStyleClockControllerImpl) this.keyguardStyleClockControllerImpl.get()).getRealUiState()) == 3 || realUiState == 5 || realUiState == 2;
    }

    public final boolean isUnlockOrInterruptScene() {
        return this.oneShotAnimState.isUnlockOrInterruptScene();
    }

    public final boolean isUnlockScene() {
        return getOneShotState() == OneShotState.UNLOCK_ANIM_KEYGUARD;
    }

    public final void logOneShotCancelDiagnostics(String str) {
        boolean zHasMessages = hasMessages(1000);
        boolean zHasMessages2 = hasMessages(1001);
        boolean zHasMessages3 = hasMessages(1002);
        boolean zHasMessages4 = hasMessages(2000);
        boolean zHasMessages5 = hasMessages(FlexibleUtils.FLEXIBLE_TASK_FULL_EVENT);
        boolean zHasMessages6 = hasMessages(FlexibleUtils.FLEXIBLE_TASK_MINI_EVENT);
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" pendingTimeouts: unlockStart=");
        sb.append(zHasMessages);
        sb.append(", kgAnimEnd=");
        sb.append(zHasMessages2);
        OplusLockIconView$$ExternalSyntheticOutline0.m(", kgAnimRelease=", ", lockStart=", sb, zHasMessages3, zHasMessages4);
        sb.append(", laAnimEnd=");
        sb.append(zHasMessages5);
        sb.append(", laAnimRelease=");
        sb.append(zHasMessages6);
        KgdLogUtil.i(TAG, sb.toString());
        boolean z = false;
        View view = ((ClockPlugin) this.clockPluginLazy.get()).getView(0);
        OneShotState oneShotState = getOneShotState();
        boolean z2 = this.surfaceHelper.isClockTimeViewInSC;
        boolean zIsClockSurfaceActive = this.surfaceHelper.isClockSurfaceActive();
        boolean z3 = this.launcherAnimReleaseRunnable != null;
        SurfaceControl surfaceControl = this.launcherTaskSurfaceControl;
        if (surfaceControl != null && surfaceControl.isValid()) {
            z = true;
        }
        Integer numValueOf = view != null ? Integer.valueOf(view.getVisibility()) : null;
        String string = (numValueOf != null && numValueOf.intValue() == 0) ? "VISIBLE" : (numValueOf != null && numValueOf.intValue() == 4) ? "INVISIBLE" : (numValueOf != null && numValueOf.intValue() == 8) ? "GONE" : numValueOf == null ? "null" : numValueOf.toString();
        boolean z4 = this.isLauncherSupportOneShotOnSync;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(" diagnostics: oneShotState=");
        sb2.append(oneShotState);
        sb2.append(", clockInSC=");
        sb2.append(z2);
        OplusLockIconView$$ExternalSyntheticOutline0.m(", clockSCActive=", ", hasLaReleaseRunnable=", sb2, zIsClockSurfaceActive, z3);
        sb2.append(", launcherTaskSCValid=");
        sb2.append(z);
        sb2.append(", pluginViewVisibility=");
        sb2.append(string);
        sb2.append(", isLauncherSupportOneShotOnSync=");
        sb2.append(z4);
        KgdLogUtil.i(TAG, sb2.toString());
        ((KeyguardStyleClockControllerImpl) this.keyguardStyleClockControllerImpl.get()).checkStyleClockVisibility(str);
    }

    public final void markPendingBiometricSyncDelay(String str) {
        if (this.pendingBiometricSyncDelay || getOneShotState() != OneShotState.IDLE) {
            return;
        }
        this.pendingBiometricSyncDelay = true;
        KeyguardVFXController$$ExternalSyntheticOutline0.m("markPendingBiometricSyncDelay: ", str, TAG);
    }

    public final void notifyLauncherSurfaceControl(SurfaceControl surfaceControl) {
        SurfaceControl surfaceControl2 = (surfaceControl == null || !surfaceControl.isValid()) ? null : new SurfaceControl(surfaceControl, "OneShotLauncherTask");
        OneShotAnimController$mainHandler$1 oneShotAnimController$mainHandler$1 = this.mainHandler;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(1);
        anonymousClass1.$context = surfaceControl2;
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        Message messageObtain = Message.obtain(oneShotAnimController$mainHandler$1, anonymousClass1);
        messageObtain.setAsynchronous(true);
        sendMessage(messageObtain);
    }

    public final void notifyPanoramicUiDeBurnInTranslationY(float f) {
        OneShotSurfaceHelper.translateKeyguardSurfaceContainer$default(this.surfaceHelper, f);
    }

    public final void onAnimRelease(String str, boolean z) {
        KgdLogUtil.i(TAG, "onAnimRelease(), oneShotState = " + getOneShotState() + ", reason = " + str);
        if (getOneShotState() != OneShotState.UNLOCK_PENDING_RELEASE) {
            KgdLogUtil.e(TAG, "onAnimRelease: ERROR -> invalid oneShotState = " + getOneShotState() + ", skip");
            return;
        }
        setOneShotState(OneShotState.IDLE, "onAnimRelease, reason = " + str);
        if (z) {
            ((KeyguardStyleClockControllerImpl) this.keyguardStyleClockControllerImpl.get()).setOneShotAnimStateForWeather(11);
        }
        bindKeyguardShadeWindowView();
        removeMessages(1002);
        OneShotSurfaceHelper oneShotSurfaceHelper = this.surfaceHelper;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(2);
        anonymousClass1.$context = str;
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        oneShotSurfaceHelper.reparentClockToKeyguard(anonymousClass1);
        this.surfaceHelper.setAllowSetLauncherVHSCPosition(true);
        releaseLauncherTaskSurfaceControl();
        setOneShotStateToClockPlugin(false);
        OneShotSurfaceHelper oneShotSurfaceHelper2 = this.surfaceHelper;
        OneShotAnimController$$ExternalSyntheticLambda0 oneShotAnimController$$ExternalSyntheticLambda0 = new OneShotAnimController$$ExternalSyntheticLambda0(1);
        oneShotAnimController$$ExternalSyntheticLambda0.f$0 = this;
        oneShotAnimController$$ExternalSyntheticLambda0.f$1 = str;
        VarHandle.storeStoreFence();
        oneShotSurfaceHelper2.runWhenClockSurfaceSyncIdle(oneShotAnimController$$ExternalSyntheticLambda0);
    }

    public final void onAnimationCancel(Bundle bundle) {
        if (this.oneShotAnimState.isOneShotEnabled() && this.oneShotAnimState.isDigitalClock()) {
            if (!KeyguardRapidUnlockUtils.Companion.getInstance().hasResume) {
                FoldExpandedRotationLockController.Companion.getInstance(this.context).applyRotationLock(false);
            }
            if (bundle != null) {
                int i = bundle.getInt(LauncherMessenger.KEY_UI_STATE);
                int i2 = bundle.getInt(LauncherMessenger.KEY_CLOCK_SIZE);
                OplusChargeAnimController$$ExternalSyntheticOutline0.m(TAG, FloatList$$ExternalSyntheticOutline0.m("onAnimationCancel,uiState=", i, i2, ",clockSize=", ",isUnlockOneShot="), bundle.getBoolean(IS_UNLOCK_ONESHOT, true));
            }
        }
    }

    public final void onAnimationEnd(Bundle bundle) {
        boolean z;
        if (getOneShotState() != OneShotState.UNLOCK_ANIM_KEYGUARD && getOneShotState() != OneShotState.LOCK_ANIM_KEYGUARD) {
            KgdLogUtil.i(TAG, "onAnimationEnd, intercept cause by oneShotState = " + getOneShotState());
            if (this.oneShotAnimState.isOneShotEnabled() && this.oneShotAnimState.isDigitalClock() && !KeyguardRapidUnlockUtils.Companion.getInstance().hasResume) {
                FoldExpandedRotationLockController.Companion.getInstance(this.context).applyRotationLock(false);
                return;
            }
            return;
        }
        if (bundle != null) {
            int i = bundle.getInt(LauncherMessenger.KEY_UI_STATE);
            int i2 = bundle.getInt(LauncherMessenger.KEY_CLOCK_SIZE);
            OneShotState oneShotState = getOneShotState();
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("onAnimationEnd(), uiState = ", i, i2, ", clockSize = ", ", oneShotState = ");
            sbM.append(oneShotState);
            KgdLogUtil.i(TAG, sbM.toString());
            boolean z2 = true;
            if (i == 1) {
                z2 = i2 == 11 || i2 == 12 || i2 == 15;
                z = true;
            } else if (i == 2 || i == 3 || i == 5) {
                z = false;
            } else {
                z = false;
                z2 = false;
            }
            if (z2) {
                if (z) {
                    onClockViewUnlockAnimEnd(REASON_NORMAL);
                } else {
                    onClockViewLockAnimEnd(REASON_NORMAL);
                }
            }
        }
        FoldExpandedRotationLockController.Companion.getInstance(this.context).applyRotationLock(false);
    }

    public final void onAnimationStart(Bundle bundle) {
        if (this.oneShotAnimState.isOneShotEnabled() && this.oneShotAnimState.isDigitalClock()) {
            FoldExpandedRotationLockController.lockRotation$default(FoldExpandedRotationLockController.Companion.getInstance(this.context));
        }
    }

    public final void onClockViewLockAnimEnd(String str) {
        if (getOneShotState() != OneShotState.LOCK_ANIM_KEYGUARD) {
            return;
        }
        Trace.traceBegin(8L, "OneShotAnimController#onClockViewLockAnimEnd");
        KgdLogUtil.i(TAG, "onClockViewLockAnimEnd, state=" + getOneShotState() + ", reason=" + str);
        clearKeyguardAnimEndTimeoutMessage();
        LauncherMessenger launcherMessenger = this.launcherMessenger;
        if (launcherMessenger != null) {
            LauncherMessenger.sendOneShotMessage$default(launcherMessenger, 1002, null, 6);
        }
        setOneShotState(OneShotState.UNLOCK_PENDING_RELEASE, "onClockViewLockAnimEnd");
        KgdLogUtil.i(TAG, "onClockViewLockAnimEnd: LOCK_ANIM_KEYGUARD");
        onAnimRelease("LockAnimEnd_AtKgdShowing", true);
        Trace.traceEnd(8L);
    }

    public final void onClockViewUnlockAnimEnd(String str) {
        if (getOneShotState() != OneShotState.UNLOCK_ANIM_KEYGUARD) {
            return;
        }
        KgdLogUtil.i(TAG, "onClockViewUnlockAnimEnd, state=" + getOneShotState() + ", reason=" + str);
        SmoothTransitionController.Companion.getClass();
        if (SmoothTransitionController.isGoingToSleep) {
            clearKeyguardAnimEndTimeoutMessage();
            return;
        }
        Trace.traceBegin(8L, "OneShotAnimController#onClockViewUnlockAnimEnd");
        FoldExpandedRotationLockController.Companion.getInstance(this.context).applyRotationLock(false);
        clearKeyguardAnimEndTimeoutMessage();
        if (!this.isLauncherSupportOneShotOnSync) {
            KgdLogUtil.e(TAG, "onClockViewUnlockAnimEnd: reset isLauncherSupportOneShotOnSync");
            setLauncherSupportOneShotOnSync(true);
        }
        LauncherMessenger launcherMessenger = this.launcherMessenger;
        if (launcherMessenger != null) {
            LauncherMessenger.sendOneShotMessage$default(launcherMessenger, 1002, null, 6);
        }
        setOneShotState(OneShotState.UNLOCK_PENDING_RELEASE, "onClockViewUnlockAnimEnd");
        if (!((KeyguardUpdateMonitor) this.keyguardUpdateMonitor.get()).mKeyguardShowing || ((KeyguardUpdateMonitor) this.keyguardUpdateMonitor.get()).mKeyguardGoingAway) {
            OneShotAnimController$mainHandler$1 oneShotAnimController$mainHandler$1 = this.mainHandler;
            oneShotAnimController$mainHandler$1.sendMessageDelayed(oneShotAnimController$mainHandler$1.obtainMessage(1002), 1000L);
            KgdLogUtil.i(TAG, "onClockViewUnlockAnimEnd: unlockAnimRelease send timeout msg");
        } else {
            onAnimRelease$default(this, "UnlockAnimEnd_AtKgdShowing", 2);
            KgdLogUtil.i(TAG, "onClockViewUnlockAnimEnd: unlockAnimRelease immediately");
        }
        Trace.traceEnd(8L);
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x04fe  */
    @Override // com.oplus.systemui.keyguard.helper.LauncherMessenger.OneShotReplyListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onReplyReceived(int r19, android.os.Bundle r20) {
        /*
            Method dump skipped, instructions count: 1944
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.oneshot.OneShotAnimController.onReplyReceived(int, android.os.Bundle):void");
    }

    public final void onServiceConnected() {
        KgdLogUtil.i(TAG, "onServiceConnected");
        KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl = (KeyguardStyleClockControllerImpl) this.keyguardStyleClockControllerImpl.get();
        updateUiStateToLauncherAsync(true, keyguardStyleClockControllerImpl.getRealUiState(), keyguardStyleClockControllerImpl.pluginClockSize(), keyguardStyleClockControllerImpl.getKeyguardBigClockPositionParams(), true, 1000L, "onServiceConnected");
        if (isOneShotFeatureEnabled()) {
            removeCallbacks(this.foldReaskRunnable);
            this.awaitingFoldReaskAnswer = false;
            this.discardOneShotAnswers = false;
            OneShotAnimController$mainHandler$1 oneShotAnimController$mainHandler$1 = this.mainHandler;
            RunnableC20741 runnableC20741 = new RunnableC20741(4);
            runnableC20741.this$0 = this;
            VarHandle.storeStoreFence();
            oneShotAnimController$mainHandler$1.postDelayed(runnableC20741, 1000L);
        }
    }

    public final void onServiceDisconnected() {
        KgdLogUtil.i(TAG, "onServiceDisconnected, oneShotState=" + getOneShotState());
        this.uiStateSendToLauncher = 0;
        this.clockSizeSendToLauncher = -1;
        OneShotState oneShotState = getOneShotState();
        OneShotState oneShotState2 = OneShotState.IDLE;
        if (oneShotState == oneShotState2) {
            return;
        }
        String str = "onServiceDisconnected " + getOneShotState();
        removeMessages(FlexibleUtils.FLEXIBLE_TASK_FULL_EVENT);
        this.surfaceHelper.releaseLauncherSC();
        this.surfaceHelper.clearLauncherVHSC(str);
        releaseLauncherTaskSurfaceControl();
        setOneShotState(oneShotState2, str);
        ((KeyguardStyleClockControllerImpl) this.keyguardStyleClockControllerImpl.get()).setKeyguardClockViewRootVisibility(0, str);
        clearSuppressDepthSceneryIfNeeded(str);
    }

    public final void onUnlockReady(Bundle bundle, boolean z) {
        Bundle bundle2;
        String string = bundle != null ? bundle.toString() : null;
        KgdLogUtil.i(TAG, "onUnlockReady(" + string + "), oneShotState = " + getOneShotState());
        if (getOneShotState() != OneShotState.UNLOCK_PENDING_READY) {
            KgdLogUtil.e(TAG, "onUnlockReady: ERROR -> invalid oneShotState = " + getOneShotState() + ", intercept");
            return;
        }
        Trace.traceBegin(8L, "OneShotAnimController#onUnlockReady");
        bindKeyguardShadeWindowView();
        Integer numValueOf = bundle != null ? Integer.valueOf(bundle.getInt(LauncherMessenger.KEY_EVENT_ID)) : null;
        Long lValueOf = bundle != null ? Long.valueOf(bundle.getLong(LauncherMessenger.KEY_TIME_STAMP, -1L)) : null;
        OneShotRequest oneShotRequest = this.currentOneShotRequest;
        if (oneShotRequest != null) {
            oneShotRequest.setTsUnlockReady(lValueOf);
        }
        KgdLogUtil.i(TAG, "onUnlockReady(), eventId=" + numValueOf + ", launcherClockData=" + getLauncherClockStatusData());
        removeMessages(1000);
        if (numValueOf != null && numValueOf.intValue() == 0) {
            unlockReadyNormal("onUnlockReadyNormal_1");
        } else {
            SurfaceControl surfaceControl = this.launcherTaskSurfaceControl;
            if (surfaceControl == null || !surfaceControl.isValid()) {
                if (z) {
                    unlockReadyNormal("onUnlockReadyNormal_2");
                } else {
                    KgdLogUtil.e(TAG, "onUnlockReady: launcherTaskSurfaceControl invalid, waiting");
                    this.unlockReplyData = bundle;
                }
            } else if (WhenMappings.$EnumSwitchMapping$0[getOneShotState().ordinal()] == 6) {
                setOneShotState(OneShotState.UNLOCK_ANIM_KEYGUARD, "unlockReadyOneshot");
                ((PlatformBlurManagerImpl) this.platformBlurManagerImpl.get()).updatePlatformBlurState("kgdOneshotAnim");
                ClockPlugin clockPlugin = (ClockPlugin) this.clockPluginLazy.get();
                if (bundle == null || (bundle2 = bundle.getBundle(LauncherMessenger.KEY_COLOR)) == null) {
                    bundle2 = new Bundle();
                }
                clockPlugin.setOneShotColorConfig(bundle2);
                Bundle bundle3 = bundle != null ? bundle.getBundle(LauncherMessenger.KEY_STATIC_WALLPAPER) : null;
                if (bundle3 != null) {
                    ((ClockPlugin) this.clockPluginLazy.get()).setPeerWallpaperBitmap(bundle3);
                }
                ((KeyguardStyleClockControllerImpl) this.keyguardStyleClockControllerImpl.get()).setSuppressDepthSceneryShowing(true, "unlockOneShot:unlockReadyOneshot", true);
                ((KeyguardStyleClockControllerImpl) this.keyguardStyleClockControllerImpl.get()).setOneShotAnimStateForWeather(1);
                OneShotSurfaceHelper oneShotSurfaceHelper = this.surfaceHelper;
                SurfaceControl surfaceControl2 = this.launcherTaskSurfaceControl;
                OneShotAnimController$mainHandler$1 oneShotAnimController$mainHandler$1 = this.mainHandler;
                OneShotAnimController$$ExternalSyntheticLambda1 oneShotAnimController$$ExternalSyntheticLambda1 = new OneShotAnimController$$ExternalSyntheticLambda1(2);
                oneShotAnimController$$ExternalSyntheticLambda1.f$0 = this;
                VarHandle.storeStoreFence();
                oneShotSurfaceHelper.reparentToLauncher(surfaceControl2, true, oneShotAnimController$mainHandler$1, true, oneShotAnimController$$ExternalSyntheticLambda1);
                getLauncherClockStatusData().updateFromBundle(bundle);
                if (getLauncherClockStatusData().getUiStateClockPosition() != null) {
                    Bundle bundleM = CommunalWidgetHost$$ExternalSyntheticOutline0.m(1, LauncherMessenger.KEY_UI_STATE);
                    bundleM.putIntArray(LauncherMessenger.KEY_UI_STATE_CLOCK_POSITION, getLauncherClockStatusData().getUiStateClockPosition());
                    ((KeyguardStyleClockControllerImpl) this.keyguardStyleClockControllerImpl.get()).onCall("setUiStateClockPosition", bundleM);
                } else {
                    KgdLogUtil.w(TAG, "unlockReadyOneshot: uiStateClockPosition is null, skip");
                }
                Bundle bundle4 = new Bundle();
                bundle4.putInt(LauncherMessenger.KEY_UNLOCK_VIEW_WIDTH, getLauncherClockStatusData().getUnlockViewWidth());
                bundle4.putInt(LauncherMessenger.KEY_UNLOCK_VIEW_HEIGHT, getLauncherClockStatusData().getUnlockViewHeight());
                bundle4.putInt(LauncherMessenger.KEY_UNLOCK_ROW_SPAN, getLauncherClockStatusData().getUnlockSpanY());
                bundle4.putInt(LauncherMessenger.KEY_UNLOCK_ROW_NUM, getLauncherClockStatusData().getUnlockRowNum());
                bundle4.putInt(LauncherMessenger.KEY_UNLOCK_COLUMN_NUM, getLauncherClockStatusData().getUnlockColumnNum());
                bundle4.putInt(LauncherMessenger.KEY_UNLOCK_LAUNCHER_GRID_HEIGHT, getLauncherClockStatusData().getUnlockLauncherGridHeight());
                bundle4.putInt(LauncherMessenger.KEY_UNLOCK_LAUNCHER_PADDING_TOP, getLauncherClockStatusData().getUnlockLauncherPaddingTop());
                bundle4.putInt(LauncherMessenger.KEY_ICON_SIZE_UX, getLauncherClockStatusData().getIconSizeUx());
                ((KeyguardStyleClockControllerImpl) this.keyguardStyleClockControllerImpl.get()).onCall("setUnlockParams", bundle4);
                setOneShotStateToClockPlugin(true);
            } else {
                KgdLogUtil.e(TAG, "onUnlockReady: ERROR -> invalid oneShotState = " + getOneShotState() + ", skip");
                ((KeyguardStyleClockControllerImpl) this.keyguardStyleClockControllerImpl.get()).setOneShotAnimStateForWeather(0);
            }
        }
        Trace.traceEnd(8L);
    }

    public final Bitmap readAndCacheWallpaperBitmap(Context context, boolean z) {
        try {
            Bitmap bitmap$default = OplusWallpaperBitmapUtil.readBitmap$default(context, OplusWallpaperColorManager.getDisplayIdSetting(context), z, null, 212);
            OplusWallpaperBitmapUtil.INSTANCE.getClass();
            OplusWallpaperBitmapUtil.clearBitmapCache();
            return cacheWallpaperBitmap(bitmap$default);
        } catch (Throwable th) {
            OplusWallpaperBitmapUtil.INSTANCE.getClass();
            OplusWallpaperBitmapUtil.clearBitmapCache();
            throw th;
        }
    }

    public final void releaseLauncherTaskSurfaceControl() {
        KgdLogUtil.i(TAG, "releaseLauncherTaskSurfaceControl()");
        SurfaceControl surfaceControl = this.launcherTaskSurfaceControl;
        if (surfaceControl != null) {
            surfaceControl.release();
        }
        this.launcherTaskSurfaceControl = null;
    }

    public final void resetWillLauncherSupportRapidUnlockOneShot() {
        removeMessages(3000);
        setWillLauncherSupportOneShot(false);
        setWillLauncherSupportRapidUnlockOneShot(false);
    }

    public final void restoreClockAfterLockOneShotFailed(String str) {
        KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl = (KeyguardStyleClockControllerImpl) this.keyguardStyleClockControllerImpl.get();
        keyguardStyleClockControllerImpl.setOneShotAnimStateForWeather(10);
        KeyguardStyleClockControllerImpl.setKeyguardStyleClockVisibility$default(keyguardStyleClockControllerImpl, 0, false, str, 11);
        keyguardStyleClockControllerImpl.setKeyguardClockViewRootVisibility(0, str);
    }

    public final void scaleLauncherVHSC(float f, float f2, float f3, float f4) {
        OneShotSurfaceHelper oneShotSurfaceHelper = this.surfaceHelper;
        OneShotSurfaceHelper.Companion companion = OneShotSurfaceHelper.Companion;
        oneShotSurfaceHelper.lastLauncherVHSCScale = f;
        oneShotSurfaceHelper.lastLauncherVHSCPivotX = f2;
        oneShotSurfaceHelper.lastLauncherVHSCPivotY = f3;
        oneShotSurfaceHelper.lastLauncherVHSCTranslationY = f4;
        oneShotSurfaceHelper.applyLauncherVHSCTransform();
    }

    public final void sendCancelToLauncher() {
        LauncherMessenger launcherMessenger = this.launcherMessenger;
        if (launcherMessenger != null) {
            LauncherMessenger.sendOneShotMessage$default(launcherMessenger, 1244, null, 6);
        }
    }

    public final void sendErrorMsgToLauncher(int i) {
        Bundle bundleM = CommunalWidgetHost$$ExternalSyntheticOutline0.m(i, "error_code");
        LauncherMessenger launcherMessenger = this.launcherMessenger;
        if (launcherMessenger != null) {
            LauncherMessenger.sendOneShotMessage$default(launcherMessenger, 1220, bundleM, 4);
        }
    }

    public final void sendKeyguardAnimEndTimeoutMessage() {
        removeMessages(1001);
        OneShotAnimController$mainHandler$1 oneShotAnimController$mainHandler$1 = this.mainHandler;
        oneShotAnimController$mainHandler$1.sendMessageDelayed(oneShotAnimController$mainHandler$1.obtainMessage(1001), 2000L);
    }

    public final void sendLauncherAnimEndTimeoutMessage() {
        removeMessages(FlexibleUtils.FLEXIBLE_TASK_FULL_EVENT);
        OneShotAnimController$mainHandler$1 oneShotAnimController$mainHandler$1 = this.mainHandler;
        oneShotAnimController$mainHandler$1.sendMessageDelayed(oneShotAnimController$mainHandler$1.obtainMessage(FlexibleUtils.FLEXIBLE_TASK_FULL_EVENT), 2500L);
    }

    public final void sendLiveWallpaperToSystemUiIfNeeded(Bitmap bitmap) {
        if (bitmap.isRecycled()) {
            KgdLogUtil.w(TAG, "sendLiveWallpaperToSystemUiIfNeeded: bitmap already recycled, skip");
            return;
        }
        boolean z = bitmap.getConfig() == Bitmap.Config.HARDWARE;
        synchronized (this.liveWallpaperSendLock) {
            try {
                if (this.liveWallpaperSendInFlight) {
                    return;
                }
                if (!z) {
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    if (jUptimeMillis - this.lastSoftwareLiveWallpaperSendUptime < 100) {
                        return;
                    } else {
                        this.lastSoftwareLiveWallpaperSendUptime = jUptimeMillis;
                    }
                }
                this.liveWallpaperSendInFlight = true;
                try {
                    Bundle bundle = new Bundle();
                    Bundle bundle2 = new Bundle();
                    appendWallpaperTransfer(bundle2, bitmap);
                    bundle2.putBoolean("isLiveWallpaper", true);
                    bundle2.putBoolean("isCacheCommand", false);
                    bundle.putBundle(LauncherMessenger.KEY_LIVE_WALLPAPER, bundle2);
                    LauncherMessenger launcherMessenger = this.launcherMessenger;
                    if (launcherMessenger != null) {
                        launcherMessenger.sendOneShotMessage(1210, bundle, false);
                    }
                    synchronized (this.liveWallpaperSendLock) {
                        this.liveWallpaperSendInFlight = false;
                    }
                } catch (Throwable th) {
                    synchronized (this.liveWallpaperSendLock) {
                        this.liveWallpaperSendInFlight = false;
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void setLastLauncherAnimRunning(boolean z) {
        this.lastLauncherAnimRunning = z;
    }

    public final void setLauncherAnimToClockPlugin(boolean z, String str) {
        KgdLogUtil.i(TAG, "setLauncherAnimToClockPlugin(isLauncherAnimRunning=" + z + "),reason=" + str);
        ClockPlugin clockPlugin = (ClockPlugin) this.clockPluginLazy.get();
        Bundle bundle = new Bundle();
        bundle.putBoolean(KEY_IS_LAUNCHER_ANIM_RUNNING, z);
        clockPlugin.sendCommand(METHOD_ON_CALL_SET_LAUNCHER_ANIM_RUNNING, bundle);
        this.lastLauncherAnimRunning = z;
    }

    public final void setLauncherTaskSurfaceControl(SurfaceControl surfaceControl) {
        this.launcherTaskSurfaceControl = surfaceControl;
    }

    public final void setNeedRefreshOneshotSupport(boolean z) {
        this.isNeedRefreshOneshotSupport = z;
    }

    public final void setOneShotState(OneShotState oneShotState, String str) {
        if (this.oneShotAnimState.getOneShotState() != oneShotState) {
            OneShotState oneShotState2 = this.oneShotAnimState.getOneShotState();
            StringBuilder sb = new StringBuilder("OneShotState changed: ");
            sb.append(oneShotState2);
            sb.append(" -> ");
            sb.append(oneShotState);
            sb.append(" cause by ");
            ExifInterface$$ExternalSyntheticOutline1.m(sb, str, TAG);
            OneShotState oneShotState3 = this.oneShotAnimState.getOneShotState();
            oneShotState3.getClass();
            OneShotState oneShotState4 = OneShotState.UNLOCK_ANIM_LAUNCHER;
            if ((oneShotState3 == oneShotState4 || oneShotState3 == OneShotState.LOCK_ANIM_LAUNCHER) && oneShotState != oneShotState4 && oneShotState != OneShotState.LOCK_ANIM_LAUNCHER && this.lastLauncherAnimRunning) {
                setLauncherAnimToClockPlugin(false, "setOneShotState(" + oneShotState + ")");
            }
            this.oneShotAnimState.setOneShotState(oneShotState);
            if (oneShotState == OneShotState.IDLE) {
                clearPendingBiometricSyncDelay("setOneShotState IDLE: ".concat(str));
            }
        }
    }

    public final void setOneShotStateToClockPlugin(boolean z) {
        KgdLogUtil.i(TAG, "setOneShotStateToClockPlugin(isOneShotAnim = " + z + ")");
        ClockPlugin clockPlugin = (ClockPlugin) this.clockPluginLazy.get();
        Bundle bundle = new Bundle();
        bundle.putBoolean(KEY_IS_ONE_SHOT_ANIM, z);
        clockPlugin.sendCommand(METHOD_ON_CALL_SET_ONE_SHOT_STATE, bundle);
    }

    public final void setPlatformGaussianLevel(int i) {
        this.oneShotAnimState.setPlatformGaussianLevel(i);
    }

    public final void startLockAnim() {
        Context context;
        SmoothTransitionController companion;
        int i = 0;
        if (!Intrinsics.areEqual(Looper.myLooper(), getLooper())) {
            OneShotAnimController$mainHandler$1 oneShotAnimController$mainHandler$1 = this.mainHandler;
            RunnableC20741 runnableC20741 = new RunnableC20741(i);
            runnableC20741.this$0 = this;
            VarHandle.storeStoreFence();
            oneShotAnimController$mainHandler$1.post(runnableC20741);
            return;
        }
        if (!this.oneShotAnimState.isOneShotEnabled()) {
            clearSuppressDepthSceneryIfNeeded("startLockAnim disabled");
            return;
        }
        if (!((OplusKeyguardViewMediatorExImpl) this.oplusKeyguardViewMediatorExLazy.get()).hasSendLauncherKeyguardExit() || getOneShotState() == OneShotState.LOCK_PENDING_READY || getOneShotState() == OneShotState.LOCK_ANIM_KEYGUARD || getOneShotState() == OneShotState.LOCK_ANIM_LAUNCHER || getOneShotState() == OneShotState.LOCK_PENDING_RELEASE) {
            KgdLogUtil.w(TAG, "startLockAnim(), already in lock, skip,oneShotState=" + getOneShotState());
            if (getOneShotState() == OneShotState.UNLOCK_ANIM_KEYGUARD) {
                KeyguardStyleClockControllerImpl.setKeyguardStyleClockVisibility$default((KeyguardStyleClockControllerImpl) this.keyguardStyleClockControllerImpl.get(), 1, false, "startLockAnim KeyguardExit false And UNLOCK_ANIM_KEYGUARD", 10);
                OneShotSurfaceHelper oneShotSurfaceHelper = this.surfaceHelper;
                OneShotSurfaceHelper.Companion companion2 = OneShotSurfaceHelper.Companion;
                oneShotSurfaceHelper.reparentClockToKeyguard(null);
                sendCancelToLauncher();
                clearKeyguardAnimEndTimeoutMessage();
                setOneShotStateToClockPlugin(false);
                releaseLauncherTaskSurfaceControl();
                setOneShotState(OneShotState.IDLE, "startLockAnim KeyguardExit false And UNLOCK_ANIM_KEYGUARD");
                return;
            }
            return;
        }
        OneShotState oneShotState = getOneShotState();
        OneShotState oneShotState2 = OneShotState.UNLOCK_ANIM_KEYGUARD;
        if (oneShotState != oneShotState2 && ((getAodDisplayUtil().mPerformAodType != 2 || getAodDisplayUtil().isTimeDisplayModeOpenAndNotInDuration()) && (!getAodDisplayUtil().isPanoramicPerformType() || ((context = this.context) != null && (companion = SmoothTransitionController.Companion.getInstance(context)) != null && companion.isSupportPanoramicAllDay && getAodDisplayUtil().isTimeDisplayModeOpenAndNotInDuration())))) {
            KgdLogUtil.w(TAG, "startLockAnim(), not workshop or panoramic aod, skip");
            clearSuppressDepthSceneryIfNeeded("startLockAnim No AOD");
            return;
        }
        if (getOneShotState() != oneShotState2 && getAodDisplayUtil().isOffWhileDreaming()) {
            KgdLogUtil.w(TAG, "startLockAnim(), off while dreaming, skip");
            ((KeyguardStyleClockControllerImpl) this.keyguardStyleClockControllerImpl.get()).setKeyguardClockViewRootVisibility(0, "doStartLockAnim intercept by OffWhileDreaming");
            clearSuppressDepthSceneryIfNeeded("startLockAnim off while dreaming");
            setOneShotStateToClockPlugin(false);
            return;
        }
        KgdLogUtil.i(TAG, "startLockAnim(), oneShotState = " + getOneShotState());
        ((KeyguardStyleClockControllerImpl) this.keyguardStyleClockControllerImpl.get()).checkStyleClockVisibility("startLockAnim");
        bindKeyguardShadeWindowView();
        SurfaceControl keyguardWindowSurfaceControl = this.surfaceHelper.getKeyguardWindowSurfaceControl();
        if (keyguardWindowSurfaceControl != null && keyguardWindowSurfaceControl.isValid()) {
            Trace.traceBegin(8L, "OneShotAnimController#doStartLockAnim-1");
            doStartLockAnim(keyguardWindowSurfaceControl);
            Trace.traceEnd(8L);
            return;
        }
        KgdLogUtil.w(TAG, "startLockAnim: SC not valid yet, waiting for draw");
        View keyguardShadeWindowView = this.surfaceHelper.getKeyguardShadeWindowView();
        if (keyguardShadeWindowView == null) {
            clearSuppressDepthSceneryIfNeeded("startLockAnim no windowView");
            return;
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(4);
        anonymousClass1.$context = keyguardShadeWindowView;
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        keyguardShadeWindowView.post(anonymousClass1);
    }

    public final void startUnlockAnim(Runnable runnable, float f, float f2) {
        String str;
        int iOrdinal;
        long j;
        if (!Intrinsics.areEqual(Looper.myLooper(), getLooper())) {
            OneShotAnimController$mainHandler$1 oneShotAnimController$mainHandler$1 = this.mainHandler;
            RunnableC20751 runnableC20751 = new RunnableC20751();
            runnableC20751.this$0 = this;
            runnableC20751.$runnable = runnable;
            runnableC20751.$velocity = f;
            runnableC20751.$followHandProgress = f2;
            VarHandle.storeStoreFence();
            oneShotAnimController$mainHandler$1.post(runnableC20751);
            return;
        }
        if (this.oneShotAnimState.isFaceBouncerClockFade || ((KeyguardUpdateMonitor) this.keyguardUpdateMonitor.get()).isBouncerShowing()) {
            KgdLogUtil.w(TAG, "startUnlockAnim(), bouncer, run normal mode");
            interceptStartUnlockAnim$default(this, runnable);
            return;
        }
        if (!((OplusKeyguardViewMediatorExImpl) this.oplusKeyguardViewMediatorExLazy.get()).hasSendLauncherKeyguardExit()) {
            OneShotState oneShotState = getOneShotState();
            OneShotState oneShotState2 = OneShotState.UNLOCK_PENDING_READY;
            if (oneShotState != oneShotState2) {
                OneShotState oneShotState3 = getOneShotState();
                OneShotState oneShotState4 = OneShotState.UNLOCK_ANIM_KEYGUARD;
                if (oneShotState3 != oneShotState4) {
                    OneShotState oneShotState5 = getOneShotState();
                    OneShotState oneShotState6 = OneShotState.UNLOCK_ANIM_LAUNCHER;
                    if (oneShotState5 != oneShotState6 && getOneShotState() != OneShotState.UNLOCK_PENDING_RELEASE) {
                        if (!willSupportOneShotForUnlock() && ((KeyguardStateControllerImpl) ((KeyguardStateController) this.keyguardStateController.get())).mCanDismissLockScreen) {
                            KgdLogUtil.w(TAG, "startUnlockAnim(), willLauncherSupportOneShot false, run normal mode");
                            interceptStartUnlockAnim$default(this, runnable);
                            return;
                        }
                        if (!this.isFullyAwake && !KeyguardRapidUnlockUtils.Companion.getInstance().hasResume) {
                            KgdLogUtil.w(TAG, "startUnlockAnim(), black gesture false, run normal mode");
                            interceptStartUnlockAnim$default(this, runnable);
                            return;
                        }
                        boolean zIsUnlockOneShotFromClockReady = isUnlockOneShotFromClockReady();
                        if (!zIsUnlockOneShotFromClockReady || ((iOrdinal = getOneShotState().ordinal()) != 0 && iOrdinal != 6 && iOrdinal != 7 && iOrdinal != 8)) {
                            if (zIsUnlockOneShotFromClockReady) {
                                str = "invalid oneShotState=" + getOneShotState();
                            } else {
                                str = "AOD clock not settled";
                            }
                            if (getOneShotState() == OneShotState.LOCK_PENDING_READY) {
                                removeMessages(2000);
                                setOneShotState(OneShotState.IDLE, "startUnlockAnim abort LOCK_PENDING_READY: ".concat(str));
                            }
                            KgdLogUtil.w(TAG, "startUnlockAnim(), oneshot blocked (" + str + "), run normal mode");
                            interceptStartUnlockAnim$default(this, runnable);
                            return;
                        }
                        this.pendingAodSettleAfterLockStart = false;
                        TransitionStep transitionStep = (TransitionStep) ((KeyguardTransitionInteractor) this.keyguardTransitionInteractorLazy.get()).getTransitionState().getValue();
                        if ((transitionStep.getTransitionState() == TransitionState.FINISHED && transitionStep.getTo() == KeyguardState.PRIMARY_BOUNCER) || (transitionStep.getTransitionState() == TransitionState.RUNNING && transitionStep.getFrom() == KeyguardState.PRIMARY_BOUNCER)) {
                            KgdLogUtil.w(TAG, "startUnlockAnim(), unlock from primary bouncer, run normal mode");
                            interceptStartUnlockAnim$default(this, runnable);
                            return;
                        }
                        int realUiState = ((KeyguardStyleClockControllerImpl) this.keyguardStyleClockControllerImpl.get()).getRealUiState();
                        OneShotState oneShotState7 = getOneShotState();
                        OneShotState oneShotState8 = OneShotState.IDLE;
                        if (oneShotState7 == oneShotState8) {
                            Context context = this.appContext;
                            if (!(context == null ? false : AodData.getInstance(context).mAodOptionsMgr.isCurrentAodSwitchEnable()) && realUiState == 1) {
                                KgdLogUtil.w(TAG, "startUnlockAnim(), AOD_OFF && UNLOCK state, run normal mode");
                                interceptStartUnlockAnim$default(this, runnable);
                                return;
                            }
                        }
                        KgdLogUtil.i(TAG, "startUnlockAnim(), oneShotState = " + getOneShotState());
                        bindKeyguardShadeWindowView();
                        this.unlockRunnable = runnable;
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        OneShotRequest oneShotRequest = new OneShotRequest();
                        synchronized (this.idLock) {
                            try {
                                long j2 = this.lastGeneratedId;
                                if (j2 == Long.MAX_VALUE) {
                                    this.lastGeneratedId = 1L;
                                } else {
                                    this.lastGeneratedId = j2 + 1;
                                }
                                j = this.lastGeneratedId;
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        oneShotRequest.setId(j);
                        oneShotRequest.setTsUnlockStart(Long.valueOf(jCurrentTimeMillis));
                        oneShotRequest.setMode(OneShotRequest.Mode.UNLOCK);
                        OneShotRequest oneShotRequest2 = this.headOneShotRequest;
                        if (oneShotRequest2 == null) {
                            this.currentOneShotRequest = oneShotRequest;
                            this.headOneShotRequest = oneShotRequest;
                        } else {
                            OneShotRequest oneShotRequest3 = this.currentOneShotRequest;
                            if (oneShotRequest3 != null) {
                                oneShotRequest3.setNext(oneShotRequest2);
                            }
                            this.currentOneShotRequest = this.headOneShotRequest;
                        }
                        Trace.traceBegin(8L, "OneShotAnimController#startUnlockAnim");
                        Bundle bundle = new Bundle();
                        bundle.putInt(LauncherMessenger.KEY_EVENT_ID, 1);
                        bundle.putLong(LauncherMessenger.KEY_TIME_STAMP, jCurrentTimeMillis);
                        KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl = (KeyguardStyleClockControllerImpl) this.keyguardStyleClockControllerImpl.get();
                        int realUiState2 = keyguardStyleClockControllerImpl.getRealUiState();
                        int iPluginClockSize = keyguardStyleClockControllerImpl.pluginClockSize();
                        getKeyguardClockStatusData().update(realUiState2, iPluginClockSize, keyguardStyleClockControllerImpl.getKeyguardBigClockPositionParams(), null);
                        getKeyguardClockStatusData().updateToBundle(bundle, true, true);
                        int[] keyguardClockVisibleRect = keyguardStyleClockControllerImpl.getKeyguardClockVisibleRect(realUiState2, iPluginClockSize);
                        if (keyguardClockVisibleRect != null) {
                            bundle.putIntArray(LauncherMessenger.KEY_CLOCK_LOCATION, keyguardClockVisibleRect);
                        }
                        bundle.putFloat(LauncherMessenger.KEY_FOLLOW_HAND_PROGRESS, f2);
                        bundle.putFloat(LauncherMessenger.KEY_VELOCITY, f);
                        int i = (getOneShotState() == oneShotState8 && this.pendingBiometricSyncDelay) ? 1 : 0;
                        bundle.putInt(LauncherMessenger.KEY_SYNC_KGD_UNLOCK_ANIM, i);
                        if (i == 0) {
                            clearPendingBiometricSyncDelay("startUnlockAnim syncKgdUnlockAnim=0 state=" + getOneShotState());
                        }
                        SurfaceControl keyguardClockSurfaceControl = this.surfaceHelper.getKeyguardClockSurfaceControl();
                        if (keyguardClockSurfaceControl != null) {
                            bundle.putParcelable(LauncherMessenger.KEY_SURFACE_VIEW_HOST_CONTROL, keyguardClockSurfaceControl);
                        }
                        int iOrdinal2 = getOneShotState().ordinal();
                        bundle.putInt(LauncherMessenger.KEY_KGD_MACHINE_STATE, iOrdinal2 != 0 ? iOrdinal2 != 6 ? (iOrdinal2 == 7 || iOrdinal2 == 8) ? 20 : -1 : 10 : 0);
                        ((OplusKeyguardViewMediatorExImpl) this.oplusKeyguardViewMediatorExLazy.get()).sendMsgToLauncher("oneshot_unlock_start", true, bundle);
                        this.unlockReplyData = null;
                        KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl2 = (KeyguardStyleClockControllerImpl) this.keyguardStyleClockControllerImpl.get();
                        int iOrdinal3 = getOneShotState().ordinal();
                        if (iOrdinal3 == 0) {
                            ((KeyguardStyleClockControllerImpl) this.keyguardStyleClockControllerImpl.get()).setSuppressDepthSceneryShowing(true, "unlockOneShot:startUnlockAnim", false);
                            setOneShotState(oneShotState2, "startUnlockAnim");
                            OneShotAnimController$mainHandler$1 oneShotAnimController$mainHandler$12 = this.mainHandler;
                            oneShotAnimController$mainHandler$12.sendMessageDelayed(oneShotAnimController$mainHandler$12.obtainMessage(1000), 200L);
                            if (keyguardStyleClockControllerImpl2.isSwipeUnlock && willSupportOneShotForUnlock()) {
                                setOneShotStateToClockPlugin(true);
                                keyguardStyleClockControllerImpl2.checkUpdateUiStateForStartUnLockAnim();
                            }
                        } else if (iOrdinal3 == 4) {
                            Runnable runnable2 = this.unlockRunnable;
                            if (runnable2 != null) {
                                runnable2.run();
                            }
                            this.unlockRunnable = null;
                        } else if (iOrdinal3 == 6) {
                            ((KeyguardStyleClockControllerImpl) this.keyguardStyleClockControllerImpl.get()).setSuppressDepthSceneryShowing(true, "unlockOneShot:startUnlockAnim-LOCK_ANIM_KEYGUARD", true);
                            setOneShotState(oneShotState4, "startUnlockAnim");
                            OneShotSurfaceHelper oneShotSurfaceHelper = this.surfaceHelper;
                            SurfaceControl surfaceControl = this.launcherTaskSurfaceControl;
                            OneShotAnimController$mainHandler$1 oneShotAnimController$mainHandler$13 = this.mainHandler;
                            OneShotAnimController$$ExternalSyntheticLambda1 oneShotAnimController$$ExternalSyntheticLambda1 = new OneShotAnimController$$ExternalSyntheticLambda1(0);
                            oneShotAnimController$$ExternalSyntheticLambda1.f$0 = this;
                            VarHandle.storeStoreFence();
                            oneShotSurfaceHelper.reparentToLauncher(surfaceControl, true, oneShotAnimController$mainHandler$13, false, oneShotAnimController$$ExternalSyntheticLambda1);
                            sendKeyguardAnimEndTimeoutMessage();
                        } else if (iOrdinal3 == 7) {
                            setOneShotState(oneShotState6, "startUnlockAnim");
                            sendLauncherAnimEndTimeoutMessage();
                            ((KeyguardStyleClockControllerImpl) this.keyguardStyleClockControllerImpl.get()).setKeyguardClockViewRootVisibility(4, "startUnlockAnim-LOCK_ANIM_LAUNCHER");
                            Runnable runnable3 = this.unlockRunnable;
                            if (runnable3 != null) {
                                runnable3.run();
                            }
                            this.unlockRunnable = null;
                        } else if (iOrdinal3 != 8) {
                            Runnable runnable4 = this.unlockRunnable;
                            if (runnable4 != null) {
                                runnable4.run();
                            }
                            this.unlockRunnable = null;
                            KgdLogUtil.e(TAG, "startUnlockAnim: ERROR -> invalid oneShotState = " + getOneShotState() + ", skip");
                        } else {
                            setOneShotState(oneShotState6, "startUnlockAnim re-interrupt");
                            ((KeyguardStyleClockControllerImpl) this.keyguardStyleClockControllerImpl.get()).setKeyguardClockViewRootVisibility(4, "startUnlockAnim re-interrupt");
                            this.surfaceHelper.showLauncherClockVHSC("startUnlockAnim re-interrupt", true);
                            this.launcherAnimReleaseRunnable = null;
                            removeMessages(FlexibleUtils.FLEXIBLE_TASK_MINI_EVENT);
                            sendLauncherAnimEndTimeoutMessage();
                            Runnable runnable5 = this.unlockRunnable;
                            if (runnable5 != null) {
                                runnable5.run();
                            }
                            this.unlockRunnable = null;
                        }
                        keyguardStyleClockControllerImpl2.setSwipeUnlock(false);
                        Trace.traceEnd(8L);
                        return;
                    }
                }
            }
        }
        KgdLogUtil.w(TAG, "startUnlockAnim(), already unlock, skip");
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void swipeOneShotClockTransXForSliderLayout(float f) {
        if (this.oneShotAnimState.isInOneShotAnimScene()) {
            this.surfaceHelper.swipeOneShotClockTransXForSliderLayout(f);
        }
    }

    public final boolean tryCacheTrimMemoryRunnable(Runnable runnable) {
        if (getOneShotState() != OneShotState.UNLOCK_ANIM_KEYGUARD) {
            return false;
        }
        this.trimMemoryRunnable = runnable;
        KgdLogUtil.i(TAG, "tryCacheTrimMemoryRunnable: cached, state=" + getOneShotState());
        return true;
    }

    public final void tryCleanWillLauncherSupportRapidUnlockOneShot() {
        synchronized (this.idLock) {
            try {
                if (this.canCleanWillLauncherSupportRapidUnlockOneShot) {
                    KgdLogUtil.i(TAG, "tryCleanWillLauncherSupportRapidUnlockOneShot");
                    setWillLauncherSupportRapidUnlockOneShot(false);
                    this.canCleanWillLauncherSupportRapidUnlockOneShot = false;
                } else {
                    this.canCleanWillLauncherSupportRapidUnlockOneShot = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void unlockReadyNormal(String str) {
        KgdLogUtil.e(TAG, "unlockReadyNormal(" + str + ")");
        FoldExpandedRotationLockController.Companion.getInstance(this.context).applyRotationLock(false);
        clearPendingBiometricSyncDelay("unlockReadyNormal:".concat(str));
        Runnable runnable = this.unlockRunnable;
        if (runnable != null) {
            runnable.run();
        }
        this.unlockRunnable = null;
        setOneShotState(OneShotState.IDLE, str);
        ((KeyguardStyleClockControllerImpl) this.keyguardStyleClockControllerImpl.get()).setOneShotAnimStateForWeather(0);
        releaseLauncherTaskSurfaceControl();
    }

    public final void updateClockAlphaForBouncer(float f) {
        if (getOneShotState() == OneShotState.LOCK_ANIM_LAUNCHER || getOneShotState() == OneShotState.LOCK_ANIM_KEYGUARD) {
            this.surfaceHelper.setClockSurfaceAlpha(RangesKt___RangesKt.coerceIn((f * 2.0f) - 1.0f, 0.0f, 1.0f));
        }
    }

    public final void updateClockAlphaForShadeExpansion(float f) {
        if (getOneShotState() == OneShotState.LOCK_ANIM_LAUNCHER || getOneShotState() == OneShotState.LOCK_ANIM_KEYGUARD) {
            this.surfaceHelper.setClockSurfaceAlpha(1.0f - RangesKt___RangesKt.coerceIn(f, 0.0f, 1.0f));
        }
    }

    public final void updateUiStateToLauncherAsync(boolean z, int i, int i2, Bundle bundle, boolean z2, long j, String str) {
        if (z && i == this.uiStateSendToLauncher && i2 == this.clockSizeSendToLauncher && BundlesKt.contentEquals(bundle, this.bigClockPositionParamsSendToLauncher)) {
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("updateUiStateToLauncherAsync(", i, i2, ", ", ", ");
            sbM.append(str);
            sbM.append(") ignored cause by no change");
            KgdLogUtil.w(TAG, sbM.toString());
            return;
        }
        if (i != this.uiStateSendToLauncher || (!(i == 1 || i == 3) || (i2 == this.clockSizeSendToLauncher && BundlesKt.contentEquals(bundle, this.bigClockPositionParamsSendToLauncher)))) {
            OneShotAnimController$mainHandler$1 oneShotAnimController$mainHandler$1 = this.mainHandler;
            RunnableC20761 runnableC20761 = new RunnableC20761();
            runnableC20761.$updateUiState = z;
            runnableC20761.this$0 = this;
            runnableC20761.$uiState = i;
            runnableC20761.$clockSize = i2;
            runnableC20761.$keyguardBigClockPositionParams = bundle;
            runnableC20761.$reason = str;
            runnableC20761.$updateStyleData = z2;
            VarHandle.storeStoreFence();
            oneShotAnimController$mainHandler$1.postDelayed(runnableC20761, j);
            return;
        }
        int i3 = this.uiStateSendToLauncher;
        int i4 = this.clockSizeSendToLauncher;
        Bundle bundle2 = this.bigClockPositionParamsSendToLauncher;
        StringBuilder sbM2 = FloatList$$ExternalSyntheticOutline0.m("updateUiStateToLauncherAsync(", i, i2, ", ", ", ");
        ConstraintWidget$$ExternalSyntheticOutline0.m(i3, str, "), change from [", ", ", sbM2);
        sbM2.append(i4);
        sbM2.append(", ");
        sbM2.append(bundle);
        sbM2.append("] to [");
        RectList$$ExternalSyntheticOutline0.m(i, i2, ", ", ", ", sbM2);
        sbM2.append(bundle2);
        sbM2.append("], ignored");
        KgdLogUtil.w(TAG, sbM2.toString());
    }

    public final void updateWillLauncherSupportRapidUnlockOneShot() {
        KgdLogUtil.i(TAG, "updateWillLauncherSupportRapidUnlockOneShot");
        if (isOneShotFeatureEnabled()) {
            removeCallbacks(this.foldReaskRunnable);
            this.awaitingFoldReaskAnswer = false;
            this.discardOneShotAnswers = false;
            removeMessages(3000);
            OneShotAnimController$mainHandler$1 oneShotAnimController$mainHandler$1 = this.mainHandler;
            RunnableC20741 runnableC20741 = new RunnableC20741(5);
            runnableC20741.this$0 = this;
            VarHandle.storeStoreFence();
            oneShotAnimController$mainHandler$1.post(runnableC20741);
        }
    }

    public final boolean willSupportOneShotForUnlock() {
        return !this.oneShotAnimState.isFaceBouncerClockFade && !((KeyguardUpdateMonitor) this.keyguardUpdateMonitor.get()).isBouncerShowing() && this.willLauncherSupportOneShot && this.oneShotAnimState.isDigitalClock() && isUnlockOneShotFromClockReady() && this.oneShotAnimState.isOneShotEnabled() && ClockStatusData.Companion.isValidUiStateClockPosition(getLauncherClockStatusData().getUiStateClockPosition());
    }

    public final boolean willSupportRapidUnlockOneShot() {
        return this.willLauncherSupportRapidUnlockOneShot && this.oneShotAnimState.isDigitalClock() && isOneShotAodMode() && isUnlockOneShotFromClockReady();
    }
}
