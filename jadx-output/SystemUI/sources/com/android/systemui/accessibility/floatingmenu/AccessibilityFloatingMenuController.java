package com.android.systemui.accessibility.floatingmenu;

import android.annotation.Nullable;
import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.HandlerExecutor;
import android.text.TextUtils;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.IUserInitializationCompleteCallback;
import androidx.lifecycle.FlowLiveDataConversions;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.android.internal.annotations.VisibleForTesting;
import com.android.settingslib.bluetooth.HearingAidDeviceManager;
import com.android.systemui.R;
import com.android.systemui.accessibility.AccessibilityButtonModeObserver;
import com.android.systemui.accessibility.AccessibilityButtonTargetsObserver;
import com.android.systemui.accessibility.Magnification;
import com.android.systemui.inputdevice.data.repository.PointerDeviceRepository;
import com.android.systemui.keyboard.data.repository.KeyboardRepository;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.navigationbar.NavigationModeController;
import com.android.systemui.scene.domain.interactor.SceneInteractor;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.settings.DisplayTracker;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.user.domain.interactor.HeadlessSystemUserMode;
import com.android.systemui.util.kotlin.JavaAdapterKt;
import com.android.systemui.util.settings.SecureSettings;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.function.Consumer;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class AccessibilityFloatingMenuController implements AccessibilityButtonModeObserver.ModeChangedListener, AccessibilityButtonTargetsObserver.TargetsChangedListener {
    public final AccessibilityButtonModeObserver mAccessibilityButtonModeObserver;
    public final AccessibilityButtonTargetsObserver mAccessibilityButtonTargetsObserver;
    public final AccessibilityManager mAccessibilityManager;
    public int mBtnMode;
    public String mBtnTargets;
    public final Context mContext;
    public final CoroutineScope mCoroutineScope;
    public final DisplayManager mDisplayManager;
    public final DisplayTracker mDisplayTracker;

    @VisibleForTesting
    IAccessibilityFloatingMenu mFloatingMenu;

    @VisibleForTesting
    Handler mHandler;
    public final HearingAidDeviceManager mHearingAidDeviceManager;
    public boolean mIsUserInInitialization;
    public final KeyboardRepository mKeyboardRepository;
    public final KeyguardTransitionInteractor mKeyguardInteractor;
    public KeyguardState mKeyguardState = KeyguardState.GONE;

    @VisibleForTesting
    final Consumer<KeyguardState> mKeyguardStateConsumer;
    public final Magnification mMagnification;
    public final NavigationModeController mNavigationModeController;
    public final PointerDeviceRepository mPointerDeviceRepository;
    public final SecureSettings mSecureSettings;

    @VisibleForTesting
    final UserInitializationCompleteCallback mUserInitializationCompleteCallback;
    public final UserTracker mUserTracker;
    public final UserTracker.Callback mUserTrackerCallback;
    public final WindowManager mWindowManager;
    public final Executor threadExecutor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    class UserInitializationCompleteCallback extends IUserInitializationCompleteCallback.Stub {
        public UserInitializationCompleteCallback() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onUserInitializationComplete$0() {
            AccessibilityFloatingMenuController.this.destroyFloatingMenu();
            AccessibilityFloatingMenuController.this.handleFloatingMenuVisibility();
        }

        public void onUserInitializationComplete(int i) {
            AccessibilityFloatingMenuController accessibilityFloatingMenuController = AccessibilityFloatingMenuController.this;
            accessibilityFloatingMenuController.mIsUserInInitialization = false;
            accessibilityFloatingMenuController.mBtnMode = accessibilityFloatingMenuController.mAccessibilityButtonModeObserver.getCurrentAccessibilityButtonMode();
            AccessibilityFloatingMenuController accessibilityFloatingMenuController2 = AccessibilityFloatingMenuController.this;
            accessibilityFloatingMenuController2.mBtnTargets = accessibilityFloatingMenuController2.mAccessibilityButtonTargetsObserver.getCurrentAccessibilityButtonTargets();
            Handler handler = AccessibilityFloatingMenuController.this.mHandler;
            AccessibilityFloatingMenuController$UserInitializationCompleteCallback$$ExternalSyntheticLambda0 accessibilityFloatingMenuController$UserInitializationCompleteCallback$$ExternalSyntheticLambda0 = new AccessibilityFloatingMenuController$UserInitializationCompleteCallback$$ExternalSyntheticLambda0();
            accessibilityFloatingMenuController$UserInitializationCompleteCallback$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            handler.post(accessibilityFloatingMenuController$UserInitializationCompleteCallback$$ExternalSyntheticLambda0);
        }
    }

    public AccessibilityFloatingMenuController(Context context, WindowManager windowManager, DisplayManager displayManager, AccessibilityManager accessibilityManager, AccessibilityButtonTargetsObserver accessibilityButtonTargetsObserver, AccessibilityButtonModeObserver accessibilityButtonModeObserver, @Nullable HearingAidDeviceManager hearingAidDeviceManager, SecureSettings secureSettings, DisplayTracker displayTracker, Executor executor, NavigationModeController navigationModeController, Handler handler, CoroutineScope coroutineScope, KeyguardTransitionInteractor keyguardTransitionInteractor, SceneInteractor sceneInteractor, UserTracker userTracker, KeyboardRepository keyboardRepository, PointerDeviceRepository pointerDeviceRepository, HeadlessSystemUserMode headlessSystemUserMode, Magnification magnification) {
        Scenes scenes = Scenes.INSTANCE;
        this.mUserInitializationCompleteCallback = new UserInitializationCompleteCallback();
        AccessibilityFloatingMenuController$$ExternalSyntheticLambda0 accessibilityFloatingMenuController$$ExternalSyntheticLambda0 = new AccessibilityFloatingMenuController$$ExternalSyntheticLambda0();
        accessibilityFloatingMenuController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mKeyguardStateConsumer = accessibilityFloatingMenuController$$ExternalSyntheticLambda0;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUserTrackerCallback = anonymousClass1;
        this.mContext = context;
        this.mWindowManager = windowManager;
        this.mDisplayManager = displayManager;
        this.mAccessibilityManager = accessibilityManager;
        this.mAccessibilityButtonTargetsObserver = accessibilityButtonTargetsObserver;
        this.mAccessibilityButtonModeObserver = accessibilityButtonModeObserver;
        this.mHearingAidDeviceManager = hearingAidDeviceManager;
        this.mSecureSettings = secureSettings;
        this.mDisplayTracker = displayTracker;
        this.mNavigationModeController = navigationModeController;
        this.mHandler = handler;
        this.mKeyguardInteractor = keyguardTransitionInteractor;
        this.mCoroutineScope = coroutineScope;
        this.mUserTracker = userTracker;
        this.mKeyboardRepository = keyboardRepository;
        this.mPointerDeviceRepository = pointerDeviceRepository;
        this.mMagnification = magnification;
        this.threadExecutor = executor;
    }

    public final void destroyFloatingMenu() {
        IAccessibilityFloatingMenu iAccessibilityFloatingMenu = this.mFloatingMenu;
        if (iAccessibilityFloatingMenu == null) {
            return;
        }
        MenuViewLayerController menuViewLayerController = (MenuViewLayerController) iAccessibilityFloatingMenu;
        if (menuViewLayerController.mIsShowing) {
            menuViewLayerController.mIsShowing = false;
            menuViewLayerController.mWindowManager.removeView(menuViewLayerController.mMenuViewLayer);
        }
        this.mFloatingMenu = null;
    }

    public final void handleFloatingMenuVisibility() {
        int iOrdinal;
        LogUtil.i(LogUtil.TAG_COMMON, "AccessibilityFloatingMenuController", "handleFloatingMenuVisibility: mode=" + this.mBtnMode + " targets=" + this.mBtnTargets);
        if (this.mIsUserInInitialization || (iOrdinal = this.mKeyguardState.ordinal()) == 1 || iOrdinal == 3 || iOrdinal == 6 || this.mBtnMode != 1 || TextUtils.isEmpty(this.mBtnTargets)) {
            destroyFloatingMenu();
            return;
        }
        if (this.mFloatingMenu == null) {
            Context contextCreateWindowContext = this.mContext.createWindowContext(this.mDisplayManager.getDisplay(this.mDisplayTracker.getDefaultDisplayId()), 2024, null);
            contextCreateWindowContext.setTheme(R.style.Theme_SystemUI_Origin);
            WindowManager windowManager = this.mWindowManager;
            AccessibilityManager accessibilityManager = this.mAccessibilityManager;
            Executor executor = this.threadExecutor;
            MenuViewLayerController menuViewLayerController = new MenuViewLayerController();
            menuViewLayerController.mWindowManager = windowManager;
            MenuViewModel menuViewModel = new MenuViewModel();
            MutableLiveData mutableLiveData = new MutableLiveData(Collections.EMPTY_LIST);
            menuViewModel.mOriginalTargets = mutableLiveData;
            MediatorLiveData mediatorLiveData = new MediatorLiveData();
            menuViewModel.mMenuTargets = mediatorLiveData;
            menuViewModel.mSizeTypeData = new MutableLiveData();
            menuViewModel.mFadeEffectInfoData = new MutableLiveData();
            menuViewModel.mMoveToTuckedData = new MutableLiveData();
            menuViewModel.mDockTooltipData = new MutableLiveData();
            menuViewModel.mMigrationTooltipData = new MutableLiveData();
            menuViewModel.mPercentagePositionData = new MutableLiveData();
            menuViewModel.mHearingDeviceStatusData = new MutableLiveData(-1);
            MediatorLiveData mediatorLiveData2 = new MediatorLiveData(-1);
            menuViewModel.mHearingDeviceTargetIndex = mediatorLiveData2;
            menuViewModel.mPositionData = new MutableLiveData();
            MediatorLiveData mediatorLiveData3 = new MediatorLiveData(Boolean.FALSE);
            menuViewModel.mIsGuardedScene = mediatorLiveData3;
            menuViewModel.mLastMenuPosition = MenuPosition.BOTTOM_RIGHT;
            SecureSettings secureSettings = this.mSecureSettings;
            menuViewModel.mInfoRepository = new MenuInfoRepository(contextCreateWindowContext, accessibilityManager, menuViewModel, secureSettings, executor, this.mHearingAidDeviceManager);
            menuViewModel.mMoreOptionsTarget = new MoreOptionsTarget(contextCreateWindowContext);
            LiveData liveDataAsLiveData = FlowLiveDataConversions.asLiveData(this.mKeyguardInteractor.getCurrentKeyguardState());
            MenuViewModel$$ExternalSyntheticLambda0 menuViewModel$$ExternalSyntheticLambda0 = new MenuViewModel$$ExternalSyntheticLambda0(1);
            menuViewModel$$ExternalSyntheticLambda0.f$0 = menuViewModel;
            VarHandle.storeStoreFence();
            mediatorLiveData3.addSource(liveDataAsLiveData, menuViewModel$$ExternalSyntheticLambda0);
            LiveData liveDataAsLiveData2 = FlowLiveDataConversions.asLiveData(this.mKeyboardRepository.isAnyKeyboardConnected());
            LiveData liveDataAsLiveData3 = FlowLiveDataConversions.asLiveData(this.mPointerDeviceRepository.isAnyPointerDeviceConnected());
            MenuViewModel$$ExternalSyntheticLambda4 menuViewModel$$ExternalSyntheticLambda4 = new MenuViewModel$$ExternalSyntheticLambda4(0);
            menuViewModel$$ExternalSyntheticLambda4.f$0 = menuViewModel;
            menuViewModel$$ExternalSyntheticLambda4.f$1 = liveDataAsLiveData2;
            menuViewModel$$ExternalSyntheticLambda4.f$2 = liveDataAsLiveData3;
            VarHandle.storeStoreFence();
            mediatorLiveData.addSource(mutableLiveData, menuViewModel$$ExternalSyntheticLambda4);
            MenuViewModel$$ExternalSyntheticLambda5 menuViewModel$$ExternalSyntheticLambda5 = new MenuViewModel$$ExternalSyntheticLambda5(0);
            menuViewModel$$ExternalSyntheticLambda5.f$0 = menuViewModel;
            menuViewModel$$ExternalSyntheticLambda5.f$1 = liveDataAsLiveData3;
            VarHandle.storeStoreFence();
            mediatorLiveData.addSource(liveDataAsLiveData2, menuViewModel$$ExternalSyntheticLambda5);
            MenuViewModel$$ExternalSyntheticLambda5 menuViewModel$$ExternalSyntheticLambda52 = new MenuViewModel$$ExternalSyntheticLambda5(1);
            menuViewModel$$ExternalSyntheticLambda52.f$0 = menuViewModel;
            menuViewModel$$ExternalSyntheticLambda52.f$1 = liveDataAsLiveData2;
            VarHandle.storeStoreFence();
            mediatorLiveData.addSource(liveDataAsLiveData3, menuViewModel$$ExternalSyntheticLambda52);
            MenuViewModel$$ExternalSyntheticLambda4 menuViewModel$$ExternalSyntheticLambda42 = new MenuViewModel$$ExternalSyntheticLambda4(1);
            menuViewModel$$ExternalSyntheticLambda42.f$0 = menuViewModel;
            menuViewModel$$ExternalSyntheticLambda42.f$1 = liveDataAsLiveData2;
            menuViewModel$$ExternalSyntheticLambda42.f$2 = liveDataAsLiveData3;
            VarHandle.storeStoreFence();
            mediatorLiveData.addSource(mediatorLiveData3, menuViewModel$$ExternalSyntheticLambda42);
            MenuViewModel$$ExternalSyntheticLambda0 menuViewModel$$ExternalSyntheticLambda02 = new MenuViewModel$$ExternalSyntheticLambda0(0);
            menuViewModel$$ExternalSyntheticLambda02.f$0 = menuViewModel;
            VarHandle.storeStoreFence();
            mediatorLiveData2.addSource(mediatorLiveData, menuViewModel$$ExternalSyntheticLambda02);
            VarHandle.storeStoreFence();
            MenuViewAppearance menuViewAppearance = new MenuViewAppearance();
            menuViewAppearance.mPercentagePosition = new Position(0.0f, 0.0f);
            menuViewAppearance.mContext = contextCreateWindowContext;
            menuViewAppearance.mWindowManager = windowManager;
            menuViewAppearance.mRes = contextCreateWindowContext.getResources();
            menuViewAppearance.update();
            VarHandle.storeStoreFence();
            menuViewLayerController.mMenuViewLayer = new MenuViewLayer(contextCreateWindowContext, windowManager, accessibilityManager, menuViewModel, menuViewAppearance, new MenuView(contextCreateWindowContext, menuViewModel, menuViewAppearance, this.mMagnification), menuViewLayerController, secureSettings, this.mNavigationModeController);
            VarHandle.storeStoreFence();
            this.mFloatingMenu = menuViewLayerController;
        }
        MenuViewLayerController menuViewLayerController2 = (MenuViewLayerController) this.mFloatingMenu;
        if (menuViewLayerController2.mIsShowing) {
            return;
        }
        menuViewLayerController2.mIsShowing = true;
        WindowManager windowManager2 = menuViewLayerController2.mWindowManager;
        MenuViewLayer menuViewLayer = menuViewLayerController2.mMenuViewLayer;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -1, 2024, 8, -3);
        layoutParams.setTitle("FloatingMenu");
        layoutParams.receiveInsetsIgnoringZOrder = true;
        layoutParams.privateFlags |= 2097200;
        layoutParams.layoutInDisplayCutoutMode = 2;
        layoutParams.windowAnimations = android.R.style.Animation.Translucent;
        layoutParams.setFitInsetsTypes(0);
        layoutParams.layoutInDisplayCutoutMode = 3;
        windowManager2.addView(menuViewLayer, layoutParams);
    }

    public final void init() {
        AccessibilityButtonModeObserver accessibilityButtonModeObserver = this.mAccessibilityButtonModeObserver;
        this.mBtnMode = accessibilityButtonModeObserver.getCurrentAccessibilityButtonMode();
        AccessibilityButtonTargetsObserver accessibilityButtonTargetsObserver = this.mAccessibilityButtonTargetsObserver;
        this.mBtnTargets = accessibilityButtonTargetsObserver.getCurrentAccessibilityButtonTargets();
        accessibilityButtonModeObserver.addListener(this);
        accessibilityButtonTargetsObserver.addListener(this);
        CoroutineScope coroutineScope = this.mCoroutineScope;
        if (coroutineScope != null) {
            JavaAdapterKt.collectFlow(coroutineScope, this.mKeyguardInteractor.getCurrentKeyguardState(), this.mKeyguardStateConsumer);
        }
        this.mUserTracker.addCallback(this.mUserTrackerCallback, new HandlerExecutor(this.mHandler));
        this.mAccessibilityManager.registerUserInitializationCompleteCallback(this.mUserInitializationCompleteCallback);
    }

    @Override // com.android.systemui.accessibility.AccessibilityButtonModeObserver.ModeChangedListener
    public final void onAccessibilityButtonModeChanged(int i) {
        this.mBtnMode = i;
        handleFloatingMenuVisibility();
    }

    @Override // com.android.systemui.accessibility.AccessibilityButtonTargetsObserver.TargetsChangedListener
    public final void onAccessibilityButtonTargetsChanged(String str) {
        this.mBtnTargets = str;
        handleFloatingMenuVisibility();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.accessibility.floatingmenu.AccessibilityFloatingMenuController$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass1 implements UserTracker.Callback {
        public /* synthetic */ AccessibilityFloatingMenuController this$0;

        @Override // com.android.systemui.settings.UserTracker.Callback
        public final void onBeforeUserSwitching(int i) {
            AccessibilityFloatingMenuController accessibilityFloatingMenuController = this.this$0;
            accessibilityFloatingMenuController.destroyFloatingMenu();
            accessibilityFloatingMenuController.mIsUserInInitialization = true;
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onProfilesChanged(List list) {
            super.onProfilesChanged(list);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onUserChanged(int i, Context context) {
            super.onUserChanged(i, context);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onUserChanging(int i, Context context) {
            super.onUserChanging(i, context);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onUserChanging(int i, Context context, Runnable runnable) {
            super.onUserChanging(i, context, runnable);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onBeforeUserSwitching(int i, Runnable runnable) {
            super.onBeforeUserSwitching(i, runnable);
        }
    }
}
