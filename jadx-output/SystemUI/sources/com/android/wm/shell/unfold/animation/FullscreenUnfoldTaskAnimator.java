package com.android.wm.shell.unfold.animation;

import android.animation.RectEvaluator;
import android.animation.TypeEvaluator;
import android.annotation.NonNull;
import android.app.TaskInfo;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Trace;
import android.util.MathUtils;
import android.util.SparseArray;
import android.view.InsetsSource;
import android.view.InsetsState;
import android.view.SurfaceControl;
import android.view.WindowInsets;
import com.android.internal.policy.ScreenDecorationsUtils;
import com.android.wm.shell.common.DisplayInsetsController;
import com.android.wm.shell.sysui.ConfigurationChangeListener;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.unfold.UnfoldBackgroundController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class FullscreenUnfoldTaskAnimator implements UnfoldTaskAnimator, DisplayInsetsController.OnInsetsChangedListener, ConfigurationChangeListener {
    private static final float END_SCALE = 1.0f;
    private static final float HORIZONTAL_START_MARGIN = 0.08f;
    private static final float START_SCALE = 0.94f;
    private static final float VERTICAL_START_MARGIN = 0.03f;
    private final SparseArray<AnimationContext> mAnimationContextByTaskId = new SparseArray<>();
    private final UnfoldBackgroundController mBackgroundController;
    private final Context mContext;
    private final DisplayInsetsController mDisplayInsetsController;
    private InsetsSource mExpandedTaskbarInsetsSource;
    private final ShellController mShellController;
    private float mWindowCornerRadiusPx;
    private static final float[] FLOAT_9 = new float[9];
    private static final TypeEvaluator<Rect> RECT_EVALUATOR = new RectEvaluator(new Rect());

    public FullscreenUnfoldTaskAnimator(Context context, @NonNull UnfoldBackgroundController unfoldBackgroundController, ShellController shellController, DisplayInsetsController displayInsetsController) {
        this.mContext = context;
        this.mDisplayInsetsController = displayInsetsController;
        this.mBackgroundController = unfoldBackgroundController;
        this.mShellController = shellController;
        this.mWindowCornerRadiusPx = ScreenDecorationsUtils.getWindowCornerRadius(context);
    }

    private static InsetsSource getExpandedTaskbarSource(InsetsState insetsState) {
        for (int iSourceSize = insetsState.sourceSize() - 1; iSourceSize >= 0; iSourceSize--) {
            InsetsSource insetsSourceSourceAt = insetsState.sourceAt(iSourceSize);
            if (insetsSourceSourceAt.getType() == WindowInsets.Type.navigationBars() && insetsSourceSourceAt.hasFlags(2)) {
                return insetsSourceSourceAt;
            }
        }
        return null;
    }

    private void resetSurface(AnimationContext animationContext, SurfaceControl.Transaction transaction) {
        SurfaceControl.Transaction matrix = transaction.setWindowCrop(animationContext.mLeash, null).setCornerRadius(animationContext.mLeash, 0.0f).setMatrix(animationContext.mLeash, 1.0f, 0.0f, 0.0f, 1.0f);
        SurfaceControl surfaceControl = animationContext.mLeash;
        Point point = animationContext.mTaskInfo.positionInParent;
        matrix.setPosition(surfaceControl, point.x, point.y);
    }

    @Override // com.android.wm.shell.unfold.animation.UnfoldTaskAnimator
    public void applyAnimationProgress(float f, SurfaceControl.Transaction transaction) {
        if (this.mAnimationContextByTaskId.size() == 0) {
            return;
        }
        for (int size = this.mAnimationContextByTaskId.size() - 1; size >= 0; size--) {
            AnimationContext animationContextValueAt = this.mAnimationContextByTaskId.valueAt(size);
            animationContextValueAt.mCurrentCropRect.set(RECT_EVALUATOR.evaluate(f, animationContextValueAt.mStartCropRect, animationContextValueAt.mEndCropRect));
            float fLerp = MathUtils.lerp(START_SCALE, 1.0f, f);
            animationContextValueAt.mMatrix.setScale(fLerp, fLerp, animationContextValueAt.mCurrentCropRect.exactCenterX(), animationContextValueAt.mCurrentCropRect.exactCenterY());
            transaction.setWindowCrop(animationContextValueAt.mLeash, animationContextValueAt.mCurrentCropRect).setMatrix(animationContextValueAt.mLeash, animationContextValueAt.mMatrix, FLOAT_9).setCornerRadius(animationContextValueAt.mLeash, this.mWindowCornerRadiusPx).show(animationContextValueAt.mLeash);
        }
    }

    @Override // com.android.wm.shell.unfold.animation.UnfoldTaskAnimator
    public void clearTasks() {
        this.mAnimationContextByTaskId.clear();
    }

    @Override // com.android.wm.shell.unfold.animation.UnfoldTaskAnimator
    public boolean hasActiveTasks() {
        return this.mAnimationContextByTaskId.size() > 0;
    }

    @Override // com.android.wm.shell.unfold.animation.UnfoldTaskAnimator
    public void init() {
        this.mDisplayInsetsController.addInsetsChangedListener(0, this);
        this.mShellController.addConfigurationChangeListener(this);
    }

    @Override // com.android.wm.shell.common.DisplayInsetsController.OnInsetsChangedListener
    public void insetsChanged(InsetsState insetsState) {
        this.mExpandedTaskbarInsetsSource = getExpandedTaskbarSource(insetsState);
        for (int size = this.mAnimationContextByTaskId.size() - 1; size >= 0; size--) {
            AnimationContext animationContextValueAt = this.mAnimationContextByTaskId.valueAt(size);
            animationContextValueAt.update(this.mExpandedTaskbarInsetsSource, animationContextValueAt.mTaskInfo);
        }
    }

    @Override // com.android.wm.shell.unfold.animation.UnfoldTaskAnimator
    public boolean isApplicableTask(TaskInfo taskInfo) {
        return (taskInfo == null || !taskInfo.isVisible() || taskInfo.realActivity == null || taskInfo.getWindowingMode() != 1 || taskInfo.getActivityType() == 2) ? false : true;
    }

    @Override // com.android.wm.shell.sysui.ConfigurationChangeListener
    public void onConfigurationChanged(Configuration configuration) {
        Trace.beginSection("FullscreenUnfoldTaskAnimator#onConfigurationChanged");
        this.mWindowCornerRadiusPx = ScreenDecorationsUtils.getWindowCornerRadius(this.mContext);
        Trace.endSection();
    }

    @Override // com.android.wm.shell.unfold.animation.UnfoldTaskAnimator
    public void onTaskAppeared(TaskInfo taskInfo, SurfaceControl surfaceControl) {
        this.mAnimationContextByTaskId.put(taskInfo.taskId, new AnimationContext(this, surfaceControl, this.mExpandedTaskbarInsetsSource, taskInfo, 0));
    }

    @Override // com.android.wm.shell.unfold.animation.UnfoldTaskAnimator
    public void onTaskChanged(TaskInfo taskInfo) {
        AnimationContext animationContext = this.mAnimationContextByTaskId.get(taskInfo.taskId);
        if (animationContext != null) {
            animationContext.update(this.mExpandedTaskbarInsetsSource, taskInfo);
        }
    }

    @Override // com.android.wm.shell.unfold.animation.UnfoldTaskAnimator
    public void onTaskVanished(TaskInfo taskInfo) {
        this.mAnimationContextByTaskId.remove(taskInfo.taskId);
    }

    @Override // com.android.wm.shell.unfold.animation.UnfoldTaskAnimator
    public void prepareFinishTransaction(SurfaceControl.Transaction transaction) {
        this.mBackgroundController.removeBackground(transaction);
    }

    @Override // com.android.wm.shell.unfold.animation.UnfoldTaskAnimator
    public void prepareStartTransaction(SurfaceControl.Transaction transaction) {
        this.mBackgroundController.ensureBackground(transaction);
    }

    @Override // com.android.wm.shell.unfold.animation.UnfoldTaskAnimator
    public void resetAllSurfaces(SurfaceControl.Transaction transaction) {
        for (int size = this.mAnimationContextByTaskId.size() - 1; size >= 0; size--) {
            resetSurface(this.mAnimationContextByTaskId.valueAt(size), transaction);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class AnimationContext {
        final Rect mCurrentCropRect;
        final Rect mEndCropRect;
        final SurfaceControl mLeash;
        final Matrix mMatrix;
        final Rect mStartCropRect;
        TaskInfo mTaskInfo;

        private AnimationContext(FullscreenUnfoldTaskAnimator fullscreenUnfoldTaskAnimator, SurfaceControl surfaceControl, InsetsSource insetsSource, TaskInfo taskInfo) {
            this.mStartCropRect = new Rect();
            this.mEndCropRect = new Rect();
            this.mCurrentCropRect = new Rect();
            this.mMatrix = new Matrix();
            this.mLeash = surfaceControl;
            update(insetsSource, taskInfo);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void update(InsetsSource insetsSource, TaskInfo taskInfo) {
            this.mTaskInfo = taskInfo;
            this.mStartCropRect.set(taskInfo.getConfiguration().windowConfiguration.getBounds());
            if (insetsSource != null) {
                Rect rect = this.mStartCropRect;
                rect.inset(insetsSource.calculateVisibleInsets(rect, rect));
            }
            this.mEndCropRect.set(this.mStartCropRect);
            int iWidth = (int) (this.mEndCropRect.width() * FullscreenUnfoldTaskAnimator.HORIZONTAL_START_MARGIN);
            Rect rect2 = this.mStartCropRect;
            Rect rect3 = this.mEndCropRect;
            rect2.left = rect3.left + iWidth;
            rect2.right = rect3.right - iWidth;
            int iHeight = (int) (rect3.height() * FullscreenUnfoldTaskAnimator.VERTICAL_START_MARGIN);
            Rect rect4 = this.mStartCropRect;
            Rect rect5 = this.mEndCropRect;
            rect4.top = rect5.top + iHeight;
            rect4.bottom = rect5.bottom - iHeight;
        }

        public /* synthetic */ AnimationContext(FullscreenUnfoldTaskAnimator fullscreenUnfoldTaskAnimator, SurfaceControl surfaceControl, InsetsSource insetsSource, TaskInfo taskInfo, int i) {
            this(fullscreenUnfoldTaskAnimator, surfaceControl, insetsSource, taskInfo);
        }
    }

    @Override // com.android.wm.shell.unfold.animation.UnfoldTaskAnimator
    public void resetSurface(TaskInfo taskInfo, SurfaceControl.Transaction transaction) {
        AnimationContext animationContext = this.mAnimationContextByTaskId.get(taskInfo.taskId);
        if (animationContext != null) {
            resetSurface(animationContext, transaction);
        }
    }
}
