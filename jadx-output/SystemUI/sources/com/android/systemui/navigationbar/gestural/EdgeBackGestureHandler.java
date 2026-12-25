package com.android.systemui.navigationbar.gestural;

import android.R;
import android.annotation.Nullable;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.Region;
import android.hardware.display.DisplayManager;
import android.hardware.input.InputManager;
import android.icu.text.SimpleDateFormat;
import android.os.Handler;
import android.os.SystemClock;
import android.os.SystemProperties;
import android.os.Trace;
import android.provider.DeviceConfig;
import android.util.ArraySet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.view.Display;
import android.view.ISystemGestureExclusionListener;
import android.view.IWindowManager;
import android.view.InputDevice;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.WindowManager;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.internal.policy.GestureNavigationSettingsObserver;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.android.systemui.LauncherProxyService;
import com.android.systemui.clipboardoverlay.ClipboardOverlayView$$ExternalSyntheticOutline0;
import com.android.systemui.contextualeducation.GestureType;
import com.android.systemui.model.SysUiState;
import com.android.systemui.navigationbar.NavigationBarDependencyEx;
import com.android.systemui.navigationbar.NavigationBarGestureEx;
import com.android.systemui.navigationbar.NavigationBarGestureUpEx;
import com.android.systemui.navigationbar.NavigationBarSubDisplayEx;
import com.android.systemui.navigationbar.NavigationModeController;
import com.android.systemui.navigationbar.SideGestureConfigurationEx;
import com.android.systemui.navigationbar.SideGestureDetectorEx;
import com.android.systemui.navigationbar.SideGestureViewManagerEx;
import com.android.systemui.navigationbar.UtilsStaticToolsEx;
import com.android.systemui.navigationbar.gestural.DisplayBackGestureHandlerImpl;
import com.android.systemui.navigationbar.gestural.domain.GestureInteractor;
import com.android.systemui.navigationbar.gestural.domain.TaskMatcher;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.NavigationEdgeBackPlugin;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.shared.system.QuickStepContract;
import com.android.systemui.topui.TopUiController;
import com.android.systemui.util.concurrency.UiThreadContext;
import com.android.systemui.util.kotlin.JavaAdapter;
import com.android.wm.shell.back.BackAnimation;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController;
import com.oplusos.systemui.common.util.LogUtil;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import javax.inject.Provider;
import kotlinx.coroutines.Job;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class EdgeBackGestureHandler {
    public static final int MAX_LONG_PRESS_TIMEOUT = SystemProperties.getInt("gestures.back_timeout", 250);
    public final boolean isSubDisplayId;
    public int mAttachedViewCount;
    public BackAnimation mBackAnimation;
    public final AnonymousClass5 mBackCallback;
    public BackGestureTfClassifierProvider mBackGestureTfClassifierProvider;
    public final Provider mBackGestureTfClassifierProviderProvider;
    public float mBackSwipeLinearThreshold;
    public final Executor mBackgroundExecutor;
    public final Handler mBgHandler;
    public final ArraySet mBlockedActivities;
    public Job mBlockedActivitiesJob;
    public Consumer mButtonForcedVisibleCallback;
    public final Context mContext;
    public final WindowManager mDefaultWindowManager;
    public final EdgeBackGestureHandler$$ExternalSyntheticLambda3 mDesktopCornersChangedListener;
    public final Region mDesktopModeExcludeRegion;
    public final Optional mDesktopModeOptional;
    public final DesktopState mDesktopState;
    public boolean mDisabledForQuickstep;
    public Display mDisplay;
    public final DisplayBackGestureHandlerImpl.Factory mDisplayBackGestureHandlerFactory;
    public final Map mDisplayBackGestureHandlers;
    public final String mDisplayIdTag;
    public final DisplayManager mDisplayManager;
    public final Point mDisplaySize;
    public int mEdgeWidthLeft;
    public int mEdgeWidthRight;
    public final Region mExcludeRegion;
    public final FalsingManager mFalsingManager;
    public final List mGestureBlockingActivities;
    public final AtomicBoolean mGestureBlockingActivityRunning;
    public final GestureInteractor mGestureInteractor;
    public final LogArray mGestureLogInsideInsets;
    public final LogArray mGestureLogOutsideInsets;
    public final GestureNavigationSettingsObserver mGestureNavigationSettingsObserver;
    public boolean mInGestureNavMode;
    public final AnonymousClass8 mInputDeviceListener;
    public final InputManager mInputManager;
    public boolean mIsAttached;
    public boolean mIsBackGestureAllowed;
    public boolean mIsButtonForcedVisible;
    public boolean mIsEnabled;
    public boolean mIsGestureHandlingEnabled;
    public boolean mIsInPip;
    public boolean mIsNavBarShownTransiently;
    public final JavaAdapter mJavaAdapter;
    public final Configuration mLastReportedConfig;
    public final LauncherProxyService mLauncherProxyService;
    public int mLeftInset;
    public final Provider mLightBarControllerProvider;
    public int mMLEnableWidth;
    public boolean mMLModelIsLoading;
    public float mMLModelThreshold;
    public final int mMainDisplayId;
    public final NavigationBarGestureEx mNavigationBarGestureEx;
    public NavigationBarGestureUpEx mNavigationBarGestureUpEx;
    public final NavigationModeController mNavigationModeController;
    public float mNonLinearFactor;
    public final EdgeBackGestureHandler$$ExternalSyntheticLambda3 mOnIsInPipStateChangedListener;
    public final AnonymousClass4 mOnPropertiesChangedListener;
    public final NavigationBarSubDisplayEx mOplusNavigationBarSubDisplayEx;
    public final Rect mPipExcludedBounds;
    public final Optional mPipOptional;
    public final LogArray mPredictionLog;
    public final AnonymousClass2 mQuickSwitchListener;
    public int mRightInset;
    public int mRotation;
    public final SideGestureConfigurationEx mSideGestureConfiguration;
    public final SideGestureDetectorEx mSideGestureDetector;
    public SideGestureViewManagerEx mSideGestureViewManager;
    public int mStartingQuickstepRotation;
    public WeakRunnable mStateChangeCallback;
    public final SysUiState mSysUiState;
    public final AnonymousClass6 mSysUiStateCallback;
    public final TopUiController mTopUiController;
    public float mTouchSlop;
    public final Set mTrackpadsConnected;
    public final UiThreadContext mUiThreadContext;
    public final Region mUnrestrictedExcludeRegion;
    public boolean mUseMLModel;
    public final UserTracker.Callback mUserChangedCallback;
    public final UserTracker mUserTracker;
    public boolean mUsingThreeButtonNav;
    public UtilsStaticToolsEx mUtilsStaticToolsEx;
    public final ViewConfiguration mViewConfiguration;
    public final IWindowManager mWindowManagerService;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.navigationbar.gestural.EdgeBackGestureHandler$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    class AnonymousClass1 extends ISystemGestureExclusionListener.Stub {
        public AnonymousClass1() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onSystemGestureExclusionChanged$0(Region region, Region region2) {
            EdgeBackGestureHandler.this.mExcludeRegion.set(region);
            Region region3 = EdgeBackGestureHandler.this.mUnrestrictedExcludeRegion;
            if (region2 != null) {
                region = region2;
            }
            region3.set(region);
        }

        public void onSystemGestureExclusionChanged(int i, Region region, Region region2) {
            EdgeBackGestureHandler edgeBackGestureHandler = EdgeBackGestureHandler.this;
            if (i == edgeBackGestureHandler.mMainDisplayId) {
                Executor executor = edgeBackGestureHandler.mUiThreadContext.getExecutor();
                EdgeBackGestureHandler$1$$ExternalSyntheticLambda0 edgeBackGestureHandler$1$$ExternalSyntheticLambda0 = new EdgeBackGestureHandler$1$$ExternalSyntheticLambda0();
                edgeBackGestureHandler$1$$ExternalSyntheticLambda0.f$0 = this;
                edgeBackGestureHandler$1$$ExternalSyntheticLambda0.f$1 = region;
                edgeBackGestureHandler$1$$ExternalSyntheticLambda0.f$2 = region2;
                VarHandle.storeStoreFence();
                executor.execute(edgeBackGestureHandler$1$$ExternalSyntheticLambda0);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.navigationbar.gestural.EdgeBackGestureHandler$2, reason: invalid class name */
    public final class AnonymousClass2 implements LauncherProxyService.LauncherProxyListener {
        public /* synthetic */ EdgeBackGestureHandler this$0;

        @Override // com.android.systemui.LauncherProxyService.LauncherProxyListener
        public final void changeBottomGestureAreaRatio(float f) {
            this.this$0.mSideGestureConfiguration.updateGestureAreaRatio(f);
        }

        @Override // com.android.systemui.LauncherProxyService.LauncherProxyListener
        public final void onPrioritizedRotation(int i) {
            EdgeBackGestureHandler edgeBackGestureHandler = this.this$0;
            edgeBackGestureHandler.mStartingQuickstepRotation = i;
            int rotation = edgeBackGestureHandler.mLastReportedConfig.windowConfiguration.getRotation();
            int i2 = edgeBackGestureHandler.mStartingQuickstepRotation;
            edgeBackGestureHandler.mDisabledForQuickstep = i2 > -1 && i2 != rotation;
        }

        @Override // com.android.systemui.LauncherProxyService.LauncherProxyListener
        public /* bridge */ /* synthetic */ void setAssistantOverridesRequested(int[] iArr) {
            super.setAssistantOverridesRequested(iArr);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.navigationbar.gestural.EdgeBackGestureHandler$4, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass4 implements DeviceConfig.OnPropertiesChangedListener {
        public /* synthetic */ EdgeBackGestureHandler this$0;

        public final void onPropertiesChanged(DeviceConfig.Properties properties) {
            if ("systemui".equals(properties.getNamespace())) {
                if (properties.getKeyset().contains("back_gesture_ml_model_threshold") || properties.getKeyset().contains("use_back_gesture_ml_model") || properties.getKeyset().contains("back_gesture_ml_model_name")) {
                    this.this$0.updateMLModelState();
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.navigationbar.gestural.EdgeBackGestureHandler$5, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass5 implements NavigationEdgeBackPlugin.BackCallback {
        public /* synthetic */ EdgeBackGestureHandler this$0;

        @Override // com.android.systemui.plugins.NavigationEdgeBackPlugin.BackCallback
        public final void cancelBack() {
            BackAnimation backAnimation = this.this$0.mBackAnimation;
            if (backAnimation != null) {
                backAnimation.setTriggerBack(false);
            }
        }

        @Override // com.android.systemui.plugins.NavigationEdgeBackPlugin.BackCallback
        public void setTriggerBack(boolean z) {
            BackAnimation backAnimation = this.this$0.mBackAnimation;
            if (backAnimation != null) {
                backAnimation.setTriggerBack(z);
            }
        }

        @Override // com.android.systemui.plugins.NavigationEdgeBackPlugin.BackCallback
        public final void triggerBack() {
            EdgeBackGestureHandler edgeBackGestureHandler = this.this$0;
            edgeBackGestureHandler.mFalsingManager.isFalseTouch(16);
            BackAnimation backAnimation = edgeBackGestureHandler.mBackAnimation;
            if (backAnimation == null) {
                Log.d("NoBackGesture", "Triggered back: down=" + EdgeBackGestureHandler.m6128$$Nest$msendEvent(0, edgeBackGestureHandler) + ", up=" + EdgeBackGestureHandler.m6128$$Nest$msendEvent(1, edgeBackGestureHandler));
            } else {
                backAnimation.setTriggerBack(true);
            }
            edgeBackGestureHandler.mLauncherProxyService.updateContextualEduStats(false, GestureType.BACK);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.navigationbar.gestural.EdgeBackGestureHandler$6, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass6 implements SysUiState.SysUiStateCallback {
        public /* synthetic */ EdgeBackGestureHandler this$0;

        @Override // com.android.systemui.model.SysUiState.SysUiStateCallback
        public final void onSystemUiStateChanged(long j, int i) {
            this.this$0.mSideGestureDetector.updateSysUiFlags(j);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.navigationbar.gestural.EdgeBackGestureHandler$8, reason: invalid class name */
    public final class AnonymousClass8 implements InputManager.InputDeviceListener {
        public /* synthetic */ EdgeBackGestureHandler this$0;

        @Override // android.hardware.input.InputManager.InputDeviceListener
        public final void onInputDeviceAdded(int i) {
            InputDevice inputDevice = this.this$0.mInputManager.getInputDevice(i);
            if (inputDevice != null && inputDevice.getSources() == 1056778) {
                Handler handler = this.this$0.mUiThreadContext.getHandler();
                EdgeBackGestureHandler$8$$ExternalSyntheticLambda0 edgeBackGestureHandler$8$$ExternalSyntheticLambda0 = new EdgeBackGestureHandler$8$$ExternalSyntheticLambda0(1);
                edgeBackGestureHandler$8$$ExternalSyntheticLambda0.f$0 = this;
                edgeBackGestureHandler$8$$ExternalSyntheticLambda0.f$1 = i;
                VarHandle.storeStoreFence();
                handler.post(edgeBackGestureHandler$8$$ExternalSyntheticLambda0);
            }
        }

        @Override // android.hardware.input.InputManager.InputDeviceListener
        public final void onInputDeviceChanged(int i) {
        }

        @Override // android.hardware.input.InputManager.InputDeviceListener
        public final void onInputDeviceRemoved(int i) {
            Handler handler = this.this$0.mUiThreadContext.getHandler();
            EdgeBackGestureHandler$8$$ExternalSyntheticLambda0 edgeBackGestureHandler$8$$ExternalSyntheticLambda0 = new EdgeBackGestureHandler$8$$ExternalSyntheticLambda0(0);
            edgeBackGestureHandler$8$$ExternalSyntheticLambda0.f$0 = this;
            edgeBackGestureHandler$8$$ExternalSyntheticLambda0.f$1 = i;
            VarHandle.storeStoreFence();
            handler.post(edgeBackGestureHandler$8$$ExternalSyntheticLambda0);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory {
        EdgeBackGestureHandler create(Context context);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    class LogArray extends ArrayDeque<String> {
        private final int mLength = 10;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class WeakRunnable implements Runnable {
        public WeakReference mRunnable;

        @Override // java.lang.Runnable
        public final void run() {
            if (this.mRunnable.get() != null) {
                ((Runnable) this.mRunnable.get()).run();
            }
        }
    }

    public static /* synthetic */ void $r8$lambda$kHZGHLhsJ29ijVg4dOahX71CzUw(EdgeBackGestureHandler edgeBackGestureHandler, MotionEvent motionEvent) {
        if (edgeBackGestureHandler.getUtilsStaticToolsEx().isGestureUpMode()) {
            edgeBackGestureHandler.getNavigationBarGestureUpEx().onMotionEvent(motionEvent);
        } else {
            edgeBackGestureHandler.mSideGestureDetector.onMotionEventImpl(motionEvent, edgeBackGestureHandler.mDisplayBackGestureHandlers);
        }
    }

    /* renamed from: -$$Nest$msendEvent, reason: not valid java name */
    public static boolean m6128$$Nest$msendEvent(int i, EdgeBackGestureHandler edgeBackGestureHandler) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        KeyEvent keyEvent = new KeyEvent(jUptimeMillis, jUptimeMillis, i, 4, 0, 0, -1, 0, 72, 257);
        keyEvent.setDisplayId(edgeBackGestureHandler.mContext.getDisplay().getDisplayId());
        return ((InputManager) edgeBackGestureHandler.mContext.getSystemService(InputManager.class)).injectInputEvent(keyEvent, 0);
    }

    public EdgeBackGestureHandler(Context context, LauncherProxyService launcherProxyService, SysUiState sysUiState, UiThreadContext uiThreadContext, Executor executor, Handler handler, UserTracker userTracker, NavigationModeController navigationModeController, ViewConfiguration viewConfiguration, WindowManager windowManager, IWindowManager iWindowManager, InputManager inputManager, Optional optional, Optional optional2, FalsingManager falsingManager, Provider provider, NavigationBarSubDisplayEx navigationBarSubDisplayEx, NavigationBarGestureEx navigationBarGestureEx, Provider provider2, TopUiController topUiController, GestureInteractor gestureInteractor, JavaAdapter javaAdapter, DisplayManager displayManager, DisplayBackGestureHandlerImpl.Factory factory, DesktopState desktopState) throws Resources.NotFoundException, PackageManager.NameNotFoundException {
        new AnonymousClass1();
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mQuickSwitchListener = anonymousClass2;
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        anonymousClass4.this$0 = this;
        VarHandle.storeStoreFence();
        this.mOnPropertiesChangedListener = anonymousClass4;
        Configuration configuration = new Configuration();
        this.mLastReportedConfig = configuration;
        this.mDisplaySize = new Point();
        this.mPipExcludedBounds = new Rect();
        this.mExcludeRegion = new Region();
        this.mDesktopModeExcludeRegion = new Region();
        this.mUnrestrictedExcludeRegion = new Region();
        this.mBlockedActivities = new ArraySet();
        this.mBlockedActivitiesJob = null;
        this.mGestureBlockingActivities = new ArrayList();
        this.mStartingQuickstepRotation = -1;
        new PointF();
        new PointF();
        this.mGestureBlockingActivityRunning = new AtomicBoolean();
        this.mTrackpadsConnected = new ArraySet();
        this.mDisplayBackGestureHandlers = new ConcurrentHashMap();
        int i = 0;
        this.isSubDisplayId = false;
        this.mAttachedViewCount = 0;
        this.mDisplayIdTag = "display_id_";
        this.mPredictionLog = new LogArray();
        this.mGestureLogInsideInsets = new LogArray();
        this.mGestureLogOutsideInsets = new LogArray();
        new SimpleDateFormat("HH:mm:ss.SSS", Locale.US);
        new Date();
        AnonymousClass5 anonymousClass5 = new AnonymousClass5();
        anonymousClass5.this$0 = this;
        VarHandle.storeStoreFence();
        this.mBackCallback = anonymousClass5;
        AnonymousClass6 anonymousClass6 = new AnonymousClass6();
        anonymousClass6.this$0 = this;
        VarHandle.storeStoreFence();
        this.mSysUiStateCallback = anonymousClass6;
        EdgeBackGestureHandler$$ExternalSyntheticLambda3 edgeBackGestureHandler$$ExternalSyntheticLambda3 = new EdgeBackGestureHandler$$ExternalSyntheticLambda3(i);
        edgeBackGestureHandler$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        this.mOnIsInPipStateChangedListener = edgeBackGestureHandler$$ExternalSyntheticLambda3;
        EdgeBackGestureHandler$$ExternalSyntheticLambda3 edgeBackGestureHandler$$ExternalSyntheticLambda32 = new EdgeBackGestureHandler$$ExternalSyntheticLambda3(5);
        edgeBackGestureHandler$$ExternalSyntheticLambda32.f$0 = this;
        VarHandle.storeStoreFence();
        this.mDesktopCornersChangedListener = edgeBackGestureHandler$$ExternalSyntheticLambda32;
        AnonymousClass7 anonymousClass7 = new AnonymousClass7();
        anonymousClass7.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUserChangedCallback = anonymousClass7;
        AnonymousClass8 anonymousClass8 = new AnonymousClass8();
        anonymousClass8.this$0 = this;
        VarHandle.storeStoreFence();
        this.mInputDeviceListener = anonymousClass8;
        this.mContext = context;
        int displayId = context.getDisplayId();
        this.mMainDisplayId = displayId;
        this.mUiThreadContext = uiThreadContext;
        this.mBackgroundExecutor = executor;
        this.mBgHandler = handler;
        this.mUserTracker = userTracker;
        this.mLauncherProxyService = launcherProxyService;
        this.mSysUiState = sysUiState;
        this.mNavigationModeController = navigationModeController;
        this.mViewConfiguration = viewConfiguration;
        this.mDefaultWindowManager = windowManager;
        this.mWindowManagerService = iWindowManager;
        this.mInputManager = inputManager;
        this.mPipOptional = optional;
        this.mDesktopModeOptional = optional2;
        this.mFalsingManager = falsingManager;
        this.mBackGestureTfClassifierProviderProvider = provider;
        this.mLightBarControllerProvider = provider2;
        this.mGestureInteractor = gestureInteractor;
        this.mJavaAdapter = javaAdapter;
        configuration.setTo(context.getResources().getConfiguration());
        this.mDisplayManager = displayManager;
        this.mDisplayBackGestureHandlerFactory = factory;
        this.mDesktopState = desktopState;
        this.mOplusNavigationBarSubDisplayEx = navigationBarSubDisplayEx;
        this.mNavigationBarGestureEx = navigationBarGestureEx;
        this.mDisplay = context.getDisplay();
        this.mDisplayIdTag = ListPopupWindow$$ExternalSyntheticOutline0.m(displayId, "display_id_");
        this.isSubDisplayId = navigationBarSubDisplayEx.isSubDisplayId(context, displayId);
        ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(context.getString(R.string.default_sms_application));
        if (componentNameUnflattenFromString != null) {
            String packageName = componentNameUnflattenFromString.getPackageName();
            PackageManager packageManager = context.getPackageManager();
            try {
                Resources resourcesForApplication = packageManager.getResourcesForApplication(packageManager.getApplicationInfo(packageName, 9728));
                int identifier = resourcesForApplication.getIdentifier("back_gesture_blocking_activities", "array", packageName);
                if (identifier == 0) {
                    Log.e("EdgeBackGestureHandler", "No resource found for gesture-blocking activities");
                } else {
                    String[] stringArray = resourcesForApplication.getStringArray(identifier);
                    int length = stringArray.length;
                    while (i < length) {
                        ComponentName componentNameUnflattenFromString2 = ComponentName.unflattenFromString(stringArray[i]);
                        if (componentNameUnflattenFromString2 != null) {
                            this.mGestureBlockingActivities.add(componentNameUnflattenFromString2);
                            this.mGestureInteractor.addGestureBlockedMatcher(new TaskMatcher.TopActivityComponent(componentNameUnflattenFromString2), GestureInteractor.Scope.Local);
                        }
                        i++;
                    }
                }
            } catch (PackageManager.NameNotFoundException e) {
                Log.e("EdgeBackGestureHandler", "Failed to add gesture blocking activities", e);
            }
        }
        Math.min(MAX_LONG_PRESS_TIMEOUT, ViewConfiguration.get(context).getLongPressTimeoutMillis());
        this.mNavigationBarGestureEx.initSideGestureManager(this.mContext);
        this.mOplusNavigationBarSubDisplayEx.createSecondaryRotationWatcher(this.mContext, this);
        Handler handler2 = this.mUiThreadContext.getHandler();
        Context context2 = this.mContext;
        EdgeBackGestureHandler$$ExternalSyntheticLambda2 edgeBackGestureHandler$$ExternalSyntheticLambda2 = new EdgeBackGestureHandler$$ExternalSyntheticLambda2(7);
        edgeBackGestureHandler$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        this.mGestureNavigationSettingsObserver = new GestureNavigationSettingsObserver(handler2, handler, context2, edgeBackGestureHandler$$ExternalSyntheticLambda2);
        Rect screenRect = this.mNavigationBarGestureEx.getScreenRect(this.mContext);
        if (this.isSubDisplayId) {
            screenRect = getSubDisplayBounds(this.mMainDisplayId, this.mContext);
        }
        SideGestureConfigurationEx sideGestureConfigurationExCreateSideGestureConfiguration = this.mNavigationBarGestureEx.createSideGestureConfiguration(this.mContext, screenRect, this.mMainDisplayId);
        this.mSideGestureConfiguration = sideGestureConfigurationExCreateSideGestureConfiguration;
        this.mSideGestureDetector = this.mNavigationBarGestureEx.createSideGestureDetector(this.mContext, this.mDisplay, this.mGestureBlockingActivities, this.mUiThreadContext.getExecutor(), this.mLauncherProxyService, this.mFalsingManager, this.mNavigationBarGestureEx.getGestureUIHandler(), this.mViewConfiguration, sideGestureConfigurationExCreateSideGestureConfiguration);
        updateCurrentUserResources();
        this.mTopUiController = topUiController;
        this.mRotation = this.mContext.getResources().getConfiguration().windowConfiguration.getDisplayRotation();
    }

    private UtilsStaticToolsEx getUtilsStaticToolsEx() {
        if (this.mUtilsStaticToolsEx == null) {
            this.mUtilsStaticToolsEx = ((NavigationBarDependencyEx) DependencyEx.sDependency.getDependency(NavigationBarDependencyEx.class)).getUtilsStaticToolsExImpl();
        }
        return this.mUtilsStaticToolsEx;
    }

    public final DisplayBackGestureHandlerImpl createDisplayBackGestureHandler(Display display) {
        Context contextCreateWindowContext = this.mContext;
        WindowManager windowManager = this.mDefaultWindowManager;
        if (display.getDisplayId() != this.mMainDisplayId) {
            contextCreateWindowContext = this.mContext.createWindowContext(display, 2024, null);
            windowManager = (WindowManager) contextCreateWindowContext.getSystemService(WindowManager.class);
            if (windowManager == null) {
                windowManager = this.mDefaultWindowManager;
            }
        }
        EdgeBackGestureHandler$$ExternalSyntheticLambda26 edgeBackGestureHandler$$ExternalSyntheticLambda26 = new EdgeBackGestureHandler$$ExternalSyntheticLambda26();
        edgeBackGestureHandler$$ExternalSyntheticLambda26.f$0 = this;
        VarHandle.storeStoreFence();
        return this.mDisplayBackGestureHandlerFactory.create(contextCreateWindowContext, windowManager, this.mBackCallback, edgeBackGestureHandler$$ExternalSyntheticLambda26);
    }

    public final void dump(PrintWriter printWriter) {
        StringBuilder sbM = OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m("EdgeBackGestureHandler:", "  mIsEnabled=", printWriter), this.mIsEnabled, printWriter, "  mIsAttached="), this.mIsAttached, printWriter, "  mIsBackGestureAllowed="), this.mIsBackGestureAllowed, printWriter, "  mIsGestureHandlingEnabled="), this.mIsGestureHandlingEnabled, printWriter, "  mIsNavBarShownTransiently="), this.mIsNavBarShownTransiently, printWriter, "  mGestureBlockingActivityRunning=");
        sbM.append(this.mGestureBlockingActivityRunning.get());
        printWriter.println(sbM.toString());
        printWriter.println("  mAllowGesture=false");
        StringBuilder sbM2 = OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(new StringBuilder("  mUseMLModel="), this.mUseMLModel, printWriter, "  mDisabledForQuickstep="), this.mDisabledForQuickstep, printWriter, "  mStartingQuickstepRotation=");
        sbM2.append(this.mStartingQuickstepRotation);
        printWriter.println(sbM2.toString());
        printWriter.println("  mInRejectedExclusion=false");
        printWriter.println("  mExcludeRegion=" + this.mExcludeRegion);
        printWriter.println("  mUnrestrictedExcludeRegion=" + this.mUnrestrictedExcludeRegion);
        StringBuilder sbM3 = OplusLockIconView$$ExternalSyntheticOutline0.m(new StringBuilder("  mIsInPip="), this.mIsInPip, printWriter, "  mPipExcludedBounds=");
        sbM3.append(this.mPipExcludedBounds);
        printWriter.println(sbM3.toString());
        printWriter.println("  mDesktopModeExclusionRegion=" + this.mDesktopModeExcludeRegion);
        StringBuilder sbM4 = OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(new StringBuilder("  mEdgeWidthLeft="), this.mEdgeWidthLeft, printWriter, "  mEdgeWidthRight="), this.mEdgeWidthRight, printWriter, "  mLeftInset="), this.mLeftInset, printWriter, "  mRightInset="), this.mRightInset, printWriter, "  mMLEnableWidth="), this.mMLEnableWidth, printWriter, "  mMLModelThreshold="), this.mMLModelThreshold, printWriter, "  mTouchSlop="), this.mTouchSlop, printWriter, "  mAttachedViewCount="), this.mAttachedViewCount, printWriter, "  mPredictionLog=");
        sbM4.append(String.join(OplusKeyguardSimInputViewController.LINE_BREAKS, this.mPredictionLog));
        printWriter.println(sbM4.toString());
        printWriter.println("  mGestureLogInsideInsets=" + String.join(OplusKeyguardSimInputViewController.LINE_BREAKS, this.mGestureLogInsideInsets));
        printWriter.println("  mGestureLogOutsideInsets=" + String.join(OplusKeyguardSimInputViewController.LINE_BREAKS, this.mGestureLogOutsideInsets));
        printWriter.println("  mTrackpadsConnected=" + ((String) this.mTrackpadsConnected.stream().map(new EdgeBackGestureHandler$$ExternalSyntheticLambda1()).collect(Collectors.joining())));
        OplusLockIconView$$ExternalSyntheticOutline0.m(new StringBuilder("  mUsingThreeButtonNav="), this.mUsingThreeButtonNav, printWriter);
        SideGestureDetectorEx sideGestureDetectorEx = this.mSideGestureDetector;
        if (sideGestureDetectorEx != null) {
            sideGestureDetectorEx.dump(printWriter);
        }
        SideGestureConfigurationEx sideGestureConfigurationEx = this.mSideGestureConfiguration;
        if (sideGestureConfigurationEx != null) {
            printWriter.println("  mBottomGestureHeight=" + sideGestureConfigurationEx.getBottomGestureAreaHeight());
            sideGestureConfigurationEx.dump(printWriter);
        }
        printWriter.println("  mDisplayBackGestureHandlers:");
        Iterator it = ((ConcurrentHashMap) this.mDisplayBackGestureHandlers).entrySet().iterator();
        while (it.hasNext()) {
            ((DisplayBackGestureHandler) ((Map.Entry) it.next()).getValue()).dump("\t", printWriter);
        }
    }

    public int getEdgeWidthLeft() {
        return this.mEdgeWidthLeft;
    }

    public int getEdgeWidthRight() {
        return this.mEdgeWidthRight;
    }

    public NavigationBarGestureUpEx getNavigationBarGestureUpEx() {
        if (this.mNavigationBarGestureUpEx == null) {
            this.mNavigationBarGestureUpEx = ((NavigationBarDependencyEx) DependencyEx.sDependency.getDependency(NavigationBarDependencyEx.class)).getNavigationBarGestureUpEx();
        }
        return this.mNavigationBarGestureUpEx;
    }

    public final Rect getSubDisplayBounds(int i, Context context) {
        Rect subScreenBounds = this.mOplusNavigationBarSubDisplayEx.getSubScreenBounds(context, i);
        StringBuilder sb = new StringBuilder();
        sb.append(this.mDisplayIdTag);
        sb.append(" update screenBounds:");
        sb.append(subScreenBounds);
        sb.append(", mMainDisplayId:");
        EdgeBackGestureHandler$$ExternalSyntheticOutline0.m(this.mMainDisplayId, LogUtil.TAG_NAVBAR, "NoBackGesture", sb);
        return subScreenBounds;
    }

    public final boolean isHandlingGestures() {
        return this.mIsEnabled && this.mIsBackGestureAllowed;
    }

    public final void onConfigurationChanged(Configuration configuration) {
        if (this.mStartingQuickstepRotation > -1) {
            int rotation = configuration.windowConfiguration.getRotation();
            int i = this.mStartingQuickstepRotation;
            this.mDisabledForQuickstep = i > -1 && i != rotation;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.mDisplayIdTag);
        sb.append(" Config changed: orientation=");
        sb.append(configuration.orientation);
        sb.append(" windowConfiguration=");
        sb.append(configuration.windowConfiguration);
        sb.append(" mRotation=");
        EdgeBackGestureHandler$$ExternalSyntheticOutline0.m(this.mRotation, LogUtil.TAG_NAVBAR, "NoBackGesture", sb);
        if (this.isSubDisplayId) {
            this.mRotation = this.mOplusNavigationBarSubDisplayEx.getSecondaryRotation();
        } else {
            this.mRotation = configuration.windowConfiguration.getRotation();
        }
        int iDiff = configuration.diff(this.mLastReportedConfig);
        if ((1073741824 & iDiff) != 0 || (iDiff & 4096) != 0) {
            updateCurrentUserResources();
        }
        this.mLastReportedConfig.updateFrom(configuration);
        updateDisplaySize();
    }

    public final void onNavBarAttached() {
        this.mAttachedViewCount++;
        if (LogUtil.getNormalDebug()) {
            ClipboardOverlayView$$ExternalSyntheticOutline0.m(this.mAttachedViewCount, LogUtil.TAG_NAVBAR, "NoBackGesture", new StringBuilder("onNavBarAttached mAttachedViewCount : "));
        }
        this.mIsAttached = true;
        this.mLauncherProxyService.addCallback((LauncherProxyService.LauncherProxyListener) this.mQuickSwitchListener);
        this.mSysUiState.addCallback(this.mSysUiStateCallback);
        InputManager inputManager = this.mInputManager;
        Handler handler = this.mBgHandler;
        AnonymousClass8 anonymousClass8 = this.mInputDeviceListener;
        inputManager.registerInputDeviceListener(anonymousClass8, handler);
        for (int i : this.mInputManager.getInputDeviceIds()) {
            anonymousClass8.onInputDeviceAdded(i);
        }
        updateIsEnabled();
        this.mUserTracker.addCallback(this.mUserChangedCallback, this.mUiThreadContext.getExecutor());
    }

    public final void onNavBarDetached() {
        this.mAttachedViewCount--;
        if (LogUtil.getNormalDebug()) {
            StringBuilder sb = new StringBuilder();
            sb.append(this.mDisplayIdTag);
            sb.append("onNavBarDetached mAttachedViewCount : ");
            ClipboardOverlayView$$ExternalSyntheticOutline0.m(this.mAttachedViewCount, LogUtil.TAG_NAVBAR, "NoBackGesture", sb);
        }
        if (this.mAttachedViewCount < 0) {
            this.mAttachedViewCount = 0;
        }
        this.mIsAttached = false;
        this.mLauncherProxyService.removeCallback((LauncherProxyService.LauncherProxyListener) this.mQuickSwitchListener);
        this.mSysUiState.removeCallback(this.mSysUiStateCallback);
        this.mInputManager.unregisterInputDeviceListener(this.mInputDeviceListener);
        ((ArraySet) this.mTrackpadsConnected).clear();
        updateIsEnabled();
        this.mUserTracker.removeCallback(this.mUserChangedCallback);
    }

    public final void onNavigationModeChanged(int i) {
        Trace.beginSection("EdgeBackGestureHandler#onNavigationModeChanged");
        try {
            int i2 = QuickStepContract.$r8$clinit;
            this.mUsingThreeButtonNav = i == 0;
            this.mInGestureNavMode = QuickStepContract.isGesturalMode(i);
            updateIsEnabled();
            updateCurrentUserResources();
        } finally {
            Trace.endSection();
        }
    }

    public final void onRotationChanged(int i) {
        if (this.isSubDisplayId) {
            this.mRotation = this.mOplusNavigationBarSubDisplayEx.getSecondaryRotation();
        } else {
            this.mRotation = i;
        }
        if (this.mIsEnabled) {
            updateDisplaySize();
            EdgeBackGestureHandler$$ExternalSyntheticLambda2 edgeBackGestureHandler$$ExternalSyntheticLambda2 = new EdgeBackGestureHandler$$ExternalSyntheticLambda2(9);
            edgeBackGestureHandler$$ExternalSyntheticLambda2.f$0 = this;
            VarHandle.storeStoreFence();
            runOnGestureUiThread(edgeBackGestureHandler$$ExternalSyntheticLambda2);
        }
    }

    public final void runOnGestureUiThread(Runnable runnable) {
        this.mNavigationBarGestureEx.getGestureUIHandler().post(runnable);
    }

    public void setBackAnimation(@Nullable BackAnimation backAnimation) {
        this.mBackAnimation = backAnimation;
        if (backAnimation != null) {
            Executor executor = this.mUiThreadContext.getExecutor();
            EdgeBackGestureHandler$$ExternalSyntheticLambda2 edgeBackGestureHandler$$ExternalSyntheticLambda2 = new EdgeBackGestureHandler$$ExternalSyntheticLambda2(10);
            edgeBackGestureHandler$$ExternalSyntheticLambda2.f$0 = this;
            VarHandle.storeStoreFence();
            backAnimation.setPilferPointerCallback(edgeBackGestureHandler$$ExternalSyntheticLambda2);
            EdgeBackGestureHandler$$ExternalSyntheticLambda9 edgeBackGestureHandler$$ExternalSyntheticLambda9 = new EdgeBackGestureHandler$$ExternalSyntheticLambda9();
            edgeBackGestureHandler$$ExternalSyntheticLambda9.f$0 = this;
            edgeBackGestureHandler$$ExternalSyntheticLambda9.f$1 = executor;
            VarHandle.storeStoreFence();
            backAnimation.setTopUiRequestCallback(edgeBackGestureHandler$$ExternalSyntheticLambda9);
            this.mSideGestureDetector.setBackAnimation(backAnimation);
            updateBackAnimationThresholds();
            if (this.mLightBarControllerProvider.get() != null) {
                BackAnimation backAnimation2 = this.mBackAnimation;
                EdgeBackGestureHandler$$ExternalSyntheticLambda9 edgeBackGestureHandler$$ExternalSyntheticLambda92 = new EdgeBackGestureHandler$$ExternalSyntheticLambda9();
                edgeBackGestureHandler$$ExternalSyntheticLambda92.f$0 = this;
                edgeBackGestureHandler$$ExternalSyntheticLambda92.f$1 = executor;
                VarHandle.storeStoreFence();
                backAnimation2.setStatusBarCustomizer(edgeBackGestureHandler$$ExternalSyntheticLambda92);
            }
        }
    }

    public void setButtonForcedVisibleChangeCallback(Consumer<Boolean> consumer) {
        this.mButtonForcedVisibleCallback = consumer;
    }

    public void setHomeButton(View view) {
        this.mSideGestureDetector.setHomeButton(view);
    }

    public void setPipStashExclusionBounds(Rect rect) {
        this.mPipExcludedBounds.set(rect);
        this.mSideGestureDetector.setPipStashExclusionBounds(rect);
    }

    public void setStateChangeCallback(Runnable runnable) {
        WeakRunnable weakRunnable = new WeakRunnable();
        weakRunnable.mRunnable = new WeakReference(runnable);
        this.mStateChangeCallback = weakRunnable;
    }

    public final void updateBackAnimationThresholds() {
        if (this.mBackAnimation == null) {
            return;
        }
        if (!this.isSubDisplayId) {
            float f = this.mDisplaySize.x;
            this.mBackAnimation.setSwipeThresholds(Math.min(f, this.mBackSwipeLinearThreshold), f, this.mNonLinearFactor);
        } else if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_NAVBAR, "NoBackGesture", this.mDisplayIdTag + " skip setSwipeThresholds on sub display, mDisplaySize=" + this.mDisplaySize);
        }
    }

    public final void updateCurrentUserResources() {
        Consumer consumer;
        Resources resources = this.mNavigationModeController.getCurrentUserContext().getResources();
        this.mEdgeWidthLeft = this.mGestureNavigationSettingsObserver.getLeftSensitivity(resources);
        this.mEdgeWidthRight = this.mGestureNavigationSettingsObserver.getRightSensitivity(resources);
        boolean z = this.mIsButtonForcedVisible;
        boolean zAreNavigationButtonForcedVisible = this.mGestureNavigationSettingsObserver.areNavigationButtonForcedVisible();
        this.mIsButtonForcedVisible = zAreNavigationButtonForcedVisible;
        this.mIsBackGestureAllowed = !zAreNavigationButtonForcedVisible || this.mInGestureNavMode;
        if (z != zAreNavigationButtonForcedVisible && (consumer = this.mButtonForcedVisibleCallback) != null) {
            consumer.accept(Boolean.valueOf(zAreNavigationButtonForcedVisible));
        }
        boolean z2 = this.mIsBackGestureAllowed;
        SideGestureDetectorEx sideGestureDetectorEx = this.mSideGestureDetector;
        sideGestureDetectorEx.setIsBackGestureAllowed(z2);
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        TypedValue.applyDimension(1, DeviceConfig.getFloat("systemui", "back_gesture_bottom_height", resources.getDimension(R.dimen.notification_right_icon_big_margin_top) / displayMetrics.density), displayMetrics);
        int iApplyDimension = (int) TypedValue.applyDimension(1, 12.0f, displayMetrics);
        this.mMLEnableWidth = iApplyDimension;
        int i = this.mEdgeWidthRight;
        if (iApplyDimension > i) {
            this.mMLEnableWidth = i;
        }
        int i2 = this.mMLEnableWidth;
        int i3 = this.mEdgeWidthLeft;
        if (i2 > i3) {
            this.mMLEnableWidth = i3;
        }
        DeviceConfig.getFloat("systemui", "back_gesture_slop_multiplier", 0.75f);
        float scaledTouchSlop = this.mViewConfiguration.getScaledTouchSlop();
        this.mTouchSlop = scaledTouchSlop;
        sideGestureDetectorEx.updateTouchSlop(scaledTouchSlop);
        this.mBackSwipeLinearThreshold = resources.getDimension(R.dimen.notification_title_text_size);
        TypedValue typedValue = new TypedValue();
        resources.getValue(R.dimen.car_preference_row_vertical_margin, typedValue, true);
        this.mNonLinearFactor = typedValue.getFloat();
        updateBackAnimationThresholds();
    }

    public final void updateDisplaySize() {
        Rect screenRect = this.mNavigationBarGestureEx.getScreenRect(this.mContext);
        if (this.isSubDisplayId) {
            screenRect.set(getSubDisplayBounds(this.mMainDisplayId, this.mContext));
        }
        this.mDisplaySize.set(screenRect.width(), screenRect.height());
        Log.d("NoBackGesture", "Update display size: mDisplaySize=" + this.mDisplaySize);
        this.mDisplay = this.mContext.getDisplay();
        this.mSideGestureConfiguration.updateScreenSize(screenRect);
        if (LogUtil.getNormalDebug()) {
            StringBuilder sb = new StringBuilder();
            sb.append(this.mDisplayIdTag);
            sb.append(" EdgeBackGesture Update display size: mDisplaySize=");
            sb.append(this.mDisplaySize);
            sb.append(" mRotation: ");
            ClipboardOverlayView$$ExternalSyntheticOutline0.m(this.mRotation, LogUtil.TAG_NAVBAR, "NoBackGesture", sb);
        }
        this.mSideGestureDetector.updateDisplaySize(this.mRotation);
        getNavigationBarGestureUpEx().updateSwipeUpGestureDisplaySize(this.mRotation);
        updateBackAnimationThresholds();
    }

    public final void updateIsEnabled() {
        EdgeBackGestureHandler$$ExternalSyntheticLambda2 edgeBackGestureHandler$$ExternalSyntheticLambda2 = new EdgeBackGestureHandler$$ExternalSyntheticLambda2(0);
        edgeBackGestureHandler$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        this.mUiThreadContext.runWithScissors(edgeBackGestureHandler$$ExternalSyntheticLambda2);
    }

    public final void updateMLModelState() {
        boolean z = false;
        if (this.mIsGestureHandlingEnabled && this.mContext.getResources().getBoolean(com.android.systemui.R.bool.config_useBackGestureML) && DeviceConfig.getBoolean("systemui", "use_back_gesture_ml_model", false)) {
            z = true;
        }
        if (z == this.mUseMLModel) {
            return;
        }
        this.mUseMLModel = z;
        if (!z) {
            if (this.mBackGestureTfClassifierProvider != null) {
                this.mBackGestureTfClassifierProvider = null;
                return;
            }
            return;
        }
        this.mUiThreadContext.isCurrentThread();
        if (this.mMLModelIsLoading) {
            Log.d("EdgeBackGestureHandler", "Model tried to load while already loading.");
            return;
        }
        this.mMLModelIsLoading = true;
        Executor executor = this.mBackgroundExecutor;
        EdgeBackGestureHandler$$ExternalSyntheticLambda2 edgeBackGestureHandler$$ExternalSyntheticLambda2 = new EdgeBackGestureHandler$$ExternalSyntheticLambda2(4);
        edgeBackGestureHandler$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(edgeBackGestureHandler$$ExternalSyntheticLambda2);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.navigationbar.gestural.EdgeBackGestureHandler$7, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass7 implements UserTracker.Callback {
        public /* synthetic */ EdgeBackGestureHandler this$0;

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onBeforeUserSwitching(int i, Runnable runnable) {
            super.onBeforeUserSwitching(i, runnable);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onProfilesChanged(List list) {
            super.onProfilesChanged(list);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public final void onUserChanged(int i, Context context) {
            EdgeBackGestureHandler edgeBackGestureHandler = this.this$0;
            edgeBackGestureHandler.updateIsEnabled();
            edgeBackGestureHandler.updateCurrentUserResources();
            Rect screenRect = edgeBackGestureHandler.mNavigationBarGestureEx.getScreenRect(edgeBackGestureHandler.mContext);
            if (edgeBackGestureHandler.isSubDisplayId) {
                screenRect = edgeBackGestureHandler.getSubDisplayBounds(edgeBackGestureHandler.mMainDisplayId, edgeBackGestureHandler.mContext);
            }
            edgeBackGestureHandler.mSideGestureConfiguration.updateScreenSize(screenRect);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onUserChanging(int i, Context context) {
            super.onUserChanging(i, context);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onUserChanging(int i, Context context, Runnable runnable) {
            super.onUserChanging(i, context, runnable);
        }
    }
}
