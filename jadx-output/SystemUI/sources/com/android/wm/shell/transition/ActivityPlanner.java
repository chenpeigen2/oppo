package com.android.wm.shell.transition;

import android.annotation.NonNull;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.IBinder;
import android.view.SurfaceControl;
import android.view.animation.Animation;
import android.window.TransitionInfo;
import com.android.internal.policy.ScreenDecorationsUtils;
import com.android.internal.policy.TransitionAnimation;
import com.android.systemui.animation.DefaultTransitionHelper$$ExternalSyntheticOutline0;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayInsetsController;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.shared.TransactionPool;
import com.android.wm.shell.shared.TransitionUtil;
import com.android.wm.shell.transition.TransitionAnimationHelper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class ActivityPlanner implements ITransitionPlanner {
    private final ShellExecutor mAnimExecutor;
    private final DisplayController mDisplayController;
    private final ShellExecutor mMainExecutor;
    private final CounterRotatorHelper mRotator = new CounterRotatorHelper();
    private final TransitionAnimationHelper.RoundedContentTracker mRoundedContentBounds;
    private final TransactionPool mTransactionPool;
    private final TransitionAnimation mTransitionAnimation;

    public ActivityPlanner(Context context, TransactionPool transactionPool, DisplayController displayController, DisplayInsetsController displayInsetsController, ShellExecutor shellExecutor, ShellExecutor shellExecutor2) {
        this.mTransactionPool = transactionPool;
        this.mDisplayController = displayController;
        this.mMainExecutor = shellExecutor;
        this.mAnimExecutor = shellExecutor2;
        this.mTransitionAnimation = new TransitionAnimation(context, false, "ActivityPlanner");
        TransitionAnimationHelper.RoundedContentTracker roundedContentTracker = new TransitionAnimationHelper.RoundedContentTracker(displayController, displayInsetsController);
        this.mRoundedContentBounds = roundedContentTracker;
        roundedContentTracker.init();
    }

    private boolean canPlanAnimationFor(TransitionInfo.Change change, TransitionInfo transitionInfo) {
        return TransitionUtil.isOpenOrCloseMode(change.getMode()) && change.getActivityComponent() != null && change.getAnimationOptions() == null && TransitionInfo.isIndependent(change, transitionInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$plan$0(WindowAnimation windowAnimation) {
    }

    private Animation loadSimpleActivityAnimation(int i, TransitionInfo.Change change) {
        boolean zIsOpeningType = TransitionUtil.isOpeningType(change.getMode());
        int i2 = 0;
        boolean z = (change.getFlags() & 4) != 0;
        if (i == 1 || i == 3) {
            i2 = zIsOpeningType ? 4 : 5;
        } else if (i == 2 || i == 4) {
            i2 = zIsOpeningType ? 6 : 7;
        }
        if (i2 != 0) {
            return this.mTransitionAnimation.loadDefaultAnimationAttr(i2, z);
        }
        return null;
    }

    @Override // com.android.wm.shell.transition.ITransitionPlanner
    @NonNull
    public String getDebugName() {
        return "ActivityPlanner";
    }

    @Override // com.android.wm.shell.transition.ITransitionPlanner
    public void plan(@NonNull AnimationPlan animationPlan, @NonNull TransitionInfo transitionInfo, @NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo2, @NonNull SurfaceControl.Transaction transaction) {
        boolean z = true;
        int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo2, 1);
        TransitionWindowAnimation transitionWindowAnimation = null;
        while (iM >= 0) {
            TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo2.getChanges().get(iM);
            if (canPlanAnimationFor(change, transitionInfo2)) {
                Animation animationLoadSimpleActivityAnimation = loadSimpleActivityAnimation(TransitionAnimationHelper.getTransitionTypeFromInfo(transitionInfo2), change);
                if (animationLoadSimpleActivityAnimation == null) {
                    animationPlan.setAnimation(change.getContainer(), new NoAnimation(this.mMainExecutor));
                } else {
                    boolean zIsClosingType = TransitionUtil.isClosingType(change.getMode());
                    int iRootIndexFor = TransitionUtil.rootIndexFor(change, transitionInfo2);
                    Context displayContext = this.mDisplayController.getDisplayContext(transitionInfo2.getRoot(iRootIndexFor).getDisplayId());
                    if (displayContext != null && displayContext.getResources().getConfiguration().isScreenRound()) {
                        animationLoadSimpleActivityAnimation.setHasRoundedCorners(z);
                    }
                    float windowCornerRadius = (!animationLoadSimpleActivityAnimation.hasRoundedCorners() || displayContext == null) ? 0.0f : ScreenDecorationsUtils.getWindowCornerRadius(displayContext);
                    Rect rect = zIsClosingType ? new Rect(this.mRotator.getEndBoundsInStartRotation(change)) : new Rect(change.getEndAbsBounds());
                    rect.offsetTo(0, 0);
                    TransitionInfo.Root root = transitionInfo2.getRoot(iRootIndexFor);
                    Rect endAbsBounds = change.getEndAbsBounds();
                    Point point = new Point(endAbsBounds.left - root.getOffset().x, endAbsBounds.top - root.getOffset().y);
                    point.x = Math.max(point.x, change.getEndRelOffset().x);
                    point.y = Math.max(point.y, change.getEndRelOffset().y);
                    if (!animationLoadSimpleActivityAnimation.isInitialized()) {
                        Rect startAbsBounds = zIsClosingType ? change.getStartAbsBounds() : change.getEndAbsBounds();
                        animationLoadSimpleActivityAnimation.initialize(startAbsBounds.width(), startAbsBounds.height(), change.getEndAbsBounds().width(), change.getEndAbsBounds().height());
                    }
                    animationLoadSimpleActivityAnimation.restrictDuration(1500L);
                    WindowAnimation windowAnimationBuildWindowAnimation = DefaultSurfaceAnimator.buildWindowAnimation(animationLoadSimpleActivityAnimation, change, change.getLeash(), new ActivityPlanner$$ExternalSyntheticLambda0(), this.mTransactionPool, this.mMainExecutor, point, windowCornerRadius, rect, this.mRoundedContentBounds.forDisplay(change.getEndDisplayId()));
                    transaction.setPosition(change.getLeash(), point.x, point.y);
                    if (animationLoadSimpleActivityAnimation.getExtensionEdges() != 0 && change.hasFlags(1536)) {
                        transaction.setEdgeExtensionEffect(change.getLeash(), animationLoadSimpleActivityAnimation.getExtensionEdges());
                    }
                    if (transitionWindowAnimation == null) {
                        transitionWindowAnimation = new TransitionWindowAnimation(this.mMainExecutor, this.mAnimExecutor);
                    }
                    transitionWindowAnimation.addWindowAnimation(windowAnimationBuildWindowAnimation);
                    animationPlan.setAnimation(change.getContainer(), transitionWindowAnimation);
                }
            }
            iM--;
            z = true;
        }
    }
}
