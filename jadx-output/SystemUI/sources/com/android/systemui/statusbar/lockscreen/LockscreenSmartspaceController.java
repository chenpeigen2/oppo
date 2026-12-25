package com.android.systemui.statusbar.lockscreen;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.app.WallpaperColors;
import android.app.smartspace.SmartspaceConfig;
import android.app.smartspace.SmartspaceManager;
import android.app.smartspace.SmartspaceSession;
import android.app.smartspace.SmartspaceTarget;
import android.app.smartspace.SmartspaceTargetEvent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.UserInfo;
import android.database.ContentObserver;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Handler;
import android.os.UserHandle;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.View;
import com.android.internal.colorextraction.ColorExtractor;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.settingslib.Utils;
import com.android.systemui.Dumpable;
import com.android.systemui.R;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.colorextraction.SysuiColorExtractor;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.flags.Flags;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.BcSmartspaceConfigPlugin;
import com.android.systemui.plugins.BcSmartspaceDataPlugin;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.recordissue.IssueRecordingState;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.shared.regionsampling.RegionSampler;
import com.android.systemui.smartspace.ui.binder.SmartspaceViewBinder;
import com.android.systemui.smartspace.ui.viewmodel.SmartspaceViewModel;
import com.android.systemui.statusbar.phone.KeyguardBypassController;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.DeviceProvisionedController;
import com.android.systemui.statusbar.policy.DeviceProvisionedControllerImpl;
import com.android.systemui.util.DumpUtilsKt;
import com.android.systemui.util.concurrency.Execution;
import com.android.systemui.util.concurrency.ExecutionImpl;
import com.android.systemui.util.settings.SecureSettings;
import com.android.systemui.util.time.SystemClock;
import com.oplus.ocs.icdf.utils.a$$ExternalSyntheticBUOutline0;
import com.oplus.systemui.statusbar.lockscreen.OplusLockscreenSmartspaceControllerEx;
import com.oplus.systemui.statusbar.lockscreen.OplusLockscreenSmartspaceControllerExImpl;
import dagger.Lazy;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Collection;
import java.util.Deque;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class LockscreenSmartspaceController implements Dumpable {
    public static final Companion Companion = new Companion();
    private static final String TAG = "LockscreenSmartspaceController";
    private final ActivityStarter activityStarter;
    private final Executor bgExecutor;
    private final Handler bgHandler;
    private final KeyguardBypassController bypassController;
    private final LockscreenSmartspaceController$bypassStateChangedListener$1 bypassStateChangedListener;
    private final LockscreenSmartspaceController$configChangeListener$1 configChangeListener;
    private final BcSmartspaceConfigPlugin configPlugin;
    private final ConfigurationController configurationController;
    private final Context context;
    private Set<BcSmartspaceDataPlugin.SmartspaceTargetListener> dataListeners;
    private final BcSmartspaceDataPlugin datePlugin;
    private final DeviceProvisionedController deviceProvisionedController;
    private final LockscreenSmartspaceController$deviceProvisionedListener$1 deviceProvisionedListener;
    private final Execution execution;
    private final FalsingManager falsingManager;
    private final Handler handler;
    public final boolean isEnabled;
    private final KeyguardUpdateMonitor keyguardUpdateMonitor;
    private final Lazy lockscreenSmartspaceControllerEx;
    private UserHandle managedUserHandle;
    private SmartspaceTarget mediaTarget;
    private final ColorExtractor.OnColorsChangedListener onColorsChangedListener;
    private final BcSmartspaceDataPlugin plugin;
    private final Deque<List<SmartspaceTarget>> recentSmartspaceData;
    private final Function0 refreshInvoker;
    private Map<BcSmartspaceDataPlugin.SmartspaceView, RegionSampler> regionSamplers;
    public final boolean regionSamplingEnabled;
    private final SecureSettings secureSettings;
    private SmartspaceSession session;
    private final SmartspaceSession.OnTargetsAvailableListener sessionListener;
    private final LockscreenSmartspaceController$settingsObserver$1 settingsObserver;
    public boolean showMediaControls;
    public boolean showNotifications;
    public boolean showSensitiveContentForCurrentUser;
    public boolean showSensitiveContentForManagedUser;
    private final SmartspaceViewModel.Factory smartspaceViewModelFactory;
    private Set<BcSmartspaceDataPlugin.SmartspaceView> smartspaceViews;
    private View.OnAttachStateChangeListener stateChangeListener;
    private final StatusBarStateController statusBarStateController;
    private final LockscreenSmartspaceController$statusBarStateListener$1 statusBarStateListener;
    private SmartspaceTarget storedMediaTarget;
    public boolean suppressDisconnects;
    private final SystemClock systemClock;
    private final SysuiColorExtractor sysuiColorExtractor;
    private final Executor uiExecutor;
    private SmartspaceManager userSmartspaceManager;
    private final UserTracker userTracker;
    private final LockscreenSmartspaceController$userTrackerCallback$1 userTrackerCallback;
    private final BcSmartspaceDataPlugin weatherPlugin;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class SmartspaceTimeChangedDelegate implements BcSmartspaceDataPlugin.TimeChangedDelegate {
        private final KeyguardUpdateMonitor keyguardUpdateMonitor;
        private KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback;

        public SmartspaceTimeChangedDelegate(KeyguardUpdateMonitor keyguardUpdateMonitor) {
            this.keyguardUpdateMonitor = keyguardUpdateMonitor;
        }

        @Override // com.android.systemui.plugins.BcSmartspaceDataPlugin.TimeChangedDelegate
        public void register(Runnable runnable) {
            if (this.keyguardUpdateMonitorCallback != null) {
                unregister();
            }
            LockscreenSmartspaceController$SmartspaceTimeChangedDelegate$register$1 lockscreenSmartspaceController$SmartspaceTimeChangedDelegate$register$1 = new LockscreenSmartspaceController$SmartspaceTimeChangedDelegate$register$1();
            lockscreenSmartspaceController$SmartspaceTimeChangedDelegate$register$1.$callback = runnable;
            VarHandle.storeStoreFence();
            this.keyguardUpdateMonitorCallback = lockscreenSmartspaceController$SmartspaceTimeChangedDelegate$register$1;
            this.keyguardUpdateMonitor.registerCallback(lockscreenSmartspaceController$SmartspaceTimeChangedDelegate$register$1);
            runnable.run();
        }

        @Override // com.android.systemui.plugins.BcSmartspaceDataPlugin.TimeChangedDelegate
        public final void unregister() {
            this.keyguardUpdateMonitor.removeCallback(this.keyguardUpdateMonitorCallback);
            this.keyguardUpdateMonitorCallback = null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.lockscreen.LockscreenSmartspaceController$buildView$2, reason: invalid class name */
    public final class AnonymousClass2 implements BcSmartspaceDataPlugin.IntentStarter, BcSmartspaceDataPlugin.SmartspaceEventDispatcher {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ LockscreenSmartspaceController this$0;

        public /* synthetic */ AnonymousClass2(int i) {
            this.$r8$classId = i;
        }

        @Override // com.android.systemui.plugins.BcSmartspaceDataPlugin.SmartspaceEventDispatcher
        public void notifySmartspaceEvent(SmartspaceTargetEvent smartspaceTargetEvent) {
            switch (this.$r8$classId) {
                case 1:
                    LockscreenSmartspaceController lockscreenSmartspaceController = this.this$0;
                    smartspaceTargetEvent.getClass();
                    LockscreenSmartspaceController.access$notifySmartspaceEvent(lockscreenSmartspaceController, smartspaceTargetEvent);
                    break;
                case 2:
                    LockscreenSmartspaceController lockscreenSmartspaceController2 = this.this$0;
                    smartspaceTargetEvent.getClass();
                    LockscreenSmartspaceController.access$notifySmartspaceEvent(lockscreenSmartspaceController2, smartspaceTargetEvent);
                    break;
                default:
                    LockscreenSmartspaceController lockscreenSmartspaceController3 = this.this$0;
                    smartspaceTargetEvent.getClass();
                    LockscreenSmartspaceController.access$notifySmartspaceEvent(lockscreenSmartspaceController3, smartspaceTargetEvent);
                    break;
            }
        }

        @Override // com.android.systemui.plugins.BcSmartspaceDataPlugin.IntentStarter
        public void startIntent(View view, Intent intent, boolean z) {
            LockscreenSmartspaceController lockscreenSmartspaceController = this.this$0;
            if (z) {
                lockscreenSmartspaceController.activityStarter.startActivity(intent, true, (ActivityTransitionAnimator.Controller) null, true);
            } else {
                lockscreenSmartspaceController.activityStarter.postStartActivityDismissingKeyguard(intent, 0);
            }
        }

        @Override // com.android.systemui.plugins.BcSmartspaceDataPlugin.IntentStarter
        public void startPendingIntent(View view, PendingIntent pendingIntent, boolean z) throws PendingIntent.CanceledException {
            if (z) {
                pendingIntent.send(ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(1).toBundle());
            } else {
                this.this$0.activityStarter.postStartActivityDismissingKeyguard(pendingIntent);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r3v6, types: [com.android.systemui.statusbar.lockscreen.LockscreenSmartspaceController$settingsObserver$1] */
    public LockscreenSmartspaceController(Context context, FeatureFlags featureFlags, ActivityStarter activityStarter, FalsingManager falsingManager, SystemClock systemClock, SecureSettings secureSettings, UserTracker userTracker, SysuiColorExtractor sysuiColorExtractor, ConfigurationController configurationController, StatusBarStateController statusBarStateController, DeviceProvisionedController deviceProvisionedController, KeyguardBypassController keyguardBypassController, KeyguardUpdateMonitor keyguardUpdateMonitor, SmartspaceViewModel.Factory factory, DumpManager dumpManager, Execution execution, Executor executor, Executor executor2, final Handler handler, Handler handler2, Optional<BcSmartspaceDataPlugin> optional, Optional<BcSmartspaceDataPlugin> optional2, Optional<BcSmartspaceDataPlugin> optional3, Optional<BcSmartspaceConfigPlugin> optional4, Lazy lazy) {
        this.context = context;
        this.activityStarter = activityStarter;
        this.falsingManager = falsingManager;
        this.systemClock = systemClock;
        this.secureSettings = secureSettings;
        this.userTracker = userTracker;
        this.sysuiColorExtractor = sysuiColorExtractor;
        this.configurationController = configurationController;
        this.statusBarStateController = statusBarStateController;
        this.deviceProvisionedController = deviceProvisionedController;
        this.bypassController = keyguardBypassController;
        this.keyguardUpdateMonitor = keyguardUpdateMonitor;
        this.smartspaceViewModelFactory = factory;
        this.execution = execution;
        this.uiExecutor = executor;
        this.bgExecutor = executor2;
        this.handler = handler;
        this.bgHandler = handler2;
        this.lockscreenSmartspaceControllerEx = lazy;
        this.datePlugin = optional.orElse(null);
        this.weatherPlugin = optional2.orElse(null);
        BcSmartspaceDataPlugin bcSmartspaceDataPluginOrElse = optional3.orElse(null);
        this.plugin = bcSmartspaceDataPluginOrElse;
        this.configPlugin = optional4.orElse(null);
        this.recentSmartspaceData = new LinkedList();
        this.smartspaceViews = new LinkedHashSet();
        this.regionSamplers = new LinkedHashMap();
        this.dataListeners = new LinkedHashSet();
        this.regionSamplingEnabled = featureFlags.isEnabled(Flags.INSTANCE.getREGION_SAMPLING());
        LockscreenSmartspaceController$$ExternalSyntheticLambda0 lockscreenSmartspaceController$$ExternalSyntheticLambda0 = new LockscreenSmartspaceController$$ExternalSyntheticLambda0(0);
        lockscreenSmartspaceController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.refreshInvoker = lockscreenSmartspaceController$$ExternalSyntheticLambda0;
        LockscreenSmartspaceController$stateChangeListener$1 lockscreenSmartspaceController$stateChangeListener$1 = new LockscreenSmartspaceController$stateChangeListener$1();
        lockscreenSmartspaceController$stateChangeListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.stateChangeListener = lockscreenSmartspaceController$stateChangeListener$1;
        LockscreenSmartspaceController$sessionListener$1 lockscreenSmartspaceController$sessionListener$1 = new LockscreenSmartspaceController$sessionListener$1();
        lockscreenSmartspaceController$sessionListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.sessionListener = lockscreenSmartspaceController$sessionListener$1;
        LockscreenSmartspaceController$userTrackerCallback$1 lockscreenSmartspaceController$userTrackerCallback$1 = new LockscreenSmartspaceController$userTrackerCallback$1();
        lockscreenSmartspaceController$userTrackerCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.userTrackerCallback = lockscreenSmartspaceController$userTrackerCallback$1;
        this.settingsObserver = new ContentObserver(handler) { // from class: com.android.systemui.statusbar.lockscreen.LockscreenSmartspaceController$settingsObserver$1
            @Override // android.database.ContentObserver
            public final void onChange(boolean z, Uri uri) {
                ((ExecutionImpl) this.this$0.execution).assertIsMainThread();
                if (this.this$0.getSession() == null) {
                    return;
                }
                this.this$0.reloadSmartspace();
            }
        };
        LockscreenSmartspaceController$configChangeListener$1 lockscreenSmartspaceController$configChangeListener$1 = new LockscreenSmartspaceController$configChangeListener$1();
        lockscreenSmartspaceController$configChangeListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.configChangeListener = lockscreenSmartspaceController$configChangeListener$1;
        LockscreenSmartspaceController$statusBarStateListener$1 lockscreenSmartspaceController$statusBarStateListener$1 = new LockscreenSmartspaceController$statusBarStateListener$1();
        lockscreenSmartspaceController$statusBarStateListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.statusBarStateListener = lockscreenSmartspaceController$statusBarStateListener$1;
        LockscreenSmartspaceController$deviceProvisionedListener$1 lockscreenSmartspaceController$deviceProvisionedListener$1 = new LockscreenSmartspaceController$deviceProvisionedListener$1();
        lockscreenSmartspaceController$deviceProvisionedListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.deviceProvisionedListener = lockscreenSmartspaceController$deviceProvisionedListener$1;
        LockscreenSmartspaceController$bypassStateChangedListener$1 lockscreenSmartspaceController$bypassStateChangedListener$1 = new LockscreenSmartspaceController$bypassStateChangedListener$1();
        lockscreenSmartspaceController$bypassStateChangedListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.bypassStateChangedListener = lockscreenSmartspaceController$bypassStateChangedListener$1;
        LockscreenSmartspaceController$onColorsChangedListener$1 lockscreenSmartspaceController$onColorsChangedListener$1 = new LockscreenSmartspaceController$onColorsChangedListener$1();
        lockscreenSmartspaceController$onColorsChangedListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.onColorsChangedListener = lockscreenSmartspaceController$onColorsChangedListener$1;
        ((OplusLockscreenSmartspaceControllerEx) lazy.get()).init(this);
        DeviceProvisionedControllerImpl deviceProvisionedControllerImpl = (DeviceProvisionedControllerImpl) deviceProvisionedController;
        deviceProvisionedControllerImpl.getClass();
        deviceProvisionedControllerImpl.addCallback((DeviceProvisionedController.DeviceProvisionedListener) lockscreenSmartspaceController$deviceProvisionedListener$1);
        dumpManager.registerDumpable(this);
        this.isEnabled = bcSmartspaceDataPluginOrElse != null;
    }

    public static final boolean access$filterSmartspaceTarget(LockscreenSmartspaceController lockscreenSmartspaceController, SmartspaceTarget smartspaceTarget) {
        if (smartspaceTarget.getFeatureType() == 1) {
            return false;
        }
        if (lockscreenSmartspaceController.getShowNotifications()) {
            UserHandle userHandle = smartspaceTarget.getUserHandle();
            if (Intrinsics.areEqual(userHandle, lockscreenSmartspaceController.userTracker.getUserHandle())) {
                if (smartspaceTarget.isSensitive() && !lockscreenSmartspaceController.getShowSensitiveContentForCurrentUser()) {
                    return false;
                }
            } else {
                if (!Intrinsics.areEqual(userHandle, lockscreenSmartspaceController.getManagedUserHandle()) || lockscreenSmartspaceController.userTracker.getUserHandle().getIdentifier() != 0) {
                    return false;
                }
                if (smartspaceTarget.isSensitive() && !lockscreenSmartspaceController.getShowSensitiveContentForManagedUser()) {
                    return false;
                }
            }
        } else if (smartspaceTarget.getFeatureType() != 1) {
            return false;
        }
        return true;
    }

    public static final void access$initializeTextColors(LockscreenSmartspaceController lockscreenSmartspaceController, RegionSampler regionSampler) {
        int colorAttrDefaultColor = Utils.getColorAttrDefaultColor(R.attr.wallpaperTextColor, 0, new ContextThemeWrapper(lockscreenSmartspaceController.context, R.style.Theme_SystemUI_LightWallpaper));
        regionSampler.lightForegroundColor = Utils.getColorAttrDefaultColor(R.attr.wallpaperTextColor, 0, new ContextThemeWrapper(lockscreenSmartspaceController.context, R.style.Theme_SystemUI));
        regionSampler.darkForegroundColor = colorAttrDefaultColor;
    }

    public static final void access$notifySmartspaceEvent(LockscreenSmartspaceController lockscreenSmartspaceController, SmartspaceTargetEvent smartspaceTargetEvent) {
        Log.d(TAG, "notifySmartspaceEvent: " + smartspaceTargetEvent);
        SmartspaceSession session = lockscreenSmartspaceController.getSession();
        if (session != null) {
            session.notifySmartspaceEvent(smartspaceTargetEvent);
        }
    }

    public static final void access$updateBackgroundColorFromWallpaper(LockscreenSmartspaceController lockscreenSmartspaceController) {
        WallpaperColors wallpaperColors = lockscreenSmartspaceController.sysuiColorExtractor.getWallpaperColors(2);
        if (wallpaperColors == null) {
            return;
        }
        Iterator<T> it = lockscreenSmartspaceController.smartspaceViews.iterator();
        while (it.hasNext()) {
            ((BcSmartspaceDataPlugin.SmartspaceView) it.next()).setHighContrastBackgroundColor(wallpaperColors.getColorHints());
        }
    }

    public static final void access$updateTextColorFromWallpaper(LockscreenSmartspaceController lockscreenSmartspaceController) {
        if (lockscreenSmartspaceController.regionSamplingEnabled && !lockscreenSmartspaceController.regionSamplers.isEmpty()) {
            lockscreenSmartspaceController.updateTextColorFromRegionSampler();
            return;
        }
        int colorAttrDefaultColor = Utils.getColorAttrDefaultColor(R.attr.wallpaperTextColor, 0, lockscreenSmartspaceController.context);
        Iterator<T> it = lockscreenSmartspaceController.smartspaceViews.iterator();
        while (it.hasNext()) {
            ((BcSmartspaceDataPlugin.SmartspaceView) it.next()).setPrimaryTextColor(colorAttrDefaultColor);
        }
    }

    public static /* synthetic */ void getSmartspaceViews$annotations() {
    }

    public final void addListener(BcSmartspaceDataPlugin.SmartspaceTargetListener smartspaceTargetListener) {
        ((ExecutionImpl) this.execution).assertIsMainThread();
        BcSmartspaceDataPlugin bcSmartspaceDataPlugin = this.plugin;
        if (bcSmartspaceDataPlugin != null) {
            bcSmartspaceDataPlugin.registerListener(smartspaceTargetListener);
        }
    }

    public final View buildAndConnectDateView(Context context, boolean z) {
        ((ExecutionImpl) this.execution).assertIsMainThread();
        if (!this.isEnabled) {
            a$$ExternalSyntheticBUOutline0.m("Cannot build view when not enabled");
            return null;
        }
        View viewBuildView = buildView(SmartspaceViewModel.SURFACE_DATE_VIEW, context, this.datePlugin, null, z);
        connectSession();
        return viewBuildView;
    }

    public final View buildAndConnectView(Context context) {
        ((ExecutionImpl) this.execution).assertIsMainThread();
        if (!this.isEnabled) {
            a$$ExternalSyntheticBUOutline0.m("Cannot build view when not enabled");
            return null;
        }
        View viewBuildView = buildView(SmartspaceViewModel.SURFACE_GENERAL_VIEW, context, this.plugin, this.configPlugin, false);
        connectSession();
        return viewBuildView;
    }

    public final View buildAndConnectWeatherView(Context context, boolean z) {
        ((ExecutionImpl) this.execution).assertIsMainThread();
        if (!this.isEnabled) {
            a$$ExternalSyntheticBUOutline0.m("Cannot build view when not enabled");
            return null;
        }
        View viewBuildView = buildView(SmartspaceViewModel.SURFACE_WEATHER_VIEW, context, this.weatherPlugin, null, z);
        connectSession();
        return viewBuildView;
    }

    public final View buildView(String str, Context context, BcSmartspaceDataPlugin bcSmartspaceDataPlugin, BcSmartspaceConfigPlugin bcSmartspaceConfigPlugin, boolean z) {
        if (bcSmartspaceDataPlugin == null) {
            return null;
        }
        if (context == null) {
            context = this.context;
        }
        BcSmartspaceDataPlugin.SmartspaceView largeClockView = z ? bcSmartspaceDataPlugin.getLargeClockView(context) : bcSmartspaceDataPlugin.getView(context);
        if (bcSmartspaceConfigPlugin != null) {
            largeClockView.registerConfigProvider(bcSmartspaceConfigPlugin);
        }
        largeClockView.setBgHandler(this.bgHandler);
        largeClockView.setUiSurface("lockscreen");
        largeClockView.setTimeChangedDelegate(new SmartspaceTimeChangedDelegate(this.keyguardUpdateMonitor));
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(0);
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        bcSmartspaceDataPlugin.setIntentStarter(anonymousClass2);
        largeClockView.registerDataProvider(bcSmartspaceDataPlugin);
        largeClockView.setFalsingManager(this.falsingManager);
        largeClockView.setKeyguardBypassEnabled(this.bypassController.getBypassEnabled());
        View view = (View) largeClockView;
        view.setTag(R.id.tag_smartspace_view, new Object());
        view.addOnAttachStateChangeListener(this.stateChangeListener);
        SmartspaceViewBinder.INSTANCE.bind(largeClockView, this.refreshInvoker, this.smartspaceViewModelFactory.create(str));
        return view;
    }

    public final void connectSession() {
        if (this.userSmartspaceManager == null) {
            this.userSmartspaceManager = (SmartspaceManager) this.userTracker.getUserContext().getSystemService(SmartspaceManager.class);
        }
        if (this.userSmartspaceManager == null) {
            return;
        }
        if (!(this.datePlugin == null && this.weatherPlugin == null && this.plugin == null) && getSession() == null) {
            if (!(this.smartspaceViews.isEmpty() && this.dataListeners.isEmpty()) && ((DeviceProvisionedControllerImpl) this.deviceProvisionedController).isDeviceProvisioned() && ((DeviceProvisionedControllerImpl) this.deviceProvisionedController).isCurrentUserSetup()) {
                SmartspaceManager smartspaceManager = this.userSmartspaceManager;
                SmartspaceSession smartspaceSessionCreateSmartspaceSession = smartspaceManager != null ? smartspaceManager.createSmartspaceSession(new SmartspaceConfig.Builder(this.userTracker.getUserContext(), "lockscreen").build()) : null;
                Log.d(TAG, "Starting smartspace session for lockscreen");
                if (smartspaceSessionCreateSmartspaceSession != null) {
                    smartspaceSessionCreateSmartspaceSession.addOnTargetsAvailableListener(this.uiExecutor, this.sessionListener);
                }
                setSession(smartspaceSessionCreateSmartspaceSession);
                DeviceProvisionedController deviceProvisionedController = this.deviceProvisionedController;
                LockscreenSmartspaceController$deviceProvisionedListener$1 lockscreenSmartspaceController$deviceProvisionedListener$1 = this.deviceProvisionedListener;
                DeviceProvisionedControllerImpl deviceProvisionedControllerImpl = (DeviceProvisionedControllerImpl) deviceProvisionedController;
                deviceProvisionedControllerImpl.getClass();
                deviceProvisionedControllerImpl.removeCallback((DeviceProvisionedController.DeviceProvisionedListener) lockscreenSmartspaceController$deviceProvisionedListener$1);
                this.userTracker.addCallback(this.userTrackerCallback, this.uiExecutor);
                SecureSettings secureSettings = this.secureSettings;
                int i = 1;
                secureSettings.registerContentObserverForUserAsync(secureSettings.getUriFor("lock_screen_allow_private_notifications"), true, (ContentObserver) this.settingsObserver, -1);
                SecureSettings secureSettings2 = this.secureSettings;
                secureSettings2.registerContentObserverForUserAsync(secureSettings2.getUriFor("lock_screen_show_notifications"), true, (ContentObserver) this.settingsObserver, -1);
                SecureSettings secureSettings3 = this.secureSettings;
                secureSettings3.registerContentObserverForUserAsync(secureSettings3.getUriFor("media_controls_lock_screen"), true, (ContentObserver) this.settingsObserver, -1);
                this.sysuiColorExtractor.addOnColorsChangedListener(this.onColorsChangedListener);
                this.configurationController.addCallback(this.configChangeListener);
                this.statusBarStateController.addCallback(this.statusBarStateListener);
                this.bypassController.registerOnBypassStateChangedListener(this.bypassStateChangedListener);
                BcSmartspaceDataPlugin bcSmartspaceDataPlugin = this.datePlugin;
                if (bcSmartspaceDataPlugin != null) {
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2(i);
                    anonymousClass2.this$0 = this;
                    VarHandle.storeStoreFence();
                    bcSmartspaceDataPlugin.setEventDispatcher(anonymousClass2);
                }
                BcSmartspaceDataPlugin bcSmartspaceDataPlugin2 = this.weatherPlugin;
                if (bcSmartspaceDataPlugin2 != null) {
                    AnonymousClass2 anonymousClass22 = new AnonymousClass2(2);
                    anonymousClass22.this$0 = this;
                    VarHandle.storeStoreFence();
                    bcSmartspaceDataPlugin2.setEventDispatcher(anonymousClass22);
                }
                BcSmartspaceDataPlugin bcSmartspaceDataPlugin3 = this.plugin;
                if (bcSmartspaceDataPlugin3 != null) {
                    AnonymousClass2 anonymousClass23 = new AnonymousClass2(3);
                    anonymousClass23.this$0 = this;
                    VarHandle.storeStoreFence();
                    bcSmartspaceDataPlugin3.setEventDispatcher(anonymousClass23);
                }
                updateBypassEnabled();
                reloadSmartspace();
            }
        }
    }

    public final void disconnect() {
        if (this.smartspaceViews.isEmpty() && this.dataListeners.isEmpty() && !this.suppressDisconnects) {
            ((ExecutionImpl) this.execution).assertIsMainThread();
            if (getSession() == null) {
                return;
            }
            SmartspaceSession session = getSession();
            if (session != null) {
                session.removeOnTargetsAvailableListener(this.sessionListener);
                session.close();
            }
            this.userTracker.removeCallback(this.userTrackerCallback);
            this.secureSettings.unregisterContentObserverAsync(this.settingsObserver);
            this.sysuiColorExtractor.removeOnColorsChangedListener(this.onColorsChangedListener);
            this.configurationController.removeCallback(this.configChangeListener);
            this.statusBarStateController.removeCallback(this.statusBarStateListener);
            this.bypassController.unregisterOnBypassStateChangedListener(this.bypassStateChangedListener);
            setSession(null);
            BcSmartspaceDataPlugin bcSmartspaceDataPlugin = this.datePlugin;
            if (bcSmartspaceDataPlugin != null) {
                bcSmartspaceDataPlugin.setEventDispatcher(null);
            }
            BcSmartspaceDataPlugin bcSmartspaceDataPlugin2 = this.weatherPlugin;
            if (bcSmartspaceDataPlugin2 != null) {
                bcSmartspaceDataPlugin2.setEventDispatcher(null);
            }
            BcSmartspaceDataPlugin bcSmartspaceDataPlugin3 = this.weatherPlugin;
            if (bcSmartspaceDataPlugin3 != null) {
                bcSmartspaceDataPlugin3.onTargetsAvailable(CollectionsKt__CollectionsKt.emptyList());
            }
            BcSmartspaceDataPlugin bcSmartspaceDataPlugin4 = this.plugin;
            if (bcSmartspaceDataPlugin4 != null) {
                bcSmartspaceDataPlugin4.setEventDispatcher(null);
            }
            BcSmartspaceDataPlugin bcSmartspaceDataPlugin5 = this.plugin;
            if (bcSmartspaceDataPlugin5 != null) {
                bcSmartspaceDataPlugin5.onTargetsAvailable(CollectionsKt__CollectionsKt.emptyList());
            }
            Log.d(TAG, "Ended smartspace session for lockscreen");
        }
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        PrintWriter printWriterAsIndenting = DumpUtilsKt.asIndenting(printWriter);
        Collection<RegionSampler> collectionValues = this.regionSamplers.values();
        printWriterAsIndenting.append("Region Samplers").append((CharSequence) IssueRecordingState.TAG_TITLE_DELIMITER).println(collectionValues.size());
        printWriterAsIndenting.increaseIndent();
        try {
            Iterator<T> it = collectionValues.iterator();
            while (it.hasNext()) {
                ((RegionSampler) it.next()).dump(printWriterAsIndenting);
            }
            printWriterAsIndenting.decreaseIndent();
            printWriter.println("Recent BC Smartspace Targets (most recent first)");
            synchronized (this.recentSmartspaceData) {
                if (this.recentSmartspaceData.size() == 0) {
                    printWriter.println("   No data\n");
                    return;
                }
                Iterator<List<SmartspaceTarget>> itDescendingIterator = this.recentSmartspaceData.descendingIterator();
                LockscreenSmartspaceController$dump$2$1 lockscreenSmartspaceController$dump$2$1 = new LockscreenSmartspaceController$dump$2$1();
                lockscreenSmartspaceController$dump$2$1.$pw = printWriter;
                VarHandle.storeStoreFence();
                itDescendingIterator.forEachRemaining(lockscreenSmartspaceController$dump$2$1);
            }
        } catch (Throwable th) {
            printWriterAsIndenting.decreaseIndent();
            throw th;
        }
    }

    public UserHandle getManagedUserHandle() {
        return this.managedUserHandle;
    }

    public final SmartspaceTarget getMediaTarget() {
        return this.mediaTarget;
    }

    public SmartspaceSession getSession() {
        return this.session;
    }

    public boolean getShowNotifications() {
        return this.showNotifications;
    }

    public boolean getShowSensitiveContentForCurrentUser() {
        return this.showSensitiveContentForCurrentUser;
    }

    public boolean getShowSensitiveContentForManagedUser() {
        return this.showSensitiveContentForManagedUser;
    }

    public final Set<BcSmartspaceDataPlugin.SmartspaceView> getSmartspaceViews() {
        return this.smartspaceViews;
    }

    public final View.OnAttachStateChangeListener getStateChangeListener() {
        return this.stateChangeListener;
    }

    public final boolean getSuppressDisconnects() {
        return this.suppressDisconnects;
    }

    public UserHandle getWorkProfileUser() {
        for (UserInfo userInfo : this.userTracker.getUserProfiles()) {
            if (userInfo.isManagedProfile()) {
                return userInfo.getUserHandle();
            }
        }
        return null;
    }

    public final boolean isWithinSmartspaceBounds(int i, int i2) {
        for (Object obj : this.smartspaceViews) {
            Rect rect = new Rect();
            ((View) obj).getBoundsOnScreen(rect);
            if (rect.contains(i, i2)) {
                return true;
            }
        }
        return false;
    }

    public final void reloadSmartspace() {
        this.showMediaControls = this.secureSettings.getBoolForUser("media_controls_lock_screen", true, this.userTracker.getUserId());
        OplusLockscreenSmartspaceControllerEx oplusLockscreenSmartspaceControllerEx = (OplusLockscreenSmartspaceControllerEx) this.lockscreenSmartspaceControllerEx.get();
        oplusLockscreenSmartspaceControllerEx.getClass();
        if (oplusLockscreenSmartspaceControllerEx instanceof OplusLockscreenSmartspaceControllerExImpl) {
            ((OplusLockscreenSmartspaceControllerEx) this.lockscreenSmartspaceControllerEx.get()).reloadSmartspace();
            updateMediaTarget();
            return;
        }
        setShowNotifications(this.secureSettings.getIntForUser("lock_screen_show_notifications", 0, this.userTracker.getUserId()) == 1);
        this.showMediaControls = this.secureSettings.getBoolForUser("media_controls_lock_screen", true, this.userTracker.getUserId());
        setShowSensitiveContentForCurrentUser(this.secureSettings.getIntForUser("lock_screen_allow_private_notifications", 0, this.userTracker.getUserId()) == 1);
        setManagedUserHandle(getWorkProfileUser());
        UserHandle managedUserHandle = getManagedUserHandle();
        Integer numValueOf = managedUserHandle != null ? Integer.valueOf(managedUserHandle.getIdentifier()) : null;
        if (numValueOf != null) {
            setShowSensitiveContentForManagedUser(this.secureSettings.getIntForUser("lock_screen_allow_private_notifications", 0, numValueOf.intValue()) == 1);
        }
        updateMediaTarget();
        SmartspaceSession session = getSession();
        if (session != null) {
            session.requestSmartspaceUpdate();
        }
    }

    public final void removeListener(BcSmartspaceDataPlugin.SmartspaceTargetListener smartspaceTargetListener) {
        ((ExecutionImpl) this.execution).assertIsMainThread();
        BcSmartspaceDataPlugin bcSmartspaceDataPlugin = this.plugin;
        if (bcSmartspaceDataPlugin != null) {
            bcSmartspaceDataPlugin.unregisterListener(smartspaceTargetListener);
        }
    }

    public void setManagedUserHandle(UserHandle userHandle) {
        this.managedUserHandle = userHandle;
    }

    public final void setMediaTarget(SmartspaceTarget smartspaceTarget) {
        this.storedMediaTarget = smartspaceTarget;
        updateMediaTarget();
    }

    public void setSession(SmartspaceSession smartspaceSession) {
        this.session = smartspaceSession;
    }

    public void setShowNotifications(boolean z) {
        this.showNotifications = z;
    }

    public void setShowSensitiveContentForCurrentUser(boolean z) {
        this.showSensitiveContentForCurrentUser = z;
    }

    public void setShowSensitiveContentForManagedUser(boolean z) {
        this.showSensitiveContentForManagedUser = z;
    }

    public final void setSmartspaceViews(Set<BcSmartspaceDataPlugin.SmartspaceView> set) {
        this.smartspaceViews = set;
    }

    public final void setStateChangeListener(View.OnAttachStateChangeListener onAttachStateChangeListener) {
        this.stateChangeListener = onAttachStateChangeListener;
    }

    public final void setSuppressDisconnects(boolean z) {
        this.suppressDisconnects = z;
        disconnect();
    }

    public final void updateBypassEnabled() {
        boolean bypassEnabled = this.bypassController.getBypassEnabled();
        Iterator<T> it = this.smartspaceViews.iterator();
        while (it.hasNext()) {
            ((BcSmartspaceDataPlugin.SmartspaceView) it.next()).setKeyguardBypassEnabled(bypassEnabled);
        }
    }

    public final void updateMediaTarget() {
        SmartspaceTarget smartspaceTarget = this.showMediaControls ? this.storedMediaTarget : null;
        this.mediaTarget = smartspaceTarget;
        Iterator<T> it = this.smartspaceViews.iterator();
        while (it.hasNext()) {
            ((BcSmartspaceDataPlugin.SmartspaceView) it.next()).setMediaTarget(smartspaceTarget);
        }
    }

    public final void updateTextColorFromRegionSampler() {
        for (Map.Entry<BcSmartspaceDataPlugin.SmartspaceView, RegionSampler> entry : this.regionSamplers.entrySet()) {
            entry.getKey().setPrimaryTextColor(entry.getValue().currentForegroundColor());
        }
    }
}
