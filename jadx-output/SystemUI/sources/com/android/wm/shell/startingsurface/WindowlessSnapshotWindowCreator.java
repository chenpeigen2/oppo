package com.android.wm.shell.startingsurface;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Rect;
import android.hardware.display.DisplayManager;
import android.os.IBinder;
import android.view.Display;
import android.view.SurfaceControl;
import android.view.SurfaceControlViewHost;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.window.SnapshotDrawerUtils;
import android.window.StartingWindowInfo;
import android.window.TaskSnapshot;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.shared.TransactionPool;
import com.android.wm.shell.startingsurface.StartingSurfaceDrawer;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
class WindowlessSnapshotWindowCreator {
    private static final int DEFAULT_FADEOUT_DURATION = 233;
    private final Context mContext;
    private final DisplayManager mDisplayManager;
    private final SplashscreenContentDrawer mSplashscreenContentDrawer;
    private final StartingSurfaceDrawer.StartingWindowRecordManager mStartingWindowRecordManager;
    private final TransactionPool mTransactionPool;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    class SnapshotWindowRecord extends StartingSurfaceDrawer.SnapshotRecord {
        private SurfaceControl mChildSurface;
        private final boolean mHasImeSurface;
        private SurfaceControl mRootSurface;
        private SurfaceControlViewHost mViewHost;

        public SnapshotWindowRecord(SurfaceControlViewHost surfaceControlViewHost, SurfaceControl surfaceControl, SurfaceControl surfaceControl2, int i, boolean z, int i2, ShellExecutor shellExecutor, int i3, StartingSurfaceDrawer.StartingWindowRecordManager startingWindowRecordManager) {
            super(i2, shellExecutor, i3, startingWindowRecordManager);
            this.mViewHost = surfaceControlViewHost;
            this.mRootSurface = surfaceControl;
            this.mChildSurface = surfaceControl2;
            this.mBGColor = i;
            this.mHasImeSurface = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$fadeoutThenRelease$0(ValueAnimator valueAnimator, SurfaceControl.Transaction transaction, ValueAnimator valueAnimator2) {
            SurfaceControl surfaceControl = this.mChildSurface;
            if (surfaceControl == null || !surfaceControl.isValid()) {
                valueAnimator.cancel();
                return;
            }
            if (valueAnimator.getDuration() != 0) {
                transaction.setAlpha(this.mChildSurface, ((Float) valueAnimator2.getAnimatedValue()).floatValue());
            }
            transaction.apply();
        }

        public void fadeoutThenRelease() {
            final ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            valueAnimatorOfFloat.setDuration(!this.mIsPredictiveWindowless ? 233L : 0L);
            final SurfaceControl.Transaction transactionAcquire = WindowlessSnapshotWindowCreator.this.mTransactionPool.acquire();
            WindowlessSnapshotWindowCreator$SnapshotWindowRecord$$ExternalSyntheticLambda0 windowlessSnapshotWindowCreator$SnapshotWindowRecord$$ExternalSyntheticLambda0 = new WindowlessSnapshotWindowCreator$SnapshotWindowRecord$$ExternalSyntheticLambda0();
            windowlessSnapshotWindowCreator$SnapshotWindowRecord$$ExternalSyntheticLambda0.f$0 = this;
            windowlessSnapshotWindowCreator$SnapshotWindowRecord$$ExternalSyntheticLambda0.f$1 = valueAnimatorOfFloat;
            windowlessSnapshotWindowCreator$SnapshotWindowRecord$$ExternalSyntheticLambda0.f$2 = transactionAcquire;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat.addUpdateListener(windowlessSnapshotWindowCreator$SnapshotWindowRecord$$ExternalSyntheticLambda0);
            valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.startingsurface.WindowlessSnapshotWindowCreator.SnapshotWindowRecord.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    WindowlessSnapshotWindowCreator.this.mTransactionPool.release(transactionAcquire);
                    if (SnapshotWindowRecord.this.mChildSurface != null) {
                        SurfaceControl.Transaction transactionAcquire2 = WindowlessSnapshotWindowCreator.this.mTransactionPool.acquire();
                        transactionAcquire2.remove(SnapshotWindowRecord.this.mChildSurface).apply();
                        WindowlessSnapshotWindowCreator.this.mTransactionPool.release(transactionAcquire2);
                        SnapshotWindowRecord.this.mChildSurface = null;
                    }
                    if (SnapshotWindowRecord.this.mRootSurface != null && SnapshotWindowRecord.this.mRootSurface.isValid()) {
                        SnapshotWindowRecord.this.mRootSurface.release();
                    }
                    SnapshotWindowRecord.this.mRootSurface = null;
                    if (SnapshotWindowRecord.this.mViewHost != null) {
                        SnapshotWindowRecord.this.mViewHost.release();
                        SnapshotWindowRecord.this.mViewHost = null;
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    if (SnapshotWindowRecord.this.mChildSurface == null || !SnapshotWindowRecord.this.mChildSurface.isValid()) {
                        valueAnimatorOfFloat.cancel();
                    }
                }
            });
            valueAnimatorOfFloat.start();
        }

        @Override // com.android.wm.shell.startingsurface.StartingSurfaceDrawer.SnapshotRecord
        public boolean hasImeSurface() {
            return this.mHasImeSurface;
        }

        @Override // com.android.wm.shell.startingsurface.StartingSurfaceDrawer.SnapshotRecord
        public void removeImmediately() {
            super.removeImmediately();
            fadeoutThenRelease();
        }
    }

    public WindowlessSnapshotWindowCreator(StartingSurfaceDrawer.StartingWindowRecordManager startingWindowRecordManager, Context context, DisplayManager displayManager, SplashscreenContentDrawer splashscreenContentDrawer, TransactionPool transactionPool) {
        this.mStartingWindowRecordManager = startingWindowRecordManager;
        this.mContext = context;
        this.mDisplayManager = displayManager;
        this.mSplashscreenContentDrawer = splashscreenContentDrawer;
        this.mTransactionPool = transactionPool;
    }

    public void makeTaskSnapshotWindow(StartingWindowInfo startingWindowInfo, SurfaceControl surfaceControl, TaskSnapshot taskSnapshot, ShellExecutor shellExecutor) {
        ActivityManager.RunningTaskInfo runningTaskInfo = startingWindowInfo.taskInfo;
        int i = runningTaskInfo.taskId;
        WindowManager.LayoutParams layoutParamsCreateLayoutParameters = SnapshotDrawerUtils.createLayoutParameters(startingWindowInfo, ListPopupWindow$$ExternalSyntheticOutline0.m(i, "Windowless Snapshot "), 2038, taskSnapshot.getHardwareBufferFormat(), (IBinder) null);
        if (layoutParamsCreateLayoutParameters == null) {
            return;
        }
        Display display = this.mDisplayManager.getDisplay(runningTaskInfo.displayId);
        StartingSurfaceDrawer.WindowlessStartingWindow windowlessStartingWindow = new StartingSurfaceDrawer.WindowlessStartingWindow(this.mContext.getResources().getConfiguration(), surfaceControl);
        SurfaceControlViewHost surfaceControlViewHost = new SurfaceControlViewHost(this.mContext, display, windowlessStartingWindow, "WindowlessSnapshotWindowCreator");
        Rect bounds = runningTaskInfo.configuration.windowConfiguration.getBounds();
        surfaceControlViewHost.setView(new FrameLayout(this.mSplashscreenContentDrawer.createViewContextWrapper(this.mContext)), layoutParamsCreateLayoutParameters);
        SnapshotDrawerUtils.drawSnapshotOnSurface(layoutParamsCreateLayoutParameters, windowlessStartingWindow.mChildSurface, taskSnapshot, bounds, false);
        this.mStartingWindowRecordManager.addRecord(i, new SnapshotWindowRecord(surfaceControlViewHost, surfaceControl, windowlessStartingWindow.mChildSurface, SnapshotDrawerUtils.getOrCreateTaskDescription(runningTaskInfo).getBackgroundColor(), taskSnapshot.hasImeSurface(), runningTaskInfo.topActivityType, shellExecutor, i, this.mStartingWindowRecordManager));
        startingWindowInfo.notifyAddComplete(windowlessStartingWindow.mChildSurface);
    }
}
