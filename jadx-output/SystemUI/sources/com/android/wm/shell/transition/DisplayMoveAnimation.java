package com.android.wm.shell.transition;

import android.animation.ValueAnimator;
import android.annotation.NonNull;
import android.content.Context;
import android.graphics.Point;
import android.graphics.PointF;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import com.android.internal.policy.ScreenDecorationsUtils;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.shared.TransactionPool;
import com.android.wm.shell.shared.TransitionUtil;
import com.android.wm.shell.shared.animation.Interpolators;
import java.lang.invoke.VarHandle;
import java.util.Optional;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
class DisplayMoveAnimation {
    private static final float DELAY_FACTOR = 0.8333f;
    private static final int FADE_IN_DURATION = 150;
    private static final int FADE_OUT_DURATION = 100;
    private static final float TRANSLATION_DISTANCE_DP = 50.0f;
    private static final int TRANSLATION_DURATION = 400;
    private final DisplayController mDisplayController;
    private final TransactionPool mTransactionPool;

    public DisplayMoveAnimation(TransactionPool transactionPool, DisplayController displayController) {
        this.mTransactionPool = transactionPool;
        this.mDisplayController = displayController;
    }

    private void applyFadeIn(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, long j, int i) {
        transaction.setAlpha(surfaceControl, Math.clamp((j - i) / 150.0f, 0.0f, 1.0f));
    }

    private void applyFadeOut(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, long j) {
        transaction.setAlpha(surfaceControl, 1.0f - Math.clamp(j / 100.0f, 0.0f, 1.0f));
    }

    private void applyTranslation(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, Point point, PointF pointF, long j, int i) {
        float interpolation = 1.0f - Interpolators.EMPHASIZED_DECELERATE.getInterpolation(Math.clamp((j - i) / 400.0f, 0.0f, 1.0f));
        transaction.setPosition(surfaceControl, point.x - (pointF.x * interpolation), point.y - (pointF.y * interpolation));
    }

    private PointF calculateTranslationVector(TransitionInfo.Change change) {
        return this.mDisplayController.convertDpVectorToPxVector(change.getEndDisplayId(), this.mDisplayController.getRelativeTranslationDp(change.getStartDisplayId(), change.getEndDisplayId(), change.getStartAbsBounds(), change.getEndAbsBounds(), 50.0f));
    }

    private float getCornerRadius(TransitionInfo.Change change) {
        Context displayContext = this.mDisplayController.getDisplayContext(change.getEndDisplayId());
        if (displayContext == null) {
            return 0.0f;
        }
        return ScreenDecorationsUtils.getWindowCornerRadius(displayContext);
    }

    private boolean isCornerRadiusApplicable(TransitionInfo.Change change) {
        return (change.getTaskInfo() != null ? change.getTaskInfo().getWindowingMode() : 0) != 5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startAnimation$0(boolean z, SurfaceControl surfaceControl, TransitionInfo.Change change, int i, Point point, PointF pointF, ValueAnimator valueAnimator) {
        long currentPlayTime = valueAnimator.getCurrentPlayTime();
        SurfaceControl.Transaction transactionAcquire = this.mTransactionPool.acquire();
        if (z) {
            applyFadeOut(transactionAcquire, surfaceControl, currentPlayTime);
        }
        applyFadeIn(transactionAcquire, change.getLeash(), currentPlayTime, i);
        applyTranslation(transactionAcquire, change.getLeash(), point, pointF, currentPlayTime, i);
        transactionAcquire.apply();
        this.mTransactionPool.release(transactionAcquire);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startAnimation$2(boolean z, SurfaceControl surfaceControl, TransitionInfo.Change change, Point point, ShellExecutor shellExecutor, Consumer consumer, WindowAnimation windowAnimation) {
        SurfaceControl.Transaction transactionAcquire = this.mTransactionPool.acquire();
        if (z) {
            transactionAcquire.remove(surfaceControl);
        }
        transactionAcquire.setAlpha(change.getLeash(), 1.0f);
        transactionAcquire.setPosition(change.getLeash(), point.x, point.y);
        transactionAcquire.apply();
        this.mTransactionPool.release(transactionAcquire);
        DisplayMoveAnimation$$ExternalSyntheticLambda0 displayMoveAnimation$$ExternalSyntheticLambda0 = new DisplayMoveAnimation$$ExternalSyntheticLambda0();
        displayMoveAnimation$$ExternalSyntheticLambda0.f$0 = consumer;
        displayMoveAnimation$$ExternalSyntheticLambda0.f$1 = windowAnimation;
        VarHandle.storeStoreFence();
        shellExecutor.execute(displayMoveAnimation$$ExternalSyntheticLambda0);
    }

    public Optional<WindowAnimation> startAnimation(@NonNull SurfaceControl.Transaction transaction, @NonNull TransitionInfo.Change change, @NonNull TransitionInfo transitionInfo, @NonNull Consumer<WindowAnimation> consumer, @NonNull ShellExecutor shellExecutor) {
        int iFindRootIndex;
        SurfaceControl snapshot = change.getSnapshot();
        TransitionInfo.Root root = (snapshot == null || (iFindRootIndex = transitionInfo.findRootIndex(change.getStartDisplayId())) == -1) ? null : transitionInfo.getRoot(iFindRootIndex);
        int i = 0;
        boolean z = root != null;
        TransitionInfo.Root rootFor = TransitionUtil.getRootFor(change, transitionInfo);
        Point point = new Point(change.getEndAbsBounds().left - rootFor.getOffset().x, change.getEndAbsBounds().top - rootFor.getOffset().y);
        transaction.reparent(change.getLeash(), rootFor.getLeash());
        if (z) {
            Point point2 = new Point(change.getStartAbsBounds().left - root.getOffset().x, change.getStartAbsBounds().top - root.getOffset().y);
            transaction.reparent(snapshot, root.getLeash());
            transaction.setPosition(snapshot, point2.x, point2.y);
            transaction.show(snapshot);
            i = 83;
        }
        PointF pointFCalculateTranslationVector = calculateTranslationVector(change);
        transaction.setPosition(change.getLeash(), point.x - pointFCalculateTranslationVector.x, point.y - pointFCalculateTranslationVector.y);
        transaction.setAlpha(change.getLeash(), 0.0f);
        float cornerRadius = isCornerRadiusApplicable(change) ? getCornerRadius(change) : 0.0f;
        if (cornerRadius > 0.0f) {
            transaction.setCornerRadius(change.getLeash(), cornerRadius);
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(i + 400);
        DisplayMoveAnimation$$ExternalSyntheticLambda1 displayMoveAnimation$$ExternalSyntheticLambda1 = new DisplayMoveAnimation$$ExternalSyntheticLambda1();
        displayMoveAnimation$$ExternalSyntheticLambda1.f$0 = this;
        displayMoveAnimation$$ExternalSyntheticLambda1.f$1 = z;
        displayMoveAnimation$$ExternalSyntheticLambda1.f$2 = snapshot;
        displayMoveAnimation$$ExternalSyntheticLambda1.f$3 = change;
        displayMoveAnimation$$ExternalSyntheticLambda1.f$4 = i;
        displayMoveAnimation$$ExternalSyntheticLambda1.f$5 = point;
        displayMoveAnimation$$ExternalSyntheticLambda1.f$6 = pointFCalculateTranslationVector;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(displayMoveAnimation$$ExternalSyntheticLambda1);
        DisplayMoveAnimation$$ExternalSyntheticLambda2 displayMoveAnimation$$ExternalSyntheticLambda2 = new DisplayMoveAnimation$$ExternalSyntheticLambda2();
        displayMoveAnimation$$ExternalSyntheticLambda2.f$0 = this;
        displayMoveAnimation$$ExternalSyntheticLambda2.f$1 = z;
        displayMoveAnimation$$ExternalSyntheticLambda2.f$2 = snapshot;
        displayMoveAnimation$$ExternalSyntheticLambda2.f$3 = change;
        displayMoveAnimation$$ExternalSyntheticLambda2.f$4 = point;
        displayMoveAnimation$$ExternalSyntheticLambda2.f$5 = shellExecutor;
        displayMoveAnimation$$ExternalSyntheticLambda2.f$6 = consumer;
        VarHandle.storeStoreFence();
        WindowAnimation windowAnimation = new WindowAnimation(change, cornerRadius, null, valueAnimatorOfFloat);
        windowAnimation.addFinishCallback(displayMoveAnimation$$ExternalSyntheticLambda2, shellExecutor);
        return Optional.of(windowAnimation);
    }
}
