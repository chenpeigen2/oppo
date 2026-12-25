package com.android.wm.shell.back;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Handler;
import android.os.RemoteException;
import android.util.Log;
import android.view.Choreographer;
import android.view.IRemoteAnimationFinishedCallback;
import android.view.IRemoteAnimationRunner;
import android.view.RemoteAnimationTarget;
import android.view.SurfaceControl;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.Transformation;
import android.window.BackEvent;
import android.window.BackMotionEvent;
import android.window.BackNavigationInfo;
import android.window.BackProgressAnimator;
import android.window.IOnBackInvokedCallback;
import com.android.internal.dynamicanimation.animation.FloatValueHolder;
import com.android.internal.dynamicanimation.animation.SpringAnimation;
import com.android.internal.dynamicanimation.animation.SpringForce;
import com.android.internal.policy.SystemBarUtils;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.R;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.bubbles.BubbleController;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.animation.Interpolators;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.transition.AdaptiveSmoothShellAnimManager;
import com.android.wm.shell.util.ShellPerformanceUtils;
import com.coe.expr.Expressions$28$$ExternalSyntheticBUOutline0;
import java.util.Optional;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class CrossActivityBackAnimation extends ShellBackAnimation {
    public static final Companion Companion = new Companion(null);
    private static final float DEFAULT_FLING_VELOCITY = 120.0f;
    public static final float INITIAL_ENTERING_SCALE = 0.95f;
    private static final float MAX_FLING_VELOCITY = 1000.0f;
    public static final float MAX_SCALE = 0.85f;
    private static final float MAX_SCRIM_ALPHA_DARK = 0.8f;
    private static final float MAX_SCRIM_ALPHA_LIGHT = 0.2f;
    private static final float SPRING_SCALE = 100.0f;
    private CrossBackAnimationExt backAnimationExt;
    private final BackAnimationRunner backAnimationRunner;
    private final BackAnimationBackground background;
    private final Optional<BubbleController> bubbleController;
    private RemoteAnimationTarget closingTarget;
    private final Context context;
    private int customizedBackgroundColor;
    private final float displayBoundsMargin;
    private boolean enteringHasSameLetterbox;
    private RemoteAnimationTarget enteringTarget;
    private IRemoteAnimationFinishedCallback finishCallback;
    private float gestureProgress;
    private boolean isLetterboxed;
    private SurfaceControl leftLetterboxLayer;
    private int letterboxColor;
    private float maxScrimAlpha;
    private SurfaceControl rightLetterboxLayer;
    private final RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer;
    private SurfaceControl scrimLayer;
    private int statusbarHeight;
    private int swipeEdge;
    private final SurfaceControl.Transaction transaction;
    private boolean triggerBack;
    private final RectF startClosingRect = new RectF();
    private final RectF targetClosingRect = new RectF();
    private final RectF currentClosingRect = new RectF();
    private final RectF startEnteringRect = new RectF();
    private final RectF targetEnteringRect = new RectF();
    private final RectF currentEnteringRect = new RectF();
    private final Rect backAnimRect = new Rect();
    private final Rect screenSpaceBounds = new Rect();
    private final Rect cropRect = new Rect();
    private final RectF tempRectF = new RectF();
    private float cornerRadius = AdaptiveSmoothShellAnimManager.getInstance().getWindowCornerRadiusForPredictBack();
    private Runnable finishAnimations = new Runnable() { // from class: com.android.wm.shell.back.CrossActivityBackAnimation$finishAnimations$1
        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.finishAnimation();
        }
    };
    private final PointF initialTouchPos = new PointF();
    private final Matrix transformMatrix = new Matrix();
    private final float[] tmpFloat9 = new float[9];
    private final BackProgressAnimator progressAnimator = new BackProgressAnimator();
    private final Interpolator gestureInterpolator = Interpolators.BACK_GESTURE;
    private final Interpolator verticalMoveInterpolator = new DecelerateInterpolator();
    private final FloatValueHolder postCommitFlingScale = new FloatValueHolder(SPRING_SCALE);
    private float lastPostCommitFlingScale = SPRING_SCALE;
    private final SpringForce postCommitFlingSpring = new SpringForce(SPRING_SCALE).setStiffness(200.0f).setDampingRatio(0.75f);
    private final ProgressVelocityTracker velocityTracker = new ProgressVelocityTracker();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    final class Callback extends IOnBackInvokedCallback.Default {
        public Callback() {
        }

        public void onBackCancelled() {
            CrossActivityBackAnimation.this.triggerBack = false;
            CrossActivityBackAnimation.this.getBackAnimationExt().onBackCancelled();
        }

        public void onBackInvoked() {
            CrossActivityBackAnimation.this.getBackAnimationExt().onBackInvoked();
            CrossActivityBackAnimation.this.triggerBack = true;
            CrossActivityBackAnimation.this.progressAnimator.reset();
            CrossActivityBackAnimation crossActivityBackAnimation = CrossActivityBackAnimation.this;
            crossActivityBackAnimation.onGestureCommitted(crossActivityBackAnimation.velocityTracker.calculateVelocity());
        }

        public void onBackProgressed(BackMotionEvent backMotionEvent) {
            CrossActivityBackAnimation.this.getBackAnimationExt().onBackProgressed(backMotionEvent);
            CrossActivityBackAnimation.this.triggerBack = backMotionEvent.getTriggerBack();
            CrossActivityBackAnimation.this.progressAnimator.onBackProgressed(backMotionEvent);
        }

        public void onBackStarted(BackMotionEvent backMotionEvent) throws Resources.NotFoundException {
            CrossActivityBackAnimation.this.progressAnimator.removeOnBackCancelledFinishCallback();
            CrossActivityBackAnimation.this.background.removeBackground(CrossActivityBackAnimation.this.getTransaction());
            CrossActivityBackAnimation.this.applyTransaction();
            CrossActivityBackAnimation.this.removeScrimLayer();
            CrossActivityBackAnimation.this.getBackAnimationExt().onBackStarted(backMotionEvent);
            CrossActivityBackAnimation.this.startBackAnimation(backMotionEvent);
            BackProgressAnimator backProgressAnimator = CrossActivityBackAnimation.this.progressAnimator;
            final CrossActivityBackAnimation crossActivityBackAnimation = CrossActivityBackAnimation.this;
            backProgressAnimator.onBackStarted(backMotionEvent, new BackProgressAnimator.ProgressCallback() { // from class: com.android.wm.shell.back.CrossActivityBackAnimation$Callback$onBackStarted$1
                public final void onProgressUpdate(BackEvent backEvent) {
                    crossActivityBackAnimation.onGestureProgress(backEvent);
                }
            });
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class FlingMode {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ FlingMode[] $VALUES;
        public static final FlingMode NO_FLING = new FlingMode("NO_FLING", 0);
        public static final FlingMode FLING_SHRINK = new FlingMode("FLING_SHRINK", 1);
        public static final FlingMode FLING_BOUNCE = new FlingMode("FLING_BOUNCE", 2);

        private static final /* synthetic */ FlingMode[] $values() {
            return new FlingMode[]{NO_FLING, FLING_SHRINK, FLING_BOUNCE};
        }

        static {
            FlingMode[] flingModeArr$values = $values();
            $VALUES = flingModeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(flingModeArr$values);
        }

        private FlingMode(String str, int i) {
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static FlingMode valueOf(String str) {
            return (FlingMode) Enum.valueOf(FlingMode.class, str);
        }

        public static FlingMode[] values() {
            return (FlingMode[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    final class Runner extends IRemoteAnimationRunner.Default {
        public Runner() {
        }

        public void onAnimationCancelled() {
            CrossActivityBackAnimation.this.finishAnimation();
        }

        public void onAnimationStart(int i, RemoteAnimationTarget[] remoteAnimationTargetArr, RemoteAnimationTarget[] remoteAnimationTargetArr2, RemoteAnimationTarget[] remoteAnimationTargetArr3, IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback) {
            ProtoLog.d(ShellProtoLogGroup.WM_SHELL_BACK_PREVIEW, "Start back to activity animation.", new Object[0]);
            for (RemoteAnimationTarget remoteAnimationTarget : remoteAnimationTargetArr) {
                CrossActivityBackAnimation.this.getBackAnimationExt().initBackAnimContinueStates(remoteAnimationTarget);
                int i2 = remoteAnimationTarget.mode;
                if (i2 == 0) {
                    CrossActivityBackAnimation.this.setEnteringTarget(remoteAnimationTarget);
                } else if (i2 == 1) {
                    CrossActivityBackAnimation.this.setClosingTarget(remoteAnimationTarget);
                }
            }
            CrossActivityBackAnimation.this.finishCallback = iRemoteAnimationFinishedCallback;
            ShellPerformanceUtils.notifySfAnimating(1000);
        }
    }

    public CrossActivityBackAnimation(Context context, BackAnimationBackground backAnimationBackground, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, SurfaceControl.Transaction transaction, @ShellMainThread Handler handler, Optional<BubbleController> optional) {
        this.context = context;
        this.background = backAnimationBackground;
        this.rootTaskDisplayAreaOrganizer = rootTaskDisplayAreaOrganizer;
        this.transaction = transaction;
        this.bubbleController = optional;
        this.statusbarHeight = SystemBarUtils.getStatusBarHeight(context);
        this.backAnimationExt = new CrossBackAnimationExt(context, transaction, handler, this.finishAnimations);
        this.backAnimationRunner = new BackAnimationRunner(new Callback(), new Runner(), context, 84, handler);
        this.displayBoundsMargin = context.getResources().getDimension(R.dimen.cross_task_back_vertical_margin);
    }

    public static /* synthetic */ void applyTransform$default(CrossActivityBackAnimation crossActivityBackAnimation, SurfaceControl surfaceControl, RectF rectF, float f, Transformation transformation, FlingMode flingMode, int i, Object obj) {
        if (obj != null) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("Super calls with default arguments not supported in this target, function: applyTransform");
            return;
        }
        if ((i & 8) != 0) {
            transformation = null;
        }
        Transformation transformation2 = transformation;
        if ((i & 16) != 0) {
            flingMode = FlingMode.NO_FLING;
        }
        crossActivityBackAnimation.applyTransform(surfaceControl, rectF, f, transformation2, flingMode);
    }

    private final SurfaceControl ensureLetterbox(Rect rect) {
        SurfaceControl.Builder hidden = new SurfaceControl.Builder().setName("Cross-Activity back animation letterbox").setCallsite("CrossActivityBackAnimation").setColorLayer().setOpaque(true).setHidden(false);
        RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer = this.rootTaskDisplayAreaOrganizer;
        RemoteAnimationTarget remoteAnimationTarget = this.closingTarget;
        remoteAnimationTarget.getClass();
        rootTaskDisplayAreaOrganizer.attachToDisplayArea(remoteAnimationTarget.taskInfo.getDisplayId(), hidden);
        SurfaceControl surfaceControlBuild = hidden.build();
        SurfaceControl.Transaction crop = this.transaction.setColor(surfaceControlBuild, new float[]{Color.red(this.letterboxColor) / 255.0f, Color.green(this.letterboxColor) / 255.0f, Color.blue(this.letterboxColor) / 255.0f}).setCrop(surfaceControlBuild, rect);
        RemoteAnimationTarget remoteAnimationTarget2 = this.closingTarget;
        remoteAnimationTarget2.getClass();
        crop.setRelativeLayer(surfaceControlBuild, remoteAnimationTarget2.leash, 1).show(surfaceControlBuild);
        return surfaceControlBuild;
    }

    private final void ensureLetterboxes() {
        RemoteAnimationTarget remoteAnimationTarget = this.closingTarget;
        if (remoteAnimationTarget != null) {
            if (remoteAnimationTarget.localBounds.left != 0 && this.leftLetterboxLayer == null) {
                this.leftLetterboxLayer = ensureLetterbox(new Rect(0, remoteAnimationTarget.windowConfiguration.getBounds().top, remoteAnimationTarget.localBounds.left, remoteAnimationTarget.windowConfiguration.getBounds().bottom));
            }
            if (remoteAnimationTarget.localBounds.right == remoteAnimationTarget.windowConfiguration.getBounds().right || this.rightLetterboxLayer != null) {
                return;
            }
            this.rightLetterboxLayer = ensureLetterbox(new Rect(remoteAnimationTarget.localBounds.right, remoteAnimationTarget.windowConfiguration.getBounds().top, remoteAnimationTarget.windowConfiguration.getBounds().right, remoteAnimationTarget.windowConfiguration.getBounds().bottom));
        }
    }

    private final void ensureScrimLayer() {
        Rect bounds;
        if (this.scrimLayer != null) {
            return;
        }
        boolean zIsDarkMode = CrossActivityBackAnimationKt.isDarkMode(this.context);
        SurfaceControl.Builder hidden = new SurfaceControl.Builder().setName("Cross-Activity back animation scrim").setCallsite("CrossActivityBackAnimation").setColorLayer().setOpaque(false).setHidden(false);
        RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer = this.rootTaskDisplayAreaOrganizer;
        RemoteAnimationTarget remoteAnimationTarget = this.closingTarget;
        remoteAnimationTarget.getClass();
        rootTaskDisplayAreaOrganizer.attachToDisplayArea(remoteAnimationTarget.taskInfo.getDisplayId(), hidden);
        this.scrimLayer = hidden.build();
        float[] fArr = {0.0f, 0.0f, 0.0f};
        float f = zIsDarkMode ? 0.8f : 0.2f;
        this.maxScrimAlpha = f;
        this.maxScrimAlpha = this.backAnimationExt.ensureScrimLayerForContinue(this.enteringTarget, f, this.transaction);
        boolean z = this.isLetterboxed;
        RemoteAnimationTarget remoteAnimationTarget2 = this.closingTarget;
        if (z) {
            remoteAnimationTarget2.getClass();
            bounds = remoteAnimationTarget2.windowConfiguration.getBounds();
        } else {
            remoteAnimationTarget2.getClass();
            bounds = remoteAnimationTarget2.localBounds;
        }
        SurfaceControl.Transaction color = this.transaction.setColor(this.scrimLayer, fArr);
        SurfaceControl surfaceControl = this.scrimLayer;
        surfaceControl.getClass();
        SurfaceControl.Transaction alpha = color.setAlpha(surfaceControl, this.maxScrimAlpha);
        SurfaceControl surfaceControl2 = this.scrimLayer;
        surfaceControl2.getClass();
        SurfaceControl.Transaction crop = alpha.setCrop(surfaceControl2, bounds);
        SurfaceControl surfaceControl3 = this.scrimLayer;
        surfaceControl3.getClass();
        SurfaceControl.Transaction taskAlignedCornerRadius = setTaskAlignedCornerRadius(crop, surfaceControl3);
        SurfaceControl surfaceControl4 = this.scrimLayer;
        surfaceControl4.getClass();
        RemoteAnimationTarget remoteAnimationTarget3 = this.closingTarget;
        remoteAnimationTarget3.getClass();
        taskAlignedCornerRadius.setRelativeLayer(surfaceControl4, remoteAnimationTarget3.leash, -1).show(this.scrimLayer);
    }

    private final int getBackgroundColor() {
        int i = this.customizedBackgroundColor;
        if (i != 0) {
            return i;
        }
        if (this.isLetterboxed) {
            return this.letterboxColor;
        }
        RemoteAnimationTarget remoteAnimationTarget = this.enteringTarget;
        if (remoteAnimationTarget == null) {
            return 0;
        }
        remoteAnimationTarget.getClass();
        ActivityManager.TaskDescription taskDescription = remoteAnimationTarget.taskInfo.taskDescription;
        taskDescription.getClass();
        return taskDescription.getBackgroundColor();
    }

    private final float[] getTaskAlignedCornerRadii() {
        RemoteAnimationTarget remoteAnimationTarget = this.closingTarget;
        remoteAnimationTarget.getClass();
        Rect bounds = remoteAnimationTarget.taskInfo.configuration.windowConfiguration.getBounds();
        RemoteAnimationTarget remoteAnimationTarget2 = this.closingTarget;
        remoteAnimationTarget2.getClass();
        Rect rect = remoteAnimationTarget2.localBounds;
        boolean z = rect.top <= bounds.top;
        boolean z2 = rect.right >= bounds.right;
        boolean z3 = rect.bottom >= bounds.bottom;
        boolean z4 = rect.left <= bounds.left;
        float f = 0.0f;
        float f2 = (z4 && z) ? this.cornerRadius : 0.0f;
        float f3 = (z && z2) ? this.cornerRadius : 0.0f;
        float f4 = (z2 && z3) ? this.cornerRadius : 0.0f;
        if (z3 && z4) {
            f = this.cornerRadius;
        }
        return new float[]{f2, f3, f4, f};
    }

    private final float getYOffset(RectF rectF, float f) {
        int iHeight = this.backAnimRect.height();
        float f2 = f - this.initialTouchPos.y;
        float f3 = iHeight;
        float f4 = f3 / 2.0f;
        return Math.max(0.0f, ((f3 - rectF.height()) / 2.0f) - this.displayBoundsMargin) * this.verticalMoveInterpolator.getInterpolation(Math.min(f4, Math.abs(f2)) / f4) * (f2 < 0.0f ? -1 : 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onGestureProgress(BackEvent backEvent) {
        float interpolation = this.gestureInterpolator.getInterpolation(backEvent.getProgress());
        this.gestureProgress = interpolation;
        CrossActivityBackAnimationKt.setInterpolatedRectF(this.currentClosingRect, this.startClosingRect, this.targetClosingRect, interpolation);
        this.currentClosingRect.offset(0.0f, getYOffset(this.currentClosingRect, backEvent.getTouchY()));
        CrossBackAnimationExt crossBackAnimationExt = this.backAnimationExt;
        RemoteAnimationTarget remoteAnimationTarget = this.closingTarget;
        SurfaceControl surfaceControl = remoteAnimationTarget != null ? remoteAnimationTarget.leash : null;
        RemoteAnimationTarget remoteAnimationTarget2 = this.enteringTarget;
        crossBackAnimationExt.updateGestureBackProgress(backEvent, surfaceControl, remoteAnimationTarget2 != null ? remoteAnimationTarget2.leash : null, this.scrimLayer);
    }

    private final boolean removeLayer(SurfaceControl surfaceControl) {
        if (surfaceControl == null || !surfaceControl.isValid()) {
            return false;
        }
        this.transaction.remove(surfaceControl);
        return true;
    }

    private final void removeLetterbox() {
        if (removeLayer(this.leftLetterboxLayer) || removeLayer(this.rightLetterboxLayer)) {
            applyTransaction();
        }
        this.leftLetterboxLayer = null;
        this.rightLetterboxLayer = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void removeScrimLayer() {
        if (removeLayer(this.scrimLayer)) {
            applyTransaction();
        }
        this.scrimLayer = null;
    }

    private final SurfaceControl.Transaction setTaskAlignedCornerRadius(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl) {
        return transaction;
    }

    public final void applyTransaction() {
        this.transaction.setFrameTimelineVsync(Choreographer.getInstance().getVsyncId());
        this.transaction.apply();
    }

    public final void applyTransform(SurfaceControl surfaceControl, RectF rectF, float f, Transformation transformation, FlingMode flingMode) {
        Matrix matrix;
        float f2;
        if (surfaceControl == null || !surfaceControl.isValid()) {
            return;
        }
        this.tempRectF.set(rectF);
        if (flingMode != FlingMode.NO_FLING) {
            float fMin = Math.min(this.postCommitFlingScale.getValue() / SPRING_SCALE, flingMode == FlingMode.FLING_BOUNCE ? 1.0f : this.lastPostCommitFlingScale);
            this.lastPostCommitFlingScale = fMin;
            CrossActivityBackAnimationKt.scaleCentered$default(this.tempRectF, fMin, 0.0f, 0.0f, 6, null);
        }
        float fWidth = this.tempRectF.width() / this.backAnimRect.width();
        if (transformation == null || (matrix = transformation.getMatrix()) == null) {
            matrix = this.transformMatrix;
            matrix.reset();
        }
        if (this.isLetterboxed && this.enteringHasSameLetterbox) {
            RemoteAnimationTarget remoteAnimationTarget = this.closingTarget;
            remoteAnimationTarget.getClass();
            f2 = remoteAnimationTarget.localBounds.left;
        } else {
            f2 = 0.0f;
        }
        matrix.postScale(fWidth, fWidth, f2, 0.0f);
        RectF rectF2 = this.tempRectF;
        matrix.postTranslate(rectF2.left, rectF2.top);
        this.transaction.setAlpha(surfaceControl, f).setMatrix(surfaceControl, matrix, this.tmpFloat9).setCrop(surfaceControl, this.cropRect).setCornerRadius(surfaceControl, this.cornerRadius);
    }

    public void finishAnimation() {
        SurfaceControl surfaceControl;
        Log.d("CrossActivityBackAnimation", "CrossActivityBackAnimation#finishAnimation finishCallback " + this.finishCallback);
        RemoteAnimationTarget remoteAnimationTarget = this.enteringTarget;
        if (remoteAnimationTarget != null) {
            SurfaceControl surfaceControl2 = remoteAnimationTarget.leash;
            if (surfaceControl2 != null && surfaceControl2.isValid()) {
                this.transaction.setCornerRadius(remoteAnimationTarget.leash, 0.0f);
                if (!this.triggerBack) {
                    this.transaction.setAlpha(remoteAnimationTarget.leash, 0.0f);
                }
                remoteAnimationTarget.leash.release();
            }
            this.enteringTarget = null;
        }
        RemoteAnimationTarget remoteAnimationTarget2 = this.closingTarget;
        if (remoteAnimationTarget2 != null && (surfaceControl = remoteAnimationTarget2.leash) != null) {
            surfaceControl.release();
        }
        this.closingTarget = null;
        this.background.removeBackground(this.transaction);
        applyTransaction();
        this.transformMatrix.reset();
        this.initialTouchPos.set(0.0f, 0.0f);
        try {
            IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback = this.finishCallback;
            if (iRemoteAnimationFinishedCallback != null) {
                iRemoteAnimationFinishedCallback.onAnimationFinished();
            }
        } catch (RemoteException e) {
            e.printStackTrace();
        }
        this.finishCallback = null;
        removeScrimLayer();
        removeLetterbox();
        this.isLetterboxed = false;
        this.enteringHasSameLetterbox = false;
        this.lastPostCommitFlingScale = SPRING_SCALE;
        this.gestureProgress = 0.0f;
        this.triggerBack = false;
        this.velocityTracker.resetTracking();
    }

    public abstract boolean getAllowEnteringYShift();

    public final Rect getBackAnimRect() {
        return this.backAnimRect;
    }

    public final CrossBackAnimationExt getBackAnimationExt() {
        return this.backAnimationExt;
    }

    public final RemoteAnimationTarget getClosingTarget() {
        return this.closingTarget;
    }

    public final float getCornerRadius() {
        return this.cornerRadius;
    }

    public final RectF getCurrentClosingRect() {
        return this.currentClosingRect;
    }

    public final RectF getCurrentEnteringRect() {
        return this.currentEnteringRect;
    }

    public final int getCustomizedBackgroundColor() {
        return this.customizedBackgroundColor;
    }

    public final float getDisplayBoundsMargin() {
        return this.displayBoundsMargin;
    }

    public final RemoteAnimationTarget getEnteringTarget() {
        return this.enteringTarget;
    }

    public final float getGestureProgress() {
        return this.gestureProgress;
    }

    public abstract long getPostCommitAnimationDuration();

    public Transformation getPreCommitEnteringBaseTransformation(float f) {
        return null;
    }

    @Override // com.android.wm.shell.back.ShellBackAnimation
    public BackAnimationRunner getRunner() {
        return this.backAnimationRunner;
    }

    public final RectF getStartClosingRect() {
        return this.startClosingRect;
    }

    public final RectF getStartEnteringRect() {
        return this.startEnteringRect;
    }

    public final RectF getTargetClosingRect() {
        return this.targetClosingRect;
    }

    public final RectF getTargetEnteringRect() {
        return this.targetEnteringRect;
    }

    public final SurfaceControl.Transaction getTransaction() {
        return this.transaction;
    }

    @Override // com.android.wm.shell.back.ShellBackAnimation
    public void onConfigurationChanged(Configuration configuration) {
        this.cornerRadius = AdaptiveSmoothShellAnimManager.getInstance().getWindowCornerRadiusForPredictBack();
        this.statusbarHeight = SystemBarUtils.getStatusBarHeight(this.context);
    }

    public void onGestureCommitted(float f) {
        RemoteAnimationTarget remoteAnimationTarget = this.closingTarget;
        if ((remoteAnimationTarget != null ? remoteAnimationTarget.leash : null) != null) {
            RemoteAnimationTarget remoteAnimationTarget2 = this.enteringTarget;
            if ((remoteAnimationTarget2 != null ? remoteAnimationTarget2.leash : null) != null) {
                remoteAnimationTarget2.getClass();
                if (remoteAnimationTarget2.leash.isValid()) {
                    RemoteAnimationTarget remoteAnimationTarget3 = this.closingTarget;
                    remoteAnimationTarget3.getClass();
                    if (remoteAnimationTarget3.leash.isValid()) {
                        int i = this.swipeEdge;
                        float f2 = f * SPRING_SCALE * 0.14999998f * ((i == 0 || i == 1) ? 2.0f : 1.0f);
                        if (this.gestureProgress < 0.1f && f2 < DEFAULT_FLING_VELOCITY) {
                            f2 = 120.0f;
                        }
                        SpringAnimation spring = new SpringAnimation(this.postCommitFlingScale, SPRING_SCALE).setStartVelocity(-RangesKt___RangesKt.coerceIn(f2, 0.0f, MAX_FLING_VELOCITY)).setStartValue(SPRING_SCALE).setSpring(this.postCommitFlingSpring);
                        spring.start();
                        spring.doAnimationFrame(Choreographer.getInstance().getLastFrameTimeNanos() / 1000000);
                        ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(getPostCommitAnimationDuration());
                        duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.android.wm.shell.back.CrossActivityBackAnimation.onGestureCommitted.1
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                float animatedFraction = valueAnimator.getAnimatedFraction();
                                CrossActivityBackAnimation.this.onPostCommitProgress(animatedFraction);
                                if (animatedFraction > 0.8f) {
                                    CrossActivityBackAnimation.this.background.resetStatusBarCustomization();
                                }
                            }
                        });
                        duration.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.back.CrossActivityBackAnimation.onGestureCommitted.2
                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public void onAnimationEnd(Animator animator) {
                            }
                        });
                        duration.start();
                        return;
                    }
                }
            }
        }
        finishAnimation();
    }

    public void onPostCommitProgress(float f) {
    }

    @Override // com.android.wm.shell.back.ShellBackAnimation
    public boolean prepareNextAnimation(BackNavigationInfo.CustomAnimationInfo customAnimationInfo, int i) {
        this.letterboxColor = i;
        return false;
    }

    public abstract void preparePreCommitClosingRectMovement(int i);

    public abstract void preparePreCommitEnteringRectMovement();

    public final void setBackAnimationExt(CrossBackAnimationExt crossBackAnimationExt) {
        this.backAnimationExt = crossBackAnimationExt;
    }

    public final void setClosingTarget(RemoteAnimationTarget remoteAnimationTarget) {
        this.closingTarget = remoteAnimationTarget;
    }

    public final void setCornerRadius(float f) {
        this.cornerRadius = f;
    }

    public final void setCustomizedBackgroundColor(int i) {
        this.customizedBackgroundColor = i;
    }

    public final void setEnteringTarget(RemoteAnimationTarget remoteAnimationTarget) {
        this.enteringTarget = remoteAnimationTarget;
    }

    public final void setGestureProgress(float f) {
        this.gestureProgress = f;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void startBackAnimation(android.window.BackMotionEvent r13) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 422
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.back.CrossActivityBackAnimation.startBackAnimation(android.window.BackMotionEvent):void");
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
