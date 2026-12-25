package com.android.wm.shell.desktopmode;

import android.animation.Animator;
import android.animation.RectEvaluator;
import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.graphics.Rect;
import android.os.IBinder;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.view.SurfaceControl;
import android.view.animation.DecelerateInterpolator;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerTransaction;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.foundation.ClickableElement$$ExternalSyntheticOutline0;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.desktopmode.data.DesktopRepository;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.OnTaskResizeAnimationListener;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.function.BiConsumer;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SpreadBuilder;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DesktopImmersiveController implements Transitions.TransitionHandler, Transitions.TransitionObserver {
    public static final Companion Companion = new Companion(null);
    public static final long FULL_IMMERSIVE_ANIM_DURATION_MS = 336;
    private static final String TAG = "DesktopImmersive";
    private final DesktopUserRepositories desktopUserRepositories;
    private final DisplayController displayController;
    private OnTaskResizeAnimationListener onTaskResizeAnimationListener;
    private final List<PendingTransition> pendingImmersiveTransitions;
    private final RectEvaluator rectEvaluator;
    private final ShellCommandHandler shellCommandHandler;
    private final ShellTaskOrganizer shellTaskOrganizer;
    private final Function0 transactionSupplier;
    private final Transitions transitions;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @VisibleForTesting
    public final class Direction {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Direction[] $VALUES;
        public static final Direction ENTER = new Direction("ENTER", 0);
        public static final Direction EXIT = new Direction("EXIT", 1);

        private static final /* synthetic */ Direction[] $values() {
            return new Direction[]{ENTER, EXIT};
        }

        static {
            Direction[] directionArr$values = $values();
            $VALUES = directionArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(directionArr$values);
        }

        private Direction(String str, int i) {
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static Direction valueOf(String str) {
            return (Direction) Enum.valueOf(Direction.class, str);
        }

        public static Direction[] values() {
            return (Direction[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ExitReason {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ExitReason[] $VALUES;
        public static final ExitReason APP_NOT_IMMERSIVE = new ExitReason("APP_NOT_IMMERSIVE", 0);
        public static final ExitReason USER_INTERACTION = new ExitReason("USER_INTERACTION", 1);
        public static final ExitReason TASK_LAUNCH = new ExitReason("TASK_LAUNCH", 2);
        public static final ExitReason MINIMIZED = new ExitReason("MINIMIZED", 3);
        public static final ExitReason CLOSED = new ExitReason("CLOSED", 4);

        private static final /* synthetic */ ExitReason[] $values() {
            return new ExitReason[]{APP_NOT_IMMERSIVE, USER_INTERACTION, TASK_LAUNCH, MINIMIZED, CLOSED};
        }

        static {
            ExitReason[] exitReasonArr$values = $values();
            $VALUES = exitReasonArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(exitReasonArr$values);
        }

        private ExitReason(String str, int i) {
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static ExitReason valueOf(String str) {
            return (ExitReason) Enum.valueOf(ExitReason.class, str);
        }

        public static ExitReason[] values() {
            return (ExitReason[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class PendingTransition {
        private final boolean animate;
        private final Direction direction;
        private final int displayId;
        private final int taskId;
        private IBinder transition;

        public PendingTransition(int i, int i2, Direction direction, IBinder iBinder, boolean z) {
            this.taskId = i;
            this.displayId = i2;
            this.direction = direction;
            this.transition = iBinder;
            this.animate = z;
        }

        public static /* synthetic */ PendingTransition copy$default(PendingTransition pendingTransition, int i, int i2, Direction direction, IBinder iBinder, boolean z, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = pendingTransition.taskId;
            }
            if ((i3 & 2) != 0) {
                i2 = pendingTransition.displayId;
            }
            if ((i3 & 4) != 0) {
                direction = pendingTransition.direction;
            }
            if ((i3 & 8) != 0) {
                iBinder = pendingTransition.transition;
            }
            if ((i3 & 16) != 0) {
                z = pendingTransition.animate;
            }
            boolean z2 = z;
            Direction direction2 = direction;
            return pendingTransition.copy(i, i2, direction2, iBinder, z2);
        }

        public final int component1() {
            return this.taskId;
        }

        public final int component2() {
            return this.displayId;
        }

        public final Direction component3() {
            return this.direction;
        }

        public final IBinder component4() {
            return this.transition;
        }

        public final boolean component5() {
            return this.animate;
        }

        public final PendingTransition copy(int i, int i2, Direction direction, IBinder iBinder, boolean z) {
            return new PendingTransition(i, i2, direction, iBinder, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PendingTransition)) {
                return false;
            }
            PendingTransition pendingTransition = (PendingTransition) obj;
            return this.taskId == pendingTransition.taskId && this.displayId == pendingTransition.displayId && this.direction == pendingTransition.direction && Intrinsics.areEqual(this.transition, pendingTransition.transition) && this.animate == pendingTransition.animate;
        }

        public final boolean getAnimate() {
            return this.animate;
        }

        public final Direction getDirection() {
            return this.direction;
        }

        public final int getDisplayId() {
            return this.displayId;
        }

        public final int getTaskId() {
            return this.taskId;
        }

        public final IBinder getTransition() {
            return this.transition;
        }

        public int hashCode() {
            return Boolean.hashCode(this.animate) + ((this.transition.hashCode() + ((this.direction.hashCode() + MonoSpline$$ExternalSyntheticOutline0.m(this.displayId, Integer.hashCode(this.taskId) * 31, 31)) * 31)) * 31);
        }

        public final void setTransition(IBinder iBinder) {
            this.transition = iBinder;
        }

        public String toString() {
            int i = this.taskId;
            int i2 = this.displayId;
            Direction direction = this.direction;
            IBinder iBinder = this.transition;
            boolean z = this.animate;
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("PendingTransition(taskId=", i, i2, ", displayId=", ", direction=");
            sbM.append(direction);
            sbM.append(", transition=");
            sbM.append(iBinder);
            sbM.append(", animate=");
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", sbM, z);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @VisibleForTesting
    public final class TransitionState {
        private final Direction direction;
        private final int displayId;
        private final int taskId;
        private final IBinder transition;

        public TransitionState(IBinder iBinder, int i, int i2, Direction direction) {
            this.transition = iBinder;
            this.displayId = i;
            this.taskId = i2;
            this.direction = direction;
        }

        public static /* synthetic */ TransitionState copy$default(TransitionState transitionState, IBinder iBinder, int i, int i2, Direction direction, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                iBinder = transitionState.transition;
            }
            if ((i3 & 2) != 0) {
                i = transitionState.displayId;
            }
            if ((i3 & 4) != 0) {
                i2 = transitionState.taskId;
            }
            if ((i3 & 8) != 0) {
                direction = transitionState.direction;
            }
            return transitionState.copy(iBinder, i, i2, direction);
        }

        public final IBinder component1() {
            return this.transition;
        }

        public final int component2() {
            return this.displayId;
        }

        public final int component3() {
            return this.taskId;
        }

        public final Direction component4() {
            return this.direction;
        }

        public final TransitionState copy(IBinder iBinder, int i, int i2, Direction direction) {
            return new TransitionState(iBinder, i, i2, direction);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof TransitionState)) {
                return false;
            }
            TransitionState transitionState = (TransitionState) obj;
            return Intrinsics.areEqual(this.transition, transitionState.transition) && this.displayId == transitionState.displayId && this.taskId == transitionState.taskId && this.direction == transitionState.direction;
        }

        public final Direction getDirection() {
            return this.direction;
        }

        public final int getDisplayId() {
            return this.displayId;
        }

        public final int getTaskId() {
            return this.taskId;
        }

        public final IBinder getTransition() {
            return this.transition;
        }

        public int hashCode() {
            return this.direction.hashCode() + MonoSpline$$ExternalSyntheticOutline0.m(this.taskId, MonoSpline$$ExternalSyntheticOutline0.m(this.displayId, this.transition.hashCode() * 31, 31), 31);
        }

        public String toString() {
            return "TransitionState(transition=" + this.transition + ", displayId=" + this.displayId + ", taskId=" + this.taskId + ", direction=" + this.direction + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Direction.values().length];
            try {
                iArr[Direction.EXIT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Direction.ENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public DesktopImmersiveController(ShellInit shellInit, Transitions transitions, DesktopUserRepositories desktopUserRepositories, DisplayController displayController, ShellTaskOrganizer shellTaskOrganizer, ShellCommandHandler shellCommandHandler, Function0 function0) {
        this.transitions = transitions;
        this.desktopUserRepositories = desktopUserRepositories;
        this.displayController = displayController;
        this.shellTaskOrganizer = shellTaskOrganizer;
        this.shellCommandHandler = shellCommandHandler;
        this.transactionSupplier = function0;
        this.pendingImmersiveTransitions = new ArrayList();
        this.rectEvaluator = new RectEvaluator();
        shellInit.addInitCallback(new Runnable() { // from class: com.android.wm.shell.desktopmode.DesktopImmersiveController.2
            @Override // java.lang.Runnable
            public final void run() {
                DesktopImmersiveController.this.onInit();
            }
        }, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SurfaceControl.Transaction _init_$lambda$0() {
        return new SurfaceControl.Transaction();
    }

    private final void addPendingImmersiveTransition(int i, int i2, Direction direction, IBinder iBinder, boolean z) {
        this.pendingImmersiveTransitions.add(new PendingTransition(i, i2, direction, iBinder, z));
    }

    public static /* synthetic */ void addPendingImmersiveTransition$default(DesktopImmersiveController desktopImmersiveController, int i, int i2, Direction direction, IBinder iBinder, boolean z, int i3, Object obj) {
        if ((i3 & 16) != 0) {
            z = true;
        }
        desktopImmersiveController.addPendingImmersiveTransition(i, i2, direction, iBinder, z);
    }

    private final void animateResize(int i, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        Object next;
        logD("animateResize for task#%d", Integer.valueOf(i));
        Iterator it = transitionInfo.getChanges().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            ActivityManager.RunningTaskInfo taskInfo = ((TransitionInfo.Change) next).getTaskInfo();
            if (taskInfo != null && taskInfo.taskId == i) {
                break;
            }
        }
        TransitionInfo.Change change = (TransitionInfo.Change) next;
        if (change != null) {
            animateResizeChange(change, transaction, transaction2, transitionFinishCallback);
            return;
        }
        logD("Did not find change for task#%d to animate", Integer.valueOf(i));
        transaction.apply();
        transitionFinishCallback.onTransitionFinished(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void dump(PrintWriter printWriter, String str) {
        String strM = Bundler$$ExternalSyntheticOutline0.m(str, "  ");
        printWriter.println(str + "DesktopImmersiveController");
        printWriter.println(strM + "pendingImmersiveTransitions=" + this.pendingImmersiveTransitions);
    }

    public static /* synthetic */ ExitResult exitImmersiveIfApplicable$default(DesktopImmersiveController desktopImmersiveController, WindowContainerTransaction windowContainerTransaction, int i, Integer num, ExitReason exitReason, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            num = null;
        }
        return desktopImmersiveController.exitImmersiveIfApplicable(windowContainerTransaction, i, num, exitReason);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit exitImmersiveIfApplicable$lambda$5(DesktopImmersiveController desktopImmersiveController, int i, int i2, IBinder iBinder) {
        desktopImmersiveController.addPendingImmersiveTransition(i, i2, Direction.EXIT, iBinder, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit exitImmersiveIfApplicable$lambda$6(DesktopImmersiveController desktopImmersiveController, ActivityManager.RunningTaskInfo runningTaskInfo, IBinder iBinder) {
        desktopImmersiveController.addPendingImmersiveTransition(runningTaskInfo.taskId, runningTaskInfo.displayId, Direction.EXIT, iBinder, false);
        return Unit.INSTANCE;
    }

    private final Rect getExitDestinationBounds(ActivityManager.RunningTaskInfo runningTaskInfo) {
        DisplayLayout displayLayout = this.displayController.getDisplayLayout(runningTaskInfo.displayId);
        if (displayLayout != null) {
            Rect rectRemoveBoundsBeforeFullImmersive = this.desktopUserRepositories.getCurrent().removeBoundsBeforeFullImmersive(runningTaskInfo.taskId);
            return rectRemoveBoundsBeforeFullImmersive == null ? DesktopModeUtils.calculateInitialBounds$default(displayLayout, runningTaskInfo, 0.0f, 0, null, 28, null) : rectRemoveBoundsBeforeFullImmersive;
        }
        Path$$ExternalSyntheticBUOutline0.m$1(ClickableElement$$ExternalSyntheticOutline0.m(runningTaskInfo.displayId, "Expected non-null display layout for displayId: "));
        return null;
    }

    private final PendingTransition getImmersiveTransition(IBinder iBinder) {
        Object next;
        Iterator<T> it = this.pendingImmersiveTransitions.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((PendingTransition) next).getTransition(), iBinder)) {
                break;
            }
        }
        return (PendingTransition) next;
    }

    private final boolean getInProgress() {
        return !this.pendingImmersiveTransitions.isEmpty();
    }

    @VisibleForTesting
    public static /* synthetic */ void getPendingImmersiveTransitions$annotations() {
    }

    private final TransitionInfo.Change getTaskChange(TransitionInfo transitionInfo, int i) {
        Object next;
        Iterator it = transitionInfo.getChanges().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            ActivityManager.RunningTaskInfo taskInfo = ((TransitionInfo.Change) next).getTaskInfo();
            if (taskInfo != null && taskInfo.taskId == i) {
                break;
            }
        }
        return (TransitionInfo.Change) next;
    }

    private final void logD(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strM = FileProvider$$ExternalSyntheticOutline0.m("%s: ", str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, TAG, objArr);
        ProtoLog.d(shellProtoLogGroup, strM, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    private final void logV(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strM = FileProvider$$ExternalSyntheticOutline0.m("%s: ", str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, TAG, objArr);
        ProtoLog.v(shellProtoLogGroup, strM, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    public final void animateResizeChange(TransitionInfo.Change change, SurfaceControl.Transaction transaction, final SurfaceControl.Transaction transaction2, final Transitions.TransitionFinishCallback transitionFinishCallback) {
        ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
        taskInfo.getClass();
        final int i = taskInfo.taskId;
        final SurfaceControl leash = change.getLeash();
        Rect startAbsBounds = change.getStartAbsBounds();
        final Rect endAbsBounds = change.getEndAbsBounds();
        logD("Animating resize change for task#%d from %s to %s", Integer.valueOf(i), startAbsBounds, endAbsBounds);
        transaction.setPosition(leash, startAbsBounds.left, startAbsBounds.top).setWindowCrop(leash, startAbsBounds.width(), startAbsBounds.height()).show(leash);
        OnTaskResizeAnimationListener onTaskResizeAnimationListener = this.onTaskResizeAnimationListener;
        if (!(onTaskResizeAnimationListener != null ? onTaskResizeAnimationListener.onAnimationStart(i, transaction, startAbsBounds) : false)) {
            transaction.apply();
        }
        final SurfaceControl.Transaction transaction3 = (SurfaceControl.Transaction) this.transactionSupplier.invoke();
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(this.rectEvaluator, startAbsBounds, endAbsBounds);
        valueAnimatorOfObject.setDuration(336L);
        valueAnimatorOfObject.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfObject.addListener(new Animator.AnimatorListener() { // from class: com.android.wm.shell.desktopmode.DesktopImmersiveController$animateResizeChange$lambda$10$$inlined$addListener$default$1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                SurfaceControl.Transaction transaction4 = transaction2;
                SurfaceControl surfaceControl = leash;
                Rect rect = endAbsBounds;
                transaction4.setPosition(surfaceControl, rect.left, rect.top).setWindowCrop(leash, endAbsBounds.width(), endAbsBounds.height()).apply();
                OnTaskResizeAnimationListener onTaskResizeAnimationListener2 = this.getOnTaskResizeAnimationListener();
                if (onTaskResizeAnimationListener2 != null) {
                    onTaskResizeAnimationListener2.onAnimationEnd(i);
                }
                transitionFinishCallback.onTransitionFinished(null);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        });
        valueAnimatorOfObject.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.android.wm.shell.desktopmode.DesktopImmersiveController$animateResizeChange$1$2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                Rect rect = (Rect) valueAnimator.getAnimatedValue();
                transaction3.setPosition(leash, rect.left, rect.top).setWindowCrop(leash, rect.width(), rect.height()).apply();
                OnTaskResizeAnimationListener onTaskResizeAnimationListener2 = this.getOnTaskResizeAnimationListener();
                if (onTaskResizeAnimationListener2 != null ? onTaskResizeAnimationListener2.onBoundsChange(i, transaction3, rect) : false) {
                    return;
                }
                transaction3.apply();
            }
        });
        valueAnimatorOfObject.start();
    }

    public final ExitResult exitImmersiveIfApplicable(WindowContainerTransaction windowContainerTransaction, int i, Integer num, ExitReason exitReason) {
        ActivityManager.RunningTaskInfo runningTaskInfo;
        Integer taskInFullImmersiveState = this.desktopUserRepositories.getCurrent().getTaskInFullImmersiveState(i);
        if (taskInFullImmersiveState == null) {
            return ExitResult.NoExit.INSTANCE;
        }
        int iIntValue = taskInFullImmersiveState.intValue();
        if ((num == null || iIntValue != num.intValue()) && (runningTaskInfo = this.shellTaskOrganizer.getRunningTaskInfo(iIntValue)) != null) {
            logV("Appending immersive exit for task: %d in display: %d for reason: %s", taskInFullImmersiveState, Integer.valueOf(i), exitReason);
            windowContainerTransaction.setBounds(runningTaskInfo.token, getExitDestinationBounds(runningTaskInfo));
            DesktopImmersiveController$$ExternalSyntheticLambda2 desktopImmersiveController$$ExternalSyntheticLambda2 = new DesktopImmersiveController$$ExternalSyntheticLambda2();
            desktopImmersiveController$$ExternalSyntheticLambda2.f$0 = this;
            desktopImmersiveController$$ExternalSyntheticLambda2.f$1 = iIntValue;
            desktopImmersiveController$$ExternalSyntheticLambda2.f$2 = i;
            VarHandle.storeStoreFence();
            return new ExitResult.Exit(iIntValue, desktopImmersiveController$$ExternalSyntheticLambda2);
        }
        return ExitResult.NoExit.INSTANCE;
    }

    public final OnTaskResizeAnimationListener getOnTaskResizeAnimationListener() {
        return this.onTaskResizeAnimationListener;
    }

    public final List<PendingTransition> getPendingImmersiveTransitions() {
        return this.pendingImmersiveTransitions;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
        return null;
    }

    public final boolean isImmersiveChange(IBinder iBinder, TransitionInfo.Change change) {
        ActivityManager.RunningTaskInfo taskInfo;
        List<PendingTransition> list = this.pendingImmersiveTransitions;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        for (PendingTransition pendingTransition : list) {
            if (Intrinsics.areEqual(pendingTransition.getTransition(), iBinder) && (taskInfo = change.getTaskInfo()) != null && pendingTransition.getTaskId() == taskInfo.taskId) {
                return true;
            }
        }
        return false;
    }

    public final void moveTaskToImmersive(ActivityManager.RunningTaskInfo runningTaskInfo) {
        if (!runningTaskInfo.isFreeform()) {
            Path$$ExternalSyntheticBUOutline0.m$1("Task must already be in freeform");
            return;
        }
        if (getInProgress()) {
            logV("Cannot start entry because transition(s) already in progress: %s", this.pendingImmersiveTransitions);
            return;
        }
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        windowContainerTransaction.setBounds(runningTaskInfo.token, new Rect());
        logV("Moving task %d into immersive mode", Integer.valueOf(runningTaskInfo.taskId));
        IBinder iBinderStartTransition = this.transitions.startTransition(6, windowContainerTransaction, this);
        int i = runningTaskInfo.taskId;
        int i2 = runningTaskInfo.displayId;
        Direction direction = Direction.ENTER;
        iBinderStartTransition.getClass();
        addPendingImmersiveTransition$default(this, i, i2, direction, iBinderStartTransition, false, 16, null);
    }

    public final void moveTaskToNonImmersive(ActivityManager.RunningTaskInfo runningTaskInfo, ExitReason exitReason) {
        if (!runningTaskInfo.isFreeform()) {
            Path$$ExternalSyntheticBUOutline0.m$1("Task must already be in freeform");
            return;
        }
        if (getInProgress()) {
            logV("Cannot start exit because transition(s) already in progress: %s", this.pendingImmersiveTransitions);
            return;
        }
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        windowContainerTransaction.setBounds(runningTaskInfo.token, getExitDestinationBounds(runningTaskInfo));
        logV("Moving task %d out of immersive mode, reason: %s", Integer.valueOf(runningTaskInfo.taskId), exitReason);
        IBinder iBinderStartTransition = this.transitions.startTransition(6, windowContainerTransaction, this);
        int i = runningTaskInfo.taskId;
        int i2 = runningTaskInfo.displayId;
        Direction direction = Direction.EXIT;
        iBinderStartTransition.getClass();
        addPendingImmersiveTransition$default(this, i, i2, direction, iBinderStartTransition, false, 16, null);
    }

    public final void onInit() {
        this.shellCommandHandler.addDumpCallback(new BiConsumer() { // from class: com.android.wm.shell.desktopmode.DesktopImmersiveController.onInit.1
            @Override // java.util.function.BiConsumer
            public final void accept(PrintWriter printWriter, String str) {
                DesktopImmersiveController.this.dump(printWriter, str);
            }
        }, this);
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public void onTransitionFinished(IBinder iBinder, boolean z) {
        PendingTransition immersiveTransition = getImmersiveTransition(iBinder);
        if (immersiveTransition != null) {
            logV("Pending exit transition %s for task#%s finished", iBinder, immersiveTransition);
            this.pendingImmersiveTransitions.remove(immersiveTransition);
        }
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public void onTransitionMerged(IBinder iBinder, IBinder iBinder2) {
        Object next;
        Iterator<T> it = this.pendingImmersiveTransitions.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (Intrinsics.areEqual(((PendingTransition) next).getTransition(), iBinder)) {
                    break;
                }
            }
        }
        PendingTransition pendingTransition = (PendingTransition) next;
        if (pendingTransition != null) {
            logV("Pending transition %s for task#%d merged into %s", iBinder, Integer.valueOf(pendingTransition.getTaskId()), iBinder2);
            pendingTransition.setTransition(iBinder2);
        }
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public void onTransitionReady(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        DesktopRepository current = this.desktopUserRepositories.getCurrent();
        PendingTransition immersiveTransition = getImmersiveTransition(iBinder);
        if (immersiveTransition != null) {
            int taskId = immersiveTransition.getTaskId();
            TransitionInfo.Change taskChange = getTaskChange(transitionInfo, taskId);
            if (taskChange == null) {
                logV("Transition for task#%d in %s direction missing immersive change.", Integer.valueOf(taskId), immersiveTransition.getDirection());
                return;
            }
            logV("Immersive transition for task#%d in %s direction verified", Integer.valueOf(taskId), immersiveTransition.getDirection());
            current.setTaskInFullImmersiveState(immersiveTransition.getDisplayId(), taskId, immersiveTransition.getDirection() == Direction.ENTER);
            int i = WhenMappings.$EnumSwitchMapping$0[immersiveTransition.getDirection().ordinal()];
            if (i == 1) {
                current.removeBoundsBeforeFullImmersive(taskId);
            } else {
                if (i != 2) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return;
                }
                current.saveBoundsBeforeFullImmersive(taskId, taskChange.getStartAbsBounds());
            }
        }
        List changes = transitionInfo.getChanges();
        ArrayList arrayList = new ArrayList();
        for (Object obj : changes) {
            if (((TransitionInfo.Change) obj).getTaskInfo() != null) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            ActivityManager.RunningTaskInfo taskInfo = ((TransitionInfo.Change) obj2).getTaskInfo();
            taskInfo.getClass();
            if (current.isTaskInFullImmersiveState(taskInfo.taskId)) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj3 = arrayList2.get(i3);
            i3++;
            TransitionInfo.Change change = (TransitionInfo.Change) obj3;
            if (change.getStartRotation() != change.getEndRotation()) {
                arrayList3.add(obj3);
            }
        }
        int size3 = arrayList3.size();
        int i4 = 0;
        while (i4 < size3) {
            Object obj4 = arrayList3.get(i4);
            i4++;
            TransitionInfo.Change change2 = (TransitionInfo.Change) obj4;
            ActivityManager.RunningTaskInfo taskInfo2 = change2.getTaskInfo();
            taskInfo2.getClass();
            logV("Detected immersive exit due to rotation for task#%d", Integer.valueOf(taskInfo2.taskId));
            ActivityManager.RunningTaskInfo taskInfo3 = change2.getTaskInfo();
            taskInfo3.getClass();
            int i5 = taskInfo3.displayId;
            ActivityManager.RunningTaskInfo taskInfo4 = change2.getTaskInfo();
            taskInfo4.getClass();
            current.setTaskInFullImmersiveState(i5, taskInfo4.taskId, false);
        }
    }

    public final void setOnTaskResizeAnimationListener(OnTaskResizeAnimationListener onTaskResizeAnimationListener) {
        this.onTaskResizeAnimationListener = onTaskResizeAnimationListener;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public boolean startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, final Transitions.TransitionFinishCallback transitionFinishCallback) {
        final PendingTransition immersiveTransition = getImmersiveTransition(iBinder);
        if (immersiveTransition == null || !immersiveTransition.getAnimate()) {
            return false;
        }
        logD("startAnimation transition=%s", iBinder);
        animateResize(immersiveTransition.getTaskId(), transitionInfo, transaction, transaction2, new Transitions.TransitionFinishCallback() { // from class: com.android.wm.shell.desktopmode.DesktopImmersiveController.startAnimation.1
            @Override // com.android.wm.shell.transition.Transitions.TransitionFinishCallback
            public final void onTransitionFinished(WindowContainerTransaction windowContainerTransaction) {
                transitionFinishCallback.onTransitionFinished(null);
                this.getPendingImmersiveTransitions().remove(immersiveTransition);
            }
        });
        return true;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @VisibleForTesting
        public static /* synthetic */ void getFULL_IMMERSIVE_ANIM_DURATION_MS$annotations() {
        }

        private Companion() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class ExitResult {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Exit extends ExitResult {
            private final int exitingTask;
            private final Function1 runOnTransitionStart;

            public Exit(int i, Function1 function1) {
                super(null);
                this.exitingTask = i;
                this.runOnTransitionStart = function1;
            }

            public static /* synthetic */ Exit copy$default(Exit exit, int i, Function1 function1, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    i = exit.exitingTask;
                }
                if ((i2 & 2) != 0) {
                    function1 = exit.runOnTransitionStart;
                }
                return exit.copy(i, function1);
            }

            public final int component1() {
                return this.exitingTask;
            }

            public final Function1 component2() {
                return this.runOnTransitionStart;
            }

            public final Exit copy(int i, Function1 function1) {
                return new Exit(i, function1);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Exit)) {
                    return false;
                }
                Exit exit = (Exit) obj;
                return this.exitingTask == exit.exitingTask && Intrinsics.areEqual(this.runOnTransitionStart, exit.runOnTransitionStart);
            }

            public final int getExitingTask() {
                return this.exitingTask;
            }

            public final Function1 getRunOnTransitionStart() {
                return this.runOnTransitionStart;
            }

            public int hashCode() {
                return this.runOnTransitionStart.hashCode() + (Integer.hashCode(this.exitingTask) * 31);
            }

            public String toString() {
                return "Exit(exitingTask=" + this.exitingTask + ", runOnTransitionStart=" + this.runOnTransitionStart + ")";
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class NoExit extends ExitResult {
            public static final NoExit INSTANCE = new NoExit();

            private NoExit() {
                super(null);
            }

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof NoExit);
            }

            public int hashCode() {
                return 897436376;
            }

            public String toString() {
                return "NoExit";
            }
        }

        public /* synthetic */ ExitResult(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Exit asExit() {
            if (this instanceof Exit) {
                return (Exit) this;
            }
            return null;
        }

        private ExitResult() {
        }
    }

    public DesktopImmersiveController(ShellInit shellInit, Transitions transitions, DesktopUserRepositories desktopUserRepositories, DisplayController displayController, ShellTaskOrganizer shellTaskOrganizer, ShellCommandHandler shellCommandHandler) {
        this(shellInit, transitions, desktopUserRepositories, displayController, shellTaskOrganizer, shellCommandHandler, new DesktopImmersiveController$$ExternalSyntheticLambda0());
    }

    public final void exitImmersiveIfApplicable(IBinder iBinder, WindowContainerTransaction windowContainerTransaction, int i, ExitReason exitReason) {
        Function1 runOnTransitionStart;
        ExitResult.Exit exitAsExit = exitImmersiveIfApplicable(windowContainerTransaction, i, (Integer) null, exitReason).asExit();
        if (exitAsExit == null || (runOnTransitionStart = exitAsExit.getRunOnTransitionStart()) == null) {
            return;
        }
        runOnTransitionStart.invoke(iBinder);
    }

    public final ExitResult exitImmersiveIfApplicable(WindowContainerTransaction windowContainerTransaction, ActivityManager.RunningTaskInfo runningTaskInfo, ExitReason exitReason) {
        if (this.desktopUserRepositories.getCurrent().isTaskInFullImmersiveState(runningTaskInfo.taskId)) {
            windowContainerTransaction.setBounds(runningTaskInfo.token, getExitDestinationBounds(runningTaskInfo));
            logV("Appending immersive exit for task: %d for reason: %s", Integer.valueOf(runningTaskInfo.taskId), exitReason);
            int i = runningTaskInfo.taskId;
            DesktopImmersiveController$$ExternalSyntheticLambda1 desktopImmersiveController$$ExternalSyntheticLambda1 = new DesktopImmersiveController$$ExternalSyntheticLambda1();
            desktopImmersiveController$$ExternalSyntheticLambda1.f$0 = this;
            desktopImmersiveController$$ExternalSyntheticLambda1.f$1 = runningTaskInfo;
            VarHandle.storeStoreFence();
            return new ExitResult.Exit(i, desktopImmersiveController$$ExternalSyntheticLambda1);
        }
        return ExitResult.NoExit.INSTANCE;
    }
}
