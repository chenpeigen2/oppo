package com.android.wm.shell.startingsurface;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.app.ActivityManager;
import android.app.ActivityTaskManager;
import android.app.ActivityThread;
import android.app.TaskInfo;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.graphics.Rect;
import android.hardware.display.DisplayManager;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteCallback;
import android.os.RemoteException;
import android.os.SystemClock;
import android.os.Trace;
import android.os.UserHandle;
import android.util.Slog;
import android.util.SparseArray;
import android.view.Choreographer;
import android.view.Display;
import android.view.SurfaceControl;
import android.view.SurfaceControlViewHost;
import android.view.View;
import android.view.WindowManager;
import android.view.WindowManagerGlobal;
import android.widget.FrameLayout;
import android.window.SplashScreenView;
import android.window.StartingWindowInfo;
import android.window.StartingWindowRemovalInfo;
import androidx.activity.result.ActivityResultRegistry$$ExternalSyntheticOutline0;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.internal.util.ContrastColorUtil;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.startingsurface.StartingSurfaceDrawer;
import java.lang.invoke.VarHandle;
import java.util.function.Supplier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
class SplashscreenWindowCreator extends AbsSplashWindowCreator {
    private static final int LIGHT_BARS_MASK = 24;
    private final SparseArray<SurfaceControlViewHost> mAnimatedSplashScreenSurfaceHosts;
    private Choreographer mChoreographer;
    private StartingSurfaceDrawerExt mExt;
    private final WindowManagerGlobal mWindowManagerGlobal;

    public SplashscreenWindowCreator(SplashscreenContentDrawer splashscreenContentDrawer, Context context, ShellExecutor shellExecutor, DisplayManager displayManager, StartingSurfaceDrawer.StartingWindowRecordManager startingWindowRecordManager) {
        super(splashscreenContentDrawer, context, shellExecutor, displayManager, startingWindowRecordManager);
        this.mExt = new StartingSurfaceDrawerExt();
        this.mAnimatedSplashScreenSurfaceHosts = new SparseArray<>(1);
        ShellExecutor shellExecutor2 = this.mSplashScreenExecutor;
        SplashscreenWindowCreator$$ExternalSyntheticLambda0 splashscreenWindowCreator$$ExternalSyntheticLambda0 = new SplashscreenWindowCreator$$ExternalSyntheticLambda0();
        splashscreenWindowCreator$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        shellExecutor2.execute(splashscreenWindowCreator$$ExternalSyntheticLambda0);
        this.mWindowManagerGlobal = WindowManagerGlobal.getInstance();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addSplashScreenStartingWindow$1(SplashScreenViewSupplier splashScreenViewSupplier, int i, StartingWindowInfo startingWindowInfo, Context context, int i2, FrameLayout frameLayout) {
        Trace.traceBegin(32L, "addSplashScreenView");
        SplashScreenView splashScreenView = splashScreenViewSupplier.get();
        StartingSurfaceDrawer.StartingWindowRecord record = this.mStartingWindowRecordManager.getRecord(i);
        SplashWindowRecord splashWindowRecord = record instanceof SplashWindowRecord ? (SplashWindowRecord) record : null;
        if (splashWindowRecord != null && startingWindowInfo.appToken == splashWindowRecord.mAppToken) {
            if (splashScreenView != null) {
                try {
                    this.mExt.handleSplashScreenView(context, splashScreenView, startingWindowInfo, i2);
                    frameLayout.addView(splashScreenView);
                } catch (RuntimeException e) {
                    Slog.w(StartingWindowController.TAG, "failed set content view to starting window at taskId: " + i, e);
                    splashScreenView = null;
                }
            }
            splashWindowRecord.setSplashScreenView(splashScreenView);
        }
        Trace.traceEnd(32L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$copySplashScreenView$2(int i) {
        onAppSplashScreenViewRemoved(i, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$copySplashScreenView$3(int i, Bundle bundle) {
        ShellExecutor shellExecutor = this.mSplashScreenExecutor;
        SplashscreenWindowCreator$$ExternalSyntheticLambda1 splashscreenWindowCreator$$ExternalSyntheticLambda1 = new SplashscreenWindowCreator$$ExternalSyntheticLambda1();
        splashscreenWindowCreator$$ExternalSyntheticLambda1.f$0 = this;
        splashscreenWindowCreator$$ExternalSyntheticLambda1.f$1 = i;
        VarHandle.storeStoreFence();
        shellExecutor.execute(splashscreenWindowCreator$$ExternalSyntheticLambda1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0() {
        this.mChoreographer = Choreographer.getInstance();
    }

    private void onAppSplashScreenViewRemoved(int i, boolean z) {
        SurfaceControlViewHost surfaceControlViewHost = this.mAnimatedSplashScreenSurfaceHosts.get(i);
        if (surfaceControlViewHost == null) {
            return;
        }
        this.mAnimatedSplashScreenSurfaceHosts.remove(i);
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_STARTING_WINDOW_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_STARTING_WINDOW, -840513847677537573L, 4L, z ? "Server cleaned up" : "App removed", Long.valueOf(i));
        }
        SplashScreenView.releaseIconHost(surfaceControlViewHost);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeWindowInner(@NonNull View view, StartingWindowRemovalInfo startingWindowRemovalInfo, boolean z) {
        SurfaceControl surfaceControl = startingWindowRemovalInfo.windowAnimationLeash;
        if (surfaceControl != null && surfaceControl.isValid()) {
            startingWindowRemovalInfo.windowAnimationLeash.release();
        }
        if (z) {
            view.setVisibility(8);
        }
        try {
            this.mWindowManagerGlobal.removeView(view, false);
        } catch (IllegalArgumentException e) {
            Slog.w(StartingWindowController.TAG, "removeWindowInner exception: " + e.getMessage());
        }
    }

    private void saveSplashScreenRecord(IBinder iBinder, int i, View view, @StartingWindowInfo.StartingWindowType int i2) {
        this.mStartingWindowRecordManager.addRecord(i, new SplashWindowRecord(iBinder, view, i2));
    }

    public void addSplashScreenStartingWindow(StartingWindowInfo startingWindowInfo, @StartingWindowInfo.StartingWindowType int i) {
        SplashscreenWindowCreator splashscreenWindowCreator;
        int i2;
        boolean zAddWindow;
        ActivityManager.RunningTaskInfo runningTaskInfo = startingWindowInfo.taskInfo;
        ActivityInfo activityInfo = startingWindowInfo.targetActivityInfo;
        if (activityInfo == null) {
            activityInfo = runningTaskInfo.topActivityInfo;
        }
        if (activityInfo == null || activityInfo.packageName == null) {
            return;
        }
        Context contextCreateContext = SplashscreenContentDrawer.createContext(this.mContext, startingWindowInfo, getSplashScreenTheme(startingWindowInfo.splashScreenThemeResId, activityInfo), i, this.mDisplayManager);
        if (contextCreateContext == null) {
            return;
        }
        int iAdjustSuggestedWindowType = this.mExt.adjustSuggestedWindowType(contextCreateContext, startingWindowInfo, i);
        WindowManager.LayoutParams layoutParamsCreateLayoutParameters = SplashscreenContentDrawer.createLayoutParameters(contextCreateContext, startingWindowInfo, iAdjustSuggestedWindowType, activityInfo.packageName, iAdjustSuggestedWindowType == 4 ? -1 : -3, startingWindowInfo.appToken);
        this.mExt.hookCreateLayoutParameters(contextCreateContext, startingWindowInfo, layoutParamsCreateLayoutParameters);
        int i3 = runningTaskInfo.displayId;
        int i4 = runningTaskInfo.taskId;
        Display display = getDisplay(i3);
        SplashScreenViewSupplier splashScreenViewSupplier = new SplashScreenViewSupplier(0);
        FrameLayout frameLayout = new FrameLayout(this.mSplashscreenContentDrawer.createViewContextWrapper(contextCreateContext));
        frameLayout.setPadding(0, 0, 0, 0);
        frameLayout.setFitsSystemWindows(false);
        SplashscreenWindowCreator$$ExternalSyntheticLambda2 splashscreenWindowCreator$$ExternalSyntheticLambda2 = new SplashscreenWindowCreator$$ExternalSyntheticLambda2();
        splashscreenWindowCreator$$ExternalSyntheticLambda2.f$0 = this;
        splashscreenWindowCreator$$ExternalSyntheticLambda2.f$1 = splashScreenViewSupplier;
        splashscreenWindowCreator$$ExternalSyntheticLambda2.f$2 = i4;
        splashscreenWindowCreator$$ExternalSyntheticLambda2.f$3 = startingWindowInfo;
        splashscreenWindowCreator$$ExternalSyntheticLambda2.f$4 = contextCreateContext;
        splashscreenWindowCreator$$ExternalSyntheticLambda2.f$5 = iAdjustSuggestedWindowType;
        splashscreenWindowCreator$$ExternalSyntheticLambda2.f$6 = frameLayout;
        VarHandle.storeStoreFence();
        SplashscreenContentDrawer splashscreenContentDrawer = this.mSplashscreenContentDrawer;
        SplashscreenWindowCreator$$ExternalSyntheticLambda3 splashscreenWindowCreator$$ExternalSyntheticLambda3 = new SplashscreenWindowCreator$$ExternalSyntheticLambda3(0);
        splashscreenWindowCreator$$ExternalSyntheticLambda3.f$0 = splashScreenViewSupplier;
        VarHandle.storeStoreFence();
        SplashscreenWindowCreator$$ExternalSyntheticLambda3 splashscreenWindowCreator$$ExternalSyntheticLambda32 = new SplashscreenWindowCreator$$ExternalSyntheticLambda3(1);
        splashscreenWindowCreator$$ExternalSyntheticLambda32.f$0 = splashScreenViewSupplier;
        VarHandle.storeStoreFence();
        splashscreenContentDrawer.createContentView(contextCreateContext, iAdjustSuggestedWindowType, startingWindowInfo, splashscreenWindowCreator$$ExternalSyntheticLambda3, splashscreenWindowCreator$$ExternalSyntheticLambda32);
        try {
            splashscreenWindowCreator = this;
            try {
                zAddWindow = splashscreenWindowCreator.addWindow(i4, startingWindowInfo.appToken, frameLayout, display, layoutParamsCreateLayoutParameters, iAdjustSuggestedWindowType);
                i2 = i4;
            } catch (RuntimeException e) {
                e = e;
                i2 = i4;
            }
            try {
                if (!zAddWindow) {
                    SplashScreenView splashScreenView = splashScreenViewSupplier.get();
                    if (splashScreenView.getSurfaceHost() != null) {
                        SplashScreenView.releaseIconHost(splashScreenView.getSurfaceHost());
                    }
                    splashscreenWindowCreator.mExt.onWindowRemoved(startingWindowInfo.appToken);
                    return;
                }
                splashscreenWindowCreator.mChoreographer.postCallback(2, splashscreenWindowCreator$$ExternalSyntheticLambda2, null);
                if (((SplashWindowRecord) splashscreenWindowCreator.mStartingWindowRecordManager.getRecord(i2)) != null) {
                    final SplashScreenView splashScreenView2 = splashScreenViewSupplier.get();
                    if (iAdjustSuggestedWindowType == 4 && !splashscreenWindowCreator.mExt.handleWindowBarIfNeeded(contextCreateContext, startingWindowInfo)) {
                        return;
                    }
                    splashScreenView2.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener(splashscreenWindowCreator) { // from class: com.android.wm.shell.startingsurface.SplashscreenWindowCreator.1
                        @Override // android.view.View.OnAttachStateChangeListener
                        public void onViewAttachedToWindow(View view) {
                            splashScreenView2.getWindowInsetsController().setSystemBarsAppearance(ContrastColorUtil.isColorLight(splashScreenView2.getInitBackgroundColor()) ? 24 : 0, 24);
                        }

                        @Override // android.view.View.OnAttachStateChangeListener
                        public void onViewDetachedFromWindow(View view) {
                        }
                    });
                }
            } catch (RuntimeException e2) {
                e = e2;
                Slog.w(StartingWindowController.TAG, "failed creating starting window at taskId: " + i2, e);
                splashscreenWindowCreator.mExt.onWindowRemoved(startingWindowInfo.appToken);
            }
        } catch (RuntimeException e3) {
            e = e3;
            splashscreenWindowCreator = this;
            i2 = i4;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0031 A[PHI: r5
  0x0031: PHI (r5v6 android.view.View) = (r5v4 android.view.View), (r5v7 android.view.View) binds: [B:20:0x0069, B:7:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean addWindow(int r17, android.os.IBinder r18, android.view.View r19, android.view.Display r20, android.view.WindowManager.LayoutParams r21, @android.window.StartingWindowInfo.StartingWindowType int r22) throws java.lang.Throwable {
        /*
            r16 = this;
            r1 = r16
            r2 = r17
            r3 = r18
            java.lang.String r10 = "view not successfully added to wm, removing view"
            java.lang.String r11 = "ShellStartingWindow"
            android.content.Context r0 = r19.getContext()
            r12 = 0
            r13 = 32
            r15 = 1
            java.lang.String r4 = "addRootView"
            android.os.Trace.traceBegin(r13, r4)     // Catch: java.lang.Throwable -> L40 android.view.WindowManager.BadTokenException -> L44
            android.view.WindowManagerGlobal r4 = r1.mWindowManagerGlobal     // Catch: java.lang.Throwable -> L40 android.view.WindowManager.BadTokenException -> L44
            int r9 = r0.getUserId()     // Catch: java.lang.Throwable -> L40 android.view.WindowManager.BadTokenException -> L44
            r8 = 0
            r5 = r19
            r7 = r20
            r6 = r21
            r4.addView(r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L3c android.view.WindowManager.BadTokenException -> L3e
            android.os.Trace.traceEnd(r13)
            android.view.ViewParent r0 = r5.getParent()
            if (r0 != 0) goto L3a
        L31:
            android.util.Slog.w(r11, r10)
            android.view.WindowManagerGlobal r0 = r1.mWindowManagerGlobal
            r0.removeView(r5, r15)
            goto L6c
        L3a:
            r12 = r15
            goto L6c
        L3c:
            r0 = move-exception
            goto L7c
        L3e:
            r0 = move-exception
            goto L47
        L40:
            r0 = move-exception
            r5 = r19
            goto L7c
        L44:
            r0 = move-exception
            r5 = r19
        L47:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L3c
            r4.<init>()     // Catch: java.lang.Throwable -> L3c
            r4.append(r3)     // Catch: java.lang.Throwable -> L3c
            java.lang.String r6 = " already running, starting window not displayed. "
            r4.append(r6)     // Catch: java.lang.Throwable -> L3c
            java.lang.String r0 = r0.getMessage()     // Catch: java.lang.Throwable -> L3c
            r4.append(r0)     // Catch: java.lang.Throwable -> L3c
            java.lang.String r0 = r4.toString()     // Catch: java.lang.Throwable -> L3c
            android.util.Slog.w(r11, r0)     // Catch: java.lang.Throwable -> L3c
            android.os.Trace.traceEnd(r13)
            android.view.ViewParent r0 = r5.getParent()
            if (r0 != 0) goto L6c
            goto L31
        L6c:
            if (r12 == 0) goto L7b
            com.android.wm.shell.startingsurface.StartingSurfaceDrawer$StartingWindowRecordManager r0 = r1.mStartingWindowRecordManager
            r0.removeWindow(r2)
            r16.onAppSplashScreenViewRemoved(r17)
            r4 = r22
            r1.saveSplashScreenRecord(r3, r2, r5, r4)
        L7b:
            return r12
        L7c:
            android.os.Trace.traceEnd(r13)
            android.view.ViewParent r2 = r5.getParent()
            if (r2 != 0) goto L8d
            android.util.Slog.w(r11, r10)
            android.view.WindowManagerGlobal r1 = r1.mWindowManagerGlobal
            r1.removeView(r5, r15)
        L8d:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.startingsurface.SplashscreenWindowCreator.addWindow(int, android.os.IBinder, android.view.View, android.view.Display, android.view.WindowManager$LayoutParams, int):boolean");
    }

    public void copySplashScreenView(int i) {
        StartingSurfaceDrawer.StartingWindowRecord record = this.mStartingWindowRecordManager.getRecord(i);
        SplashScreenView.SplashScreenViewParcelable splashScreenViewParcelable = null;
        SplashWindowRecord splashWindowRecord = record instanceof SplashWindowRecord ? (SplashWindowRecord) record : null;
        SplashScreenView splashScreenView = splashWindowRecord != null ? splashWindowRecord.mSplashView : null;
        if (splashScreenView != null && splashScreenView.isCopyable()) {
            splashScreenViewParcelable = new SplashScreenView.SplashScreenViewParcelable(splashScreenView);
            SplashscreenWindowCreator$$ExternalSyntheticLambda5 splashscreenWindowCreator$$ExternalSyntheticLambda5 = new SplashscreenWindowCreator$$ExternalSyntheticLambda5();
            splashscreenWindowCreator$$ExternalSyntheticLambda5.f$0 = this;
            splashscreenWindowCreator$$ExternalSyntheticLambda5.f$1 = i;
            VarHandle.storeStoreFence();
            splashScreenViewParcelable.setClientCallback(new RemoteCallback(splashscreenWindowCreator$$ExternalSyntheticLambda5));
            splashScreenView.onCopied();
            this.mAnimatedSplashScreenSurfaceHosts.append(i, splashScreenView.getSurfaceHost());
        }
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_STARTING_WINDOW_enabled[0]) {
            ProtoLogImpl_938057023.v(ShellProtoLogGroup.WM_SHELL_STARTING_WINDOW, 5357618960991468999L, 13L, Long.valueOf(i), Boolean.valueOf(splashScreenViewParcelable != null));
        }
        ActivityTaskManager.getInstance().onSplashScreenViewCopyFinished(i, splashScreenViewParcelable);
    }

    public int estimateTaskBackgroundColor(TaskInfo taskInfo) {
        ActivityInfo activityInfo = taskInfo.topActivityInfo;
        if (activityInfo == null) {
            return 0;
        }
        String str = activityInfo.packageName;
        int i = taskInfo.userId;
        try {
            Context contextCreatePackageContextAsUser = this.mContext.createPackageContextAsUser(str, 4, UserHandle.of(i));
            try {
                String splashScreenTheme = ActivityThread.getPackageManager().getSplashScreenTheme(str, i);
                int splashScreenTheme2 = getSplashScreenTheme(splashScreenTheme != null ? contextCreatePackageContextAsUser.getResources().getIdentifier(splashScreenTheme, null, null) : 0, activityInfo);
                if (splashScreenTheme2 != contextCreatePackageContextAsUser.getThemeResId()) {
                    contextCreatePackageContextAsUser.setTheme(splashScreenTheme2);
                }
                return this.mSplashscreenContentDrawer.estimateTaskBackgroundColor(contextCreatePackageContextAsUser);
            } catch (RemoteException | RuntimeException e) {
                Slog.w(StartingWindowController.TAG, "failed get starting window background color at taskId: " + taskInfo.taskId, e);
                return 0;
            }
        } catch (PackageManager.NameNotFoundException e2) {
            StringBuilder sbM = ActivityResultRegistry$$ExternalSyntheticOutline0.m("Failed creating package context with package name ", str, " for user ");
            sbM.append(taskInfo.userId);
            Slog.w(StartingWindowController.TAG, sbM.toString(), e2);
            return 0;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class SplashScreenViewSupplier implements Supplier<SplashScreenView> {
        private boolean mIsViewSet;
        private Runnable mUiThreadInitTask;
        private SplashScreenView mView;

        public /* synthetic */ SplashScreenViewSupplier(int i) {
            this();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.function.Supplier
        @Nullable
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

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class SplashWindowRecord extends StartingSurfaceDrawer.StartingWindowRecord {
        private final IBinder mAppToken;
        private final long mCreateTime;
        private boolean mHasQuickStartingSurface;
        private final View mRootView;
        private boolean mSetSplashScreen;
        private SplashScreenView mSplashView;

        @StartingWindowInfo.StartingWindowType
        private final int mSuggestType;

        public SplashWindowRecord(IBinder iBinder, View view, @StartingWindowInfo.StartingWindowType int i) {
            this.mAppToken = iBinder;
            this.mRootView = view;
            this.mSuggestType = i;
            this.mCreateTime = SystemClock.uptimeMillis();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$removeIfPossible$0(StartingWindowRemovalInfo startingWindowRemovalInfo) {
            SplashscreenWindowCreator.this.removeWindowInner(this.mRootView, startingWindowRemovalInfo, true);
        }

        @Override // com.android.wm.shell.startingsurface.StartingSurfaceDrawer.StartingWindowRecord
        public boolean removeIfPossible(StartingWindowRemovalInfo startingWindowRemovalInfo, boolean z) {
            View view = this.mRootView;
            if (view == null) {
                return true;
            }
            SplashScreenView splashScreenView = this.mSplashView;
            if (splashScreenView == null) {
                Slog.e(StartingWindowController.TAG, "Found empty splash screen, remove!");
                SplashscreenWindowCreator.this.removeWindowInner(this.mRootView, startingWindowRemovalInfo, false);
                return true;
            }
            if (z || this.mSuggestType == 4) {
                SplashscreenWindowCreator.this.removeWindowInner(view, startingWindowRemovalInfo, false);
            } else {
                boolean z2 = startingWindowRemovalInfo.playRevealAnimation;
                SplashscreenWindowCreator splashscreenWindowCreator = SplashscreenWindowCreator.this;
                if (z2) {
                    SplashscreenContentDrawer splashscreenContentDrawer = splashscreenWindowCreator.mSplashscreenContentDrawer;
                    SurfaceControl surfaceControl = startingWindowRemovalInfo.windowAnimationLeash;
                    Rect rect = startingWindowRemovalInfo.mainFrame;
                    SplashscreenWindowCreator$SplashWindowRecord$$ExternalSyntheticLambda0 splashscreenWindowCreator$SplashWindowRecord$$ExternalSyntheticLambda0 = new SplashscreenWindowCreator$SplashWindowRecord$$ExternalSyntheticLambda0();
                    splashscreenWindowCreator$SplashWindowRecord$$ExternalSyntheticLambda0.f$0 = this;
                    splashscreenWindowCreator$SplashWindowRecord$$ExternalSyntheticLambda0.f$1 = startingWindowRemovalInfo;
                    VarHandle.storeStoreFence();
                    splashscreenContentDrawer.applyExitAnimation(splashScreenView, surfaceControl, rect, splashscreenWindowCreator$SplashWindowRecord$$ExternalSyntheticLambda0, this.mCreateTime, startingWindowRemovalInfo.roundedCornerRadius);
                } else {
                    splashscreenWindowCreator.removeWindowInner(view, startingWindowRemovalInfo, true);
                }
            }
            SplashscreenWindowCreator.this.mExt.onWindowRemoved(this.mAppToken);
            return true;
        }

        public void setSplashScreenView(@Nullable SplashScreenView splashScreenView) {
            if (this.mSetSplashScreen) {
                return;
            }
            this.mSplashView = splashScreenView;
            this.mBGColor = splashScreenView != null ? splashScreenView.getInitBackgroundColor() : 0;
            this.mSetSplashScreen = true;
        }

        public SplashWindowRecord(SplashscreenWindowCreator splashscreenWindowCreator, IBinder iBinder, @StartingWindowInfo.StartingWindowType View view, int i, boolean z) {
            this(iBinder, view, i);
            this.mHasQuickStartingSurface = z;
        }
    }

    public void onAppSplashScreenViewRemoved(int i) {
        onAppSplashScreenViewRemoved(i, true);
    }
}
