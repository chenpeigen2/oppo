package com.android.wm.shell.unfold.animation;

import android.animation.RectEvaluator;
import android.animation.TypeEvaluator;
import android.app.TaskInfo;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Insets;
import android.graphics.Rect;
import android.os.Trace;
import android.util.SparseArray;
import android.view.InsetsSource;
import android.view.InsetsState;
import android.view.SurfaceControl;
import android.view.WindowInsets;
import com.android.internal.policy.ScreenDecorationsUtils;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.locationbutton.ui.session.LocationButtonSession$setPadding$1$$ExternalSyntheticOutline0;
import com.android.wm.shell.common.DisplayInsetsController;
import com.android.wm.shell.shared.split.SplitScreenConstants;
import com.android.wm.shell.splitscreen.SplitScreen;
import com.android.wm.shell.splitscreen.SplitScreenController;
import com.android.wm.shell.sysui.ConfigurationChangeListener;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.unfold.UnfoldBackgroundController;
import dagger.Lazy;
import java.util.Optional;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class SplitTaskUnfoldAnimator implements UnfoldTaskAnimator, DisplayInsetsController.OnInsetsChangedListener, SplitScreen.SplitScreenListener, ConfigurationChangeListener {
    private static final float CROPPING_START_MARGIN_FRACTION = 0.05f;
    private static final String TAG = "SplitTaskUnfoldAnimator";
    private final Context mContext;
    private final DisplayInsetsController mDisplayInsetsController;
    private final Executor mExecutor;
    private InsetsSource mExpandedTaskbarInsetsSource;
    private final ShellController mShellController;
    private final Lazy mSplitScreenController;
    private final UnfoldBackgroundController mUnfoldBackgroundController;
    private float mWindowCornerRadiusPx;
    private static final TypeEvaluator<Rect> RECT_EVALUATOR = new RectEvaluator(new Rect());
    private static int mSplitToZoomTaskId = -1;
    private final SparseArray<AnimationContext> mAnimationContextByTaskId = new SparseArray<>();
    private final Rect mMainStageBounds = new Rect();
    private final Rect mSideStageBounds = new Rect();
    private final Rect mRootStageBounds = new Rect();

    @SplitScreenConstants.SplitPosition
    private int mMainStagePosition = -1;

    @SplitScreenConstants.SplitPosition
    private int mSideStagePosition = -1;

    public SplitTaskUnfoldAnimator(Context context, Executor executor, Lazy lazy, ShellController shellController, UnfoldBackgroundController unfoldBackgroundController, DisplayInsetsController displayInsetsController) {
        this.mDisplayInsetsController = displayInsetsController;
        this.mExecutor = executor;
        this.mContext = context;
        this.mShellController = shellController;
        this.mUnfoldBackgroundController = unfoldBackgroundController;
        this.mSplitScreenController = lazy;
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

    public static void setSplitToZoomTaskId(int i) {
        mSplitToZoomTaskId = i;
    }

    private void updateContexts() {
        for (int size = this.mAnimationContextByTaskId.size() - 1; size >= 0; size--) {
            this.mAnimationContextByTaskId.valueAt(size).update();
        }
    }

    @Override // com.android.wm.shell.unfold.animation.UnfoldTaskAnimator
    public void applyAnimationProgress(float f, SurfaceControl.Transaction transaction) {
        for (int size = this.mAnimationContextByTaskId.size() - 1; size >= 0; size--) {
            AnimationContext animationContextValueAt = this.mAnimationContextByTaskId.valueAt(size);
            if (animationContextValueAt.mStageType != -1) {
                animationContextValueAt.mCurrentCropRect.set(RECT_EVALUATOR.evaluate(f, animationContextValueAt.mStartCropRect, animationContextValueAt.mEndCropRect));
                transaction.setWindowCrop(animationContextValueAt.mLeash, animationContextValueAt.mCurrentCropRect).setCornerRadius(animationContextValueAt.mLeash, this.mWindowCornerRadiusPx);
            }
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
        updateContexts();
    }

    @Override // com.android.wm.shell.unfold.animation.UnfoldTaskAnimator
    public boolean isApplicableTask(TaskInfo taskInfo) {
        return taskInfo.hasParentTask() && taskInfo.isRunning && taskInfo.realActivity != null && taskInfo.getWindowingMode() == 6;
    }

    @Override // com.android.wm.shell.sysui.ConfigurationChangeListener
    public void onConfigurationChanged(Configuration configuration) {
        Trace.beginSection("SplitTaskUnfoldAnimator#onConfigurationChanged");
        this.mWindowCornerRadiusPx = ScreenDecorationsUtils.getWindowCornerRadius(this.mContext);
        Trace.endSection();
    }

    @Override // com.android.wm.shell.splitscreen.SplitScreen.SplitScreenListener
    public void onSplitBoundsChanged(Rect rect, Rect rect2, Rect rect3) {
        this.mRootStageBounds.set(rect);
        this.mMainStageBounds.set(rect2);
        this.mSideStageBounds.set(rect3);
        updateContexts();
    }

    @Override // com.android.wm.shell.splitscreen.SplitScreen.SplitScreenListener
    public void onSplitVisibilityChanged(boolean z) {
        this.mUnfoldBackgroundController.onSplitVisibilityChanged(z);
    }

    @Override // com.android.wm.shell.splitscreen.SplitScreen.SplitScreenListener
    public void onStagePositionChanged(int i, int i2) {
        if (i == 0) {
            this.mMainStagePosition = i2;
        } else {
            this.mSideStagePosition = i2;
        }
        updateContexts();
    }

    @Override // com.android.wm.shell.unfold.animation.UnfoldTaskAnimator
    public void onTaskAppeared(TaskInfo taskInfo, SurfaceControl surfaceControl) {
        mSplitToZoomTaskId = -1;
        this.mAnimationContextByTaskId.put(taskInfo.taskId, new AnimationContext(this, surfaceControl, 0));
    }

    @Override // com.android.wm.shell.splitscreen.SplitScreen.SplitScreenListener
    public void onTaskStageChanged(int i, int i2, boolean z) {
        AnimationContext animationContext = this.mAnimationContextByTaskId.get(i);
        if (animationContext != null) {
            animationContext.mStageType = i2;
            animationContext.update();
        }
    }

    @Override // com.android.wm.shell.unfold.animation.UnfoldTaskAnimator
    public void onTaskVanished(TaskInfo taskInfo) {
        int i = taskInfo.taskId;
        if (i != mSplitToZoomTaskId) {
            this.mAnimationContextByTaskId.remove(i);
            return;
        }
        LocationButtonSession$setPadding$1$$ExternalSyntheticOutline0.m(taskInfo.taskId, TAG, new StringBuilder("onTaskVanished don't resetSurface for:"));
    }

    @Override // com.android.wm.shell.unfold.animation.UnfoldTaskAnimator
    public void prepareFinishTransaction(SurfaceControl.Transaction transaction) {
        this.mUnfoldBackgroundController.removeBackground(transaction);
    }

    @Override // com.android.wm.shell.unfold.animation.UnfoldTaskAnimator
    public void prepareStartTransaction(SurfaceControl.Transaction transaction) {
        this.mUnfoldBackgroundController.ensureBackground(transaction);
    }

    @Override // com.android.wm.shell.unfold.animation.UnfoldTaskAnimator
    public void resetAllSurfaces(SurfaceControl.Transaction transaction) {
        for (int size = this.mAnimationContextByTaskId.size() - 1; size >= 0; size--) {
            AnimationContext animationContextValueAt = this.mAnimationContextByTaskId.valueAt(size);
            int iKeyAt = this.mAnimationContextByTaskId.keyAt(size);
            if (iKeyAt == mSplitToZoomTaskId) {
                KeyguardService$$ExternalSyntheticOutline0.m(iKeyAt, "don't resetTransformations for:", TAG);
            } else {
                resetSurface(transaction, animationContextValueAt);
            }
        }
    }

    @Override // com.android.wm.shell.unfold.animation.UnfoldTaskAnimator
    public void resetSurface(TaskInfo taskInfo, SurfaceControl.Transaction transaction) {
        AnimationContext animationContext = this.mAnimationContextByTaskId.get(taskInfo.taskId);
        if (animationContext != null) {
            resetSurface(transaction, animationContext);
        }
    }

    @Override // com.android.wm.shell.unfold.animation.UnfoldTaskAnimator
    public void start() {
        ((SplitScreenController) ((Optional) this.mSplitScreenController.get()).get()).asSplitScreen().registerSplitScreenListener(this, this.mExecutor);
    }

    @Override // com.android.wm.shell.unfold.animation.UnfoldTaskAnimator
    public void stop() {
        ((SplitScreenController) ((Optional) this.mSplitScreenController.get()).get()).asSplitScreen().unregisterSplitScreenListener(this);
    }

    private void resetSurface(SurfaceControl.Transaction transaction, AnimationContext animationContext) {
        transaction.setWindowCrop(animationContext.mLeash, null).setCornerRadius(animationContext.mLeash, 0.0f);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class AnimationContext {
        final Rect mCurrentCropRect;
        final Rect mEndCropRect;
        final SurfaceControl mLeash;

        @SplitScreen.StageType
        int mStageType;
        final Rect mStartCropRect;

        private AnimationContext(SurfaceControl surfaceControl) {
            this.mStartCropRect = new Rect();
            this.mEndCropRect = new Rect();
            this.mCurrentCropRect = new Rect();
            this.mStageType = -1;
            this.mLeash = surfaceControl;
            update();
        }

        private Insets getLandscapeMargins(int i, boolean z) {
            int i2;
            int i3 = 0;
            int i4 = z ? 0 : i;
            int i5 = this.mStageType;
            SplitTaskUnfoldAnimator splitTaskUnfoldAnimator = SplitTaskUnfoldAnimator.this;
            if ((i5 == 0 ? splitTaskUnfoldAnimator.mMainStagePosition : splitTaskUnfoldAnimator.mSideStagePosition) == 0) {
                i2 = 0;
                i3 = i;
            } else {
                i2 = i;
            }
            return Insets.of(i3, i, i2, i4);
        }

        private Insets getPortraitMargins(int i, boolean z) {
            int i2;
            int i3 = this.mStageType;
            SplitTaskUnfoldAnimator splitTaskUnfoldAnimator = SplitTaskUnfoldAnimator.this;
            int i4 = i3 == 0 ? splitTaskUnfoldAnimator.mMainStagePosition : splitTaskUnfoldAnimator.mSideStagePosition;
            int i5 = 0;
            if (i4 == 0) {
                i2 = 0;
                i5 = i;
            } else {
                i2 = z ? 0 : i;
            }
            return Insets.of(i, i5, i, i2);
        }

        private boolean isTaskbarExpanded() {
            return SplitTaskUnfoldAnimator.this.mExpandedTaskbarInsetsSource != null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void update() {
            Optional optional = (Optional) SplitTaskUnfoldAnimator.this.mSplitScreenController.get();
            if (optional.isPresent() && ((SplitScreenController) optional.get()).isSplitScreenReady()) {
                int i = this.mStageType;
                SplitTaskUnfoldAnimator splitTaskUnfoldAnimator = SplitTaskUnfoldAnimator.this;
                this.mStartCropRect.set(i == 0 ? splitTaskUnfoldAnimator.mMainStageBounds : splitTaskUnfoldAnimator.mSideStageBounds);
                boolean zIsTaskbarExpanded = isTaskbarExpanded();
                if (zIsTaskbarExpanded) {
                    Rect rect = this.mStartCropRect;
                    InsetsSource insetsSource = SplitTaskUnfoldAnimator.this.mExpandedTaskbarInsetsSource;
                    Rect rect2 = this.mStartCropRect;
                    rect.inset(insetsSource.calculateVisibleInsets(rect2, rect2));
                }
                this.mStartCropRect.offsetTo(0, 0);
                this.mEndCropRect.set(this.mStartCropRect);
                int iMax = (int) (Math.max(this.mEndCropRect.width(), this.mEndCropRect.height()) * SplitTaskUnfoldAnimator.CROPPING_START_MARGIN_FRACTION);
                this.mStartCropRect.inset(((SplitScreenController) optional.get()).isLeftRightSplit() ? getLandscapeMargins(iMax, zIsTaskbarExpanded) : getPortraitMargins(iMax, zIsTaskbarExpanded));
            }
        }

        public /* synthetic */ AnimationContext(SplitTaskUnfoldAnimator splitTaskUnfoldAnimator, SurfaceControl surfaceControl, int i) {
            this(surfaceControl);
        }
    }
}
