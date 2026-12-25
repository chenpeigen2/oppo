package com.android.wm.shell.desktopmode;

import android.animation.Animator;
import android.animation.RectEvaluator;
import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.graphics.Rect;
import android.os.IBinder;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.view.Choreographer;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerTransaction;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.animation.Interpolators;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.OnTaskResizeAnimationListener;
import com.heytap.accessory.constant.AFConstants;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Supplier;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SpreadBuilder;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ToggleResizeDesktopTaskTransitionHandler implements Transitions.TransitionHandler {
    public static final Companion Companion = new Companion(null);
    private static final long RESIZE_DURATION_MS = 300;
    private static final String TAG = "ToggleResizeDesktopTaskTransitionHandler";
    private Animator boundsAnimator;
    private Function0 callback;
    private final Optional<DesktopTasksTransitionObserver> desktopTasksTransitionObserver;
    private Rect initialBounds;
    private final InteractionJankMonitor interactionJankMonitor;
    private OnTaskResizeAnimationListener onTaskResizeAnimationListener;
    private final RectEvaluator rectEvaluator;
    private final Supplier<SurfaceControl.Transaction> transactionSupplier;
    private final Transitions transitions;

    public ToggleResizeDesktopTaskTransitionHandler(Transitions transitions, Supplier<SurfaceControl.Transaction> supplier, InteractionJankMonitor interactionJankMonitor, Optional<DesktopTasksTransitionObserver> optional) {
        this.transitions = transitions;
        this.transactionSupplier = supplier;
        this.interactionJankMonitor = interactionJankMonitor;
        this.desktopTasksTransitionObserver = optional;
        this.rectEvaluator = new RectEvaluator(new Rect());
    }

    private final TransitionInfo.Change findRelevantChange(TransitionInfo transitionInfo) {
        List changes = transitionInfo.getChanges();
        ArrayList arrayList = new ArrayList();
        for (Object obj : changes) {
            TransitionInfo.Change change = (TransitionInfo.Change) obj;
            change.getClass();
            if (!isWallpaper(change) && isValidTaskChange(change) && change.getMode() == 6) {
                arrayList.add(obj);
            }
        }
        if (arrayList.size() == 1) {
            return (TransitionInfo.Change) CollectionsKt___CollectionsKt.first((List) arrayList);
        }
        logE("Expected 1 relevant change but found: %d", Integer.valueOf(arrayList.size()));
        return null;
    }

    private final boolean isValidTaskChange(TransitionInfo.Change change) {
        if (change.getTaskInfo() == null) {
            return false;
        }
        ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
        return taskInfo == null || taskInfo.taskId != -1;
    }

    private final boolean isWallpaper(TransitionInfo.Change change) {
        return (change.getFlags() & 2) != 0;
    }

    private final void logE(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strM = FileProvider$$ExternalSyntheticOutline0.m("%s: ", str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, TAG, objArr);
        ProtoLog.e(shellProtoLogGroup, strM, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    public static /* synthetic */ void startTransition$default(ToggleResizeDesktopTaskTransitionHandler toggleResizeDesktopTaskTransitionHandler, WindowContainerTransaction windowContainerTransaction, Rect rect, Function0 function0, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            rect = null;
        }
        if ((i & 4) != 0) {
            function0 = null;
        }
        if ((i & 8) != 0) {
            z = false;
        }
        toggleResizeDesktopTaskTransitionHandler.startTransition(windowContainerTransaction, rect, function0, z);
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
        return null;
    }

    public final void setOnTaskResizeAnimationListener(OnTaskResizeAnimationListener onTaskResizeAnimationListener) {
        this.onTaskResizeAnimationListener = onTaskResizeAnimationListener;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public boolean startAnimation(IBinder iBinder, TransitionInfo transitionInfo, final SurfaceControl.Transaction transaction, final SurfaceControl.Transaction transaction2, final Transitions.TransitionFinishCallback transitionFinishCallback) {
        TransitionInfo.Change changeFindRelevantChange = findRelevantChange(transitionInfo);
        if (changeFindRelevantChange == null) {
            return false;
        }
        final SurfaceControl leash = changeFindRelevantChange.getLeash();
        ActivityManager.RunningTaskInfo taskInfo = changeFindRelevantChange.getTaskInfo();
        if (taskInfo == null) {
            Path$$ExternalSyntheticBUOutline0.m$1("Required value was null.");
            return false;
        }
        final int i = taskInfo.taskId;
        Rect startAbsBounds = this.initialBounds;
        if (startAbsBounds == null) {
            startAbsBounds = changeFindRelevantChange.getStartAbsBounds();
        }
        final Rect rect = startAbsBounds;
        final Rect endAbsBounds = changeFindRelevantChange.getEndAbsBounds();
        final SurfaceControl.Transaction transaction3 = this.transactionSupplier.get();
        Animator animator = this.boundsAnimator;
        if (animator != null) {
            animator.cancel();
        }
        ValueAnimator duration = ValueAnimator.ofObject(this.rectEvaluator, rect, endAbsBounds).setDuration(300L);
        duration.getClass();
        duration.addListener(new Animator.AnimatorListener(transaction2, leash, endAbsBounds, this, i, transitionFinishCallback, transaction, leash, rect, this, i) { // from class: com.android.wm.shell.desktopmode.ToggleResizeDesktopTaskTransitionHandler$startAnimation$lambda$2$$inlined$addListener$default$1
            final /* synthetic */ Rect $endBounds$inlined;
            final /* synthetic */ Transitions.TransitionFinishCallback $finishCallback$inlined;
            final /* synthetic */ SurfaceControl.Transaction $finishTransaction$inlined;
            final /* synthetic */ SurfaceControl $leash$inlined;
            final /* synthetic */ SurfaceControl $leash$inlined$1;
            final /* synthetic */ Rect $startBounds$inlined;
            final /* synthetic */ SurfaceControl.Transaction $startTransaction$inlined;
            final /* synthetic */ int $taskId$inlined;
            final /* synthetic */ int $taskId$inlined$1;
            final /* synthetic */ ToggleResizeDesktopTaskTransitionHandler this$0;

            {
                this.$taskId$inlined$1 = i;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator2) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator2) {
                SurfaceControl.Transaction transaction4 = this.$finishTransaction$inlined;
                SurfaceControl surfaceControl = this.$leash$inlined;
                Rect rect2 = this.$endBounds$inlined;
                transaction4.setPosition(surfaceControl, rect2.left, rect2.top).setWindowCrop(this.$leash$inlined, this.$endBounds$inlined.width(), this.$endBounds$inlined.height()).show(this.$leash$inlined);
                OnTaskResizeAnimationListener onTaskResizeAnimationListener = this.this$0.onTaskResizeAnimationListener;
                if (onTaskResizeAnimationListener == null) {
                    onTaskResizeAnimationListener = null;
                }
                onTaskResizeAnimationListener.onAnimationEnd(this.$taskId$inlined);
                this.$finishCallback$inlined.onTransitionFinished(null);
                this.this$0.initialBounds = null;
                this.this$0.boundsAnimator = null;
                this.this$0.interactionJankMonitor.end(104);
                this.this$0.interactionJankMonitor.end(AFConstants.ACTION_DEVICE_ACCEPTED);
                this.this$0.interactionJankMonitor.end(118);
                Function0 function0 = this.this$0.callback;
                if (function0 != null) {
                    function0.invoke();
                }
                this.this$0.callback = null;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator2) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator2) {
                SurfaceControl.Transaction transaction4 = this.$startTransaction$inlined;
                SurfaceControl surfaceControl = this.$leash$inlined$1;
                Rect rect2 = this.$startBounds$inlined;
                transaction4.setPosition(surfaceControl, rect2.left, rect2.top).setWindowCrop(this.$leash$inlined$1, this.$startBounds$inlined.width(), this.$startBounds$inlined.height()).show(this.$leash$inlined$1);
                OnTaskResizeAnimationListener onTaskResizeAnimationListener = this.this$0.onTaskResizeAnimationListener;
                if (onTaskResizeAnimationListener == null) {
                    onTaskResizeAnimationListener = null;
                }
                if (onTaskResizeAnimationListener.onAnimationStart(this.$taskId$inlined$1, this.$startTransaction$inlined, this.$startBounds$inlined)) {
                    return;
                }
                this.$startTransaction$inlined.apply();
            }
        });
        duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.android.wm.shell.desktopmode.ToggleResizeDesktopTaskTransitionHandler$startAnimation$1$3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                Rect rect2 = (Rect) valueAnimator.getAnimatedValue();
                transaction3.setPosition(leash, rect2.left, rect2.top).setWindowCrop(leash, rect2.width(), rect2.height()).show(leash).setFrameTimeline(Choreographer.getInstance().getVsyncId());
                OnTaskResizeAnimationListener onTaskResizeAnimationListener = this.onTaskResizeAnimationListener;
                if (onTaskResizeAnimationListener == null) {
                    onTaskResizeAnimationListener = null;
                }
                if (onTaskResizeAnimationListener.onBoundsChange(i, transaction3, rect2)) {
                    return;
                }
                transaction3.apply();
            }
        });
        duration.setInterpolator(Interpolators.EMPHASIZED);
        duration.start();
        this.boundsAnimator = duration;
        return true;
    }

    public final void startTransition(WindowContainerTransaction windowContainerTransaction, Rect rect, Function0 function0, boolean z) {
        final IBinder iBinderStartTransition = this.transitions.startTransition(DesktopModeTransitionTypes.TRANSIT_DESKTOP_MODE_TOGGLE_RESIZE, windowContainerTransaction, this);
        this.initialBounds = rect;
        this.callback = function0;
        if (z) {
            this.desktopTasksTransitionObserver.ifPresent(new Consumer() { // from class: com.android.wm.shell.desktopmode.ToggleResizeDesktopTaskTransitionHandler.startTransition.1
                @Override // java.util.function.Consumer
                public final void accept(DesktopTasksTransitionObserver desktopTasksTransitionObserver) {
                    IBinder iBinder = iBinderStartTransition;
                    iBinder.getClass();
                    desktopTasksTransitionObserver.addPendingUserBoundsChangeTransition(iBinder);
                }
            });
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public ToggleResizeDesktopTaskTransitionHandler(Transitions transitions, InteractionJankMonitor interactionJankMonitor, Optional<DesktopTasksTransitionObserver> optional) {
        this(transitions, new Supplier() { // from class: com.android.wm.shell.desktopmode.ToggleResizeDesktopTaskTransitionHandler.1
            @Override // java.util.function.Supplier
            public final SurfaceControl.Transaction get() {
                return new SurfaceControl.Transaction();
            }
        }, interactionJankMonitor, optional);
    }
}
