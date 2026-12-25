package com.android.wm.shell.fullscreen;

import android.app.ActivityManager;
import android.app.OplusStatusBarManager;
import android.content.ComponentName;
import android.content.Intent;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.IBinder;
import android.util.ArrayMap;
import android.util.Slog;
import android.view.SurfaceControl;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.ClipRectAnimation;
import android.view.animation.ScaleAnimation;
import android.view.animation.Transformation;
import android.view.animation.TranslateAnimation;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerTransaction;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.ScreenshotUtils;
import com.android.wm.shell.desktopmode.EnterDesktopTaskTransitionHandler$$ExternalSyntheticLambda0;
import com.android.wm.shell.splitscreen.animation.AnimationRunner;
import com.android.wm.shell.splitscreen.animation.AnimationSpec;
import com.android.wm.shell.transition.OplusPanoramaWorkBranchAnimController;
import com.android.wm.shell.transition.Transitions;
import com.oplus.animation.COUISpringInterpolator;
import com.oplus.flexibletask.utils.FlexibleUtils;
import com.oplus.splitscreen.ReflectionHelper;
import com.oplus.zoomwindow.OplusZoomWindowManager;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class FullscreenTaskOperations {
    private static final String KEY_LAUNCH_DISPLAY_ID = "android.activity.launchDisplayId";
    private static final String KEY_MULTI_INSTANCE_SOURCE = "multi_instance_source";
    public static final String KEY_ZOOM_LAUNCH_FLAGS = "android:activity.mZoomLaunchFlags";
    private static final String TAG = "FullscreenTaskOperations";
    private final int FULL_SCREEN_MULTI_INSTANCE_SOURCE = 1;
    private final OplusStatusBarManager mOplusStatusBarManager;
    private final ShellTaskOrganizer mTaskOrganizer;
    private final TransitionHandler mTransitionHandler;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public class ZoomChangeAnimationSpec implements AnimationSpec {
        private static final int ANIMATION_DURATION = 1000;
        private Animation mAnimation;
        private final float mEndAlpha;
        private final Rect mEndBounds;
        private final float mEndCornerRadius;
        private final float mEndScale;
        private final float mEndShadowRadius;
        private final boolean mIsSnapshot;
        private final Rect mStartBounds;
        private final float[] mFloats = new float[9];
        private final float[] mVecs = new float[4];
        private final Transformation mTransformation = new Transformation();
        private final Rect mTmpRect = new Rect();
        private final COUISpringInterpolator mCOUIMoveEaseInterpolator = new COUISpringInterpolator(Math.pow(10.471975095847073d, 2.0d), 0.8d, 0.0d, 1.0f, 15000.0f);

        public ZoomChangeAnimationSpec(Rect rect, Rect rect2, Rect rect3, float f, float f2, float f3, boolean z, float f4) {
            this.mStartBounds = new Rect(rect);
            this.mEndBounds = new Rect(rect2);
            this.mEndScale = f;
            this.mEndCornerRadius = f2;
            this.mEndShadowRadius = f3;
            this.mEndAlpha = f4;
            this.mIsSnapshot = z;
            loadAnimation(1000L, rect3);
        }

        private void loadAnimation(long j, Rect rect) {
            boolean z = (this.mEndBounds.height() + (this.mEndBounds.width() - this.mStartBounds.width())) - this.mStartBounds.height() >= 0;
            float f = j;
            long j2 = (long) (f * 1.0f);
            float fWidth = ((this.mStartBounds.width() * 1.0f) / this.mEndBounds.width()) + 0.0f;
            float fHeight = ((this.mStartBounds.height() * 1.0f) / this.mEndBounds.height()) + 0.0f;
            AnimationSet animationSet = new AnimationSet(true);
            animationSet.setInterpolator(this.mCOUIMoveEaseInterpolator);
            if (this.mIsSnapshot) {
                AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
                alphaAnimation.setDuration(j2);
                if (!z) {
                    alphaAnimation.setStartOffset(j - j2);
                }
                alphaAnimation.setDuration((long) (0.35f * f));
                alphaAnimation.setStartOffset((long) (f * 0.1f));
                animationSet.addAnimation(alphaAnimation);
                float f2 = 1.0f / fWidth;
                float f3 = 1.0f / fHeight;
                ScaleAnimation scaleAnimation = new ScaleAnimation(f2, f2, f3, f3);
                scaleAnimation.setDuration(j);
                animationSet.addAnimation(scaleAnimation);
                animationSet.initialize(this.mStartBounds.width(), this.mStartBounds.height(), this.mEndBounds.width(), this.mEndBounds.height());
            } else {
                float f4 = this.mEndScale;
                ScaleAnimation scaleAnimation2 = new ScaleAnimation(fWidth, f4, fHeight, f4);
                scaleAnimation2.setDuration(j2);
                if (!z) {
                    scaleAnimation2.setStartOffset(j - j2);
                }
                animationSet.addAnimation(scaleAnimation2);
                float f5 = this.mStartBounds.left;
                Rect rect2 = this.mEndBounds;
                TranslateAnimation translateAnimation = new TranslateAnimation(f5, rect2.left, r1.top, rect2.top);
                translateAnimation.setDuration(j);
                animationSet.addAnimation(translateAnimation);
                Rect rect3 = new Rect(this.mStartBounds);
                Rect rect4 = new Rect(this.mEndBounds);
                rect4.scale(this.mEndScale);
                rect3.offsetTo(0, 0);
                rect4.offsetTo(0, 0);
                ClipRectAnimation clipRectAnimation = new ClipRectAnimation(rect3, rect4);
                clipRectAnimation.setDuration(j);
                animationSet.addAnimation(clipRectAnimation);
                animationSet.initialize(this.mStartBounds.width(), this.mStartBounds.height(), rect.width(), rect.height());
                AlphaAnimation alphaAnimation2 = new AlphaAnimation(1.0f, this.mEndAlpha);
                alphaAnimation2.setDuration(j);
                alphaAnimation2.setInterpolator(this.mCOUIMoveEaseInterpolator);
                animationSet.addAnimation(alphaAnimation2);
            }
            this.mAnimation = animationSet;
        }

        @Override // com.android.wm.shell.splitscreen.animation.AnimationSpec
        public void apply(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, long j) {
            Animation animation = this.mAnimation;
            animation.getTransformation(Math.min(j, animation.getDuration()), this.mTransformation);
            boolean z = this.mIsSnapshot;
            Transformation transformation = this.mTransformation;
            if (z) {
                transaction.setMatrix(surfaceControl, transformation.getMatrix(), this.mFloats);
                transaction.setAlpha(surfaceControl, this.mTransformation.getAlpha());
                return;
            }
            Matrix matrix = transformation.getMatrix();
            transaction.setMatrix(surfaceControl, matrix, this.mFloats);
            transaction.setAlpha(surfaceControl, this.mTransformation.getAlpha());
            float[] fArr = this.mVecs;
            fArr[2] = 0.0f;
            fArr[1] = 0.0f;
            fArr[3] = 1.0f;
            fArr[0] = 1.0f;
            matrix.mapVectors(fArr);
            float[] fArr2 = this.mVecs;
            fArr2[0] = 1.0f / fArr2[0];
            fArr2[3] = 1.0f / fArr2[3];
            Rect clipRect = this.mTransformation.getClipRect();
            Rect rect = this.mTmpRect;
            float f = clipRect.left;
            float[] fArr3 = this.mVecs;
            float f2 = fArr3[0];
            rect.left = (int) ((f * f2) + 0.5f);
            rect.right = (int) ((clipRect.right * f2) + 0.5f);
            float f3 = clipRect.top;
            float f4 = fArr3[3];
            rect.top = (int) ((f3 * f4) + 0.5f);
            rect.bottom = (int) ((clipRect.bottom * f4) + 0.5f);
            transaction.setWindowCrop(surfaceControl, rect);
        }

        @Override // com.android.wm.shell.splitscreen.animation.AnimationSpec
        public long getDuration() {
            return 1000L;
        }
    }

    public FullscreenTaskOperations(ShellTaskOrganizer shellTaskOrganizer, Transitions transitions) {
        this.mTaskOrganizer = shellTaskOrganizer;
        TransitionHandler transitionHandler = new TransitionHandler(transitions);
        this.mTransitionHandler = transitionHandler;
        this.mOplusStatusBarManager = new OplusStatusBarManager();
        transitions.addHandler(transitionHandler);
    }

    public void closeTask(int i) {
        ActivityManager.RunningTaskInfo runningTaskInfo = this.mTaskOrganizer.getRunningTaskInfo(i);
        if (runningTaskInfo == null) {
            return;
        }
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        windowContainerTransaction.reorder(runningTaskInfo.token, false);
        this.mTransitionHandler.close(windowContainerTransaction);
    }

    public boolean handleFullscreenToFreeformAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        return this.mTransitionHandler.handleFullscreenToFreeformAnimation(iBinder, transitionInfo, transaction, transaction2, transitionFinishCallback);
    }

    public void moveTaskToFreeform(int i) {
        ActivityManager.RunningTaskInfo runningTaskInfo = this.mTaskOrganizer.getRunningTaskInfo(i);
        if (runningTaskInfo == null) {
            return;
        }
        FlexibleUtils.notifyFlexibleTaskEvent(i, FlexibleUtils.FLEXIBLE_TASK_FULLSCREEN_TO_FLEXIBLE_CLICK_EVENT, null);
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        Bundle bundle = new Bundle();
        bundle.putInt("android.activity.windowingMode", 100);
        bundle.putString(FlexibleUtils.FLEXIBLE_TASK_START_FROM, "fullScreenOperation");
        windowContainerTransaction.startTask(i, bundle);
        windowContainerTransaction.reorder(runningTaskInfo.token, true);
        this.mTransitionHandler.moveToFreeform(windowContainerTransaction);
    }

    public void moveTaskToSplitScreen(int i) {
        if (this.mTaskOrganizer.getRunningTaskInfo(i) == null) {
            return;
        }
        try {
            this.mOplusStatusBarManager.toggleSplitScreen(4);
        } catch (Exception unused) {
        }
    }

    public void requestToAppInnerSplit(int i) {
        if (this.mTaskOrganizer.getRunningTaskInfo(i) == null) {
            return;
        }
        ReflectionHelper.OplusSplitScreenManager_requestToAppInnerSplit(i);
    }

    public void skipToEndForFullAnimas(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, IBinder iBinder2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        if (this.mTransitionHandler.mAnimations.containsKey(iBinder2)) {
            synchronized (this.mTransitionHandler.mAnimations) {
                try {
                    Slog.e(TAG, "mergeAnimation info = " + transitionInfo);
                    AnimationRunner animationRunner = this.mTransitionHandler.mAnimations.get(iBinder2);
                    if (animationRunner != null) {
                        Slog.w(TAG, "mergeAnimation when keyguard is show:" + animationRunner.isStarted());
                        if (animationRunner.isStarted()) {
                            animationRunner.skipToEnd();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void startNewWindow(int i) {
        ActivityManager.RunningTaskInfo runningTaskInfo = this.mTaskOrganizer.getRunningTaskInfo(i);
        if (runningTaskInfo == null) {
            Slog.d(TAG, "startNewWindow failed because taskInfo is null");
            return;
        }
        try {
            Intent intent = runningTaskInfo.baseIntent;
            if (intent != null && intent.getComponent() != null) {
                ComponentName component = runningTaskInfo.baseIntent.getComponent();
                Intent intent2 = runningTaskInfo.baseIntent;
                intent2.setClassName(component.getPackageName(), component.getClassName());
                intent2.setFlags(268435456);
                intent2.setFlags(134217728);
                intent2.putExtra("multi_instance_source", 1);
                Bundle bundle = new Bundle();
                bundle.putInt("extra_window_mode", 100);
                bundle.putInt(KEY_ZOOM_LAUNCH_FLAGS, 14);
                bundle.putInt(KEY_LAUNCH_DISPLAY_ID, runningTaskInfo.displayId);
                OplusZoomWindowManager.getInstance().startZoomWindow(intent2, bundle, runningTaskInfo.userId, component.getPackageName());
                return;
            }
            Slog.d(TAG, "startNewWindow failed because baseIntent is null or component is null");
        } catch (Exception e) {
            Slog.d(TAG, "startNewWindow failed: " + e.getMessage(), e);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    class TransitionHandler implements Transitions.TransitionHandler {
        public final ArrayMap<IBinder, AnimationRunner> mAnimations;
        private final List<IBinder> mPendingTransitionTokens;
        private final Supplier<SurfaceControl.Transaction> mTransactionSupplier;
        private final Transitions mTransitions;

        public TransitionHandler(Transitions transitions, Supplier<SurfaceControl.Transaction> supplier) {
            this.mPendingTransitionTokens = new ArrayList();
            this.mAnimations = new ArrayMap<>();
            this.mTransitions = transitions;
            this.mTransactionSupplier = supplier;
        }

        private SurfaceControl getOrCreateScreenshot(TransitionInfo.Change change, TransitionInfo.Change change2, SurfaceControl.Transaction transaction) {
            SurfaceControl snapshot = change.getSnapshot();
            if (snapshot != null) {
                transaction.reparent(snapshot, change2.getLeash());
                return snapshot;
            }
            Rect rect = new Rect(change.getStartAbsBounds());
            rect.offsetTo(0, 0);
            return ScreenshotUtils.takeScreenshot(transaction, change.getLeash(), change2.getLeash(), rect, Integer.MAX_VALUE);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Removed duplicated region for block: B:37:0x0101 A[PHI: r5
  0x0101: PHI (r5v3 int) = (r5v2 int), (r5v2 int), (r5v2 int), (r5v2 int), (r5v5 int) binds: [B:24:0x007c, B:26:0x0082, B:28:0x0086, B:30:0x008e, B:35:0x00dd] A[DONT_GENERATE, DONT_INLINE]] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public boolean handleFullscreenToFreeformAnimation(final android.os.IBinder r22, android.window.TransitionInfo r23, android.view.SurfaceControl.Transaction r24, android.view.SurfaceControl.Transaction r25, final com.android.wm.shell.transition.Transitions.TransitionFinishCallback r26) {
            /*
                Method dump skipped, instructions count: 284
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.fullscreen.FullscreenTaskOperations.TransitionHandler.handleFullscreenToFreeformAnimation(android.os.IBinder, android.window.TransitionInfo, android.view.SurfaceControl$Transaction, android.view.SurfaceControl$Transaction, com.android.wm.shell.transition.Transitions$TransitionFinishCallback):boolean");
        }

        public IBinder close(WindowContainerTransaction windowContainerTransaction) {
            return this.mTransitions.startTransition(2, windowContainerTransaction, null);
        }

        @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
        public WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
            if (transitionRequestInfo.getType() != 1106) {
                return null;
            }
            this.mPendingTransitionTokens.add(iBinder);
            WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
            Bundle bundle = new Bundle();
            bundle.putInt("android.activity.windowingMode", 100);
            bundle.putString(FlexibleUtils.FLEXIBLE_TASK_START_FROM, "fullScreenOperation");
            if (transitionRequestInfo.getTriggerTask() != null) {
                windowContainerTransaction.startTask(transitionRequestInfo.getTriggerTask().taskId, bundle);
                windowContainerTransaction.reorder(transitionRequestInfo.getTriggerTask().token, true);
            }
            return windowContainerTransaction;
        }

        @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
        public void mergeAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, IBinder iBinder2, Transitions.TransitionFinishCallback transitionFinishCallback) {
            if (OplusPanoramaWorkBranchAnimController.isTabletPanoramaWorkEnable()) {
                synchronized (this.mAnimations) {
                    try {
                        AnimationRunner animationRunner = this.mAnimations.get(iBinder2);
                        if (animationRunner != null && transitionInfo != null && (transitionInfo.getFlags() & 128) != 0) {
                            Slog.w(FullscreenTaskOperations.TAG, "mergeAnimation when recents transition isStarted:" + animationRunner.isStarted());
                            if (animationRunner.isStarted()) {
                                animationRunner.skipToEnd();
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }

        public IBinder moveToFreeform(WindowContainerTransaction windowContainerTransaction) {
            IBinder iBinderStartTransition = this.mTransitions.startTransition(1106, windowContainerTransaction, this);
            this.mPendingTransitionTokens.add(iBinderStartTransition);
            return iBinderStartTransition;
        }

        public IBinder moveToSplitscreen(WindowContainerTransaction windowContainerTransaction) {
            return null;
        }

        @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
        public boolean startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
            if (!this.mPendingTransitionTokens.contains(iBinder)) {
                return false;
            }
            boolean zHandleFullscreenToFreeformAnimation = transitionInfo.getType() == 1106 ? handleFullscreenToFreeformAnimation(iBinder, transitionInfo, transaction, transaction2, transitionFinishCallback) : false;
            this.mPendingTransitionTokens.remove(iBinder);
            return zHandleFullscreenToFreeformAnimation;
        }

        public TransitionHandler(Transitions transitions) {
            this(transitions, new EnterDesktopTaskTransitionHandler$$ExternalSyntheticLambda0());
        }
    }
}
