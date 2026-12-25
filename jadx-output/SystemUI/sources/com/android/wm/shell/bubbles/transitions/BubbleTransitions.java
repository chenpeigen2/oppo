package com.android.wm.shell.bubbles.transitions;

import android.app.ActivityManager;
import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.app.TaskInfo;
import android.content.Context;
import android.content.pm.LauncherApps;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;
import android.util.Slog;
import android.view.SurfaceControl;
import android.view.View;
import android.view.ViewRootImpl;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowAnimationState;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import androidx.core.animation.Animator;
import androidx.core.animation.AnimatorListenerAdapter;
import androidx.core.animation.ValueAnimator;
import androidx.profileinstaller.ProfileTranscoder$$ExternalSyntheticBUOutline0;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.launcher3.icons.BubbleIconFactory;
import com.android.systemui.animation.DefaultTransitionHelper$$ExternalSyntheticOutline0;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.bubbles.Bubble;
import com.android.wm.shell.bubbles.BubbleController;
import com.android.wm.shell.bubbles.BubbleData;
import com.android.wm.shell.bubbles.BubbleExpandedView;
import com.android.wm.shell.bubbles.BubbleExpandedViewManager;
import com.android.wm.shell.bubbles.BubbleExpandedViewTransitionAnimator;
import com.android.wm.shell.bubbles.BubbleHelper;
import com.android.wm.shell.bubbles.BubblePositioner;
import com.android.wm.shell.bubbles.BubbleStackView;
import com.android.wm.shell.bubbles.BubbleTaskViewFactory;
import com.android.wm.shell.bubbles.BubbleViewInfoTask;
import com.android.wm.shell.bubbles.BubbleViewProvider;
import com.android.wm.shell.bubbles.bar.BubbleBarExpandedView;
import com.android.wm.shell.bubbles.bar.BubbleBarLayerView;
import com.android.wm.shell.bubbles.util.BubbleUtils;
import com.android.wm.shell.common.HomeIntentProvider;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.TransitionUtil;
import com.android.wm.shell.shared.bubbles.BubbleBarLocation;
import com.android.wm.shell.shared.bubbles.BubbleFlagHelper;
import com.android.wm.shell.shared.bubbles.logging.BubbleLog;
import com.android.wm.shell.taskview.TaskView;
import com.android.wm.shell.taskview.TaskViewRepository;
import com.android.wm.shell.taskview.TaskViewTaskController;
import com.android.wm.shell.taskview.TaskViewTransitions;
import com.android.wm.shell.transition.AnimationPlan;
import com.android.wm.shell.transition.DetachResult;
import com.android.wm.shell.transition.ITransitionAnimation;
import com.android.wm.shell.transition.ITransitionPlanner;
import com.android.wm.shell.transition.Transitions;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.function.Consumer;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class BubbleTransitions {
    private static final float ELEVATION_TO_RADIUS = 2.0f;
    private static final String TAG = "BubbleTransitions";
    private BubbleController mBubbleController;
    final BubbleData mBubbleData;
    final BubbleHelper mBubbleHelper;
    final BubbleTransitionsPlanner mBubbleTransitionsPlanner;
    final BubbleViewInfoTask.Factory mBubbleViewInfoTaskFactory;
    final Context mContext;
    final Executor mMainExecutor;
    final TaskViewRepository mRepository;
    final ShellTaskOrganizer mTaskOrganizer;
    public final TaskViewTransitions mTaskViewTransitions;
    final Transitions mTransitions;

    @VisibleForTesting
    final Map<IBinder, Transitions.TransitionHandler> mPendingEnterTransitions = new HashMap();

    @VisibleForTesting
    final Map<IBinder, Transitions.TransitionHandler> mEnterTransitions = new HashMap();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    class BarToFloatingConversion implements Transitions.TransitionHandler, BubbleTransition {
        private final Bubble mBubble;
        private IBinder mDummyTransition;
        private final BubblePositioner mPositioner;
        private SurfaceControl mTaskLeash;
        IBinder mTransition;
        private final Rect mBounds = new Rect();
        private boolean mIsStarted = false;
        private boolean mCanExpand = false;
        private boolean mSurfaceCreated = false;

        @VisibleForTesting
        public BarToFloatingConversion(Bubble bubble, BubblePositioner bubblePositioner) {
            this.mBubble = bubble;
            bubble.setCurrentTransition(this);
            this.mPositioner = bubblePositioner;
            BubbleLog.d("BarToFloatingConversion key=%s", bubble.getKey());
            this.mDummyTransition = new Binder();
            TaskViewTransitions taskViewTransitions = BubbleTransitions.this.mTaskViewTransitions;
            TaskViewTaskController controller = bubble.getTaskView().getController();
            BubbleTransitions$ConvertToBubble$$ExternalSyntheticLambda1 bubbleTransitions$ConvertToBubble$$ExternalSyntheticLambda1 = new BubbleTransitions$ConvertToBubble$$ExternalSyntheticLambda1(1);
            bubbleTransitions$ConvertToBubble$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            taskViewTransitions.enqueueExternal(controller, bubbleTransitions$ConvertToBubble$$ExternalSyntheticLambda1);
        }

        private boolean canStart() {
            return this.mCanExpand && this.mSurfaceCreated && !this.mIsStarted && hasTaskInfo();
        }

        private void cleanup() {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 6241715938526507630L, 0L, null);
            }
            this.mBubble.setCurrentTransition(null);
            IBinder iBinder = this.mDummyTransition;
            if (iBinder != null) {
                BubbleTransitions.this.mTaskViewTransitions.onExternalDone(iBinder);
                this.mDummyTransition = null;
            }
        }

        private boolean hasTaskInfo() {
            return this.mBubble.getTaskView().getTaskInfo() != null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ IBinder lambda$new$0() {
            return this.mDummyTransition;
        }

        private void startTransition() {
            this.mIsStarted = true;
            TaskView taskView = this.mBubble.getTaskView();
            this.mPositioner.getTaskViewRestBounds(this.mBounds);
            WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
            BubbleTransitions.this.mTaskViewTransitions.updateTaskViewTaskBounds(windowContainerTransaction, taskView.getTaskInfo(), this.mBounds);
            this.mTransition = BubbleTransitions.this.mTransitions.startTransition(6, windowContainerTransaction, this);
        }

        private void updateBubbleTask(SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
            TaskView taskView = this.mBubble.getTaskView();
            TaskViewTaskController controller = taskView.getController();
            SurfaceControl surfaceControl = this.mBubble.getTaskView().getSurfaceControl();
            TaskViewRepository.TaskViewState taskViewStateByTaskView = BubbleTransitions.this.mRepository.byTaskView(controller);
            if (taskViewStateByTaskView == null) {
                return;
            }
            BubbleExpandedView expandedView = this.mBubble.getExpandedView();
            if (expandedView == null) {
                BubbleLog.e("BarToFloatingConversion.updateBubbleTask %sexpandedView is null", this.mBubble.getKey());
                return;
            }
            taskViewStateByTaskView.mVisible = true;
            taskViewStateByTaskView.mBounds.set(this.mBounds);
            transaction.reparent(this.mTaskLeash, surfaceControl);
            transaction.setPosition(this.mTaskLeash, 0.0f, 0.0f);
            transaction.setCornerRadius(this.mTaskLeash, expandedView.getCornerRadius());
            transaction.setWindowCrop(this.mTaskLeash, this.mBounds.width(), this.mBounds.height());
            transaction.setAlpha(this.mTaskLeash, 1.0f);
            transaction.show(this.mTaskLeash);
            transaction.apply();
            expandedView.setContentVisibility(true);
            transaction2.reparent(this.mTaskLeash, surfaceControl);
            transaction2.setPosition(this.mTaskLeash, 0.0f, 0.0f);
            transaction2.setWindowCrop(this.mTaskLeash, this.mBounds.width(), this.mBounds.height());
            BubbleTransitions.this.mTaskViewTransitions.removePendingTransitions(taskView.getController());
            BubbleTransitions.this.mTaskViewTransitions.onExternalDone(this.mDummyTransition);
            this.mDummyTransition = null;
        }

        @Override // com.android.wm.shell.bubbles.transitions.BubbleTransitions.BubbleTransition
        public void continueExpand() {
            this.mCanExpand = true;
            if (canStart()) {
                startTransition();
            }
        }

        @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
        public WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
            return null;
        }

        @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
        public void mergeAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, IBinder iBinder2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        }

        @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
        public void onTransitionConsumed(IBinder iBinder, boolean z, SurfaceControl.Transaction transaction) {
            cleanup();
        }

        @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
        public boolean startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
            if (this.mTransition != iBinder) {
                cleanup();
                return false;
            }
            BubbleLog.d("BarToFloatingConversion.startAnimation for bubble %s", this.mBubble.getKey());
            this.mTaskLeash = this.mBubble.getTaskView().getController().getTaskLeash();
            updateBubbleTask(transaction, transaction2);
            cleanup();
            transitionFinishCallback.onTransitionFinished(null);
            return true;
        }

        @Override // com.android.wm.shell.bubbles.transitions.BubbleTransitions.BubbleTransition
        public void surfaceCreated() {
            this.mSurfaceCreated = true;
            if (canStart()) {
                startTransition();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public interface BubbleTransition {
        default boolean canAnimateTransition(TransitionInfo transitionInfo) {
            return true;
        }

        default void continueCollapse() {
        }

        default void continueConvert() {
        }

        default void continueExpand() {
        }

        default boolean isConvertingBubbleToBar() {
            return this instanceof FloatingToBarConversion;
        }

        default boolean isConvertingBubbleToFloating() {
            return this instanceof BarToFloatingConversion;
        }

        default boolean isJumpcutBubbleSwitching() {
            return this instanceof JumpcutBubbleSwitchTransition;
        }

        default void mergeWithUnfold(SurfaceControl surfaceControl, SurfaceControl.Transaction transaction) {
        }

        default void onTaskViewBoundsChanged(Bubble bubble) {
        }

        default void skip() {
        }

        default void surfaceCreated() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @VisibleForTesting
    /* loaded from: classes7.dex */
    class ConvertFromBubble implements Transitions.TransitionHandler, BubbleTransition {
        final Bubble mBubble;
        private Transitions.TransitionFinishCallback mFinishCb;
        private WindowContainerTransaction mFinishWct;
        SurfaceControl mRootLeash;
        TaskInfo mTaskInfo;
        SurfaceControl mTaskLeash;
        IBinder mTransition;

        public ConvertFromBubble(Bubble bubble, TaskInfo taskInfo) {
            this.mBubble = bubble;
            this.mTaskInfo = taskInfo;
            BubbleLog.d("ConvertFromBubble() key=%s", bubble.getKey());
            bubble.setCurrentTransition(this);
            WindowContainerTransaction exitBubbleTransaction = BubbleUtils.getExitBubbleTransaction(BubbleTransitions.this.mBubbleHelper, this.mTaskInfo.getToken(), bubble.getTaskView().getCaptionInsetsOwner());
            TaskViewTransitions taskViewTransitions = BubbleTransitions.this.mTaskViewTransitions;
            TaskViewTaskController controller = bubble.getTaskView().getController();
            BubbleTransitions$ConvertToBubble$$ExternalSyntheticLambda2 bubbleTransitions$ConvertToBubble$$ExternalSyntheticLambda2 = new BubbleTransitions$ConvertToBubble$$ExternalSyntheticLambda2(1);
            bubbleTransitions$ConvertToBubble$$ExternalSyntheticLambda2.f$0 = this;
            bubbleTransitions$ConvertToBubble$$ExternalSyntheticLambda2.f$1 = exitBubbleTransaction;
            VarHandle.storeStoreFence();
            taskViewTransitions.enqueueExternal(controller, bubbleTransitions$ConvertToBubble$$ExternalSyntheticLambda2);
        }

        private void cleanup() {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 692493145437452653L, 0L, null);
            }
            this.mBubble.setCurrentTransition(null);
            Transitions.TransitionFinishCallback transitionFinishCallback = this.mFinishCb;
            if (transitionFinishCallback != null) {
                transitionFinishCallback.onTransitionFinished(this.mFinishWct);
                this.mFinishCb = null;
            }
            IBinder iBinder = this.mTransition;
            if (iBinder != null) {
                BubbleTransitions.this.mTaskViewTransitions.onExternalDone(iBinder);
                this.mTransition = null;
            }
        }

        private float getCornerRadius(Bubble bubble) {
            return bubble.getBubbleBarExpandedView() != null ? bubble.getBubbleBarExpandedView().getCornerRadius() : bubble.getExpandedView().getCornerRadius();
        }

        private View getExpandedView(Bubble bubble) {
            return bubble.getBubbleBarExpandedView() != null ? bubble.getBubbleBarExpandedView() : bubble.getExpandedView();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ IBinder lambda$new$0(WindowContainerTransaction windowContainerTransaction) {
            IBinder iBinderStartTransition = BubbleTransitions.this.mTransitions.startTransition(6, windowContainerTransaction, this);
            this.mTransition = iBinderStartTransition;
            return iBinderStartTransition;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$startAnimation$1(TaskViewTaskController taskViewTaskController) {
            taskViewTaskController.notifyTaskRemovalStarted(taskViewTaskController.getTaskInfo());
            BubbleTransitions.this.mBubbleData.setExpanded(false);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$startAnimation$2(WindowContainerTransaction windowContainerTransaction) {
            this.mFinishWct = windowContainerTransaction;
            cleanup();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$startAnimation$3(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
            BubbleTransitions.this.mTransitions.dispatchTransition(iBinder, transitionInfo, transaction, transaction2, transitionFinishCallback, null);
        }

        @Override // com.android.wm.shell.bubbles.transitions.BubbleTransitions.BubbleTransition
        public void continueCollapse() {
            this.mBubble.cleanupTaskView();
            SurfaceControl surfaceControl = this.mTaskLeash;
            if (surfaceControl != null && surfaceControl.isValid() && this.mRootLeash.isValid()) {
                SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
                transaction.reparent(this.mTaskLeash, this.mRootLeash);
                transaction.apply();
            }
        }

        @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
        public WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
            return null;
        }

        @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
        public void mergeAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, IBinder iBinder2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        }

        @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
        public void onTransitionConsumed(IBinder iBinder, boolean z, SurfaceControl.Transaction transaction) {
            if (z) {
                skip();
            }
        }

        @Override // com.android.wm.shell.bubbles.transitions.BubbleTransitions.BubbleTransition
        public void skip() {
            BubbleLog.d("ConvertFromBubble.skip()");
            TaskViewTaskController controller = this.mBubble.getTaskView().getController();
            controller.notifyTaskRemovalStarted(controller.getTaskInfo());
            this.mTaskLeash = null;
            cleanup();
        }

        @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
        public boolean startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
            boolean z;
            TransitionInfo.Change change;
            ViewRootImpl viewRootImpl;
            int i = 0;
            if (this.mTransition != iBinder) {
                cleanup();
                return false;
            }
            BubbleLog.d("ConvertFromBubble.startAnimation()");
            TaskViewTaskController controller = this.mBubble.getTaskView().getController();
            if (controller == null) {
                cleanup();
                return false;
            }
            int i2 = 0;
            while (true) {
                if (i2 >= transitionInfo.getChanges().size()) {
                    z = false;
                    change = null;
                    break;
                }
                change = (TransitionInfo.Change) transitionInfo.getChanges().get(i2);
                if (change.getTaskInfo() != null && ((change.getMode() == 6 || change.getMode() == 3) && this.mTaskInfo.token.equals(change.getTaskInfo().token))) {
                    BubbleTransitions.this.mRepository.remove(controller);
                    z = true;
                    break;
                }
                i2++;
            }
            if (!z) {
                Slog.w(BubbleTransitions.TAG, "Expected a TaskView conversion in this transition but didn't get one, cleaning up the task view");
                controller.setTaskNotFound();
                skip();
                return false;
            }
            this.mTaskLeash = change.getLeash();
            this.mRootLeash = transitionInfo.getRoot(0).getLeash();
            this.mFinishCb = transitionFinishCallback;
            View expandedView = getExpandedView(this.mBubble);
            SurfaceControl surfaceControl = (expandedView == null || (viewRootImpl = expandedView.getViewRootImpl()) == null) ? null : viewRootImpl.getSurfaceControl();
            BubbleTransitions$ConvertFromBubble$$ExternalSyntheticLambda0 bubbleTransitions$ConvertFromBubble$$ExternalSyntheticLambda0 = new BubbleTransitions$ConvertFromBubble$$ExternalSyntheticLambda0(i);
            bubbleTransitions$ConvertFromBubble$$ExternalSyntheticLambda0.f$0 = this;
            bubbleTransitions$ConvertFromBubble$$ExternalSyntheticLambda0.f$1 = controller;
            VarHandle.storeStoreFence();
            TransitionInfo.Change change2 = change;
            BubbleTransitions$ConvertFromBubble$$ExternalSyntheticLambda1 bubbleTransitions$ConvertFromBubble$$ExternalSyntheticLambda1 = new BubbleTransitions$ConvertFromBubble$$ExternalSyntheticLambda1();
            bubbleTransitions$ConvertFromBubble$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            if (surfaceControl != null) {
                BubbleTransitions.this.pluck(this.mTaskLeash, expandedView, surfaceControl, change2.getStartAbsBounds().left - transitionInfo.getRoot(0).getOffset().x, change2.getStartAbsBounds().top - transitionInfo.getRoot(0).getOffset().y, getCornerRadius(this.mBubble), transaction, bubbleTransitions$ConvertFromBubble$$ExternalSyntheticLambda0);
                BubbleTransitions$ConvertFromBubble$$ExternalSyntheticLambda2 bubbleTransitions$ConvertFromBubble$$ExternalSyntheticLambda2 = new BubbleTransitions$ConvertFromBubble$$ExternalSyntheticLambda2();
                bubbleTransitions$ConvertFromBubble$$ExternalSyntheticLambda2.f$0 = this;
                bubbleTransitions$ConvertFromBubble$$ExternalSyntheticLambda2.f$1 = iBinder;
                bubbleTransitions$ConvertFromBubble$$ExternalSyntheticLambda2.f$2 = transitionInfo;
                bubbleTransitions$ConvertFromBubble$$ExternalSyntheticLambda2.f$3 = transaction;
                bubbleTransitions$ConvertFromBubble$$ExternalSyntheticLambda2.f$4 = transaction2;
                bubbleTransitions$ConvertFromBubble$$ExternalSyntheticLambda2.f$5 = bubbleTransitions$ConvertFromBubble$$ExternalSyntheticLambda1;
                VarHandle.storeStoreFence();
                expandedView.post(bubbleTransitions$ConvertFromBubble$$ExternalSyntheticLambda2);
            } else {
                bubbleTransitions$ConvertFromBubble$$ExternalSyntheticLambda0.run();
                BubbleTransitions.this.mTransitions.dispatchTransition(iBinder, transitionInfo, transaction, transaction2, bubbleTransitions$ConvertFromBubble$$ExternalSyntheticLambda1, null);
            }
            BubbleTransitions.this.mTaskViewTransitions.onExternalDone(this.mTransition);
            this.mTransition = null;
            return true;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @VisibleForTesting
    /* loaded from: classes7.dex */
    class ConvertToBubble implements Transitions.TransitionHandler, BubbleTransition {
        Bubble mBubble;
        DragData mDragData;
        final BubbleExpandedViewTransitionAnimator mExpandedViewAnimator;
        private Transitions.TransitionFinishCallback mFinishCb;
        private SurfaceControl.Transaction mFinishT;
        private WindowContainerTransaction mFinishWct;
        final HomeIntentProvider mHomeIntentProvider;
        final BubblePositioner mPositioner;
        TaskInfo mTaskInfo;
        private SurfaceControl mTaskLeash;
        IBinder mTransition;
        private final TransitionProgress mTransitionProgress;
        final Rect mStartBounds = new Rect();
        SurfaceControl mSnapshot = null;
        BubbleViewProvider mPriorBubble = null;

        public ConvertToBubble(Bubble bubble, TaskInfo taskInfo, Context context, BubbleExpandedViewManager bubbleExpandedViewManager, BubbleTaskViewFactory bubbleTaskViewFactory, BubblePositioner bubblePositioner, BubbleStackView bubbleStackView, BubbleBarLayerView bubbleBarLayerView, BubbleIconFactory bubbleIconFactory, HomeIntentProvider homeIntentProvider, DragData dragData, boolean z) {
            if (bubbleBarLayerView != null) {
                this.mExpandedViewAnimator = bubbleBarLayerView;
            } else {
                this.mExpandedViewAnimator = bubbleStackView;
            }
            BubbleLog.d("ConvertToBubble() expanded=%b", Boolean.valueOf(this.mExpandedViewAnimator.isExpanded()));
            this.mBubble = bubble;
            int i = 0;
            this.mTransitionProgress = new TransitionProgress(i);
            this.mTaskInfo = taskInfo;
            this.mPositioner = bubblePositioner;
            this.mHomeIntentProvider = homeIntentProvider;
            this.mDragData = dragData;
            this.mBubble.setInflateSynchronously(z);
            this.mBubble.setCurrentTransition(this);
            Bubble bubble2 = this.mBubble;
            BubbleTransitions$ConvertToBubble$$ExternalSyntheticLambda1 bubbleTransitions$ConvertToBubble$$ExternalSyntheticLambda1 = new BubbleTransitions$ConvertToBubble$$ExternalSyntheticLambda1(i);
            bubbleTransitions$ConvertToBubble$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            bubble2.inflate(bubbleTransitions$ConvertToBubble$$ExternalSyntheticLambda1, context, bubbleExpandedViewManager, bubbleTaskViewFactory, bubbleStackView, bubbleBarLayerView, bubbleIconFactory, false, BubbleTransitions.this.mBubbleViewInfoTaskFactory);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void cleanup() {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 243640072552067428L, 0L, null);
            }
            this.mBubble.setCurrentTransition(null);
            Transitions.TransitionFinishCallback transitionFinishCallback = this.mFinishCb;
            if (transitionFinishCallback != null) {
                transitionFinishCallback.onTransitionFinished(this.mFinishWct);
                this.mFinishCb = null;
            }
            IBinder iBinder = this.mTransition;
            if (iBinder != null) {
                BubbleTransitions.this.mTaskViewTransitions.onExternalDone(iBinder);
                this.mTransition = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ IBinder lambda$onInflated$0(WindowContainerTransaction windowContainerTransaction) {
            IBinder iBinderStartTransition = BubbleTransitions.this.mTransitions.startTransition(1024, windowContainerTransaction, this);
            this.mTransition = iBinderStartTransition;
            return iBinderStartTransition;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$surfaceCreated$1() {
            BubbleLog.d("ConvertToBubble.surfaceCreated() mTaskLeash=%s readyToAnimate=%b", this.mTaskLeash, Boolean.valueOf(this.mTransitionProgress.isReadyToAnimate()));
            TaskViewRepository.TaskViewState taskViewStateByTaskView = BubbleTransitions.this.mRepository.byTaskView(this.mBubble.getTaskView().getController());
            if (taskViewStateByTaskView == null) {
                return;
            }
            taskViewStateByTaskView.mVisible = true;
            if (this.mTransitionProgress.isReadyToAnimate()) {
                playAnimation(true);
            }
        }

        private void playAnimation(boolean z) {
            int i = 1;
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -7171551586271871684L, 0L, null);
            }
            TaskViewTaskController controller = this.mBubble.getTaskView().getController();
            SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
            transaction.setPosition(this.mTaskLeash, 0.0f, 0.0f);
            BubbleTransitions.this.mTaskViewTransitions.prepareOpenAnimation(controller, true, transaction, this.mFinishT, (ActivityManager.RunningTaskInfo) this.mTaskInfo, this.mTaskLeash, this.mFinishWct);
            BubbleTransitions.this.mTaskOrganizer.addListenerForTaskId(controller, this.mTaskInfo.taskId);
            if (this.mFinishWct.isEmpty()) {
                this.mFinishWct = null;
            }
            if (!z) {
                transaction.apply();
                cleanup();
                return;
            }
            DragData dragData = this.mDragData;
            float taskScale = dragData != null ? dragData.getTaskScale() : 1.0f;
            BubbleExpandedViewTransitionAnimator bubbleExpandedViewTransitionAnimator = this.mExpandedViewAnimator;
            Rect rect = this.mStartBounds;
            SurfaceControl surfaceControl = this.mSnapshot;
            SurfaceControl surfaceControl2 = this.mTaskLeash;
            BubbleTransitions$ConvertToBubble$$ExternalSyntheticLambda0 bubbleTransitions$ConvertToBubble$$ExternalSyntheticLambda0 = new BubbleTransitions$ConvertToBubble$$ExternalSyntheticLambda0(i);
            bubbleTransitions$ConvertToBubble$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            bubbleExpandedViewTransitionAnimator.animateConvert(transaction, rect, taskScale, surfaceControl, surfaceControl2, bubbleTransitions$ConvertToBubble$$ExternalSyntheticLambda0);
        }

        private void startExpandAnim() {
            boolean zCanExpandView = this.mExpandedViewAnimator.canExpandView(this.mBubble);
            if (zCanExpandView) {
                this.mPriorBubble = this.mExpandedViewAnimator.prepareConvertedView(this.mBubble);
            }
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -5239583102030236167L, 3L, Boolean.valueOf(this.mTransitionProgress.isReadyToAnimate()));
            }
            BubbleViewProvider bubbleViewProvider = this.mPriorBubble;
            if (bubbleViewProvider != null) {
                this.mExpandedViewAnimator.removeViewFromTransition(bubbleViewProvider.getBubbleBarExpandedView());
                this.mPriorBubble = null;
            }
            if (this.mTransitionProgress.isReadyToAnimate()) {
                playAnimation(zCanExpandView);
            }
        }

        @Override // com.android.wm.shell.bubbles.transitions.BubbleTransitions.BubbleTransition
        public void continueExpand() {
            this.mTransitionProgress.setReadyToExpand();
        }

        @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
        public WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
            return null;
        }

        @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
        public void mergeAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, IBinder iBinder2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        }

        @VisibleForTesting
        public void onInflated(Bubble bubble) {
            BubbleLog.d("ConvertToBubble.onInflated()");
            if (bubble != this.mBubble) {
                Path$$ExternalSyntheticBUOutline0.m("inflate callback doesn't match bubble");
                return;
            }
            Rect rect = new Rect();
            this.mPositioner.getTaskViewRestBounds(rect);
            int i = 0;
            WindowContainerTransaction enterBubbleTransaction = BubbleUtils.getEnterBubbleTransaction(BubbleTransitions.this.mBubbleHelper, this.mTaskInfo.token, rect, true, this.mTaskInfo.getWindowingMode() == 6 && this.mTaskInfo.getParentTaskId() != -1);
            HomeIntentProvider homeIntentProvider = this.mHomeIntentProvider;
            TaskInfo taskInfo = this.mTaskInfo;
            homeIntentProvider.addLaunchHomePendingIntent(enterBubbleTransaction, taskInfo.displayId, Integer.valueOf(taskInfo.userId));
            WindowContainerToken appBubbleRootTaskToken = BubbleTransitions.this.mBubbleHelper.getAppBubbleRootTaskToken();
            if (appBubbleRootTaskToken == null) {
                appBubbleRootTaskToken = this.mTaskInfo.token;
            }
            enterBubbleTransaction.setBounds(appBubbleRootTaskToken, rect);
            TaskView taskView = bubble.getTaskView();
            taskView.setSurfaceLifecycle(2);
            TaskViewRepository.TaskViewState taskViewStateByTaskView = BubbleTransitions.this.mRepository.byTaskView(taskView.getController());
            if (taskViewStateByTaskView != null) {
                taskViewStateByTaskView.mVisible = true;
            }
            this.mTransitionProgress.setInflated();
            TaskViewTransitions taskViewTransitions = BubbleTransitions.this.mTaskViewTransitions;
            TaskViewTaskController controller = taskView.getController();
            BubbleTransitions$ConvertToBubble$$ExternalSyntheticLambda2 bubbleTransitions$ConvertToBubble$$ExternalSyntheticLambda2 = new BubbleTransitions$ConvertToBubble$$ExternalSyntheticLambda2(i);
            bubbleTransitions$ConvertToBubble$$ExternalSyntheticLambda2.f$0 = this;
            bubbleTransitions$ConvertToBubble$$ExternalSyntheticLambda2.f$1 = enterBubbleTransaction;
            VarHandle.storeStoreFence();
            taskViewTransitions.enqueueExternal(controller, bubbleTransitions$ConvertToBubble$$ExternalSyntheticLambda2);
        }

        @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
        public void onTransitionConsumed(IBinder iBinder, boolean z, SurfaceControl.Transaction transaction) {
            if (z) {
                cleanup();
            }
        }

        @Override // com.android.wm.shell.bubbles.transitions.BubbleTransitions.BubbleTransition
        public void skip() {
            BubbleLog.d("BubbleTransitions.ConvertToBubble.skip()");
            cleanup();
        }

        @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
        public boolean startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
            if (this.mTransition != iBinder) {
                cleanup();
                return false;
            }
            BubbleLog.d("ConvertToBubble.startAnimation()");
            for (int i = 0; i < transitionInfo.getChanges().size(); i++) {
                TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(i);
                if (change.getTaskInfo() != null && ((change.getMode() == 6 || change.getMode() == 3) && this.mTaskInfo.token.equals(change.getTaskInfo().token))) {
                    this.mStartBounds.set(change.getStartAbsBounds());
                    this.mFinishWct = new WindowContainerTransaction();
                    this.mTaskInfo = change.getTaskInfo();
                    this.mFinishT = transaction2;
                    this.mTaskLeash = change.getLeash();
                    this.mSnapshot = change.getSnapshot();
                    this.mFinishCb = transitionFinishCallback;
                    DragData dragData = this.mDragData;
                    if (dragData != null) {
                        this.mStartBounds.offsetTo((int) dragData.getDragPosition().x, (int) this.mDragData.getDragPosition().y);
                        transaction.setScale(this.mSnapshot, this.mDragData.getTaskScale(), this.mDragData.getTaskScale());
                        transaction.setCornerRadius(this.mSnapshot, this.mDragData.getCornerRadius());
                    }
                    BubbleTransitions.this.mBubbleData.notificationEntryUpdated(this.mBubble, true, false);
                    float f = this.mStartBounds.left - transitionInfo.getRoot(0).getOffset().x;
                    float f2 = this.mStartBounds.top - transitionInfo.getRoot(0).getOffset().y;
                    transaction.setPosition(this.mTaskLeash, f, f2);
                    transaction.show(this.mSnapshot);
                    transaction.reparent(this.mSnapshot, transitionInfo.getRoot(0).getLeash());
                    transaction.setPosition(this.mSnapshot, f, f2);
                    transaction.setLayer(this.mSnapshot, Integer.MAX_VALUE);
                    transaction.apply();
                    BubbleTransitions.this.mTaskViewTransitions.onExternalDone(this.mTransition);
                    this.mTransition = null;
                    this.mTransitionProgress.setTransitionReady();
                    startExpandAnim();
                    return true;
                }
            }
            Slog.w(BubbleTransitions.TAG, "Expected a TaskView conversion in this transition but didn't get one, cleaning up the task view");
            this.mBubble.getTaskView().getController().setTaskNotFound();
            cleanup();
            return false;
        }

        @Override // com.android.wm.shell.bubbles.transitions.BubbleTransitions.BubbleTransition
        public void surfaceCreated() {
            this.mTransitionProgress.setSurfaceReady();
            Executor executor = BubbleTransitions.this.mMainExecutor;
            BubbleTransitions$ConvertToBubble$$ExternalSyntheticLambda0 bubbleTransitions$ConvertToBubble$$ExternalSyntheticLambda0 = new BubbleTransitions$ConvertToBubble$$ExternalSyntheticLambda0(0);
            bubbleTransitions$ConvertToBubble$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            executor.execute(bubbleTransitions$ConvertToBubble$$ExternalSyntheticLambda0);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public class DragData {
        private final float mCornerRadius;
        private final PointF mDragPosition;
        private final boolean mReleasedOnLeft;
        private final float mTaskScale;

        public DragData(boolean z, float f, float f2, PointF pointF) {
            this.mReleasedOnLeft = z;
            this.mTaskScale = f;
            this.mCornerRadius = f2;
            this.mDragPosition = pointF == null ? new PointF(0.0f, 0.0f) : pointF;
        }

        public float getCornerRadius() {
            return this.mCornerRadius;
        }

        public PointF getDragPosition() {
            return this.mDragPosition;
        }

        public float getTaskScale() {
            return this.mTaskScale;
        }

        public boolean isReleasedOnLeft() {
            return this.mReleasedOnLeft;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @VisibleForTesting
    /* loaded from: classes7.dex */
    class JumpcutBubbleSwitchTransition implements Transitions.TransitionHandler, BubbleTransition, View.OnLayoutChangeListener {
        private final Bubble mClosingBubble;
        private final BubbleExpandedViewTransitionAnimator mExpandedViewAnimator;
        private Transitions.TransitionFinishCallback mFinishCb;
        private SurfaceControl.Transaction mFinishT;
        private WindowContainerTransaction mFinishWct;

        @VisibleForTesting
        boolean mHasPlayed;
        private final Bubble mOpeningBubble;
        private TaskInfo mOpeningTaskInfo;
        private boolean mShouldWaitForRelayout;
        private SurfaceControl mTaskLeash;
        private IBinder mTransition;
        private final TransitionProgress mTransitionProgress;

        public JumpcutBubbleSwitchTransition(Bubble bubble, Bubble bubble2, Context context, BubbleExpandedViewManager bubbleExpandedViewManager, BubbleTaskViewFactory bubbleTaskViewFactory, BubbleStackView bubbleStackView, BubbleBarLayerView bubbleBarLayerView, BubbleIconFactory bubbleIconFactory, boolean z, IBinder iBinder, Consumer<Transitions.TransitionHandler> consumer) {
            if (bubbleBarLayerView != null) {
                this.mExpandedViewAnimator = bubbleBarLayerView;
            } else {
                this.mExpandedViewAnimator = bubbleStackView;
            }
            BubbleLog.d("JumpcutBubbleSwitchTransition() closing=%s, opening=%s", bubble2.getKey(), bubble.getKey());
            this.mOpeningBubble = bubble;
            this.mClosingBubble = bubble2;
            this.mTransition = iBinder;
            this.mTransitionProgress = new TransitionProgress(0);
            bubble.setInflateSynchronously(z);
            bubble.setCurrentTransition(this);
            bubble2.setCurrentTransition(this);
            BubbleTransitions$ConvertToBubble$$ExternalSyntheticLambda2 bubbleTransitions$ConvertToBubble$$ExternalSyntheticLambda2 = new BubbleTransitions$ConvertToBubble$$ExternalSyntheticLambda2(3);
            bubbleTransitions$ConvertToBubble$$ExternalSyntheticLambda2.f$0 = this;
            bubbleTransitions$ConvertToBubble$$ExternalSyntheticLambda2.f$1 = consumer;
            VarHandle.storeStoreFence();
            bubble.inflate(bubbleTransitions$ConvertToBubble$$ExternalSyntheticLambda2, context, bubbleExpandedViewManager, bubbleTaskViewFactory, bubbleStackView, bubbleBarLayerView, bubbleIconFactory, false, BubbleTransitions.this.mBubbleViewInfoTaskFactory);
        }

        private void animateJumpcut() {
            BubbleLog.d("JumpcutBubbleSwitchTransition.animateJumpcut()");
            BubbleTransitions.this.mTaskViewTransitions.onExternalDone(this.mTransition);
            this.mTransition = null;
            TaskViewTaskController controller = this.mOpeningBubble.getTaskView().getController();
            SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
            transaction.setAlpha(this.mTaskLeash, 1.0f).setPosition(this.mTaskLeash, 0.0f, 0.0f).reparent(this.mTaskLeash, this.mOpeningBubble.getTaskView().getSurfaceControl()).show(this.mTaskLeash);
            BubbleTransitions.this.mTaskViewTransitions.prepareOpenAnimation(controller, true, transaction, this.mFinishT, (ActivityManager.RunningTaskInfo) this.mOpeningTaskInfo, this.mTaskLeash, this.mFinishWct);
            transaction.apply();
            BubbleTransitions.this.mTaskOrganizer.addListenerForTaskId(controller, this.mOpeningTaskInfo.taskId);
            if (this.mFinishWct.isEmpty()) {
                this.mFinishWct = null;
            }
            BubbleExpandedViewTransitionAnimator bubbleExpandedViewTransitionAnimator = this.mExpandedViewAnimator;
            Bubble bubble = this.mClosingBubble;
            BubbleTransitions$JumpcutBubbleSwitchTransition$$ExternalSyntheticLambda0 bubbleTransitions$JumpcutBubbleSwitchTransition$$ExternalSyntheticLambda0 = new BubbleTransitions$JumpcutBubbleSwitchTransition$$ExternalSyntheticLambda0(1);
            bubbleTransitions$JumpcutBubbleSwitchTransition$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            bubbleExpandedViewTransitionAnimator.animateExpand(bubble, bubbleTransitions$JumpcutBubbleSwitchTransition$$ExternalSyntheticLambda0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void cleanup() {
            this.mOpeningBubble.setCurrentTransition(null);
            this.mClosingBubble.setCurrentTransition(null);
            if (this.mOpeningBubble.getTaskView() != null) {
                this.mOpeningBubble.getTaskView().removeOnLayoutChangeListener(this);
            }
            if (this.mFinishCb != null) {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                    ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -2504398242884341186L, 0L, null);
                }
                this.mFinishCb.onTransitionFinished(this.mFinishWct);
                this.mFinishCb = null;
            }
            IBinder iBinder = this.mTransition;
            if (iBinder != null) {
                BubbleTransitions.this.mTaskViewTransitions.onExternalDone(iBinder);
                this.mTransition = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$new$0(Consumer consumer, Bubble bubble) {
            onInflated(bubble);
            consumer.accept(this);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ IBinder lambda$onInflated$1() {
            return this.mTransition;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$surfaceCreated$2() {
            BubbleLog.d("JumpcutBubbleSwitchTransition.surfaceCreated()");
            TaskViewRepository.TaskViewState taskViewStateByTaskView = BubbleTransitions.this.mRepository.byTaskView(this.mOpeningBubble.getTaskView().getController());
            if (taskViewStateByTaskView == null) {
                return;
            }
            taskViewStateByTaskView.mVisible = true;
            startAnimationIfReady();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void startAnimationIfReady() {
            if (this.mHasPlayed || this.mShouldWaitForRelayout || !this.mTransitionProgress.isReadyToAnimate()) {
                return;
            }
            this.mHasPlayed = true;
            this.mOpeningBubble.getTaskView().removeOnLayoutChangeListener(this);
            animateJumpcut();
        }

        @Override // com.android.wm.shell.bubbles.transitions.BubbleTransitions.BubbleTransition
        public void continueExpand() {
            this.mTransitionProgress.setReadyToExpand();
        }

        @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
        public WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
            return null;
        }

        @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
        public void mergeAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, IBinder iBinder2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        }

        @VisibleForTesting
        public void onInflated(Bubble bubble) {
            BubbleLog.d("JumpcutBubbleSwitchTransition.onInflated()");
            if (bubble != this.mOpeningBubble) {
                Path$$ExternalSyntheticBUOutline0.m("inflate callback doesn't match bubble");
                return;
            }
            TaskView taskView = bubble.getTaskView();
            int i = 2;
            taskView.setSurfaceLifecycle(2);
            TaskViewRepository.TaskViewState taskViewStateByTaskView = BubbleTransitions.this.mRepository.byTaskView(taskView.getController());
            if (taskViewStateByTaskView != null) {
                taskViewStateByTaskView.mVisible = true;
            }
            this.mTransitionProgress.setInflated();
            BubbleTransitions.this.mTaskViewTransitions.removePendingTransitions(taskView.getController());
            TaskViewTransitions taskViewTransitions = BubbleTransitions.this.mTaskViewTransitions;
            TaskViewTaskController controller = taskView.getController();
            BubbleTransitions$ConvertToBubble$$ExternalSyntheticLambda1 bubbleTransitions$ConvertToBubble$$ExternalSyntheticLambda1 = new BubbleTransitions$ConvertToBubble$$ExternalSyntheticLambda1(i);
            bubbleTransitions$ConvertToBubble$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            taskViewTransitions.enqueueExternal(controller, bubbleTransitions$ConvertToBubble$$ExternalSyntheticLambda1);
            taskView.addOnLayoutChangeListener(this);
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            this.mShouldWaitForRelayout = false;
            Executor executor = BubbleTransitions.this.mMainExecutor;
            BubbleTransitions$JumpcutBubbleSwitchTransition$$ExternalSyntheticLambda0 bubbleTransitions$JumpcutBubbleSwitchTransition$$ExternalSyntheticLambda0 = new BubbleTransitions$JumpcutBubbleSwitchTransition$$ExternalSyntheticLambda0(0);
            bubbleTransitions$JumpcutBubbleSwitchTransition$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            executor.execute(bubbleTransitions$JumpcutBubbleSwitchTransition$$ExternalSyntheticLambda0);
        }

        @Override // com.android.wm.shell.bubbles.transitions.BubbleTransitions.BubbleTransition
        public void onTaskViewBoundsChanged(Bubble bubble) {
            if (this.mHasPlayed || this.mOpeningBubble != bubble) {
                return;
            }
            this.mShouldWaitForRelayout = true;
        }

        @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
        public void onTransitionConsumed(IBinder iBinder, boolean z, SurfaceControl.Transaction transaction) {
            if (z) {
                cleanup();
            }
        }

        @Override // com.android.wm.shell.bubbles.transitions.BubbleTransitions.BubbleTransition
        public void skip() {
            BubbleLog.d("JumpcutBubbleSwitchTransition.skip()");
            cleanup();
        }

        @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
        public boolean startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
            BubbleLog.d("JumpcutBubbleSwitchTransition.startAnimation()");
            TransitionInfo.Change enterBubbleTask = BubbleTransitions.this.mBubbleHelper.getEnterBubbleTask(transitionInfo);
            TransitionInfo.Change closingBubbleTask = BubbleTransitions.this.mBubbleHelper.getClosingBubbleTask(transitionInfo);
            this.mOpeningTaskInfo = enterBubbleTask.getTaskInfo();
            this.mFinishWct = new WindowContainerTransaction();
            this.mFinishT = transaction2;
            this.mFinishCb = transitionFinishCallback;
            this.mTaskLeash = enterBubbleTask.getLeash();
            BubbleTransitions.this.mBubbleData.jumpcutBubbleSwitch(this.mOpeningBubble, this.mClosingBubble);
            SurfaceControl leash = closingBubbleTask.getLeash();
            transaction.setAlpha(leash, 1.0f).setPosition(leash, 0.0f, 0.0f).reparent(leash, this.mClosingBubble.getTaskView().getSurfaceControl()).show(leash).setAlpha(enterBubbleTask.getLeash(), 0.0f);
            transaction.apply();
            this.mTransitionProgress.setTransitionReady();
            boolean zCanExpandView = this.mExpandedViewAnimator.canExpandView(this.mOpeningBubble);
            BubbleExpandedViewTransitionAnimator bubbleExpandedViewTransitionAnimator = this.mExpandedViewAnimator;
            if (zCanExpandView) {
                BubbleViewProvider bubbleViewProviderPrepareConvertedView = bubbleExpandedViewTransitionAnimator.prepareConvertedView(this.mOpeningBubble);
                if (bubbleViewProviderPrepareConvertedView != this.mClosingBubble && bubbleViewProviderPrepareConvertedView != null) {
                    ProfileTranscoder$$ExternalSyntheticBUOutline0.m(" but expect taskId=", bubbleViewProviderPrepareConvertedView.getTaskId(), this.mClosingBubble.getTaskId(), "Previous expanded Bubble was taskId=");
                    return false;
                }
            } else if (bubbleExpandedViewTransitionAnimator.isExpanded()) {
                this.mTransitionProgress.setReadyToExpand();
            }
            startAnimationIfReady();
            return true;
        }

        @Override // com.android.wm.shell.bubbles.transitions.BubbleTransitions.BubbleTransition
        public void surfaceCreated() {
            this.mTransitionProgress.setSurfaceReady();
            Executor executor = BubbleTransitions.this.mMainExecutor;
            BubbleTransitions$JumpcutBubbleSwitchTransition$$ExternalSyntheticLambda0 bubbleTransitions$JumpcutBubbleSwitchTransition$$ExternalSyntheticLambda0 = new BubbleTransitions$JumpcutBubbleSwitchTransition$$ExternalSyntheticLambda0(2);
            bubbleTransitions$JumpcutBubbleSwitchTransition$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            executor.execute(bubbleTransitions$JumpcutBubbleSwitchTransition$$ExternalSyntheticLambda0);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @VisibleForTesting
    /* loaded from: classes7.dex */
    class LaunchNewTaskBubbleForExistingTransition implements Transitions.TransitionHandler, BubbleTransition {
        Bubble mBubble;
        final BubbleExpandedViewTransitionAnimator mExpandedViewAnimator;
        private Transitions.TransitionFinishCallback mFinishCb;
        private SurfaceControl.Transaction mFinishT;
        private WindowContainerTransaction mFinishWct;
        private boolean mPlayConvertTaskAnimation;
        TaskInfo mTaskInfo;
        private SurfaceControl mTaskLeash;
        IBinder mTransition;
        private final TransitionProgress mTransitionProgress;
        final Rect mStartBounds = new Rect();
        SurfaceControl mSnapshot = null;
        BubbleViewProvider mPriorBubble = null;

        public LaunchNewTaskBubbleForExistingTransition(Bubble bubble, Context context, BubbleExpandedViewManager bubbleExpandedViewManager, BubbleTaskViewFactory bubbleTaskViewFactory, BubbleStackView bubbleStackView, BubbleBarLayerView bubbleBarLayerView, BubbleIconFactory bubbleIconFactory, boolean z, IBinder iBinder, Consumer<Transitions.TransitionHandler> consumer) {
            BubbleStackView bubbleStackView2;
            if (bubbleBarLayerView != null) {
                this.mExpandedViewAnimator = bubbleBarLayerView;
                bubbleStackView2 = bubbleStackView;
            } else {
                bubbleStackView2 = bubbleStackView;
                this.mExpandedViewAnimator = bubbleStackView2;
            }
            BubbleLog.d("LaunchNewTaskBubbleForExistingTransition() expanded=%b", Boolean.valueOf(this.mExpandedViewAnimator.isExpanded()));
            this.mBubble = bubble;
            this.mTransition = iBinder;
            this.mTransitionProgress = new TransitionProgress(0);
            this.mBubble.setInflateSynchronously(z);
            this.mBubble.setCurrentTransition(this);
            Bubble bubble2 = this.mBubble;
            BubbleTransitions$ConvertToBubble$$ExternalSyntheticLambda2 bubbleTransitions$ConvertToBubble$$ExternalSyntheticLambda2 = new BubbleTransitions$ConvertToBubble$$ExternalSyntheticLambda2(4);
            bubbleTransitions$ConvertToBubble$$ExternalSyntheticLambda2.f$0 = this;
            bubbleTransitions$ConvertToBubble$$ExternalSyntheticLambda2.f$1 = consumer;
            VarHandle.storeStoreFence();
            bubble2.inflate(bubbleTransitions$ConvertToBubble$$ExternalSyntheticLambda2, context, bubbleExpandedViewManager, bubbleTaskViewFactory, bubbleStackView2, bubbleBarLayerView, bubbleIconFactory, false, BubbleTransitions.this.mBubbleViewInfoTaskFactory);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void cleanup() {
            BubbleLog.d("LaunchNewTaskBubbleForExistingTransition.cleanup()");
            this.mBubble.setCurrentTransition(null);
            this.mFinishCb.onTransitionFinished(this.mFinishWct);
            this.mFinishCb = null;
            IBinder iBinder = this.mTransition;
            if (iBinder != null) {
                BubbleTransitions.this.mTaskViewTransitions.onExternalDone(iBinder);
                this.mTransition = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$new$0(Consumer consumer, Bubble bubble) {
            onInflated(bubble);
            consumer.accept(this);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$surfaceCreated$1() {
            BubbleLog.d("LaunchNewTaskBubbleForExistingTransition.surfaceCreated() mTaskLeash=%s readyToAnimate=%b", this.mTaskLeash, Boolean.valueOf(this.mTransitionProgress.isReadyToAnimate()));
            TaskViewRepository.TaskViewState taskViewStateByTaskView = BubbleTransitions.this.mRepository.byTaskView(this.mBubble.getTaskView().getController());
            if (taskViewStateByTaskView == null) {
                return;
            }
            taskViewStateByTaskView.mVisible = true;
            if (this.mTransitionProgress.isReadyToAnimate()) {
                playAnimation();
            }
        }

        private void playAnimation() {
            BubbleLog.d("LaunchNewTaskBubbleForExistingTransition.playAnimation() playConvert=%b", Boolean.valueOf(this.mPlayConvertTaskAnimation));
            BubbleTransitions.this.mTaskViewTransitions.onExternalDone(this.mTransition);
            this.mTransition = null;
            TaskViewTaskController controller = this.mBubble.getTaskView().getController();
            SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
            transaction.setPosition(this.mTaskLeash, 0.0f, 0.0f).reparent(this.mTaskLeash, this.mBubble.getTaskView().getSurfaceControl()).setAlpha(this.mTaskLeash, 1.0f).show(this.mTaskLeash);
            BubbleTransitions.this.mTaskViewTransitions.prepareOpenAnimation(controller, true, transaction, this.mFinishT, (ActivityManager.RunningTaskInfo) this.mTaskInfo, this.mTaskLeash, this.mFinishWct);
            BubbleTransitions.this.mTaskOrganizer.addListenerForTaskId(controller, this.mTaskInfo.taskId);
            if (this.mFinishWct.isEmpty()) {
                this.mFinishWct = null;
            }
            int i = 1;
            if (!this.mPlayConvertTaskAnimation) {
                transaction.apply();
                BubbleExpandedViewTransitionAnimator bubbleExpandedViewTransitionAnimator = this.mExpandedViewAnimator;
                BubbleTransitions$LaunchNewTaskBubbleForExistingTransition$$ExternalSyntheticLambda0 bubbleTransitions$LaunchNewTaskBubbleForExistingTransition$$ExternalSyntheticLambda0 = new BubbleTransitions$LaunchNewTaskBubbleForExistingTransition$$ExternalSyntheticLambda0(i);
                bubbleTransitions$LaunchNewTaskBubbleForExistingTransition$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                bubbleExpandedViewTransitionAnimator.animateExpand(null, bubbleTransitions$LaunchNewTaskBubbleForExistingTransition$$ExternalSyntheticLambda0);
                return;
            }
            BubbleExpandedViewTransitionAnimator bubbleExpandedViewTransitionAnimator2 = this.mExpandedViewAnimator;
            Rect rect = this.mStartBounds;
            SurfaceControl surfaceControl = this.mSnapshot;
            SurfaceControl surfaceControl2 = this.mTaskLeash;
            BubbleTransitions$LaunchNewTaskBubbleForExistingTransition$$ExternalSyntheticLambda0 bubbleTransitions$LaunchNewTaskBubbleForExistingTransition$$ExternalSyntheticLambda02 = new BubbleTransitions$LaunchNewTaskBubbleForExistingTransition$$ExternalSyntheticLambda0(i);
            bubbleTransitions$LaunchNewTaskBubbleForExistingTransition$$ExternalSyntheticLambda02.f$0 = this;
            VarHandle.storeStoreFence();
            bubbleExpandedViewTransitionAnimator2.animateConvert(transaction, rect, 1.0f, surfaceControl, surfaceControl2, bubbleTransitions$LaunchNewTaskBubbleForExistingTransition$$ExternalSyntheticLambda02);
        }

        private void startExpandAnim() {
            boolean zCanExpandView = this.mExpandedViewAnimator.canExpandView(this.mBubble);
            BubbleExpandedViewTransitionAnimator bubbleExpandedViewTransitionAnimator = this.mExpandedViewAnimator;
            if (zCanExpandView) {
                this.mPriorBubble = bubbleExpandedViewTransitionAnimator.prepareConvertedView(this.mBubble);
            } else if (bubbleExpandedViewTransitionAnimator.isExpanded()) {
                this.mTransitionProgress.setReadyToExpand();
            }
            BubbleLog.d("LaunchNewTaskBubbleForExistingTransition.startExpandAnim() readyToAnimate=%b", Boolean.valueOf(this.mTransitionProgress.isReadyToAnimate()));
            if (this.mTransitionProgress.isReadyToAnimate()) {
                playAnimation();
            }
        }

        @Override // com.android.wm.shell.bubbles.transitions.BubbleTransitions.BubbleTransition
        public void continueExpand() {
            this.mTransitionProgress.setReadyToExpand();
        }

        @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
        public WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
            return null;
        }

        @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
        public void mergeAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, IBinder iBinder2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        }

        @VisibleForTesting
        public void onInflated(Bubble bubble) {
            BubbleLog.d("LaunchNewTaskBubbleForExistingTransition.onInflated()");
            Bubble bubble2 = this.mBubble;
            if (bubble != bubble2) {
                Path$$ExternalSyntheticBUOutline0.m("inflate callback doesn't match bubble");
                return;
            }
            if (!bubble2.isShortcut() && !this.mBubble.isApp()) {
                Path$$ExternalSyntheticBUOutline0.m("Unsupported bubble type");
                return;
            }
            TaskView taskView = bubble.getTaskView();
            taskView.setSurfaceLifecycle(2);
            TaskViewRepository.TaskViewState taskViewStateByTaskView = BubbleTransitions.this.mRepository.byTaskView(taskView.getController());
            if (taskViewStateByTaskView != null) {
                taskViewStateByTaskView.mVisible = true;
            }
            this.mTransitionProgress.setInflated();
            BubbleTransitions.this.mTaskViewTransitions.removePendingTransitions(taskView.getController());
            BubbleTransitions.this.mTaskViewTransitions.enqueueRunningExternal(taskView.getController(), this.mTransition);
            if (BubbleFlagHelper.enableRootTaskForBubble() && this.mBubble.getTaskView().isSurfaceCreated()) {
                surfaceCreated();
            }
        }

        @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
        public void onTransitionConsumed(IBinder iBinder, boolean z, SurfaceControl.Transaction transaction) {
            BubbleLog.d("LaunchNewTaskBubbleForExistingTransition.onTransitionConsumed() aborted=%b", Boolean.valueOf(z));
            if (z) {
                cleanup();
            }
        }

        @Override // com.android.wm.shell.bubbles.transitions.BubbleTransitions.BubbleTransition
        public void skip() {
            BubbleLog.d("LaunchNewTaskBubbleForExistingTransition.skip()");
            cleanup();
        }

        @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
        public boolean startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
            BubbleLog.d("LaunchNewTaskBubbleForExistingTransition.startAnimation()");
            this.mFinishCb = transitionFinishCallback;
            this.mPlayConvertTaskAnimation = false;
            boolean z = false;
            for (int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); iM >= 0; iM--) {
                TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(iM);
                ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
                if (taskInfo != null && (change.getMode() == 6 || TransitionUtil.isOpeningMode(change.getMode()))) {
                    this.mStartBounds.set(change.getStartAbsBounds());
                    this.mFinishWct = new WindowContainerTransaction();
                    this.mTaskInfo = taskInfo;
                    this.mFinishT = transaction2;
                    this.mTaskLeash = change.getLeash();
                    this.mSnapshot = change.getSnapshot();
                    this.mPlayConvertTaskAnimation = false;
                    z = true;
                } else if (BubbleFlagHelper.enableRootTaskForBubble() && taskInfo != null && BubbleTransitions.this.mBubbleHelper.isAppBubbleTask(taskInfo)) {
                    Bubble bubbleInStackWithTaskId = BubbleTransitions.this.mBubbleData.getBubbleInStackWithTaskId(taskInfo.taskId);
                    if (bubbleInStackWithTaskId != null) {
                        transaction.reparent(change.getLeash(), bubbleInStackWithTaskId.getTaskView().getSurfaceControl());
                    }
                } else if (transitionInfo.getType() == 1 && TransitionUtil.isOpeningMode(change.getMode())) {
                    transaction.setAlpha(change.getLeash(), 1.0f);
                }
            }
            if (!z) {
                Slog.w(BubbleTransitions.TAG, "Expected a TaskView conversion in this transition but didn't get one, cleaning up the task view");
                this.mBubble.getTaskView().getController().setTaskNotFound();
                cleanup();
                return true;
            }
            BubbleTransitions.this.mBubbleData.notificationEntryUpdated(this.mBubble, true, false);
            boolean z2 = this.mPlayConvertTaskAnimation;
            Rect rect = this.mStartBounds;
            if (z2) {
                float f = rect.left - transitionInfo.getRoot(0).getOffset().x;
                float f2 = this.mStartBounds.top - transitionInfo.getRoot(0).getOffset().y;
                transaction.setPosition(this.mTaskLeash, f, f2);
                transaction.show(this.mSnapshot);
                transaction.reparent(this.mSnapshot, transitionInfo.getRoot(0).getLeash());
                transaction.setPosition(this.mSnapshot, f, f2);
                transaction.setLayer(this.mSnapshot, Integer.MAX_VALUE);
            } else {
                transaction.setPosition(this.mTaskLeash, rect.left - transitionInfo.getRoot(0).getOffset().x, this.mStartBounds.top - transitionInfo.getRoot(0).getOffset().y);
            }
            transaction.apply();
            this.mTransitionProgress.setTransitionReady();
            startExpandAnim();
            return true;
        }

        @Override // com.android.wm.shell.bubbles.transitions.BubbleTransitions.BubbleTransition
        public void surfaceCreated() {
            this.mTransitionProgress.setSurfaceReady();
            Executor executor = BubbleTransitions.this.mMainExecutor;
            BubbleTransitions$LaunchNewTaskBubbleForExistingTransition$$ExternalSyntheticLambda0 bubbleTransitions$LaunchNewTaskBubbleForExistingTransition$$ExternalSyntheticLambda0 = new BubbleTransitions$LaunchNewTaskBubbleForExistingTransition$$ExternalSyntheticLambda0(0);
            bubbleTransitions$LaunchNewTaskBubbleForExistingTransition$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            executor.execute(bubbleTransitions$LaunchNewTaskBubbleForExistingTransition$$ExternalSyntheticLambda0);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @VisibleForTesting
    /* loaded from: classes7.dex */
    class LaunchOrConvertToBubble implements Transitions.TransitionHandler, BubbleTransition, ITransitionPlanner {
        private Runnable mAnimationFinishCb;
        Bubble mBubble;
        private BubbleBarLocation mBubbleBarLocation;
        final BubbleExpandedViewTransitionAnimator mExpandedViewAnimator;
        private Transitions.TransitionFinishCallback mFinishCb;
        private SurfaceControl.Transaction mFinishT;
        private WindowContainerTransaction mFinishWct;
        private boolean mHasPlayed;
        ActivityOptions.LaunchCookie mLaunchCookie;
        private boolean mPlayConvertTaskAnimation;
        IBinder mPlayingTransition;
        final BubblePositioner mPositioner;
        TaskInfo mTaskInfo;
        private SurfaceControl mTaskLeash;
        IBinder mTransition;
        private final TransitionProgress mTransitionProgress;
        final Rect mStartBounds = new Rect();
        float mStartScale = 1.0f;
        SurfaceControl mSnapshot = null;
        BubbleViewProvider mPriorBubble = null;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.wm.shell.bubbles.transitions.BubbleTransitions$LaunchOrConvertToBubble$1, reason: invalid class name */
        class AnonymousClass1 implements ITransitionAnimation {
            final /* synthetic */ SurfaceControl.Transaction val$finishTransaction;
            final /* synthetic */ WindowContainerToken val$token;

            public AnonymousClass1(WindowContainerToken windowContainerToken, SurfaceControl.Transaction transaction) {
                this.val$token = windowContainerToken;
                this.val$finishTransaction = transaction;
            }

            @Override // com.android.wm.shell.transition.ITransitionAnimation
            public DetachResult detach(List<WindowContainerToken> list, SurfaceControl.Transaction transaction) {
                WindowAnimationState windowAnimationState;
                BubbleLog.w("ITransitionAnimation.detach()");
                ArrayList arrayList = new ArrayList(list.size());
                for (int i = 0; i < list.size(); i++) {
                    if (list.get(i).equals(this.val$token)) {
                        LaunchOrConvertToBubble.this.mHasPlayed = false;
                        windowAnimationState = LaunchOrConvertToBubble.this.mExpandedViewAnimator.cancelAnimation();
                    } else {
                        windowAnimationState = null;
                    }
                    if (windowAnimationState == null) {
                        windowAnimationState = new WindowAnimationState();
                    }
                    arrayList.add(windowAnimationState);
                }
                return new DetachResult(arrayList);
            }

            @Override // com.android.wm.shell.transition.ITransitionAnimation
            public String getDebugName() {
                return "LaunchOrConvertToBubbleAnimation";
            }

            @Override // com.android.wm.shell.transition.ITransitionAnimation
            public void start(TransitionInfo transitionInfo, List<WindowAnimationState> list, ITransitionAnimation.IFinishedCallback iFinishedCallback) {
                BubbleLog.d("LaunchOrConvertToBubble.ITransitionAnimation.start()");
                if (!list.isEmpty()) {
                    WindowAnimationState windowAnimationState = (WindowAnimationState) list.getFirst();
                    RectF rectF = windowAnimationState.bounds;
                    if (rectF != null) {
                        rectF.roundOut(LaunchOrConvertToBubble.this.mStartBounds);
                    }
                    LaunchOrConvertToBubble.this.mStartScale = windowAnimationState.scale;
                }
                LaunchOrConvertToBubble launchOrConvertToBubble = LaunchOrConvertToBubble.this;
                SurfaceControl.Transaction transaction = this.val$finishTransaction;
                BubbleTransitions$ConvertFromBubble$$ExternalSyntheticLambda0 bubbleTransitions$ConvertFromBubble$$ExternalSyntheticLambda0 = new BubbleTransitions$ConvertFromBubble$$ExternalSyntheticLambda0(1);
                bubbleTransitions$ConvertFromBubble$$ExternalSyntheticLambda0.f$0 = iFinishedCallback;
                bubbleTransitions$ConvertFromBubble$$ExternalSyntheticLambda0.f$1 = transaction;
                VarHandle.storeStoreFence();
                launchOrConvertToBubble.mAnimationFinishCb = bubbleTransitions$ConvertFromBubble$$ExternalSyntheticLambda0;
                LaunchOrConvertToBubble.this.startExpandAnim();
            }
        }

        public LaunchOrConvertToBubble(Bubble bubble, Context context, BubbleExpandedViewManager bubbleExpandedViewManager, BubbleTaskViewFactory bubbleTaskViewFactory, BubblePositioner bubblePositioner, BubbleStackView bubbleStackView, BubbleBarLayerView bubbleBarLayerView, BubbleIconFactory bubbleIconFactory, boolean z, BubbleBarLocation bubbleBarLocation) {
            BubbleStackView bubbleStackView2;
            if (bubbleBarLayerView != null) {
                this.mExpandedViewAnimator = bubbleBarLayerView;
                bubbleStackView2 = bubbleStackView;
            } else {
                bubbleStackView2 = bubbleStackView;
                this.mExpandedViewAnimator = bubbleStackView2;
            }
            BubbleLog.d("LaunchOrConvertToBubble() key=%s expanded=%b", bubble.getKey(), Boolean.valueOf(this.mExpandedViewAnimator.isExpanded()));
            this.mBubble = bubble;
            this.mTransitionProgress = new TransitionProgress(0);
            this.mPositioner = bubblePositioner;
            this.mBubble.setInflateSynchronously(z);
            this.mBubble.setCurrentTransition(this);
            this.mBubbleBarLocation = bubbleBarLocation;
            Bubble bubble2 = this.mBubble;
            BubbleTransitions$ConvertToBubble$$ExternalSyntheticLambda1 bubbleTransitions$ConvertToBubble$$ExternalSyntheticLambda1 = new BubbleTransitions$ConvertToBubble$$ExternalSyntheticLambda1(3);
            bubbleTransitions$ConvertToBubble$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            bubble2.inflate(bubbleTransitions$ConvertToBubble$$ExternalSyntheticLambda1, context, bubbleExpandedViewManager, bubbleTaskViewFactory, bubbleStackView2, bubbleBarLayerView, bubbleIconFactory, false, BubbleTransitions.this.mBubbleViewInfoTaskFactory);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void cleanup() {
            BubbleLog.d("LaunchOrConvertToBubble.cleanup(): removeCookie=%s", this.mLaunchCookie.binder);
            this.mStartScale = 1.0f;
            if (!this.mHasPlayed) {
                BubbleTransitions.this.mBubbleData.dismissBubbleWithKey(this.mBubble.getKey(), 20);
            }
            this.mBubble.setCurrentTransition(null);
            Transitions.TransitionFinishCallback transitionFinishCallback = this.mFinishCb;
            if (transitionFinishCallback != null) {
                transitionFinishCallback.onTransitionFinished(this.mFinishWct);
                this.mFinishCb = null;
            }
            Runnable runnable = this.mAnimationFinishCb;
            if (runnable != null) {
                runnable.run();
                this.mAnimationFinishCb = null;
            }
            IBinder iBinder = this.mTransition;
            if (iBinder != null) {
                BubbleTransitions.this.mTaskViewTransitions.onExternalDone(iBinder);
                this.mTransition = null;
            }
            BubbleTransitions.this.mPendingEnterTransitions.remove(this.mLaunchCookie.binder);
            BubbleTransitions.this.mEnterTransitions.remove(this.mPlayingTransition);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ IBinder lambda$onInflated$0(Rect rect) throws PendingIntent.CanceledException {
            PendingIntent activityAsUser;
            ActivityOptions.LaunchCookie launchCookie = new ActivityOptions.LaunchCookie();
            this.mLaunchCookie = launchCookie;
            BubbleTransitions.this.mPendingEnterTransitions.put(launchCookie.binder, this);
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 8964910534451543306L, 0L, String.valueOf(this.mLaunchCookie.binder));
            }
            ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
            activityOptionsMakeBasic.setLaunchCookie(this.mLaunchCookie);
            activityOptionsMakeBasic.setReparentLeafTaskToTda(true);
            WindowContainerToken appBubbleRootTaskToken = BubbleTransitions.this.mBubbleHelper.getAppBubbleRootTaskToken();
            if (appBubbleRootTaskToken != null) {
                activityOptionsMakeBasic.setLaunchRootTask(appBubbleRootTaskToken);
            } else {
                activityOptionsMakeBasic.setTaskAlwaysOnTop(true);
                activityOptionsMakeBasic.setLaunchNextToBubble(true);
                activityOptionsMakeBasic.setLaunchWindowingMode(6);
            }
            activityOptionsMakeBasic.setLaunchBounds(rect);
            if (this.mBubble.isShortcut()) {
                ((LauncherApps) BubbleTransitions.this.mContext.getSystemService(LauncherApps.class)).startShortcut(this.mBubble.getShortcutInfo(), null, activityOptionsMakeBasic.toBundle());
            } else if (this.mBubble.isApp()) {
                ActivityOptions activityOptionsMakeBasic2 = ActivityOptions.makeBasic();
                activityOptionsMakeBasic2.setPendingIntentBackgroundActivityStartMode(3);
                Bundle bundle = activityOptionsMakeBasic2.toBundle();
                if (this.mBubble.getPendingIntent() != null) {
                    activityAsUser = this.mBubble.getPendingIntent();
                    bundle.putAll(activityOptionsMakeBasic.toBundle());
                } else {
                    activityOptionsMakeBasic.setPendingIntentCreatorBackgroundActivityStartMode(3);
                    activityAsUser = PendingIntent.getActivityAsUser(BubbleTransitions.this.mContext, 0, this.mBubble.getIntent(), 1140850688, activityOptionsMakeBasic.toBundle(), this.mBubble.getUser());
                }
                try {
                    activityAsUser.send(bundle);
                } catch (PendingIntent.CanceledException unused) {
                    Log.w(BubbleTransitions.TAG, "Failed to launch app bubble");
                }
            }
            BubbleTransitions.this.mTaskOrganizer.setPendingLaunchCookieListener(this.mLaunchCookie.binder, this.mBubble.getTaskView().getController());
            BubbleLog.d("LaunchOrConvertToBubble.onInflated() starting activity");
            Binder binder = new Binder();
            this.mTransition = binder;
            return binder;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$surfaceCreated$1() {
            BubbleLog.d("LaunchOrConvertToBubble.surfaceCreated() mTaskLeash=%s readyToAnimate=%b", this.mTaskLeash, Boolean.valueOf(this.mTransitionProgress.isReadyToAnimate()));
            TaskViewRepository.TaskViewState taskViewStateByTaskView = BubbleTransitions.this.mRepository.byTaskView(this.mBubble.getTaskView().getController());
            if (taskViewStateByTaskView == null) {
                return;
            }
            taskViewStateByTaskView.mVisible = true;
            if (this.mTransitionProgress.isReadyToAnimate()) {
                playAnimation(true);
            }
        }

        private void playAnimation(boolean z) {
            BubbleLog.d("LaunchOrConvertToBubble.playAnimation(): playConvert=%b", Boolean.valueOf(this.mPlayConvertTaskAnimation));
            this.mHasPlayed = true;
            TaskViewTaskController controller = this.mBubble.getTaskView().getController();
            SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
            transaction.setPosition(this.mTaskLeash, 0.0f, 0.0f);
            if (!this.mPlayConvertTaskAnimation) {
                transaction.reparent(this.mTaskLeash, this.mBubble.getTaskView().getSurfaceControl()).setAlpha(this.mTaskLeash, 1.0f).show(this.mTaskLeash);
            }
            BubbleTransitions.this.mTaskViewTransitions.prepareOpenAnimation(controller, true, transaction, this.mFinishT, (ActivityManager.RunningTaskInfo) this.mTaskInfo, this.mTaskLeash, this.mFinishWct);
            if (this.mFinishWct.isEmpty()) {
                this.mFinishWct = null;
            }
            if (!z) {
                transaction.apply();
                cleanup();
                return;
            }
            int i = 0;
            if (!this.mPlayConvertTaskAnimation) {
                transaction.apply();
                BubbleExpandedViewTransitionAnimator bubbleExpandedViewTransitionAnimator = this.mExpandedViewAnimator;
                BubbleTransitions$LaunchOrConvertToBubble$$ExternalSyntheticLambda2 bubbleTransitions$LaunchOrConvertToBubble$$ExternalSyntheticLambda2 = new BubbleTransitions$LaunchOrConvertToBubble$$ExternalSyntheticLambda2(i);
                bubbleTransitions$LaunchOrConvertToBubble$$ExternalSyntheticLambda2.f$0 = this;
                VarHandle.storeStoreFence();
                bubbleExpandedViewTransitionAnimator.animateExpand(null, bubbleTransitions$LaunchOrConvertToBubble$$ExternalSyntheticLambda2);
                return;
            }
            BubbleExpandedViewTransitionAnimator bubbleExpandedViewTransitionAnimator2 = this.mExpandedViewAnimator;
            Rect rect = this.mStartBounds;
            float f = this.mStartScale;
            SurfaceControl surfaceControl = this.mSnapshot;
            SurfaceControl surfaceControl2 = this.mTaskLeash;
            BubbleTransitions$LaunchOrConvertToBubble$$ExternalSyntheticLambda2 bubbleTransitions$LaunchOrConvertToBubble$$ExternalSyntheticLambda22 = new BubbleTransitions$LaunchOrConvertToBubble$$ExternalSyntheticLambda2(i);
            bubbleTransitions$LaunchOrConvertToBubble$$ExternalSyntheticLambda22.f$0 = this;
            VarHandle.storeStoreFence();
            bubbleExpandedViewTransitionAnimator2.animateConvert(transaction, rect, f, surfaceControl, surfaceControl2, bubbleTransitions$LaunchOrConvertToBubble$$ExternalSyntheticLambda22);
        }

        private TransitionInfo.Change processChangesFindMatching(TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
            TransitionInfo.Change change = null;
            for (int iM = DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1); iM >= 0; iM--) {
                TransitionInfo.Change change2 = (TransitionInfo.Change) transitionInfo.getChanges().get(iM);
                if (change2.getTaskInfo() != null && ((change2.getMode() == 6 || TransitionUtil.isOpeningMode(change2.getMode())) && change2.getTaskInfo().launchCookies.contains(this.mLaunchCookie.binder))) {
                    this.mStartBounds.set(change2.getStartAbsBounds());
                    this.mFinishWct = new WindowContainerTransaction();
                    this.mTaskInfo = change2.getTaskInfo();
                    this.mTaskLeash = change2.getLeash();
                    this.mFinishT = transaction2;
                    this.mSnapshot = change2.getSnapshot();
                    this.mPlayConvertTaskAnimation = (TransitionUtil.isOpeningMode(change2.getMode()) || this.mSnapshot == null) ? false : true;
                    if (change != null) {
                        BubbleLog.w("LaunchOrConvertToBubble.processChangesFindMatching() prev matching change=%s, new=%s", change, change2);
                    }
                    if (BubbleFlagHelper.enableRootTaskForBubble() && change2.getMode() != 6) {
                        transaction.setAlpha(change2.getLeash(), 0.0f);
                    }
                    change = change2;
                } else if (transitionInfo.getType() == 1 && TransitionUtil.isOpeningMode(change2.getMode())) {
                    transaction.setAlpha(change2.getLeash(), 1.0f);
                }
            }
            return change;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void startExpandAnim() {
            boolean zCanExpandView = this.mExpandedViewAnimator.canExpandView(this.mBubble);
            if (zCanExpandView) {
                this.mPriorBubble = this.mExpandedViewAnimator.prepareConvertedView(this.mBubble);
            }
            BubbleLog.d("LaunchOrConvertToBubble.startExpandAnim(): readyToAnimate=%b", Boolean.valueOf(this.mTransitionProgress.isReadyToAnimate()));
            BubbleViewProvider bubbleViewProvider = this.mPriorBubble;
            if (bubbleViewProvider != null) {
                this.mExpandedViewAnimator.removeViewFromTransition(bubbleViewProvider.getBubbleBarExpandedView());
                this.mPriorBubble = null;
            }
            if (this.mTransitionProgress.isReadyToAnimate()) {
                playAnimation(zCanExpandView);
            }
        }

        @Override // com.android.wm.shell.bubbles.transitions.BubbleTransitions.BubbleTransition
        public boolean canAnimateTransition(TransitionInfo transitionInfo) {
            TransitionInfo.Change enterBubbleTask = BubbleTransitions.this.mBubbleHelper.getEnterBubbleTask(transitionInfo);
            Bubble bubbleInStackWithTaskId = enterBubbleTask != null ? BubbleTransitions.this.mBubbleData.getBubbleInStackWithTaskId(enterBubbleTask.getTaskInfo().taskId) : null;
            if (bubbleInStackWithTaskId == null || bubbleInStackWithTaskId == this.mBubble) {
                return true;
            }
            BubbleLog.d("LaunchOrConvertToBubble.canAnimateTransition() Cannot animate for expanding existing Bubble. Fallback to let others to animate.");
            return false;
        }

        @Override // com.android.wm.shell.bubbles.transitions.BubbleTransitions.BubbleTransition
        public void continueExpand() {
            this.mTransitionProgress.setReadyToExpand();
        }

        @Override // com.android.wm.shell.transition.ITransitionPlanner
        public String getDebugName() {
            return "LaunchOrConvertToBubble";
        }

        @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
        public Transitions.RequestResult handleRequestOnly(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
            if (!BubbleFlagHelper.enableRootTaskForBubble()) {
                return null;
            }
            WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
            Rect rect = new Rect();
            this.mPositioner.getTaskViewRestBounds(rect);
            WindowContainerToken appBubbleRootTaskToken = BubbleTransitions.this.mBubbleHelper.getAppBubbleRootTaskToken();
            Objects.requireNonNull(appBubbleRootTaskToken);
            windowContainerTransaction.setBounds(appBubbleRootTaskToken, rect);
            windowContainerTransaction.setAlwaysOnTop(appBubbleRootTaskToken, true);
            BubbleLog.d("LaunchOrConvertToBubble.handleRequest(), set root bounds %s", rect);
            return BubbleFlagHelper.isBubbleTransitionPlannerEnabled() ? new Transitions.RequestResult(windowContainerTransaction, (List<ITransitionPlanner>) Collections.singletonList(BubbleTransitions.this.mBubbleTransitionsPlanner)) : new Transitions.RequestResult(windowContainerTransaction, this);
        }

        @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
        public void mergeAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, IBinder iBinder2, Transitions.TransitionFinishCallback transitionFinishCallback) {
            if (transitionInfo.getType() != 1007) {
                return;
            }
            transaction.apply();
            transitionFinishCallback.onTransitionFinished(null);
        }

        @VisibleForTesting
        public void onInflated(Bubble bubble) {
            BubbleLog.d("LaunchOrConvertToBubble.onInflated()");
            Bubble bubble2 = this.mBubble;
            if (bubble != bubble2) {
                Path$$ExternalSyntheticBUOutline0.m("inflate callback doesn't match bubble");
                return;
            }
            if (!bubble2.isShortcut() && !this.mBubble.isApp()) {
                Path$$ExternalSyntheticBUOutline0.m("Unsupported bubble type");
                return;
            }
            Rect rect = new Rect();
            this.mPositioner.getTaskViewRestBounds(rect);
            TaskView taskView = bubble.getTaskView();
            taskView.setSurfaceLifecycle(2);
            TaskViewRepository.TaskViewState taskViewStateByTaskView = BubbleTransitions.this.mRepository.byTaskView(taskView.getController());
            if (taskViewStateByTaskView != null) {
                taskViewStateByTaskView.mVisible = true;
            }
            this.mTransitionProgress.setInflated();
            TaskViewTransitions taskViewTransitions = BubbleTransitions.this.mTaskViewTransitions;
            TaskViewTaskController controller = taskView.getController();
            BubbleTransitions$ConvertToBubble$$ExternalSyntheticLambda2 bubbleTransitions$ConvertToBubble$$ExternalSyntheticLambda2 = new BubbleTransitions$ConvertToBubble$$ExternalSyntheticLambda2(5);
            bubbleTransitions$ConvertToBubble$$ExternalSyntheticLambda2.f$0 = this;
            bubbleTransitions$ConvertToBubble$$ExternalSyntheticLambda2.f$1 = rect;
            VarHandle.storeStoreFence();
            taskViewTransitions.enqueueExternal(controller, bubbleTransitions$ConvertToBubble$$ExternalSyntheticLambda2);
        }

        @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
        public void onTransitionConsumed(IBinder iBinder, boolean z, SurfaceControl.Transaction transaction) {
            if (z) {
                cleanup();
                ActivityOptions.LaunchCookie launchCookie = this.mLaunchCookie;
                if (launchCookie != null) {
                    BubbleLog.d("LaunchOrConvertToBubble.onTransitionConsumed() Removing pending transition for cookie=%s", launchCookie.binder);
                    BubbleTransitions.this.mPendingEnterTransitions.remove(this.mLaunchCookie.binder);
                }
                BubbleTransitions.this.mEnterTransitions.remove(iBinder);
            }
        }

        @Override // com.android.wm.shell.transition.ITransitionPlanner
        public void plan(AnimationPlan animationPlan, TransitionInfo transitionInfo, IBinder iBinder, TransitionInfo transitionInfo2, SurfaceControl.Transaction transaction) {
            throw new IllegalStateException("ITransitionPlanner.plan() should not be called if guarding flag is disabled");
        }

        @Override // com.android.wm.shell.bubbles.transitions.BubbleTransitions.BubbleTransition
        public void skip() {
            BubbleLog.d("LaunchOrConvertToBubble.skip()");
            cleanup();
        }

        @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
        public boolean startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
            BubbleLog.d("LaunchOrConvertToBubble.startAnimation()");
            this.mPlayingTransition = iBinder;
            this.mFinishCb = transitionFinishCallback;
            this.mPlayConvertTaskAnimation = false;
            if (processChangesFindMatching(transitionInfo, transaction, transaction2) == null) {
                Slog.w(BubbleTransitions.TAG, "Expected a TaskView conversion in this transition but didn't get one, cleaning up the task view");
                this.mBubble.getTaskView().getController().setTaskNotFound();
                cleanup();
                return true;
            }
            BubbleTransitions.this.mBubbleData.notificationEntryUpdated(this.mBubble, true, false, this.mBubbleBarLocation);
            boolean z = this.mPlayConvertTaskAnimation;
            Rect rect = this.mStartBounds;
            if (z) {
                int i = rect.left - transitionInfo.getRoot(0).getOffset().x;
                int i2 = this.mStartBounds.top - transitionInfo.getRoot(0).getOffset().y;
                transaction.setCrop(this.mTaskLeash, this.mStartBounds);
                float f = i;
                float f2 = i2;
                transaction.setPosition(this.mTaskLeash, f, f2);
                transaction.show(this.mSnapshot);
                transaction.reparent(this.mSnapshot, transitionInfo.getRoot(0).getLeash());
                transaction.setPosition(this.mSnapshot, f, f2);
                transaction.setLayer(this.mSnapshot, Integer.MAX_VALUE);
            } else {
                transaction.setPosition(this.mTaskLeash, rect.left - transitionInfo.getRoot(0).getOffset().x, this.mStartBounds.top - transitionInfo.getRoot(0).getOffset().y);
            }
            transaction.apply();
            BubbleTransitions.this.mTaskViewTransitions.onExternalDone(this.mTransition);
            this.mTransition = null;
            this.mTransitionProgress.setTransitionReady();
            startExpandAnim();
            return true;
        }

        @Override // com.android.wm.shell.bubbles.transitions.BubbleTransitions.BubbleTransition
        public void surfaceCreated() {
            this.mTransitionProgress.setSurfaceReady();
            Executor executor = BubbleTransitions.this.mMainExecutor;
            BubbleTransitions$LaunchOrConvertToBubble$$ExternalSyntheticLambda2 bubbleTransitions$LaunchOrConvertToBubble$$ExternalSyntheticLambda2 = new BubbleTransitions$LaunchOrConvertToBubble$$ExternalSyntheticLambda2(1);
            bubbleTransitions$LaunchOrConvertToBubble$$ExternalSyntheticLambda2.f$0 = this;
            VarHandle.storeStoreFence();
            executor.execute(bubbleTransitions$LaunchOrConvertToBubble$$ExternalSyntheticLambda2);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    interface TransactionProvider {
        SurfaceControl.Transaction get();
    }

    public BubbleTransitions(Context context, Transitions transitions, ShellTaskOrganizer shellTaskOrganizer, TaskViewRepository taskViewRepository, BubbleData bubbleData, TaskViewTransitions taskViewTransitions, BubbleViewInfoTask.Factory factory, BubbleHelper bubbleHelper) {
        this.mTransitions = transitions;
        this.mTaskOrganizer = shellTaskOrganizer;
        this.mRepository = taskViewRepository;
        this.mMainExecutor = transitions.getMainExecutor();
        this.mBubbleData = bubbleData;
        this.mTaskViewTransitions = taskViewTransitions;
        this.mContext = context;
        this.mBubbleViewInfoTaskFactory = factory;
        this.mBubbleHelper = bubbleHelper;
        BubbleTransitionsPlanner bubbleTransitionsPlanner = new BubbleTransitionsPlanner(transitions, this);
        this.mBubbleTransitionsPlanner = bubbleTransitionsPlanner;
        if (BubbleFlagHelper.isBubbleTransitionPlannerEnabled()) {
            transitions.addPlanner(bubbleTransitionsPlanner);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pluck(SurfaceControl surfaceControl, View view, SurfaceControl surfaceControl2, float f, float f2, float f3, SurfaceControl.Transaction transaction, Runnable runnable) {
        SurfaceControl.Transaction transaction2 = new SurfaceControl.Transaction();
        transaction2.reparent(surfaceControl, surfaceControl2);
        transaction.reparent(surfaceControl, surfaceControl2);
        transaction2.setPosition(surfaceControl, f, f2);
        transaction.setPosition(surfaceControl, f, f2);
        transaction2.show(surfaceControl);
        transaction2.setAlpha(surfaceControl, 1.0f);
        float elevation = view.getElevation() * 2.0f;
        transaction2.setShadowRadius(surfaceControl, elevation);
        transaction2.setCornerRadius(surfaceControl, f3);
        transaction.setShadowRadius(surfaceControl, elevation);
        transaction.setCornerRadius(surfaceControl, f3);
        Executor executor = this.mMainExecutor;
        Objects.requireNonNull(runnable);
        BubbleTransitions$$ExternalSyntheticLambda0 bubbleTransitions$$ExternalSyntheticLambda0 = new BubbleTransitions$$ExternalSyntheticLambda0();
        bubbleTransitions$$ExternalSyntheticLambda0.f$0 = runnable;
        VarHandle.storeStoreFence();
        transaction2.addTransactionCommittedListener(executor, bubbleTransitions$$ExternalSyntheticLambda0);
        view.getViewRootImpl().applyTransactionOnDraw(transaction2);
        view.setVisibility(4);
    }

    public boolean canAnimateTransition(IBinder iBinder, TransitionInfo transitionInfo) {
        Transitions.TransitionHandler runningEnterTransition = getRunningEnterTransition(iBinder);
        if (runningEnterTransition instanceof BubbleTransition) {
            return ((BubbleTransition) runningEnterTransition).canAnimateTransition(transitionInfo);
        }
        return true;
    }

    public boolean containsExpandedBubbledTaskNoLongerBubbled(TransitionInfo transitionInfo) {
        if (this.mBubbleData.isExpanded() && this.mBubbleData.getSelectedBubble() != null) {
            BubbleViewProvider selectedBubble = this.mBubbleData.getSelectedBubble();
            if (selectedBubble instanceof Bubble) {
                Bubble bubble = (Bubble) selectedBubble;
                if (bubble.isApp()) {
                    int taskId = bubble.getTaskId();
                    for (int i = 0; i < transitionInfo.getChanges().size(); i++) {
                        ActivityManager.RunningTaskInfo taskInfo = ((TransitionInfo.Change) transitionInfo.getChanges().get(i)).getTaskInfo();
                        if (taskInfo != null && taskInfo.taskId == taskId) {
                            return !this.mBubbleHelper.isAppBubbleTask(taskInfo);
                        }
                    }
                }
            }
        }
        return false;
    }

    public Transitions.TransitionHandler getRunningEnterTransition(IBinder iBinder) {
        if (this.mEnterTransitions.containsKey(iBinder)) {
            return this.mEnterTransitions.get(iBinder);
        }
        return null;
    }

    public Transitions.RequestResult handleRequestOnly(WindowContainerTransaction windowContainerTransaction, IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
        Transitions.TransitionHandler transitionHandler = this.mEnterTransitions.get(iBinder);
        if (!BubbleFlagHelper.enableRootTaskForBubble() || transitionHandler == null) {
            return null;
        }
        Transitions.RequestResult requestResultHandleRequestOnly = transitionHandler.handleRequestOnly(iBinder, transitionRequestInfo);
        if (requestResultHandleRequestOnly != null) {
            windowContainerTransaction.merge(requestResultHandleRequestOnly.mWct, true);
        }
        return requestResultHandleRequestOnly;
    }

    public boolean hasPendingEnterTransition(TransitionRequestInfo transitionRequestInfo) {
        if (transitionRequestInfo.getTriggerTask() == null) {
            return false;
        }
        ArrayList arrayList = transitionRequestInfo.getTriggerTask().launchCookies;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (this.mPendingEnterTransitions.containsKey((IBinder) obj)) {
                return true;
            }
        }
        return false;
    }

    public void notifyUnfoldTransitionFinished(IBinder iBinder) {
        BubbleLog.d("BubbleTransitions.notifyUnfoldTransitionFinished() transition=%s", iBinder);
        this.mTaskViewTransitions.onExternalDone(iBinder);
    }

    public void notifyUnfoldTransitionStarting(IBinder iBinder) {
        if ((this.mBubbleData.getSelectedBubble() instanceof Bubble) && this.mBubbleData.isExpanded()) {
            BubbleLog.d("BubbleTransitions.notifyUnfoldTransitionStarting() transition=%s", iBinder);
            this.mTaskViewTransitions.enqueueRunningExternal(((Bubble) this.mBubbleData.getSelectedBubble()).getTaskView().getController(), iBinder);
        }
    }

    @VisibleForTesting(visibility = VisibleForTesting.Visibility.PACKAGE)
    public void setBubbleController(BubbleController bubbleController) {
        this.mBubbleController = bubbleController;
    }

    public BubbleTransition startBarToFloatingConversion(Bubble bubble, BubblePositioner bubblePositioner) {
        return new BarToFloatingConversion(bubble, bubblePositioner);
    }

    public BubbleTransition startConvertFromBubble(Bubble bubble, TaskInfo taskInfo) {
        return new ConvertFromBubble(bubble, taskInfo);
    }

    public BubbleTransition startConvertToBubble(Bubble bubble, TaskInfo taskInfo, BubbleExpandedViewManager bubbleExpandedViewManager, BubbleTaskViewFactory bubbleTaskViewFactory, BubblePositioner bubblePositioner, BubbleStackView bubbleStackView, BubbleBarLayerView bubbleBarLayerView, BubbleIconFactory bubbleIconFactory, HomeIntentProvider homeIntentProvider, DragData dragData, boolean z) {
        return new ConvertToBubble(bubble, taskInfo, this.mContext, bubbleExpandedViewManager, bubbleTaskViewFactory, bubblePositioner, bubbleStackView, bubbleBarLayerView, bubbleIconFactory, homeIntentProvider, dragData, z);
    }

    public BubbleTransition startDraggedBubbleIconToFullscreen(Bubble bubble, Point point) {
        return new DraggedBubbleIconToFullscreen(this, bubble, point);
    }

    public void startExpandAndSelectBubbleForExistingTransition(IBinder iBinder, ActivityManager.RunningTaskInfo runningTaskInfo, Consumer<Transitions.TransitionHandler> consumer) {
        this.mEnterTransitions.put(iBinder, this.mBubbleController.expandStackAndSelectBubbleForExistingTransition(runningTaskInfo, iBinder, consumer));
    }

    public BubbleTransition startFloatingToBarConversion(Bubble bubble, BubblePositioner bubblePositioner) {
        return new FloatingToBarConversion(this, bubble, bubblePositioner);
    }

    public Transitions.TransitionHandler startJumpcutBubbleSwitchTransition(Bubble bubble, Bubble bubble2, BubbleExpandedViewManager bubbleExpandedViewManager, BubbleTaskViewFactory bubbleTaskViewFactory, BubbleStackView bubbleStackView, BubbleBarLayerView bubbleBarLayerView, BubbleIconFactory bubbleIconFactory, boolean z, IBinder iBinder, Consumer<Transitions.TransitionHandler> consumer) {
        return new JumpcutBubbleSwitchTransition(bubble, bubble2, this.mContext, bubbleExpandedViewManager, bubbleTaskViewFactory, bubbleStackView, bubbleBarLayerView, bubbleIconFactory, z, iBinder, consumer);
    }

    public BubbleTransition startLaunchIntoOrConvertToBubble(Bubble bubble, BubbleExpandedViewManager bubbleExpandedViewManager, BubbleTaskViewFactory bubbleTaskViewFactory, BubblePositioner bubblePositioner, BubbleStackView bubbleStackView, BubbleBarLayerView bubbleBarLayerView, BubbleIconFactory bubbleIconFactory, boolean z, BubbleBarLocation bubbleBarLocation) {
        return new LaunchOrConvertToBubble(bubble, this.mContext, bubbleExpandedViewManager, bubbleTaskViewFactory, bubblePositioner, bubbleStackView, bubbleBarLayerView, bubbleIconFactory, z, bubbleBarLocation);
    }

    public Transitions.TransitionHandler startLaunchNewTaskBubbleForExistingTransition(Bubble bubble, BubbleExpandedViewManager bubbleExpandedViewManager, BubbleTaskViewFactory bubbleTaskViewFactory, BubbleStackView bubbleStackView, BubbleBarLayerView bubbleBarLayerView, BubbleIconFactory bubbleIconFactory, boolean z, IBinder iBinder, Consumer<Transitions.TransitionHandler> consumer) {
        return new LaunchNewTaskBubbleForExistingTransition(bubble, this.mContext, bubbleExpandedViewManager, bubbleTaskViewFactory, bubbleStackView, bubbleBarLayerView, bubbleIconFactory, z, iBinder, consumer);
    }

    public void startTaskTrampolineBubbleLaunch(IBinder iBinder, ActivityManager.RunningTaskInfo runningTaskInfo, ActivityManager.RunningTaskInfo runningTaskInfo2, Consumer<Transitions.TransitionHandler> consumer) {
        this.mEnterTransitions.put(iBinder, this.mBubbleController.jumpcutBubbleSwitchTransition(runningTaskInfo, runningTaskInfo2, iBinder, consumer));
    }

    public Transitions.TransitionHandler storePendingEnterTransition(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
        ArrayList arrayList = transitionRequestInfo.getTriggerTask().launchCookies;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            IBinder iBinder2 = (IBinder) obj;
            Transitions.TransitionHandler transitionHandlerRemove = this.mPendingEnterTransitions.remove(iBinder2);
            if (transitionHandlerRemove != null) {
                if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_enabled[1]) {
                    ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES, -7189514381541556694L, 0L, String.valueOf(iBinder2));
                }
                this.mPendingEnterTransitions.remove(iBinder2);
                this.mEnterTransitions.put(iBinder, transitionHandlerRemove);
                return transitionHandlerRemove;
            }
        }
        Path$$ExternalSyntheticBUOutline0.m$1("Expected pending enter transition for the given request");
        return null;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    class TransitionProgress {
        private boolean mInflated;
        private boolean mSurfaceReady;
        private boolean mTransitionReady;

        public /* synthetic */ TransitionProgress(int i) {
            this();
        }

        public boolean isReadyToAnimate() {
            return this.mTransitionReady && this.mSurfaceReady && this.mInflated;
        }

        public void setInflated() {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -2635235684642571653L, 0L, null);
            }
            this.mInflated = true;
        }

        public void setReadyToExpand() {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 5088795809277689435L, 0L, null);
            }
        }

        public void setSurfaceReady() {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -1610413060016884502L, 0L, null);
            }
            this.mSurfaceReady = true;
        }

        public void setTransitionReady() {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 6710161684021918717L, 0L, null);
            }
            this.mTransitionReady = true;
        }

        private TransitionProgress() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    class FloatingToBarConversion implements Transitions.TransitionHandler, BubbleTransition {
        private final Rect mBounds;
        private final Bubble mBubble;
        private boolean mCanExpand;
        private SurfaceControl.Transaction mFinishTransaction;
        private boolean mHasBounds;
        private boolean mIsStarted;
        private final BubblePositioner mPositioner;
        private final SurfaceControl mTaskLeash;
        private final TransactionProvider mTransactionProvider;
        IBinder mTransition;

        @VisibleForTesting
        public FloatingToBarConversion(Bubble bubble, TransactionProvider transactionProvider, BubblePositioner bubblePositioner) {
            this.mBounds = new Rect();
            this.mIsStarted = false;
            this.mHasBounds = false;
            this.mCanExpand = false;
            this.mBubble = bubble;
            bubble.setCurrentTransition(this);
            this.mTransactionProvider = transactionProvider;
            this.mPositioner = bubblePositioner;
            this.mTaskLeash = bubble.getTaskView().getController().getTaskLeash();
            BubbleLog.d("FloatingToBarConversion() key=%s", bubble.getKey());
        }

        private boolean canStart() {
            return this.mHasBounds && this.mCanExpand && !this.mIsStarted && hasTaskInfo();
        }

        private void cleanup() {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 2413541264296195101L, 0L, null);
            }
            this.mBubble.setCurrentTransition(null);
            IBinder iBinder = this.mTransition;
            if (iBinder != null) {
                BubbleTransitions.this.mTaskViewTransitions.onExternalDone(iBinder);
                this.mTransition = null;
            }
        }

        private boolean hasTaskInfo() {
            return this.mBubble.getTaskView().getTaskInfo() != null;
        }

        private void startTransition() {
            this.mIsStarted = true;
            TaskView taskView = this.mBubble.getTaskView();
            this.mPositioner.getTaskViewRestBounds(this.mBounds);
            WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
            BubbleTransitions.this.mTaskViewTransitions.updateTaskViewTaskBounds(windowContainerTransaction, taskView.getTaskInfo(), this.mBounds);
            this.mTransition = BubbleTransitions.this.mTransitions.startTransition(1025, windowContainerTransaction, this);
            BubbleTransitions.this.mTaskViewTransitions.removePendingTransitions(taskView.getController());
            BubbleTransitions.this.mTaskViewTransitions.enqueueRunningExternal(taskView.getController(), this.mTransition);
        }

        private void updateBubbleTask() {
            TaskViewTaskController controller = this.mBubble.getTaskView().getController();
            SurfaceControl surfaceControl = this.mBubble.getTaskView().getSurfaceControl();
            TaskViewRepository.TaskViewState taskViewStateByTaskView = BubbleTransitions.this.mRepository.byTaskView(controller);
            if (taskViewStateByTaskView == null) {
                return;
            }
            BubbleBarExpandedView bubbleBarExpandedView = this.mBubble.getBubbleBarExpandedView();
            if (bubbleBarExpandedView == null) {
                BubbleLog.e("FloatingToBarConversion.updateBubbleTask %sbubbleBarExpandedView is null", this.mBubble.getKey());
                return;
            }
            taskViewStateByTaskView.mVisible = true;
            taskViewStateByTaskView.mBounds.set(this.mBounds);
            SurfaceControl.Transaction transaction = this.mTransactionProvider.get();
            transaction.reparent(surfaceControl, bubbleBarExpandedView.getViewRootImpl().updateAndGetBoundsLayer(transaction));
            transaction.reparent(this.mTaskLeash, surfaceControl);
            transaction.setPosition(this.mTaskLeash, 0.0f, 0.0f);
            transaction.setCornerRadius(this.mTaskLeash, this.mBubble.getBubbleBarExpandedView().getRestingCornerRadius());
            transaction.setWindowCrop(this.mTaskLeash, this.mBounds.width(), this.mBounds.height());
            transaction.setAlpha(this.mTaskLeash, 1.0f);
            transaction.apply();
            this.mFinishTransaction.reparent(this.mTaskLeash, surfaceControl);
            this.mFinishTransaction.setPosition(this.mTaskLeash, 0.0f, 0.0f);
            this.mFinishTransaction.setWindowCrop(this.mTaskLeash, this.mBounds.width(), this.mBounds.height());
            BubbleTransitions.this.mTaskViewTransitions.onExternalDone(this.mTransition);
            this.mTransition = null;
        }

        @Override // com.android.wm.shell.bubbles.transitions.BubbleTransitions.BubbleTransition
        public void continueConvert() {
            this.mHasBounds = true;
            if (canStart()) {
                startTransition();
            }
        }

        @Override // com.android.wm.shell.bubbles.transitions.BubbleTransitions.BubbleTransition
        public void continueExpand() {
            this.mCanExpand = true;
            if (canStart()) {
                startTransition();
            }
        }

        @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
        public WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
            return null;
        }

        @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
        public void mergeAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, IBinder iBinder2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        }

        @Override // com.android.wm.shell.bubbles.transitions.BubbleTransitions.BubbleTransition
        public void mergeWithUnfold(SurfaceControl surfaceControl, SurfaceControl.Transaction transaction) {
            this.mFinishTransaction = transaction;
            updateBubbleTask();
            cleanup();
        }

        @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
        public void onTransitionConsumed(IBinder iBinder, boolean z, SurfaceControl.Transaction transaction) {
            if (z) {
                cleanup();
            }
        }

        @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
        public boolean startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
            if (this.mTransition != iBinder) {
                cleanup();
                return false;
            }
            BubbleLog.d("FloatingToBarConversion.startAnimation()");
            transaction.setAlpha(this.mTaskLeash, 0.0f);
            transaction.apply();
            this.mFinishTransaction = transaction2;
            updateBubbleTask();
            cleanup();
            transitionFinishCallback.onTransitionFinished(null);
            return true;
        }

        @Override // com.android.wm.shell.bubbles.transitions.BubbleTransitions.BubbleTransition
        public void surfaceCreated() {
            if (canStart()) {
                startTransition();
            }
        }

        public FloatingToBarConversion(BubbleTransitions bubbleTransitions, Bubble bubble, BubblePositioner bubblePositioner) {
            this(bubble, new BubbleTransitions$DraggedBubbleIconToFullscreen$$ExternalSyntheticLambda0(), bubblePositioner);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    class DraggedBubbleIconToFullscreen implements Transitions.TransitionHandler, BubbleTransition {
        final Bubble mBubble;
        final Point mDropLocation;
        private Transitions.TransitionFinishCallback mFinishCb;
        final TransactionProvider mTransactionProvider;
        IBinder mTransition;

        @VisibleForTesting
        public DraggedBubbleIconToFullscreen(Bubble bubble, Point point, TransactionProvider transactionProvider) {
            BubbleLog.d("DraggedBubbleIconToFullscreen() key=%s", bubble.getKey());
            this.mBubble = bubble;
            this.mDropLocation = point;
            this.mTransactionProvider = transactionProvider;
            bubble.setCurrentTransition(this);
            WindowContainerToken token = bubble.getTaskView().getTaskInfo().getToken();
            WindowContainerTransaction exitBubbleTransaction = BubbleUtils.getExitBubbleTransaction(BubbleTransitions.this.mBubbleHelper, token, bubble.getTaskView().getCaptionInsetsOwner());
            exitBubbleTransaction.reorder(token, true);
            TaskViewTransitions taskViewTransitions = BubbleTransitions.this.mTaskViewTransitions;
            TaskViewTaskController controller = bubble.getTaskView().getController();
            BubbleTransitions$ConvertToBubble$$ExternalSyntheticLambda2 bubbleTransitions$ConvertToBubble$$ExternalSyntheticLambda2 = new BubbleTransitions$ConvertToBubble$$ExternalSyntheticLambda2(2);
            bubbleTransitions$ConvertToBubble$$ExternalSyntheticLambda2.f$0 = this;
            bubbleTransitions$ConvertToBubble$$ExternalSyntheticLambda2.f$1 = exitBubbleTransaction;
            VarHandle.storeStoreFence();
            taskViewTransitions.enqueueExternal(controller, bubbleTransitions$ConvertToBubble$$ExternalSyntheticLambda2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void cleanup() {
            if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -4494638224183774026L, 0L, null);
            }
            this.mBubble.setCurrentTransition(null);
            Transitions.TransitionFinishCallback transitionFinishCallback = this.mFinishCb;
            if (transitionFinishCallback != null) {
                transitionFinishCallback.onTransitionFinished(null);
                this.mFinishCb = null;
            }
            IBinder iBinder = this.mTransition;
            if (iBinder != null) {
                BubbleTransitions.this.mTaskViewTransitions.onExternalDone(iBinder);
                this.mTransition = null;
            }
        }

        private TransitionInfo.Change findTransitionChange(TransitionInfo transitionInfo) {
            WindowContainerToken token = this.mBubble.getTaskView().getTaskInfo().getToken();
            for (int i = 0; i < transitionInfo.getChanges().size(); i++) {
                TransitionInfo.Change change = (TransitionInfo.Change) transitionInfo.getChanges().get(i);
                if (change.getTaskInfo() != null && change.getMode() == 3 && token.equals(change.getTaskInfo().token)) {
                    return change;
                }
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ IBinder lambda$new$0(WindowContainerTransaction windowContainerTransaction) {
            IBinder iBinderStartTransition = BubbleTransitions.this.mTransitions.startTransition(3, windowContainerTransaction, this);
            this.mTransition = iBinderStartTransition;
            return iBinderStartTransition;
        }

        @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
        public WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
            return null;
        }

        @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
        public void mergeAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, IBinder iBinder2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        }

        @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
        public void onTransitionConsumed(IBinder iBinder, boolean z, SurfaceControl.Transaction transaction) {
            if (z) {
                cleanup();
            }
        }

        @Override // com.android.wm.shell.bubbles.transitions.BubbleTransitions.BubbleTransition
        public void skip() {
            cleanup();
        }

        @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
        public boolean startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
            if (this.mTransition != iBinder) {
                cleanup();
                return false;
            }
            BubbleLog.d("DraggedBubbleIconToFullscreen.startAnimation()");
            this.mFinishCb = transitionFinishCallback;
            TaskViewTaskController controller = this.mBubble.getTaskView().getController();
            if (controller == null) {
                cleanup();
                return true;
            }
            TransitionInfo.Change changeFindTransitionChange = findTransitionChange(transitionInfo);
            if (changeFindTransitionChange == null) {
                Slog.w(BubbleTransitions.TAG, "Expected a TaskView transition to front but didn't find one, cleaning up the task view");
                controller.setTaskNotFound();
                cleanup();
                return true;
            }
            BubbleTransitions.this.mRepository.remove(controller);
            final SurfaceControl leash = changeFindTransitionChange.getLeash();
            Point point = this.mDropLocation;
            transaction.setPosition(leash, point.x, point.y);
            transaction.setScale(leash, 0.0f, 0.0f);
            transaction.apply();
            final SurfaceControl.Transaction transaction3 = this.mTransactionProvider.get();
            final ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setDuration(250L);
            valueAnimatorOfFloat.addUpdateListener(new Animator.AnimatorUpdateListener() { // from class: com.android.wm.shell.bubbles.transitions.BubbleTransitions.DraggedBubbleIconToFullscreen.1
                @Override // androidx.core.animation.Animator.AnimatorUpdateListener
                public void onAnimationUpdate(Animator animator) {
                    float animatedFraction = valueAnimatorOfFloat.getAnimatedFraction();
                    Point point2 = DraggedBubbleIconToFullscreen.this.mDropLocation;
                    float f = 1.0f - animatedFraction;
                    transaction3.setPosition(leash, point2.x * f, point2.y * f);
                    transaction3.setScale(leash, animatedFraction, animatedFraction);
                    transaction3.apply();
                }
            });
            valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.bubbles.transitions.BubbleTransitions.DraggedBubbleIconToFullscreen.2
                @Override // androidx.core.animation.AnimatorListenerAdapter, androidx.core.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    transaction3.close();
                    DraggedBubbleIconToFullscreen.this.cleanup();
                }

                @Override // androidx.core.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator, boolean z) {
                    onAnimationStart(animator);
                }

                @Override // androidx.core.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator, boolean z) {
                    onAnimationEnd(animator);
                }
            });
            valueAnimatorOfFloat.start(false);
            controller.notifyTaskRemovalStarted(this.mBubble.getTaskView().getTaskInfo());
            BubbleTransitions.this.mTaskViewTransitions.onExternalDone(this.mTransition);
            this.mTransition = null;
            return true;
        }

        public DraggedBubbleIconToFullscreen(BubbleTransitions bubbleTransitions, Bubble bubble, Point point) {
            this(bubble, point, new BubbleTransitions$DraggedBubbleIconToFullscreen$$ExternalSyntheticLambda0());
        }
    }
}
