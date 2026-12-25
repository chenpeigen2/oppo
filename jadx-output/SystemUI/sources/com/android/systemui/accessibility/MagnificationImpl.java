package com.android.systemui.accessibility;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.hardware.biometrics.IBiometricContextListener;
import android.hardware.display.DisplayManager;
import android.hardware.fingerprint.IUdfpsRefreshRateRequestCallback;
import android.hardware.input.InputManager;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.SparseArray;
import android.view.Display;
import android.view.IWindowManager;
import android.view.SurfaceControl;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.AccelerateInterpolator;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.graphics.SfVsyncFrameCallbackProvider;
import com.android.systemui.LauncherProxyService;
import com.android.systemui.R;
import com.android.systemui.accessibility.MagnificationSettingsController;
import com.android.systemui.accessibility.floatingmenu.AccessibilityTargetAdapter;
import com.android.systemui.accessibility.floatingmenu.AccessibilityTargetAdapter$$ExternalSyntheticLambda0;
import com.android.systemui.model.SysUiState;
import com.android.systemui.model.SysUiStateImpl;
import com.android.systemui.settings.DisplayTracker;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.util.settings.SecureSettings;
import com.android.systemui.utils.windowmanager.WindowManagerProvider;
import com.android.systemui.utils.windowmanager.WindowManagerProviderImpl;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class MagnificationImpl implements Magnification, CommandQueue.Callbacks {
    public final AccessibilityLogger mA11yLogger;
    public final AccessibilityManager mAccessibilityManager;
    public final CommandQueue mCommandQueue;
    public final DisplayTracker mDisplayTracker;
    public final List mEnabledListeners;
    public final Executor mExecutor;

    @VisibleForTesting
    DisplayIdIndexSupplier mFullscreenMagnificationControllerSupplier;
    public final AnonymousClass1 mHandler;
    public final LauncherProxyService mLauncherProxyService;
    public MagnificationConnectionImpl mMagnificationConnectionImpl;

    @VisibleForTesting
    final MagnificationSettingsController.Callback mMagnificationSettingsControllerCallback;

    @VisibleForTesting
    DisplayIdIndexSupplier mMagnificationSettingsSupplier;
    public final ModeSwitchesController mModeSwitchesController;
    public final SysUiState mSysUiState;

    @VisibleForTesting
    SparseArray<SparseArray<Float>> mUsersScales;

    @VisibleForTesting
    DisplayIdIndexSupplier mWindowMagnificationControllerSupplier;

    @VisibleForTesting
    final WindowMagnifierCallback mWindowMagnifierCallback;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.accessibility.MagnificationImpl$2, reason: invalid class name */
    public final class AnonymousClass2 implements LauncherProxyService.LauncherProxyListener {
        public /* synthetic */ MagnificationImpl this$0;

        @Override // com.android.systemui.LauncherProxyService.LauncherProxyListener
        public final void onConnectionChanged(boolean z) {
            if (z) {
                MagnificationImpl magnificationImpl = this.this$0;
                DisplayIdIndexSupplier displayIdIndexSupplier = magnificationImpl.mWindowMagnificationControllerSupplier;
                DisplayTracker displayTracker = magnificationImpl.mDisplayTracker;
                WindowMagnificationController windowMagnificationController = (WindowMagnificationController) displayIdIndexSupplier.mSparseArray.get(displayTracker.getDefaultDisplayId());
                if (windowMagnificationController != null) {
                    windowMagnificationController.updateSysUIState(true);
                    return;
                }
                ((SysUiStateImpl) magnificationImpl.mSysUiState.setFlag(524288L, false)).commitUpdate(displayTracker.getDefaultDisplayId());
            }
        }

        @Override // com.android.systemui.LauncherProxyService.LauncherProxyListener
        public /* bridge */ /* synthetic */ void setAssistantOverridesRequested(int[] iArr) {
            super.setAssistantOverridesRequested(iArr);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.accessibility.MagnificationImpl$3, reason: invalid class name */
    public final class AnonymousClass3 implements WindowMagnifierCallback, MagnificationSettingsController.Callback {
        public /* synthetic */ MagnificationImpl this$0;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class FullscreenMagnificationControllerSupplier extends DisplayIdIndexSupplier {
        public Context mContext;
        public DisplayManager mDisplayManager;
        public Executor mExecutor;
        public AnonymousClass1 mHandler;
        public IWindowManager mIWindowManager;
        public WindowManagerProvider mWindowManagerProvider;

        @Override // com.android.systemui.accessibility.DisplayIdIndexSupplier
        public final Object createInstance(Display display) {
            Context contextCreateWindowContext = this.mContext.createWindowContext(display, 2032, null);
            MagnificationImpl$WindowMagnificationControllerSupplier$$ExternalSyntheticLambda0 magnificationImpl$WindowMagnificationControllerSupplier$$ExternalSyntheticLambda0 = new MagnificationImpl$WindowMagnificationControllerSupplier$$ExternalSyntheticLambda0(1);
            magnificationImpl$WindowMagnificationControllerSupplier$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            contextCreateWindowContext.setTheme(R.style.Theme_SystemUI);
            return new FullscreenMagnificationController(contextCreateWindowContext, this.mHandler, this.mExecutor, this.mDisplayManager, (AccessibilityManager) contextCreateWindowContext.getSystemService(AccessibilityManager.class), ((WindowManagerProviderImpl) this.mWindowManagerProvider).getWindowManager(contextCreateWindowContext), this.mIWindowManager, magnificationImpl$WindowMagnificationControllerSupplier$$ExternalSyntheticLambda0, new SurfaceControl.Transaction());
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SettingsSupplier extends DisplayIdIndexSupplier {
        public AccessibilityLogger mA11yLogger;
        public Context mContext;
        public SecureSettings mSecureSettings;
        public AnonymousClass3 mSettingsControllerCallback;
        public WindowManagerProvider mWindowManagerProvider;

        @Override // com.android.systemui.accessibility.DisplayIdIndexSupplier
        public final Object createInstance(Display display) {
            Context contextCreateWindowContext = this.mContext.createWindowContext(display, 2032, null);
            contextCreateWindowContext.setTheme(R.style.Theme_SystemUI);
            return new MagnificationSettingsController(contextCreateWindowContext, new SfVsyncFrameCallbackProvider(), this.mSettingsControllerCallback, this.mSecureSettings, this.mWindowManagerProvider, null, this.mA11yLogger);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class WindowMagnificationControllerSupplier extends DisplayIdIndexSupplier {
        public Context mContext;
        public AnonymousClass1 mHandler;
        public InputManager mInputManager;
        public SecureSettings mSecureSettings;
        public SysUiState mSysUiState;
        public AnonymousClass3 mWindowMagnifierCallback;
        public WindowManagerProvider mWindowManagerProvider;

        @Override // com.android.systemui.accessibility.DisplayIdIndexSupplier
        public final Object createInstance(Display display) {
            Context contextCreateWindowContext = this.mContext.createWindowContext(display, 2032, null);
            WindowManager windowManager = ((WindowManagerProviderImpl) this.mWindowManagerProvider).getWindowManager(contextCreateWindowContext);
            contextCreateWindowContext.setTheme(R.style.Theme_SystemUI);
            MagnificationImpl$WindowMagnificationControllerSupplier$$ExternalSyntheticLambda0 magnificationImpl$WindowMagnificationControllerSupplier$$ExternalSyntheticLambda0 = new MagnificationImpl$WindowMagnificationControllerSupplier$$ExternalSyntheticLambda0(0);
            magnificationImpl$WindowMagnificationControllerSupplier$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            AnonymousClass1 anonymousClass1 = this.mHandler;
            Resources resources = contextCreateWindowContext.getResources();
            ValueAnimator valueAnimator = new ValueAnimator();
            valueAnimator.setDuration(resources.getInteger(android.R.integer.config_longAnimTime));
            valueAnimator.setInterpolator(new AccelerateInterpolator(2.5f));
            valueAnimator.setFloatValues(0.0f, 1.0f);
            return new WindowMagnificationController(contextCreateWindowContext, anonymousClass1, new WindowMagnificationAnimationController(contextCreateWindowContext, valueAnimator), new SurfaceControl.Transaction(), this.mWindowMagnifierCallback, this.mSysUiState, this.mSecureSettings, magnificationImpl$WindowMagnificationControllerSupplier$$ExternalSyntheticLambda0, windowManager, this.mInputManager);
        }
    }

    /* JADX WARN: Type inference failed for: r7v0, types: [com.android.systemui.accessibility.MagnificationImpl$1] */
    @VisibleForTesting
    public MagnificationImpl(Context context, Looper looper, Executor executor, CommandQueue commandQueue, ModeSwitchesController modeSwitchesController, SysUiState sysUiState, LauncherProxyService launcherProxyService, SecureSettings secureSettings, DisplayTracker displayTracker, DisplayManager displayManager, AccessibilityLogger accessibilityLogger, IWindowManager iWindowManager, AccessibilityManager accessibilityManager, WindowManagerProvider windowManagerProvider, InputManager inputManager) {
        this.mUsersScales = new SparseArray<>();
        this.mEnabledListeners = new ArrayList();
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        this.mWindowMagnifierCallback = anonymousClass3;
        AnonymousClass3 anonymousClass32 = new AnonymousClass3();
        anonymousClass32.this$0 = this;
        VarHandle.storeStoreFence();
        this.mMagnificationSettingsControllerCallback = anonymousClass32;
        ?? r7 = new Handler(looper) { // from class: com.android.systemui.accessibility.MagnificationImpl.1
            @Override // android.os.Handler
            public final void handleMessage(Message message) throws Resources.NotFoundException {
                MagnificationModeSwitch magnificationModeSwitch;
                if (message.what == 1) {
                    int i = message.arg1;
                    int i2 = message.arg2;
                    MagnificationImpl magnificationImpl = MagnificationImpl.this;
                    MagnificationSettingsController magnificationSettingsController = (MagnificationSettingsController) magnificationImpl.mMagnificationSettingsSupplier.get(i);
                    if ((magnificationSettingsController != null ? magnificationSettingsController.mWindowMagnificationSettings.mIsVisible : false) || (magnificationModeSwitch = (MagnificationModeSwitch) magnificationImpl.mModeSwitchesController.mSwitchSupplier.get(i)) == null) {
                        return;
                    }
                    magnificationModeSwitch.showButton(i2, true);
                }
            }
        };
        this.mHandler = r7;
        this.mExecutor = executor;
        this.mAccessibilityManager = accessibilityManager;
        this.mCommandQueue = commandQueue;
        this.mModeSwitchesController = modeSwitchesController;
        this.mSysUiState = sysUiState;
        this.mLauncherProxyService = launcherProxyService;
        this.mDisplayTracker = displayTracker;
        this.mA11yLogger = accessibilityLogger;
        WindowMagnificationControllerSupplier windowMagnificationControllerSupplier = new WindowMagnificationControllerSupplier(displayManager);
        windowMagnificationControllerSupplier.mContext = context;
        windowMagnificationControllerSupplier.mHandler = r7;
        windowMagnificationControllerSupplier.mWindowMagnifierCallback = anonymousClass3;
        windowMagnificationControllerSupplier.mSysUiState = sysUiState;
        windowMagnificationControllerSupplier.mSecureSettings = secureSettings;
        windowMagnificationControllerSupplier.mWindowManagerProvider = windowManagerProvider;
        windowMagnificationControllerSupplier.mInputManager = inputManager;
        VarHandle.storeStoreFence();
        this.mWindowMagnificationControllerSupplier = windowMagnificationControllerSupplier;
        FullscreenMagnificationControllerSupplier fullscreenMagnificationControllerSupplier = new FullscreenMagnificationControllerSupplier(displayManager);
        fullscreenMagnificationControllerSupplier.mContext = context;
        fullscreenMagnificationControllerSupplier.mHandler = r7;
        fullscreenMagnificationControllerSupplier.mExecutor = executor;
        fullscreenMagnificationControllerSupplier.mDisplayManager = displayManager;
        fullscreenMagnificationControllerSupplier.mIWindowManager = iWindowManager;
        fullscreenMagnificationControllerSupplier.mWindowManagerProvider = windowManagerProvider;
        VarHandle.storeStoreFence();
        this.mFullscreenMagnificationControllerSupplier = fullscreenMagnificationControllerSupplier;
        SettingsSupplier settingsSupplier = new SettingsSupplier(displayManager);
        settingsSupplier.mContext = context;
        settingsSupplier.mSettingsControllerCallback = anonymousClass32;
        settingsSupplier.mSecureSettings = secureSettings;
        settingsSupplier.mWindowManagerProvider = windowManagerProvider;
        settingsSupplier.mA11yLogger = accessibilityLogger;
        VarHandle.storeStoreFence();
        this.mMagnificationSettingsSupplier = settingsSupplier;
        MagnificationImpl$$ExternalSyntheticLambda1 magnificationImpl$$ExternalSyntheticLambda1 = new MagnificationImpl$$ExternalSyntheticLambda1();
        magnificationImpl$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        modeSwitchesController.setClickListenerDelegate(magnificationImpl$$ExternalSyntheticLambda1);
    }

    @Override // com.android.systemui.CoreStartable, com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("Magnification");
        DisplayIdIndexSupplier displayIdIndexSupplier = this.mWindowMagnificationControllerSupplier;
        MagnificationImpl$$ExternalSyntheticLambda0 magnificationImpl$$ExternalSyntheticLambda0 = new MagnificationImpl$$ExternalSyntheticLambda0();
        magnificationImpl$$ExternalSyntheticLambda0.f$0 = printWriter;
        VarHandle.storeStoreFence();
        for (int i = 0; i < displayIdIndexSupplier.mSparseArray.size(); i++) {
            magnificationImpl$$ExternalSyntheticLambda0.accept(displayIdIndexSupplier.mSparseArray.valueAt(i));
        }
    }

    public final boolean isAnyMagnificationActivated(int i) {
        WindowMagnificationController windowMagnificationController = (WindowMagnificationController) this.mWindowMagnificationControllerSupplier.get(i);
        if (windowMagnificationController != null && windowMagnificationController.isActivated()) {
            return true;
        }
        FullscreenMagnificationController fullscreenMagnificationController = (FullscreenMagnificationController) this.mFullscreenMagnificationControllerSupplier.get(i);
        return fullscreenMagnificationController != null && fullscreenMagnificationController.isActivated();
    }

    public final void notifyEnabledListeners(int i) {
        Iterator it = this.mEnabledListeners.iterator();
        while (it.hasNext()) {
            AccessibilityTargetAdapter accessibilityTargetAdapter = ((AccessibilityTargetAdapter$$ExternalSyntheticLambda0) it.next()).f$0;
            if (i == accessibilityTargetAdapter.mContext.getDisplayId()) {
                accessibilityTargetAdapter.notifyDataSetChanged();
            }
        }
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void onDisplayRemoved(int i) {
        this.mMagnificationSettingsSupplier.mSparseArray.remove(i);
        ModeSwitchesController modeSwitchesController = this.mModeSwitchesController;
        MagnificationModeSwitch magnificationModeSwitch = (MagnificationModeSwitch) modeSwitchesController.mSwitchSupplier.get(i);
        if (magnificationModeSwitch != null) {
            magnificationModeSwitch.removeButton();
        }
        modeSwitchesController.mSwitchSupplier.mSparseArray.remove(i);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void requestMagnificationConnection(boolean z) {
        if (!z) {
            this.mAccessibilityManager.setMagnificationConnection(null);
            return;
        }
        if (this.mMagnificationConnectionImpl == null) {
            this.mMagnificationConnectionImpl = new MagnificationConnectionImpl(this, this.mHandler);
        }
        this.mAccessibilityManager.setMagnificationConnection(this.mMagnificationConnectionImpl);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public /* bridge */ /* synthetic */ void setBiometricContextListener(IBiometricContextListener iBiometricContextListener) {
        super.setBiometricContextListener(iBiometricContextListener);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public /* bridge */ /* synthetic */ void setQsTiles(String[] strArr) {
        super.setQsTiles(strArr);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public /* bridge */ /* synthetic */ void setSplitscreenFocus(boolean z) {
        super.setSplitscreenFocus(z);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public /* bridge */ /* synthetic */ void setTopAppHidesStatusBar(boolean z) {
        super.setTopAppHidesStatusBar(z);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public /* bridge */ /* synthetic */ void setUdfpsRefreshRateCallback(IUdfpsRefreshRateRequestCallback iUdfpsRefreshRateRequestCallback) {
        super.setUdfpsRefreshRateCallback(iUdfpsRefreshRateRequestCallback);
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        this.mCommandQueue.addCallback((CommandQueue.Callbacks) this);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mLauncherProxyService.addCallback((LauncherProxyService.LauncherProxyListener) anonymousClass2);
    }

    public final void toggleSettingsPanelVisibility(int i) throws Resources.NotFoundException {
        MagnificationSettingsController magnificationSettingsController = (MagnificationSettingsController) this.mMagnificationSettingsSupplier.get(i);
        if (magnificationSettingsController != null) {
            if (!magnificationSettingsController.mWindowMagnificationSettings.mIsVisible) {
                magnificationSettingsController.onConfigurationChanged(magnificationSettingsController.mContext.getResources().getConfiguration());
                magnificationSettingsController.mContext.registerComponentCallbacks(magnificationSettingsController);
            }
            WindowMagnificationSettings windowMagnificationSettings = magnificationSettingsController.mWindowMagnificationSettings;
            if (windowMagnificationSettings.mIsVisible) {
                windowMagnificationSettings.hideSettingPanel(true);
            } else {
                windowMagnificationSettings.showSettingPanel(true);
            }
        }
    }

    public MagnificationImpl(Context context, Handler handler, Executor executor, CommandQueue commandQueue, ModeSwitchesController modeSwitchesController, SysUiState sysUiState, LauncherProxyService launcherProxyService, SecureSettings secureSettings, DisplayTracker displayTracker, DisplayManager displayManager, AccessibilityLogger accessibilityLogger, IWindowManager iWindowManager, AccessibilityManager accessibilityManager, WindowManagerProvider windowManagerProvider, InputManager inputManager) {
        this(context, handler.getLooper(), executor, commandQueue, modeSwitchesController, sysUiState, launcherProxyService, secureSettings, displayTracker, displayManager, accessibilityLogger, iWindowManager, accessibilityManager, windowManagerProvider, inputManager);
    }
}
