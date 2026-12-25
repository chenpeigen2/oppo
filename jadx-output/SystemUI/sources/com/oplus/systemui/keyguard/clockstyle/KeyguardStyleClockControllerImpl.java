package com.oplus.systemui.keyguard.clockstyle;

import android.app.WallpaperInfo;
import android.app.WallpaperManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.ContentObserver;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Trace;
import android.os.UserHandle;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.util.IndentingPrintWriter;
import android.util.Log;
import android.view.Display;
import android.view.MotionEvent;
import android.view.SurfaceControl;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewRootImpl;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.internal.widget.LockPatternUtils;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.keyguard.base.OplusKeyguardCtrl$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.settingslib.metadata.BundlesKt;
import com.android.settingslib.metadata.UtilsKt$$ExternalSyntheticOutline0;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.android.systemui.Dumpable;
import com.android.systemui.R;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.authentication.shared.model.AuthenticationResultModel$$ExternalSyntheticOutline0;
import com.android.systemui.biometrics.ui.PromptIconState$$ExternalSyntheticOutline0;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.communal.widgets.CommunalWidgetHost$$ExternalSyntheticOutline0;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.ScreenLifecycle;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.keyguard.clockstyle.IKeyguardStyleClockController;
import com.android.systemui.keyguard.shared.model.ClockSize;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.android.systemui.oplusutils.OsBinderCacheUtils;
import com.android.systemui.scrim.ScrimView;
import com.android.systemui.scrim.ScrimViewEx;
import com.android.systemui.settings.UserFileManagerImpl;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.shade.NotificationPanelViewControllerEx;
import com.android.systemui.shade.NotificationShadeWindowControllerImpl;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.shade.ui.viewmodel.NotificationShadeWindowModel;
import com.android.systemui.shared.utils.DeviceUtils;
import com.android.systemui.statusbar.NotificationShadeWindowController;
import com.android.systemui.statusbar.OlockStateUtil$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.OplusLockscreenShadeTransitionControllerEx;
import com.android.systemui.statusbar.StatusBarStateControllerImpl;
import com.android.systemui.statusbar.phone.ScrimController;
import com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.theme.ThemeOverlayControllerExImpl;
import com.android.systemui.util.DumpUtilsKt;
import com.android.systemui.util.ViewController;
import com.heytap.accessory.bean.FlowControlConfig$$ExternalSyntheticOutline0;
import com.oplus.app.OplusWindowInfo;
import com.oplus.charge.viewmodel.OplusChargeAnimController$$ExternalSyntheticOutline0;
import com.oplus.keyguard.CommonConstants;
import com.oplus.keyguard.KeyguardVFXController$$ExternalSyntheticOutline0;
import com.oplus.keyguard.OplusLockIconViewControllerExImpl;
import com.oplus.keyguard.config.ClockStyle;
import com.oplus.keyguard.config.ClockStyleConfig;
import com.oplus.keyguard.config.ConfigKt;
import com.oplus.keyguard.config.KeyguardStyleConfig;
import com.oplus.keyguard.plugin.ClockPlugin;
import com.oplus.keyguard.plugin.KeyguardPlugin;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0;
import com.oplus.keyguard.settings.KeyguardSettingProvider$$ExternalSyntheticOutline0;
import com.oplus.keyguard.util.FeatureOption;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.aod.anim.OplusAODMaskAnimController$getMaskOutAnim$2$$ExternalSyntheticOutline0;
import com.oplus.systemui.aod.aodclock.constant.AodData;
import com.oplus.systemui.aod.display.SmoothTransitionController;
import com.oplus.systemui.aod.proxy.AodEnableEnergySavingObserver;
import com.oplus.systemui.aod.receiver.AodUpdateReceiver;
import com.oplus.systemui.aod.utils.AodStyleTypeSettingsObserver;
import com.oplus.systemui.aod.utils.AodSwitchEnableObserver;
import com.oplus.systemui.aod.utils.SubAodSwitchEnableObserver;
import com.oplus.systemui.biometrics.OplusBiometricAuthController;
import com.oplus.systemui.biometrics.finger.KeyguardFingerprintUtils;
import com.oplus.systemui.colorextraction.OplusSysuiColorExtractorExImpl;
import com.oplus.systemui.common.HdrEffectCallback;
import com.oplus.systemui.common.OplusHdrUIController;
import com.oplus.systemui.common.OplusHdrUIController$clockPluginLoadStateListener$1;
import com.oplus.systemui.keyguard.OplusKeyguardBottomAreaController;
import com.oplus.systemui.keyguard.anim.OplusWallpaperAnimControllerImpl;
import com.oplus.systemui.keyguard.clockstyle.KeyguardWallpaperLayerCaptureController;
import com.oplus.systemui.keyguard.data.personalise.PersonalityData;
import com.oplus.systemui.keyguard.data.personalise.PersonalityDataProvider;
import com.oplus.systemui.keyguard.data.personalise.observer.AssociatedSignalHub;
import com.oplus.systemui.keyguard.data.personalise.observer.DualClockShowingStateObserver;
import com.oplus.systemui.keyguard.helper.LauncherMessenger;
import com.oplus.systemui.keyguard.oneshot.OneShotAnimController;
import com.oplus.systemui.keyguard.oneshot.OneShotAnimState;
import com.oplus.systemui.keyguard.oneshot.OneShotSurfaceHelper;
import com.oplus.systemui.keyguard.oneshot.data.ClockStatusData;
import com.oplus.systemui.keyguard.oneshot.data.OneShotState;
import com.oplus.systemui.keyguard.settingsvalue.ClockSettingsValueProxy;
import com.oplus.systemui.keyguard.ui.viewmodel.OplusKeyguardClockViewModel;
import com.oplus.systemui.keyguard.view.CustomOplusKeyguardStyleClock;
import com.oplus.systemui.keyguard.wallpaper.OplusLockScreenWallpaperController;
import com.oplus.systemui.keyguard.wallpaper.observer.DefaultKeyguardInSettingsObserver;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator;
import com.oplus.systemui.keyguard.watcher.OplusKeyguardWatcher;
import com.oplus.systemui.keyguard.watcher.WallpaperChangeWatcher;
import com.oplus.systemui.navigationbar.observer.SystemFoldModeObserver;
import com.oplus.systemui.notification.lockscreen.ILockScreenExtStateController;
import com.oplus.systemui.notification.lockscreen.OplusNotificationCapsuleInteractor;
import com.oplus.systemui.notification.lockscreen.OplusNotificationCapsuleInteractorImpl;
import com.oplus.systemui.notification.lockscreen.capsule.NotificationCapsuleContainer;
import com.oplus.systemui.notification.lockscreen.statemanager.LockScreenNotificationExtStateManager;
import com.oplus.systemui.subdisplay.OplusSubDisplayUtils;
import com.oplus.systemui.util.BitmapCache;
import com.oplus.systemui.util.SettingsStyleDataUtil;
import com.oplus.systemui.utils.MatrixUtil;
import com.oplus.util.OplusDarkModeUtil;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.blurability.ViewBlurProxy;
import com.oplusos.systemui.common.feature.AodFeatureOption;
import com.oplusos.systemui.common.multiuser.MultiUserContentHelper;
import com.oplusos.systemui.common.observer.IObserverListener;
import com.oplusos.systemui.common.observer.ObserverDispatcher;
import com.oplusos.systemui.common.receiver.IReceiverListener;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.ScrimUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import com.oplusos.systemui.common.view.ViewExtKt;
import com.oplusos.systemui.navigationbar.devicestate.DeviceStateController;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.function.Consumer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;
import oplus.util.IOplusGcSupressionExt;
import org.json.JSONObject;
import system.ext.loader.core.ExtLoader;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class KeyguardStyleClockControllerImpl extends ViewController implements IKeyguardStyleClockController, ConfigurationController.ConfigurationListener, Dumpable {
    private static final String ANIMATION_BLUR_SWITCH_KEY = "animationBlurrySwitch";
    private static final String APPLY_LIVE_CLOCK = "applyLiveClock";
    private static final String COLORFUL_ENGINE_PACKAGE = "com.heytap.colorfulengine";
    private static final String COLORFUL_SINGLE_WALLPAPER_SERVICE = "com.heytap.colorfulengine.wallpaper.service.ColorfulSingleWallpaperService";
    private static final String COLORFUL_WALLPAPER_SERVICE_CLASS_KEYWORD = "ColorfulWallpaperService";
    public static final Companion Companion = new Companion();
    private static final String EXPAND = "expand";
    private static final String GALLERY_STYLE_TYPE = "galleryStyleType";
    private static final String GET_FOLLOW_HAND_PROGRESS = "getFollowHandProgress";
    private static final String GRAFFITI_SUPER_WALLPAPER_SERVICE = "com.heytap.colorfulengine.wallpaper.services.GraffitiSuperWallpaper";
    private static final String INSPIRATION_THEME_APPLY_ACTION = "com.oplus.wallpapers.action.INSPIRATION_THEME_APPLY";
    private static final String LAND_MATERIAL_BITMAP = "landMaterialbitmap";
    private static final String LIVE_CLOCK_TYPE = "liveClockType";
    private static final String LOAD_REASON_FOR_INSTANT_PLATFORM_UPDATE = "instant_platform_update";
    private static final String MATERIAL_BITMAP = "materialbitmap";
    private static final String MATERIAL_BITMAP_KEY = "materialBitmapKey";
    private static final String MATERIAL_SCALEABLE_KEY = "materialScalable";
    private static final String OPLUS_CUSTOMIZE_SETTING_DARK_WALLPAPER = "oplus_customize_settings_dark_wallpaper";
    private static final String REASON = "reason";
    private static final String REASON_ERNTER_IMMERSIVE = "enterImmersive";
    private static final String REASON_EXIT_IMMERSIVE = "exitImmersive";
    private static final String RESULT = "result";
    private static final String SETTING_COLORFUL_ENGINE_SYSTEM_CLOCK_TIME = "colorful_engine_system_clock_time";
    private static final String SETTING_GALLERY_STYLE_TYPE = "gallery_style_type";
    private static final String SET_GALLERY_STYLE_TYPE = "setGalleryStyleType";
    private static final String SET_MATERIAL_BITMAP = "setMaterialBitmap";
    private static final String SET_ONE_SHOT_ANIM_STATE_FOR_WEATHER = "setOneShotAnimStateForWeather";
    private static final String SET_ONE_SHOT_HANDLE_PROGRESS = "setOneshotHandleProgress";
    private static final String SET_ONE_SHOT_HAND_TOUCH_DOWN = "setOneshotHandleTouchDown";
    private static final String SET_ONE_SHOT_HAND_TOUCH_UP = "setOneshotHandleTouchUp";
    private static final String TAG = "KeyguardStyleClockController";
    private static final String VALID = "valid";
    private static final String VEL = "vel";
    private static final String WALLPAPER_PACKAGE_NAME = "com.oplus.wallpapers";
    private final KeyguardStyleClockControllerImpl$aodEnableEnergySavingChangedListener$1 aodEnableEnergySavingChangedListener;
    private final AodData.IAodShowListener aodShowListener;
    private final KeyguardStyleClockControllerImpl$aodStyleTypeChangedListener$1 aodStyleTypeChangedListener;
    private final IReceiverListener aodUpdateReceiver;
    private final Lazy associatedSignalHub$delegate;
    public int bigClockCurHeight;
    public int bigClockMinHeight;
    public int bigClockTop;
    private final dagger.Lazy bottomAreaControllerLazy;
    private final BroadcastDispatcher broadcastDispatcher;
    private OneShotAnimController cachedOneShotAnimController;
    public volatile boolean cachedOneShotSessionActive;
    private final dagger.Lazy capsuleContainer;
    public int clockHeightImmersed;
    private final ClockPlugin clockPlugin;
    private Set<ClockPluginLoadStateListener> clockPluginLoadStateListeners;
    private final KeyguardClockSizeChangeWrapper clockSizeChangeWrapper;
    public int clockTopImmersed;
    private final dagger.Lazy configurationController;
    private final Context context;
    private Matrix curDeepSceneryMatrix;
    private Configuration currentConfig;
    private final KeyguardStyleClockControllerImpl$darkWallpaperObserver$1 darkWallpaperObserver;
    private Bitmap deepSceneryBitmap;
    private ImageView deepSceneryView;
    public int defaultClockHeight;
    public int defaultClockTop;
    private final KeyguardStyleClockControllerImpl$defaultKeyguardInSettingsListener$1 defaultKeyguardInSettingsListener;
    private final dagger.Lazy defaultKeyguardInSettingsObserver;
    public final boolean deliverClockSizeToLauncher;
    private final dagger.Lazy dndAlertHelper;
    public boolean dualClockEnable;
    private final DualClockShowingStateObserver dualClockStateListener;
    private final DumpManager dumpManager;
    public int expectedClockHeight;
    private Float faceBouncerClockScaleLimit;
    private final KeyguardStyleClockControllerImpl$faceBouncerFadeCallback$1 faceBouncerFadeCallback;
    public boolean faceBouncerSawGoingAway;
    private final Lazy foldModeObserver$delegate;
    private final KeyguardStyleClockControllerImpl$fpVisibilityListener$1 fpVisibilityListener;
    private final HdrEffectCallback hdrEffectChangedCallback;
    public boolean hdrOffscreenRefreshPending;
    private final Consumer<Display> hdrSdrRatioChangedListener;
    public boolean hdrSdrRatioListenerRegistered;
    private final Executor hdrSdrRatioMainExecutor;
    public boolean isEngineImmersive;
    public boolean isFullyAwake;
    public volatile boolean isKeyguardOccluded;
    public boolean isPluginLoaded;
    public boolean isSwipeUnlock;
    private Bundle keyguardBigClockPositionParams;
    private final OplusKeyguardClockViewModel keyguardClockViewModel;
    private final KeyguardPlugin keyguardPlugin;
    private final dagger.Lazy keyguardStateController;
    private final dagger.Lazy keyguardStyleBaseUIController;
    private final KeyguardStyleClockControllerImpl$keyguardStyleCallback$1 keyguardStyleCallback;
    private final CustomOplusKeyguardStyleClock keyguardStyleClock;
    private final KeyguardStyleClockControllerImpl$keyguardStyleClockCallback$1 keyguardStyleClockCallback;
    private final KeyguardStyleClockControllerImpl$keyguardStyleServiceCallback$1 keyguardStyleServiceCallback;
    private final dagger.Lazy keyguardStyleWidgetUIController;
    private final dagger.Lazy keyguardUpdateMonitor;
    private final KeyguardUpdateMonitorCallback keyguardUpdateMonitorCB;
    private final dagger.Lazy keyguardViewMediator;
    public int lastAodStyleType;
    public float lastAppliedClockPluginScale;
    public int lastClockBottomMargin;
    public int lastClockTop;
    public int lastClockTopImmersed;
    public int lastConfigDensityDpi;
    private Integer lastConfigScreenHeightDp;
    private Integer lastConfigSmallestScreenWidthDp;
    public boolean lastDynamicMixColorState;
    public int lastFinalClockHeight;
    public int lastFinalClockHeightImmersed;
    public boolean lastFpStateInCapsule;
    private Bundle lastLayoutParamBaseData;
    private Integer lastNotifiedPluginClockSize;
    private Integer lastUiMode;
    public int lastUiState;
    public int lastUserId;
    public int lastestKeyguardBottomPadding;
    public int lastestNotificationHeight;
    private Job loadDeepSceneryJob;
    private final Lazy loadDeepSceneryScope$delegate;
    private Matrix localMatrix;
    private final dagger.Lazy lockIconViewController;
    private final LockPatternUtils lockPatternUtils;
    private final LockScreenNotificationExtStateManager lockScreenNotificationExtStateManager;
    private final dagger.Lazy lockscreenShadeTransitionControllerEx;
    private final Handler mainHandler;
    private final BitmapCache materialImageCache;
    public boolean needRefreshClockExpectedHeight;
    public boolean needRefreshTabletClockConfigChange;
    public boolean needRefreshTabletDepthSceneChange;
    private final OplusNotificationCapsuleInteractorImpl notificationCapsuleInteractorImpl;
    private final dagger.Lazy notificationKeyguardHelper;
    private final dagger.Lazy notificationPanelViewControllerEx;
    private final dagger.Lazy notificationShadeWindowController;
    private final NotificationShadeWindowModel notificationShadeWindowModel;
    private final dagger.Lazy oneShotAnimControllerLazy;
    public boolean oneShotAnimControllerLookupDone;
    public volatile int oneShotAnimStateForWeather;
    private final dagger.Lazy oneShotAnimStateLazy;
    private final Bundle oneShotProgressBundle;
    private final OneShotWallpaperLayerCapture oneShotWallpaperLayerCapture;
    private final dagger.Lazy oplusBiometricAuthController;
    private final dagger.Lazy oplusBiometricAuthControllerEx;
    private final IOplusGcSupressionExt oplusGcSupressionExt;
    private final dagger.Lazy oplusHdrUIController;
    private final OplusKeyguardWatcher.Observer oplusKeyguardWatcherObserver;
    private final dagger.Lazy oplusLockScreenWallpaperController;
    private final Lazy oplusLockscreenWallpaperScaleListener$delegate;
    private final dagger.Lazy oplusPanelKeyguardAnimControllerImpl;
    private final dagger.Lazy oplusPreventMode;
    private final dagger.Lazy oplusWallpaperAnimControllerImpl;
    private Integer orientationUsedByClock;
    private Matrix otherMatrix;
    private final dagger.Lazy panoramicAODUIDeBurnInController;
    private String pendingClockStyleDataVersion;
    public boolean pendingDensityReload;
    public volatile boolean pendingUnfoldScreenOn;
    private final PictorialMediator pictorialMediator;
    public int realExpectedClockHeight;
    public volatile int realUiState;
    private final Runnable reapplyCurrentThemeAfterUnlockRunnable;
    public boolean reapplyCurrentThemeBound;
    private final KeyguardStyleClockControllerImpl$reapplyCurrentThemeConnection$1 reapplyCurrentThemeConnection;
    public int reapplyCurrentThemeRetryCount;
    private final Runnable reapplyCurrentThemeRunnable;
    private final KeyguardStyleClockControllerImpl$screenObserver$1 screenObserver;
    private final ViewBlurProxy.BlurEnabledListener scrimBlurEnabledListener;
    private final dagger.Lazy scrimController;
    private final KeyguardStyleClockControllerImpl$setAodUiDeBurninRunnable$1 setAodUiDeBurninRunnable;
    private final dagger.Lazy shadeInteractor;
    public boolean shouldDeliverSameUnlockUiState;
    public int smallClockHeight;
    public int smallClockTop;
    private final dagger.Lazy statusBarStateControllerImpl;
    public int suppressClockExpectedState;
    public volatile boolean suppressDepthSceneryShowing;
    private Float suppressedClockAlpha;
    private final dagger.Lazy sysuiColorExtractorExImpl;
    private final dagger.Lazy themeOverlayControllerExImpl;
    private final List<UiStateRunnableEntry> uiStateRunnableList;
    private final UserFileManagerImpl userFileManagerImpl;
    private final KeyguardStyleClockControllerImpl$userSwitchReceiver$1 userSwitchReceiver;
    private final UserTracker userTracker;
    private final WakefulnessLifecycle.Observer wakeUpObserver;
    private final dagger.Lazy wakefulnessLifecycle;
    private final KeyguardStyleClockControllerImpl$wallpaperChangeObserver$1 wallpaperChangeObserver;
    private final KeyguardWallpaperDeliveryController wallpaperDeliveryController;
    private final KeyguardWallpaperLayerCaptureController wallpaperLayerCaptureController;
    public volatile int wallpaperType;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface ClockPluginLoadStateListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class UiStateRunnableEntry implements Runnable {
        public boolean isAnim;
        public boolean isDelay;
        public int targetUiState;
        public /* synthetic */ KeyguardStyleClockControllerImpl this$0;

        public final int getTargetUiState() {
            return this.targetUiState;
        }

        @Override // java.lang.Runnable
        public final void run() throws Resources.NotFoundException {
            SurfaceControl launcherTaskSurfaceControl;
            List list = this.this$0.uiStateRunnableList;
            KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl = this.this$0;
            synchronized (list) {
                keyguardStyleClockControllerImpl.uiStateRunnableList.remove(this);
            }
            KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl2 = this.this$0;
            int realUiState = keyguardStyleClockControllerImpl2.getRealUiState();
            int i = this.targetUiState;
            if (realUiState == 1 && (i == 3 || i == 5)) {
                keyguardStyleClockControllerImpl2.refreshAodTime();
            }
            int realUiState2 = this.this$0.getRealUiState();
            this.this$0.realUiState = this.targetUiState;
            if (this.this$0.getRealUiState() == 2 || this.this$0.getRealUiState() == 5) {
                this.this$0.clockSizeChangeWrapper.setClockSize((OplusKeyguardClockViewModel.ClockSizeState) this.this$0.keyguardClockViewModel.getClockSizeStateFlow().getValue(), false);
            }
            if (this.this$0.suppressDepthSceneryShowing && (this.this$0.getRealUiState() == 2 || this.this$0.getRealUiState() == 5 || this.this$0.getRealUiState() == 3)) {
                OneShotAnimController oneShotAnimControllerOrNull = this.this$0.getOneShotAnimControllerOrNull();
                OneShotState currentOneShotState = oneShotAnimControllerOrNull != null ? oneShotAnimControllerOrNull.getCurrentOneShotState() : null;
                if (currentOneShotState == null || currentOneShotState == OneShotState.IDLE) {
                    KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl3 = this.this$0;
                    keyguardStyleClockControllerImpl3.setSuppressDepthSceneryShowing(false, "uiStateLockScreen:" + keyguardStyleClockControllerImpl3.getRealUiState(), true);
                }
            }
            if (this.this$0.getRealUiState() == 1) {
                String styleData = ((OneShotAnimState) this.this$0.oneShotAnimStateLazy.get()).getLauncherClockStatusData().getStyleData();
                if (styleData != null) {
                    this.this$0.clockPlugin.setPeerStyleData(FlowControlConfig$$ExternalSyntheticOutline0.m(CommonConstants.STYLE_DATA, styleData));
                }
                OneShotAnimController oneShotAnimControllerOrNull2 = this.this$0.getOneShotAnimControllerOrNull();
                if (((oneShotAnimControllerOrNull2 != null && oneShotAnimControllerOrNull2.isUnlockScene()) || (oneShotAnimControllerOrNull2 != null && oneShotAnimControllerOrNull2.isLockInterceptScene())) && (launcherTaskSurfaceControl = oneShotAnimControllerOrNull2.getLauncherTaskSurfaceControl()) != null) {
                    KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl4 = this.this$0;
                    Bundle bundle = new Bundle();
                    bundle.putParcelable("peerSurfaceControl", launcherTaskSurfaceControl);
                    keyguardStyleClockControllerImpl4.clockPlugin.sendCommand("setPeerSurfaceControl", bundle);
                }
            }
            KeyguardClockSizeChangeWrapper keyguardClockSizeChangeWrapper = this.this$0.clockSizeChangeWrapper;
            boolean z = this.this$0.getRealUiState() == 1;
            if (z != keyguardClockSizeChangeWrapper.useLauncherClockSize) {
                keyguardClockSizeChangeWrapper.useLauncherClockSize = z;
            }
            KeyguardClockSizeChangeWrapper keyguardClockSizeChangeWrapper2 = this.this$0.clockSizeChangeWrapper;
            int iPluginClockSize = keyguardClockSizeChangeWrapper2.pluginClockSize(keyguardClockSizeChangeWrapper2.useLauncherClockSize);
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                int i2 = this.targetUiState;
                boolean z2 = this.isAnim;
                StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("UiStateRunnableEntry: realUiState=", realUiState2, i2, ", clockUiState=", ", clockSize=");
                sbM.append(iPluginClockSize);
                sbM.append(", isAnim=");
                sbM.append(z2);
                Log.d("SystemUi--Keyguard", "KeyguardStyleClockController-->".concat(sbM.toString()));
            }
            if (this.targetUiState == 2 && realUiState2 != 2) {
                NotificationPanelViewControllerEx notificationPanelViewControllerEx = (NotificationPanelViewControllerEx) this.this$0.notificationPanelViewControllerEx.get();
                notificationPanelViewControllerEx.updateLockscreenNotificationBottomPadding();
                int keyguardNotificationBottomPadding = notificationPanelViewControllerEx.getKeyguardNotificationBottomPadding();
                KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl5 = this.this$0;
                if (keyguardNotificationBottomPadding != keyguardStyleClockControllerImpl5.lastestKeyguardBottomPadding) {
                    keyguardStyleClockControllerImpl5.onClockExpectedHeightChange(keyguardStyleClockControllerImpl5.lastestNotificationHeight, keyguardNotificationBottomPadding);
                }
            }
            int pluginUiState = this.this$0.toPluginUiState(this.targetUiState);
            KeyguardStyleClockControllerImpl.sendExpectedClockHeight$default(this.this$0, false, -2, 1);
            this.this$0.deliverPluginClockState(pluginUiState, "UiStateRunnableEntry", iPluginClockSize, this.isAnim, true);
        }

        public final void setDelay(boolean z) {
            this.isDelay = z;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockControllerImpl$loadDeepSceneryImage$3, reason: invalid class name */
    /* loaded from: classes8.dex */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $loadReason;
        final /* synthetic */ Ref$ObjectRef<Bitmap> $localDeepSceneryBitmap;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ KeyguardStyleClockControllerImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(int i, Ref$ObjectRef ref$ObjectRef, KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl, Continuation continuation) {
            super(2, continuation);
            this.$loadReason = i;
            this.$localDeepSceneryBitmap = ref$ObjectRef;
            this.this$0 = keyguardStyleClockControllerImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$loadReason, this.$localDeepSceneryBitmap, this.this$0, continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Type inference failed for: r14v6, types: [T, android.graphics.Bitmap] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM10817constructorimpl;
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                        Log.d("SystemUi--Keyguard", "KeyguardStyleClockController-->loadDeepSceneryImage: start insert deep scenery image to clock");
                    }
                    int i2 = this.$loadReason;
                    Ref$ObjectRef<Bitmap> ref$ObjectRef = this.$localDeepSceneryBitmap;
                    KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl = this.this$0;
                    if (i2 == 0 || ref$ObjectRef.element == null) {
                        ?? DecodeFile = BitmapFactory.decodeFile(PersonalityDataProvider.Companion.getDeepSceneryImagePath(keyguardStyleClockControllerImpl.context, KeyguardUpdateMonitor.getCurrentUser(), keyguardStyleClockControllerImpl.getDisplayId()));
                        if (DecodeFile == 0) {
                            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                                Log.d("SystemUi--Keyguard", "KeyguardStyleClockController-->loadDeepSceneryImage: deepSceneryImage is null");
                            }
                            return Unit.INSTANCE;
                        }
                        ref$ObjectRef.element = DecodeFile;
                        keyguardStyleClockControllerImpl.curDeepSceneryMatrix = keyguardStyleClockControllerImpl.shouldBitmapInLocalOrientation() ? keyguardStyleClockControllerImpl.localMatrix : keyguardStyleClockControllerImpl.otherMatrix;
                    }
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                        StringBuilder sb = new StringBuilder("KeyguardStyleClockController-->");
                        Bitmap bitmap = ref$ObjectRef.element;
                        Integer numBoxInt = bitmap != null ? Boxing.boxInt(bitmap.getWidth()) : null;
                        Bitmap bitmap2 = ref$ObjectRef.element;
                        sb.append("loadDeepSceneryImage: width: " + numBoxInt + ", height: " + (bitmap2 != null ? Boxing.boxInt(bitmap2.getHeight()) : null));
                        Log.d("SystemUi--Keyguard", sb.toString());
                    }
                    MainCoroutineDispatcher immediate = Dispatchers.getMain().getImmediate();
                    KeyguardStyleClockControllerImpl$loadDeepSceneryImage$3$2$4 keyguardStyleClockControllerImpl$loadDeepSceneryImage$3$2$4 = new KeyguardStyleClockControllerImpl$loadDeepSceneryImage$3$2$4(keyguardStyleClockControllerImpl, ref$ObjectRef, null);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                    this.I$0 = 0;
                    this.label = 1;
                    if (BuildersKt.withContext(immediate, keyguardStyleClockControllerImpl$loadDeepSceneryImage$3$2$4, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
            if (thM10818exceptionOrNullimpl != null) {
                KgdLogUtil.e(KeyguardStyleClockControllerImpl.TAG, "loadDeepSceneryImage: Insert deep scenery image fail", thM10818exceptionOrNullimpl);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockControllerImpl$loadMaterialImage$2, reason: invalid class name */
    /* loaded from: classes8.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $isLandscape;
        final /* synthetic */ boolean $isMaterialNeedScalable;
        final /* synthetic */ String $materialImagePath;
        Object L$0;
        int label;
        final /* synthetic */ KeyguardStyleClockControllerImpl this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockControllerImpl$loadMaterialImage$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ Bitmap $bitmap;
            final /* synthetic */ boolean $isLandscape;
            final /* synthetic */ boolean $isMaterialNeedScalable;
            int label;
            final /* synthetic */ KeyguardStyleClockControllerImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(Bitmap bitmap, boolean z, KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl, boolean z2, Continuation continuation) {
                super(2, continuation);
                this.$bitmap = bitmap;
                this.$isLandscape = z;
                this.this$0 = keyguardStyleClockControllerImpl;
                this.$isMaterialNeedScalable = z2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.$bitmap, this.$isLandscape, this.this$0, this.$isMaterialNeedScalable, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                if (this.$bitmap != null) {
                    DeviceUtils.INSTANCE.getClass();
                    if (DeviceUtils.isTablet()) {
                        this.this$0.materialImageCache.addToCache(this.$isLandscape ? KeyguardStyleClockControllerImpl.LAND_MATERIAL_BITMAP : KeyguardStyleClockControllerImpl.MATERIAL_BITMAP, this.$bitmap);
                    }
                }
                this.this$0.setMaterialBitmapToClock(this.$bitmap, this.$isMaterialNeedScalable);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, boolean z, KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl, boolean z2, Continuation continuation) {
            super(2, continuation);
            this.$materialImagePath = str;
            this.$isLandscape = z;
            this.this$0 = keyguardStyleClockControllerImpl;
            this.$isMaterialNeedScalable = z2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.$materialImagePath, this.$isLandscape, this.this$0, this.$isMaterialNeedScalable, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(this.$materialImagePath);
                MainCoroutineDispatcher main = Dispatchers.getMain();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(bitmapDecodeFile, this.$isLandscape, this.this$0, this.$isMaterialNeedScalable, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(bitmapDecodeFile);
                this.label = 1;
                if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockControllerImpl$onInit$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes4.dex */
    public final class C20612 implements IObserverListener {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ KeyguardStyleClockControllerImpl this$0;

        public /* synthetic */ C20612(int i) {
            this.$r8$classId = i;
        }

        @Override // com.oplusos.systemui.common.observer.IObserverListener
        public final void onChange(boolean z) throws Resources.NotFoundException {
            switch (this.$r8$classId) {
                case 0:
                    this.this$0.onDualClockStateChanged();
                    break;
                default:
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                        OplusLockIconView$$ExternalSyntheticOutline0.m("onChange isFoldOpen: ", "KeyguardStyleClockController-->", "SystemUi--Keyguard", SystemFoldModeObserver.Companion.getInstance().isFoldOpen());
                    }
                    KeyguardStyleClockControllerImpl.access$onFoldModeChange(this.this$0);
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockControllerImpl$onInit$3, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes4.dex */
    public final class C20623 implements AssociatedSignalHub.IStateChangedCallback {
        public int latestState;
        public /* synthetic */ KeyguardStyleClockControllerImpl this$0;

        public final void onStateChanged(int i) {
            KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl = this.this$0;
            int i2 = this.latestState;
            boolean z = (i2 & 10) != (i & 10);
            boolean z2 = (i2 & 66) != (i & 66);
            int i3 = i & 18;
            boolean z3 = (i2 & 18) != i3;
            boolean z4 = (i2 & 34) != (i & 34);
            if (z || z2 || z3 || z4) {
                keyguardStyleClockControllerImpl.sendKeyguardStateCommands(i);
            }
            int i4 = 18;
            if ((this.latestState & 18) != i3) {
                KeyguardStyleClockControllerImpl.setKeyguardStyleClockVisibility$default(keyguardStyleClockControllerImpl, ((StatusBarStateControllerImpl) keyguardStyleClockControllerImpl.statusBarStateControllerImpl.get()).getState(), ((KeyguardStateControllerImpl) ((KeyguardStateController) keyguardStyleClockControllerImpl.keyguardStateController.get())).mKeyguardFadingAway, "onInit", 8);
            }
            keyguardStyleClockControllerImpl.recordCurrentKeyguardClockStyleData();
            AnonymousClass5 anonymousClass5 = new AnonymousClass5(9);
            anonymousClass5.this$0 = keyguardStyleClockControllerImpl;
            VarHandle.storeStoreFence();
            SystemUIThreadUtil.runOnUiThread(anonymousClass5);
            KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
            AnonymousClass5 anonymousClass52 = new AnonymousClass5(i4);
            anonymousClass52.this$0 = keyguardStyleClockControllerImpl;
            VarHandle.storeStoreFence();
            companion.runOnWorkThread(anonymousClass52);
            this.latestState = i;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockControllerImpl$onInit$4, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass4 implements AssociatedSignalHub.IDataChangedCallback {
        public /* synthetic */ KeyguardStyleClockControllerImpl this$0;

        @Override // com.oplus.systemui.keyguard.data.personalise.observer.AssociatedSignalHub.IDataChangedCallback
        public final void onDataChanged(String str) {
            KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl = this.this$0;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("onDataChanged personalityData: ", str, "KeyguardStyleClockController-->", "SystemUi--Keyguard");
            }
            if (KeyguardStyleClockControllerImpl.isFoldDeviceFolding()) {
                return;
            }
            keyguardStyleClockControllerImpl.recordPersonalityData(str);
            keyguardStyleClockControllerImpl.loadPluginOnMainThread();
            OneShotAnimController oneShotAnimControllerOrNull = keyguardStyleClockControllerImpl.getOneShotAnimControllerOrNull();
            if (oneShotAnimControllerOrNull != null) {
                OneShotAnimController.updateUiStateToLauncherAsync$default(oneShotAnimControllerOrNull, false, 0, 0, null, "onDataChanged", 46);
            }
        }

        @Override // com.oplus.systemui.keyguard.data.personalise.observer.AssociatedSignalHub.IDataChangedCallback
        public final void onSecondaryDislayDataChanged(String str) {
            KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl = this.this$0;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("onSecondaryDislayDataChanged personalityDataSecondaryDislay: ", str, "KeyguardStyleClockController-->", "SystemUi--Keyguard");
            }
            if (KeyguardStyleClockControllerImpl.isFoldDeviceFolding()) {
                keyguardStyleClockControllerImpl.recordPersonalityData(keyguardStyleClockControllerImpl.getPersonalityDataWithDisplay());
                keyguardStyleClockControllerImpl.loadPluginOnMainThread();
                OneShotAnimController oneShotAnimControllerOrNull = keyguardStyleClockControllerImpl.getOneShotAnimControllerOrNull();
                if (oneShotAnimControllerOrNull != null) {
                    OneShotAnimController.updateUiStateToLauncherAsync$default(oneShotAnimControllerOrNull, false, 0, 0, null, "onSecondaryDislayDataChanged", 46);
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockControllerImpl$onInit$5, reason: invalid class name */
    public final class AnonymousClass5 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ KeyguardStyleClockControllerImpl this$0;

        public /* synthetic */ AnonymousClass5(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() throws Resources.NotFoundException {
            int i = 2;
            int i2 = 0;
            switch (this.$r8$classId) {
                case 0:
                    if (this.this$0.shouldReapplyCurrentThemeNow()) {
                        KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl = this.this$0;
                        keyguardStyleClockControllerImpl.reapplyCurrentThemeRetryCount = 0;
                        keyguardStyleClockControllerImpl.upgradeGraffitiThemeIfNeeded();
                        break;
                    }
                    break;
                case 1:
                    this.this$0.checkAodEnableEnergySaving();
                    break;
                case 2:
                    this.this$0.checkUpdateAodStyleType();
                    break;
                case 3:
                    this.this$0.checkUpdateAodStyleType();
                    break;
                case 4:
                    this.this$0.notifyPluginsApplyLiveClock(PersonalityData.NONE_LIVE_CLOCK);
                    break;
                case 5:
                    KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl2 = this.this$0;
                    keyguardStyleClockControllerImpl2.setFpStateInCapsule((ILockScreenExtStateController.ExtStateEvent) keyguardStyleClockControllerImpl2.lockScreenNotificationExtStateManager.getExtStateEvent().getValue(), ((Number) ((NotificationCapsuleContainer) this.this$0.capsuleContainer.get()).getPreChildCountFlow().getValue()).intValue());
                    break;
                case 6:
                    KeyguardStyleClockConfigRecord keyguardStyleClockConfigRecord = KeyguardStyleClockConfigRecord.INSTANCE;
                    if (keyguardStyleClockConfigRecord.refreshDefaultClockConfigIfNeeded(this.this$0.context, this.this$0.userFileManagerImpl, this.this$0.keyguardPlugin)) {
                        KeyguardPlugin keyguardPlugin = this.this$0.keyguardPlugin;
                        PersonalityData personalityData = keyguardStyleClockConfigRecord.getPersonalityData();
                        keyguardPlugin.setStyleData(personalityData != null ? personalityData.getStyleData() : null);
                        break;
                    }
                    break;
                case 7:
                    KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl3 = this.this$0;
                    KeyguardStyleClockConfigRecord keyguardStyleClockConfigRecord2 = KeyguardStyleClockConfigRecord.INSTANCE;
                    KeyguardStyleClockControllerImpl$$ExternalSyntheticLambda3 keyguardStyleClockControllerImpl$$ExternalSyntheticLambda3 = new KeyguardStyleClockControllerImpl$$ExternalSyntheticLambda3(i);
                    keyguardStyleClockControllerImpl$$ExternalSyntheticLambda3.f$0 = keyguardStyleClockControllerImpl3;
                    VarHandle.storeStoreFence();
                    keyguardStyleClockConfigRecord2.tryApplyRecord(keyguardStyleClockControllerImpl$$ExternalSyntheticLambda3);
                    KeyguardStyleClockControllerImpl.access$initForOneShot(this.this$0);
                    break;
                case 8:
                    this.this$0.loadDeepSceneryImage(0);
                    this.this$0.loadMaterialImage();
                    break;
                case 9:
                    this.this$0.loadDeepSceneryImage(0);
                    this.this$0.loadMaterialImage();
                    break;
                case 10:
                    this.this$0.oneShotWallpaperLayerCapture.start((WakefulnessLifecycle) this.this$0.wakefulnessLifecycle.get());
                    KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl4 = this.this$0;
                    keyguardStyleClockControllerImpl4.recordPersonalityData(keyguardStyleClockControllerImpl4.getPersonalityDataWithDisplay());
                    this.this$0.loadPluginOnMainThread();
                    break;
                case 11:
                    ((DefaultKeyguardInSettingsObserver) this.this$0.defaultKeyguardInSettingsObserver.get()).onOplusKeyguardLoad();
                    KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl5 = this.this$0;
                    KeyguardStyleClockControllerImpl.setKeyguardStyleClockVisibility$default(keyguardStyleClockControllerImpl5, ((StatusBarStateControllerImpl) keyguardStyleClockControllerImpl5.statusBarStateControllerImpl.get()).getState(), ((KeyguardStateControllerImpl) ((KeyguardStateController) this.this$0.keyguardStateController.get())).mKeyguardFadingAway, "onOplusKeyguardLoad", 8);
                    break;
                case 12:
                    KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl6 = this.this$0;
                    keyguardStyleClockControllerImpl6.reapplyCurrentThemeRetryCount = 0;
                    keyguardStyleClockControllerImpl6.upgradeGraffitiThemeIfNeeded();
                    break;
                case 13:
                    this.this$0.upgradeGraffitiThemeIfNeeded();
                    break;
                case 14:
                    this.this$0.loadDeepSceneryImage(1);
                    break;
                case 15:
                    KeyguardStyleClockControllerImpl.access$reloadPlugin(this.this$0);
                    KeyguardStyleClockControllerImpl.access$initForOneShot(this.this$0);
                    break;
                case 16:
                    ClockSettingsValueProxy.Companion.setKeyguardStyleClockUseTheme(this.this$0.context, 1);
                    break;
                case 17:
                    ClockSettingsValueProxy.Companion.setKeyguardStyleClockUseTheme(this.this$0.context, 0);
                    break;
                case 18:
                    ClockStyleConfig clockStyleConfig = KeyguardStyleClockConfigRecord.INSTANCE.getClockStyleConfig();
                    int clockStyle = clockStyleConfig != null ? clockStyleConfig.getClockStyle() : ClockStyle.CENTER_HORIZONTAL_SINGLE_CLOCK.getIndex();
                    if (clockStyle == ClockStyle.START_VERTICAL_SINGLE_CLOCK.getIndex() || clockStyle == ClockStyle.START_HORIZONTAL_SINGLE_CLOCK.getIndex()) {
                        i = 1;
                    } else if (clockStyle != ClockStyle.END_VERTICAL_SINGLE_CLOCK.getIndex() && clockStyle != ClockStyle.END_HORIZONTAL_SINGLE_CLOCK.getIndex()) {
                        i = 0;
                    }
                    ClockSettingsValueProxy.Companion companion = ClockSettingsValueProxy.Companion;
                    companion.setKeyguardStyleClockGravity(this.this$0.context, i);
                    boolean zIsBaseClockShowing = this.this$0.isBaseClockShowing();
                    KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl7 = this.this$0;
                    if (!keyguardStyleClockControllerImpl7.dualClockEnable && zIsBaseClockShowing) {
                        i2 = i;
                    }
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                        MobileInputLogger$$ExternalSyntheticOutline0.m(i2, "KeyguardStyleClockController-->", "SystemUi--Keyguard", TextFieldImplKt$$ExternalSyntheticOutline0.m("isBaseClockConfig :", " dualClockEnable: ", " aodClockGravity :", zIsBaseClockShowing, keyguardStyleClockControllerImpl7.dualClockEnable));
                    }
                    companion.setKeyguardStyleAODClockGravity(this.this$0.context, i2);
                    break;
                default:
                    this.this$0.loadDeepSceneryImage(0);
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockControllerImpl$onInit$7, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass7 extends SuspendLambda implements Function3 {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockControllerImpl$onInit$7$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ KeyguardStyleClockControllerImpl this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockControllerImpl$onInit$7$1$1, reason: invalid class name and collision with other inner class name */
            final class C07141 extends SuspendLambda implements Function2 {
                int label;
                final /* synthetic */ KeyguardStyleClockControllerImpl this$0;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockControllerImpl$onInit$7$1$1$1, reason: invalid class name and collision with other inner class name */
                /* loaded from: classes.dex */
                public final class C07151 implements FlowCollector {
                    public final /* synthetic */ int $r8$classId;
                    public /* synthetic */ KeyguardStyleClockControllerImpl this$0;

                    public /* synthetic */ C07151(int i) {
                        this.$r8$classId = i;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        OneShotAnimController oneShotAnimControllerOrNull;
                        boolean z = false;
                        switch (this.$r8$classId) {
                            case 0:
                                float fFloatValue = ((Number) obj).floatValue();
                                KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl = this.this$0;
                                if (fFloatValue > 0.0f && keyguardStyleClockControllerImpl.keyguardStyleClock.getVisibility() != 0) {
                                    KeyguardStyleClockControllerImpl.setKeyguardStyleClockVisibility$default(keyguardStyleClockControllerImpl, ((StatusBarStateControllerImpl) keyguardStyleClockControllerImpl.statusBarStateControllerImpl.get()).getState(), ((KeyguardStateControllerImpl) ((KeyguardStateController) keyguardStyleClockControllerImpl.keyguardStateController.get())).mKeyguardFadingAway, "lockscreenAnimFraction", 8);
                                }
                                break;
                            case 1:
                                ((Boolean) obj).getClass();
                                this.this$0.loadDeepSceneryImage(0);
                                break;
                            case 2:
                                this.this$0.wallpaperDeliveryController.onShadeKeyguardOccludedChanged(((Boolean) obj).booleanValue());
                                break;
                            case 3:
                                this.this$0.wallpaperLayerCaptureController.onWallpaperCaptureSourceChanged();
                                break;
                            case 4:
                                this.this$0.wallpaperDeliveryController.onOneShotAnimSceneChanged();
                                break;
                            case 5:
                                OplusKeyguardClockViewModel.ClockSizeState clockSizeState = (OplusKeyguardClockViewModel.ClockSizeState) obj;
                                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                                    Log.d("SystemUi--Keyguard", "KeyguardStyleClockController-->".concat("collect: clockSizeState=" + clockSizeState));
                                }
                                KeyguardStyleClockControllerImpl.access$handleKeyguardStyleClockSizeState(this.this$0, clockSizeState);
                                break;
                            case 6:
                                float fFloatValue2 = ((Number) obj).floatValue();
                                KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl2 = this.this$0;
                                if (((StatusBarStateControllerImpl) keyguardStyleClockControllerImpl2.statusBarStateControllerImpl.get()).getState() != 0) {
                                    Trace.traceCounter(8L, "kgdClockAlpha", (int) (100.0f * fFloatValue2));
                                    OplusLockscreenShadeTransitionControllerEx oplusLockscreenShadeTransitionControllerEx = (OplusLockscreenShadeTransitionControllerEx) keyguardStyleClockControllerImpl2.lockscreenShadeTransitionControllerEx.get();
                                    if (oplusLockscreenShadeTransitionControllerEx.isOnOrGoingOrLeavingNtfCenter() || ((Number) ((ShadeInteractor) keyguardStyleClockControllerImpl2.shadeInteractor.get()).getQsExpansion().getValue()).floatValue() > 0.0f || (fFloatValue2 < 1.0f && ((Number) oplusLockscreenShadeTransitionControllerEx.getLockscreenAnimFraction().getValue()).floatValue() < 1.0f)) {
                                        z = true;
                                    }
                                    if (((OneShotAnimState) keyguardStyleClockControllerImpl2.oneShotAnimStateLazy.get()).isUnlockOrInterruptScene() || (((KeyguardStateControllerImpl) ((KeyguardStateController) keyguardStyleClockControllerImpl2.keyguardStateController.get())).mShowing && ((KeyguardStateControllerImpl) ((KeyguardStateController) keyguardStyleClockControllerImpl2.keyguardStateController.get())).mCanDismissLockScreen && (oneShotAnimControllerOrNull = keyguardStyleClockControllerImpl2.getOneShotAnimControllerOrNull()) != null && oneShotAnimControllerOrNull.willSupportOneShotForUnlock() && !z)) {
                                        keyguardStyleClockControllerImpl2.setKeyguardStyleClockAlpha("clockAlphaOneshot", 1.0f);
                                    } else {
                                        keyguardStyleClockControllerImpl2.setKeyguardStyleClockAlpha("clockAlpha", fFloatValue2);
                                    }
                                }
                                break;
                            case 7:
                                if (((Boolean) obj).booleanValue()) {
                                    ((OneShotAnimController) this.this$0.oneShotAnimControllerLazy.get()).handleSleepOrOccluded("OnOrGoingOrLeavingNtfCenter");
                                }
                                break;
                            case 8:
                                float fFloatValue3 = ((Number) obj).floatValue();
                                KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl3 = this.this$0;
                                if (((StatusBarStateControllerImpl) keyguardStyleClockControllerImpl3.statusBarStateControllerImpl.get()).getState() != 0) {
                                    ((KeyguardStyleWidgetUIControllerImpl) keyguardStyleClockControllerImpl3.keyguardStyleWidgetUIController.get()).setKeyguardStyleWidgetAlpha(fFloatValue3);
                                }
                                break;
                            case 9:
                                float fFloatValue4 = ((Number) obj).floatValue();
                                KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl4 = this.this$0;
                                if (((StatusBarStateControllerImpl) keyguardStyleClockControllerImpl4.statusBarStateControllerImpl.get()).getState() != 0) {
                                    Pair<Float, Float> targetScaleFadePivot = ((NotificationPanelViewControllerEx) keyguardStyleClockControllerImpl4.notificationPanelViewControllerEx.get()).getTargetScaleFadePivot();
                                    KeyguardStyleClockControllerImpl.access$setKeyguardStyleClockScale(keyguardStyleClockControllerImpl4, fFloatValue4, ((Number) targetScaleFadePivot.component1()).floatValue(), ((Number) targetScaleFadePivot.component2()).floatValue());
                                }
                                break;
                            case 10:
                                float fFloatValue5 = ((Number) obj).floatValue();
                                KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl5 = this.this$0;
                                ((StatusBarStateControllerImpl) keyguardStyleClockControllerImpl5.statusBarStateControllerImpl.get()).getState();
                                Pair<Float, Float> targetScaleFadePivot2 = ((NotificationPanelViewControllerEx) keyguardStyleClockControllerImpl5.notificationPanelViewControllerEx.get()).getTargetScaleFadePivot();
                                KeyguardStyleClockControllerImpl.access$setClockPluginContainerScale(keyguardStyleClockControllerImpl5, fFloatValue5, ((Number) targetScaleFadePivot2.component1()).floatValue(), ((Number) targetScaleFadePivot2.component2()).floatValue());
                                break;
                            default:
                                OplusNotificationCapsuleInteractor.CapsulePosition capsulePosition = (OplusNotificationCapsuleInteractor.CapsulePosition) obj;
                                KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl6 = this.this$0;
                                if (((ILockScreenExtStateController.ExtStateEvent) keyguardStyleClockControllerImpl6.lockScreenNotificationExtStateManager.getExtStateEvent().getValue()).getNewState() == 1) {
                                    ClockPlugin clockPlugin = keyguardStyleClockControllerImpl6.clockPlugin;
                                    Bundle bundle = new Bundle();
                                    bundle.putInt("notificationCapsuleInitY", capsulePosition.getInitY());
                                    bundle.putInt("notificationCapsuleMaxTranslationY", capsulePosition.getMaxTranslationY());
                                    bundle.putInt("notificationCapsuleTranslationY", capsulePosition.getTranslationY());
                                    clockPlugin.sendCommand("notificationCapsulePositionChange", bundle);
                                }
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C07141(KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = keyguardStyleClockControllerImpl;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C07141(this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C07141) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        StateFlow lockscreenAnimFraction = ((OplusLockscreenShadeTransitionControllerEx) this.this$0.lockscreenShadeTransitionControllerEx.get()).getLockscreenAnimFraction();
                        KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl = this.this$0;
                        C07151 c07151 = new C07151(0);
                        c07151.this$0 = keyguardStyleClockControllerImpl;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (lockscreenAnimFraction.collect(c07151, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    Regex$$ExternalSyntheticBUOutline0.m$1();
                    return null;
                }
            }

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockControllerImpl$onInit$7$1$10, reason: invalid class name */
            final class AnonymousClass10 extends SuspendLambda implements Function2 {
                int label;
                final /* synthetic */ KeyguardStyleClockControllerImpl this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass10(KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = keyguardStyleClockControllerImpl;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass10(this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass10) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    int i2 = 1;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        StateFlow stateFlowIsLockScreenWallpaperEnableFlow = ((OplusLockScreenWallpaperController) this.this$0.oplusLockScreenWallpaperController.get()).isLockScreenWallpaperEnableFlow();
                        KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl = this.this$0;
                        C07141.C07151 c07151 = new C07141.C07151(i2);
                        c07151.this$0 = keyguardStyleClockControllerImpl;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (stateFlowIsLockScreenWallpaperEnableFlow.collect(c07151, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    Regex$$ExternalSyntheticBUOutline0.m$1();
                    return null;
                }
            }

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockControllerImpl$onInit$7$1$11, reason: invalid class name */
            final class AnonymousClass11 extends SuspendLambda implements Function2 {
                int label;
                final /* synthetic */ KeyguardStyleClockControllerImpl this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass11(KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = keyguardStyleClockControllerImpl;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass11(this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass11) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow flowIsKeyguardOccluded = this.this$0.notificationShadeWindowModel.isKeyguardOccluded();
                        KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl = this.this$0;
                        C07141.C07151 c07151 = new C07141.C07151(2);
                        c07151.this$0 = keyguardStyleClockControllerImpl;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (flowIsKeyguardOccluded.collect(c07151, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                }
            }

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockControllerImpl$onInit$7$1$12, reason: invalid class name */
            final class AnonymousClass12 extends SuspendLambda implements Function2 {
                int label;
                final /* synthetic */ KeyguardStyleClockControllerImpl this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass12(KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = keyguardStyleClockControllerImpl;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass12(this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass12) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        StateFlow lockScreenWallpaperWindowInfoFlow = ((OplusWallpaperAnimControllerImpl) this.this$0.oplusWallpaperAnimControllerImpl.get()).getLockScreenWallpaperWindowInfoFlow();
                        KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl = this.this$0;
                        C07141.C07151 c07151 = new C07141.C07151(3);
                        c07151.this$0 = keyguardStyleClockControllerImpl;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (lockScreenWallpaperWindowInfoFlow.collect(c07151, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    Regex$$ExternalSyntheticBUOutline0.m$1();
                    return null;
                }
            }

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockControllerImpl$onInit$7$1$13, reason: invalid class name */
            final class AnonymousClass13 extends SuspendLambda implements Function2 {
                int label;
                final /* synthetic */ KeyguardStyleClockControllerImpl this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass13(KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = keyguardStyleClockControllerImpl;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass13(this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass13) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    int i2 = 1;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow flowDistinctUntilChangedBy = FlowKt.distinctUntilChangedBy(((OneShotAnimState) this.this$0.oneShotAnimStateLazy.get()).getOneShotStateFlow(), new KeyguardStyleClockControllerImpl$$ExternalSyntheticLambda0(i2));
                        KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl = this.this$0;
                        C07141.C07151 c07151 = new C07141.C07151(4);
                        c07151.this$0 = keyguardStyleClockControllerImpl;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (flowDistinctUntilChangedBy.collect(c07151, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                }
            }

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockControllerImpl$onInit$7$1$2, reason: invalid class name */
            final class AnonymousClass2 extends SuspendLambda implements Function2 {
                int label;
                final /* synthetic */ KeyguardStyleClockControllerImpl this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass2(KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = keyguardStyleClockControllerImpl;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass2(this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        StateFlow clockSizeStateFlow = this.this$0.keyguardClockViewModel.getClockSizeStateFlow();
                        KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl = this.this$0;
                        C07141.C07151 c07151 = new C07141.C07151(5);
                        c07151.this$0 = keyguardStyleClockControllerImpl;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (clockSizeStateFlow.collect(c07151, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    Regex$$ExternalSyntheticBUOutline0.m$1();
                    return null;
                }
            }

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockControllerImpl$onInit$7$1$3, reason: invalid class name */
            final class AnonymousClass3 extends SuspendLambda implements Function2 {
                int label;
                final /* synthetic */ KeyguardStyleClockControllerImpl this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass3(KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = keyguardStyleClockControllerImpl;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass3(this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow clockAlpha = this.this$0.keyguardClockViewModel.getClockAlpha();
                        KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl = this.this$0;
                        C07141.C07151 c07151 = new C07141.C07151(6);
                        c07151.this$0 = keyguardStyleClockControllerImpl;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (clockAlpha.collect(c07151, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                }
            }

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockControllerImpl$onInit$7$1$4, reason: invalid class name */
            final class AnonymousClass4 extends SuspendLambda implements Function2 {
                int label;
                final /* synthetic */ KeyguardStyleClockControllerImpl this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass4(KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = keyguardStyleClockControllerImpl;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass4(this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        StateFlow stateFlowIsKgNtfCenterExpanded = ((OplusLockscreenShadeTransitionControllerEx) this.this$0.lockscreenShadeTransitionControllerEx.get()).isKgNtfCenterExpanded();
                        KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl = this.this$0;
                        C07141.C07151 c07151 = new C07141.C07151(7);
                        c07151.this$0 = keyguardStyleClockControllerImpl;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (stateFlowIsKgNtfCenterExpanded.collect(c07151, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    Regex$$ExternalSyntheticBUOutline0.m$1();
                    return null;
                }
            }

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockControllerImpl$onInit$7$1$5, reason: invalid class name */
            final class AnonymousClass5 extends SuspendLambda implements Function2 {
                int label;
                final /* synthetic */ KeyguardStyleClockControllerImpl this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass5(KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = keyguardStyleClockControllerImpl;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass5(this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass5) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow widgetAlpha = this.this$0.keyguardClockViewModel.getWidgetAlpha();
                        KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl = this.this$0;
                        C07141.C07151 c07151 = new C07141.C07151(8);
                        c07151.this$0 = keyguardStyleClockControllerImpl;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (widgetAlpha.collect(c07151, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                }
            }

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockControllerImpl$onInit$7$1$6, reason: invalid class name */
            final class AnonymousClass6 extends SuspendLambda implements Function2 {
                int label;
                final /* synthetic */ KeyguardStyleClockControllerImpl this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass6(KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = keyguardStyleClockControllerImpl;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass6(this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass6) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow clockScale = this.this$0.keyguardClockViewModel.getClockScale();
                        KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl = this.this$0;
                        C07141.C07151 c07151 = new C07141.C07151(9);
                        c07151.this$0 = keyguardStyleClockControllerImpl;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (clockScale.collect(c07151, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                }
            }

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockControllerImpl$onInit$7$1$7, reason: invalid class name and collision with other inner class name */
            final class C07167 extends SuspendLambda implements Function2 {
                int label;
                final /* synthetic */ KeyguardStyleClockControllerImpl this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C07167(KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = keyguardStyleClockControllerImpl;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C07167(this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C07167) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow oneshotClockScale = this.this$0.keyguardClockViewModel.getOneshotClockScale();
                        KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl = this.this$0;
                        C07141.C07151 c07151 = new C07141.C07151(10);
                        c07151.this$0 = keyguardStyleClockControllerImpl;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (oneshotClockScale.collect(c07151, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                }
            }

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockControllerImpl$onInit$7$1$8, reason: invalid class name */
            final class AnonymousClass8 extends SuspendLambda implements Function2 {
                int label;
                final /* synthetic */ KeyguardStyleClockControllerImpl this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass8(KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = keyguardStyleClockControllerImpl;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass8(this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass8) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        StateFlow capsulePositionFlow = this.this$0.notificationCapsuleInteractorImpl.getCapsulePositionFlow();
                        KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl = this.this$0;
                        C07141.C07151 c07151 = new C07141.C07151(11);
                        c07151.this$0 = keyguardStyleClockControllerImpl;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (capsulePositionFlow.collect(c07151, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    Regex$$ExternalSyntheticBUOutline0.m$1();
                    return null;
                }
            }

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockControllerImpl$onInit$7$1$9, reason: invalid class name */
            final class AnonymousClass9 extends SuspendLambda implements Function2 {
                int label;
                final /* synthetic */ KeyguardStyleClockControllerImpl this$0;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockControllerImpl$onInit$7$1$9$1, reason: invalid class name and collision with other inner class name */
                /* loaded from: classes2.dex */
                final class C07171 extends SuspendLambda implements Function3 {
                    /* synthetic */ int I$0;
                    /* synthetic */ Object L$0;
                    int label;
                    final /* synthetic */ KeyguardStyleClockControllerImpl this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C07171(KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl, Continuation continuation) {
                        super(3, continuation);
                        this.this$0 = keyguardStyleClockControllerImpl;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        int iIntValue = ((Number) obj2).intValue();
                        C07171 c07171 = new C07171(this.this$0, (Continuation) obj3);
                        c07171.L$0 = (ILockScreenExtStateController.ExtStateEvent) obj;
                        c07171.I$0 = iIntValue;
                        return c07171.invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
                        ILockScreenExtStateController.ExtStateEvent extStateEvent = (ILockScreenExtStateController.ExtStateEvent) this.L$0;
                        int i = this.I$0;
                        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label != 0) {
                            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                        this.this$0.setFpStateInCapsule(extStateEvent, i);
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass9(KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = keyguardStyleClockControllerImpl;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass9(this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass9) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow flowCombine = FlowKt.combine(this.this$0.lockScreenNotificationExtStateManager.getExtStateEvent(), ((NotificationCapsuleContainer) this.this$0.capsuleContainer.get()).getPreChildCountFlow(), new C07171(this.this$0, null));
                        this.label = 1;
                        if (FlowKt.collect(flowCombine, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl, Continuation continuation) {
                super(2, continuation);
                this.this$0 = keyguardStyleClockControllerImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                BuildersKt.launch$default(coroutineScope, null, null, new C07141(this.this$0, null), 3);
                BuildersKt.launch$default(coroutineScope, Dispatchers.getMain().getImmediate(), null, new AnonymousClass2(this.this$0, null), 2);
                BuildersKt.launch$default(coroutineScope, Dispatchers.getMain().getImmediate(), null, new AnonymousClass3(this.this$0, null), 2);
                BuildersKt.launch$default(coroutineScope, Dispatchers.getMain().getImmediate(), null, new AnonymousClass4(this.this$0, null), 2);
                BuildersKt.launch$default(coroutineScope, Dispatchers.getMain().getImmediate(), null, new AnonymousClass5(this.this$0, null), 2);
                BuildersKt.launch$default(coroutineScope, Dispatchers.getMain().getImmediate(), null, new AnonymousClass6(this.this$0, null), 2);
                BuildersKt.launch$default(coroutineScope, Dispatchers.getMain().getImmediate(), null, new C07167(this.this$0, null), 2);
                BuildersKt.launch$default(coroutineScope, Dispatchers.getMain().getImmediate(), null, new AnonymousClass8(this.this$0, null), 2);
                BuildersKt.launch$default(coroutineScope, Dispatchers.getMain().getImmediate(), null, new AnonymousClass9(this.this$0, null), 2);
                BuildersKt.launch$default(coroutineScope, Dispatchers.getMain().getImmediate(), null, new AnonymousClass10(this.this$0, null), 2);
                BuildersKt.launch$default(coroutineScope, Dispatchers.getMain().getImmediate(), null, new AnonymousClass11(this.this$0, null), 2);
                BuildersKt.launch$default(coroutineScope, Dispatchers.getMain().getImmediate(), null, new AnonymousClass12(this.this$0, null), 2);
                BuildersKt.launch$default(coroutineScope, Dispatchers.getMain().getImmediate(), null, new AnonymousClass13(this.this$0, null), 2);
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass7(Continuation continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass7 anonymousClass7 = KeyguardStyleClockControllerImpl.this.new AnonymousClass7((Continuation) obj3);
            anonymousClass7.L$0 = (LifecycleOwner) obj;
            return anonymousClass7.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Lifecycle.State state = Lifecycle.State.CREATED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(KeyguardStyleClockControllerImpl.this, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(lifecycleOwner);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockControllerImpl$onLayoutDirectionChanged$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    public final class RunnableC20632 implements Runnable {
        public /* synthetic */ int $curUserId;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ Object this$0;

        public /* synthetic */ RunnableC20632(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    PersonalityDataProvider.Companion.clearDeepSceneryImageFile(((KeyguardStyleClockControllerImpl) this.this$0).context, this.$curUserId);
                    break;
                default:
                    PersonalityDataProvider.Companion companion = PersonalityDataProvider.Companion;
                    companion.clearOplusLockscreenWallpaperPreviewFile((Context) this.this$0, this.$curUserId);
                    companion.clearDeepSceneryImageFile((Context) this.this$0, this.$curUserId);
                    companion.clearMaterialImageFile((Context) this.this$0, this.$curUserId);
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockControllerImpl$setSuppressDepthSceneryShowing$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ boolean $applyLocalAlpha;
        public /* synthetic */ boolean $changed;
        public /* synthetic */ String $reason;
        public /* synthetic */ boolean $suppress;
        public /* synthetic */ KeyguardStyleClockControllerImpl this$0;

        @Override // java.lang.Runnable
        public final void run() {
            ImageView imageView = this.this$0.deepSceneryView;
            if (imageView != null) {
                boolean z = this.$suppress;
                boolean z2 = this.$applyLocalAlpha;
                if (!z) {
                    imageView.setVisibility(0);
                    imageView.setAlpha(1.0f);
                    imageView.bringToFront();
                } else if (z2) {
                    imageView.animate().cancel();
                    imageView.setAlpha(0.0f);
                }
            }
            if (this.$changed) {
                ClockPlugin clockPlugin = this.this$0.clockPlugin;
                Bundle bundle = new Bundle();
                boolean z3 = this.$suppress;
                String str = this.$reason;
                bundle.putBoolean("isSuppressDepthSceneryShowing", z3);
                bundle.putString("isSuppressDepthSceneryShowingReason", str);
                clockPlugin.sendCommand("setSuppressDepthSceneryShowing", bundle);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockControllerImpl$updateSystemClockTime$1, reason: invalid class name and case insensitive filesystem */
    public final class RunnableC20641 implements Runnable {
        public /* synthetic */ long $time;
        public /* synthetic */ KeyguardStyleClockControllerImpl this$0;

        @Override // java.lang.Runnable
        public final void run() {
            Settings.Global.putLong(this.this$0.context.getContentResolver(), KeyguardStyleClockControllerImpl.SETTING_COLORFUL_ENGINE_SYSTEM_CLOCK_TIME, this.$time);
        }
    }

    public static Unit $r8$lambda$Exhy7kDGyKrSxn_Ton5o1o8VXPg(KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl, Bitmap bitmap) {
        OneShotAnimController oneShotAnimControllerOrNull = keyguardStyleClockControllerImpl.getOneShotAnimControllerOrNull();
        if (oneShotAnimControllerOrNull != null) {
            oneShotAnimControllerOrNull.sendLiveWallpaperToSystemUiIfNeeded(bitmap);
        }
        return Unit.INSTANCE;
    }

    public static boolean $r8$lambda$LdI8jPj0G12F1A8dd5ZEErmayaw(KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl) {
        ScrimViewEx ext;
        ViewBlurProxy viewBlurProxy;
        if (((StatusBarStateControllerImpl) keyguardStyleClockControllerImpl.statusBarStateControllerImpl.get()).getState() != 1) {
            ScrimController scrimController = (ScrimController) keyguardStyleClockControllerImpl.scrimController.get();
            ScrimView[] scrimViewArr = {scrimController.getScrimBehind(), scrimController.getScrimInFront(), scrimController.getNotificationsScrim()};
            for (int i = 0; i < 3; i++) {
                ScrimView scrimView = scrimViewArr[i];
                if (scrimView != null && (ext = scrimView.getExt()) != null && (viewBlurProxy = ext.getViewBlurProxy()) != null && viewBlurProxy.getBlurEnabled()) {
                    return true;
                }
            }
        }
        return false;
    }

    public static KeyguardWallpaperLayerCaptureController.WallpaperCaptureSource $r8$lambda$Zc9vskeJxrvBsBagZEL1f0lpgPQ(KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl) {
        Rect rect;
        Rect rect2;
        OplusWindowInfo oplusWindowInfo = (OplusWindowInfo) ((OplusWallpaperAnimControllerImpl) keyguardStyleClockControllerImpl.oplusWallpaperAnimControllerImpl.get()).getLockScreenWallpaperWindowInfoFlow().getValue();
        SurfaceControl surfaceControl = oplusWindowInfo != null ? oplusWindowInfo.mSurfaceControl : null;
        int iHeight = 0;
        int iWidth = (oplusWindowInfo == null || (rect2 = oplusWindowInfo.mBounds) == null) ? 0 : rect2.width();
        if (oplusWindowInfo != null && (rect = oplusWindowInfo.mBounds) != null) {
            iHeight = rect.height();
        }
        return new KeyguardWallpaperLayerCaptureController.WallpaperCaptureSource(surfaceControl, iWidth, iHeight);
    }

    public static boolean $r8$lambda$fmWRJ0ZV0_Cg3YEpYpjNRWRGeq0(KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl) {
        keyguardStyleClockControllerImpl.wallpaperDeliveryController.hasPendingBitmapRequest = false;
        KeyguardPlugin keyguardPlugin = keyguardStyleClockControllerImpl.keyguardPlugin;
        int currentUser = KeyguardUpdateMonitor.getCurrentUser();
        keyguardPlugin.release();
        keyguardPlugin.setUp(currentUser, 14);
        Bundle bundleSendCommand = keyguardStyleClockControllerImpl.clockPlugin.sendCommand("isPluginLoaded", null);
        if (bundleSendCommand != null) {
            return bundleSendCommand.getBoolean("isPluginLoaded");
        }
        return false;
    }

    public static Unit $r8$lambda$od1FLiPihzYdsxhqbVk5yIabw6k(KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl, int i) throws Resources.NotFoundException {
        keyguardStyleClockControllerImpl.clockPlugin.sendCommand("blockRender", null);
        sendExpectedClockHeight$default(keyguardStyleClockControllerImpl, false, -2, 1);
        keyguardStyleClockControllerImpl.deliverPluginClockState(keyguardStyleClockControllerImpl.toPluginUiState(keyguardStyleClockControllerImpl.realUiState), "clockSizeChangeWrapper", i, true, keyguardStyleClockControllerImpl.deliverClockSizeToLauncher);
        keyguardStyleClockControllerImpl.clockPlugin.sendCommand("unblockRender", null);
        return Unit.INSTANCE;
    }

    public static boolean $r8$lambda$qs7Oejpma8kMI_4CbzxJ7S0HFp4(KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl) throws Resources.NotFoundException {
        keyguardStyleClockControllerImpl.keyguardPlugin.setUp(KeyguardUpdateMonitor.getCurrentUser(), 14);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "KeyguardStyleClockController-->loadPlugin: Start load");
        }
        keyguardStyleClockControllerImpl.clockPlugin.registerCallback(keyguardStyleClockControllerImpl.keyguardStyleClockCallback);
        keyguardStyleClockControllerImpl.sendKeyguardStateCommands(keyguardStyleClockControllerImpl.getAssociatedSignalHub().getState());
        keyguardStyleClockControllerImpl.clockPlugin.setDualClockEnable(keyguardStyleClockControllerImpl.dualClockEnable);
        keyguardStyleClockControllerImpl.keyguardPlugin.getWidgetPlugin().setDualClockEnable(keyguardStyleClockControllerImpl.dualClockEnable);
        int i = keyguardStyleClockControllerImpl.realUiState != 0 ? keyguardStyleClockControllerImpl.realUiState : ((((NotificationShadeWindowControllerImpl) ((NotificationShadeWindowController) keyguardStyleClockControllerImpl.notificationShadeWindowController.get())).isPowerBlock() || ((WakefulnessLifecycle) keyguardStyleClockControllerImpl.wakefulnessLifecycle.get()).getWakefulness() == 3) && AodData.getInstance(keyguardStyleClockControllerImpl.context).mAodOptionsMgr.isCurrentAodSwitchEnable()) ? 3 : ((KeyguardUpdateMonitor) keyguardStyleClockControllerImpl.keyguardUpdateMonitor.get()).isKeyguardVisible$1() ? 2 : 1;
        int pluginUiState = keyguardStyleClockControllerImpl.toPluginUiState(i);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            MobileInputLogger$$ExternalSyntheticOutline0.m(pluginUiState, "KeyguardStyleClockController-->", "SystemUi--Keyguard", FloatList$$ExternalSyntheticOutline0.m("checkUpdateUiState: realUiState=", keyguardStyleClockControllerImpl.realUiState, i, ", baseUiState=", ", pluginUiState="));
        }
        KeyguardClockSizeChangeWrapper keyguardClockSizeChangeWrapper = keyguardStyleClockControllerImpl.clockSizeChangeWrapper;
        keyguardStyleClockControllerImpl.deliverPluginClockState(pluginUiState, "checkUpdateUiState", keyguardClockSizeChangeWrapper.pluginClockSize(keyguardClockSizeChangeWrapper.useLauncherClockSize), false, false);
        keyguardStyleClockControllerImpl.checkUpdateAodStyleType();
        keyguardStyleClockControllerImpl.checkAodEnableEnergySaving();
        keyguardStyleClockControllerImpl.clockPlugin.sendCommand(SET_GALLERY_STYLE_TYPE, CommunalWidgetHost$$ExternalSyntheticOutline0.m(Settings.System.getIntForUser(keyguardStyleClockControllerImpl.context.getContentResolver(), SETTING_GALLERY_STYLE_TYPE, 0, KeyguardUpdateMonitor.getCurrentUser()), GALLERY_STYLE_TYPE));
        keyguardStyleClockControllerImpl.clockPlugin.setTime(System.currentTimeMillis());
        try {
            KeyguardPlugin keyguardPlugin = keyguardStyleClockControllerImpl.keyguardPlugin;
            PersonalityData personalityData = KeyguardStyleClockConfigRecord.INSTANCE.getPersonalityData();
            keyguardPlugin.setStyleData(personalityData != null ? personalityData.getStyleData() : null);
        } catch (Exception unused) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                PersonalityData personalityData2 = KeyguardStyleClockConfigRecord.INSTANCE.getPersonalityData();
                MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("Exception styleData=", personalityData2 != null ? personalityData2.getStyleData() : null, "KeyguardStyleClockController-->", "SystemUi--Keyguard");
            }
            keyguardStyleClockControllerImpl.keyguardPlugin.setStyleData(null);
        }
        PersonalityData personalityData3 = KeyguardStyleClockConfigRecord.INSTANCE.getPersonalityData();
        keyguardStyleClockControllerImpl.notifyPluginsApplyLiveClock(personalityData3 != null ? personalityData3.getLiveClockType() : null);
        sendExpectedClockHeight$default(keyguardStyleClockControllerImpl, false, 1, 5);
        keyguardStyleClockControllerImpl.updateDynamicMixColorState();
        Bundle bundleSendCommand = keyguardStyleClockControllerImpl.clockPlugin.sendCommand("isPluginLoaded", null);
        boolean z = bundleSendCommand != null ? bundleSendCommand.getBoolean("isPluginLoaded") : false;
        keyguardStyleClockControllerImpl.isPluginLoaded = z;
        if (z) {
            keyguardStyleClockControllerImpl.recordCurrentKeyguardClockStyleData();
            keyguardStyleClockControllerImpl.loadDeepSceneryImage(0);
            keyguardStyleClockControllerImpl.materialImageCache.clearCache();
            keyguardStyleClockControllerImpl.loadMaterialImage();
            Iterator it = CollectionsKt___CollectionsKt.toSet(keyguardStyleClockControllerImpl.clockPluginLoadStateListeners).iterator();
            while (it.hasNext()) {
                OplusHdrUIController$clockPluginLoadStateListener$1 oplusHdrUIController$clockPluginLoadStateListener$1 = (OplusHdrUIController$clockPluginLoadStateListener$1) ((ClockPluginLoadStateListener) it.next());
                OplusHdrUIController oplusHdrUIController = oplusHdrUIController$clockPluginLoadStateListener$1.this$0;
                oplusHdrUIController.isClockPluginSupportHdr = FeatureOption.isSupportHdrEffect(oplusHdrUIController.context, oplusHdrUIController$clockPluginLoadStateListener$1.this$0.keyguardPlugin.getStyleDescriptor().getDisplayedPackageName());
                OplusHdrUIController oplusHdrUIController2 = oplusHdrUIController$clockPluginLoadStateListener$1.this$0;
                boolean z2 = oplusHdrUIController2.clockLoaded;
                oplusHdrUIController2.clockLoaded = true;
                oplusHdrUIController2.notifyHdrEffectChangedCallbacks(oplusHdrUIController2.lastNotifiedState);
                oplusHdrUIController$clockPluginLoadStateListener$1.this$0.reapplyWindowByStateChange(z2, true);
            }
            KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
            AnonymousClass5 anonymousClass5 = new AnonymousClass5(18);
            anonymousClass5.this$0 = keyguardStyleClockControllerImpl;
            VarHandle.storeStoreFence();
            companion.runOnWorkThread(anonymousClass5);
        }
        setKeyguardStyleClockVisibility$default(keyguardStyleClockControllerImpl, ((StatusBarStateControllerImpl) keyguardStyleClockControllerImpl.statusBarStateControllerImpl.get()).getState(), ((KeyguardStateControllerImpl) ((KeyguardStateController) keyguardStyleClockControllerImpl.keyguardStateController.get())).mKeyguardFadingAway, "onClockPluginLoaded", 8);
        ((OplusKeyguardStyleBaseUIControllerImpl) keyguardStyleClockControllerImpl.keyguardStyleBaseUIController.get()).onKeyguardStylePluginLoaded();
        ((KeyguardStyleWidgetUIControllerImpl) keyguardStyleClockControllerImpl.keyguardStyleWidgetUIController.get()).onKeyguardStylePluginLoaded();
        return keyguardStyleClockControllerImpl.isPluginLoaded;
    }

    public static OneShotSurfaceHelper $r8$lambda$uuq2wSY7lQDa_hHsg6DV0qmSxUM(KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl) {
        OneShotAnimController oneShotAnimControllerOrNull = keyguardStyleClockControllerImpl.getOneShotAnimControllerOrNull();
        if (oneShotAnimControllerOrNull != null) {
            return oneShotAnimControllerOrNull.getSurfaceHelper();
        }
        return null;
    }

    public static AssociatedSignalHub $r8$lambda$v_3NTxre41Zlk_wsp0LKl8jWi2o(KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl) {
        return new AssociatedSignalHub(keyguardStyleClockControllerImpl.context, (KeyguardUpdateMonitor) keyguardStyleClockControllerImpl.keyguardUpdateMonitor.get(), keyguardStyleClockControllerImpl.pictorialMediator, keyguardStyleClockControllerImpl.userFileManagerImpl, keyguardStyleClockControllerImpl.userTracker, keyguardStyleClockControllerImpl.lockPatternUtils);
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockControllerImpl$darkWallpaperObserver$1] */
    /* JADX WARN: Type inference failed for: r1v15, types: [com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockControllerImpl$keyguardStyleServiceCallback$1] */
    public KeyguardStyleClockControllerImpl(Context context, final Handler handler, CustomOplusKeyguardStyleClock customOplusKeyguardStyleClock, KeyguardPlugin keyguardPlugin, ClockPlugin clockPlugin, dagger.Lazy lazy, dagger.Lazy lazy2, dagger.Lazy lazy3, dagger.Lazy lazy4, dagger.Lazy lazy5, dagger.Lazy lazy6, NotificationShadeWindowModel notificationShadeWindowModel, dagger.Lazy lazy7, dagger.Lazy lazy8, dagger.Lazy lazy9, dagger.Lazy lazy10, dagger.Lazy lazy11, dagger.Lazy lazy12, dagger.Lazy lazy13, PictorialMediator pictorialMediator, dagger.Lazy lazy14, dagger.Lazy lazy15, dagger.Lazy lazy16, BroadcastDispatcher broadcastDispatcher, OplusKeyguardClockViewModel oplusKeyguardClockViewModel, dagger.Lazy lazy17, DumpManager dumpManager, UserFileManagerImpl userFileManagerImpl, UserTracker userTracker, dagger.Lazy lazy18, dagger.Lazy lazy19, LockPatternUtils lockPatternUtils, dagger.Lazy lazy20, LockScreenNotificationExtStateManager lockScreenNotificationExtStateManager, OplusNotificationCapsuleInteractorImpl oplusNotificationCapsuleInteractorImpl, dagger.Lazy lazy21, dagger.Lazy lazy22, dagger.Lazy lazy23, dagger.Lazy lazy24, dagger.Lazy lazy25, dagger.Lazy lazy26, dagger.Lazy lazy27, dagger.Lazy lazy28, dagger.Lazy lazy29, dagger.Lazy lazy30, dagger.Lazy lazy31) {
        super(customOplusKeyguardStyleClock);
        this.context = context;
        this.mainHandler = handler;
        this.keyguardStyleClock = customOplusKeyguardStyleClock;
        this.keyguardPlugin = keyguardPlugin;
        this.clockPlugin = clockPlugin;
        this.keyguardStyleBaseUIController = lazy;
        this.keyguardStyleWidgetUIController = lazy2;
        this.keyguardViewMediator = lazy3;
        this.keyguardUpdateMonitor = lazy4;
        this.wakefulnessLifecycle = lazy5;
        this.notificationShadeWindowController = lazy6;
        this.notificationShadeWindowModel = notificationShadeWindowModel;
        this.statusBarStateControllerImpl = lazy7;
        this.scrimController = lazy8;
        this.keyguardStateController = lazy9;
        this.oplusLockScreenWallpaperController = lazy10;
        this.oplusPanelKeyguardAnimControllerImpl = lazy11;
        this.oplusWallpaperAnimControllerImpl = lazy12;
        this.configurationController = lazy13;
        this.pictorialMediator = pictorialMediator;
        this.lockIconViewController = lazy14;
        this.lockscreenShadeTransitionControllerEx = lazy15;
        this.defaultKeyguardInSettingsObserver = lazy16;
        this.broadcastDispatcher = broadcastDispatcher;
        this.keyguardClockViewModel = oplusKeyguardClockViewModel;
        this.notificationPanelViewControllerEx = lazy17;
        this.dumpManager = dumpManager;
        this.userFileManagerImpl = userFileManagerImpl;
        this.userTracker = userTracker;
        this.themeOverlayControllerExImpl = lazy18;
        this.dndAlertHelper = lazy19;
        this.lockPatternUtils = lockPatternUtils;
        this.oplusBiometricAuthControllerEx = lazy20;
        this.lockScreenNotificationExtStateManager = lockScreenNotificationExtStateManager;
        this.notificationCapsuleInteractorImpl = oplusNotificationCapsuleInteractorImpl;
        this.sysuiColorExtractorExImpl = lazy21;
        this.panoramicAODUIDeBurnInController = lazy22;
        this.oplusHdrUIController = lazy23;
        this.oplusPreventMode = lazy24;
        this.oneShotAnimControllerLazy = lazy25;
        this.oneShotAnimStateLazy = lazy26;
        this.capsuleContainer = lazy27;
        this.notificationKeyguardHelper = lazy28;
        this.shadeInteractor = lazy29;
        this.oplusBiometricAuthController = lazy30;
        this.bottomAreaControllerLazy = lazy31;
        this.clockPluginLoadStateListeners = new LinkedHashSet();
        this.defaultClockTop = context.getResources().getDimensionPixelSize(R.dimen.clock_default_top_margin);
        this.defaultClockHeight = context.getResources().getDimensionPixelSize(R.dimen.keyguard_default_clock_height_third_theme);
        this.smallClockTop = this.defaultClockTop;
        this.clockHeightImmersed = context.getResources().getDimensionPixelSize(R.dimen.clock_default_height_in_immersed);
        this.clockTopImmersed = context.getResources().getDimensionPixelSize(R.dimen.clock_default_top_margin_in_immersed);
        this.bigClockTop = this.smallClockTop;
        this.expectedClockHeight = Integer.MAX_VALUE;
        this.realExpectedClockHeight = Integer.MAX_VALUE;
        this.orientationUsedByClock = Integer.valueOf(context.getResources().getConfiguration().orientation);
        this.lastUiMode = Integer.valueOf(context.getResources().getConfiguration().uiMode);
        this.lastConfigDensityDpi = context.getResources().getConfiguration().densityDpi;
        this.lastConfigScreenHeightDp = Integer.valueOf(context.getResources().getConfiguration().screenHeightDp);
        this.lastConfigSmallestScreenWidthDp = Integer.valueOf(context.getResources().getConfiguration().smallestScreenWidthDp);
        this.lastAodStyleType = -1;
        this.loadDeepSceneryScope$delegate = LazyKt__LazyJVMKt.lazy(new KeyguardStyleClockControllerImpl$$ExternalSyntheticLambda2());
        this.lastUiState = 2;
        this.materialImageCache = new BitmapCache();
        this.lastClockTop = -1;
        this.lastFinalClockHeight = -1;
        this.lastClockBottomMargin = -1;
        this.lastClockTopImmersed = -1;
        this.lastFinalClockHeightImmersed = -1;
        this.dualClockStateListener = DualClockShowingStateObserver.Companion.getInstance();
        AnonymousClass5 anonymousClass5 = new AnonymousClass5(13);
        anonymousClass5.this$0 = this;
        VarHandle.storeStoreFence();
        this.reapplyCurrentThemeRunnable = anonymousClass5;
        AnonymousClass5 anonymousClass52 = new AnonymousClass5(12);
        anonymousClass52.this$0 = this;
        VarHandle.storeStoreFence();
        this.reapplyCurrentThemeAfterUnlockRunnable = anonymousClass52;
        KeyguardStyleClockControllerImpl$reapplyCurrentThemeConnection$1 keyguardStyleClockControllerImpl$reapplyCurrentThemeConnection$1 = new KeyguardStyleClockControllerImpl$reapplyCurrentThemeConnection$1();
        keyguardStyleClockControllerImpl$reapplyCurrentThemeConnection$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.reapplyCurrentThemeConnection = keyguardStyleClockControllerImpl$reapplyCurrentThemeConnection$1;
        this.oneShotProgressBundle = new Bundle();
        this.lastLayoutParamBaseData = new Bundle();
        KeyguardStyleClockControllerImpl$hdrSdrRatioChangedListener$1 keyguardStyleClockControllerImpl$hdrSdrRatioChangedListener$1 = new KeyguardStyleClockControllerImpl$hdrSdrRatioChangedListener$1();
        keyguardStyleClockControllerImpl$hdrSdrRatioChangedListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.hdrSdrRatioChangedListener = keyguardStyleClockControllerImpl$hdrSdrRatioChangedListener$1;
        KeyguardStyleClockControllerImpl$hdrSdrRatioMainExecutor$1 keyguardStyleClockControllerImpl$hdrSdrRatioMainExecutor$1 = new KeyguardStyleClockControllerImpl$hdrSdrRatioMainExecutor$1();
        keyguardStyleClockControllerImpl$hdrSdrRatioMainExecutor$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.hdrSdrRatioMainExecutor = keyguardStyleClockControllerImpl$hdrSdrRatioMainExecutor$1;
        KeyguardStyleClockControllerImpl$oplusKeyguardWatcherObserver$1 keyguardStyleClockControllerImpl$oplusKeyguardWatcherObserver$1 = new KeyguardStyleClockControllerImpl$oplusKeyguardWatcherObserver$1();
        keyguardStyleClockControllerImpl$oplusKeyguardWatcherObserver$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.oplusKeyguardWatcherObserver = keyguardStyleClockControllerImpl$oplusKeyguardWatcherObserver$1;
        KeyguardStyleClockControllerImpl$$ExternalSyntheticLambda3 keyguardStyleClockControllerImpl$$ExternalSyntheticLambda3 = new KeyguardStyleClockControllerImpl$$ExternalSyntheticLambda3(5);
        keyguardStyleClockControllerImpl$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        this.foldModeObserver$delegate = LazyKt__LazyJVMKt.lazy(keyguardStyleClockControllerImpl$$ExternalSyntheticLambda3);
        int i = 0;
        KeyguardStyleClockControllerImpl$wallpaperDeliveryController$1 keyguardStyleClockControllerImpl$wallpaperDeliveryController$1 = new KeyguardStyleClockControllerImpl$wallpaperDeliveryController$1(0, this, KeyguardStyleClockControllerImpl.class, "getDisplayId", "getDisplayId()I", 0);
        KeyguardStyleClockControllerImpl$$ExternalSyntheticLambda6 keyguardStyleClockControllerImpl$$ExternalSyntheticLambda6 = new KeyguardStyleClockControllerImpl$$ExternalSyntheticLambda6(i);
        keyguardStyleClockControllerImpl$$ExternalSyntheticLambda6.f$0 = this;
        VarHandle.storeStoreFence();
        KeyguardWallpaperDeliveryController keyguardWallpaperDeliveryController = new KeyguardWallpaperDeliveryController(context, handler, keyguardPlugin, lazy10, lazy24, lazy4, lazy26, keyguardStyleClockControllerImpl$wallpaperDeliveryController$1, keyguardStyleClockControllerImpl$$ExternalSyntheticLambda6, new KeyguardStyleClockControllerImpl$wallpaperDeliveryController$3(0, this, KeyguardStyleClockControllerImpl.class, "getNotificationShadeWindowView", "getNotificationShadeWindowView()Landroid/view/View;", 0), new KeyguardStyleClockControllerImpl$wallpaperDeliveryController$4(0, this, KeyguardStyleClockControllerImpl.class, "getKeyguardWindowSurfaceControl", "getKeyguardWindowSurfaceControl()Landroid/view/SurfaceControl;", 0));
        this.wallpaperDeliveryController = keyguardWallpaperDeliveryController;
        KeyguardStyleClockControllerImpl$wallpaperLayerCaptureController$1 keyguardStyleClockControllerImpl$wallpaperLayerCaptureController$1 = new KeyguardStyleClockControllerImpl$wallpaperLayerCaptureController$1(0, this, KeyguardStyleClockControllerImpl.class, "getNotificationShadeWindowView", "getNotificationShadeWindowView()Landroid/view/View;", 0);
        KeyguardStyleClockControllerImpl$wallpaperLayerCaptureController$2 keyguardStyleClockControllerImpl$wallpaperLayerCaptureController$2 = new KeyguardStyleClockControllerImpl$wallpaperLayerCaptureController$2(0, this, KeyguardStyleClockControllerImpl.class, "getKeyguardWindowSurfaceControl", "getKeyguardWindowSurfaceControl()Landroid/view/SurfaceControl;", 0);
        KeyguardStyleClockControllerImpl$$ExternalSyntheticLambda3 keyguardStyleClockControllerImpl$$ExternalSyntheticLambda32 = new KeyguardStyleClockControllerImpl$$ExternalSyntheticLambda3(6);
        keyguardStyleClockControllerImpl$$ExternalSyntheticLambda32.f$0 = this;
        VarHandle.storeStoreFence();
        KeyguardStyleClockControllerImpl$$ExternalSyntheticLambda3 keyguardStyleClockControllerImpl$$ExternalSyntheticLambda33 = new KeyguardStyleClockControllerImpl$$ExternalSyntheticLambda3(7);
        keyguardStyleClockControllerImpl$$ExternalSyntheticLambda33.f$0 = this;
        VarHandle.storeStoreFence();
        KeyguardStyleClockControllerImpl$$ExternalSyntheticLambda3 keyguardStyleClockControllerImpl$$ExternalSyntheticLambda34 = new KeyguardStyleClockControllerImpl$$ExternalSyntheticLambda3(8);
        keyguardStyleClockControllerImpl$$ExternalSyntheticLambda34.f$0 = this;
        VarHandle.storeStoreFence();
        KeyguardWallpaperLayerCaptureController keyguardWallpaperLayerCaptureController = new KeyguardWallpaperLayerCaptureController(context, keyguardStyleClockControllerImpl$wallpaperLayerCaptureController$1, keyguardStyleClockControllerImpl$wallpaperLayerCaptureController$2, keyguardStyleClockControllerImpl$$ExternalSyntheticLambda32, keyguardStyleClockControllerImpl$$ExternalSyntheticLambda33, keyguardStyleClockControllerImpl$$ExternalSyntheticLambda34);
        this.wallpaperLayerCaptureController = keyguardWallpaperLayerCaptureController;
        int i2 = 1;
        KeyguardStyleClockControllerImpl$$ExternalSyntheticLambda3 keyguardStyleClockControllerImpl$$ExternalSyntheticLambda35 = new KeyguardStyleClockControllerImpl$$ExternalSyntheticLambda3(i2);
        keyguardStyleClockControllerImpl$$ExternalSyntheticLambda35.f$0 = this;
        VarHandle.storeStoreFence();
        OneShotWallpaperLayerCapture oneShotWallpaperLayerCapture = new OneShotWallpaperLayerCapture(context, handler, lazy26, keyguardWallpaperLayerCaptureController, keyguardStyleClockControllerImpl$$ExternalSyntheticLambda35);
        KeyguardStyleClockControllerImpl$$ExternalSyntheticLambda11 keyguardStyleClockControllerImpl$$ExternalSyntheticLambda11 = new KeyguardStyleClockControllerImpl$$ExternalSyntheticLambda11(i);
        keyguardStyleClockControllerImpl$$ExternalSyntheticLambda11.f$0 = oneShotWallpaperLayerCapture;
        VarHandle.storeStoreFence();
        keyguardWallpaperDeliveryController.setStopOneShotWallpaperLayerCapture(keyguardStyleClockControllerImpl$$ExternalSyntheticLambda11);
        KeyguardStyleClockControllerImpl$$ExternalSyntheticLambda11 keyguardStyleClockControllerImpl$$ExternalSyntheticLambda112 = new KeyguardStyleClockControllerImpl$$ExternalSyntheticLambda11(i2);
        keyguardStyleClockControllerImpl$$ExternalSyntheticLambda112.f$0 = oneShotWallpaperLayerCapture;
        VarHandle.storeStoreFence();
        keyguardWallpaperDeliveryController.setStartOneShotWallpaperLayerCapture(keyguardStyleClockControllerImpl$$ExternalSyntheticLambda112);
        this.oneShotWallpaperLayerCapture = oneShotWallpaperLayerCapture;
        KeyguardStyleClockControllerImpl$scrimBlurEnabledListener$1 keyguardStyleClockControllerImpl$scrimBlurEnabledListener$1 = new KeyguardStyleClockControllerImpl$scrimBlurEnabledListener$1();
        keyguardStyleClockControllerImpl$scrimBlurEnabledListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.scrimBlurEnabledListener = keyguardStyleClockControllerImpl$scrimBlurEnabledListener$1;
        KeyguardStyleClockControllerImpl$$ExternalSyntheticLambda6 keyguardStyleClockControllerImpl$$ExternalSyntheticLambda62 = new KeyguardStyleClockControllerImpl$$ExternalSyntheticLambda6(i2);
        keyguardStyleClockControllerImpl$$ExternalSyntheticLambda62.f$0 = this;
        VarHandle.storeStoreFence();
        this.clockSizeChangeWrapper = new KeyguardClockSizeChangeWrapper(context, this, lazy3, lazy19, lazy16, keyguardStyleClockControllerImpl$$ExternalSyntheticLambda62, lazy26);
        KeyguardStyleClockControllerImpl$$ExternalSyntheticLambda3 keyguardStyleClockControllerImpl$$ExternalSyntheticLambda36 = new KeyguardStyleClockControllerImpl$$ExternalSyntheticLambda3(i);
        keyguardStyleClockControllerImpl$$ExternalSyntheticLambda36.f$0 = this;
        VarHandle.storeStoreFence();
        this.oplusLockscreenWallpaperScaleListener$delegate = LazyKt__LazyJVMKt.lazy(keyguardStyleClockControllerImpl$$ExternalSyntheticLambda36);
        KeyguardStyleClockControllerImpl$$ExternalSyntheticLambda3 keyguardStyleClockControllerImpl$$ExternalSyntheticLambda37 = new KeyguardStyleClockControllerImpl$$ExternalSyntheticLambda3(4);
        keyguardStyleClockControllerImpl$$ExternalSyntheticLambda37.f$0 = this;
        VarHandle.storeStoreFence();
        this.associatedSignalHub$delegate = LazyKt__LazyJVMKt.lazy(keyguardStyleClockControllerImpl$$ExternalSyntheticLambda37);
        KeyguardStyleClockControllerImpl$keyguardUpdateMonitorCB$1 keyguardStyleClockControllerImpl$keyguardUpdateMonitorCB$1 = new KeyguardStyleClockControllerImpl$keyguardUpdateMonitorCB$1();
        keyguardStyleClockControllerImpl$keyguardUpdateMonitorCB$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.keyguardUpdateMonitorCB = keyguardStyleClockControllerImpl$keyguardUpdateMonitorCB$1;
        KeyguardStyleClockControllerImpl$fpVisibilityListener$1 keyguardStyleClockControllerImpl$fpVisibilityListener$1 = new KeyguardStyleClockControllerImpl$fpVisibilityListener$1();
        keyguardStyleClockControllerImpl$fpVisibilityListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.fpVisibilityListener = keyguardStyleClockControllerImpl$fpVisibilityListener$1;
        this.uiStateRunnableList = new ArrayList();
        KeyguardStyleClockControllerImpl$setAodUiDeBurninRunnable$1 keyguardStyleClockControllerImpl$setAodUiDeBurninRunnable$1 = new KeyguardStyleClockControllerImpl$setAodUiDeBurninRunnable$1();
        keyguardStyleClockControllerImpl$setAodUiDeBurninRunnable$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.setAodUiDeBurninRunnable = keyguardStyleClockControllerImpl$setAodUiDeBurninRunnable$1;
        this.keyguardStyleServiceCallback = new KeyguardStyleServiceCallbackImpl() { // from class: com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockControllerImpl$keyguardStyleServiceCallback$1
            @Override // com.oplus.systemui.keyguard.clockstyle.KeyguardStyleServiceCallbackImpl
            public void onSameUiStateChanged(SmoothTransitionController.SmoothTransitionUiState smoothTransitionUiState, boolean z) {
                KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl = this.this$0;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    int realUiState = keyguardStyleClockControllerImpl.getRealUiState();
                    int i3 = keyguardStyleClockControllerImpl.lastUiState;
                    boolean z2 = keyguardStyleClockControllerImpl.shouldDeliverSameUnlockUiState;
                    StringBuilder sb = new StringBuilder("onSameUiStateChanged: newUiState=");
                    sb.append(smoothTransitionUiState);
                    sb.append(", anim=");
                    sb.append(z);
                    sb.append(", realUiState=");
                    RectList$$ExternalSyntheticOutline0.m(realUiState, i3, ", lastUiState=", ", shouldDeliverSameUnlockUiState=", sb);
                    SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("KeyguardStyleClockController-->", "SystemUi--Keyguard", sb, z2);
                }
                if (smoothTransitionUiState == SmoothTransitionController.SmoothTransitionUiState.UNLOCK) {
                    if (this.this$0.getRealUiState() == 3 || this.this$0.getRealUiState() == 5) {
                        KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl2 = this.this$0;
                        if (keyguardStyleClockControllerImpl2.shouldDeliverSameUnlockUiState) {
                            keyguardStyleClockControllerImpl2.shouldDeliverSameUnlockUiState = false;
                            onUiStateChanged(smoothTransitionUiState, z);
                        }
                    }
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:68:0x015e A[Catch: all -> 0x009b, TryCatch #0 {all -> 0x009b, blocks: (B:21:0x0067, B:23:0x007d, B:24:0x0087, B:26:0x008d, B:29:0x009e, B:31:0x00a9, B:33:0x00b3, B:35:0x00b9, B:36:0x0102, B:39:0x0106, B:41:0x010c, B:46:0x011b, B:48:0x0121, B:50:0x0127, B:52:0x012d, B:54:0x0133, B:56:0x0145, B:58:0x014c, B:61:0x0151, B:68:0x015e, B:70:0x0166, B:72:0x016c, B:74:0x017d, B:76:0x0187, B:77:0x01b2, B:79:0x01ba, B:65:0x0158, B:82:0x01bf, B:84:0x01d5, B:86:0x01d9, B:107:0x023e, B:109:0x024b, B:113:0x025b, B:114:0x0264, B:116:0x0268, B:117:0x026c, B:89:0x01e6, B:91:0x01f1, B:93:0x01f7, B:94:0x01fe, B:96:0x020b, B:98:0x020f, B:101:0x021c, B:103:0x0227, B:105:0x022d, B:106:0x0234, B:42:0x0110, B:44:0x0116), top: B:123:0x0067 }] */
            @Override // com.oplus.systemui.keyguard.clockstyle.KeyguardStyleServiceCallbackImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void onUiStateChanged(com.oplus.systemui.aod.display.SmoothTransitionController.SmoothTransitionUiState r14, boolean r15) {
                /*
                    Method dump skipped, instructions count: 631
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockControllerImpl$keyguardStyleServiceCallback$1.onUiStateChanged(com.oplus.systemui.aod.display.SmoothTransitionController$SmoothTransitionUiState, boolean):void");
            }

            @Override // com.oplus.systemui.keyguard.clockstyle.KeyguardStyleServiceCallbackImpl
            public void requestUiDeBurnin(int i3, int i4, int i5) {
                if (LogUtil.getNormalDebug()) {
                    StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("requestUiDeBurnin: translationX=", i3, i4, ", translationY=", ", duration=");
                    sbM.append(i5);
                    ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusAodController().logAodEvent(sbM.toString());
                }
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    MobileInputLogger$$ExternalSyntheticOutline0.m(i5, "KeyguardStyleClockController-->", "SystemUi--Keyguard", FloatList$$ExternalSyntheticOutline0.m("requestUiDeBurnin: translationX=", i3, i4, ", translationY=", ", duration="));
                }
                this.this$0.setAodUiDeBurninRunnable.setTranslationX(i3);
                this.this$0.setAodUiDeBurninRunnable.setTranslationY(i4);
                this.this$0.setAodUiDeBurninRunnable.setDuration(i5);
                this.this$0.mainHandler.removeCallbacks(this.this$0.setAodUiDeBurninRunnable);
                this.this$0.mainHandler.post(this.this$0.setAodUiDeBurninRunnable);
                OneShotAnimController oneShotAnimControllerOrNull = this.this$0.getOneShotAnimControllerOrNull();
                if (oneShotAnimControllerOrNull != null) {
                    StringBuilder sbM2 = FloatList$$ExternalSyntheticOutline0.m("notifyAodUiDeBurnin(translationX = ", i3, i4, ", translationY = ", ", duration = ");
                    sbM2.append(i5);
                    sbM2.append(")");
                    KgdLogUtil.i("OneShotAnimController", sbM2.toString());
                    oneShotAnimControllerOrNull.workshopAodTranslateX = i3;
                    oneShotAnimControllerOrNull.workshopAodTranslateY = i4;
                    oneShotAnimControllerOrNull.workshopAodDuration = i5;
                }
            }
        };
        this.keyguardStyleCallback = new KeyguardStyleClockControllerImpl$keyguardStyleCallback$1();
        KeyguardStyleClockControllerImpl$keyguardStyleClockCallback$1 keyguardStyleClockControllerImpl$keyguardStyleClockCallback$1 = new KeyguardStyleClockControllerImpl$keyguardStyleClockCallback$1();
        keyguardStyleClockControllerImpl$keyguardStyleClockCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.keyguardStyleClockCallback = keyguardStyleClockControllerImpl$keyguardStyleClockCallback$1;
        KeyguardStyleClockControllerImpl$screenObserver$1 keyguardStyleClockControllerImpl$screenObserver$1 = new KeyguardStyleClockControllerImpl$screenObserver$1();
        keyguardStyleClockControllerImpl$screenObserver$1.this$0 = this;
        KeyguardStyleClockControllerImpl$screenObserver$1$hidePluginTask$1 keyguardStyleClockControllerImpl$screenObserver$1$hidePluginTask$1 = new KeyguardStyleClockControllerImpl$screenObserver$1$hidePluginTask$1(i2);
        keyguardStyleClockControllerImpl$screenObserver$1$hidePluginTask$1.this$0 = keyguardStyleClockControllerImpl$screenObserver$1;
        VarHandle.storeStoreFence();
        keyguardStyleClockControllerImpl$screenObserver$1.showPluginTask = keyguardStyleClockControllerImpl$screenObserver$1$hidePluginTask$1;
        KeyguardStyleClockControllerImpl$screenObserver$1$hidePluginTask$1 keyguardStyleClockControllerImpl$screenObserver$1$hidePluginTask$12 = new KeyguardStyleClockControllerImpl$screenObserver$1$hidePluginTask$1(i);
        keyguardStyleClockControllerImpl$screenObserver$1$hidePluginTask$12.this$0 = keyguardStyleClockControllerImpl$screenObserver$1;
        VarHandle.storeStoreFence();
        keyguardStyleClockControllerImpl$screenObserver$1.hidePluginTask = keyguardStyleClockControllerImpl$screenObserver$1$hidePluginTask$12;
        keyguardStyleClockControllerImpl$screenObserver$1.isScreenOn = true;
        KeyguardStyleClockControllerImpl$$ExternalSyntheticLambda3 keyguardStyleClockControllerImpl$$ExternalSyntheticLambda38 = new KeyguardStyleClockControllerImpl$$ExternalSyntheticLambda3(9);
        keyguardStyleClockControllerImpl$$ExternalSyntheticLambda38.f$0 = keyguardStyleClockControllerImpl$screenObserver$1;
        VarHandle.storeStoreFence();
        keyguardWallpaperDeliveryController.setOnBlurCompleteListener(keyguardStyleClockControllerImpl$$ExternalSyntheticLambda38);
        VarHandle.storeStoreFence();
        this.screenObserver = keyguardStyleClockControllerImpl$screenObserver$1;
        this.oplusGcSupressionExt = (IOplusGcSupressionExt) ExtLoader.create(IOplusGcSupressionExt.class);
        this.darkWallpaperObserver = new ContentObserver(handler) { // from class: com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockControllerImpl$darkWallpaperObserver$1
            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                super.onChange(z);
                boolean zIsNightMode = OplusDarkModeUtil.isNightMode(this.this$0.context);
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    OplusLockIconView$$ExternalSyntheticOutline0.m("darkWallpaperObserver onChange: isNightMode=", "KeyguardStyleClockController-->", "SystemUi--Keyguard", zIsNightMode);
                }
                if (zIsNightMode) {
                    this.this$0.setDeepSceneryBrightness();
                }
            }
        };
        KeyguardStyleClockControllerImpl$hdrEffectChangedCallback$1 keyguardStyleClockControllerImpl$hdrEffectChangedCallback$1 = new KeyguardStyleClockControllerImpl$hdrEffectChangedCallback$1();
        keyguardStyleClockControllerImpl$hdrEffectChangedCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.hdrEffectChangedCallback = keyguardStyleClockControllerImpl$hdrEffectChangedCallback$1;
        KeyguardStyleClockControllerImpl$aodStyleTypeChangedListener$1 keyguardStyleClockControllerImpl$aodStyleTypeChangedListener$1 = new KeyguardStyleClockControllerImpl$aodStyleTypeChangedListener$1();
        keyguardStyleClockControllerImpl$aodStyleTypeChangedListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.aodStyleTypeChangedListener = keyguardStyleClockControllerImpl$aodStyleTypeChangedListener$1;
        KeyguardStyleClockControllerImpl$aodEnableEnergySavingChangedListener$1 keyguardStyleClockControllerImpl$aodEnableEnergySavingChangedListener$1 = new KeyguardStyleClockControllerImpl$aodEnableEnergySavingChangedListener$1();
        keyguardStyleClockControllerImpl$aodEnableEnergySavingChangedListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.aodEnableEnergySavingChangedListener = keyguardStyleClockControllerImpl$aodEnableEnergySavingChangedListener$1;
        KeyguardStyleClockControllerImpl$wallpaperChangeObserver$1 keyguardStyleClockControllerImpl$wallpaperChangeObserver$1 = new KeyguardStyleClockControllerImpl$wallpaperChangeObserver$1();
        keyguardStyleClockControllerImpl$wallpaperChangeObserver$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.wallpaperChangeObserver = keyguardStyleClockControllerImpl$wallpaperChangeObserver$1;
        KeyguardStyleClockControllerImpl$aodUpdateReceiver$1 keyguardStyleClockControllerImpl$aodUpdateReceiver$1 = new KeyguardStyleClockControllerImpl$aodUpdateReceiver$1();
        keyguardStyleClockControllerImpl$aodUpdateReceiver$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.aodUpdateReceiver = keyguardStyleClockControllerImpl$aodUpdateReceiver$1;
        this.isFullyAwake = true;
        KeyguardStyleClockControllerImpl$wakeUpObserver$1 keyguardStyleClockControllerImpl$wakeUpObserver$1 = new KeyguardStyleClockControllerImpl$wakeUpObserver$1();
        keyguardStyleClockControllerImpl$wakeUpObserver$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.wakeUpObserver = keyguardStyleClockControllerImpl$wakeUpObserver$1;
        KeyguardStyleClockControllerImpl$aodShowListener$1 keyguardStyleClockControllerImpl$aodShowListener$1 = new KeyguardStyleClockControllerImpl$aodShowListener$1();
        keyguardStyleClockControllerImpl$aodShowListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.aodShowListener = keyguardStyleClockControllerImpl$aodShowListener$1;
        KeyguardStyleClockControllerImpl$defaultKeyguardInSettingsListener$1 keyguardStyleClockControllerImpl$defaultKeyguardInSettingsListener$1 = new KeyguardStyleClockControllerImpl$defaultKeyguardInSettingsListener$1();
        keyguardStyleClockControllerImpl$defaultKeyguardInSettingsListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.defaultKeyguardInSettingsListener = keyguardStyleClockControllerImpl$defaultKeyguardInSettingsListener$1;
        this.userSwitchReceiver = new KeyguardStyleClockControllerImpl$userSwitchReceiver$1();
        this.deliverClockSizeToLauncher = true;
        dumpManager.registerDumpable(this);
        this.lastUserId = OsBinderCacheUtils.getCurrentUserId();
        KeyguardFingerprintUtils.initFpIconInfoSettings(context);
        this.lastAppliedClockPluginScale = 1.0f;
        KeyguardStyleClockControllerImpl$faceBouncerFadeCallback$1 keyguardStyleClockControllerImpl$faceBouncerFadeCallback$1 = new KeyguardStyleClockControllerImpl$faceBouncerFadeCallback$1();
        keyguardStyleClockControllerImpl$faceBouncerFadeCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.faceBouncerFadeCallback = keyguardStyleClockControllerImpl$faceBouncerFadeCallback$1;
    }

    public static final void access$addDeepSceneryImageView(KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl) {
        keyguardStyleClockControllerImpl.getClass();
        KgdLogUtil.i(TAG, "addDeepSceneryImageView");
        View view = keyguardStyleClockControllerImpl.clockPlugin.getView(4);
        FrameLayout frameLayout = view instanceof FrameLayout ? (FrameLayout) view : null;
        if (frameLayout == null) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "KeyguardStyleClockController-->addDeepSceneryImageView: deepSceneryContainer is null");
                return;
            }
            return;
        }
        ImageView imageView = new ImageView(keyguardStyleClockControllerImpl.keyguardStyleClock.getContext());
        keyguardStyleClockControllerImpl.deepSceneryView = imageView;
        frameLayout.addView(imageView);
        keyguardStyleClockControllerImpl.clockPlugin.setWallpaperDepthSceneryHidden(false);
        ImageView imageView2 = keyguardStyleClockControllerImpl.deepSceneryView;
        if (imageView2 != null) {
            imageView2.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            imageView2.setImageBitmap(keyguardStyleClockControllerImpl.deepSceneryBitmap);
            imageView2.setScaleType(keyguardStyleClockControllerImpl.curDeepSceneryMatrix == null ? ImageView.ScaleType.CENTER_CROP : ImageView.ScaleType.MATRIX);
            imageView2.setImageMatrix(keyguardStyleClockControllerImpl.curDeepSceneryMatrix);
            if (keyguardStyleClockControllerImpl.suppressDepthSceneryShowing && Intrinsics.areEqual(keyguardStyleClockControllerImpl.getPkgForCurrentClock(), "com.oplus.keyguard.clock.digital")) {
                imageView2.setAlpha(0.0f);
            }
        }
    }

    public static final void access$extractBigClockLayoutParams(KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl, Bundle bundle) throws Resources.NotFoundException {
        Set<String> setKeySet;
        boolean z;
        Bundle bundle2 = bundle.getBundle("bigClockPositionParams");
        if (bundle2 != null) {
            bundle2.putInt("expectedClockHeight", keyguardStyleClockControllerImpl.realExpectedClockHeight);
            keyguardStyleClockControllerImpl.keyguardBigClockPositionParams = bundle2;
        } else {
            bundle2 = new Bundle();
        }
        int i = bundle2.getInt("bigClockTop", 0);
        if (i < 0) {
            i = 0;
        }
        keyguardStyleClockControllerImpl.bigClockTop = i;
        int i2 = bundle2.getInt("bigClockMinHeight", 0);
        if (i2 < 0) {
            i2 = 0;
        }
        int i3 = bundle2.getInt("bigClockCurHeight", 0);
        if (i3 < 0) {
            i3 = 0;
        }
        boolean z2 = (i2 == keyguardStyleClockControllerImpl.getBigClockMinHeight() && i3 == keyguardStyleClockControllerImpl.getBigClockCurHeight()) ? false : true;
        if (i3 == 0) {
            int i4 = Integer.MAX_VALUE - keyguardStyleClockControllerImpl.bigClockTop;
            keyguardStyleClockControllerImpl.bigClockCurHeight = i4;
            keyguardStyleClockControllerImpl.bigClockMinHeight = i4;
        } else {
            keyguardStyleClockControllerImpl.bigClockCurHeight = i3;
            keyguardStyleClockControllerImpl.bigClockMinHeight = i2;
        }
        if (keyguardStyleClockControllerImpl.getSuppressClockExpectedState() == 0) {
            z = false;
        } else {
            Bundle bundle3 = bundle2.getBundle("layoutParamBaseData");
            if (bundle3 == null) {
                z = keyguardStyleClockControllerImpl.getSuppressClockExpectedState() != 0;
                keyguardStyleClockControllerImpl.suppressClockExpectedState = 0;
            } else {
                Bundle bundle4 = keyguardStyleClockControllerImpl.lastLayoutParamBaseData;
                boolean z3 = (bundle4 == null || BundlesKt.contentEquals(bundle4, bundle3)) ? false : true;
                Bundle bundle5 = keyguardStyleClockControllerImpl.lastLayoutParamBaseData;
                if (bundle5 == bundle3) {
                    setKeySet = CollectionsKt___CollectionsKt.toMutableSet(SetsKt__SetsKt.emptySet());
                } else if (bundle5 != null) {
                    HashSet hashSet = new HashSet(bundle5.keySet());
                    hashSet.addAll(bundle3.keySet());
                    HashSet hashSet2 = new HashSet();
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        String str = (String) it.next();
                        if (!bundle3.containsKey(str) || !bundle5.containsKey(str) || !Intrinsics.areEqual(bundle5.get(str), bundle3.get(str))) {
                            hashSet2.add(str);
                        }
                    }
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                        Log.d("SystemUi--Keyguard", "KeyguardStyleClockController-->".concat("getDifferingKeys: suppressClockExpectedState=" + keyguardStyleClockControllerImpl.getSuppressClockExpectedState() + ",differingKeys=" + hashSet2));
                    }
                    setKeySet = hashSet2;
                } else if ((bundle5 == null || (setKeySet = bundle5.keySet()) == null) && (setKeySet = bundle3.keySet()) == null) {
                    setKeySet = CollectionsKt___CollectionsKt.toMutableSet(SetsKt__SetsKt.emptySet());
                }
                boolean z4 = (keyguardStyleClockControllerImpl.getSuppressClockExpectedState() & 2) != 0 && (bundle3.getInt("screenHeight") == keyguardStyleClockControllerImpl.context.getResources().getDisplayMetrics().heightPixels);
                setKeySet.remove("screenHeight");
                z = ((keyguardStyleClockControllerImpl.getSuppressClockExpectedState() & 1) == 0 || setKeySet.isEmpty()) ? false : true;
                if (z4) {
                    keyguardStyleClockControllerImpl.suppressClockExpectedState = keyguardStyleClockControllerImpl.getSuppressClockExpectedState() & (-3);
                }
                if (z) {
                    keyguardStyleClockControllerImpl.suppressClockExpectedState = keyguardStyleClockControllerImpl.getSuppressClockExpectedState() & (-2);
                }
                keyguardStyleClockControllerImpl.lastLayoutParamBaseData = bundle3;
                z = z3;
            }
        }
        if (z2 || z) {
            sendExpectedClockHeight$default(keyguardStyleClockControllerImpl, false, 3, 5);
            ((NotificationPanelViewControllerEx) keyguardStyleClockControllerImpl.notificationPanelViewControllerEx.get()).onClockBottomChanged();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void access$handleKeyguardStyleClockSizeState(com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockControllerImpl r5, com.oplus.systemui.keyguard.ui.viewmodel.OplusKeyguardClockViewModel.ClockSizeState r6) {
        /*
            com.oplus.systemui.keyguard.clockstyle.KeyguardClockSizeChangeWrapper r0 = r5.clockSizeChangeWrapper
            boolean r1 = r0.useLauncherClockSize
            int r0 = r0.pluginClockSize(r1)
            com.oplus.systemui.keyguard.clockstyle.KeyguardClockSizeChangeWrapper r1 = r5.clockSizeChangeWrapper
            r2 = 1
            r1.setClockSize(r6, r2)
            dagger.Lazy r1 = r5.oplusBiometricAuthControllerEx
            java.lang.Object r1 = r1.get()
            com.oplus.systemui.biometrics.OplusBiometricAuthController r1 = (com.oplus.systemui.biometrics.OplusBiometricAuthController) r1
            com.android.systemui.keyguard.shared.model.ClockSize r3 = r6.getClockSize()
            com.android.systemui.keyguard.shared.model.ClockSize r4 = com.android.systemui.keyguard.shared.model.ClockSize.IMMERSED
            if (r3 != r4) goto L1f
            goto L20
        L1f:
            r2 = 0
        L20:
            r1.setImmersed(r2)
            dagger.Lazy r1 = r5.panoramicAODUIDeBurnInController
            java.lang.Object r1 = r1.get()
            com.oplus.systemui.aod.controller.PanoramicAODUIDeBurnInControllerImpl r1 = (com.oplus.systemui.aod.controller.PanoramicAODUIDeBurnInControllerImpl) r1
            com.android.systemui.keyguard.shared.model.ClockSize r2 = r6.getClockSize()
            r1.setClockSize(r2)
            com.oplus.systemui.keyguard.clockstyle.KeyguardClockSizeChangeWrapper r1 = r5.clockSizeChangeWrapper
            boolean r2 = r1.useLauncherClockSize
            int r1 = r1.pluginClockSize(r2)
            r2 = 2
            if (r1 != r0) goto L47
            com.oplus.systemui.keyguard.clockstyle.KeyguardClockSizeChangeWrapper r0 = r5.clockSizeChangeWrapper
            boolean r1 = r0.useLauncherClockSize
            int r0 = r0.pluginClockSize(r1)
            if (r0 != r2) goto L52
        L47:
            dagger.Lazy r0 = r5.keyguardUpdateMonitor
            java.lang.Object r0 = r0.get()
            com.android.keyguard.KeyguardUpdateMonitor r0 = (com.android.keyguard.KeyguardUpdateMonitor) r0
            r0.updateFingerprintListeningState(r2)
        L52:
            com.oplus.systemui.keyguard.clockstyle.KeyguardWallpaperDeliveryController r5 = r5.wallpaperDeliveryController
            com.android.systemui.keyguard.shared.model.ClockSize r6 = r6.getClockSize()
            r5.updateClockSize(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockControllerImpl.access$handleKeyguardStyleClockSizeState(com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockControllerImpl, com.oplus.systemui.keyguard.ui.viewmodel.OplusKeyguardClockViewModel$ClockSizeState):void");
    }

    public static final void access$handleReapplyCurrentThemeClockResult(KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl, boolean z, String str) {
        keyguardStyleClockControllerImpl.reapplyCurrentThemeRetryCount = 0;
        keyguardStyleClockControllerImpl.pendingClockStyleDataVersion = null;
        keyguardStyleClockControllerImpl.unbindReapplyCurrentThemeService();
        if (!z) {
            keyguardStyleClockControllerImpl.scheduleReapplyCurrentThemeRetry("reapplyCurrentThemeClock failed");
        } else if (str != null) {
            GraffitiThemeReapplyHelper.INSTANCE.saveLocalClockStyleDataVersion(keyguardStyleClockControllerImpl.userFileManagerImpl, str, KeyguardUpdateMonitor.getCurrentUser());
        }
    }

    public static final boolean access$hasDelayUpdateUiStateRunnableTask(KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl) {
        Iterator<T> it = keyguardStyleClockControllerImpl.uiStateRunnableList.iterator();
        while (it.hasNext()) {
            if (((UiStateRunnableEntry) it.next()).isDelay) {
                return true;
            }
        }
        return false;
    }

    public static final boolean access$hasSameUiStateRunnableTask(KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl, int i) {
        Iterator<T> it = keyguardStyleClockControllerImpl.uiStateRunnableList.iterator();
        while (it.hasNext()) {
            if (((UiStateRunnableEntry) it.next()).getTargetUiState() == i) {
                return true;
            }
        }
        return false;
    }

    public static final void access$initForOneShot(KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "KeyguardStyleClockController-->initForOneShot");
        }
        int[] iArr = new int[2];
        keyguardStyleClockControllerImpl.keyguardStyleClock.getLocationOnScreen(iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        int[] iArr2 = {i, i2, keyguardStyleClockControllerImpl.keyguardStyleClock.getWidth() + i, keyguardStyleClockControllerImpl.keyguardStyleClock.getHeight() + i2};
        Bundle bundle = new Bundle();
        bundle.putInt(LauncherMessenger.KEY_UI_STATE, 3);
        bundle.putIntArray(LauncherMessenger.KEY_UI_STATE_CLOCK_POSITION, iArr2);
        keyguardStyleClockControllerImpl.onCall("setUiStateClockPosition", bundle);
        Bundle bundle2 = new Bundle();
        bundle2.putInt(LauncherMessenger.KEY_UI_STATE, 5);
        bundle2.putIntArray(LauncherMessenger.KEY_UI_STATE_CLOCK_POSITION, iArr2);
        keyguardStyleClockControllerImpl.onCall("setUiStateClockPosition", bundle2);
    }

    public static final boolean access$needRefreshHdrOffscreenLayer(KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl) {
        return Intrinsics.areEqual(keyguardStyleClockControllerImpl.keyguardPlugin.getStyleDescriptor().getDisplayedPackageName(), SmoothTransitionController.KEYGUARD_MAGAZINE_CLOCK);
    }

    public static final void access$notifyClockPluginUnloaded(KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl) {
        ((OplusWallpaperAnimControllerImpl) keyguardStyleClockControllerImpl.oplusWallpaperAnimControllerImpl.get()).removeLockScreenWallpaperScaleListener(keyguardStyleClockControllerImpl.getOplusLockscreenWallpaperScaleListener());
        Iterator it = CollectionsKt___CollectionsKt.toSet(keyguardStyleClockControllerImpl.clockPluginLoadStateListeners).iterator();
        while (it.hasNext()) {
            OplusHdrUIController$clockPluginLoadStateListener$1 oplusHdrUIController$clockPluginLoadStateListener$1 = (OplusHdrUIController$clockPluginLoadStateListener$1) ((ClockPluginLoadStateListener) it.next());
            oplusHdrUIController$clockPluginLoadStateListener$1.this$0.isClockPluginSupportHdr = false;
            oplusHdrUIController$clockPluginLoadStateListener$1.this$0.clockLoaded = false;
        }
    }

    public static final void access$onFoldModeChange(KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl) throws Resources.NotFoundException {
        keyguardStyleClockControllerImpl.removeDeepSceneryImageView();
        String clockStyleConfig = keyguardStyleClockControllerImpl.getClockStyleConfig();
        keyguardStyleClockControllerImpl.recordPersonalityData(keyguardStyleClockControllerImpl.getPersonalityDataWithDisplay());
        keyguardStyleClockControllerImpl.refreshClockExpectedHeight(keyguardStyleClockControllerImpl.currentConfig, clockStyleConfig, keyguardStyleClockControllerImpl.getClockStyleConfig());
        keyguardStyleClockControllerImpl.loadPluginOnMainThread();
        OneShotAnimController oneShotAnimControllerOrNull = keyguardStyleClockControllerImpl.getOneShotAnimControllerOrNull();
        if (oneShotAnimControllerOrNull != null) {
            oneShotAnimControllerOrNull.handleFoldModeChanged();
        }
    }

    public static final void access$registerHdrSdrRatioListenerIfNeeded(KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl) {
        boolean z = keyguardStyleClockControllerImpl.hdrSdrRatioListenerRegistered;
        Context context = keyguardStyleClockControllerImpl.context;
        if (z) {
            Display display = context.getDisplay();
            if (display != null && display.isHdrSdrRatioAvailable()) {
                keyguardStyleClockControllerImpl.handleHdrSdrRatioChanged(display.getHdrSdrRatio(), "alreadyRegistered");
                return;
            }
            return;
        }
        Display display2 = context.getDisplay();
        if (display2 == null) {
            return;
        }
        if (!display2.isHdrSdrRatioAvailable()) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "KeyguardStyleClockController-->registerHdrSdrRatioListenerIfNeeded: ratio not available");
                return;
            }
            return;
        }
        try {
            display2.registerHdrSdrRatioChangedListener(keyguardStyleClockControllerImpl.hdrSdrRatioMainExecutor, keyguardStyleClockControllerImpl.hdrSdrRatioChangedListener);
            keyguardStyleClockControllerImpl.hdrSdrRatioListenerRegistered = true;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "KeyguardStyleClockController-->registerHdrSdrRatioListenerIfNeeded: registered");
            }
            Display display3 = keyguardStyleClockControllerImpl.context.getDisplay();
            if (display3 != null && display3.isHdrSdrRatioAvailable()) {
                keyguardStyleClockControllerImpl.handleHdrSdrRatioChanged(display3.getHdrSdrRatio(), "register");
            }
        } catch (IllegalStateException e) {
            KgdLogUtil.w(TAG, "registerHdrSdrRatioListenerIfNeeded: " + e.getMessage());
        }
    }

    public static final void access$reloadPlugin(KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl) {
        keyguardStyleClockControllerImpl.lastNotifiedPluginClockSize = null;
        KeyguardStyleClockConfigRecord keyguardStyleClockConfigRecord = KeyguardStyleClockConfigRecord.INSTANCE;
        KeyguardStyleClockControllerImpl$$ExternalSyntheticLambda3 keyguardStyleClockControllerImpl$$ExternalSyntheticLambda3 = new KeyguardStyleClockControllerImpl$$ExternalSyntheticLambda3(3);
        keyguardStyleClockControllerImpl$$ExternalSyntheticLambda3.f$0 = keyguardStyleClockControllerImpl;
        VarHandle.storeStoreFence();
        keyguardStyleClockConfigRecord.tryApplyRecord(keyguardStyleClockControllerImpl$$ExternalSyntheticLambda3);
    }

    public static final void access$reloadPluginOnMainThread(KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl) {
        Handler handler = keyguardStyleClockControllerImpl.mainHandler;
        AnonymousClass5 anonymousClass5 = new AnonymousClass5(15);
        anonymousClass5.this$0 = keyguardStyleClockControllerImpl;
        VarHandle.storeStoreFence();
        handler.post(anonymousClass5);
    }

    public static final void access$removeAndPostUpdateUiStateDelayTask(KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl) {
        for (UiStateRunnableEntry uiStateRunnableEntry : keyguardStyleClockControllerImpl.uiStateRunnableList) {
            if (uiStateRunnableEntry.isDelay) {
                keyguardStyleClockControllerImpl.mainHandler.removeCallbacks(uiStateRunnableEntry);
                uiStateRunnableEntry.setDelay(false);
                keyguardStyleClockControllerImpl.runOnMainThread(uiStateRunnableEntry);
            }
        }
    }

    public static final void access$removeUpdateUiStateTaskAfterCurrent(KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl, int i) {
        List<UiStateRunnableEntry> list = keyguardStyleClockControllerImpl.uiStateRunnableList;
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        boolean z = false;
        for (Object obj : list) {
            if (z) {
                arrayList.add(obj);
            } else if (((UiStateRunnableEntry) obj).getTargetUiState() == i) {
                arrayList.add(obj);
                z = true;
            }
        }
        int size = arrayList.size();
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            UiStateRunnableEntry uiStateRunnableEntry = (UiStateRunnableEntry) obj2;
            keyguardStyleClockControllerImpl.mainHandler.removeCallbacks(uiStateRunnableEntry);
            keyguardStyleClockControllerImpl.uiStateRunnableList.remove(uiStateRunnableEntry);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void access$runUpdateClockUiStateOnMainThread(KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl, UiStateRunnableEntry uiStateRunnableEntry) {
        if (keyguardStyleClockControllerImpl.mainHandler.hasCallbacks(keyguardStyleClockControllerImpl.setAodUiDeBurninRunnable)) {
            keyguardStyleClockControllerImpl.mainHandler.removeCallbacks(keyguardStyleClockControllerImpl.setAodUiDeBurninRunnable);
            KeyguardStyleClockControllerImpl$scheduleSuppressedClockAlphaReplay$1 keyguardStyleClockControllerImpl$scheduleSuppressedClockAlphaReplay$1 = new KeyguardStyleClockControllerImpl$scheduleSuppressedClockAlphaReplay$1(1);
            keyguardStyleClockControllerImpl$scheduleSuppressedClockAlphaReplay$1.this$0 = keyguardStyleClockControllerImpl;
            keyguardStyleClockControllerImpl$scheduleSuppressedClockAlphaReplay$1.$reason = uiStateRunnableEntry;
            VarHandle.storeStoreFence();
            uiStateRunnableEntry = keyguardStyleClockControllerImpl$scheduleSuppressedClockAlphaReplay$1;
        }
        if (Intrinsics.areEqual(Looper.myLooper(), keyguardStyleClockControllerImpl.mainHandler.getLooper())) {
            uiStateRunnableEntry.run();
        } else {
            keyguardStyleClockControllerImpl.mainHandler.post(uiStateRunnableEntry);
        }
    }

    public static final void access$scheduleReapplyCurrentThemeAfterUnlock(KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl) {
        keyguardStyleClockControllerImpl.mainHandler.removeCallbacks(keyguardStyleClockControllerImpl.reapplyCurrentThemeAfterUnlockRunnable);
        boolean zIsNeedDelayUnlock$1 = keyguardStyleClockControllerImpl.pictorialMediator.isNeedDelayUnlock$1();
        Handler handler = keyguardStyleClockControllerImpl.mainHandler;
        Runnable runnable = keyguardStyleClockControllerImpl.reapplyCurrentThemeAfterUnlockRunnable;
        if (zIsNeedDelayUnlock$1) {
            handler.postDelayed(runnable, 2000L);
        } else {
            handler.post(runnable);
        }
    }

    public static final void access$scheduleSuppressedClockAlphaReplay(KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl, String str) {
        Handler handler = keyguardStyleClockControllerImpl.mainHandler;
        KeyguardStyleClockControllerImpl$scheduleSuppressedClockAlphaReplay$1 keyguardStyleClockControllerImpl$scheduleSuppressedClockAlphaReplay$1 = new KeyguardStyleClockControllerImpl$scheduleSuppressedClockAlphaReplay$1(0);
        keyguardStyleClockControllerImpl$scheduleSuppressedClockAlphaReplay$1.this$0 = keyguardStyleClockControllerImpl;
        keyguardStyleClockControllerImpl$scheduleSuppressedClockAlphaReplay$1.$reason = str;
        VarHandle.storeStoreFence();
        handler.post(keyguardStyleClockControllerImpl$scheduleSuppressedClockAlphaReplay$1);
    }

    public static final void access$setClockPluginContainerScale(KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl, float f, float f2, float f3) {
        if (keyguardStyleClockControllerImpl.clockPlugin.getView(7) == null) {
            float translationY = keyguardStyleClockControllerImpl.keyguardStyleClock.getTranslationY();
            Float f4 = keyguardStyleClockControllerImpl.faceBouncerClockScaleLimit;
            if (f4 != null) {
                f = Math.min(f, f4.floatValue());
                keyguardStyleClockControllerImpl.faceBouncerClockScaleLimit = Float.valueOf(f);
            }
            keyguardStyleClockControllerImpl.scaleViewParentWithType2(f, f2, f3, 8);
            keyguardStyleClockControllerImpl.scaleViewParentWithType2(f, f2, f3, 20);
            keyguardStyleClockControllerImpl.scaleViewParentWithType2(f, f2, f3, 14);
            keyguardStyleClockControllerImpl.scaleViewParentWithType2(f, f2, f3, 24);
            keyguardStyleClockControllerImpl.lastAppliedClockPluginScale = f;
            if (Math.abs((100.0f * f) - ((int) r1)) < 1.0E-4f) {
                StringBuilder sbM = MonoSpline$$ExternalSyntheticOutline0.m("setClockPluginContainerScale: scale=", f, ", pivot=(", f2, ", ");
                sbM.append(f3);
                sbM.append(")");
                KgdLogUtil.i(TAG, sbM.toString());
            }
            OneShotAnimController oneShotAnimControllerOrNull = keyguardStyleClockControllerImpl.getOneShotAnimControllerOrNull();
            if (oneShotAnimControllerOrNull != null) {
                oneShotAnimControllerOrNull.scaleLauncherVHSC(f, f2, f3, translationY);
            }
        }
    }

    public static final void access$setKeyguardStyleClockScale(KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl, float f, float f2, float f3) {
        View view = keyguardStyleClockControllerImpl.clockPlugin.getView(7);
        Object parent = view != null ? view.getParent() : null;
        View view2 = parent instanceof View ? (View) parent : null;
        if (view2 != null) {
            ViewExtKt.scaleViewWithPivot(view2, f, f2, f3);
        }
        View view3 = keyguardStyleClockControllerImpl.clockPlugin.getView(28);
        if (view3 != null) {
            ViewExtKt.scaleViewWithPivot(view3, f, f2, f3);
        }
        View view4 = keyguardStyleClockControllerImpl.keyguardPlugin.getWidgetPlugin().getView(0);
        if (view4 != null) {
            ViewExtKt.scaleViewWithPivot(view4, f, f2, f3);
        }
        View view5 = keyguardStyleClockControllerImpl.clockPlugin.getView(3);
        Object parent2 = view5 != null ? view5.getParent() : null;
        View view6 = parent2 instanceof View ? (View) parent2 : null;
        if (view6 != null) {
            ViewExtKt.scaleViewWithPivot(view6, f, f2, f3);
        }
    }

    public static final boolean access$shouldDelaySendUIStateForAnim(KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl, int i) {
        OneShotAnimController oneShotAnimControllerOrNull = keyguardStyleClockControllerImpl.getOneShotAnimControllerOrNull();
        return ((keyguardStyleClockControllerImpl.realUiState == 2 && i == 1 && ((KeyguardUpdateMonitor) keyguardStyleClockControllerImpl.keyguardUpdateMonitor.get()).isKeyguardVisible$1() && !isLiveClockEnabled()) || (keyguardStyleClockControllerImpl.realUiState == 5 && i == 1) || keyguardStyleClockControllerImpl.isDigitalClockWorkshopAodToKeyguard(keyguardStyleClockControllerImpl.realUiState, i)) && !(oneShotAnimControllerOrNull != null && oneShotAnimControllerOrNull.isUnlockScene());
    }

    public static final void access$updateFaceBouncerClockFade(KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl) {
        if (((OneShotAnimState) keyguardStyleClockControllerImpl.oneShotAnimStateLazy.get()).isFaceBouncerClockFade) {
            KeyguardStateController keyguardStateController = (KeyguardStateController) keyguardStyleClockControllerImpl.keyguardStateController.get();
            if (!((KeyguardStateControllerImpl) keyguardStateController).mKeyguardGoingAway) {
                KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) keyguardStateController;
                if (!keyguardStateControllerImpl.mKeyguardFadingAway) {
                    if (keyguardStyleClockControllerImpl.faceBouncerSawGoingAway || !keyguardStateControllerImpl.mShowing) {
                        keyguardStyleClockControllerImpl.clearFaceBouncerClockFade("exitFinishedOrCancelled");
                        return;
                    }
                    return;
                }
            }
            keyguardStyleClockControllerImpl.faceBouncerSawGoingAway = true;
        }
    }

    public static String buildFoldLayoutStyleSignature(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            return CollectionsKt___CollectionsKt.joinToString$default(CollectionsKt__CollectionsKt.listOf(Integer.valueOf(jSONObject.optInt(CommonConstants.PORT_TIME_FONT_HEIGHT)), Integer.valueOf(jSONObject.optInt(CommonConstants.LAND_TIME_FONT_HEIGHT)), Boolean.valueOf(jSONObject.optBoolean("widgetIsCompressed")), Integer.valueOf(jSONObject.optInt("widgetDisplayRows")), Integer.valueOf(jSONObject.optInt("widgetDisplayCols")), Integer.valueOf(jSONObject.optInt("widgetActualDisplayRows")), Integer.valueOf(jSONObject.optInt("digitalClockLayoutType"))), "|", null, null, null, 62);
        } catch (Exception e) {
            KgdLogUtil.w(TAG, "buildFoldLayoutStyleSignature parse fail: " + e.getMessage());
            return str;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AssociatedSignalHub getAssociatedSignalHub() {
        return (AssociatedSignalHub) this.associatedSignalHub$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getBigClockCurHeight() {
        int i = this.bigClockCurHeight;
        if (i != 0) {
            return i;
        }
        View view = this.clockPlugin.getView(7);
        if (view != null) {
            return view.getHeight();
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getBigClockMinHeight() {
        int i = this.bigClockMinHeight;
        if (i != 0) {
            return i;
        }
        View view = this.clockPlugin.getView(7);
        if (view != null) {
            return view.getHeight();
        }
        return 0;
    }

    private final String getClockStyleConfig() {
        String styleData;
        PersonalityData personalityData = KeyguardStyleClockConfigRecord.INSTANCE.getPersonalityData();
        if (personalityData == null || (styleData = personalityData.getStyleData()) == null) {
            return "";
        }
        KeyguardStyleConfig keyguardStyleConfig = (KeyguardStyleConfig) ConfigKt.fromJsonString(KeyguardStyleConfig.class, styleData, new KeyguardStyleClockControllerImpl$$ExternalSyntheticLambda0(0));
        String clockStyleConfig = keyguardStyleConfig != null ? keyguardStyleConfig.getClockStyleConfig() : null;
        return clockStyleConfig == null ? "" : clockStyleConfig;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getDisplayId() {
        return isFoldDeviceFolding() ? 1 : 0;
    }

    private final IObserverListener getFoldModeObserver() {
        return (IObserverListener) this.foldModeObserver$delegate.getValue();
    }

    private final CoroutineScope getLoadDeepSceneryScope() {
        return (CoroutineScope) this.loadDeepSceneryScope$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OneShotAnimController getOneShotAnimControllerOrNull() {
        if (this.oneShotAnimControllerLookupDone) {
            return this.cachedOneShotAnimController;
        }
        this.oneShotAnimControllerLookupDone = true;
        if (UserHandle.myUserId() != 0) {
            this.cachedOneShotAnimController = null;
            return null;
        }
        OneShotAnimController oneShotAnimController = (OneShotAnimController) this.oneShotAnimControllerLazy.get();
        this.cachedOneShotAnimController = oneShotAnimController;
        return oneShotAnimController;
    }

    private final KeyguardStyleClockControllerImpl$oplusLockscreenWallpaperScaleListener$2$1 getOplusLockscreenWallpaperScaleListener() {
        return (KeyguardStyleClockControllerImpl$oplusLockscreenWallpaperScaleListener$2$1) this.oplusLockscreenWallpaperScaleListener$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getSmallClockHeight() {
        int i = this.smallClockHeight;
        if (i != 0) {
            return i;
        }
        View view = this.clockPlugin.getView(7);
        if (view != null) {
            return view.getHeight();
        }
        return 0;
    }

    private final int getSuppressClockExpectedState() {
        com.oplusos.systemui.common.feature.FeatureOption.INSTANCE.getClass();
        if (com.oplusos.systemui.common.feature.FeatureOption.isLargeScreenFolding() || com.oplusos.systemui.common.feature.FeatureOption.isTablet()) {
            return this.suppressClockExpectedState;
        }
        return 0;
    }

    public static boolean isFoldDeviceFolding() {
        com.oplusos.systemui.common.feature.FeatureOption.INSTANCE.getClass();
        return com.oplusos.systemui.common.feature.FeatureOption.isLargeScreenFolding() && SystemFoldModeObserver.Companion.getInstance().isFolding();
    }

    public static boolean isLiveClockEnabled() {
        PersonalityData personalityData = KeyguardStyleClockConfigRecord.INSTANCE.getPersonalityData();
        String liveClockType = personalityData != null ? personalityData.getLiveClockType() : null;
        boolean z = Intrinsics.areEqual(liveClockType, PersonalityData.WEATHER_LIVE_CLOCK) || Intrinsics.areEqual(liveClockType, PersonalityData.ORBUCULUM_LIVE_CLOCK);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("isLiveClockEnabled = ", "KeyguardStyleClockController-->", "SystemUi--Keyguard", z);
        }
        return z;
    }

    public static boolean isOrbuculumClockEnabled() {
        PersonalityData personalityData = KeyguardStyleClockConfigRecord.INSTANCE.getPersonalityData();
        return Intrinsics.areEqual(personalityData != null ? personalityData.getLiveClockType() : null, PersonalityData.ORBUCULUM_LIVE_CLOCK);
    }

    public static void sendExpectedClockHeight$default(KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl, boolean z, int i, int i2) throws Resources.NotFoundException {
        OneShotAnimController oneShotAnimControllerOrNull;
        int iOrdinal;
        Bundle bundleDeepCopy;
        if ((i2 & 1) != 0) {
            z = keyguardStyleClockControllerImpl.lastFpStateInCapsule;
        }
        boolean z2 = (i2 & 4) != 0;
        if (keyguardStyleClockControllerImpl.getSuppressClockExpectedState() != 0) {
            return;
        }
        boolean z3 = keyguardStyleClockControllerImpl.clockSizeChangeWrapper.getCurrentClockSize() == ClockSize.LARGE;
        boolean z4 = keyguardStyleClockControllerImpl.expectedClockHeight <= keyguardStyleClockControllerImpl.getBigClockMinHeight() + keyguardStyleClockControllerImpl.bigClockTop;
        int bigClockMinHeight = keyguardStyleClockControllerImpl.getBigClockMinHeight();
        int i3 = keyguardStyleClockControllerImpl.bigClockTop;
        StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("sendExpectedClockHeight: enterCapsuleOrNothing=", ", enterSmallClock=", ", fpStateInCapsule = ", z3, z4);
        PromptIconState$$ExternalSyntheticOutline0.m(bigClockMinHeight, ",bigClockMinHeight=", ", bigClockTop=", sbM, z);
        sbM.append(i3);
        sbM.append(", reason=");
        sbM.append(i);
        KgdLogUtil.i(TAG, sbM.toString());
        if (!z4 || z3) {
            keyguardStyleClockControllerImpl.keyguardClockViewModel.setSuppressSmallSizeDeliver(true);
        } else {
            keyguardStyleClockControllerImpl.keyguardClockViewModel.setSuppressSmallSizeDeliver(false);
            if (i != 3) {
                return;
            }
        }
        int i4 = keyguardStyleClockControllerImpl.realExpectedClockHeight;
        int udfpsIconPaddingStatic = (z3 || ScrimUtil.isLowGaussianLevel(keyguardStyleClockControllerImpl.context, false)) ? z ? (keyguardStyleClockControllerImpl.context.getResources().getDisplayMetrics().heightPixels - ((int) ((OplusBiometricAuthController) keyguardStyleClockControllerImpl.oplusBiometricAuthController.get()).getUdfpsIconPaddingStatic())) - keyguardStyleClockControllerImpl.context.getResources().getDimensionPixelSize(R.dimen.keyguard_clock_time_bottom_to_fp_top) : Integer.MAX_VALUE : keyguardStyleClockControllerImpl.expectedClockHeight;
        keyguardStyleClockControllerImpl.realExpectedClockHeight = udfpsIconPaddingStatic;
        boolean z5 = i4 != udfpsIconPaddingStatic;
        if (z5) {
            Bundle bundle = keyguardStyleClockControllerImpl.keyguardBigClockPositionParams;
            if (bundle != null) {
                bundleDeepCopy = bundle.deepCopy();
                bundleDeepCopy.putInt("expectedClockHeight", keyguardStyleClockControllerImpl.realExpectedClockHeight);
            } else {
                bundleDeepCopy = null;
            }
            keyguardStyleClockControllerImpl.keyguardBigClockPositionParams = bundleDeepCopy;
        }
        if (z5 || i >= 0) {
            ClockPlugin clockPlugin = keyguardStyleClockControllerImpl.clockPlugin;
            Bundle bundle2 = new Bundle();
            bundle2.putInt("expectedClockHeight", keyguardStyleClockControllerImpl.realExpectedClockHeight);
            clockPlugin.sendCommand("onClockExpectedHeightChange", bundle2);
            if (!keyguardStyleClockControllerImpl.shouldDeliverSameUnlockUiState && (((oneShotAnimControllerOrNull = keyguardStyleClockControllerImpl.getOneShotAnimControllerOrNull()) == null || !((iOrdinal = oneShotAnimControllerOrNull.getCurrentOneShotState().ordinal()) == 1 || iOrdinal == 2 || iOrdinal == 3 || iOrdinal == 4)) && z2)) {
                int pluginUiState = keyguardStyleClockControllerImpl.toPluginUiState(keyguardStyleClockControllerImpl.realUiState);
                KeyguardClockSizeChangeWrapper keyguardClockSizeChangeWrapper = keyguardStyleClockControllerImpl.clockSizeChangeWrapper;
                keyguardStyleClockControllerImpl.deliverPluginClockState(pluginUiState, "sendExpectedClockHeight", keyguardClockSizeChangeWrapper.pluginClockSize(keyguardClockSizeChangeWrapper.useLauncherClockSize), true, true);
            } else if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0.m("sendExpectedClockHeight: suppress deliverPluginClockState, realUiState=", keyguardStyleClockControllerImpl.realUiState, i, ", reason=", "KeyguardStyleClockController-->"));
            }
        }
    }

    public static void setKeyguardStyleClockVisibility$default(KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl, int i, boolean z, String str, int i2) {
        if ((i2 & 1) != 0) {
            i = ((StatusBarStateControllerImpl) keyguardStyleClockControllerImpl.statusBarStateControllerImpl.get()).getState();
        }
        if ((i2 & 2) != 0) {
            z = ((KeyguardStateControllerImpl) ((KeyguardStateController) keyguardStyleClockControllerImpl.keyguardStateController.get())).mKeyguardFadingAway;
        }
        keyguardStyleClockControllerImpl.setKeyguardStyleClockVisibility(i, z, str, ((DefaultKeyguardInSettingsObserver) keyguardStyleClockControllerImpl.defaultKeyguardInSettingsObserver.get()).isDefaultKeyguard);
    }

    public final void addClockPluginLoadStateListener(ClockPluginLoadStateListener clockPluginLoadStateListener) {
        this.clockPluginLoadStateListeners.add(clockPluginLoadStateListener);
    }

    public final void applyClockConfigChange() {
        if (this.currentConfig == null) {
            return;
        }
        com.oplusos.systemui.common.feature.FeatureOption.INSTANCE.getClass();
        if (com.oplusos.systemui.common.feature.FeatureOption.isTablet() && !((KeyguardUpdateMonitor) this.keyguardUpdateMonitor.get()).mKeyguardShowing && (this.needRefreshTabletDepthSceneChange || this.needRefreshTabletClockConfigChange)) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "KeyguardStyleClockController-->applyClockConfigChange: can't refresh clock ui now");
                return;
            }
            return;
        }
        this.keyguardPlugin.onAppConfigChanged(this.currentConfig);
        Configuration configuration = this.currentConfig;
        int i = configuration != null ? configuration.orientation : 1;
        setDeepSceneryMatrix();
        Matrix matrix = shouldBitmapInLocalOrientation() ? this.localMatrix : this.otherMatrix;
        this.curDeepSceneryMatrix = matrix;
        ImageView imageView = this.deepSceneryView;
        if (imageView != null) {
            ImageView.ScaleType scaleType = matrix == null ? ImageView.ScaleType.CENTER_CROP : ImageView.ScaleType.MATRIX;
            if (imageView.getScaleType() != scaleType) {
                imageView.setScaleType(scaleType);
            }
            imageView.setImageMatrix(this.curDeepSceneryMatrix);
        }
        if (com.oplusos.systemui.common.feature.FeatureOption.isTablet()) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Matrix matrix2 = this.curDeepSceneryMatrix;
                MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("refreshDeepSceneryMatrix: ", matrix2 != null ? matrix2.toShortString() : null, "KeyguardStyleClockController-->", "SystemUi--Keyguard");
            }
            PersonalityData personalityData = KeyguardStyleClockConfigRecord.INSTANCE.getPersonalityData();
            if (personalityData != null) {
                boolean z = i == 1;
                if (!(personalityData.isVerticalShowDepth && z) && (!personalityData.isHorizontalShowDepth || z)) {
                    View view = this.clockPlugin.getView(4);
                    FrameLayout frameLayout = view instanceof FrameLayout ? (FrameLayout) view : null;
                    if (frameLayout != null) {
                        frameLayout.removeAllViews();
                    }
                } else {
                    AnonymousClass5 anonymousClass5 = new AnonymousClass5(14);
                    anonymousClass5.this$0 = this;
                    VarHandle.storeStoreFence();
                    SystemUIThreadUtil.runOnUiThread(anonymousClass5);
                }
            }
        }
        if (com.oplusos.systemui.common.feature.FeatureOption.isTablet()) {
            loadMaterialImage();
        }
        Configuration configuration2 = this.currentConfig;
        this.orientationUsedByClock = configuration2 != null ? Integer.valueOf(configuration2.orientation) : null;
        this.needRefreshTabletClockConfigChange = false;
        this.needRefreshTabletDepthSceneChange = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void beginFaceBouncerClockFade() {
        /*
            r7 = this;
            dagger.Lazy r0 = r7.oneShotAnimStateLazy
            java.lang.Object r0 = r0.get()
            com.oplus.systemui.keyguard.oneshot.OneShotAnimState r0 = (com.oplus.systemui.keyguard.oneshot.OneShotAnimState) r0
            boolean r1 = r0.isFaceBouncerClockFade
            if (r1 != 0) goto La6
            boolean r1 = r0.isInOneShotAnimScene()
            if (r1 == 0) goto L14
            goto La6
        L14:
            com.oplus.systemui.keyguard.view.CustomOplusKeyguardStyleClock r1 = r7.keyguardStyleClock
            float r1 = r1.getAlpha()
            float r2 = java.lang.Math.abs(r1)
            r3 = 2139095039(0x7f7fffff, float:3.4028235E38)
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 > 0) goto La6
            r2 = 0
            int r4 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r4 < 0) goto La6
            r4 = 1065353216(0x3f800000, float:1.0)
            int r4 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r4 < 0) goto L32
            goto La6
        L32:
            r4 = 1
            r0.setFaceBouncerClockFade(r4)
            dagger.Lazy r0 = r7.keyguardStateController
            java.lang.Object r0 = r0.get()
            com.android.systemui.statusbar.policy.KeyguardStateController r0 = (com.android.systemui.statusbar.policy.KeyguardStateController) r0
            com.android.systemui.statusbar.policy.KeyguardStateControllerImpl r0 = (com.android.systemui.statusbar.policy.KeyguardStateControllerImpl) r0
            boolean r0 = r0.mKeyguardGoingAway
            r7.faceBouncerSawGoingAway = r0
            com.oplus.systemui.keyguard.view.CustomOplusKeyguardStyleClock r0 = r7.keyguardStyleClock
            java.lang.Float r4 = java.lang.Float.valueOf(r1)
            r0.setFaceBouncerAlphaLimit(r4)
            com.oplus.keyguard.plugin.ClockPlugin r0 = r7.clockPlugin
            r4 = 8
            android.view.View r0 = r0.getView(r4)
            r4 = 0
            if (r0 == 0) goto L5d
            android.view.ViewParent r0 = r0.getParent()
            goto L5e
        L5d:
            r0 = r4
        L5e:
            boolean r5 = r0 instanceof android.view.View
            if (r5 == 0) goto L65
            android.view.View r0 = (android.view.View) r0
            goto L66
        L65:
            r0 = r4
        L66:
            if (r0 == 0) goto L83
            float r0 = r0.getScaleX()
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            float r5 = r0.floatValue()
            float r6 = java.lang.Math.abs(r5)
            int r3 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r3 > 0) goto L81
            int r2 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r2 <= 0) goto L81
            r4 = r0
        L81:
            if (r4 != 0) goto L89
        L83:
            float r0 = r7.lastAppliedClockPluginScale
            java.lang.Float r4 = java.lang.Float.valueOf(r0)
        L89:
            r7.faceBouncerClockScaleLimit = r4
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r0 = "faceBouncerBegin alpha="
            r7.<init>(r0)
            r7.append(r1)
            java.lang.String r0 = " scale="
            r7.append(r0)
            r7.append(r4)
            java.lang.String r7 = r7.toString()
            java.lang.String r0 = "KeyguardStyleClockController"
            com.oplusos.keyguard.utils.KgdLogUtil.i(r0, r7)
        La6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockControllerImpl.beginFaceBouncerClockFade():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean canShowDeepScenery(boolean r9) {
        /*
            Method dump skipped, instructions count: 442
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockControllerImpl.canShowDeepScenery(boolean):boolean");
    }

    public final void checkAodEnableEnergySaving() {
        if (SmoothTransitionController.Companion.getInstance(this.context).isSupportPanoramicAllDay) {
            this.clockPlugin.setAodEnableEnergySaving(AodEnableEnergySavingObserver.Companion.getInstance().getAodEnableEnergySavingOpen());
        }
    }

    public final void checkStyleClockVisibility(String str) {
        View view = this.clockPlugin.getView(0);
        Integer numValueOf = view != null ? Integer.valueOf(view.getVisibility()) : null;
        CustomOplusKeyguardStyleClock customOplusKeyguardStyleClock = this.keyguardStyleClock;
        int visibility = customOplusKeyguardStyleClock.getVisibility();
        StringBuilder sb = new StringBuilder("checkStyleClockVisibility(");
        sb.append(str);
        sb.append("), ");
        sb.append(view);
        sb.append(" is ");
        sb.append(numValueOf);
        sb.append(", ");
        sb.append(customOplusKeyguardStyleClock);
        sb.append(" is ");
        OplusKeyguardCtrl$$ExternalSyntheticOutline0.m(visibility, TAG, sb);
    }

    public final void checkUpdateAodStyleType() {
        int i;
        if (AodData.getInstance(this.context).mAodOptionsMgr.isCurrentAodSwitchEnable()) {
            AodStyleTypeSettingsObserver.Companion companion = AodStyleTypeSettingsObserver.Companion;
            i = companion.getInstance().aodStyleType == 1 ? 1 : companion.getInstance().aodStyleType == 2 ? 2 : 0;
        } else {
            i = -1;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            KeyguardService$$ExternalSyntheticOutline0.m(i, "checkUpdateAodStyleType: type=", "KeyguardStyleClockController-->", "SystemUi--Keyguard");
        }
        this.clockPlugin.setAodStyleType(i);
        this.keyguardPlugin.getWidgetPlugin().setAodStyleType(i);
        this.lastAodStyleType = i;
    }

    public final void checkUpdateUiStateForStartUnLockAnim() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", KeyguardVFXController$$ExternalSyntheticOutline0.m("checkUpdateUiStateForStartUnLockAnim: isSwipeUnlock=", this.realUiState, ",realUiState=", "KeyguardStyleClockController-->", this.isSwipeUnlock));
        }
        deliverPluginClockState(1, "startUnLockAnim", this.clockSizeChangeWrapper.pluginClockSize(true), true, false);
    }

    public final void clearFaceBouncerClockFade(String str) {
        if (((OneShotAnimState) this.oneShotAnimStateLazy.get()).isFaceBouncerClockFade) {
            KgdLogUtil.i(TAG, "faceBouncerEnd reason=" + str + " alpha=" + this.keyguardStyleClock.getFaceBouncerAlphaLimit() + " scale=" + this.faceBouncerClockScaleLimit);
            ((OneShotAnimState) this.oneShotAnimStateLazy.get()).setFaceBouncerClockFade(false);
            this.keyguardStyleClock.setFaceBouncerAlphaLimit(null);
            this.faceBouncerClockScaleLimit = null;
            this.faceBouncerSawGoingAway = false;
        }
    }

    public final void clearLiveClockTypeIfNeeded(String str, boolean z) {
        ComponentName component;
        PersonalityData personalityData = KeyguardStyleClockConfigRecord.INSTANCE.getPersonalityData();
        if (personalityData == null) {
            return;
        }
        String liveClockType = personalityData.getLiveClockType();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("clearLiveClockTypeIfNeeded: currentType=", liveClockType, ", reason=", str, "KeyguardStyleClockController-->"));
        }
        if (Intrinsics.areEqual(liveClockType, PersonalityData.WEATHER_LIVE_CLOCK) || Intrinsics.areEqual(liveClockType, PersonalityData.ORBUCULUM_LIVE_CLOCK)) {
            WallpaperManager wallpaperManager = (WallpaperManager) this.context.getSystemService(WallpaperManager.class);
            WallpaperInfo wallpaperInfo = wallpaperManager != null ? wallpaperManager.getWallpaperInfo(1, KeyguardUpdateMonitor.getCurrentUser()) : null;
            if (!z && wallpaperInfo != null && (component = wallpaperInfo.getComponent()) != null && Intrinsics.areEqual(component.getPackageName(), "com.heytap.colorfulengine") && StringsKt__StringsKt.contains((CharSequence) component.getClassName(), (CharSequence) COLORFUL_WALLPAPER_SERVICE_CLASS_KEYWORD, false)) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", "KeyguardStyleClockController-->".concat("clearLiveClockTypeIfNeeded skip, lock still colorful, reason=" + str + ", info=" + wallpaperInfo));
                    return;
                }
                return;
            }
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("clearLiveClockTypeIfNeeded: restore default personality, ", liveClockType, " -> none, reason=", str, ", ignoreCheck=");
                sbM.append(z);
                sbM.append(", lockInfo=");
                sbM.append(wallpaperInfo);
                Log.d("SystemUi--Keyguard", "KeyguardStyleClockController-->".concat(sbM.toString()));
            }
            Handler handler = this.mainHandler;
            AnonymousClass5 anonymousClass5 = new AnonymousClass5(4);
            anonymousClass5.this$0 = this;
            VarHandle.storeStoreFence();
            handler.post(anonymousClass5);
        }
    }

    public final void deliverPluginClockState(int i, String str, int i2, boolean z, boolean z2) {
        OneShotAnimController oneShotAnimControllerOrNull;
        int i3;
        Integer num = this.lastNotifiedPluginClockSize;
        boolean z3 = false;
        boolean z4 = (num == null || num.intValue() == i2) ? false : true;
        boolean z5 = z || ((i == 2 || i == 5) && z4) || (updateDynamicMixColorState() && ((i == 2 && ((i3 = this.lastUiState) == 6 || i3 == 4)) || (this.lastUiState == 2 && (i == 6 || i == 4))));
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("deliverPluginClockState: uiState=", i, i2, ", clockSize=", ", explicitAnim=");
            KeyguardLogger$$ExternalSyntheticOutline0.m(", sizeChanged=", ", anim=", sbM, z, z4);
            KeyguardLogger$$ExternalSyntheticOutline0.m(", sendToLauncher=", ", reason=", sbM, z5, z2);
            MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m(str, "KeyguardStyleClockController-->", "SystemUi--Keyguard", sbM);
        }
        Integer num2 = this.lastNotifiedPluginClockSize;
        if ((num2 != null && num2.intValue() == 1 && i2 == 0) || (num2 != null && num2.intValue() == 0 && i2 == 1)) {
            z3 = true;
        }
        if (i == 5 && z5 && z3) {
            SmoothTransitionController.Companion.getInstance(this.context).requestScreenStateForKeyguardStyleComponent("ClockSizeChange", 1000);
        }
        this.lastNotifiedPluginClockSize = Integer.valueOf(i2);
        KeyguardPlugin keyguardPlugin = this.keyguardPlugin;
        keyguardPlugin.getClass();
        Bundle bundle = new Bundle();
        bundle.putInt(LauncherMessenger.KEY_UI_STATE, i);
        bundle.putInt(LauncherMessenger.KEY_CLOCK_SIZE, i2);
        bundle.putBoolean("isAnim", z5);
        keyguardPlugin.sendCommand("onClockStateChanged", bundle);
        if (!z2 || (oneShotAnimControllerOrNull = getOneShotAnimControllerOrNull()) == null) {
            return;
        }
        OneShotAnimController.updateUiStateToLauncherAsync$default(oneShotAnimControllerOrNull, true, i, i2, this.keyguardBigClockPositionParams, "deliverPluginClockState", 32);
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        KeyguardStyleClockConfigRecord.INSTANCE.dump(printWriter, strArr);
        printWriter.println("KeyguardStyleClockDebugData:");
        IndentingPrintWriter indentingPrintWriterAsIndenting = DumpUtilsKt.asIndenting(printWriter);
        indentingPrintWriterAsIndenting.increaseIndent();
        Matrix matrix = this.curDeepSceneryMatrix;
        indentingPrintWriterAsIndenting.println("deepSceneryMatrix=" + (matrix != null ? matrix.toShortString() : null));
        indentingPrintWriterAsIndenting.println(this.keyguardPlugin.getDumpMessage(strArr));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void flushUnlockUiStateAfterOneShotReparent(String str) throws Resources.NotFoundException {
        T t;
        if (!((OneShotAnimState) this.oneShotAnimStateLazy.get()).isUnlockOrInterruptScene()) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                OplusAODMaskAnimController$getMaskOutAnim$2$$ExternalSyntheticOutline0.m("flushUnlockUiStateAfterOneShotReparent(", str, "): not unlock/interrupt scene, skip", "KeyguardStyleClockController-->", "SystemUi--Keyguard");
                return;
            }
            return;
        }
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        synchronized (this.uiStateRunnableList) {
            try {
                Iterator<T> it = this.uiStateRunnableList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        t = 0;
                        break;
                    }
                    Object next = it.next();
                    UiStateRunnableEntry uiStateRunnableEntry = (UiStateRunnableEntry) next;
                    if (uiStateRunnableEntry.isDelay && uiStateRunnableEntry.getTargetUiState() == 1) {
                        t = next;
                        break;
                    }
                }
                ref$ObjectRef.element = t;
                if (t != 0) {
                    this.mainHandler.removeCallbacks((Runnable) t);
                    this.uiStateRunnableList.remove(ref$ObjectRef.element);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (ref$ObjectRef.element == 0) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                OplusAODMaskAnimController$getMaskOutAnim$2$$ExternalSyntheticOutline0.m("flushUnlockUiStateAfterOneShotReparent(", str, "): no delayed UNLOCK, skip", "KeyguardStyleClockController-->", "SystemUi--Keyguard");
                return;
            }
            return;
        }
        KgdLogUtil.i(TAG, "flushUnlockUiStateAfterOneShotReparent(" + str + "): run delayed UNLOCK entry");
        ((UiStateRunnableEntry) ref$ObjectRef.element).run();
    }

    public final void forceWidgetsPanoramicAodColorDarken() {
        KgdLogUtil.i(TAG, "forceWidgetsPanoramicAodColorDarken");
        this.keyguardPlugin.getWidgetPlugin().sendCommand("forcePanoramicAodColorDarken", null);
    }

    public final boolean getCachedOneShotSessionActive() {
        return this.cachedOneShotSessionActive;
    }

    public final int getClockBottomMargin(boolean z) throws Resources.NotFoundException {
        Context context = this.context;
        return z ? context.getResources().getDimensionPixelSize(R.dimen.keyguard_status_view_bottom_margin_third_theme) : context.getResources().getDimensionPixelSize(R.dimen.keyguard_status_view_bottom_margin_unify_for_tablet);
    }

    public final Pair getClockHeightAndTop(boolean z) {
        int bigClockCurHeight;
        int i;
        boolean z2 = getBigClockCurHeight() >= getBigClockMinHeight();
        int bigClockCurHeight2 = getBigClockCurHeight() + this.bigClockTop;
        int bigClockMinHeight = getBigClockMinHeight() + this.bigClockTop;
        if (z) {
            bigClockCurHeight = this.defaultClockHeight;
        } else if (ScrimUtil.isLowGaussianLevel(this.context, false)) {
            bigClockCurHeight = getSmallClockHeight();
        } else {
            int i2 = this.expectedClockHeight;
            bigClockCurHeight = !z2 ? i2 > bigClockMinHeight ? getBigClockCurHeight() : getSmallClockHeight() : i2 > bigClockCurHeight2 ? getBigClockCurHeight() : i2 > bigClockMinHeight ? i2 - this.bigClockTop : getSmallClockHeight();
        }
        if (z) {
            i = this.defaultClockTop;
        } else if (ScrimUtil.isLowGaussianLevel(this.context, false)) {
            i = this.smallClockTop;
        } else {
            int i3 = this.expectedClockHeight;
            int bigClockMinHeight2 = getBigClockMinHeight();
            int i4 = this.bigClockTop;
            if (i3 > bigClockMinHeight2 + i4) {
                i = i4;
            } else {
                getBigClockMinHeight();
                i = this.smallClockTop;
            }
        }
        return TuplesKt.to(Integer.valueOf(bigClockCurHeight), Integer.valueOf(i));
    }

    @Override // com.android.systemui.keyguard.clockstyle.IKeyguardStyleClockController
    public int getClockTop() {
        return ((Number) getClockHeightAndTop(false).component2()).intValue();
    }

    @Override // com.android.systemui.keyguard.clockstyle.IKeyguardStyleClockController
    public int getClockTopImmersed() {
        return this.clockTopImmersed;
    }

    @Override // com.android.systemui.keyguard.clockstyle.IKeyguardStyleClockController
    public String getConfigName() {
        String configPackageName = this.keyguardPlugin.getStyleDescriptor().getConfigPackageName();
        return configPackageName == null ? "" : configPackageName;
    }

    @Override // com.android.systemui.keyguard.clockstyle.IKeyguardStyleClockController
    public Float getDeepSceneViewContainerTranslationY() {
        View view = this.clockPlugin.getView(4);
        if (view != null) {
            return Float.valueOf(view.getTranslationY());
        }
        return null;
    }

    public final float getFollowHandProgress() {
        Bundle bundleOnCall = onCall(GET_FOLLOW_HAND_PROGRESS, this.oneShotProgressBundle);
        if (bundleOnCall != null) {
            return bundleOnCall.getFloat("result");
        }
        return 0.0f;
    }

    public final Bundle getKeyguardBigClockPositionParams() {
        return this.keyguardBigClockPositionParams;
    }

    public final int[] getKeyguardClockVisibleRect(int i, int i2) {
        ClockPlugin clockPlugin = this.clockPlugin;
        Bundle bundle = new Bundle();
        bundle.putInt(LauncherMessenger.KEY_UI_STATE, i);
        bundle.putInt(LauncherMessenger.KEY_CLOCK_SIZE, i2);
        Rect clockVisibleRect = clockPlugin.getClockVisibleRect(bundle);
        if (clockVisibleRect == null || clockVisibleRect.isEmpty()) {
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("getKeyguardClockVisibleRect: rect is empty, uiState=", i, i2, ", clockSize=", ", rect: ");
            sbM.append(clockVisibleRect);
            KgdLogUtil.w(TAG, sbM.toString());
            return null;
        }
        int[] iArr = {clockVisibleRect.left, clockVisibleRect.top, clockVisibleRect.right, clockVisibleRect.bottom};
        if (!ClockStatusData.Companion.isValidUiStateClockPosition(iArr)) {
            KgdLogUtil.w(TAG, "getKeyguardClockVisibleRect: rect is invalid: " + Arrays.toString(iArr));
            return null;
        }
        KeyguardVFXController$$ExternalSyntheticOutline0.m(FloatList$$ExternalSyntheticOutline0.m("getKeyguardClockVisibleRect: uiState=", i, i2, ", clockSize=", ", rect="), Arrays.toString(iArr), TAG);
        return iArr;
    }

    @Override // com.android.systemui.keyguard.clockstyle.IKeyguardStyleClockController
    public int getKeyguardStyleClockHeight() {
        int bottom = (int) ((OplusLockIconViewControllerExImpl) this.lockIconViewController.get()).getBottom();
        Pair clockHeightAndTop = getClockHeightAndTop(false);
        return (((Number) clockHeightAndTop.component2()).intValue() - bottom) + ((Number) clockHeightAndTop.component1()).intValue();
    }

    @Override // com.android.systemui.keyguard.clockstyle.IKeyguardStyleClockController
    public int getKeyguardStyleClockHeightImmersed() {
        return this.clockHeightImmersed;
    }

    public final SurfaceControl getKeyguardWindowSurfaceControl() {
        ViewRootImpl notificationShadeViewRootImpl = getNotificationShadeViewRootImpl();
        if (notificationShadeViewRootImpl != null) {
            return notificationShadeViewRootImpl.getSurfaceControl();
        }
        return null;
    }

    public final int getLatestNotificationHeight() {
        return this.lastestNotificationHeight;
    }

    public final ViewRootImpl getNotificationShadeViewRootImpl() {
        View notificationShadeWindowView = getNotificationShadeWindowView();
        if (notificationShadeWindowView != null) {
            return notificationShadeWindowView.getViewRootImpl();
        }
        return null;
    }

    public final View getNotificationShadeWindowView() {
        return ((NotificationShadeWindowController) this.notificationShadeWindowController.get()).getWindowRootView();
    }

    public final int getOneShotAnimStateForWeather() {
        return this.oneShotAnimStateForWeather;
    }

    public final String getPersonalityDataWithDisplay() {
        String personalityDataSecondaryDislay;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("getPersonalityDataWithDisplay isFoldDeviceFolding: ", "KeyguardStyleClockController-->", "SystemUi--Keyguard", isFoldDeviceFolding());
        }
        return (!isFoldDeviceFolding() || (personalityDataSecondaryDislay = getAssociatedSignalHub().getPersonalityDataSecondaryDislay()) == null) ? getAssociatedSignalHub().getPersonalityData() : personalityDataSecondaryDislay;
    }

    @Override // com.android.systemui.keyguard.clockstyle.IKeyguardStyleClockController
    public String getPkgForCurrentClock() {
        String displayedPackageName = this.keyguardPlugin.getStyleDescriptor().getDisplayedPackageName();
        return displayedPackageName == null ? "" : displayedPackageName;
    }

    public final int getRealUiState() {
        return this.realUiState;
    }

    @Override // com.android.systemui.keyguard.clockstyle.IKeyguardStyleClockController
    public int getSmallClockBottomPositionForNotification() throws Resources.NotFoundException {
        int smallClockHeight;
        int i;
        boolean z = ((OplusLockScreenWallpaperController) this.oplusLockScreenWallpaperController.get()).getWallpaperType() == 2;
        int clockBottomMargin = getClockBottomMargin(z);
        if (z) {
            smallClockHeight = this.defaultClockHeight;
            i = this.defaultClockTop;
        } else {
            smallClockHeight = getSmallClockHeight();
            i = this.smallClockTop;
        }
        return smallClockHeight + i + clockBottomMargin;
    }

    @Override // com.android.systemui.keyguard.clockstyle.IKeyguardStyleClockController
    public int getStyleClockBottomPositionForNotification() throws Resources.NotFoundException {
        boolean z = ((OplusLockScreenWallpaperController) this.oplusLockScreenWallpaperController.get()).getWallpaperType() == 2;
        int clockBottomMargin = getClockBottomMargin(z);
        Pair clockHeightAndTop = getClockHeightAndTop(z);
        int iIntValue = ((Number) clockHeightAndTop.component1()).intValue();
        int iIntValue2 = ((Number) clockHeightAndTop.component2()).intValue();
        if (this.lastClockTop != iIntValue2 || this.lastFinalClockHeight != iIntValue || this.lastClockBottomMargin != clockBottomMargin) {
            int smallClockHeight = getSmallClockHeight();
            int i = this.smallClockTop;
            int bigClockCurHeight = getBigClockCurHeight();
            int bigClockMinHeight = getBigClockMinHeight();
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("getStyleClockBottomPositionForNotification clockBottomMargin = ", clockBottomMargin, smallClockHeight, ",clockHeight = ", ", clockTop = ");
            RectList$$ExternalSyntheticOutline0.m(i, bigClockCurHeight, ",clockCurHeight = ", ", clockMinHeight = ", sbM);
            RectList$$ExternalSyntheticOutline0.m(bigClockMinHeight, iIntValue, "finalClockHeight = ", ", finalClockTop = ", sbM);
            sbM.append(iIntValue2);
            sbM.append(", isEngineWallpaper = ");
            sbM.append(z);
            KgdLogUtil.i(TAG, sbM.toString());
        }
        this.lastClockTop = iIntValue2;
        this.lastFinalClockHeight = iIntValue;
        this.lastClockBottomMargin = clockBottomMargin;
        return iIntValue2 + iIntValue + clockBottomMargin;
    }

    @Override // com.android.systemui.keyguard.clockstyle.IKeyguardStyleClockController
    public int getStyleClockBottomPositionImmersed() {
        int keyguardStyleClockHeightImmersed = getKeyguardStyleClockHeightImmersed();
        int i = this.lastClockTopImmersed;
        int i2 = this.clockTopImmersed;
        if (i != i2 || this.lastFinalClockHeightImmersed != keyguardStyleClockHeightImmersed) {
            OplusKeyguardCtrl$$ExternalSyntheticOutline0.m(keyguardStyleClockHeightImmersed, TAG, FloatList$$ExternalSyntheticOutline0.m("getStyleClockBottomPositionImmersed clockHeightImmersed = ", this.clockHeightImmersed, i2, ", clockTopImmersed = ", ", finalClockHeightImmersed = "));
        }
        int i3 = this.clockTopImmersed;
        this.lastClockTopImmersed = i3;
        this.lastFinalClockHeightImmersed = keyguardStyleClockHeightImmersed;
        return i3 + keyguardStyleClockHeightImmersed;
    }

    public final void handleHdrSdrRatioChanged(float f, String str) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            boolean z = this.hdrOffscreenRefreshPending;
            StringBuilder sb = new StringBuilder("handleHdrSdrRatioChanged: ratio=");
            sb.append(f);
            sb.append(", reason=");
            sb.append(str);
            sb.append(", pending=");
            SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("KeyguardStyleClockController-->", "SystemUi--Keyguard", sb, z);
        }
        boolean z2 = f >= 1.089f;
        if (this.hdrOffscreenRefreshPending && z2) {
            if (!this.isPluginLoaded || !((KeyguardUpdateMonitor) this.keyguardUpdateMonitor.get()).isKeyguardVisible$1()) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    KeyguardVFXController$$ExternalSyntheticOutline0.m(TextFieldImplKt$$ExternalSyntheticOutline0.m("refreshClockOffscreenLayerWhenHdrRatioReady: skip, loaded=", ", kgVisible=", ", ratio=", this.isPluginLoaded, ((KeyguardUpdateMonitor) this.keyguardUpdateMonitor.get()).isKeyguardVisible$1()), f, "KeyguardStyleClockController-->", "SystemUi--Keyguard");
                    return;
                }
                return;
            }
            if (((OplusHdrUIController) this.oplusHdrUIController.get()).isHdrEffectEnabled()) {
                this.hdrOffscreenRefreshPending = false;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", "KeyguardStyleClockController-->".concat("refreshClockOffscreenLayerWhenHdrRatioReady: ratio=" + f + ", reason=" + str));
                }
                this.clockPlugin.onHdrStateChanged(false);
                this.clockPlugin.onHdrStateChanged(true);
            }
        }
    }

    public final void hideForPanoramicSwipeUnlock() {
        setKeyguardStyleClockAlpha("panoramicAodSwipeUnlock", 0.0f);
        this.keyguardStyleClock.setVisibility(4);
    }

    public final void hideStyleClockAlphaIfNeeded(String str) {
        int currentUser = KeyguardUpdateMonitor.getCurrentUser();
        KeyguardUpdateMonitor keyguardUpdateMonitor = (KeyguardUpdateMonitor) this.keyguardUpdateMonitor.get();
        SmoothTransitionController.Companion.getClass();
        boolean z = false;
        boolean z2 = (SmoothTransitionController.isGoingToSleep || SmoothTransitionController.isDreaming) ? false : true;
        boolean z3 = KeyguardUtils.Companion.isSystemFbeMode(this.context) && !keyguardUpdateMonitor.mUserManager.isUserUnlocked(currentUser) && z2;
        if (this.isKeyguardOccluded && keyguardUpdateMonitor.mDeviceInteractive && z2) {
            z = true;
        }
        if (z3 || z) {
            setKeyguardStyleClockAlpha(str, 0.0f);
            KgdLogUtil.i(TAG, "hideStyleClockAlphaIfNeeded alpha=0, reason=" + str);
        }
    }

    public final boolean isBaseClockShowing() {
        return Intrinsics.areEqual(this.keyguardPlugin.getStyleDescriptor().getDisplayedPackageName(), "com.oplus.keyguard.clock.base");
    }

    @Override // com.android.systemui.keyguard.clockstyle.IKeyguardStyleClockController
    public final boolean isConfigPackageAsGalleryClock() {
        return Intrinsics.areEqual(this.keyguardPlugin.getStyleDescriptor().getConfigPackageName(), SmoothTransitionController.KEYGUARD_GALLERY_CLOCK);
    }

    public final boolean isDigitalClockWorkshopAodToKeyguard(int i, int i2) {
        return i == 3 && i2 == 2 && Intrinsics.areEqual(this.keyguardPlugin.getStyleDescriptor().getDisplayedPackageName(), "com.oplus.keyguard.clock.digital") && SmoothTransitionController.Companion.getHadBeenScreenOffLastGoingSleep();
    }

    public final boolean isInUnlockScreenOffTransition() {
        SmoothTransitionController.Companion companion = SmoothTransitionController.Companion;
        companion.getClass();
        return SmoothTransitionController.isGoingToSleep && companion.getInstance(this.context).getCurrentUiState() == SmoothTransitionController.SmoothTransitionUiState.UNLOCK && ((OneShotAnimState) this.oneShotAnimStateLazy.get()).getOneShotState() == OneShotState.IDLE;
    }

    public final boolean isOneshotAnim() {
        OneShotAnimController oneShotAnimControllerOrNull = getOneShotAnimControllerOrNull();
        return oneShotAnimControllerOrNull != null && oneShotAnimControllerOrNull.isOneShotEnabled() && ((KeyguardStateControllerImpl) ((KeyguardStateController) this.keyguardStateController.get())).mShowing && ((StatusBarStateControllerImpl) this.statusBarStateControllerImpl.get()).getState() == 1 && ((KeyguardStateControllerImpl) ((KeyguardStateController) this.keyguardStateController.get())).mCanDismissLockScreen && oneShotAnimControllerOrNull.willSupportOneShotForUnlock() && oneShotAnimControllerOrNull.getCurrentOneShotState() == OneShotState.IDLE;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [T, android.graphics.Bitmap] */
    public final void loadDeepSceneryImage(int i) {
        Bitmap bitmap;
        OplusLockIconView$$ExternalSyntheticOutline0.m(i, "loadDeepSceneryImage: loadReason: ", TAG);
        ((OplusWallpaperAnimControllerImpl) this.oplusWallpaperAnimControllerImpl.get()).removeLockScreenWallpaperScaleListener(getOplusLockscreenWallpaperScaleListener());
        com.oplusos.systemui.common.feature.FeatureOption.INSTANCE.getClass();
        if (com.oplusos.systemui.common.feature.FeatureOption.isTablet() && ((bitmap = this.deepSceneryBitmap) == null || bitmap.getDensity() != this.context.getResources().getDisplayMetrics().densityDpi)) {
            Bitmap bitmap2 = this.deepSceneryBitmap;
            Integer numValueOf = bitmap2 != null ? Integer.valueOf(bitmap2.getDensity()) : null;
            KgdLogUtil.i(TAG, "loadDeepSceneryImage: update deepSceneryBitmap density, deepSceneryBitmap density: " + numValueOf + ", context densityDpi: " + this.context.getResources().getDisplayMetrics().densityDpi);
            Bitmap bitmap3 = this.deepSceneryBitmap;
            if (bitmap3 != null) {
                bitmap3.setDensity(this.context.getResources().getDisplayMetrics().densityDpi);
            }
        }
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = this.deepSceneryBitmap;
        this.deepSceneryBitmap = null;
        removeDeepSceneryImageView();
        if (!canShowDeepScenery(false)) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "KeyguardStyleClockController-->loadDeepSceneryImage can not show deep scenery");
            }
            this.clockPlugin.applyDynamicDepthVideo(false);
            this.clockPlugin.setWallpaperDepthSceneryHidden(true);
            return;
        }
        PersonalityData personalityData = KeyguardStyleClockConfigRecord.INSTANCE.getPersonalityData();
        if (personalityData == null || personalityData.getDeepSceneryState() != 2) {
            this.clockPlugin.applyDynamicDepthVideo(false);
            this.clockPlugin.setWallpaperDepthSceneryHidden(true);
            this.loadDeepSceneryJob = BuildersKt.launch$default(getLoadDeepSceneryScope(), null, null, new AnonymousClass3(i, ref$ObjectRef, this, null), 3);
        } else {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "KeyguardStyleClockController-->loadDeepSceneryImage: applyDynamicDepthVideo");
            }
            this.clockPlugin.applyDynamicDepthVideo(true);
            this.clockPlugin.setWallpaperDepthSceneryHidden(false);
        }
        ((OplusWallpaperAnimControllerImpl) this.oplusWallpaperAnimControllerImpl.get()).registerLockScreenWallpaperScaleListener(getOplusLockscreenWallpaperScaleListener());
    }

    public final void loadMaterialImage() {
        String materialImagePath;
        Configuration configuration = this.context.getResources().getConfiguration();
        DeviceUtils.INSTANCE.getClass();
        boolean z = DeviceUtils.isTablet() && configuration.screenWidthDp > configuration.screenHeightDp;
        KeyguardStyleClockConfigRecord keyguardStyleClockConfigRecord = KeyguardStyleClockConfigRecord.INSTANCE;
        PersonalityData personalityData = keyguardStyleClockConfigRecord.getPersonalityData();
        boolean z2 = personalityData != null ? personalityData.isMaterialNeedScalable : true;
        int displayId = getDisplayId();
        int currentUser = KeyguardUpdateMonitor.getCurrentUser();
        if (z) {
            PersonalityData personalityData2 = keyguardStyleClockConfigRecord.getPersonalityData();
            if (personalityData2 != null) {
                if (personalityData2.getLandMaterialState() != 4) {
                    materialImagePath = PersonalityDataProvider.Companion.getLandMaterialImagePath(this.context, currentUser, displayId);
                } else if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", "KeyguardStyleClockController-->getMaterialImagePath: LandMaterialState is STATE_INVALID");
                }
            } else if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "KeyguardStyleClockController-->getMaterialImagePath: landMaterialState personalityData is null");
            }
            materialImagePath = null;
        } else {
            PersonalityData personalityData3 = keyguardStyleClockConfigRecord.getPersonalityData();
            if (personalityData3 != null) {
                if (personalityData3.getMaterialState() != 4) {
                    materialImagePath = PersonalityDataProvider.Companion.getMaterialImagePath(this.context, currentUser, displayId);
                } else if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", "KeyguardStyleClockController-->getMaterialImagePath: materialState is STATE_INVALID");
                }
            } else if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "KeyguardStyleClockController-->getMaterialImagePath: materialState personalityData is null");
            }
            materialImagePath = null;
        }
        if (materialImagePath == null) {
            setMaterialBitmapToClock(null, z2);
            return;
        }
        String str = z ? LAND_MATERIAL_BITMAP : MATERIAL_BITMAP;
        Bitmap bitmapFromCache = this.materialImageCache.getBitmapFromCache(str);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "loadMaterialImage-->".concat("cachedBitmap:" + bitmapFromCache + ", key:" + str));
        }
        if (bitmapFromCache == null) {
            BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new AnonymousClass2(materialImagePath, z, this, z2, null), 3);
        } else {
            setMaterialBitmapToClock(bitmapFromCache, z2);
            this.materialImageCache.updateCacheTimer(str);
        }
    }

    public final void loadPluginOnMainThread() {
        Handler handler = this.mainHandler;
        AnonymousClass5 anonymousClass5 = new AnonymousClass5(7);
        anonymousClass5.this$0 = this;
        VarHandle.storeStoreFence();
        handler.post(anonymousClass5);
    }

    public final void notifyPanoramicUiDeBurnInTranslationY(float f) {
        OneShotAnimController oneShotAnimControllerOrNull = getOneShotAnimControllerOrNull();
        if (oneShotAnimControllerOrNull != null) {
            oneShotAnimControllerOrNull.notifyPanoramicUiDeBurnInTranslationY(f);
        }
    }

    public final void notifyPluginsApplyLiveClock(String str) {
        Bundle bundleM = FlowControlConfig$$ExternalSyntheticOutline0.m(LIVE_CLOCK_TYPE, str);
        this.clockPlugin.sendCommand(APPLY_LIVE_CLOCK, bundleM);
        this.keyguardPlugin.getWidgetPlugin().sendCommand(APPLY_LIVE_CLOCK, bundleM);
    }

    public final Bundle onCall(String str, Bundle bundle) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "KeyguardStyleClockController-->".concat("onCall(" + str + ", " + bundle + ")"));
        }
        Bundle bundleSendCommand = this.clockPlugin.sendCommand(str, bundle);
        if (bundleSendCommand != null) {
            return bundleSendCommand;
        }
        return null;
    }

    public final void onClockExpectedHeightChange(int i, int i2) throws Resources.NotFoundException {
        if (ScrimUtil.isLowGaussianLevel(this.context, false)) {
            return;
        }
        int clockBottomMargin = getClockBottomMargin(((OplusLockScreenWallpaperController) this.oplusLockScreenWallpaperController.get()).getWallpaperType() == 2);
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("onClockExpectedHeightChange: screenHeight:", this.context.getResources().getDisplayMetrics().heightPixels, i, ", notificationHeight=", ", keyguardBottomPadding=");
        sbM.append(i2);
        sbM.append(" clockBottomMargin=");
        sbM.append(clockBottomMargin);
        KgdLogUtil.i(TAG, sbM.toString());
        this.expectedClockHeight = ((this.context.getResources().getDisplayMetrics().heightPixels - i) - i2) - clockBottomMargin;
        sendExpectedClockHeight$default(this, false, -1, 5);
        this.lastestNotificationHeight = i;
        this.lastestKeyguardBottomPadding = i2;
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public void onConfigChanged(Configuration configuration) throws Resources.NotFoundException {
        int i;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "KeyguardStyleClockController-->onConfigChanged");
        }
        KeyguardUtils.Companion companion = KeyguardUtils.Companion;
        companion.getKeyguardUtils(this.context).updateGlobalThemeFeature();
        if (companion.getKeyguardUtils(this.context).isClockGlobalThemeEnable) {
            Handler workHandler = KeyguardThreadUtil.Companion.getWorkHandler();
            AnonymousClass5 anonymousClass5 = new AnonymousClass5(16);
            anonymousClass5.this$0 = this;
            VarHandle.storeStoreFence();
            workHandler.post(anonymousClass5);
        } else {
            Handler workHandler2 = KeyguardThreadUtil.Companion.getWorkHandler();
            AnonymousClass5 anonymousClass52 = new AnonymousClass5(17);
            anonymousClass52.this$0 = this;
            VarHandle.storeStoreFence();
            workHandler2.post(anonymousClass52);
        }
        this.currentConfig = configuration;
        com.oplusos.systemui.common.feature.FeatureOption.INSTANCE.getClass();
        if (com.oplusos.systemui.common.feature.FeatureOption.isTablet()) {
            boolean zAreEqual = Intrinsics.areEqual(configuration != null ? Integer.valueOf(configuration.orientation) : null, this.orientationUsedByClock);
            this.needRefreshTabletClockConfigChange = !zAreEqual;
            if (!zAreEqual) {
                this.needRefreshTabletDepthSceneChange = true;
            }
        }
        KeyguardFingerprintUtils.initFpIconInfoSettings(this.context);
        applyClockConfigChange();
        Configuration configuration2 = this.currentConfig;
        if (!Intrinsics.areEqual(configuration2 != null ? Integer.valueOf(configuration2.uiMode) : null, this.lastUiMode)) {
            setDeepSceneryBrightness();
            Configuration configuration3 = this.currentConfig;
            this.lastUiMode = configuration3 != null ? Integer.valueOf(configuration3.uiMode) : null;
        }
        refreshClockExpectedHeight(configuration, "", "");
        this.defaultClockTop = this.context.getResources().getDimensionPixelSize(R.dimen.clock_default_top_margin);
        this.defaultClockHeight = this.context.getResources().getDimensionPixelSize(R.dimen.keyguard_default_clock_height_third_theme);
        if (configuration == null || (i = configuration.densityDpi) == this.lastConfigDensityDpi) {
            return;
        }
        this.lastConfigDensityDpi = i;
        this.pendingDensityReload = true;
        KgdLogUtil.i(TAG, "onConfigChanged: density changed to " + i + ", mark pendingDensityReload");
    }

    public final void onDualClockStateChanged() {
        boolean z = this.dualClockStateListener.isEnable;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("onDualClockStateChanged: dualClockEnable=", " -> ", "KeyguardStyleClockController-->", this.dualClockEnable, z));
        }
        if (this.dualClockEnable != z) {
            this.dualClockEnable = z;
            this.clockPlugin.setDualClockEnable(z);
            this.keyguardPlugin.getWidgetPlugin().setDualClockEnable(this.dualClockEnable);
            recordCurrentKeyguardClockStyleData();
            AnonymousClass5 anonymousClass5 = new AnonymousClass5(8);
            anonymousClass5.this$0 = this;
            VarHandle.storeStoreFence();
            SystemUIThreadUtil.runOnUiThread(anonymousClass5);
            KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
            AnonymousClass5 anonymousClass52 = new AnonymousClass5(18);
            anonymousClass52.this$0 = this;
            VarHandle.storeStoreFence();
            companion.runOnWorkThread(anonymousClass52);
        }
    }

    @Override // com.android.systemui.util.ViewController
    public final void onInit() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "KeyguardStyleClockController-->".concat("onInit: isSupportKeyguardStyleClock=true"));
        }
        SettingsStyleDataUtil.migrateSettingsDataToFile(this.context, this.userFileManagerImpl);
        AodFeatureOption.INSTANCE.getClass();
        if (AodFeatureOption.isSupportAod()) {
            AodSwitchEnableObserver.Companion.getInstance().addListener(this.aodStyleTypeChangedListener);
            if (OplusSubDisplayUtils.Companion.getInstance(this.context).getSupportSubDisplay()) {
                SubAodSwitchEnableObserver.Companion.getInstance().addListener(this.aodStyleTypeChangedListener);
            }
            AodStyleTypeSettingsObserver.Companion.getInstance().addListener(this.aodStyleTypeChangedListener);
            DeviceStateController.getInstance().addCallback(this.aodStyleTypeChangedListener);
        }
        this.wallpaperType = ((OplusLockScreenWallpaperController) this.oplusLockScreenWallpaperController.get()).getWallpaperType();
        int i = 0;
        this.dualClockStateListener.register(this.context, false);
        DualClockShowingStateObserver dualClockShowingStateObserver = this.dualClockStateListener;
        C20612 c20612 = new C20612(i);
        c20612.this$0 = this;
        VarHandle.storeStoreFence();
        dualClockShowingStateObserver.addListener(c20612);
        this.dualClockStateListener.readContentValue$3();
        onDualClockStateChanged();
        AssociatedSignalHub associatedSignalHub = getAssociatedSignalHub();
        C20623 c20623 = new C20623();
        c20623.this$0 = this;
        c20623.latestState = 2;
        VarHandle.storeStoreFence();
        associatedSignalHub.addStateChangedCallback(c20623);
        AssociatedSignalHub associatedSignalHub2 = getAssociatedSignalHub();
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        anonymousClass4.this$0 = this;
        VarHandle.storeStoreFence();
        associatedSignalHub2.addDataChangedCallback(anonymousClass4);
        ((ConfigurationController) this.configurationController.get()).addCallback(this);
        CustomOplusKeyguardStyleClock customOplusKeyguardStyleClock = this.keyguardStyleClock;
        AnonymousClass5 anonymousClass5 = new AnonymousClass5(i);
        anonymousClass5.this$0 = this;
        VarHandle.storeStoreFence();
        customOplusKeyguardStyleClock.post(anonymousClass5);
        CustomOplusKeyguardStyleClock customOplusKeyguardStyleClock2 = this.keyguardStyleClock;
        AnonymousClass5 anonymousClass52 = new AnonymousClass5(10);
        anonymousClass52.this$0 = this;
        VarHandle.storeStoreFence();
        customOplusKeyguardStyleClock2.postDelayed(anonymousClass52, 500L);
        ((KeyguardStyleWidgetUIControllerImpl) this.keyguardStyleWidgetUIController.get()).onInit(this);
        RepeatWhenAttachedKt.repeatWhenAttached$default(this.mView, null, new AnonymousClass7(null), 3);
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onLayoutDirectionChanged(boolean z) {
        int currentUserId = OsBinderCacheUtils.getCurrentUserId();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0.m("onLayoutDirectionChanged curUserId:", currentUserId, this.lastUserId, " lastUserId:", "KeyguardStyleClockController-->"));
        }
        if (Intrinsics.areEqual(getPkgForCurrentClock(), "com.oplus.keyguard.clock.digital") && this.lastUserId == currentUserId) {
            Handler workHandler = KeyguardThreadUtil.Companion.getWorkHandler();
            RunnableC20632 runnableC20632 = new RunnableC20632(0);
            runnableC20632.this$0 = this;
            runnableC20632.$curUserId = currentUserId;
            VarHandle.storeStoreFence();
            workHandler.post(runnableC20632);
            this.deepSceneryBitmap = null;
            removeDeepSceneryImageView();
        }
        this.lastUserId = currentUserId;
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onThemeChanged() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "KeyguardStyleClockController-->onThemeChanged");
        }
        com.oplusos.systemui.common.feature.FeatureOption.INSTANCE.getClass();
        if (com.oplusos.systemui.common.feature.FeatureOption.isLargeScreenFolding() && ((KeyguardUpdateMonitor) this.keyguardUpdateMonitor.get()).mKeyguardShowing && SmoothTransitionController.Companion.isPanoramicAodEnable(this.context) && !((KeyguardUpdateMonitor) this.keyguardUpdateMonitor.get()).mDeviceInteractive && ((ThemeOverlayControllerExImpl) this.themeOverlayControllerExImpl.get()).isDelayHandleWallpaperColorInCurScreenOff) {
            KgdLogUtil.i(TAG, "return themeChanged as wallpaper color change in screen off");
        } else if (((OplusSysuiColorExtractorExImpl) this.sysuiColorExtractorExImpl.get()).getTriggeringColorsChanged()) {
            KgdLogUtil.i(TAG, "return themeChanged on wallpaper");
        } else {
            this.keyguardPlugin.sendCommand("onThemeChanged", null);
        }
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewAttached() {
        ViewBlurProxy.Companion.addBlurEnabledListener(this.scrimBlurEnabledListener);
        KeyguardStateController keyguardStateController = (KeyguardStateController) this.keyguardStateController.get();
        KeyguardStyleClockControllerImpl$faceBouncerFadeCallback$1 keyguardStyleClockControllerImpl$faceBouncerFadeCallback$1 = this.faceBouncerFadeCallback;
        KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) keyguardStateController;
        keyguardStateControllerImpl.getClass();
        keyguardStateControllerImpl.addCallback((KeyguardStateController.Callback) keyguardStyleClockControllerImpl$faceBouncerFadeCallback$1);
        SmoothTransitionController.Companion companion = SmoothTransitionController.Companion;
        companion.getInstance(this.context).registerSmoothTransitionCallback(this.keyguardStyleServiceCallback, true, true);
        ((KeyguardUpdateMonitor) this.keyguardUpdateMonitor.get()).registerCallback(this.keyguardUpdateMonitorCB);
        OplusKeyguardWatcher.Companion companion2 = OplusKeyguardWatcher.Companion;
        companion2.getInstance().addCallback(this.oplusKeyguardWatcherObserver);
        companion2.getInstance().getClass();
        ((OplusBiometricAuthController) this.oplusBiometricAuthControllerEx.get()).addVisibilityListener(this.fpVisibilityListener);
        this.wallpaperDeliveryController.registerWallpaperChangeCallback();
        ((OplusHdrUIController) this.oplusHdrUIController.get()).registerCallback(this.hdrEffectChangedCallback);
        AodData aodData = AodData.getInstance(this.context);
        AodData.IAodShowListener iAodShowListener = this.aodShowListener;
        if (!aodData.mAodShowListeners.contains(iAodShowListener)) {
            aodData.mAodShowListeners.add(iAodShowListener);
        }
        WallpaperChangeWatcher.getInstance().addCallback((WallpaperChangeWatcher.Observer) this.wallpaperChangeObserver);
        ObserverDispatcher.getInstance().registerObserver(Settings.Secure.getUriFor(OPLUS_CUSTOMIZE_SETTING_DARK_WALLPAPER), this.darkWallpaperObserver);
        AodUpdateReceiver.getInstance().addListener(this.aodUpdateReceiver);
        ((WakefulnessLifecycle) this.wakefulnessLifecycle.get()).addObserver(this.wakeUpObserver);
        ((DefaultKeyguardInSettingsObserver) this.defaultKeyguardInSettingsObserver.get()).addListener(this.defaultKeyguardInSettingsListener);
        com.oplusos.systemui.common.feature.FeatureOption.INSTANCE.getClass();
        if (com.oplusos.systemui.common.feature.FeatureOption.isLargeScreenFolding()) {
            SystemFoldModeObserver.Companion.getInstance().addListener(getFoldModeObserver());
        }
        BroadcastDispatcher broadcastDispatcher = this.broadcastDispatcher;
        KeyguardStyleClockControllerImpl$userSwitchReceiver$1 keyguardStyleClockControllerImpl$userSwitchReceiver$1 = this.userSwitchReceiver;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.USER_REMOVED");
        BroadcastDispatcher.registerReceiver$default(broadcastDispatcher, keyguardStyleClockControllerImpl$userSwitchReceiver$1, intentFilter, null, null, 0, 60);
        ((KeyguardStyleWidgetUIControllerImpl) this.keyguardStyleWidgetUIController.get()).onKeyguardStyleClockAttached();
        if (companion.getInstance(this.context).isSupportPanoramicAllDay) {
            AodEnableEnergySavingObserver.Companion companion3 = AodEnableEnergySavingObserver.Companion;
            companion3.getInstance().registerForUserSwitch(this.context, false);
            companion3.getInstance().addListener(this.aodEnableEnergySavingChangedListener);
        }
        ((ScreenLifecycle) Dependency.sDependency.getDependencyInner(ScreenLifecycle.class)).addObserver(this.screenObserver);
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewDetached() {
        ViewBlurProxy.Companion.removeBlurEnabledListener(this.scrimBlurEnabledListener);
        ((KeyguardStateControllerImpl) ((KeyguardStateController) this.keyguardStateController.get())).removeCallback(this.faceBouncerFadeCallback);
        clearFaceBouncerClockFade("detach");
        ((KeyguardUpdateMonitor) this.keyguardUpdateMonitor.get()).removeCallback(this.keyguardUpdateMonitorCB);
        OplusKeyguardWatcher.Companion.getInstance().removeCallback(this.oplusKeyguardWatcherObserver);
        ((OplusBiometricAuthController) this.oplusBiometricAuthControllerEx.get()).removeVisibilityListener(this.fpVisibilityListener);
        this.wallpaperDeliveryController.unregisterWallpaperChangeCallback();
        AodData aodData = AodData.getInstance(this.context);
        AodData.IAodShowListener iAodShowListener = this.aodShowListener;
        if (aodData.mAodShowListeners.contains(iAodShowListener)) {
            aodData.mAodShowListeners.remove(iAodShowListener);
        }
        WallpaperChangeWatcher.getInstance().removeCallback((WallpaperChangeWatcher.Observer) this.wallpaperChangeObserver);
        AodUpdateReceiver.getInstance().removeListener(this.aodUpdateReceiver);
        ObserverDispatcher.getInstance().unregisterObserver(this.darkWallpaperObserver);
        ((WakefulnessLifecycle) this.wakefulnessLifecycle.get()).removeObserver(this.wakeUpObserver);
        this.hdrOffscreenRefreshPending = false;
        unregisterHdrSdrRatioListener();
        ((DefaultKeyguardInSettingsObserver) this.defaultKeyguardInSettingsObserver.get()).removeListener(this.defaultKeyguardInSettingsListener);
        com.oplusos.systemui.common.feature.FeatureOption.INSTANCE.getClass();
        if (com.oplusos.systemui.common.feature.FeatureOption.isLargeScreenFolding()) {
            SystemFoldModeObserver.Companion.getInstance().removeListener(getFoldModeObserver());
        }
        this.broadcastDispatcher.unregisterReceiver(this.userSwitchReceiver);
        this.mainHandler.removeCallbacks(this.reapplyCurrentThemeRunnable);
        this.mainHandler.removeCallbacks(this.reapplyCurrentThemeAfterUnlockRunnable);
        this.reapplyCurrentThemeRetryCount = 0;
        this.pendingClockStyleDataVersion = null;
        unbindReapplyCurrentThemeService();
        ((KeyguardStyleWidgetUIControllerImpl) this.keyguardStyleWidgetUIController.get()).onKeyguardStyleClockDetached();
        if (SmoothTransitionController.Companion.getInstance(this.context).isSupportPanoramicAllDay) {
            AodEnableEnergySavingObserver.Companion companion = AodEnableEnergySavingObserver.Companion;
            companion.getInstance().unregister(this.context);
            companion.getInstance().removeListener(this.aodEnableEnergySavingChangedListener);
        }
        ((ScreenLifecycle) Dependency.sDependency.getDependencyInner(ScreenLifecycle.class)).removeObserver(this.screenObserver);
    }

    public final int pluginClockSize() {
        return this.clockSizeChangeWrapper.pluginClockSize(false);
    }

    public final void recordCurrentKeyguardClockStyleData() {
        KeyguardStyleClockConfigRecord.INSTANCE.recordKeyguardClockStyleData(this.keyguardPlugin.getStyleData());
        this.wallpaperDeliveryController.setLiveWallpaperBitmapFactoryObserver(((KeyguardUpdateMonitor) this.keyguardUpdateMonitor.get()).isKeyguardVisible$1());
    }

    public final void recordPersonalityData(String str) {
        KeyguardStyleClockConfigRecord.INSTANCE.recordPersonalityData(str, this.context, this.userFileManagerImpl, this.keyguardPlugin);
        setDeepSceneryMatrix();
    }

    public final void refreshAodTime() {
        boolean zIsWorkShopAod = AodData.getInstance(this.context).isWorkShopAod();
        boolean zIsPanoramicAod = AodData.getInstance(this.context).isPanoramicAod();
        OlockStateUtil$$ExternalSyntheticOutline0.m("refreshAodTime: isWorkShop=", ", isPanoramic=", TAG, zIsWorkShopAod, zIsPanoramicAod);
        if (zIsWorkShopAod || zIsPanoramicAod) {
            updateSystemClockTime(System.currentTimeMillis());
            this.clockPlugin.setTime(System.currentTimeMillis());
        }
    }

    public final void refreshClockExpectedHeight(Configuration configuration, String str, String str2) throws Resources.NotFoundException {
        boolean zAreEqual = Intrinsics.areEqual(this.lastConfigScreenHeightDp, configuration != null ? Integer.valueOf(configuration.screenHeightDp) : null);
        boolean zAreEqual2 = Intrinsics.areEqual(this.lastConfigSmallestScreenWidthDp, configuration != null ? Integer.valueOf(configuration.smallestScreenWidthDp) : null);
        boolean z = (Intrinsics.areEqual(str, str2) || Intrinsics.areEqual(buildFoldLayoutStyleSignature(str), buildFoldLayoutStyleSignature(str2))) ? false : true;
        if (!zAreEqual) {
            this.suppressClockExpectedState = getSuppressClockExpectedState() | 2;
            onClockExpectedHeightChange(this.lastestNotificationHeight, this.lastestKeyguardBottomPadding);
            this.lastConfigScreenHeightDp = configuration != null ? Integer.valueOf(configuration.screenHeightDp) : null;
            if (!((KeyguardUpdateMonitor) this.keyguardUpdateMonitor.get()).mKeyguardShowing) {
                this.needRefreshClockExpectedHeight = true;
            }
        }
        if (z) {
            this.suppressClockExpectedState = getSuppressClockExpectedState() | 1;
            if (!((KeyguardUpdateMonitor) this.keyguardUpdateMonitor.get()).mKeyguardShowing) {
                this.needRefreshClockExpectedHeight = true;
            }
        }
        if (zAreEqual2) {
            return;
        }
        this.lastConfigSmallestScreenWidthDp = configuration != null ? Integer.valueOf(configuration.smallestScreenWidthDp) : null;
        if (((KeyguardUpdateMonitor) this.keyguardUpdateMonitor.get()).mKeyguardShowing) {
            return;
        }
        this.needRefreshClockExpectedHeight = true;
    }

    public final void removeClockPluginLoadStateListener(ClockPluginLoadStateListener clockPluginLoadStateListener) {
        this.clockPluginLoadStateListeners.remove(clockPluginLoadStateListener);
    }

    public final void removeDeepSceneryImageView() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "KeyguardStyleClockController-->".concat("cancelDeepSceneryJob loadDeepSceneryJob: " + this.loadDeepSceneryJob));
        }
        Job job = this.loadDeepSceneryJob;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
        this.loadDeepSceneryJob = null;
        View view = this.clockPlugin.getView(4);
        FrameLayout frameLayout = view instanceof FrameLayout ? (FrameLayout) view : null;
        if (frameLayout == null) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "KeyguardStyleClockController-->removeDeepSceneryImageView: deepSceneryContainer is null");
                return;
            }
            return;
        }
        ImageView imageView = this.deepSceneryView;
        if (imageView == null || imageView.getParent() != frameLayout) {
            return;
        }
        frameLayout.removeView(imageView);
        this.clockPlugin.setWallpaperDepthSceneryHidden(true);
        this.deepSceneryView = null;
    }

    @Override // com.android.systemui.keyguard.clockstyle.IKeyguardStyleClockController
    public final void requestLiveClockMirrorRedraw() {
        this.clockPlugin.sendCommand("requestLiveClockMirrorRedraw", null);
    }

    public final void runOnMainThread(Runnable runnable) {
        if (Intrinsics.areEqual(Looper.myLooper(), this.mainHandler.getLooper())) {
            runnable.run();
        } else {
            this.mainHandler.post(runnable);
        }
    }

    public final void scaleViewParentWithType2(float f, float f2, float f3, int i) {
        View view = this.clockPlugin.getView(i);
        ViewParent parent = view != null ? view.getParent() : null;
        View view2 = parent instanceof View ? (View) parent : null;
        if (view2 != null) {
            ViewExtKt.scaleViewWithPivot2(view2, f, f2, f3);
        }
    }

    public final void scheduleReapplyCurrentThemeRetry(String str) {
        if (!shouldReapplyCurrentThemeNow()) {
            this.reapplyCurrentThemeRetryCount = 0;
            this.pendingClockStyleDataVersion = null;
            return;
        }
        int i = this.reapplyCurrentThemeRetryCount;
        if (i < 20) {
            this.reapplyCurrentThemeRetryCount = i + 1;
            this.mainHandler.removeCallbacks(this.reapplyCurrentThemeRunnable);
            this.mainHandler.postDelayed(this.reapplyCurrentThemeRunnable, 500L);
            return;
        }
        KgdLogUtil.w(TAG, "upgradeGraffitiTheme give up after " + i + " retries, reason=" + str);
        this.reapplyCurrentThemeRetryCount = 0;
        this.pendingClockStyleDataVersion = null;
    }

    public final void sendKeyguardStateCommands(int i) {
        boolean z = (i & 10) == 10;
        boolean z2 = (i & 18) == 18;
        boolean z3 = (i & 34) == 34;
        boolean z4 = (i & 66) == 66;
        this.clockPlugin.setPictorialAutoPlayEnable(z);
        this.clockPlugin.setFestivalWallpaperEnable(z4);
        this.keyguardPlugin.getWidgetPlugin().setPictorialAutoPlayEnable(z);
        this.keyguardPlugin.getWidgetPlugin().setFestivalWallpaperEnable(z4);
        this.keyguardPlugin.getWidgetPlugin().setSpecialModeNotSupportWidgets(z3);
        this.keyguardPlugin.setSuperPowerSaveEnable(z2);
    }

    public final void setCachedOneShotSessionActive(boolean z) {
        this.cachedOneShotSessionActive = z;
    }

    public final void setDeepSceneryBrightness() {
        boolean zIsNightMode = OplusDarkModeUtil.isNightMode(this.context);
        boolean z = MultiUserContentHelper.Companion.getSecureIntValue(this.context, OPLUS_CUSTOMIZE_SETTING_DARK_WALLPAPER, 0) == 1;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("setDeepSceneryBrightness: isNightMode=", "  mIsDarkWallPaperSettingsEnable=", "KeyguardStyleClockController-->", zIsNightMode, z));
        }
        if (!zIsNightMode || !z) {
            ImageView imageView = this.deepSceneryView;
            if (imageView != null) {
                imageView.clearColorFilter();
                return;
            }
            return;
        }
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setScale(0.76f, 0.76f, 0.76f, 1.0f);
        ImageView imageView2 = this.deepSceneryView;
        if (imageView2 != null) {
            imageView2.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
        }
    }

    public final void setDeepSceneryMatrix() {
        PersonalityData personalityData = KeyguardStyleClockConfigRecord.INSTANCE.getPersonalityData();
        if (personalityData != null) {
            int physicalWidth = this.context.getDisplay().getMode().getPhysicalWidth();
            int physicalHeight = this.context.getDisplay().getMode().getPhysicalHeight();
            DisplayMetrics displayMetrics = this.context.getResources().getDisplayMetrics();
            int i = displayMetrics.widthPixels;
            int i2 = displayMetrics.heightPixels;
            boolean z = (physicalWidth == i && physicalHeight == i2) ? false : true;
            if (z) {
                physicalWidth = i;
            }
            if (z) {
                physicalHeight = i2;
            }
            this.localMatrix = MatrixUtil.stringToMatrix(personalityData.getLockWallpaperMatrix(), physicalWidth, physicalHeight);
            this.otherMatrix = MatrixUtil.stringToMatrix(personalityData.getOtherLockWallpaperMatrix(), physicalWidth, physicalHeight);
        }
    }

    @Override // com.android.systemui.keyguard.clockstyle.IKeyguardStyleClockController
    public void setDualClockCityAndTimeZone(Bundle bundle) {
        this.clockPlugin.sendCommand("setDualClockCityAndTimeZone", bundle);
    }

    public final void setEngineImmersive(boolean z) {
        this.isEngineImmersive = z;
    }

    public final void setEngineImmsersiveState(boolean z) {
        this.isEngineImmersive = z;
        setKeyguardStyleClockVisibility(((StatusBarStateControllerImpl) this.statusBarStateControllerImpl.get()).getState(), ((KeyguardStateControllerImpl) ((KeyguardStateController) this.keyguardStateController.get())).mKeyguardFadingAway, z ? REASON_ERNTER_IMMERSIVE : REASON_EXIT_IMMERSIVE, false);
    }

    public final void setFpStateInCapsule(ILockScreenExtStateController.ExtStateEvent extStateEvent, int i) throws Resources.NotFoundException {
        boolean z = extStateEvent.getNewState() == 1 && i > 0 && ((OplusBiometricAuthController) this.oplusBiometricAuthControllerEx.get()).getFpType() == 3 && !((KeyguardStateControllerImpl) ((KeyguardStateController) this.keyguardStateController.get())).mCanDismissLockScreen;
        if (this.lastFpStateInCapsule != z) {
            sendExpectedClockHeight$default(this, z, 2, 4);
            this.lastFpStateInCapsule = z;
        }
    }

    public final void setKeyguardClockViewRootVisibility(int i, String str) {
        View view;
        OneShotSurfaceHelper surfaceHelper;
        OneShotSurfaceHelper surfaceHelper2;
        OneShotAnimController oneShotAnimControllerOrNull = getOneShotAnimControllerOrNull();
        if (oneShotAnimControllerOrNull != null && (surfaceHelper2 = oneShotAnimControllerOrNull.getSurfaceHelper()) != null) {
            surfaceHelper2.bindKeyguardShadeWindowView(getNotificationShadeWindowView());
        }
        if (oneShotAnimControllerOrNull == null || (surfaceHelper = oneShotAnimControllerOrNull.getSurfaceHelper()) == null || (view = surfaceHelper.refreshClockViewForMigration()) == null) {
            view = this.clockPlugin.getView(0);
        }
        if (oneShotAnimControllerOrNull != null && oneShotAnimControllerOrNull.isLockOrInterruptScene()) {
            if (view != null) {
                view.setVisibility(4);
            }
            KgdLogUtil.i(TAG, "setKeyguardClockViewRootVisibility INVISIBLE, reason:" + str + " & oneshot lock");
        } else if (oneShotAnimControllerOrNull == null || !oneShotAnimControllerOrNull.isUnlockOrInterruptScene()) {
            if (view != null) {
                view.clearAnimation();
            }
            if (view != null) {
                view.setVisibility(i);
            }
            KgdLogUtil.i(TAG, "setKeyguardClockViewRootVisibility " + i + ",else, reason:" + str);
            if (i == 0 && this.suppressDepthSceneryShowing && ((KeyguardUpdateMonitor) this.keyguardUpdateMonitor.get()).mKeyguardShowing) {
                setSuppressDepthSceneryShowing(false, "clockRootVisible:" + str, true);
            }
        } else {
            if (view != null) {
                view.setVisibility(0);
            }
            KgdLogUtil.i(TAG, "setKeyguardClockViewRootVisibility VISIBLE, reason:" + str + " & oneshot unlock");
        }
        checkStyleClockVisibility(str);
    }

    public final void setKeyguardStyleClockAlpha(String str, float f) {
        View view = this.clockPlugin.getView(0);
        View view2 = this.clockPlugin.getView(1);
        Float faceBouncerAlphaLimit = this.keyguardStyleClock.getFaceBouncerAlphaLimit();
        float fMin = faceBouncerAlphaLimit != null ? Math.min(f, faceBouncerAlphaLimit.floatValue()) : f;
        if (fMin <= 0.0f || !isInUnlockScreenOffTransition()) {
            this.suppressedClockAlpha = null;
        } else {
            this.suppressedClockAlpha = Float.valueOf(fMin);
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "KeyguardStyleClockController-->".concat("setKeyguardStyleClockAlpha suppress " + f + " to 0 in screen-off transition, reason=" + str));
            }
            fMin = 0.0f;
        }
        if (!Intrinsics.areEqual(fMin, view != null ? Float.valueOf(view.getAlpha()) : null) && ((fMin == 0.0f || fMin == 1.0f) && LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard"))) {
            MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m(str, "KeyguardStyleClockController-->", "SystemUi--Keyguard", MonoSpline$$ExternalSyntheticOutline0.m("setKeyguardStyleClockAlpha innerAlpha:", fMin, ", extraAlpha:", this.keyguardStyleClock.getExtraAlpha(), ", reason="));
        }
        if (view != null) {
            view.setAlpha(fMin);
        }
        this.keyguardStyleClock.setInnerAlpha(fMin);
        if (view2 != null) {
            view2.setAlpha(fMin);
        }
    }

    public final void setKeyguardStyleClockVisibility(int i, boolean z, String str, boolean z2) {
        if (this.isKeyguardOccluded && ((KeyguardUpdateMonitor) this.keyguardUpdateMonitor.get()).mDeviceInteractive) {
            SmoothTransitionController.Companion.getClass();
            if (!SmoothTransitionController.isGoingToSleep && !SmoothTransitionController.isDreaming) {
                this.keyguardStyleClock.setVisibility(4);
                setKeyguardStyleClockAlpha("occluded:" + str, 0.0f);
                KgdLogUtil.i(TAG, "setKeyguardStyleClockVisibility INVISIBLE, occluded, reason:" + str);
                checkStyleClockVisibility(str);
                return;
            }
        }
        boolean z3 = this.isEngineImmersive && ((OplusKeyguardClockViewModel.ClockSizeState) this.keyguardClockViewModel.getClockSizeStateFlow().getValue()).getClockSize() == ClockSize.IMMERSED;
        if (z2 || z3 || getAssociatedSignalHub().getSuperPowerSaveEnable()) {
            OneShotAnimController oneShotAnimControllerOrNull = getOneShotAnimControllerOrNull();
            if ((((oneShotAnimControllerOrNull == null || !oneShotAnimControllerOrNull.willSupportOneShotForUnlock()) && z) || i != 1) && (((Number) ((OplusLockscreenShadeTransitionControllerEx) this.lockscreenShadeTransitionControllerEx.get()).getLockscreenAnimFraction().getValue()).floatValue() <= 0.0f || i != 2)) {
                this.keyguardStyleClock.setVisibility(4);
                StringBuilder sb = new StringBuilder("setKeyguardStyleClockVisibility INVISIBLE,else,statusBarState=");
                sb.append(i);
                sb.append(", reason:");
                KeyguardVFXController$$ExternalSyntheticOutline0.m(sb, str, TAG);
            } else {
                this.keyguardStyleClock.setVisibility(0);
                StringBuilder sb2 = new StringBuilder("setKeyguardStyleClockVisibility VISIBLE,statusBarState=");
                sb2.append(i);
                sb2.append(", reason:");
                KeyguardVFXController$$ExternalSyntheticOutline0.m(sb2, str, TAG);
            }
        } else {
            this.keyguardStyleClock.setVisibility(4);
            KgdLogUtil.i(TAG, "setKeyguardStyleClockVisibility INVISIBLE, reason:" + str);
        }
        checkStyleClockVisibility(str);
    }

    public final void setKeyguardStyleForegroundScale(float f) {
        PersonalityData personalityData = KeyguardStyleClockConfigRecord.INSTANCE.getPersonalityData();
        boolean z = personalityData != null && personalityData.getDeepSceneryState() == 2;
        float f2 = z ? 1.0f : f;
        boolean z2 = f == 1.0f || f == 1.1f || f2 == 1.0f || f2 == 1.1f;
        KeyguardStyleClockControllerImpl$$ExternalSyntheticLambda1 keyguardStyleClockControllerImpl$$ExternalSyntheticLambda1 = new KeyguardStyleClockControllerImpl$$ExternalSyntheticLambda1();
        keyguardStyleClockControllerImpl$$ExternalSyntheticLambda1.f$0 = f;
        keyguardStyleClockControllerImpl$$ExternalSyntheticLambda1.f$1 = f2;
        keyguardStyleClockControllerImpl$$ExternalSyntheticLambda1.f$2 = z;
        VarHandle.storeStoreFence();
        KgdLogUtil.d$default(TAG, "KeyguardStyleForegroundScale", 0, z2, keyguardStyleClockControllerImpl$$ExternalSyntheticLambda1, 4);
        View view = this.clockPlugin.getView(4);
        if (view != null) {
            view.setScaleX(f2);
            view.setScaleY(f2);
        }
        View view2 = this.clockPlugin.getView(6);
        if (view2 != null) {
            view2.setScaleX(f2);
            view2.setScaleY(f2);
        }
    }

    @Override // com.android.systemui.keyguard.clockstyle.IKeyguardStyleClockController
    public void setKeyguardStyleForegroundTranslationY(float f) {
        View view = this.clockPlugin.getView(4);
        if (view != null) {
            view.setTranslationY(f);
        }
        View view2 = this.clockPlugin.getView(6);
        if (view2 != null) {
            view2.setTranslationY(f);
        }
    }

    public final void setLiveWallpaperBlurRadius(int i) {
        this.wallpaperDeliveryController.setLiveWallpaperBlurRadius(i);
    }

    public final void setMaterialBitmapToClock(Bitmap bitmap, boolean z) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "KeyguardStyleClockController-->setMaterialBitmapToClock");
        }
        Bundle bundle = new Bundle();
        bundle.putParcelable(MATERIAL_BITMAP_KEY, bitmap);
        bundle.putBoolean(MATERIAL_SCALEABLE_KEY, z);
        this.clockPlugin.sendCommand(SET_MATERIAL_BITMAP, bundle);
    }

    public final void setOneShotAnimStateForWeather(int i) {
        if ((i != 11 || ((KeyguardUpdateMonitor) this.keyguardUpdateMonitor.get()).mKeyguardShowing) && this.oneShotAnimStateForWeather != i) {
            this.oneShotAnimStateForWeather = i;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                KeyguardSettingProvider$$ExternalSyntheticOutline0.m("setOneShotAnimStateForWeather state=", i != 0 ? i != 1 ? i != 10 ? i != 11 ? "UNKNOW" : "WEATHER_CLOCK_SHOW_ALPHA_TRANSITION" : "WEATHER_CLOCK_SHOW_IMMEDIATELY" : "WEATHER_CLOCK_HIDE_ONESHOT" : "WEATHER_CLOCK_HIDE_NORMAL", "KeyguardStyleClockController-->", "SystemUi--Keyguard");
            }
            Bundle bundle = new Bundle();
            bundle.putInt(SET_ONE_SHOT_ANIM_STATE_FOR_WEATHER, i);
            onCall(SET_ONE_SHOT_ANIM_STATE_FOR_WEATHER, bundle);
        }
    }

    public final void setOneshotHandleTouchDown(MotionEvent motionEvent) {
        if (isOneshotAnim()) {
            boolean z = ((OplusKeyguardBottomAreaController) this.bottomAreaControllerLazy.get()).getIconAtPosition(motionEvent.getX(), motionEvent.getY()) != null;
            Bundle bundle = new Bundle();
            bundle.putBoolean(VALID, !z);
            bundle.putBoolean("isCacheCommand", false);
            onCall(SET_ONE_SHOT_HAND_TOUCH_DOWN, bundle);
        }
    }

    public final void setOneshotHandleTouchUp(boolean z, float f, String str) {
        Bundle bundle = new Bundle();
        bundle.putBoolean(EXPAND, z);
        bundle.putFloat(VEL, f);
        bundle.putString("reason", str);
        bundle.putBoolean("isOneShotAnim", isOneshotAnim());
        bundle.putBoolean("isCacheCommand", false);
        if (!z) {
            this.isSwipeUnlock = true;
        }
        onCall(SET_ONE_SHOT_HAND_TOUCH_UP, bundle);
        if (isOneshotAnim()) {
            dagger.Lazy lazy = this.oplusWallpaperAnimControllerImpl;
            if (z) {
                ((OplusWallpaperAnimControllerImpl) lazy.get()).onResetOneshotHandleUnlockProgress();
            } else {
                ((OplusWallpaperAnimControllerImpl) lazy.get()).selectWalllpaperUnlockStart();
            }
        }
    }

    public final void setPanelExpandFraction(float f) {
        if (isOneshotAnim()) {
            this.oneShotProgressBundle.putFloat("oneShotProgress", f);
            this.oneShotProgressBundle.putBoolean("isCacheCommand", false);
            onCall(SET_ONE_SHOT_HANDLE_PROGRESS, this.oneShotProgressBundle);
        }
    }

    public final void setSuppressDepthSceneryShowing(boolean z, String str, boolean z2) {
        String displayedPackageName = this.keyguardPlugin.getStyleDescriptor().getDisplayedPackageName();
        if (!Intrinsics.areEqual(displayedPackageName, "com.oplus.keyguard.clock.digital")) {
            StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("setSuppressDepthSceneryShowing skip, displayedPackageName=", displayedPackageName, ", suppress=", z, ", reason=");
            sbM.append(str);
            sbM.append(", applyLocalAlpha=");
            sbM.append(z2);
            KgdLogUtil.i(TAG, sbM.toString());
            return;
        }
        OplusChargeAnimController$$ExternalSyntheticOutline0.m(TAG, AuthenticationResultModel$$ExternalSyntheticOutline0.m("setSuppressDepthSceneryShowing: suppress=", ", reason=", str, z, ", applyLocalAlpha="), z2);
        boolean z3 = this.suppressDepthSceneryShowing != z;
        this.suppressDepthSceneryShowing = z;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$changed = z3;
        anonymousClass1.$suppress = z;
        anonymousClass1.$applyLocalAlpha = z2;
        anonymousClass1.$reason = str;
        VarHandle.storeStoreFence();
        runOnMainThread(anonymousClass1);
    }

    public final void setSwipeUnlock(boolean z) {
        this.isSwipeUnlock = z;
    }

    public final boolean shouldBitmapInLocalOrientation() {
        PersonalityData personalityData = KeyguardStyleClockConfigRecord.INSTANCE.getPersonalityData();
        if (personalityData == null) {
            return false;
        }
        boolean z = personalityData.getCurScreenState() == 1;
        boolean z2 = this.context.getResources().getConfiguration().orientation == 1;
        return (z && z2) || !(z || z2);
    }

    public final boolean shouldReapplyCurrentThemeNow() {
        int currentUser = KeyguardUpdateMonitor.getCurrentUser();
        return !this.lockPatternUtils.isSecure(currentUser) || ((KeyguardUpdateMonitor) this.keyguardUpdateMonitor.get()).mUserManager.isUserUnlocked(currentUser);
    }

    public final int toPluginUiState(int i) {
        if (((DefaultKeyguardInSettingsObserver) this.defaultKeyguardInSettingsObserver.get()).isDefaultKeyguard) {
            return i;
        }
        return 2;
    }

    public final void unbindReapplyCurrentThemeService() {
        Object objM10817constructorimpl;
        if (this.reapplyCurrentThemeBound) {
            try {
                this.context.unbindService(this.reapplyCurrentThemeConnection);
                objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
            if (thM10818exceptionOrNullimpl != null) {
                KgdLogUtil.w(TAG, "unbindReapplyCurrentThemeService failed: " + thM10818exceptionOrNullimpl);
            }
            this.reapplyCurrentThemeBound = false;
        }
    }

    public final void unregisterHdrSdrRatioListener() {
        if (this.hdrSdrRatioListenerRegistered) {
            try {
                this.context.getDisplay().unregisterHdrSdrRatioChangedListener(this.hdrSdrRatioChangedListener);
                this.hdrSdrRatioListenerRegistered = false;
            } catch (IllegalStateException e) {
                KgdLogUtil.w(TAG, "unregisterHdrSdrRatioListener: " + e.getMessage());
            }
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "KeyguardStyleClockController-->unregisterHdrSdrRatioListener");
            }
        }
    }

    public final boolean updateDynamicMixColorState() {
        boolean enabled = this.wallpaperDeliveryController.shouldEnableLiveWallpaperMixColor(null).getEnabled();
        if (this.lastDynamicMixColorState != enabled) {
            this.lastDynamicMixColorState = enabled;
            ClockPlugin clockPlugin = this.clockPlugin;
            Bundle bundle = new Bundle();
            bundle.putBoolean("dynamicMixColorEnable", enabled);
            clockPlugin.sendCommand("onDynamicMixColorStateChanged", bundle);
        }
        return enabled;
    }

    public final void updateSystemClockTime(long j) {
        KeyguardStyleClockStateController.Companion.getInstance().updateSystemClockTime();
        KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
        RunnableC20641 runnableC20641 = new RunnableC20641();
        runnableC20641.this$0 = this;
        runnableC20641.$time = j;
        VarHandle.storeStoreFence();
        companion.runOnWorkThread(runnableC20641);
    }

    @Override // com.android.systemui.keyguard.clockstyle.IKeyguardStyleClockController
    public final void upgradeGraffitiThemeIfNeeded() {
        Object objM10817constructorimpl;
        String configName = getConfigName();
        String strShouldUpgradeGraffitiTheme = GraffitiThemeReapplyHelper.INSTANCE.shouldUpgradeGraffitiTheme(configName, this.context, this.userFileManagerImpl, KeyguardUpdateMonitor.getCurrentUser());
        if (strShouldUpgradeGraffitiTheme == null || this.reapplyCurrentThemeBound || this.pendingClockStyleDataVersion != null) {
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("upgradeGraffitiThemeIfNeeded: start bind, configPkg=", configName, ", targetVersion=", strShouldUpgradeGraffitiTheme, "KeyguardStyleClockController-->"));
        }
        this.pendingClockStyleDataVersion = strShouldUpgradeGraffitiTheme;
        Intent intentM = UtilsKt$$ExternalSyntheticOutline0.m(INSPIRATION_THEME_APPLY_ACTION, WALLPAPER_PACKAGE_NAME);
        if (this.context.getPackageManager().resolveService(intentM, 0) == null) {
            KgdLogUtil.w(TAG, "bindWallpapersThemeApplyService: service not found");
            this.pendingClockStyleDataVersion = null;
            scheduleReapplyCurrentThemeRetry("service not ready");
            return;
        }
        try {
            if (this.context.bindService(intentM, this.reapplyCurrentThemeConnection, 1)) {
                this.reapplyCurrentThemeBound = true;
                this.reapplyCurrentThemeRetryCount = 0;
            } else {
                KgdLogUtil.w(TAG, "bindWallpapersThemeApplyService bindService returned false");
                this.pendingClockStyleDataVersion = null;
                scheduleReapplyCurrentThemeRetry("bind service failed");
            }
            objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            KeyguardVFXController$$ExternalSyntheticOutline0.m("bindWallpapersThemeApplyService bindService failed: ", TAG, thM10818exceptionOrNullimpl);
            this.pendingClockStyleDataVersion = null;
            scheduleReapplyCurrentThemeRetry("bind service failed");
        }
    }
}
