package com.android.systemui.statusbar.window;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Insets;
import android.graphics.Rect;
import android.os.Binder;
import android.os.RemoteException;
import android.os.Trace;
import android.util.Log;
import android.view.DisplayCutout;
import android.view.IWindowManager;
import android.view.InsetsFrameProvider;
import android.view.SurfaceControl;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewRootImpl;
import android.view.WindowInsets;
import android.view.WindowManager;
import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import com.android.internal.policy.SystemBarUtils;
import com.android.systemui.Dumpable;
import com.android.systemui.R;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.animation.DelegateTransitionAnimatorController;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.MultiDisplayStatusBarLogger;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.statusbar.data.repository.StatusBarConfigurationController;
import com.android.systemui.statusbar.layout.StatusBarContentInsetsChangedListener;
import com.android.systemui.statusbar.layout.StatusBarContentInsetsProvider;
import com.android.systemui.statusbar.layout.StatusBarContentInsetsProviderImpl;
import com.android.systemui.statusbar.phone.ConfigurationControllerImpl;
import com.android.systemui.statusbar.pipeline.shared.domain.interactor.StatusBarVisibilityInteractor;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.oplusos.systemui.common.util.LogUtil;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class StatusBarWindowControllerImpl implements StatusBarWindowController, Dumpable {
    public int mBarHeight;
    public final AnonymousClass1 mConfigurationListener;
    public final StatusBarContentInsetsProvider mContentInsetsProvider;
    public final Context mContext;
    public final int mDisplayId;
    public final DumpManager mDumpManager;
    public final IWindowManager mIWindowManager;
    public boolean mIsAttached;
    public final ViewGroup mLaunchAnimationContainer;
    public final LogBuffer mLogBuffer;
    public WindowManager.LayoutParams mLp;
    public final WindowManager.LayoutParams mLpChanged;
    public final MultiDisplayStatusBarLogger mMultiDisplayLogger;
    public final StatusBarConfigurationController mStatusBarConfigurationController;
    public final StatusBarWindowView mStatusBarWindowView;
    public final WindowManager mWindowManager;
    public final State mCurrentState = new State();
    public final Binder mInsetsSourceOwner = new Binder();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.window.StatusBarWindowControllerImpl$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass1 implements ConfigurationController.ConfigurationListener {
        public /* synthetic */ StatusBarWindowControllerImpl this$0;

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onConfigChanged(Configuration configuration) {
            this.this$0.refreshStatusBarHeight();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class State {
        public boolean mForceStatusBarVisible;
        public boolean mIsLaunchAnimationRunning;
        public boolean mOngoingProcessRequiresStatusBarVisible;

        public final String toString() {
            return "mForceStatusBarVisible:" + this.mForceStatusBarVisible + " mIsLaunchAnimationRunning:" + this.mIsLaunchAnimationRunning + " mOngoingProcessRequiresStatusBarVisible:" + this.mOngoingProcessRequiresStatusBarVisible;
        }
    }

    /* renamed from: -$$Nest$msetLaunchAnimationRunning, reason: not valid java name */
    public static void m6879$$Nest$msetLaunchAnimationRunning(StatusBarWindowControllerImpl statusBarWindowControllerImpl, boolean z, String str) {
        State state = statusBarWindowControllerImpl.mCurrentState;
        if (z == state.mIsLaunchAnimationRunning) {
            return;
        }
        LogBuffer logBuffer = statusBarWindowControllerImpl.mLogBuffer;
        LogLevel logLevel = LogLevel.DEBUG;
        StatusBarWindowControllerImpl$$ExternalSyntheticLambda0 statusBarWindowControllerImpl$$ExternalSyntheticLambda0 = new StatusBarWindowControllerImpl$$ExternalSyntheticLambda0(2);
        statusBarWindowControllerImpl$$ExternalSyntheticLambda0.f$0 = z;
        VarHandle.storeStoreFence();
        logBuffer.log(str, logLevel, statusBarWindowControllerImpl$$ExternalSyntheticLambda0, new StatusBarWindowControllerImpl$$ExternalSyntheticLambda1(3));
        state.mIsLaunchAnimationRunning = z;
        statusBarWindowControllerImpl.apply(state);
    }

    public StatusBarWindowControllerImpl(Context context, StatusBarWindowViewInflater statusBarWindowViewInflater, WindowManager windowManager, StatusBarConfigurationController statusBarConfigurationController, IWindowManager iWindowManager, DumpManager dumpManager, StatusBarContentInsetsProvider statusBarContentInsetsProvider, Optional optional, LogBuffer logBuffer, int i, MultiDisplayStatusBarLogger multiDisplayStatusBarLogger) {
        this.mBarHeight = -1;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mConfigurationListener = anonymousClass1;
        this.mContext = context;
        this.mDisplayId = i;
        this.mWindowManager = windowManager;
        this.mStatusBarConfigurationController = statusBarConfigurationController;
        this.mIWindowManager = iWindowManager;
        this.mContentInsetsProvider = statusBarContentInsetsProvider;
        this.mLogBuffer = logBuffer;
        this.mMultiDisplayLogger = multiDisplayStatusBarLogger;
        StatusBarWindowView statusBarWindowViewInflate = statusBarWindowViewInflater.inflate(context);
        this.mStatusBarWindowView = statusBarWindowViewInflate;
        this.mDumpManager = dumpManager;
        this.mLaunchAnimationContainer = (ViewGroup) statusBarWindowViewInflate.findViewById(R.id.status_bar_launch_animation_container);
        this.mLpChanged = new WindowManager.LayoutParams();
        if (this.mBarHeight < 0) {
            this.mBarHeight = SystemBarUtils.getStatusBarHeight(context);
        }
        StatusBarWindowControllerImpl$$ExternalSyntheticLambda6 statusBarWindowControllerImpl$$ExternalSyntheticLambda6 = new StatusBarWindowControllerImpl$$ExternalSyntheticLambda6();
        statusBarWindowControllerImpl$$ExternalSyntheticLambda6.f$0 = this;
        VarHandle.storeStoreFence();
        optional.ifPresent(statusBarWindowControllerImpl$$ExternalSyntheticLambda6);
    }

    private String getDumpName() {
        return "StatusBarWindowController-" + this.mDisplayId;
    }

    @Override // com.android.systemui.statusbar.window.StatusBarWindowController
    public final void addViewToWindow(View view, ViewGroup.LayoutParams layoutParams) {
        this.mStatusBarWindowView.addView(view, layoutParams);
    }

    public final void apply(State state) {
        if (this.mIsAttached) {
            LogLevel logLevel = LogLevel.DEBUG;
            StatusBarWindowControllerImpl$$ExternalSyntheticLambda4 statusBarWindowControllerImpl$$ExternalSyntheticLambda4 = new StatusBarWindowControllerImpl$$ExternalSyntheticLambda4();
            statusBarWindowControllerImpl$$ExternalSyntheticLambda4.f$0 = this;
            statusBarWindowControllerImpl$$ExternalSyntheticLambda4.f$1 = state;
            VarHandle.storeStoreFence();
            this.mLogBuffer.log("StatusBarWindowController", logLevel, statusBarWindowControllerImpl$$ExternalSyntheticLambda4, new StatusBarWindowControllerImpl$$ExternalSyntheticLambda1(2));
            if (state.mForceStatusBarVisible || state.mIsLaunchAnimationRunning || state.mOngoingProcessRequiresStatusBarVisible) {
                LogUtil.i(LogUtil.TAG_STATUSBAR, "StatusBarWindowController", "applyForceStatusBarVisibleFlag show status bar:" + state);
                WindowManager.LayoutParams layoutParams = this.mLpChanged;
                layoutParams.forciblyShownTypes = layoutParams.forciblyShownTypes | WindowInsets.Type.statusBars();
            } else {
                this.mLpChanged.forciblyShownTypes &= ~WindowInsets.Type.statusBars();
            }
            this.mLpChanged.height = state.mIsLaunchAnimationRunning ? -1 : this.mBarHeight;
            for (int i = 0; i <= 3; i++) {
                int statusBarHeightForRotation = SystemBarUtils.getStatusBarHeightForRotation(this.mContext, i);
                WindowManager.LayoutParams layoutParams2 = this.mLpChanged.paramsForRotation[i];
                layoutParams2.height = state.mIsLaunchAnimationRunning ? -1 : statusBarHeightForRotation;
                InsetsFrameProvider[] insetsFrameProviderArr = layoutParams2.providedInsets;
                if (insetsFrameProviderArr != null) {
                    for (InsetsFrameProvider insetsFrameProvider : insetsFrameProviderArr) {
                        insetsFrameProvider.setInsetsSize(Insets.of(0, statusBarHeightForRotation, 0, 0));
                    }
                }
            }
            WindowManager.LayoutParams layoutParams3 = this.mLp;
            if (layoutParams3 == null || layoutParams3.copyFrom(this.mLpChanged) == 0) {
                return;
            }
            this.mWindowManager.updateViewLayout(this.mStatusBarWindowView, this.mLp);
        }
    }

    public final void attach$1() throws Resources.NotFoundException {
        int i = this.mDisplayId;
        MultiDisplayStatusBarLogger multiDisplayStatusBarLogger = this.mMultiDisplayLogger;
        this.mDumpManager.registerCriticalDumpable(getDumpName(), this);
        StatusBarWindowView statusBarWindowView = this.mStatusBarWindowView;
        StatusBarConfigurationController statusBarConfigurationController = this.mStatusBarConfigurationController;
        statusBarWindowView.setStatusBarConfigurationController(statusBarConfigurationController);
        Trace.beginSection("StatusBarWindowController.getBarLayoutParams");
        WindowManager.LayoutParams barLayoutParamsForRotation = getBarLayoutParamsForRotation(this.mContext.getDisplay().getRotation());
        barLayoutParamsForRotation.paramsForRotation = new WindowManager.LayoutParams[4];
        for (int i2 = 0; i2 <= 3; i2++) {
            barLayoutParamsForRotation.paramsForRotation[i2] = getBarLayoutParamsForRotation(i2);
        }
        this.mLp = barLayoutParamsForRotation;
        Trace.endSection();
        try {
            this.mWindowManager.addView(statusBarWindowView, this.mLp);
            multiDisplayStatusBarLogger.logStatusBarWindowAdded(i);
        } catch (WindowManager.InvalidDisplayException e) {
            multiDisplayStatusBarLogger.logStatusBarWindowAddFailure(i);
            Log.e("StatusBarWindowController", "Unable to add view to WindowManager. Display with id " + this.mContext.getDisplayId() + " doesn't exist anymore.", e);
        }
        ConfigurationControllerImpl configurationControllerImpl = (ConfigurationControllerImpl) statusBarConfigurationController;
        configurationControllerImpl.getClass();
        configurationControllerImpl.addCallback((ConfigurationController.ConfigurationListener) this.mConfigurationListener);
        refreshStatusBarHeight();
        this.mLpChanged.copyFrom(this.mLp);
        StatusBarWindowControllerImpl$$ExternalSyntheticLambda10 statusBarWindowControllerImpl$$ExternalSyntheticLambda10 = new StatusBarWindowControllerImpl$$ExternalSyntheticLambda10();
        statusBarWindowControllerImpl$$ExternalSyntheticLambda10.f$0 = this;
        VarHandle.storeStoreFence();
        StatusBarContentInsetsProviderImpl statusBarContentInsetsProviderImpl = (StatusBarContentInsetsProviderImpl) this.mContentInsetsProvider;
        statusBarContentInsetsProviderImpl.getClass();
        statusBarContentInsetsProviderImpl.addCallback((StatusBarContentInsetsChangedListener) statusBarWindowControllerImpl$$ExternalSyntheticLambda10);
        calculateStatusBarLocationsForAllRotations();
        this.mIsAttached = true;
        apply(this.mCurrentState);
    }

    public final void calculateStatusBarLocationsForAllRotations() {
        DisplayCutout cutout = this.mContext.getDisplay().getCutout();
        StatusBarContentInsetsProvider statusBarContentInsetsProvider = this.mContentInsetsProvider;
        try {
            this.mIWindowManager.updateStaticPrivacyIndicatorBounds(this.mContext.getDisplayId(), new Rect[]{statusBarContentInsetsProvider.getBoundingRectForPrivacyChipForRotation(0, cutout), statusBarContentInsetsProvider.getBoundingRectForPrivacyChipForRotation(1, cutout), statusBarContentInsetsProvider.getBoundingRectForPrivacyChipForRotation(2, cutout), statusBarContentInsetsProvider.getBoundingRectForPrivacyChipForRotation(3, cutout)});
        } catch (RemoteException unused) {
        }
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println(getDumpName());
        StatusBarWindowView statusBarWindowView = this.mStatusBarWindowView;
        if (statusBarWindowView == null || statusBarWindowView.getViewRootImpl() == null) {
            return;
        }
        statusBarWindowView.getViewRootImpl().dump("  ", printWriter);
    }

    @Override // com.android.systemui.statusbar.window.StatusBarWindowController
    public View getBackgroundView() {
        return this.mStatusBarWindowView.findViewById(R.id.status_bar_container);
    }

    public final WindowManager.LayoutParams getBarLayoutParamsForRotation(int i) throws Resources.NotFoundException {
        int statusBarHeightForRotation = SystemBarUtils.getStatusBarHeightForRotation(this.mContext, i);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, statusBarHeightForRotation, 2000, -2147483640, -3);
        layoutParams.token = new Binder();
        layoutParams.gravity = 48;
        layoutParams.setFitInsetsTypes(0);
        int i2 = this.mDisplayId;
        layoutParams.setTitle(StatusBarVisibilityInteractor.TRACK_GROUP.concat(i2 == 0 ? "" : ActionsConstraints$$ExternalSyntheticOutline0.m(i2, "(displayId=", ")")));
        layoutParams.packageName = this.mContext.getPackageName();
        layoutParams.layoutInDisplayCutoutMode = 3;
        InsetsFrameProvider insetsFrameProvider = new InsetsFrameProvider(this.mInsetsSourceOwner, 0, WindowInsets.Type.mandatorySystemGestures());
        int dimensionPixelSize = this.mContext.getResources().getDimensionPixelSize(android.R.dimen.indeterminate_progress_alpha_13);
        if (dimensionPixelSize > 0) {
            insetsFrameProvider.setMinimalInsetsSizeInDisplayCutoutSafe(Insets.of(0, dimensionPixelSize, 0, 0));
        }
        layoutParams.providedInsets = new InsetsFrameProvider[]{new InsetsFrameProvider(this.mInsetsSourceOwner, 0, WindowInsets.Type.statusBars()).setInsetsSize(Insets.of(0, statusBarHeightForRotation, 0, 0)), new InsetsFrameProvider(this.mInsetsSourceOwner, 0, WindowInsets.Type.tappableElement()).setInsetsSize(Insets.of(0, statusBarHeightForRotation, 0, 0)), insetsFrameProvider};
        return layoutParams;
    }

    @Override // com.android.systemui.statusbar.window.StatusBarWindowController
    public int getStatusBarHeight() {
        return this.mBarHeight;
    }

    @Override // com.android.systemui.statusbar.window.StatusBarWindowController
    public View getStatusBarWindowView() {
        return this.mStatusBarWindowView;
    }

    public final void refreshStatusBarHeight() {
        Trace.beginSection("StatusBarWindowController#refreshStatusBarHeight");
        try {
            int statusBarHeight = SystemBarUtils.getStatusBarHeight(this.mContext);
            if (this.mBarHeight != statusBarHeight) {
                this.mBarHeight = statusBarHeight;
                apply(this.mCurrentState);
            }
        } finally {
            Trace.endSection();
        }
    }

    @Override // com.android.systemui.statusbar.window.StatusBarWindowController
    public final void setForceStatusBarVisible(boolean z, String str) {
        LogLevel logLevel = LogLevel.DEBUG;
        StatusBarWindowControllerImpl$$ExternalSyntheticLambda0 statusBarWindowControllerImpl$$ExternalSyntheticLambda0 = new StatusBarWindowControllerImpl$$ExternalSyntheticLambda0(0);
        statusBarWindowControllerImpl$$ExternalSyntheticLambda0.f$0 = z;
        VarHandle.storeStoreFence();
        this.mLogBuffer.log(str, logLevel, statusBarWindowControllerImpl$$ExternalSyntheticLambda0, new StatusBarWindowControllerImpl$$ExternalSyntheticLambda1(0));
        State state = this.mCurrentState;
        state.mForceStatusBarVisible = z;
        apply(state);
    }

    @Override // com.android.systemui.statusbar.window.StatusBarWindowController
    public void setFrameRatePowerSavingsBalanced(boolean z) {
        SurfaceControl surfaceControl;
        int i = !z ? 1 : 0;
        ViewRootImpl viewRootImpl = this.mStatusBarWindowView.getViewRootImpl();
        if (viewRootImpl != null && (surfaceControl = viewRootImpl.getSurfaceControl()) != null && surfaceControl.isValid()) {
            try {
                new SurfaceControl.Transaction().setFrameRateCategory(surfaceControl, i, false).apply();
            } catch (Exception e) {
                Log.w("StatusBarWindowController", "Unable to set status bar frame rate category", e);
            }
        }
        this.mLpChanged.setFrameRatePowerSavingsBalanced(z);
        WindowManager.LayoutParams[] layoutParamsArr = this.mLpChanged.paramsForRotation;
        if (layoutParamsArr != null) {
            for (WindowManager.LayoutParams layoutParams : layoutParamsArr) {
                if (layoutParams != null) {
                    layoutParams.setFrameRatePowerSavingsBalanced(z);
                }
            }
        }
        apply(this.mCurrentState);
    }

    @Override // com.android.systemui.statusbar.window.StatusBarWindowController
    public final void setOngoingProcessRequiresStatusBarVisible(boolean z, String str) {
        LogLevel logLevel = LogLevel.DEBUG;
        StatusBarWindowControllerImpl$$ExternalSyntheticLambda0 statusBarWindowControllerImpl$$ExternalSyntheticLambda0 = new StatusBarWindowControllerImpl$$ExternalSyntheticLambda0(1);
        statusBarWindowControllerImpl$$ExternalSyntheticLambda0.f$0 = z;
        VarHandle.storeStoreFence();
        this.mLogBuffer.log(str, logLevel, statusBarWindowControllerImpl$$ExternalSyntheticLambda0, new StatusBarWindowControllerImpl$$ExternalSyntheticLambda1(1));
        State state = this.mCurrentState;
        state.mOngoingProcessRequiresStatusBarVisible = z;
        apply(state);
    }

    public final void stop() {
        int i = this.mDisplayId;
        MultiDisplayStatusBarLogger multiDisplayStatusBarLogger = this.mMultiDisplayLogger;
        this.mDumpManager.unregisterDumpable(getDumpName());
        try {
            this.mWindowManager.removeView(this.mStatusBarWindowView);
            multiDisplayStatusBarLogger.logStatusBarWindowRemoved(i);
        } catch (IllegalArgumentException e) {
            multiDisplayStatusBarLogger.logStatusBarWindowRemoveFailure(i);
            Log.e("StatusBarWindowController", "Failed to remove View from WindowManager. View was not attached", e);
        }
        ConfigurationControllerImpl configurationControllerImpl = (ConfigurationControllerImpl) this.mStatusBarConfigurationController;
        configurationControllerImpl.getClass();
        configurationControllerImpl.removeCallback((ConfigurationController.ConfigurationListener) this.mConfigurationListener);
    }

    @Override // com.android.systemui.statusbar.window.StatusBarWindowController
    public final Optional wrapAnimationControllerIfInStatusBar(View view, final ActivityTransitionAnimator.Controller controller) {
        if (controller.isSeedlingAnimator() || view != this.mStatusBarWindowView) {
            return Optional.empty();
        }
        controller.setTransitionContainer(this.mLaunchAnimationContainer);
        return Optional.of(new DelegateTransitionAnimatorController(controller) { // from class: com.android.systemui.statusbar.window.StatusBarWindowControllerImpl.2
            @Override // com.android.systemui.animation.DelegateTransitionAnimatorController, com.android.systemui.animation.TransitionAnimator.Controller
            public final void onTransitionAnimationEnd(boolean z) {
                getDelegate().onTransitionAnimationEnd(z);
                StatusBarWindowControllerImpl.m6879$$Nest$msetLaunchAnimationRunning(StatusBarWindowControllerImpl.this, false, controller.toString());
            }

            @Override // com.android.systemui.animation.DelegateTransitionAnimatorController, com.android.systemui.animation.TransitionAnimator.Controller
            public final void onTransitionAnimationStart(boolean z) {
                getDelegate().onTransitionAnimationStart(z);
                StatusBarWindowControllerImpl.m6879$$Nest$msetLaunchAnimationRunning(StatusBarWindowControllerImpl.this, true, controller.toString());
            }
        });
    }
}
