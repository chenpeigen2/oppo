package com.android.wm.shell.desktopmode;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.RectEvaluator;
import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.IBinder;
import android.os.SystemClock;
import android.os.UserHandle;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.view.Choreographer;
import android.view.SurfaceControl;
import android.window.DesktopExperienceFlags;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.car.app.model.TimerSpan$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.core.provider.FontRequest$$ExternalSyntheticOutline0;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.internal.protolog.ProtoLog;
import com.android.internal.util.LatencyTracker;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.android.systemui.animation.DefaultTransitionHelper$$ExternalSyntheticOutline0;
import com.android.systemui.recordissue.IssueRecordingState;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.wm.shell.bubbles.BubbleController;
import com.android.wm.shell.bubbles.transitions.BubbleTransitions;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler;
import com.android.wm.shell.desktopmode.multidesks.DesksOrganizer;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.TransitionUtil;
import com.android.wm.shell.shared.animation.Interpolators;
import com.android.wm.shell.shared.bubbles.BubbleFlagHelper;
import com.android.wm.shell.shared.desktopmode.DesktopConfig;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.shared.split.SplitScreenConstants;
import com.android.wm.shell.splitscreen.SplitScreenController;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.MoveToDesktopAnimator;
import com.android.wm.shell.windowdecor.OnTaskResizeAnimationListener;
import com.coe.expr.Expressions$28$$ExternalSyntheticBUOutline0;
import com.heytap.accessory.constant.FastPairConstants;
import com.oplus.transition.OplusAnimationController;
import com.oplus.transition.ShellContinuousTransitionController;
import com.oplus.zoom.common.zoomparameter.SmallScreenZoomParameter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.function.Supplier;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SpreadBuilder;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class DragToDesktopTransitionHandler implements Transitions.TransitionHandler {
    public static final Companion Companion = new Companion(null);
    public static final long DRAG_TO_DESKTOP_FINISH_ANIM_DURATION_MS = 336;
    private static final String TAG = "DragToDesktopTransitionHandler";
    private final Optional<BubbleController> bubbleController;
    private final Context context;
    private final DesksOrganizer desksOrganizer;
    private final DesktopConfig desktopConfig;
    private final DesktopState desktopState;
    private final DesktopUserRepositories desktopUserRepositories;
    private final DisplayController displayController;
    private DragToDesktopStateListener dragToDesktopStateListener;
    private final InteractionJankMonitor interactionJankMonitor;
    public OnTaskResizeAnimationListener onTaskResizeAnimationListener;
    private final RectEvaluator rectEvaluator;
    private SplitScreenController splitScreenController;
    private final RootTaskDisplayAreaOrganizer taskDisplayAreaOrganizer;
    private final Supplier<SurfaceControl.Transaction> transactionSupplier;
    private TransitionState transitionState;
    private final Transitions transitions;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class CancelState {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ CancelState[] $VALUES;
        public static final CancelState NO_CANCEL = new CancelState("NO_CANCEL", 0);
        public static final CancelState STANDARD_CANCEL = new CancelState("STANDARD_CANCEL", 1);
        public static final CancelState CANCEL_SPLIT_TO_FULLSCREEN = new CancelState("CANCEL_SPLIT_TO_FULLSCREEN", 2);
        public static final CancelState CANCEL_SPLIT_LEFT = new CancelState("CANCEL_SPLIT_LEFT", 3);
        public static final CancelState CANCEL_SPLIT_RIGHT = new CancelState("CANCEL_SPLIT_RIGHT", 4);
        public static final CancelState CANCEL_BUBBLE_LEFT = new CancelState("CANCEL_BUBBLE_LEFT", 5);
        public static final CancelState CANCEL_BUBBLE_RIGHT = new CancelState("CANCEL_BUBBLE_RIGHT", 6);

        private static final /* synthetic */ CancelState[] $values() {
            return new CancelState[]{NO_CANCEL, STANDARD_CANCEL, CANCEL_SPLIT_TO_FULLSCREEN, CANCEL_SPLIT_LEFT, CANCEL_SPLIT_RIGHT, CANCEL_BUBBLE_LEFT, CANCEL_BUBBLE_RIGHT};
        }

        static {
            CancelState[] cancelStateArr$values = $values();
            $VALUES = cancelStateArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(cancelStateArr$values);
        }

        private CancelState(String str, int i) {
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static CancelState valueOf(String str) {
            return (CancelState) Enum.valueOf(CancelState.class, str);
        }

        public static CancelState[] values() {
            return (CancelState[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class DragToDesktopLayers {
        private final int dragLayer;
        private final int topAppLayer;
        private final int topHomeLayer;
        private final int topWallpaperLayer;

        public DragToDesktopLayers(int i, int i2, int i3, int i4) {
            this.topAppLayer = i;
            this.topHomeLayer = i2;
            this.topWallpaperLayer = i3;
            this.dragLayer = i4;
        }

        public static /* synthetic */ DragToDesktopLayers copy$default(DragToDesktopLayers dragToDesktopLayers, int i, int i2, int i3, int i4, int i5, Object obj) {
            if ((i5 & 1) != 0) {
                i = dragToDesktopLayers.topAppLayer;
            }
            if ((i5 & 2) != 0) {
                i2 = dragToDesktopLayers.topHomeLayer;
            }
            if ((i5 & 4) != 0) {
                i3 = dragToDesktopLayers.topWallpaperLayer;
            }
            if ((i5 & 8) != 0) {
                i4 = dragToDesktopLayers.dragLayer;
            }
            return dragToDesktopLayers.copy(i, i2, i3, i4);
        }

        public final int component1() {
            return this.topAppLayer;
        }

        public final int component2() {
            return this.topHomeLayer;
        }

        public final int component3() {
            return this.topWallpaperLayer;
        }

        public final int component4() {
            return this.dragLayer;
        }

        public final DragToDesktopLayers copy(int i, int i2, int i3, int i4) {
            return new DragToDesktopLayers(i, i2, i3, i4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DragToDesktopLayers)) {
                return false;
            }
            DragToDesktopLayers dragToDesktopLayers = (DragToDesktopLayers) obj;
            return this.topAppLayer == dragToDesktopLayers.topAppLayer && this.topHomeLayer == dragToDesktopLayers.topHomeLayer && this.topWallpaperLayer == dragToDesktopLayers.topWallpaperLayer && this.dragLayer == dragToDesktopLayers.dragLayer;
        }

        public final int getDragLayer() {
            return this.dragLayer;
        }

        public final int getTopAppLayer() {
            return this.topAppLayer;
        }

        public final int getTopHomeLayer() {
            return this.topHomeLayer;
        }

        public final int getTopWallpaperLayer() {
            return this.topWallpaperLayer;
        }

        public int hashCode() {
            return Integer.hashCode(this.dragLayer) + MonoSpline$$ExternalSyntheticOutline0.m(this.topWallpaperLayer, MonoSpline$$ExternalSyntheticOutline0.m(this.topHomeLayer, Integer.hashCode(this.topAppLayer) * 31, 31), 31);
        }

        public String toString() {
            return TimerSpan$$ExternalSyntheticOutline0.m(this.topWallpaperLayer, this.dragLayer, ", dragLayer=", ")", FloatList$$ExternalSyntheticOutline0.m("DragToDesktopLayers(topAppLayer=", this.topAppLayer, this.topHomeLayer, ", topHomeLayer=", ", topWallpaperLayer="));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public interface DragToDesktopStateListener {
        void onCancelToDesktopAnimationEnd();

        void onCommitToDesktopAnimationStart();

        void onTransitionInterrupted();
    }

    private DragToDesktopTransitionHandler(Context context, Transitions transitions, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, DesksOrganizer desksOrganizer, DesktopUserRepositories desktopUserRepositories, InteractionJankMonitor interactionJankMonitor, Optional<BubbleController> optional, Supplier<SurfaceControl.Transaction> supplier, DesktopState desktopState, DesktopConfig desktopConfig, DisplayController displayController) {
        this.context = context;
        this.transitions = transitions;
        this.taskDisplayAreaOrganizer = rootTaskDisplayAreaOrganizer;
        this.desksOrganizer = desksOrganizer;
        this.desktopUserRepositories = desktopUserRepositories;
        this.interactionJankMonitor = interactionJankMonitor;
        this.bubbleController = optional;
        this.transactionSupplier = supplier;
        this.desktopState = desktopState;
        this.desktopConfig = desktopConfig;
        this.displayController = displayController;
        this.rectEvaluator = new RectEvaluator(new Rect());
    }

    private final void attachIndicatorToTransitionRoot(TransitionState transitionState, TransitionInfo transitionInfo, ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl.Transaction transaction) {
        TransitionInfo.Root root = transitionInfo.getRoot(transitionInfo.findRootIndex(runningTaskInfo.displayId));
        DesktopModeVisualIndicator visualIndicator = transitionState.getVisualIndicator();
        if (visualIndicator != null) {
            visualIndicator.reparentLeash(transaction, root.getLeash());
            visualIndicator.fadeInIndicator();
        }
    }

    private final DragToDesktopLayers calculateStartDragLayersWithoutDesktop(TransitionInfo transitionInfo) {
        return new DragToDesktopLayers(-1, (transitionInfo.getChanges().size() * 2) - 1, DefaultTransitionHelper$$ExternalSyntheticOutline0.m(transitionInfo, 1), transitionInfo.getChanges().size() * 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit cancelDragToDesktopTransition$lambda$2(TransitionState transitionState, DragToDesktopTransitionHandler dragToDesktopTransitionHandler) {
        ActivityManager.RunningTaskInfo taskInfo;
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        TransitionInfo.Change draggedTaskChange = transitionState.getDraggedTaskChange();
        if (draggedTaskChange == null || (taskInfo = draggedTaskChange.getTaskInfo()) == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("Expected non-null taskInfo");
            return null;
        }
        windowContainerTransaction.setDoNotPip(taskInfo.token);
        Transitions.TransitionFinishCallback startTransitionFinishCb = transitionState.getStartTransitionFinishCb();
        if (startTransitionFinishCb != null) {
            startTransitionFinishCb.onTransitionFinished(windowContainerTransaction);
        }
        dragToDesktopTransitionHandler.clearState();
        return Unit.INSTANCE;
    }

    private final ValueAnimator createInterruptAlphaAnimator(final SurfaceControl.Transaction transaction, final SurfaceControl surfaceControl, boolean z) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(z ? 0.0f : 1.0f, z ? 1.0f : 0.0f);
        transaction.show(surfaceControl);
        valueAnimatorOfFloat.setDuration(336L);
        valueAnimatorOfFloat.setInterpolator(Interpolators.LINEAR);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler$createInterruptAlphaAnimator$1$1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                transaction.setAlpha(surfaceControl, ((Float) valueAnimator.getAnimatedValue()).floatValue()).setFrameTimeline(Choreographer.getInstance().getVsyncId()).apply();
            }
        });
        return valueAnimatorOfFloat;
    }

    private final void createInterruptToHomeAnimator(SurfaceControl.Transaction transaction, TransitionState transitionState, final Runnable runnable) {
        SurfaceControl leash;
        SurfaceControl leash2;
        TransitionInfo.Change homeChange = transitionState.getHomeChange();
        if (homeChange == null || (leash = homeChange.getLeash()) == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("Expected home leash to be non-null");
            return;
        }
        TransitionInfo.Change draggedTaskChange = transitionState.getDraggedTaskChange();
        if (draggedTaskChange == null || (leash2 = draggedTaskChange.getLeash()) == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("Expected dragged leash to be non-null");
            return;
        }
        ValueAnimator valueAnimatorCreateInterruptAlphaAnimator = createInterruptAlphaAnimator(transaction, leash, true);
        ValueAnimator valueAnimatorCreateInterruptAlphaAnimator2 = createInterruptAlphaAnimator(transaction, leash2, false);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(valueAnimatorCreateInterruptAlphaAnimator, valueAnimatorCreateInterruptAlphaAnimator2);
        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.createInterruptToHomeAnimator.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                runnable.run();
            }
        });
        animatorSet.start();
    }

    private final Rect getAnimatedTaskBounds() {
        ActivityManager.RunningTaskInfo taskInfo;
        TransitionState transitionStateRequireTransitionState = requireTransitionState();
        TransitionInfo.Change draggedTaskChange = transitionStateRequireTransitionState.getDraggedTaskChange();
        if (draggedTaskChange == null || (taskInfo = draggedTaskChange.getTaskInfo()) == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("Expected non-null taskInfo");
            return null;
        }
        Rect rect = new Rect(taskInfo.configuration.windowConfiguration.getBounds());
        float scale = transitionStateRequireTransitionState.getDragAnimator().getScale();
        float fWidth = rect.width() * scale;
        float fHeight = rect.height() * scale;
        PointF pointF = new PointF(transitionStateRequireTransitionState.getDragAnimator().getPosition());
        float f = pointF.x;
        float f2 = pointF.y;
        return new Rect((int) f, (int) f2, (int) (f + fWidth), (int) (f2 + fHeight));
    }

    private final Integer getOtherSplitTask(int i) {
        SplitScreenController splitScreenController = this.splitScreenController;
        if (splitScreenController == null) {
            splitScreenController = null;
        }
        int splitPosition = splitScreenController.getSplitPosition(i);
        if (splitPosition == -1) {
            return null;
        }
        int i2 = splitPosition == 1 ? 0 : 1;
        SplitScreenController splitScreenController2 = this.splitScreenController;
        if (splitScreenController2 == null) {
            splitScreenController2 = null;
        }
        ActivityManager.RunningTaskInfo taskInfo = splitScreenController2.getTaskInfo(i2);
        if (taskInfo != null) {
            return Integer.valueOf(taskInfo.taskId);
        }
        return null;
    }

    private final boolean handleCancelOrExitAfterInterrupt(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback, TransitionState transitionState) {
        boolean z = transitionInfo.getType() == 1111 && Intrinsics.areEqual(iBinder, transitionState.getCancelTransitionToken());
        boolean z2 = transitionInfo.getType() == 1110 && Intrinsics.areEqual(iBinder, transitionState.getEndTransitionToken());
        if (!z && !z2) {
            return false;
        }
        if (!transitionState.getStartInterrupted()) {
            logW("Not interrupted, but received startAnimation for cancel/end drag.isCancel=%b, isEnd=%b", Boolean.valueOf(z), Boolean.valueOf(z2));
            return false;
        }
        logV("startAnimation: interrupted -> isCancel=%b, isEnd=%b", Boolean.valueOf(z), Boolean.valueOf(z2));
        if (z2) {
            setupEndDragToDesktop(transitionInfo, transaction, transaction2);
            animateEndDragToDesktop(transaction, transitionFinishCallback);
        } else {
            for (TransitionInfo.Change change : transitionInfo.getChanges()) {
                transaction.show(change.getLeash());
                transaction2.show(change.getLeash());
            }
        }
        transaction.apply();
        transitionFinishCallback.onTransitionFinished(null);
        clearState();
        return true;
    }

    private final void interruptStartTransition(final TransitionState transitionState) {
        if (isCancelOrEndTransitionRequested(transitionState)) {
            logV("interruptStartTransition, bookend requested -> finish start transition", new Object[0]);
            Transitions.TransitionFinishCallback startTransitionFinishCb = transitionState.getStartTransitionFinishCb();
            if (startTransitionFinishCb != null) {
                startTransitionFinishCb.onTransitionFinished(null);
            }
            transitionState.getDragAnimator().cancelAnimator();
        } else {
            logV("interruptStartTransition, bookend not requested -> animate to Home", new Object[0]);
            transitionState.getDragAnimator().cancelAnimator();
            Runnable dragCancelCallback = transitionState.getDragCancelCallback();
            if (dragCancelCallback != null) {
                dragCancelCallback.run();
            }
            createInterruptToHomeAnimator(this.transactionSupplier.get(), transitionState, new Runnable() { // from class: com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.interruptStartTransition.1
                @Override // java.lang.Runnable
                public final void run() {
                    Transitions.TransitionFinishCallback startTransitionFinishCb2 = transitionState.getStartTransitionFinishCb();
                    if (startTransitionFinishCb2 != null) {
                        startTransitionFinishCb2.onTransitionFinished(null);
                    }
                    this.clearState();
                }
            });
        }
        Animator activeCancelAnimation = transitionState.getActiveCancelAnimation();
        if (activeCancelAnimation != null) {
            activeCancelAnimation.removeAllListeners();
        }
        Animator activeCancelAnimation2 = transitionState.getActiveCancelAnimation();
        if (activeCancelAnimation2 != null) {
            activeCancelAnimation2.cancel();
        }
        transitionState.setActiveCancelAnimation(null);
        transitionState.setStartInterrupted(true);
        DragToDesktopStateListener dragToDesktopStateListener = this.dragToDesktopStateListener;
        if (dragToDesktopStateListener != null) {
            dragToDesktopStateListener.onTransitionInterrupted();
        }
        this.interactionJankMonitor.cancel(107);
        this.interactionJankMonitor.cancel(116);
        LatencyTracker.getInstance(this.context).onActionCancel(30);
    }

    private final boolean isCancelOrEndTransitionRequested(TransitionState transitionState) {
        return (transitionState.getCancelTransitionToken() == null && transitionState.getEndTransitionToken() == null) ? false : true;
    }

    private final boolean isSplitTask(int i) {
        SplitScreenController splitScreenController = this.splitScreenController;
        if (splitScreenController == null) {
            splitScreenController = null;
        }
        return splitScreenController.isTaskInSplitScreen(i);
    }

    private final void logV(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strM = FileProvider$$ExternalSyntheticOutline0.m("%s: ", str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, TAG, objArr);
        ProtoLog.v(shellProtoLogGroup, strM, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    private final void logW(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strM = FileProvider$$ExternalSyntheticOutline0.m("%s: ", str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, TAG, objArr);
        ProtoLog.w(shellProtoLogGroup, strM, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    private final void requestBubble(ActivityManager.RunningTaskInfo runningTaskInfo, boolean z, float f, float f2, PointF pointF) {
        this.bubbleController.orElseThrow(new Supplier() { // from class: com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler$requestBubble$controller$1
            @Override // java.util.function.Supplier
            public final IllegalStateException get() {
                return new IllegalStateException("BubbleController not set");
            }
        }).expandStackAndSelectBubble(runningTaskInfo, new BubbleTransitions.DragData(z, f, f2, pointF));
    }

    public static /* synthetic */ void requestBubble$default(DragToDesktopTransitionHandler dragToDesktopTransitionHandler, ActivityManager.RunningTaskInfo runningTaskInfo, boolean z, float f, float f2, PointF pointF, int i, Object obj) {
        if (obj != null) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("Super calls with default arguments not supported in this target, function: requestBubble");
            return;
        }
        if ((i & 4) != 0) {
            f = 1.0f;
        }
        float f3 = f;
        float f4 = (i & 8) != 0 ? 0.0f : f2;
        if ((i & 16) != 0) {
            pointF = new PointF(0.0f, 0.0f);
        }
        dragToDesktopTransitionHandler.requestBubble(runningTaskInfo, z, f3, f4, pointF);
    }

    private final void requestBubbleFromScaledTask(boolean z) {
        ActivityManager.RunningTaskInfo taskInfo;
        TransitionState transitionStateRequireTransitionState = requireTransitionState();
        TransitionInfo.Change draggedTaskChange = transitionStateRequireTransitionState.getDraggedTaskChange();
        if (draggedTaskChange == null || (taskInfo = draggedTaskChange.getTaskInfo()) == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("Expected non-null taskInfo");
            return;
        }
        PointF pointF = new PointF(transitionStateRequireTransitionState.getDragAnimator().getPosition());
        float scale = transitionStateRequireTransitionState.getDragAnimator().getScale();
        float cornerRadius = transitionStateRequireTransitionState.getDragAnimator().getCornerRadius();
        transitionStateRequireTransitionState.getDragAnimator().cancelAnimator();
        requestBubble(taskInfo, z, scale, cornerRadius, pointF);
    }

    private final boolean requestSplitFromScaledTask(@SplitScreenConstants.SplitPosition int i, boolean z) {
        ActivityManager.RunningTaskInfo taskInfo;
        TransitionState transitionStateRequireTransitionState = requireTransitionState();
        TransitionInfo.Change draggedTaskChange = transitionStateRequireTransitionState.getDraggedTaskChange();
        if (draggedTaskChange == null || (taskInfo = draggedTaskChange.getTaskInfo()) == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("Expected non-null taskInfo");
            return false;
        }
        Rect animatedTaskBounds = getAnimatedTaskBounds();
        transitionStateRequireTransitionState.getDragAnimator().cancelAnimator();
        return requestSplitSelect(taskInfo, i, animatedTaskBounds, z);
    }

    private final boolean requestSplitSelect(ActivityManager.RunningTaskInfo runningTaskInfo, @SplitScreenConstants.SplitPosition int i, Rect rect, boolean z) {
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        if (this.desktopConfig.useDesktopOverrideDensity()) {
            windowContainerTransaction.setDensityDpi(runningTaskInfo.token, this.context.getResources().getDisplayMetrics().densityDpi);
        }
        boolean z2 = !z;
        boolean z3 = (z || windowContainerTransaction.isEmpty()) ? false : true;
        if (z && !windowContainerTransaction.isEmpty()) {
            this.transitions.startTransition(6, windowContainerTransaction, null);
        }
        SplitScreenController splitScreenController = this.splitScreenController;
        return (splitScreenController == null ? null : splitScreenController).requestEnterSplitSelect(runningTaskInfo, i, rect, z2, z3 ? windowContainerTransaction : null);
    }

    public static /* synthetic */ boolean requestSplitSelect$default(DragToDesktopTransitionHandler dragToDesktopTransitionHandler, ActivityManager.RunningTaskInfo runningTaskInfo, int i, Rect rect, boolean z, int i2, Object obj) {
        if (obj != null) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("Super calls with default arguments not supported in this target, function: requestSplitSelect");
            return false;
        }
        if ((i2 & 4) != 0) {
            rect = new Rect(runningTaskInfo.configuration.windowConfiguration.getBounds());
        }
        return dragToDesktopTransitionHandler.requestSplitSelect(runningTaskInfo, i, rect, z);
    }

    private final void restoreWindowOrder(WindowContainerTransaction windowContainerTransaction, TransitionState transitionState) {
        WindowContainerToken container;
        WindowContainerToken container2;
        if (transitionState instanceof TransitionState.FromFullscreen) {
            List<TransitionInfo.Change> otherRootChanges = ((TransitionState.FromFullscreen) transitionState).getOtherRootChanges();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = otherRootChanges.iterator();
            while (it.hasNext()) {
                WindowContainerToken container3 = ((TransitionInfo.Change) it.next()).getContainer();
                if (container3 != null) {
                    arrayList.add(container3);
                }
            }
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                windowContainerTransaction.reorder((WindowContainerToken) obj, true);
            }
        }
        TransitionInfo.Change draggedTaskChange = transitionState.getDraggedTaskChange();
        if (draggedTaskChange == null || (container = draggedTaskChange.getContainer()) == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("Dragged task should be non-null before cancelling");
            return;
        }
        windowContainerTransaction.reorder(container, true);
        TransitionInfo.Change homeChange = transitionState.getHomeChange();
        if (homeChange == null || (container2 = homeChange.getContainer()) == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("Home task should be non-null before cancelling");
        } else {
            windowContainerTransaction.restoreTransientOrder(container2);
        }
    }

    public static /* synthetic */ void restoreWindowOrder$default(DragToDesktopTransitionHandler dragToDesktopTransitionHandler, WindowContainerTransaction windowContainerTransaction, TransitionState transitionState, int i, Object obj) {
        if (obj != null) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("Super calls with default arguments not supported in this target, function: restoreWindowOrder");
            return;
        }
        if ((i & 2) != 0) {
            transitionState = dragToDesktopTransitionHandler.requireTransitionState();
        }
        dragToDesktopTransitionHandler.restoreWindowOrder(windowContainerTransaction, transitionState);
    }

    private final Animator startCancelAnimation() {
        final TransitionState transitionStateRequireTransitionState = requireTransitionState();
        MoveToDesktopAnimator dragAnimator = transitionStateRequireTransitionState.getDragAnimator();
        TransitionInfo.Change draggedTaskChange = transitionStateRequireTransitionState.getDraggedTaskChange();
        if (draggedTaskChange == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("Expected non-null task change");
            return null;
        }
        final SurfaceControl leash = draggedTaskChange.getLeash();
        dragAnimator.cancelAnimator();
        final float f = dragAnimator.getPosition().x;
        final float f2 = dragAnimator.getPosition().y;
        final float f3 = draggedTaskChange.getEndAbsBounds().left - f;
        final float f4 = draggedTaskChange.getEndAbsBounds().top - f2;
        final SurfaceControl.Transaction transaction = this.transactionSupplier.get();
        ValueAnimator duration = ValueAnimator.ofFloat(0.4f, 1.0f).setDuration(336L);
        duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler$startCancelAnimation$1$1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float animatedFraction = valueAnimator.getAnimatedFraction();
                float f5 = (f3 * animatedFraction) + f;
                float f6 = (f4 * animatedFraction) + f2;
                SurfaceControl.Transaction transaction2 = transaction;
                SurfaceControl surfaceControl = leash;
                transaction2.setPosition(surfaceControl, f5, f6);
                transaction2.setScale(surfaceControl, fFloatValue, fFloatValue);
                transaction2.show(surfaceControl);
                transaction2.apply();
            }
        });
        duration.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler$startCancelAnimation$1$2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                transitionStateRequireTransitionState.setActiveCancelAnimation(null);
                DragToDesktopTransitionHandler.DragToDesktopStateListener dragToDesktopStateListener = this.getDragToDesktopStateListener();
                if (dragToDesktopStateListener != null) {
                    dragToDesktopStateListener.onCancelToDesktopAnimationEnd();
                }
                this.startCancelDragToDesktopTransition();
            }
        });
        duration.start();
        return duration;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startCancelDragToDesktopTransition() {
        TransitionState transitionStateRequireTransitionState = requireTransitionState();
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        restoreWindowOrder(windowContainerTransaction, transitionStateRequireTransitionState);
        transitionStateRequireTransitionState.setCancelTransitionToken(this.transitions.startTransition(DesktopModeTransitionTypes.TRANSIT_DESKTOP_MODE_CANCEL_DRAG_TO_DESKTOP, windowContainerTransaction, this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startCancelSplitToFullscreenTransition() {
        TransitionState transitionStateRequireTransitionState = requireTransitionState();
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        SplitScreenController splitScreenController = this.splitScreenController;
        SplitScreenController splitScreenController2 = splitScreenController == null ? null : splitScreenController;
        if (splitScreenController == null) {
            splitScreenController = null;
        }
        splitScreenController2.prepareExitSplitScreen(windowContainerTransaction, splitScreenController.getStageOfTask(getDraggingTaskId()), 15);
        restoreWindowOrder(windowContainerTransaction, transitionStateRequireTransitionState);
        transitionStateRequireTransitionState.setCancelTransitionToken(this.transitions.startTransition(DesktopModeTransitionTypes.TRANSIT_DESKTOP_MODE_CANCEL_DRAG_TO_DESKTOP, windowContainerTransaction, this));
    }

    private final Animator startSplitToFullscreenAnimation() {
        final TransitionState transitionStateRequireTransitionState = requireTransitionState();
        MoveToDesktopAnimator dragAnimator = transitionStateRequireTransitionState.getDragAnimator();
        TransitionInfo.Change draggedTaskChange = transitionStateRequireTransitionState.getDraggedTaskChange();
        if (draggedTaskChange == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("Expected non-null task change");
            return null;
        }
        SurfaceControl leash = draggedTaskChange.getLeash();
        dragAnimator.cancelAnimator();
        int i = (int) dragAnimator.getPosition().x;
        int i2 = (int) dragAnimator.getPosition().y;
        final SurfaceControl.Transaction transaction = this.transactionSupplier.get();
        Context displayContext = this.displayController.getDisplayContext(draggedTaskChange.getEndDisplayId());
        if (displayContext == null) {
            displayContext = this.context;
        }
        int i3 = displayContext.getResources().getDisplayMetrics().widthPixels;
        int i4 = displayContext.getResources().getDisplayMetrics().heightPixels;
        Rect rect = new Rect(i, i2, ((int) (draggedTaskChange.getStartAbsBounds().width() * 0.4f)) + i, ((int) (draggedTaskChange.getStartAbsBounds().height() * 0.4f)) + i2);
        Rect rect2 = new Rect(0, 0, i3, i4);
        transaction.setScale(leash, 1.0f, 1.0f);
        getOnTaskResizeAnimationListener().onAnimationStart(transitionStateRequireTransitionState.getDraggedTaskId(), transaction, rect);
        ValueAnimator duration = ValueAnimator.ofObject(this.rectEvaluator, rect, rect2).setDuration(336L);
        duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler$startSplitToFullscreenAnimation$1$1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.this$0.getOnTaskResizeAnimationListener().onBoundsChange(transitionStateRequireTransitionState.getDraggedTaskId(), transaction, (Rect) valueAnimator.getAnimatedValue());
            }
        });
        duration.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler$startSplitToFullscreenAnimation$1$2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                transitionStateRequireTransitionState.setActiveCancelAnimation(null);
                DragToDesktopTransitionHandler.DragToDesktopStateListener dragToDesktopStateListener = this.getDragToDesktopStateListener();
                if (dragToDesktopStateListener != null) {
                    dragToDesktopStateListener.onCancelToDesktopAnimationEnd();
                }
                this.startCancelSplitToFullscreenTransition();
            }
        });
        duration.start();
        return duration;
    }

    public abstract void animateEndDragToDesktop(SurfaceControl.Transaction transaction, Transitions.TransitionFinishCallback transitionFinishCallback);

    public final DragToDesktopLayers calculateStartDragLayers(TransitionInfo transitionInfo) {
        return (!BubbleFlagHelper.enableBubbleToFullscreen() || this.desktopState.isDesktopModeSupportedOnDisplay(transitionInfo.getRoot(0).getDisplayId())) ? calculateStartDragLayersWithDesktop(transitionInfo) : calculateStartDragLayersWithoutDesktop(transitionInfo);
    }

    public abstract DragToDesktopLayers calculateStartDragLayersWithDesktop(TransitionInfo transitionInfo);

    public final void cancelDragToDesktopTransition(CancelState cancelState) {
        CancelState cancelState2;
        logV("cancelDragToDesktop cancel=%s", cancelState);
        if (!getInProgress()) {
            logV("cancelDragToDesktop: not in progress, returning", new Object[0]);
            return;
        }
        TransitionState transitionStateRequireTransitionState = requireTransitionState();
        if (transitionStateRequireTransitionState.getStartAborted()) {
            logV("cancelDragToDesktop: start was aborted, clearing state", new Object[0]);
            clearState();
            return;
        }
        if (transitionStateRequireTransitionState.getStartInterrupted()) {
            logV("cancelDragToDesktop: start was interrupted, returning", new Object[0]);
            return;
        }
        transitionStateRequireTransitionState.setCancelState(cancelState);
        if (transitionStateRequireTransitionState.getDraggedTaskChange() != null && cancelState == CancelState.STANDARD_CANCEL) {
            transitionStateRequireTransitionState.setActiveCancelAnimation(startCancelAnimation());
            return;
        }
        if (transitionStateRequireTransitionState.getDraggedTaskChange() != null && cancelState == CancelState.CANCEL_SPLIT_TO_FULLSCREEN) {
            transitionStateRequireTransitionState.setActiveCancelAnimation(startSplitToFullscreenAnimation());
            return;
        }
        if (transitionStateRequireTransitionState.getDraggedTaskChange() == null || !(cancelState == (cancelState2 = CancelState.CANCEL_SPLIT_LEFT) || cancelState == CancelState.CANCEL_SPLIT_RIGHT)) {
            if (transitionStateRequireTransitionState.getDraggedTaskChange() != null) {
                CancelState cancelState3 = CancelState.CANCEL_BUBBLE_LEFT;
                if (cancelState == cancelState3 || cancelState == CancelState.CANCEL_BUBBLE_RIGHT) {
                    if (this.bubbleController.isEmpty() || !(transitionStateRequireTransitionState instanceof TransitionState.FromFullscreen)) {
                        transitionStateRequireTransitionState.setActiveCancelAnimation(startCancelAnimation());
                        return;
                    } else {
                        requestBubbleFromScaledTask(cancelState == cancelState3);
                        return;
                    }
                }
                return;
            }
            return;
        }
        int i = cancelState != cancelState2 ? 1 : 0;
        logV("cancelDragToDesktop finishing start-transition and starting split-select request to position=%d with state=%s", Integer.valueOf(i), transitionStateRequireTransitionState);
        DragToDesktopTransitionHandler$$ExternalSyntheticLambda0 dragToDesktopTransitionHandler$$ExternalSyntheticLambda0 = new DragToDesktopTransitionHandler$$ExternalSyntheticLambda0();
        dragToDesktopTransitionHandler$$ExternalSyntheticLambda0.f$0 = transitionStateRequireTransitionState;
        dragToDesktopTransitionHandler$$ExternalSyntheticLambda0.f$1 = this;
        VarHandle.storeStoreFence();
        if (requestSplitFromScaledTask(i, true)) {
            transitionStateRequireTransitionState.setOnSplitSelectAnimationStarted(dragToDesktopTransitionHandler$$ExternalSyntheticLambda0);
        } else {
            logW("cancelDragToDesktop: split select request was rejected for task=%d.", Integer.valueOf(getDraggingTaskId()));
            dragToDesktopTransitionHandler$$ExternalSyntheticLambda0.invoke();
        }
    }

    public final void clearState() {
        this.transitionState = null;
    }

    public final IBinder finishDragToDesktopTransition(WindowContainerTransaction windowContainerTransaction) {
        if (!getInProgress()) {
            logV("finishDragToDesktop: not in progress, returning", new Object[0]);
            return null;
        }
        TransitionState transitionStateRequireTransitionState = requireTransitionState();
        if (transitionStateRequireTransitionState.getStartAborted()) {
            logV("finishDragToDesktop: start was aborted, clearing state", new Object[0]);
            clearState();
            return null;
        }
        if (transitionStateRequireTransitionState.getStartInterrupted()) {
            logV("finishDragToDesktop: start was interrupted, returning", new Object[0]);
            return null;
        }
        transitionStateRequireTransitionState.setEndTransitionToken(this.transitions.startTransition(DesktopModeTransitionTypes.TRANSIT_DESKTOP_MODE_END_DRAG_TO_DESKTOP, windowContainerTransaction, this));
        return transitionStateRequireTransitionState.getEndTransitionToken();
    }

    public final DragToDesktopStateListener getDragToDesktopStateListener() {
        return this.dragToDesktopStateListener;
    }

    public final int getDraggingTaskId() {
        TransitionState transitionState = this.transitionState;
        if (transitionState != null) {
            return transitionState.getDraggedTaskId();
        }
        return -1;
    }

    public final boolean getInProgress() {
        return this.transitionState != null;
    }

    public final InteractionJankMonitor getInteractionJankMonitor() {
        return this.interactionJankMonitor;
    }

    public final OnTaskResizeAnimationListener getOnTaskResizeAnimationListener() {
        OnTaskResizeAnimationListener onTaskResizeAnimationListener = this.onTaskResizeAnimationListener;
        if (onTaskResizeAnimationListener != null) {
            return onTaskResizeAnimationListener;
        }
        return null;
    }

    public final RectEvaluator getRectEvaluator() {
        return this.rectEvaluator;
    }

    public final Supplier<SurfaceControl.Transaction> getTransactionSupplier() {
        return this.transactionSupplier;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
        return null;
    }

    @VisibleForTesting
    public final boolean isHomeChange(TransitionInfo.Change change) {
        ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
        return (taskInfo == null || taskInfo.getActivityType() != 2 || (taskInfo.isTopActivityTransparent && taskInfo.numActivities == 1)) ? false : true;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public void mergeAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, IBinder iBinder2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        TransitionState transitionStateRequireTransitionState = requireTransitionState();
        boolean z = false;
        if (transitionStateRequireTransitionState.getCancelState() == CancelState.CANCEL_SPLIT_LEFT || transitionStateRequireTransitionState.getCancelState() == CancelState.CANCEL_SPLIT_RIGHT) {
            logV("mergeAnimation: cancel through split", new Object[0]);
            clearState();
            return;
        }
        if (transitionInfo.getType() == 1024) {
            logV("mergeAnimation: convert-to-bubble", new Object[0]);
            Transitions.TransitionFinishCallback startTransitionFinishCb = transitionStateRequireTransitionState.getStartTransitionFinishCb();
            if (startTransitionFinishCb != null) {
                startTransitionFinishCb.onTransitionFinished(null);
            }
            clearState();
            return;
        }
        boolean z2 = transitionInfo.getType() == 1111 && Intrinsics.areEqual(iBinder, transitionStateRequireTransitionState.getCancelTransitionToken()) && Intrinsics.areEqual(iBinder2, transitionStateRequireTransitionState.getStartTransitionToken());
        if (transitionInfo.getType() == 1110 && Intrinsics.areEqual(iBinder2, transitionStateRequireTransitionState.getStartTransitionToken())) {
            z = true;
        }
        SurfaceControl.Transaction startTransitionFinishTransaction = transitionStateRequireTransitionState.getStartTransitionFinishTransaction();
        if (startTransitionFinishTransaction == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("Start transition expected to be waiting for merge but wasn't");
            return;
        }
        Transitions.TransitionFinishCallback startTransitionFinishCb2 = transitionStateRequireTransitionState.getStartTransitionFinishCb();
        if (startTransitionFinishCb2 == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("Start transition expected to be waiting for merge but wasn't");
            return;
        }
        if (z) {
            logV("mergeAnimation: end-transition, target=%s", iBinder2);
            transitionStateRequireTransitionState.setMergedEndTransition(true);
            setupEndDragToDesktop(transitionInfo, transaction, startTransitionFinishTransaction);
            transitionFinishCallback.onTransitionFinished(null);
            LatencyTracker.getInstance(this.context).onActionEnd(30);
            animateEndDragToDesktop(transaction, startTransitionFinishCb2);
            return;
        }
        if (!z2) {
            logW("unhandled merge transition: transitionInfo=%s", transitionInfo);
            if (!Intrinsics.areEqual(iBinder2, transitionStateRequireTransitionState.getStartTransitionToken()) || transitionStateRequireTransitionState.getMergedEndTransition()) {
                return;
            }
            interruptStartTransition(transitionStateRequireTransitionState);
            return;
        }
        logV("mergeAnimation: cancel-transition, target=%s", iBinder2);
        LatencyTracker.getInstance(this.context).onActionCancel(30);
        for (TransitionInfo.Change change : transitionInfo.getChanges()) {
            transaction.show(change.getLeash());
            startTransitionFinishTransaction.show(change.getLeash());
        }
        transaction.apply();
        transitionFinishCallback.onTransitionFinished(null);
        startTransitionFinishCb2.onTransitionFinished(null);
        if (transitionStateRequireTransitionState instanceof TransitionState.FromSplit) {
            getOnTaskResizeAnimationListener().onAnimationEnd(getDraggingTaskId());
        }
        clearState();
    }

    public final void onSplitSelectAnimationStarted(int i) {
        TransitionState transitionState;
        Function0 onSplitSelectAnimationStarted;
        if (i == -1 || (transitionState = this.transitionState) == null || transitionState.getDraggedTaskId() != i || (onSplitSelectAnimationStarted = requireTransitionState().getOnSplitSelectAnimationStarted()) == null) {
            return;
        }
        onSplitSelectAnimationStarted.invoke();
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public void onTransitionConsumed(IBinder iBinder, boolean z, SurfaceControl.Transaction transaction) {
        SurfaceControl leash;
        SurfaceControl.Transaction startTransitionFinishTransaction;
        TransitionState transitionState = this.transitionState;
        if (transitionState != null && z) {
            if (Intrinsics.areEqual(transitionState.getStartTransitionToken(), iBinder)) {
                logV("onTransitionConsumed() start transition aborted", new Object[0]);
                transitionState.setStartAborted(true);
                this.interactionJankMonitor.cancel(107);
            } else {
                if (!Intrinsics.areEqual(transitionState.getCancelTransitionToken(), iBinder)) {
                    this.interactionJankMonitor.cancel(116);
                    this.interactionJankMonitor.cancel(SmallScreenZoomParameter.SMALL_PORT_SCREEN_PORT_APP_ZOOM_BOTTOM_OFFSET_DP);
                    return;
                }
                TransitionInfo.Change draggedTaskChange = transitionState.getDraggedTaskChange();
                if (draggedTaskChange != null && (leash = draggedTaskChange.getLeash()) != null && (startTransitionFinishTransaction = transitionState.getStartTransitionFinishTransaction()) != null) {
                    startTransitionFinishTransaction.show(leash);
                }
                Transitions.TransitionFinishCallback startTransitionFinishCb = transitionState.getStartTransitionFinishCb();
                if (startTransitionFinishCb != null) {
                    startTransitionFinishCb.onTransitionFinished(null);
                }
                clearState();
            }
        }
    }

    public final TransitionState requireTransitionState() {
        TransitionState transitionState = this.transitionState;
        if (transitionState != null) {
            return transitionState;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("Expected non-null transition state");
        return null;
    }

    public final void setDragToDesktopStateListener(DragToDesktopStateListener dragToDesktopStateListener) {
        this.dragToDesktopStateListener = dragToDesktopStateListener;
    }

    public final void setOnTaskResizeAnimationListener(OnTaskResizeAnimationListener onTaskResizeAnimationListener) {
        this.onTaskResizeAnimationListener = onTaskResizeAnimationListener;
    }

    public final void setSplitScreenController(SplitScreenController splitScreenController) {
        this.splitScreenController = splitScreenController;
    }

    public void setupEndDragToDesktop(TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        SurfaceControl leash;
        ActivityManager.RunningTaskInfo taskInfo;
        TransitionState transitionStateRequireTransitionState = requireTransitionState();
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : transitionInfo.getChanges()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
                throw null;
            }
            TransitionInfo.Change change = (TransitionInfo.Change) obj;
            if ((transitionStateRequireTransitionState instanceof TransitionState.FromSplit) && (taskInfo = change.getTaskInfo()) != null && taskInfo.taskId == ((TransitionState.FromSplit) transitionStateRequireTransitionState).getOtherSplitTask()) {
                transaction.hide(change.getLeash());
                transaction2.hide(change.getLeash());
            } else if (change.getMode() == 2) {
                transaction.hide(change.getLeash());
                transaction2.hide(change.getLeash());
            } else {
                ActivityManager.RunningTaskInfo taskInfo2 = change.getTaskInfo();
                if (taskInfo2 == null || taskInfo2.taskId != transitionStateRequireTransitionState.getDraggedTaskId()) {
                    ActivityManager.RunningTaskInfo taskInfo3 = change.getTaskInfo();
                    if (taskInfo3 != null && taskInfo3.getWindowingMode() == 5 && !this.desksOrganizer.isDeskChange(change)) {
                        TransitionInfo.Change draggedTaskChange = transitionStateRequireTransitionState.getDraggedTaskChange();
                        if (draggedTaskChange == null || (leash = draggedTaskChange.getLeash()) == null) {
                            Path$$ExternalSyntheticBUOutline0.m$1("Expected dragged leash to be non-null");
                            return;
                        }
                        int i3 = -i;
                        transaction.setRelativeLayer(change.getLeash(), leash, i3);
                        transaction2.setRelativeLayer(change.getLeash(), leash, i3);
                        arrayList.add(change);
                    }
                } else {
                    transaction.show(change.getLeash());
                    transaction2.show(change.getLeash());
                    transitionStateRequireTransitionState.setDraggedTaskChange(change);
                    DragToDesktopLayers surfaceLayers = transitionStateRequireTransitionState.getSurfaceLayers();
                    if (surfaceLayers != null) {
                        transaction.setLayer(change.getLeash(), surfaceLayers.getDragLayer());
                    }
                }
            }
            i = i2;
        }
        transitionStateRequireTransitionState.setFreeformTaskChanges(arrayList);
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public boolean startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        ActivityManager.RunningTaskInfo taskInfo;
        TransitionState transitionStateRequireTransitionState = requireTransitionState();
        if (!handleCancelOrExitAfterInterrupt(iBinder, transitionInfo, transaction, transaction2, transitionFinishCallback, transitionStateRequireTransitionState)) {
            if (transitionInfo.getType() == 1109 && Intrinsics.areEqual(iBinder, transitionStateRequireTransitionState.getStartTransitionToken())) {
                logV("startAnimation: state=%s", transitionStateRequireTransitionState.toSimpleString());
                DragToDesktopLayers dragToDesktopLayersCalculateStartDragLayers = calculateStartDragLayers(transitionInfo);
                TransitionUtil.LeafTaskFilter leafTaskFilter = new TransitionUtil.LeafTaskFilter(transitionInfo);
                Iterator<IndexedValue> it = CollectionsKt___CollectionsKt.withIndex(transitionInfo.getChanges()).iterator();
                while (true) {
                    if (it.hasNext()) {
                        IndexedValue next = it.next();
                        int i = next.index;
                        TransitionInfo.Change change = (TransitionInfo.Change) next.value;
                        if (TransitionUtil.isWallpaper(change)) {
                            logV("Wallpaper change: change=%s", change);
                            transaction.setLayer(change.getLeash(), dragToDesktopLayersCalculateStartDragLayers.getTopWallpaperLayer() - i);
                            transaction.show(change.getLeash());
                        } else {
                            change.getClass();
                            if (isHomeChange(change)) {
                                logV("Home change: change=%s", change);
                                transitionStateRequireTransitionState.setHomeChange(change);
                                transaction.setLayer(change.getLeash(), dragToDesktopLayersCalculateStartDragLayers.getTopHomeLayer() - i);
                                transaction.show(change.getLeash());
                            } else if (TransitionInfo.isIndependent(change, transitionInfo)) {
                                ActivityManager.RunningTaskInfo taskInfo2 = change.getTaskInfo();
                                logV("Independent change: taskId=%s, change=%s", taskInfo2 != null ? Integer.valueOf(taskInfo2.taskId).toString() : null, change);
                                if (transitionStateRequireTransitionState instanceof TransitionState.FromSplit) {
                                    TransitionState.FromSplit fromSplit = (TransitionState.FromSplit) transitionStateRequireTransitionState;
                                    fromSplit.setSplitRootChange(change);
                                    transaction.setLayer(change.getLeash(), fromSplit.getCancelState() == CancelState.NO_CANCEL ? dragToDesktopLayersCalculateStartDragLayers.getTopAppLayer() - i : dragToDesktopLayersCalculateStartDragLayers.getDragLayer());
                                    transaction.show(change.getLeash());
                                } else {
                                    if (!(transitionStateRequireTransitionState instanceof TransitionState.FromFullscreen)) {
                                        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                                        return false;
                                    }
                                    ActivityManager.RunningTaskInfo taskInfo3 = change.getTaskInfo();
                                    if (taskInfo3 != null) {
                                        TransitionState.FromFullscreen fromFullscreen = (TransitionState.FromFullscreen) transitionStateRequireTransitionState;
                                        if (taskInfo3.taskId == fromFullscreen.getDraggedTaskId()) {
                                            fromFullscreen.setDraggedTaskChange(change);
                                            Rect endAbsBounds = change.getEndAbsBounds();
                                            transaction.setLayer(change.getLeash(), dragToDesktopLayersCalculateStartDragLayers.getDragLayer());
                                            transaction.setWindowCrop(change.getLeash(), endAbsBounds.width(), endAbsBounds.height());
                                            transaction.show(change.getLeash());
                                        }
                                    }
                                    ((TransitionState.FromFullscreen) transitionStateRequireTransitionState).getOtherRootChanges().add(change);
                                    Rect endAbsBounds2 = change.getEndAbsBounds();
                                    transaction.setLayer(change.getLeash(), dragToDesktopLayersCalculateStartDragLayers.getTopAppLayer() - i);
                                    transaction.setWindowCrop(change.getLeash(), endAbsBounds2.width(), endAbsBounds2.height());
                                    transaction.show(change.getLeash());
                                }
                            } else if (leafTaskFilter.test(change)) {
                                ActivityManager.RunningTaskInfo taskInfo4 = change.getTaskInfo();
                                logV("Leaf task: taskId=%s, change=%s", taskInfo4 != null ? Integer.valueOf(taskInfo4.taskId).toString() : null, change);
                                ActivityManager.RunningTaskInfo taskInfo5 = change.getTaskInfo();
                                if (taskInfo5 != null && taskInfo5.taskId == transitionStateRequireTransitionState.getDraggedTaskId() && transitionStateRequireTransitionState.getCancelState() != CancelState.STANDARD_CANCEL) {
                                    transitionStateRequireTransitionState.setDraggedTaskChange(change);
                                }
                                ActivityManager.RunningTaskInfo taskInfo6 = change.getTaskInfo();
                                if (taskInfo6 != null && taskInfo6.taskId == transitionStateRequireTransitionState.getDraggedTaskId() && transitionStateRequireTransitionState.getCancelState() == CancelState.NO_CANCEL) {
                                    this.taskDisplayAreaOrganizer.reparentToDisplayArea(change.getEndDisplayId(), change.getLeash(), transaction);
                                    Rect endAbsBounds3 = change.getEndAbsBounds();
                                    transaction.setLayer(change.getLeash(), dragToDesktopLayersCalculateStartDragLayers.getDragLayer());
                                    transaction.setWindowCrop(change.getLeash(), endAbsBounds3.width(), endAbsBounds3.height());
                                    transaction.show(change.getLeash());
                                }
                            }
                        }
                    } else {
                        transitionStateRequireTransitionState.setSurfaceLayers(dragToDesktopLayersCalculateStartDragLayers);
                        transitionStateRequireTransitionState.setStartTransitionFinishCb(transitionFinishCallback);
                        transitionStateRequireTransitionState.setStartTransitionFinishTransaction(transaction2);
                        TransitionInfo.Change draggedTaskChange = transitionStateRequireTransitionState.getDraggedTaskChange();
                        if (draggedTaskChange != null) {
                            ActivityManager.RunningTaskInfo taskInfo7 = draggedTaskChange.getTaskInfo();
                            if (taskInfo7 == null) {
                                Path$$ExternalSyntheticBUOutline0.m$1("Expected non-null task info.");
                                return false;
                            }
                            attachIndicatorToTransitionRoot(transitionStateRequireTransitionState, transitionInfo, taskInfo7, transaction);
                            transaction.apply();
                            if (transitionStateRequireTransitionState.getCancelState() == CancelState.NO_CANCEL) {
                                transitionStateRequireTransitionState.getDragAnimator().startAnimation();
                                return true;
                            }
                            if (transitionStateRequireTransitionState.getCancelState() == CancelState.STANDARD_CANCEL) {
                                startCancelDragToDesktopTransition();
                                return true;
                            }
                            CancelState cancelState = transitionStateRequireTransitionState.getCancelState();
                            CancelState cancelState2 = CancelState.CANCEL_SPLIT_LEFT;
                            if (cancelState == cancelState2 || transitionStateRequireTransitionState.getCancelState() == CancelState.CANCEL_SPLIT_RIGHT) {
                                int i2 = transitionStateRequireTransitionState.getCancelState() == cancelState2 ? 0 : 1;
                                SurfaceControl.Transaction startTransitionFinishTransaction = transitionStateRequireTransitionState.getStartTransitionFinishTransaction();
                                if (startTransitionFinishTransaction != null) {
                                    startTransitionFinishTransaction.apply();
                                }
                                Transitions.TransitionFinishCallback startTransitionFinishCb = transitionStateRequireTransitionState.getStartTransitionFinishCb();
                                if (startTransitionFinishCb != null) {
                                    startTransitionFinishCb.onTransitionFinished(null);
                                }
                                requestSplitSelect$default(this, taskInfo7, i2, null, true, 4, null);
                                return true;
                            }
                            CancelState cancelState3 = transitionStateRequireTransitionState.getCancelState();
                            CancelState cancelState4 = CancelState.CANCEL_BUBBLE_LEFT;
                            if (cancelState3 == cancelState4 || transitionStateRequireTransitionState.getCancelState() == CancelState.CANCEL_BUBBLE_RIGHT) {
                                if (this.bubbleController.isEmpty() || !(transitionStateRequireTransitionState instanceof TransitionState.FromFullscreen)) {
                                    startCancelDragToDesktopTransition();
                                    return true;
                                }
                                TransitionState.FromFullscreen fromFullscreen2 = (TransitionState.FromFullscreen) transitionStateRequireTransitionState;
                                TransitionInfo.Change draggedTaskChange2 = fromFullscreen2.getDraggedTaskChange();
                                if (draggedTaskChange2 == null || (taskInfo = draggedTaskChange2.getTaskInfo()) == null) {
                                    Path$$ExternalSyntheticBUOutline0.m$1("Expected non-null task info.");
                                    return false;
                                }
                                requestBubble$default(this, taskInfo, fromFullscreen2.getCancelState() == cancelState4, 0.0f, 0.0f, null, 28, null);
                                return true;
                            }
                        } else {
                            Path$$ExternalSyntheticBUOutline0.m$1("Expected non-null task change.");
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final void startDragToDesktopTransition(ActivityManager.RunningTaskInfo runningTaskInfo, MoveToDesktopAnimator moveToDesktopAnimator, DesktopModeVisualIndicator desktopModeVisualIndicator, Runnable runnable) {
        TransitionState fromFullscreen;
        if (getInProgress()) {
            logV("Drag to desktop transition already in progress.", new Object[0]);
            return;
        }
        Intent intent = new Intent("android.intent.action.MAIN");
        if (runningTaskInfo.displayId != 0) {
            intent.addCategory("android.intent.category.SECONDARY_HOME");
        } else {
            intent.addCategory("android.intent.category.HOME");
        }
        ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
        activityOptionsMakeBasic.setTransientLaunch();
        activityOptionsMakeBasic.setSourceInfo(5, SystemClock.uptimeMillis());
        activityOptionsMakeBasic.setPendingIntentCreatorBackgroundActivityStartMode(1);
        if (DesktopExperienceFlags.ENABLE_BUG_FIXES_FOR_SECONDARY_DISPLAY.isTrue()) {
            activityOptionsMakeBasic.setLaunchDisplayId(runningTaskInfo.displayId);
        }
        UserHandle userHandleOf = UserHandle.of(this.desktopUserRepositories.getUserIdForProfile(runningTaskInfo.userId));
        PendingIntent activityAsUser = PendingIntent.getActivityAsUser(this.context.createContextAsUser(userHandleOf, 0), 0, intent, 50331656, activityOptionsMakeBasic.toBundle(), userHandleOf);
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        windowContainerTransaction.sendPendingIntent(activityAsUser, intent, ActivityOptions.makeBasic().setTransientLaunch().toBundle());
        IBinder iBinderStartTransition = this.transitions.startTransition(DesktopModeTransitionTypes.TRANSIT_DESKTOP_MODE_START_DRAG_TO_DESKTOP, windowContainerTransaction, this);
        boolean zIsSplitTask = isSplitTask(runningTaskInfo.taskId);
        int i = runningTaskInfo.taskId;
        if (zIsSplitTask) {
            Integer otherSplitTask = getOtherSplitTask(i);
            if (otherSplitTask == null) {
                Path$$ExternalSyntheticBUOutline0.m$1("Expected split task to have a counterpart.");
                return;
            }
            int iIntValue = otherSplitTask.intValue();
            int i2 = runningTaskInfo.taskId;
            iBinderStartTransition.getClass();
            fromFullscreen = new TransitionState.FromSplit(i2, moveToDesktopAnimator, iBinderStartTransition, null, null, null, null, null, null, null, null, false, desktopModeVisualIndicator, false, null, false, null, runnable, null, null, iIntValue, 913400, null);
        } else {
            iBinderStartTransition.getClass();
            fromFullscreen = new TransitionState.FromFullscreen(i, moveToDesktopAnimator, iBinderStartTransition, null, null, null, null, null, null, null, null, false, desktopModeVisualIndicator, false, null, false, null, runnable, null, null, 913400, null);
        }
        this.transitionState = fromFullscreen;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @VisibleForTesting(visibility = VisibleForTesting.Visibility.PACKAGE)
        public static /* synthetic */ void getDRAG_TO_DESKTOP_FINISH_ANIM_DURATION_MS$annotations() {
        }

        private Companion() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public abstract class TransitionState {
        public /* synthetic */ TransitionState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public abstract Animator getActiveCancelAnimation();

        public abstract CancelState getCancelState();

        public abstract IBinder getCancelTransitionToken();

        public abstract MoveToDesktopAnimator getDragAnimator();

        public abstract Runnable getDragCancelCallback();

        public abstract TransitionInfo.Change getDraggedTaskChange();

        public abstract int getDraggedTaskId();

        public abstract IBinder getEndTransitionToken();

        public abstract List<TransitionInfo.Change> getFreeformTaskChanges();

        public abstract TransitionInfo.Change getHomeChange();

        public abstract boolean getMergedEndTransition();

        public abstract Function0 getOnSplitSelectAnimationStarted();

        public abstract boolean getStartAborted();

        public abstract boolean getStartInterrupted();

        public abstract Transitions.TransitionFinishCallback getStartTransitionFinishCb();

        public abstract SurfaceControl.Transaction getStartTransitionFinishTransaction();

        public abstract IBinder getStartTransitionToken();

        public abstract DragToDesktopLayers getSurfaceLayers();

        public abstract DesktopModeVisualIndicator getVisualIndicator();

        public abstract void setActiveCancelAnimation(Animator animator);

        public abstract void setCancelState(CancelState cancelState);

        public abstract void setCancelTransitionToken(IBinder iBinder);

        public abstract void setDragCancelCallback(Runnable runnable);

        public abstract void setDraggedTaskChange(TransitionInfo.Change change);

        public abstract void setEndTransitionToken(IBinder iBinder);

        public abstract void setFreeformTaskChanges(List<TransitionInfo.Change> list);

        public abstract void setHomeChange(TransitionInfo.Change change);

        public abstract void setMergedEndTransition(boolean z);

        public abstract void setOnSplitSelectAnimationStarted(Function0 function0);

        public abstract void setStartAborted(boolean z);

        public abstract void setStartInterrupted(boolean z);

        public abstract void setStartTransitionFinishCb(Transitions.TransitionFinishCallback transitionFinishCallback);

        public abstract void setStartTransitionFinishTransaction(SurfaceControl.Transaction transaction);

        public abstract void setSurfaceLayers(DragToDesktopLayers dragToDesktopLayers);

        public final String toSimpleString() {
            String str;
            if (this instanceof FromSplit) {
                str = "FromSplit";
            } else {
                if (!(this instanceof FromFullscreen)) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                str = "FromFullscreen";
            }
            String strM = ListPopupWindow$$ExternalSyntheticOutline0.m(getDraggedTaskId(), "draggedTaskId=");
            String strM2 = OplusLockIconView$$ExternalSyntheticOutline0.m("aborted=", UserA11yQsShortcutsRepository.SETTING_SEPARATOR, getStartAborted());
            return FontRequest$$ExternalSyntheticOutline0.m(FontRequest$$ExternalSyntheticOutline0.m(str, IssueRecordingState.TAG_TITLE_DELIMITER, strM, ", ", strM2), ", ", KeyguardLogger$$ExternalSyntheticOutline0.m("interrupted=", getStartInterrupted()), ", ", "cancelState=" + getCancelState());
        }

        private TransitionState() {
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class FromSplit extends TransitionState {
            private Animator activeCancelAnimation;
            private CancelState cancelState;
            private IBinder cancelTransitionToken;
            private final MoveToDesktopAnimator dragAnimator;
            private Runnable dragCancelCallback;
            private TransitionInfo.Change draggedTaskChange;
            private final int draggedTaskId;
            private IBinder endTransitionToken;
            private List<TransitionInfo.Change> freeformTaskChanges;
            private TransitionInfo.Change homeChange;
            private boolean mergedEndTransition;
            private Function0 onSplitSelectAnimationStarted;
            private int otherSplitTask;
            private TransitionInfo.Change splitRootChange;
            private boolean startAborted;
            private boolean startInterrupted;
            private Transitions.TransitionFinishCallback startTransitionFinishCb;
            private SurfaceControl.Transaction startTransitionFinishTransaction;
            private final IBinder startTransitionToken;
            private DragToDesktopLayers surfaceLayers;
            private final DesktopModeVisualIndicator visualIndicator;

            public /* synthetic */ FromSplit(int i, MoveToDesktopAnimator moveToDesktopAnimator, IBinder iBinder, Transitions.TransitionFinishCallback transitionFinishCallback, SurfaceControl.Transaction transaction, IBinder iBinder2, TransitionInfo.Change change, TransitionInfo.Change change2, List list, DragToDesktopLayers dragToDesktopLayers, CancelState cancelState, boolean z, DesktopModeVisualIndicator desktopModeVisualIndicator, boolean z2, IBinder iBinder3, boolean z3, Animator animator, Runnable runnable, Function0 function0, TransitionInfo.Change change3, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
                this(i, moveToDesktopAnimator, iBinder, (i3 & 8) != 0 ? null : transitionFinishCallback, (i3 & 16) != 0 ? null : transaction, (i3 & 32) != 0 ? null : iBinder2, (i3 & 64) != 0 ? null : change, (i3 & 128) != 0 ? null : change2, (i3 & 256) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list, (i3 & 512) != 0 ? null : dragToDesktopLayers, (i3 & 1024) != 0 ? CancelState.NO_CANCEL : cancelState, (i3 & 2048) != 0 ? false : z, desktopModeVisualIndicator, (i3 & 8192) != 0 ? false : z2, (i3 & FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR) != 0 ? null : iBinder3, (32768 & i3) != 0 ? false : z3, (65536 & i3) != 0 ? null : animator, (131072 & i3) != 0 ? null : runnable, (262144 & i3) != 0 ? null : function0, (i3 & OplusAnimationController.FLAG_ROOT_LEASH_PARENT_HAS_SCALE) != 0 ? null : change3, i2);
            }

            public static /* synthetic */ FromSplit copy$default(FromSplit fromSplit, int i, MoveToDesktopAnimator moveToDesktopAnimator, IBinder iBinder, Transitions.TransitionFinishCallback transitionFinishCallback, SurfaceControl.Transaction transaction, IBinder iBinder2, TransitionInfo.Change change, TransitionInfo.Change change2, List list, DragToDesktopLayers dragToDesktopLayers, CancelState cancelState, boolean z, DesktopModeVisualIndicator desktopModeVisualIndicator, boolean z2, IBinder iBinder3, boolean z3, Animator animator, Runnable runnable, Function0 function0, TransitionInfo.Change change3, int i2, int i3, Object obj) {
                int i4;
                TransitionInfo.Change change4;
                int i5 = (i3 & 1) != 0 ? fromSplit.draggedTaskId : i;
                MoveToDesktopAnimator moveToDesktopAnimator2 = (i3 & 2) != 0 ? fromSplit.dragAnimator : moveToDesktopAnimator;
                IBinder iBinder4 = (i3 & 4) != 0 ? fromSplit.startTransitionToken : iBinder;
                Transitions.TransitionFinishCallback transitionFinishCallback2 = (i3 & 8) != 0 ? fromSplit.startTransitionFinishCb : transitionFinishCallback;
                SurfaceControl.Transaction transaction2 = (i3 & 16) != 0 ? fromSplit.startTransitionFinishTransaction : transaction;
                IBinder iBinder5 = (i3 & 32) != 0 ? fromSplit.cancelTransitionToken : iBinder2;
                TransitionInfo.Change change5 = (i3 & 64) != 0 ? fromSplit.homeChange : change;
                TransitionInfo.Change change6 = (i3 & 128) != 0 ? fromSplit.draggedTaskChange : change2;
                List list2 = (i3 & 256) != 0 ? fromSplit.freeformTaskChanges : list;
                DragToDesktopLayers dragToDesktopLayers2 = (i3 & 512) != 0 ? fromSplit.surfaceLayers : dragToDesktopLayers;
                CancelState cancelState2 = (i3 & 1024) != 0 ? fromSplit.cancelState : cancelState;
                boolean z4 = (i3 & 2048) != 0 ? fromSplit.startAborted : z;
                DesktopModeVisualIndicator desktopModeVisualIndicator2 = (i3 & 4096) != 0 ? fromSplit.visualIndicator : desktopModeVisualIndicator;
                boolean z5 = (i3 & 8192) != 0 ? fromSplit.startInterrupted : z2;
                int i6 = i5;
                IBinder iBinder6 = (i3 & FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR) != 0 ? fromSplit.endTransitionToken : iBinder3;
                boolean z6 = (i3 & 32768) != 0 ? fromSplit.mergedEndTransition : z3;
                Animator animator2 = (i3 & OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS) != 0 ? fromSplit.activeCancelAnimation : animator;
                Runnable runnable2 = (i3 & 131072) != 0 ? fromSplit.dragCancelCallback : runnable;
                Function0 function02 = (i3 & OplusAnimationController.FLAG_CANCEL_FIXED_ROTATION) != 0 ? fromSplit.onSplitSelectAnimationStarted : function0;
                TransitionInfo.Change change7 = (i3 & OplusAnimationController.FLAG_ROOT_LEASH_PARENT_HAS_SCALE) != 0 ? fromSplit.splitRootChange : change3;
                if ((i3 & ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE) != 0) {
                    change4 = change7;
                    i4 = fromSplit.otherSplitTask;
                } else {
                    i4 = i2;
                    change4 = change7;
                }
                return fromSplit.copy(i6, moveToDesktopAnimator2, iBinder4, transitionFinishCallback2, transaction2, iBinder5, change5, change6, list2, dragToDesktopLayers2, cancelState2, z4, desktopModeVisualIndicator2, z5, iBinder6, z6, animator2, runnable2, function02, change4, i4);
            }

            public final int component1() {
                return this.draggedTaskId;
            }

            public final DragToDesktopLayers component10() {
                return this.surfaceLayers;
            }

            public final CancelState component11() {
                return this.cancelState;
            }

            public final boolean component12() {
                return this.startAborted;
            }

            public final DesktopModeVisualIndicator component13() {
                return this.visualIndicator;
            }

            public final boolean component14() {
                return this.startInterrupted;
            }

            public final IBinder component15() {
                return this.endTransitionToken;
            }

            public final boolean component16() {
                return this.mergedEndTransition;
            }

            public final Animator component17() {
                return this.activeCancelAnimation;
            }

            public final Runnable component18() {
                return this.dragCancelCallback;
            }

            public final Function0 component19() {
                return this.onSplitSelectAnimationStarted;
            }

            public final MoveToDesktopAnimator component2() {
                return this.dragAnimator;
            }

            public final TransitionInfo.Change component20() {
                return this.splitRootChange;
            }

            public final int component21() {
                return this.otherSplitTask;
            }

            public final IBinder component3() {
                return this.startTransitionToken;
            }

            public final Transitions.TransitionFinishCallback component4() {
                return this.startTransitionFinishCb;
            }

            public final SurfaceControl.Transaction component5() {
                return this.startTransitionFinishTransaction;
            }

            public final IBinder component6() {
                return this.cancelTransitionToken;
            }

            public final TransitionInfo.Change component7() {
                return this.homeChange;
            }

            public final TransitionInfo.Change component8() {
                return this.draggedTaskChange;
            }

            public final List<TransitionInfo.Change> component9() {
                return this.freeformTaskChanges;
            }

            public final FromSplit copy(int i, MoveToDesktopAnimator moveToDesktopAnimator, IBinder iBinder, Transitions.TransitionFinishCallback transitionFinishCallback, SurfaceControl.Transaction transaction, IBinder iBinder2, TransitionInfo.Change change, TransitionInfo.Change change2, List<TransitionInfo.Change> list, DragToDesktopLayers dragToDesktopLayers, CancelState cancelState, boolean z, DesktopModeVisualIndicator desktopModeVisualIndicator, boolean z2, IBinder iBinder3, boolean z3, Animator animator, Runnable runnable, Function0 function0, TransitionInfo.Change change3, int i2) {
                return new FromSplit(i, moveToDesktopAnimator, iBinder, transitionFinishCallback, transaction, iBinder2, change, change2, list, dragToDesktopLayers, cancelState, z, desktopModeVisualIndicator, z2, iBinder3, z3, animator, runnable, function0, change3, i2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof FromSplit)) {
                    return false;
                }
                FromSplit fromSplit = (FromSplit) obj;
                return this.draggedTaskId == fromSplit.draggedTaskId && Intrinsics.areEqual(this.dragAnimator, fromSplit.dragAnimator) && Intrinsics.areEqual(this.startTransitionToken, fromSplit.startTransitionToken) && Intrinsics.areEqual(this.startTransitionFinishCb, fromSplit.startTransitionFinishCb) && Intrinsics.areEqual(this.startTransitionFinishTransaction, fromSplit.startTransitionFinishTransaction) && Intrinsics.areEqual(this.cancelTransitionToken, fromSplit.cancelTransitionToken) && Intrinsics.areEqual(this.homeChange, fromSplit.homeChange) && Intrinsics.areEqual(this.draggedTaskChange, fromSplit.draggedTaskChange) && Intrinsics.areEqual(this.freeformTaskChanges, fromSplit.freeformTaskChanges) && Intrinsics.areEqual(this.surfaceLayers, fromSplit.surfaceLayers) && this.cancelState == fromSplit.cancelState && this.startAborted == fromSplit.startAborted && Intrinsics.areEqual(this.visualIndicator, fromSplit.visualIndicator) && this.startInterrupted == fromSplit.startInterrupted && Intrinsics.areEqual(this.endTransitionToken, fromSplit.endTransitionToken) && this.mergedEndTransition == fromSplit.mergedEndTransition && Intrinsics.areEqual(this.activeCancelAnimation, fromSplit.activeCancelAnimation) && Intrinsics.areEqual(this.dragCancelCallback, fromSplit.dragCancelCallback) && Intrinsics.areEqual(this.onSplitSelectAnimationStarted, fromSplit.onSplitSelectAnimationStarted) && Intrinsics.areEqual(this.splitRootChange, fromSplit.splitRootChange) && this.otherSplitTask == fromSplit.otherSplitTask;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public Animator getActiveCancelAnimation() {
                return this.activeCancelAnimation;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public CancelState getCancelState() {
                return this.cancelState;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public IBinder getCancelTransitionToken() {
                return this.cancelTransitionToken;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public MoveToDesktopAnimator getDragAnimator() {
                return this.dragAnimator;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public Runnable getDragCancelCallback() {
                return this.dragCancelCallback;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public TransitionInfo.Change getDraggedTaskChange() {
                return this.draggedTaskChange;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public int getDraggedTaskId() {
                return this.draggedTaskId;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public IBinder getEndTransitionToken() {
                return this.endTransitionToken;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public List<TransitionInfo.Change> getFreeformTaskChanges() {
                return this.freeformTaskChanges;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public TransitionInfo.Change getHomeChange() {
                return this.homeChange;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public boolean getMergedEndTransition() {
                return this.mergedEndTransition;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public Function0 getOnSplitSelectAnimationStarted() {
                return this.onSplitSelectAnimationStarted;
            }

            public final int getOtherSplitTask() {
                return this.otherSplitTask;
            }

            public final TransitionInfo.Change getSplitRootChange() {
                return this.splitRootChange;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public boolean getStartAborted() {
                return this.startAborted;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public boolean getStartInterrupted() {
                return this.startInterrupted;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public Transitions.TransitionFinishCallback getStartTransitionFinishCb() {
                return this.startTransitionFinishCb;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public SurfaceControl.Transaction getStartTransitionFinishTransaction() {
                return this.startTransitionFinishTransaction;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public IBinder getStartTransitionToken() {
                return this.startTransitionToken;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public DragToDesktopLayers getSurfaceLayers() {
                return this.surfaceLayers;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public DesktopModeVisualIndicator getVisualIndicator() {
                return this.visualIndicator;
            }

            public int hashCode() {
                int iHashCode = (this.startTransitionToken.hashCode() + ((this.dragAnimator.hashCode() + (Integer.hashCode(this.draggedTaskId) * 31)) * 31)) * 31;
                Transitions.TransitionFinishCallback transitionFinishCallback = this.startTransitionFinishCb;
                int iHashCode2 = (iHashCode + (transitionFinishCallback == null ? 0 : transitionFinishCallback.hashCode())) * 31;
                SurfaceControl.Transaction transaction = this.startTransitionFinishTransaction;
                int iHashCode3 = (iHashCode2 + (transaction == null ? 0 : transaction.hashCode())) * 31;
                IBinder iBinder = this.cancelTransitionToken;
                int iHashCode4 = (iHashCode3 + (iBinder == null ? 0 : iBinder.hashCode())) * 31;
                TransitionInfo.Change change = this.homeChange;
                int iHashCode5 = (iHashCode4 + (change == null ? 0 : change.hashCode())) * 31;
                TransitionInfo.Change change2 = this.draggedTaskChange;
                int iM = PropertyValuesHolder2D$$ExternalSyntheticOutline0.m((iHashCode5 + (change2 == null ? 0 : change2.hashCode())) * 31, 31, this.freeformTaskChanges);
                DragToDesktopLayers dragToDesktopLayers = this.surfaceLayers;
                int iM2 = ChangeSize$$ExternalSyntheticOutline0.m((this.cancelState.hashCode() + ((iM + (dragToDesktopLayers == null ? 0 : dragToDesktopLayers.hashCode())) * 31)) * 31, 31, this.startAborted);
                DesktopModeVisualIndicator desktopModeVisualIndicator = this.visualIndicator;
                int iM3 = ChangeSize$$ExternalSyntheticOutline0.m((iM2 + (desktopModeVisualIndicator == null ? 0 : desktopModeVisualIndicator.hashCode())) * 31, 31, this.startInterrupted);
                IBinder iBinder2 = this.endTransitionToken;
                int iM4 = ChangeSize$$ExternalSyntheticOutline0.m((iM3 + (iBinder2 == null ? 0 : iBinder2.hashCode())) * 31, 31, this.mergedEndTransition);
                Animator animator = this.activeCancelAnimation;
                int iHashCode6 = (iM4 + (animator == null ? 0 : animator.hashCode())) * 31;
                Runnable runnable = this.dragCancelCallback;
                int iHashCode7 = (iHashCode6 + (runnable == null ? 0 : runnable.hashCode())) * 31;
                Function0 function0 = this.onSplitSelectAnimationStarted;
                int iHashCode8 = (iHashCode7 + (function0 == null ? 0 : function0.hashCode())) * 31;
                TransitionInfo.Change change3 = this.splitRootChange;
                return Integer.hashCode(this.otherSplitTask) + ((iHashCode8 + (change3 != null ? change3.hashCode() : 0)) * 31);
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public void setActiveCancelAnimation(Animator animator) {
                this.activeCancelAnimation = animator;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public void setCancelState(CancelState cancelState) {
                this.cancelState = cancelState;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public void setCancelTransitionToken(IBinder iBinder) {
                this.cancelTransitionToken = iBinder;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public void setDragCancelCallback(Runnable runnable) {
                this.dragCancelCallback = runnable;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public void setDraggedTaskChange(TransitionInfo.Change change) {
                this.draggedTaskChange = change;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public void setEndTransitionToken(IBinder iBinder) {
                this.endTransitionToken = iBinder;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public void setFreeformTaskChanges(List<TransitionInfo.Change> list) {
                this.freeformTaskChanges = list;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public void setHomeChange(TransitionInfo.Change change) {
                this.homeChange = change;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public void setMergedEndTransition(boolean z) {
                this.mergedEndTransition = z;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public void setOnSplitSelectAnimationStarted(Function0 function0) {
                this.onSplitSelectAnimationStarted = function0;
            }

            public final void setOtherSplitTask(int i) {
                this.otherSplitTask = i;
            }

            public final void setSplitRootChange(TransitionInfo.Change change) {
                this.splitRootChange = change;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public void setStartAborted(boolean z) {
                this.startAborted = z;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public void setStartInterrupted(boolean z) {
                this.startInterrupted = z;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public void setStartTransitionFinishCb(Transitions.TransitionFinishCallback transitionFinishCallback) {
                this.startTransitionFinishCb = transitionFinishCallback;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public void setStartTransitionFinishTransaction(SurfaceControl.Transaction transaction) {
                this.startTransitionFinishTransaction = transaction;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public void setSurfaceLayers(DragToDesktopLayers dragToDesktopLayers) {
                this.surfaceLayers = dragToDesktopLayers;
            }

            public String toString() {
                int i = this.draggedTaskId;
                MoveToDesktopAnimator moveToDesktopAnimator = this.dragAnimator;
                IBinder iBinder = this.startTransitionToken;
                Transitions.TransitionFinishCallback transitionFinishCallback = this.startTransitionFinishCb;
                SurfaceControl.Transaction transaction = this.startTransitionFinishTransaction;
                IBinder iBinder2 = this.cancelTransitionToken;
                TransitionInfo.Change change = this.homeChange;
                TransitionInfo.Change change2 = this.draggedTaskChange;
                List<TransitionInfo.Change> list = this.freeformTaskChanges;
                DragToDesktopLayers dragToDesktopLayers = this.surfaceLayers;
                CancelState cancelState = this.cancelState;
                boolean z = this.startAborted;
                DesktopModeVisualIndicator desktopModeVisualIndicator = this.visualIndicator;
                boolean z2 = this.startInterrupted;
                IBinder iBinder3 = this.endTransitionToken;
                boolean z3 = this.mergedEndTransition;
                Animator animator = this.activeCancelAnimation;
                Runnable runnable = this.dragCancelCallback;
                Function0 function0 = this.onSplitSelectAnimationStarted;
                TransitionInfo.Change change3 = this.splitRootChange;
                int i2 = this.otherSplitTask;
                StringBuilder sb = new StringBuilder("FromSplit(draggedTaskId=");
                sb.append(i);
                sb.append(", dragAnimator=");
                sb.append(moveToDesktopAnimator);
                sb.append(", startTransitionToken=");
                sb.append(iBinder);
                sb.append(", startTransitionFinishCb=");
                sb.append(transitionFinishCallback);
                sb.append(", startTransitionFinishTransaction=");
                sb.append(transaction);
                sb.append(", cancelTransitionToken=");
                sb.append(iBinder2);
                sb.append(", homeChange=");
                sb.append(change);
                sb.append(", draggedTaskChange=");
                sb.append(change2);
                sb.append(", freeformTaskChanges=");
                sb.append(list);
                sb.append(", surfaceLayers=");
                sb.append(dragToDesktopLayers);
                sb.append(", cancelState=");
                sb.append(cancelState);
                sb.append(", startAborted=");
                sb.append(z);
                sb.append(", visualIndicator=");
                sb.append(desktopModeVisualIndicator);
                sb.append(", startInterrupted=");
                sb.append(z2);
                sb.append(", endTransitionToken=");
                sb.append(iBinder3);
                sb.append(", mergedEndTransition=");
                sb.append(z3);
                sb.append(", activeCancelAnimation=");
                sb.append(animator);
                sb.append(", dragCancelCallback=");
                sb.append(runnable);
                sb.append(", onSplitSelectAnimationStarted=");
                sb.append(function0);
                sb.append(", splitRootChange=");
                sb.append(change3);
                sb.append(", otherSplitTask=");
                return SurfaceContainer$$ExternalSyntheticOutline0.m(i2, ")", sb);
            }

            public FromSplit(int i, MoveToDesktopAnimator moveToDesktopAnimator, IBinder iBinder, Transitions.TransitionFinishCallback transitionFinishCallback, SurfaceControl.Transaction transaction, IBinder iBinder2, TransitionInfo.Change change, TransitionInfo.Change change2, List<TransitionInfo.Change> list, DragToDesktopLayers dragToDesktopLayers, CancelState cancelState, boolean z, DesktopModeVisualIndicator desktopModeVisualIndicator, boolean z2, IBinder iBinder3, boolean z3, Animator animator, Runnable runnable, Function0 function0, TransitionInfo.Change change3, int i2) {
                super(null);
                this.draggedTaskId = i;
                this.dragAnimator = moveToDesktopAnimator;
                this.startTransitionToken = iBinder;
                this.startTransitionFinishCb = transitionFinishCallback;
                this.startTransitionFinishTransaction = transaction;
                this.cancelTransitionToken = iBinder2;
                this.homeChange = change;
                this.draggedTaskChange = change2;
                this.freeformTaskChanges = list;
                this.surfaceLayers = dragToDesktopLayers;
                this.cancelState = cancelState;
                this.startAborted = z;
                this.visualIndicator = desktopModeVisualIndicator;
                this.startInterrupted = z2;
                this.endTransitionToken = iBinder3;
                this.mergedEndTransition = z3;
                this.activeCancelAnimation = animator;
                this.dragCancelCallback = runnable;
                this.onSplitSelectAnimationStarted = function0;
                this.splitRootChange = change3;
                this.otherSplitTask = i2;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class FromFullscreen extends TransitionState {
            private Animator activeCancelAnimation;
            private CancelState cancelState;
            private IBinder cancelTransitionToken;
            private final MoveToDesktopAnimator dragAnimator;
            private Runnable dragCancelCallback;
            private TransitionInfo.Change draggedTaskChange;
            private final int draggedTaskId;
            private IBinder endTransitionToken;
            private List<TransitionInfo.Change> freeformTaskChanges;
            private TransitionInfo.Change homeChange;
            private boolean mergedEndTransition;
            private Function0 onSplitSelectAnimationStarted;
            private List<TransitionInfo.Change> otherRootChanges;
            private boolean startAborted;
            private boolean startInterrupted;
            private Transitions.TransitionFinishCallback startTransitionFinishCb;
            private SurfaceControl.Transaction startTransitionFinishTransaction;
            private final IBinder startTransitionToken;
            private DragToDesktopLayers surfaceLayers;
            private final DesktopModeVisualIndicator visualIndicator;

            public /* synthetic */ FromFullscreen(int i, MoveToDesktopAnimator moveToDesktopAnimator, IBinder iBinder, Transitions.TransitionFinishCallback transitionFinishCallback, SurfaceControl.Transaction transaction, IBinder iBinder2, TransitionInfo.Change change, TransitionInfo.Change change2, List list, DragToDesktopLayers dragToDesktopLayers, CancelState cancelState, boolean z, DesktopModeVisualIndicator desktopModeVisualIndicator, boolean z2, IBinder iBinder3, boolean z3, Animator animator, Runnable runnable, Function0 function0, List list2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this(i, moveToDesktopAnimator, iBinder, (i2 & 8) != 0 ? null : transitionFinishCallback, (i2 & 16) != 0 ? null : transaction, (i2 & 32) != 0 ? null : iBinder2, (i2 & 64) != 0 ? null : change, (i2 & 128) != 0 ? null : change2, (i2 & 256) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list, (i2 & 512) != 0 ? null : dragToDesktopLayers, (i2 & 1024) != 0 ? CancelState.NO_CANCEL : cancelState, (i2 & 2048) != 0 ? false : z, desktopModeVisualIndicator, (i2 & 8192) != 0 ? false : z2, (i2 & FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR) != 0 ? null : iBinder3, (32768 & i2) != 0 ? false : z3, (65536 & i2) != 0 ? null : animator, (131072 & i2) != 0 ? null : runnable, (262144 & i2) != 0 ? null : function0, (i2 & OplusAnimationController.FLAG_ROOT_LEASH_PARENT_HAS_SCALE) != 0 ? new ArrayList() : list2);
            }

            public static /* synthetic */ FromFullscreen copy$default(FromFullscreen fromFullscreen, int i, MoveToDesktopAnimator moveToDesktopAnimator, IBinder iBinder, Transitions.TransitionFinishCallback transitionFinishCallback, SurfaceControl.Transaction transaction, IBinder iBinder2, TransitionInfo.Change change, TransitionInfo.Change change2, List list, DragToDesktopLayers dragToDesktopLayers, CancelState cancelState, boolean z, DesktopModeVisualIndicator desktopModeVisualIndicator, boolean z2, IBinder iBinder3, boolean z3, Animator animator, Runnable runnable, Function0 function0, List list2, int i2, Object obj) {
                List list3;
                Function0 function02;
                int i3 = (i2 & 1) != 0 ? fromFullscreen.draggedTaskId : i;
                MoveToDesktopAnimator moveToDesktopAnimator2 = (i2 & 2) != 0 ? fromFullscreen.dragAnimator : moveToDesktopAnimator;
                IBinder iBinder4 = (i2 & 4) != 0 ? fromFullscreen.startTransitionToken : iBinder;
                Transitions.TransitionFinishCallback transitionFinishCallback2 = (i2 & 8) != 0 ? fromFullscreen.startTransitionFinishCb : transitionFinishCallback;
                SurfaceControl.Transaction transaction2 = (i2 & 16) != 0 ? fromFullscreen.startTransitionFinishTransaction : transaction;
                IBinder iBinder5 = (i2 & 32) != 0 ? fromFullscreen.cancelTransitionToken : iBinder2;
                TransitionInfo.Change change3 = (i2 & 64) != 0 ? fromFullscreen.homeChange : change;
                TransitionInfo.Change change4 = (i2 & 128) != 0 ? fromFullscreen.draggedTaskChange : change2;
                List list4 = (i2 & 256) != 0 ? fromFullscreen.freeformTaskChanges : list;
                DragToDesktopLayers dragToDesktopLayers2 = (i2 & 512) != 0 ? fromFullscreen.surfaceLayers : dragToDesktopLayers;
                CancelState cancelState2 = (i2 & 1024) != 0 ? fromFullscreen.cancelState : cancelState;
                boolean z4 = (i2 & 2048) != 0 ? fromFullscreen.startAborted : z;
                DesktopModeVisualIndicator desktopModeVisualIndicator2 = (i2 & 4096) != 0 ? fromFullscreen.visualIndicator : desktopModeVisualIndicator;
                boolean z5 = (i2 & 8192) != 0 ? fromFullscreen.startInterrupted : z2;
                int i4 = i3;
                IBinder iBinder6 = (i2 & FastPairConstants.PAIR_TYPE_BR_EDR_IN_PAIR) != 0 ? fromFullscreen.endTransitionToken : iBinder3;
                boolean z6 = (i2 & 32768) != 0 ? fromFullscreen.mergedEndTransition : z3;
                Animator animator2 = (i2 & OplusAnimationController.FLAG_ALLOW_LIGHTOS_CORNER_RADIUS) != 0 ? fromFullscreen.activeCancelAnimation : animator;
                Runnable runnable2 = (i2 & 131072) != 0 ? fromFullscreen.dragCancelCallback : runnable;
                Function0 function03 = (i2 & OplusAnimationController.FLAG_CANCEL_FIXED_ROTATION) != 0 ? fromFullscreen.onSplitSelectAnimationStarted : function0;
                if ((i2 & OplusAnimationController.FLAG_ROOT_LEASH_PARENT_HAS_SCALE) != 0) {
                    function02 = function03;
                    list3 = fromFullscreen.otherRootChanges;
                } else {
                    list3 = list2;
                    function02 = function03;
                }
                return fromFullscreen.copy(i4, moveToDesktopAnimator2, iBinder4, transitionFinishCallback2, transaction2, iBinder5, change3, change4, list4, dragToDesktopLayers2, cancelState2, z4, desktopModeVisualIndicator2, z5, iBinder6, z6, animator2, runnable2, function02, list3);
            }

            public final int component1() {
                return this.draggedTaskId;
            }

            public final DragToDesktopLayers component10() {
                return this.surfaceLayers;
            }

            public final CancelState component11() {
                return this.cancelState;
            }

            public final boolean component12() {
                return this.startAborted;
            }

            public final DesktopModeVisualIndicator component13() {
                return this.visualIndicator;
            }

            public final boolean component14() {
                return this.startInterrupted;
            }

            public final IBinder component15() {
                return this.endTransitionToken;
            }

            public final boolean component16() {
                return this.mergedEndTransition;
            }

            public final Animator component17() {
                return this.activeCancelAnimation;
            }

            public final Runnable component18() {
                return this.dragCancelCallback;
            }

            public final Function0 component19() {
                return this.onSplitSelectAnimationStarted;
            }

            public final MoveToDesktopAnimator component2() {
                return this.dragAnimator;
            }

            public final List<TransitionInfo.Change> component20() {
                return this.otherRootChanges;
            }

            public final IBinder component3() {
                return this.startTransitionToken;
            }

            public final Transitions.TransitionFinishCallback component4() {
                return this.startTransitionFinishCb;
            }

            public final SurfaceControl.Transaction component5() {
                return this.startTransitionFinishTransaction;
            }

            public final IBinder component6() {
                return this.cancelTransitionToken;
            }

            public final TransitionInfo.Change component7() {
                return this.homeChange;
            }

            public final TransitionInfo.Change component8() {
                return this.draggedTaskChange;
            }

            public final List<TransitionInfo.Change> component9() {
                return this.freeformTaskChanges;
            }

            public final FromFullscreen copy(int i, MoveToDesktopAnimator moveToDesktopAnimator, IBinder iBinder, Transitions.TransitionFinishCallback transitionFinishCallback, SurfaceControl.Transaction transaction, IBinder iBinder2, TransitionInfo.Change change, TransitionInfo.Change change2, List<TransitionInfo.Change> list, DragToDesktopLayers dragToDesktopLayers, CancelState cancelState, boolean z, DesktopModeVisualIndicator desktopModeVisualIndicator, boolean z2, IBinder iBinder3, boolean z3, Animator animator, Runnable runnable, Function0 function0, List<TransitionInfo.Change> list2) {
                return new FromFullscreen(i, moveToDesktopAnimator, iBinder, transitionFinishCallback, transaction, iBinder2, change, change2, list, dragToDesktopLayers, cancelState, z, desktopModeVisualIndicator, z2, iBinder3, z3, animator, runnable, function0, list2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof FromFullscreen)) {
                    return false;
                }
                FromFullscreen fromFullscreen = (FromFullscreen) obj;
                return this.draggedTaskId == fromFullscreen.draggedTaskId && Intrinsics.areEqual(this.dragAnimator, fromFullscreen.dragAnimator) && Intrinsics.areEqual(this.startTransitionToken, fromFullscreen.startTransitionToken) && Intrinsics.areEqual(this.startTransitionFinishCb, fromFullscreen.startTransitionFinishCb) && Intrinsics.areEqual(this.startTransitionFinishTransaction, fromFullscreen.startTransitionFinishTransaction) && Intrinsics.areEqual(this.cancelTransitionToken, fromFullscreen.cancelTransitionToken) && Intrinsics.areEqual(this.homeChange, fromFullscreen.homeChange) && Intrinsics.areEqual(this.draggedTaskChange, fromFullscreen.draggedTaskChange) && Intrinsics.areEqual(this.freeformTaskChanges, fromFullscreen.freeformTaskChanges) && Intrinsics.areEqual(this.surfaceLayers, fromFullscreen.surfaceLayers) && this.cancelState == fromFullscreen.cancelState && this.startAborted == fromFullscreen.startAborted && Intrinsics.areEqual(this.visualIndicator, fromFullscreen.visualIndicator) && this.startInterrupted == fromFullscreen.startInterrupted && Intrinsics.areEqual(this.endTransitionToken, fromFullscreen.endTransitionToken) && this.mergedEndTransition == fromFullscreen.mergedEndTransition && Intrinsics.areEqual(this.activeCancelAnimation, fromFullscreen.activeCancelAnimation) && Intrinsics.areEqual(this.dragCancelCallback, fromFullscreen.dragCancelCallback) && Intrinsics.areEqual(this.onSplitSelectAnimationStarted, fromFullscreen.onSplitSelectAnimationStarted) && Intrinsics.areEqual(this.otherRootChanges, fromFullscreen.otherRootChanges);
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public Animator getActiveCancelAnimation() {
                return this.activeCancelAnimation;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public CancelState getCancelState() {
                return this.cancelState;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public IBinder getCancelTransitionToken() {
                return this.cancelTransitionToken;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public MoveToDesktopAnimator getDragAnimator() {
                return this.dragAnimator;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public Runnable getDragCancelCallback() {
                return this.dragCancelCallback;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public TransitionInfo.Change getDraggedTaskChange() {
                return this.draggedTaskChange;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public int getDraggedTaskId() {
                return this.draggedTaskId;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public IBinder getEndTransitionToken() {
                return this.endTransitionToken;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public List<TransitionInfo.Change> getFreeformTaskChanges() {
                return this.freeformTaskChanges;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public TransitionInfo.Change getHomeChange() {
                return this.homeChange;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public boolean getMergedEndTransition() {
                return this.mergedEndTransition;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public Function0 getOnSplitSelectAnimationStarted() {
                return this.onSplitSelectAnimationStarted;
            }

            public final List<TransitionInfo.Change> getOtherRootChanges() {
                return this.otherRootChanges;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public boolean getStartAborted() {
                return this.startAborted;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public boolean getStartInterrupted() {
                return this.startInterrupted;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public Transitions.TransitionFinishCallback getStartTransitionFinishCb() {
                return this.startTransitionFinishCb;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public SurfaceControl.Transaction getStartTransitionFinishTransaction() {
                return this.startTransitionFinishTransaction;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public IBinder getStartTransitionToken() {
                return this.startTransitionToken;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public DragToDesktopLayers getSurfaceLayers() {
                return this.surfaceLayers;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public DesktopModeVisualIndicator getVisualIndicator() {
                return this.visualIndicator;
            }

            public int hashCode() {
                int iHashCode = (this.startTransitionToken.hashCode() + ((this.dragAnimator.hashCode() + (Integer.hashCode(this.draggedTaskId) * 31)) * 31)) * 31;
                Transitions.TransitionFinishCallback transitionFinishCallback = this.startTransitionFinishCb;
                int iHashCode2 = (iHashCode + (transitionFinishCallback == null ? 0 : transitionFinishCallback.hashCode())) * 31;
                SurfaceControl.Transaction transaction = this.startTransitionFinishTransaction;
                int iHashCode3 = (iHashCode2 + (transaction == null ? 0 : transaction.hashCode())) * 31;
                IBinder iBinder = this.cancelTransitionToken;
                int iHashCode4 = (iHashCode3 + (iBinder == null ? 0 : iBinder.hashCode())) * 31;
                TransitionInfo.Change change = this.homeChange;
                int iHashCode5 = (iHashCode4 + (change == null ? 0 : change.hashCode())) * 31;
                TransitionInfo.Change change2 = this.draggedTaskChange;
                int iM = PropertyValuesHolder2D$$ExternalSyntheticOutline0.m((iHashCode5 + (change2 == null ? 0 : change2.hashCode())) * 31, 31, this.freeformTaskChanges);
                DragToDesktopLayers dragToDesktopLayers = this.surfaceLayers;
                int iM2 = ChangeSize$$ExternalSyntheticOutline0.m((this.cancelState.hashCode() + ((iM + (dragToDesktopLayers == null ? 0 : dragToDesktopLayers.hashCode())) * 31)) * 31, 31, this.startAborted);
                DesktopModeVisualIndicator desktopModeVisualIndicator = this.visualIndicator;
                int iM3 = ChangeSize$$ExternalSyntheticOutline0.m((iM2 + (desktopModeVisualIndicator == null ? 0 : desktopModeVisualIndicator.hashCode())) * 31, 31, this.startInterrupted);
                IBinder iBinder2 = this.endTransitionToken;
                int iM4 = ChangeSize$$ExternalSyntheticOutline0.m((iM3 + (iBinder2 == null ? 0 : iBinder2.hashCode())) * 31, 31, this.mergedEndTransition);
                Animator animator = this.activeCancelAnimation;
                int iHashCode6 = (iM4 + (animator == null ? 0 : animator.hashCode())) * 31;
                Runnable runnable = this.dragCancelCallback;
                int iHashCode7 = (iHashCode6 + (runnable == null ? 0 : runnable.hashCode())) * 31;
                Function0 function0 = this.onSplitSelectAnimationStarted;
                return this.otherRootChanges.hashCode() + ((iHashCode7 + (function0 != null ? function0.hashCode() : 0)) * 31);
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public void setActiveCancelAnimation(Animator animator) {
                this.activeCancelAnimation = animator;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public void setCancelState(CancelState cancelState) {
                this.cancelState = cancelState;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public void setCancelTransitionToken(IBinder iBinder) {
                this.cancelTransitionToken = iBinder;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public void setDragCancelCallback(Runnable runnable) {
                this.dragCancelCallback = runnable;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public void setDraggedTaskChange(TransitionInfo.Change change) {
                this.draggedTaskChange = change;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public void setEndTransitionToken(IBinder iBinder) {
                this.endTransitionToken = iBinder;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public void setFreeformTaskChanges(List<TransitionInfo.Change> list) {
                this.freeformTaskChanges = list;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public void setHomeChange(TransitionInfo.Change change) {
                this.homeChange = change;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public void setMergedEndTransition(boolean z) {
                this.mergedEndTransition = z;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public void setOnSplitSelectAnimationStarted(Function0 function0) {
                this.onSplitSelectAnimationStarted = function0;
            }

            public final void setOtherRootChanges(List<TransitionInfo.Change> list) {
                this.otherRootChanges = list;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public void setStartAborted(boolean z) {
                this.startAborted = z;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public void setStartInterrupted(boolean z) {
                this.startInterrupted = z;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public void setStartTransitionFinishCb(Transitions.TransitionFinishCallback transitionFinishCallback) {
                this.startTransitionFinishCb = transitionFinishCallback;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public void setStartTransitionFinishTransaction(SurfaceControl.Transaction transaction) {
                this.startTransitionFinishTransaction = transaction;
            }

            @Override // com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler.TransitionState
            public void setSurfaceLayers(DragToDesktopLayers dragToDesktopLayers) {
                this.surfaceLayers = dragToDesktopLayers;
            }

            public String toString() {
                return "FromFullscreen(draggedTaskId=" + this.draggedTaskId + ", dragAnimator=" + this.dragAnimator + ", startTransitionToken=" + this.startTransitionToken + ", startTransitionFinishCb=" + this.startTransitionFinishCb + ", startTransitionFinishTransaction=" + this.startTransitionFinishTransaction + ", cancelTransitionToken=" + this.cancelTransitionToken + ", homeChange=" + this.homeChange + ", draggedTaskChange=" + this.draggedTaskChange + ", freeformTaskChanges=" + this.freeformTaskChanges + ", surfaceLayers=" + this.surfaceLayers + ", cancelState=" + this.cancelState + ", startAborted=" + this.startAborted + ", visualIndicator=" + this.visualIndicator + ", startInterrupted=" + this.startInterrupted + ", endTransitionToken=" + this.endTransitionToken + ", mergedEndTransition=" + this.mergedEndTransition + ", activeCancelAnimation=" + this.activeCancelAnimation + ", dragCancelCallback=" + this.dragCancelCallback + ", onSplitSelectAnimationStarted=" + this.onSplitSelectAnimationStarted + ", otherRootChanges=" + this.otherRootChanges + ")";
            }

            public FromFullscreen(int i, MoveToDesktopAnimator moveToDesktopAnimator, IBinder iBinder, Transitions.TransitionFinishCallback transitionFinishCallback, SurfaceControl.Transaction transaction, IBinder iBinder2, TransitionInfo.Change change, TransitionInfo.Change change2, List<TransitionInfo.Change> list, DragToDesktopLayers dragToDesktopLayers, CancelState cancelState, boolean z, DesktopModeVisualIndicator desktopModeVisualIndicator, boolean z2, IBinder iBinder3, boolean z3, Animator animator, Runnable runnable, Function0 function0, List<TransitionInfo.Change> list2) {
                super(null);
                this.draggedTaskId = i;
                this.dragAnimator = moveToDesktopAnimator;
                this.startTransitionToken = iBinder;
                this.startTransitionFinishCb = transitionFinishCallback;
                this.startTransitionFinishTransaction = transaction;
                this.cancelTransitionToken = iBinder2;
                this.homeChange = change;
                this.draggedTaskChange = change2;
                this.freeformTaskChanges = list;
                this.surfaceLayers = dragToDesktopLayers;
                this.cancelState = cancelState;
                this.startAborted = z;
                this.visualIndicator = desktopModeVisualIndicator;
                this.startInterrupted = z2;
                this.endTransitionToken = iBinder3;
                this.mergedEndTransition = z3;
                this.activeCancelAnimation = animator;
                this.dragCancelCallback = runnable;
                this.onSplitSelectAnimationStarted = function0;
                this.otherRootChanges = list2;
            }
        }
    }

    public /* synthetic */ DragToDesktopTransitionHandler(Context context, Transitions transitions, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, DesksOrganizer desksOrganizer, DesktopUserRepositories desktopUserRepositories, InteractionJankMonitor interactionJankMonitor, Optional optional, Supplier supplier, DesktopState desktopState, DesktopConfig desktopConfig, DisplayController displayController, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, transitions, rootTaskDisplayAreaOrganizer, desksOrganizer, desktopUserRepositories, interactionJankMonitor, optional, supplier, desktopState, desktopConfig, displayController);
    }
}
