package com.android.wm.shell.desktopmode;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.app.WindowConfiguration;
import android.content.Context;
import android.graphics.Rect;
import android.os.IBinder;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.view.SurfaceControl;
import android.view.animation.PathInterpolator;
import android.window.DesktopExperienceFlags;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerTransaction;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayImeController;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.animation.WindowAnimator;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.FocusTransitionObserver;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.DesktopModeWindowDecorViewModel;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SpreadBuilder;
import kotlin.jvm.internal.TypeIntrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DesktopImeHandler implements DisplayImeController.ImePositionProcessor, Transitions.TransitionHandler, DesktopModeWindowDecorViewModel.CaptionTouchStatusListener {
    private static final long ANIMATION_DURATION_HIDE_MS = 340;
    private static final long ANIMATION_DURATION_SHOW_MS = 275;
    private static final Companion Companion = new Companion(null);
    private static final PathInterpolator INTERPOLATOR;
    private static final String TAG = "DesktopImeHandler";
    private static final WindowAnimator.BoundsAnimationParams boundsChangeAnimatorDef;
    private final ShellExecutor animExecutor;
    private final Context context;
    private final Optional<DesktopModeWindowDecorViewModel> desktopModeWindowDecorViewModel;
    private final DisplayController displayController;
    private final DisplayImeController displayImeController;
    private final FocusTransitionObserver focusTransitionObserver;
    private IBinder imeTriggeredTransition;
    private boolean isCaptionPressed;
    private final ShellExecutor mainExecutor;
    private final ShellTaskOrganizer shellTaskOrganizer;
    private final Map<Integer, ImeTarget> taskToImeTarget;
    private final Transitions transitions;
    private final DesktopUserRepositories userRepositories;

    static {
        PathInterpolator pathInterpolator = new PathInterpolator(0.4f, 0.0f, 0.2f, 1.0f);
        INTERPOLATOR = pathInterpolator;
        boundsChangeAnimatorDef = new WindowAnimator.BoundsAnimationParams(ANIMATION_DURATION_SHOW_MS, 0.0f, 0.0f, 0.0f, 0.0f, pathInterpolator, null, 94, null);
    }

    public DesktopImeHandler(DesktopUserRepositories desktopUserRepositories, FocusTransitionObserver focusTransitionObserver, ShellTaskOrganizer shellTaskOrganizer, DisplayImeController displayImeController, Optional<DesktopModeWindowDecorViewModel> optional, DisplayController displayController, Transitions transitions, ShellExecutor shellExecutor, ShellExecutor shellExecutor2, Context context, ShellInit shellInit) {
        this.userRepositories = desktopUserRepositories;
        this.focusTransitionObserver = focusTransitionObserver;
        this.shellTaskOrganizer = shellTaskOrganizer;
        this.displayImeController = displayImeController;
        this.desktopModeWindowDecorViewModel = optional;
        this.displayController = displayController;
        this.transitions = transitions;
        this.mainExecutor = shellExecutor;
        this.animExecutor = shellExecutor2;
        this.context = context;
        shellInit.addInitCallback(new Runnable() { // from class: com.android.wm.shell.desktopmode.DesktopImeHandler.1
            @Override // java.lang.Runnable
            public final void run() {
                DesktopImeHandler.this.onInit();
            }
        }, this);
        this.taskToImeTarget = new LinkedHashMap();
    }

    private final Animator createAnimation(TransitionInfo.Change change, SurfaceControl.Transaction transaction, final Function1 function1) {
        SurfaceControl.Transaction transaction2 = new SurfaceControl.Transaction();
        transaction.show(change.getLeash());
        ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
        if ((taskInfo != null ? this.displayController.getDisplayContext(taskInfo.displayId) : null) == null) {
            return null;
        }
        ValueAnimator valueAnimatorCreateBoundsAnimator = WindowAnimator.INSTANCE.createBoundsAnimator(this.context.getResources().getDisplayMetrics(), boundsChangeAnimatorDef, change, transaction2);
        Animator.AnimatorListener animatorListener = new Animator.AnimatorListener() { // from class: com.android.wm.shell.desktopmode.DesktopImeHandler$createAnimation$listener$1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                function1.invoke(animator);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        };
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(valueAnimatorCreateBoundsAnimator);
        animatorSet.addListener(animatorListener);
        return animatorSet;
    }

    private final ActivityManager.RunningTaskInfo getFocusedTask(int i) {
        return this.shellTaskOrganizer.getRunningTaskInfo(this.focusTransitionObserver.getGloballyFocusedTaskId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logD(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strM = FileProvider$$ExternalSyntheticOutline0.m("%s: ", str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, TAG, objArr);
        ProtoLog.d(shellProtoLogGroup, strM, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onInit() {
        if (DesktopExperienceFlags.ENABLE_DESKTOP_IME_BUGFIX.isTrue()) {
            this.displayImeController.addPositionProcessor(this);
            this.desktopModeWindowDecorViewModel.ifPresent(new Consumer() { // from class: com.android.wm.shell.desktopmode.DesktopImeHandler.onInit.1
                @Override // java.util.function.Consumer
                public final void accept(DesktopModeWindowDecorViewModel desktopModeWindowDecorViewModel) {
                    desktopModeWindowDecorViewModel.registerCaptionTouchStatusListener(DesktopImeHandler.this);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startAnimation$lambda$1(DesktopImeHandler desktopImeHandler, final List list, final Transitions.TransitionFinishCallback transitionFinishCallback, final Animator animator) {
        desktopImeHandler.mainExecutor.execute(new Runnable() { // from class: com.android.wm.shell.desktopmode.DesktopImeHandler$startAnimation$onAnimFinish$1$1
            @Override // java.lang.Runnable
            public final void run() {
                list.remove(animator);
                if (list.isEmpty()) {
                    transitionFinishCallback.onTransitionFinished(null);
                }
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean startAnimation$lambda$2(TransitionInfo.Change change) {
        return change.getMode() == 6;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
        return null;
    }

    @Override // com.android.wm.shell.windowdecor.DesktopModeWindowDecorViewModel.CaptionTouchStatusListener
    public void onCaptionPressed() {
        this.isCaptionPressed = true;
    }

    @Override // com.android.wm.shell.windowdecor.DesktopModeWindowDecorViewModel.CaptionTouchStatusListener
    public void onCaptionReleased() {
        this.isCaptionPressed = false;
    }

    @Override // com.android.wm.shell.common.DisplayImeController.ImePositionProcessor
    public int onImeStartPositioning(int i, int i2, int i3, boolean z, boolean z2, SurfaceControl.Transaction transaction) {
        WindowConfiguration windowConfiguration;
        Rect bounds;
        if (this.userRepositories.getCurrent().isAnyDeskActive(i) && !z2) {
            if (!z) {
                final WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
                this.taskToImeTarget.forEach(new BiConsumer() { // from class: com.android.wm.shell.desktopmode.DesktopImeHandler.onImeStartPositioning.1
                    @Override // java.util.function.BiConsumer
                    public final void accept(Integer num, ImeTarget imeTarget) {
                        Rect previousBounds;
                        ActivityManager.RunningTaskInfo runningTaskInfo = DesktopImeHandler.this.shellTaskOrganizer.getRunningTaskInfo(num.intValue());
                        if (runningTaskInfo == null || !Intrinsics.areEqual(runningTaskInfo.configuration.windowConfiguration.getBounds(), imeTarget.getNewBounds()) || (previousBounds = imeTarget.getPreviousBounds()) == null) {
                            return;
                        }
                        DesktopImeHandler.this.logD("Restoring task %d due to IME", num);
                        windowContainerTransaction.setBounds(imeTarget.getTopTask().token, previousBounds);
                    }
                });
                if (!windowContainerTransaction.isEmpty()) {
                    this.transitions.startTransition(6, windowContainerTransaction, this);
                }
                this.taskToImeTarget.clear();
            } else {
                if (this.isCaptionPressed) {
                    logD("Caption is pressed, do not move task with IME", new Object[0]);
                    return 0;
                }
                ActivityManager.RunningTaskInfo focusedTask = getFocusedTask(i);
                if (focusedTask == null || !this.userRepositories.getCurrent().isActiveTask(focusedTask.taskId) || (windowConfiguration = focusedTask.configuration.windowConfiguration) == null || (bounds = windowConfiguration.getBounds()) == null || this.taskToImeTarget.get(Integer.valueOf(focusedTask.taskId)) != null) {
                    return 0;
                }
                ImeTarget imeTarget = new ImeTarget(focusedTask, new Rect(bounds), null, 4, null);
                this.taskToImeTarget.put(Integer.valueOf(focusedTask.taskId), imeTarget);
                int iHeight = bounds.height();
                Rect rect = new Rect();
                DisplayLayout displayLayout = this.displayController.getDisplayLayout(i);
                if (displayLayout == null) {
                    Path$$ExternalSyntheticBUOutline0.m$1("Expected non-null display layout for displayId");
                    return 0;
                }
                displayLayout.getStableBounds(rect);
                if (bounds.bottom <= i3) {
                    return 0;
                }
                int i4 = rect.top;
                if (i3 - i4 > iHeight) {
                    i4 = i3 - iHeight;
                } else {
                    i3 = i4 + iHeight;
                }
                Rect rect2 = new Rect(bounds.left, i4, bounds.right, i3);
                logD("Moving task %d due to IME", Integer.valueOf(imeTarget.getTopTask().taskId));
                this.imeTriggeredTransition = this.transitions.startTransition(6, new WindowContainerTransaction().setBounds(imeTarget.getTopTask().token, rect2), this);
                ImeTarget imeTarget2 = this.taskToImeTarget.get(Integer.valueOf(focusedTask.taskId));
                if (imeTarget2 != null) {
                    imeTarget2.setNewBounds(rect2);
                }
            }
        }
        return 0;
    }

    public final void onTransitionReady(IBinder iBinder, TransitionInfo transitionInfo) {
        if (Intrinsics.areEqual(iBinder, this.imeTriggeredTransition) || this.taskToImeTarget.isEmpty()) {
            return;
        }
        for (TransitionInfo.Change change : transitionInfo.getChanges()) {
            Map<Integer, ImeTarget> map = this.taskToImeTarget;
            ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
            if (map.get(taskInfo != null ? Integer.valueOf(taskInfo.taskId) : null) != null) {
                Map<Integer, ImeTarget> map2 = this.taskToImeTarget;
                ActivityManager.RunningTaskInfo taskInfo2 = change.getTaskInfo();
                TypeIntrinsics.asMutableMap(map2).remove(taskInfo2 != null ? Integer.valueOf(taskInfo2.taskId) : null);
            }
        }
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public boolean startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        ActivityManager.RunningTaskInfo taskInfo;
        transaction.apply();
        final ArrayList arrayList = new ArrayList();
        DesktopImeHandler$$ExternalSyntheticLambda0 desktopImeHandler$$ExternalSyntheticLambda0 = new DesktopImeHandler$$ExternalSyntheticLambda0();
        desktopImeHandler$$ExternalSyntheticLambda0.f$0 = this;
        desktopImeHandler$$ExternalSyntheticLambda0.f$1 = arrayList;
        desktopImeHandler$$ExternalSyntheticLambda0.f$2 = transitionFinishCallback;
        VarHandle.storeStoreFence();
        DesktopImeHandler$$ExternalSyntheticLambda1 desktopImeHandler$$ExternalSyntheticLambda1 = new DesktopImeHandler$$ExternalSyntheticLambda1();
        List changes = transitionInfo.getChanges();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : changes) {
            TransitionInfo.Change change = (TransitionInfo.Change) obj;
            change.getClass();
            if (((Boolean) desktopImeHandler$$ExternalSyntheticLambda1.invoke(change)).booleanValue() && (taskInfo = change.getTaskInfo()) != null) {
                if (this.userRepositories.getCurrent().isActiveTask(taskInfo.taskId)) {
                    arrayList2.add(obj);
                }
            }
        }
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList2.get(i);
            i++;
            TransitionInfo.Change change2 = (TransitionInfo.Change) obj2;
            change2.getClass();
            Animator animatorCreateAnimation = createAnimation(change2, transaction2, desktopImeHandler$$ExternalSyntheticLambda0);
            if (animatorCreateAnimation != null) {
                arrayList3.add(animatorCreateAnimation);
            }
        }
        CollectionsKt__MutableCollectionsKt.addAll(arrayList, arrayList3);
        if (arrayList.isEmpty()) {
            return false;
        }
        this.animExecutor.execute(new Runnable() { // from class: com.android.wm.shell.desktopmode.DesktopImeHandler.startAnimation.3
            @Override // java.lang.Runnable
            public final void run() {
                Iterator<T> it = arrayList.iterator();
                while (it.hasNext()) {
                    ((Animator) it.next()).start();
                }
            }
        });
        return true;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ImeTarget {
        private Rect newBounds;
        private Rect previousBounds;
        private ActivityManager.RunningTaskInfo topTask;

        public /* synthetic */ ImeTarget(ActivityManager.RunningTaskInfo runningTaskInfo, Rect rect, Rect rect2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(runningTaskInfo, (i & 2) != 0 ? null : rect, (i & 4) != 0 ? null : rect2);
        }

        public static /* synthetic */ ImeTarget copy$default(ImeTarget imeTarget, ActivityManager.RunningTaskInfo runningTaskInfo, Rect rect, Rect rect2, int i, Object obj) {
            if ((i & 1) != 0) {
                runningTaskInfo = imeTarget.topTask;
            }
            if ((i & 2) != 0) {
                rect = imeTarget.previousBounds;
            }
            if ((i & 4) != 0) {
                rect2 = imeTarget.newBounds;
            }
            return imeTarget.copy(runningTaskInfo, rect, rect2);
        }

        public final ActivityManager.RunningTaskInfo component1() {
            return this.topTask;
        }

        public final Rect component2() {
            return this.previousBounds;
        }

        public final Rect component3() {
            return this.newBounds;
        }

        public final ImeTarget copy(ActivityManager.RunningTaskInfo runningTaskInfo, Rect rect, Rect rect2) {
            return new ImeTarget(runningTaskInfo, rect, rect2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ImeTarget)) {
                return false;
            }
            ImeTarget imeTarget = (ImeTarget) obj;
            return Intrinsics.areEqual(this.topTask, imeTarget.topTask) && Intrinsics.areEqual(this.previousBounds, imeTarget.previousBounds) && Intrinsics.areEqual(this.newBounds, imeTarget.newBounds);
        }

        public final Rect getNewBounds() {
            return this.newBounds;
        }

        public final Rect getPreviousBounds() {
            return this.previousBounds;
        }

        public final ActivityManager.RunningTaskInfo getTopTask() {
            return this.topTask;
        }

        public int hashCode() {
            int iHashCode = this.topTask.hashCode() * 31;
            Rect rect = this.previousBounds;
            int iHashCode2 = (iHashCode + (rect == null ? 0 : rect.hashCode())) * 31;
            Rect rect2 = this.newBounds;
            return iHashCode2 + (rect2 != null ? rect2.hashCode() : 0);
        }

        public final void setNewBounds(Rect rect) {
            this.newBounds = rect;
        }

        public final void setPreviousBounds(Rect rect) {
            this.previousBounds = rect;
        }

        public final void setTopTask(ActivityManager.RunningTaskInfo runningTaskInfo) {
            this.topTask = runningTaskInfo;
        }

        public String toString() {
            return "ImeTarget(topTask=" + this.topTask + ", previousBounds=" + this.previousBounds + ", newBounds=" + this.newBounds + ")";
        }

        public ImeTarget(ActivityManager.RunningTaskInfo runningTaskInfo, Rect rect, Rect rect2) {
            this.topTask = runningTaskInfo;
            this.previousBounds = rect;
            this.newBounds = rect2;
        }
    }
}
