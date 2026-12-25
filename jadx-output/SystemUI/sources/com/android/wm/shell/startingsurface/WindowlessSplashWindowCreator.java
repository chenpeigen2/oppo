package com.android.wm.shell.startingsurface;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.graphics.Rect;
import android.hardware.display.DisplayManager;
import android.os.Binder;
import android.os.SystemClock;
import android.util.Slog;
import android.view.Display;
import android.view.SurfaceControl;
import android.view.SurfaceControlViewHost;
import android.view.WindowManager;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.window.OplusStartingWindowExtendedInfo;
import android.window.SplashScreenView;
import android.window.StartingWindowInfo;
import android.window.StartingWindowRemovalInfo;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.shared.TransactionPool;
import com.android.wm.shell.startingsurface.StartingSurfaceDrawer;
import java.lang.invoke.VarHandle;
import java.util.function.Supplier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
class WindowlessSplashWindowCreator extends AbsSplashWindowCreator {
    private static final int QUICK_START_FADEOUT_DURATION_MS = 250;
    private static final PathInterpolator QUICK_START_FADEOUT_INTERPOLATOR = new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f);
    private StartingSurfaceDrawerExt mExt;
    private final TransactionPool mTransactionPool;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    class SplashWindowRecord extends StartingSurfaceDrawer.StartingWindowRecord {
        private SurfaceControl mChildSurface;
        private final long mCreateTime;
        private final boolean mIsQuickStart;
        private boolean mSetSplashScreen;
        private SplashScreenView mSplashView;
        private SurfaceControlViewHost mViewHost;

        public SplashWindowRecord(SurfaceControlViewHost surfaceControlViewHost, SplashScreenView splashScreenView, SurfaceControl surfaceControl, int i, boolean z) {
            this.mViewHost = surfaceControlViewHost;
            this.mSplashView = splashScreenView;
            this.mChildSurface = surfaceControl;
            this.mBGColor = i;
            this.mIsQuickStart = z;
            this.mCreateTime = SystemClock.uptimeMillis();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$applyFadeoutAnimationForQuickStart$0(ValueAnimator valueAnimator, SurfaceControl.Transaction transaction, ValueAnimator valueAnimator2) {
            SurfaceControl surfaceControl = this.mChildSurface;
            if (surfaceControl == null || !surfaceControl.isValid()) {
                valueAnimator.cancel();
            } else {
                transaction.setAlpha(this.mChildSurface, ((Float) valueAnimator2.getAnimatedValue()).floatValue());
                transaction.apply();
            }
        }

        public void applyFadeoutAnimationForQuickStart() {
            final ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            valueAnimatorOfFloat.setDuration(250L);
            valueAnimatorOfFloat.setInterpolator(WindowlessSplashWindowCreator.QUICK_START_FADEOUT_INTERPOLATOR);
            final SurfaceControl.Transaction transactionAcquire = WindowlessSplashWindowCreator.this.mTransactionPool.acquire();
            WindowlessSplashWindowCreator$SplashWindowRecord$$ExternalSyntheticLambda1 windowlessSplashWindowCreator$SplashWindowRecord$$ExternalSyntheticLambda1 = new WindowlessSplashWindowCreator$SplashWindowRecord$$ExternalSyntheticLambda1();
            windowlessSplashWindowCreator$SplashWindowRecord$$ExternalSyntheticLambda1.f$0 = this;
            windowlessSplashWindowCreator$SplashWindowRecord$$ExternalSyntheticLambda1.f$1 = valueAnimatorOfFloat;
            windowlessSplashWindowCreator$SplashWindowRecord$$ExternalSyntheticLambda1.f$2 = transactionAcquire;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat.addUpdateListener(windowlessSplashWindowCreator$SplashWindowRecord$$ExternalSyntheticLambda1);
            valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.startingsurface.WindowlessSplashWindowCreator.SplashWindowRecord.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                    onAnimationEnd(animator);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    WindowlessSplashWindowCreator.this.mTransactionPool.release(transactionAcquire);
                    SplashWindowRecord.this.release();
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    if (SplashWindowRecord.this.mChildSurface == null || !SplashWindowRecord.this.mChildSurface.isValid()) {
                        valueAnimatorOfFloat.cancel();
                    }
                }
            });
            valueAnimatorOfFloat.start();
        }

        public void release() {
            if (this.mChildSurface != null) {
                SurfaceControl.Transaction transactionAcquire = WindowlessSplashWindowCreator.this.mTransactionPool.acquire();
                transactionAcquire.remove(this.mChildSurface).apply();
                WindowlessSplashWindowCreator.this.mTransactionPool.release(transactionAcquire);
                this.mChildSurface = null;
            }
            SurfaceControlViewHost surfaceControlViewHost = this.mViewHost;
            if (surfaceControlViewHost != null) {
                surfaceControlViewHost.release();
                this.mViewHost = null;
            }
        }

        @Override // com.android.wm.shell.startingsurface.StartingSurfaceDrawer.StartingWindowRecord
        public boolean removeIfPossible(StartingWindowRemovalInfo startingWindowRemovalInfo, boolean z) {
            if (z) {
                release();
                return true;
            }
            if (this.mIsQuickStart) {
                applyFadeoutAnimationForQuickStart();
                return true;
            }
            SplashscreenContentDrawer splashscreenContentDrawer = WindowlessSplashWindowCreator.this.mSplashscreenContentDrawer;
            SplashScreenView splashScreenView = this.mSplashView;
            SurfaceControl surfaceControl = startingWindowRemovalInfo.windowAnimationLeash;
            Rect rect = startingWindowRemovalInfo.mainFrame;
            WindowlessSplashWindowCreator$SplashWindowRecord$$ExternalSyntheticLambda0 windowlessSplashWindowCreator$SplashWindowRecord$$ExternalSyntheticLambda0 = new WindowlessSplashWindowCreator$SplashWindowRecord$$ExternalSyntheticLambda0();
            windowlessSplashWindowCreator$SplashWindowRecord$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            splashscreenContentDrawer.applyExitAnimation(splashScreenView, surfaceControl, rect, windowlessSplashWindowCreator$SplashWindowRecord$$ExternalSyntheticLambda0, this.mCreateTime, 0.0f);
            return true;
        }

        public void setSplashScreenView(SplashScreenView splashScreenView) {
            if (this.mSetSplashScreen) {
                return;
            }
            this.mSplashView = splashScreenView;
            this.mBGColor = splashScreenView != null ? splashScreenView.getInitBackgroundColor() : 0;
            this.mSetSplashScreen = true;
        }
    }

    public WindowlessSplashWindowCreator(SplashscreenContentDrawer splashscreenContentDrawer, Context context, ShellExecutor shellExecutor, DisplayManager displayManager, StartingSurfaceDrawer.StartingWindowRecordManager startingWindowRecordManager, TransactionPool transactionPool) {
        super(splashscreenContentDrawer, context, shellExecutor, displayManager, startingWindowRecordManager);
        this.mExt = new StartingSurfaceDrawerExt();
        this.mTransactionPool = transactionPool;
    }

    private /* synthetic */ void lambda$addQuickSplashScreenStartingWindow$1(SplashScreenViewSupplier splashScreenViewSupplier, ActivityManager.RunningTaskInfo runningTaskInfo, Context context, StartingWindowInfo startingWindowInfo, int i, FrameLayout frameLayout) {
        SplashScreenView splashScreenView = splashScreenViewSupplier.get();
        StartingSurfaceDrawer.StartingWindowRecord record = this.mStartingWindowRecordManager.getRecord(runningTaskInfo.taskId);
        SplashWindowRecord splashWindowRecord = record instanceof SplashWindowRecord ? (SplashWindowRecord) record : null;
        if (splashWindowRecord != null) {
            if (splashScreenView != null) {
                try {
                    this.mExt.handleSplashScreenView(context, splashScreenView, startingWindowInfo, i);
                    frameLayout.addView(splashScreenView);
                } catch (RuntimeException e) {
                    Slog.w(StartingWindowController.TAG, "failed set content view to starting window at taskId: " + runningTaskInfo.taskId, e);
                    splashScreenView = null;
                }
            }
            splashWindowRecord.setSplashScreenView(splashScreenView);
        }
    }

    private /* synthetic */ void lambda$addStartingWindowForQuickStart$0(SplashScreenViewSupplier splashScreenViewSupplier, ActivityManager.RunningTaskInfo runningTaskInfo, FrameLayout frameLayout) {
        SplashScreenView splashScreenView = splashScreenViewSupplier.get();
        StartingSurfaceDrawer.StartingWindowRecord record = this.mStartingWindowRecordManager.getRecord(runningTaskInfo.taskId);
        SplashWindowRecord splashWindowRecord = record instanceof SplashWindowRecord ? (SplashWindowRecord) record : null;
        if (splashWindowRecord != null) {
            if (splashScreenView != null) {
                try {
                    frameLayout.addView(splashScreenView);
                } catch (RuntimeException e) {
                    Slog.w(StartingWindowController.TAG, "failed set content view to starting window at taskId: " + runningTaskInfo.taskId, e);
                    splashScreenView = null;
                }
            }
            splashWindowRecord.setSplashScreenView(splashScreenView);
        }
    }

    public void addQuickSplashScreenStartingWindow(StartingWindowInfo startingWindowInfo, SurfaceControl surfaceControl, int i) {
        ActivityManager.RunningTaskInfo runningTaskInfo = startingWindowInfo.taskInfo;
        ActivityInfo activityInfo = startingWindowInfo.targetActivityInfo;
        if (activityInfo == null) {
            activityInfo = runningTaskInfo.topActivityInfo;
        }
        if (activityInfo == null || activityInfo.packageName == null || this.mStartingWindowRecordManager.getRecord(runningTaskInfo.taskId) != null) {
            return;
        }
        OplusStartingWindowExtendedInfo oplusStartingWindowExtendedInfo = (OplusStartingWindowExtendedInfo) OplusShellStartingWindowUtils.typeCasting(OplusStartingWindowExtendedInfo.class, startingWindowInfo.mExt.getExtendedInfo());
        SurfaceControl quickStartingSurface = (oplusStartingWindowExtendedInfo == null || oplusStartingWindowExtendedInfo.getQuickStartingSurface() == null) ? surfaceControl : oplusStartingWindowExtendedInfo.getQuickStartingSurface();
        Display display = this.mDisplayManager.getDisplay(runningTaskInfo.displayId);
        if (display == null) {
            return;
        }
        Context contextCreateContext = SplashscreenContentDrawer.createContext(this.mContext, startingWindowInfo, getSplashScreenTheme(startingWindowInfo.splashScreenThemeResId, activityInfo), i, this.mDisplayManager);
        if (contextCreateContext == null) {
            return;
        }
        int iAdjustSuggestedWindowType = this.mExt.adjustSuggestedWindowType(contextCreateContext, startingWindowInfo, i);
        StartingSurfaceDrawer.WindowlessStartingWindow windowlessStartingWindow = new StartingSurfaceDrawer.WindowlessStartingWindow(runningTaskInfo.configuration, quickStartingSurface);
        SurfaceControlViewHost surfaceControlViewHost = new SurfaceControlViewHost(contextCreateContext, display, windowlessStartingWindow, "WindowlessSplashWindowCreator");
        WindowManager.LayoutParams layoutParamsCreateLayoutParameters = SplashscreenContentDrawer.createLayoutParameters(contextCreateContext, startingWindowInfo, iAdjustSuggestedWindowType, "Quick Windowless Splash " + runningTaskInfo.taskId, iAdjustSuggestedWindowType == 4 ? -1 : -3, new Binder());
        Rect bounds = runningTaskInfo.configuration.windowConfiguration.getBounds();
        layoutParamsCreateLayoutParameters.width = bounds.width();
        layoutParamsCreateLayoutParameters.height = bounds.height();
        ActivityManager.TaskDescription taskDescription = runningTaskInfo.taskDescription;
        if (taskDescription == null) {
            taskDescription = new ActivityManager.TaskDescription();
            taskDescription.setBackgroundColor(-1);
        }
        ActivityManager.TaskDescription taskDescription2 = taskDescription;
        FrameLayout frameLayout = new FrameLayout(this.mSplashscreenContentDrawer.createViewContextWrapper(contextCreateContext));
        frameLayout.setPadding(0, 0, 0, 0);
        frameLayout.setFitsSystemWindows(false);
        surfaceControlViewHost.setView(frameLayout, layoutParamsCreateLayoutParameters);
        SplashScreenViewSupplier splashScreenViewSupplier = new SplashScreenViewSupplier(0);
        SplashscreenContentDrawer splashscreenContentDrawer = this.mSplashscreenContentDrawer;
        WindowlessSplashWindowCreator$$ExternalSyntheticLambda0 windowlessSplashWindowCreator$$ExternalSyntheticLambda0 = new WindowlessSplashWindowCreator$$ExternalSyntheticLambda0(0);
        windowlessSplashWindowCreator$$ExternalSyntheticLambda0.f$0 = splashScreenViewSupplier;
        VarHandle.storeStoreFence();
        WindowlessSplashWindowCreator$$ExternalSyntheticLambda0 windowlessSplashWindowCreator$$ExternalSyntheticLambda02 = new WindowlessSplashWindowCreator$$ExternalSyntheticLambda0(1);
        windowlessSplashWindowCreator$$ExternalSyntheticLambda02.f$0 = splashScreenViewSupplier;
        VarHandle.storeStoreFence();
        splashscreenContentDrawer.createContentView(contextCreateContext, iAdjustSuggestedWindowType, startingWindowInfo, windowlessSplashWindowCreator$$ExternalSyntheticLambda0, windowlessSplashWindowCreator$$ExternalSyntheticLambda02);
        this.mStartingWindowRecordManager.addRecord(runningTaskInfo.taskId, new SplashWindowRecord(surfaceControlViewHost, splashScreenViewSupplier.get(), windowlessStartingWindow.mChildSurface, taskDescription2.getBackgroundColor(), false));
        lambda$addQuickSplashScreenStartingWindow$1(splashScreenViewSupplier, runningTaskInfo, contextCreateContext, startingWindowInfo, iAdjustSuggestedWindowType, frameLayout);
        startingWindowInfo.notifyAddComplete(windowlessStartingWindow.mChildSurface);
    }

    public void addSplashScreenStartingWindow(StartingWindowInfo startingWindowInfo, SurfaceControl surfaceControl) {
        ActivityManager.RunningTaskInfo runningTaskInfo = startingWindowInfo.taskInfo;
        ActivityInfo activityInfo = startingWindowInfo.targetActivityInfo;
        if (activityInfo == null) {
            activityInfo = runningTaskInfo.topActivityInfo;
        }
        ActivityInfo activityInfo2 = activityInfo;
        if (activityInfo2 == null || activityInfo2.packageName == null) {
            return;
        }
        Display display = this.mDisplayManager.getDisplay(runningTaskInfo.displayId);
        if (display == null) {
            return;
        }
        Context contextCreateContext = SplashscreenContentDrawer.createContext(this.mContext, startingWindowInfo, getSplashScreenTheme(0, activityInfo2), 1, this.mDisplayManager);
        if (contextCreateContext == null) {
            return;
        }
        if (StartingWindowControllerExt.getManager().getWindowAttrsIfQuickStart(startingWindowInfo, contextCreateContext)) {
            addStartingWindowForQuickStart(startingWindowInfo, surfaceControl, contextCreateContext, runningTaskInfo, activityInfo2);
            return;
        }
        StartingSurfaceDrawer.WindowlessStartingWindow windowlessStartingWindow = new StartingSurfaceDrawer.WindowlessStartingWindow(this.mContext.getResources().getConfiguration(), surfaceControl);
        SurfaceControlViewHost surfaceControlViewHost = new SurfaceControlViewHost(contextCreateContext, display, windowlessStartingWindow, "WindowlessSplashWindowCreator");
        WindowManager.LayoutParams layoutParamsCreateLayoutParameters = SplashscreenContentDrawer.createLayoutParameters(contextCreateContext, startingWindowInfo, 1, "Windowless Splash " + runningTaskInfo.taskId, -3, new Binder());
        Rect bounds = runningTaskInfo.configuration.windowConfiguration.getBounds();
        layoutParamsCreateLayoutParameters.width = bounds.width();
        layoutParamsCreateLayoutParameters.height = bounds.height();
        FrameLayout frameLayout = new FrameLayout(this.mSplashscreenContentDrawer.createViewContextWrapper(this.mContext));
        surfaceControlViewHost.setView(frameLayout, layoutParamsCreateLayoutParameters);
        int iEstimateTaskBackgroundColor = this.mSplashscreenContentDrawer.estimateTaskBackgroundColor(contextCreateContext);
        SplashScreenView splashScreenViewMakeSimpleSplashScreenContentView = this.mSplashscreenContentDrawer.makeSimpleSplashScreenContentView(contextCreateContext, startingWindowInfo, iEstimateTaskBackgroundColor);
        frameLayout.addView(splashScreenViewMakeSimpleSplashScreenContentView);
        this.mStartingWindowRecordManager.addRecord(runningTaskInfo.taskId, new SplashWindowRecord(surfaceControlViewHost, splashScreenViewMakeSimpleSplashScreenContentView, windowlessStartingWindow.mChildSurface, iEstimateTaskBackgroundColor, false));
        startingWindowInfo.notifyAddComplete(windowlessStartingWindow.mChildSurface);
    }

    public void addStartingWindowForQuickStart(StartingWindowInfo startingWindowInfo, SurfaceControl surfaceControl, Context context, ActivityManager.RunningTaskInfo runningTaskInfo, ActivityInfo activityInfo) {
        Display display = this.mDisplayManager.getDisplay(runningTaskInfo.displayId);
        if (display == null) {
            return;
        }
        StartingSurfaceDrawer.WindowlessStartingWindow windowlessStartingWindow = new StartingSurfaceDrawer.WindowlessStartingWindow(this.mContext.getResources().getConfiguration(), surfaceControl);
        SurfaceControlViewHost surfaceControlViewHost = new SurfaceControlViewHost(context, display, windowlessStartingWindow, "WindowlessSplashWindowCreator");
        WindowManager.LayoutParams layoutParamsCreateLayoutParameters = SplashscreenContentDrawer.createLayoutParameters(context, startingWindowInfo, 1, "Windowless Quick Start Splash " + runningTaskInfo.taskId, -3, new Binder());
        Rect bounds = runningTaskInfo.configuration.windowConfiguration.getBounds();
        layoutParamsCreateLayoutParameters.width = bounds.width();
        layoutParamsCreateLayoutParameters.height = bounds.height();
        FrameLayout frameLayout = new FrameLayout(this.mSplashscreenContentDrawer.createViewContextWrapper(this.mContext));
        surfaceControlViewHost.setView(frameLayout, layoutParamsCreateLayoutParameters);
        int iEstimateTaskBackgroundColor = this.mSplashscreenContentDrawer.estimateTaskBackgroundColor(context);
        SplashScreenViewSupplier splashScreenViewSupplier = new SplashScreenViewSupplier(0);
        SplashscreenContentDrawer splashscreenContentDrawer = this.mSplashscreenContentDrawer;
        WindowlessSplashWindowCreator$$ExternalSyntheticLambda0 windowlessSplashWindowCreator$$ExternalSyntheticLambda0 = new WindowlessSplashWindowCreator$$ExternalSyntheticLambda0(0);
        windowlessSplashWindowCreator$$ExternalSyntheticLambda0.f$0 = splashScreenViewSupplier;
        VarHandle.storeStoreFence();
        WindowlessSplashWindowCreator$$ExternalSyntheticLambda0 windowlessSplashWindowCreator$$ExternalSyntheticLambda02 = new WindowlessSplashWindowCreator$$ExternalSyntheticLambda0(1);
        windowlessSplashWindowCreator$$ExternalSyntheticLambda02.f$0 = splashScreenViewSupplier;
        VarHandle.storeStoreFence();
        splashscreenContentDrawer.createContentView(context, 1, startingWindowInfo, windowlessSplashWindowCreator$$ExternalSyntheticLambda0, windowlessSplashWindowCreator$$ExternalSyntheticLambda02);
        this.mStartingWindowRecordManager.addRecord(runningTaskInfo.taskId, new SplashWindowRecord(surfaceControlViewHost, splashScreenViewSupplier.get(), windowlessStartingWindow.mChildSurface, iEstimateTaskBackgroundColor, true));
        lambda$addStartingWindowForQuickStart$0(splashScreenViewSupplier, runningTaskInfo, frameLayout);
        startingWindowInfo.notifyAddComplete(windowlessStartingWindow.mChildSurface);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    class SplashScreenViewSupplier implements Supplier<SplashScreenView> {
        private boolean mIsViewSet;
        private Runnable mUiThreadInitTask;
        private SplashScreenView mView;

        public /* synthetic */ SplashScreenViewSupplier(int i) {
            this();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.function.Supplier
        public SplashScreenView get() {
            SplashScreenView splashScreenView;
            synchronized (this) {
                while (!this.mIsViewSet) {
                    try {
                        wait();
                    } catch (InterruptedException unused) {
                    }
                }
                Runnable runnable = this.mUiThreadInitTask;
                if (runnable != null) {
                    runnable.run();
                    this.mUiThreadInitTask = null;
                }
                splashScreenView = this.mView;
            }
            return splashScreenView;
        }

        public void setUiThreadInitTask(Runnable runnable) {
            synchronized (this) {
                this.mUiThreadInitTask = runnable;
            }
        }

        public void setView(SplashScreenView splashScreenView) {
            synchronized (this) {
                this.mView = splashScreenView;
                this.mIsViewSet = true;
                notify();
            }
        }

        private SplashScreenViewSupplier() {
        }
    }
}
