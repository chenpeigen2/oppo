package com.android.wm.shell.desktopmode;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Handler;
import android.os.IBinder;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.view.DragEvent;
import android.view.SurfaceControl;
import android.window.DesktopModeFlags;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerTransaction;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.wm.shell.desktopmode.DesktopWallpaperActivity;
import com.android.wm.shell.desktopmode.clientfullscreenrequest.DesktopFullscreenRequestHandler;
import com.android.wm.shell.desktopmode.compatui.SystemModalsTransitionHandler;
import com.android.wm.shell.desktopmode.multidesks.DeskSwitchTransitionHandler;
import com.android.wm.shell.desktopmode.multidesks.DesksTransitionObserver;
import com.android.wm.shell.freeform.FreeformTaskTransitionHandler;
import com.android.wm.shell.freeform.FreeformTaskTransitionStarter;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.TransitionUtil;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.MixedTransitionHandler;
import com.android.wm.shell.transition.Transitions;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SpreadBuilder;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DesktopMixedTransitionHandler implements MixedTransitionHandler, FreeformTaskTransitionStarter {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "DesktopMixedTransitionHandler";
    private final CloseDesktopTaskTransitionHandler closeDesktopTaskTransitionHandler;
    private final Context context;
    private final DeskSwitchTransitionHandler deskSwitchTransitionHandler;
    private final DesksTransitionObserver desksTransitionObserver;
    private final DesktopFullscreenRequestHandler desktopFullscreenRequestHandler;
    private final DesktopImmersiveController desktopImmersiveController;
    private final DesktopMinimizationTransitionHandler desktopMinimizationTransitionHandler;
    private final DesktopModeDragAndDropTransitionHandler desktopModeDragAndDropTransitionHandler;
    private final DesktopUserRepositories desktopUserRepositories;
    private final FreeformTaskTransitionHandler freeformTaskTransitionHandler;
    private final Handler handler;
    private final InteractionJankMonitor interactionJankMonitor;
    private final List<PendingMixedTransition> pendingMixedTransitions;
    private final RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer;
    private final Optional<SystemModalsTransitionHandler> systemModalsTransitionHandler;
    private final Transitions transitions;

    public DesktopMixedTransitionHandler(Context context, Transitions transitions, DesktopUserRepositories desktopUserRepositories, FreeformTaskTransitionHandler freeformTaskTransitionHandler, CloseDesktopTaskTransitionHandler closeDesktopTaskTransitionHandler, DesktopImmersiveController desktopImmersiveController, DesktopFullscreenRequestHandler desktopFullscreenRequestHandler, DesktopMinimizationTransitionHandler desktopMinimizationTransitionHandler, DesktopModeDragAndDropTransitionHandler desktopModeDragAndDropTransitionHandler, Optional<SystemModalsTransitionHandler> optional, InteractionJankMonitor interactionJankMonitor, @ShellMainThread Handler handler, ShellInit shellInit, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, DesksTransitionObserver desksTransitionObserver, DeskSwitchTransitionHandler deskSwitchTransitionHandler) {
        this.context = context;
        this.transitions = transitions;
        this.desktopUserRepositories = desktopUserRepositories;
        this.freeformTaskTransitionHandler = freeformTaskTransitionHandler;
        this.closeDesktopTaskTransitionHandler = closeDesktopTaskTransitionHandler;
        this.desktopImmersiveController = desktopImmersiveController;
        this.desktopFullscreenRequestHandler = desktopFullscreenRequestHandler;
        this.desktopMinimizationTransitionHandler = desktopMinimizationTransitionHandler;
        this.desktopModeDragAndDropTransitionHandler = desktopModeDragAndDropTransitionHandler;
        this.systemModalsTransitionHandler = optional;
        this.interactionJankMonitor = interactionJankMonitor;
        this.handler = handler;
        this.rootTaskDisplayAreaOrganizer = rootTaskDisplayAreaOrganizer;
        this.desksTransitionObserver = desksTransitionObserver;
        this.deskSwitchTransitionHandler = deskSwitchTransitionHandler;
        shellInit.addInitCallback(new Runnable() { // from class: com.android.wm.shell.desktopmode.DesktopMixedTransitionHandler.1
            @Override // java.lang.Runnable
            public final void run() {
                DesktopMixedTransitionHandler.this.transitions.addHandler(DesktopMixedTransitionHandler.this);
            }
        }, this);
        this.pendingMixedTransitions = new ArrayList();
    }

    private final boolean animateClientEnterFullscreenFromDesktopTransition(PendingMixedTransition.ClientEnterFullscreenFromDesktop clientEnterFullscreenFromDesktop, IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, final Transitions.TransitionFinishCallback transitionFinishCallback) {
        TransitionInfo.Change changeFindTaskChange = findTaskChange(transitionInfo, clientEnterFullscreenFromDesktop.getFromDesktopTask());
        if (changeFindTaskChange == null) {
            logV("No from-desktop change, returning", new Object[0]);
            return false;
        }
        final Ref$IntRef ref$IntRef = new Ref$IntRef();
        ref$IntRef.element = -1;
        final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        Transitions.TransitionFinishCallback transitionFinishCallback2 = new Transitions.TransitionFinishCallback() { // from class: com.android.wm.shell.desktopmode.DesktopMixedTransitionHandler$animateClientEnterFullscreenFromDesktopTransition$finishCb$1
            /* JADX WARN: Type inference failed for: r4v1, types: [T, android.window.WindowContainerTransaction] */
            @Override // com.android.wm.shell.transition.Transitions.TransitionFinishCallback
            public final void onTransitionFinished(WindowContainerTransaction windowContainerTransaction) {
                Ref$IntRef ref$IntRef2 = ref$IntRef;
                ref$IntRef2.element--;
                Ref$ObjectRef<WindowContainerTransaction> ref$ObjectRef2 = ref$ObjectRef;
                ref$ObjectRef2.element = this.merge(ref$ObjectRef2.element, windowContainerTransaction);
                if (ref$IntRef.element > 0) {
                    return;
                }
                transitionFinishCallback.onTransitionFinished(ref$ObjectRef.element);
            }
        };
        ActivityManager.RunningTaskInfo taskInfo = changeFindTaskChange.getTaskInfo();
        taskInfo.getClass();
        logV("Animating mixed client enter fullscreen transition task#%d", Integer.valueOf(taskInfo.taskId));
        ref$IntRef.element = 1;
        this.desktopFullscreenRequestHandler.startEnterFullscreenFromDesktopAnimation(clientEnterFullscreenFromDesktop.getFromDesktopTask(), iBinder, transitionInfo, transaction, transaction2, transitionFinishCallback2);
        return true;
    }

    private final boolean animateClientExitFullscreenToDesktopTransition(PendingMixedTransition.ClientExitFullscreenToDesktop clientExitFullscreenToDesktop, IBinder iBinder, final TransitionInfo transitionInfo, final SurfaceControl.Transaction transaction, final SurfaceControl.Transaction transaction2, final Transitions.TransitionFinishCallback transitionFinishCallback) {
        ActivityManager.RunningTaskInfo taskInfo;
        Integer closingTopTransparentTask = clientExitFullscreenToDesktop.getClosingTopTransparentTask();
        Integer numValueOf = null;
        TransitionInfo.Change changeFindTaskChange = closingTopTransparentTask != null ? findTaskChange(transitionInfo, closingTopTransparentTask.intValue()) : null;
        TransitionInfo.Change changeFindTaskChange2 = findTaskChange(transitionInfo, clientExitFullscreenToDesktop.getToDesktopTask());
        if (changeFindTaskChange2 == null) {
            logV("No to-desktop change, returning", new Object[0]);
            return false;
        }
        final Ref$IntRef ref$IntRef = new Ref$IntRef();
        final Ref$IntRef ref$IntRef2 = new Ref$IntRef();
        ref$IntRef2.element = -1;
        final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        final Transitions.TransitionFinishCallback transitionFinishCallback2 = new Transitions.TransitionFinishCallback() { // from class: com.android.wm.shell.desktopmode.DesktopMixedTransitionHandler$animateClientExitFullscreenToDesktopTransition$finishCb$1
            /* JADX WARN: Type inference failed for: r4v1, types: [T, android.window.WindowContainerTransaction] */
            @Override // com.android.wm.shell.transition.Transitions.TransitionFinishCallback
            public final void onTransitionFinished(WindowContainerTransaction windowContainerTransaction) {
                Ref$IntRef ref$IntRef3 = ref$IntRef2;
                ref$IntRef3.element--;
                Ref$ObjectRef<WindowContainerTransaction> ref$ObjectRef2 = ref$ObjectRef;
                ref$ObjectRef2.element = this.merge(ref$ObjectRef2.element, windowContainerTransaction);
                if (ref$IntRef2.element > 0) {
                    return;
                }
                transitionFinishCallback.onTransitionFinished(ref$ObjectRef.element);
            }
        };
        ActivityManager.RunningTaskInfo taskInfo2 = changeFindTaskChange2.getTaskInfo();
        taskInfo2.getClass();
        Integer numValueOf2 = Integer.valueOf(taskInfo2.taskId);
        if (changeFindTaskChange != null && (taskInfo = changeFindTaskChange.getTaskInfo()) != null) {
            numValueOf = Integer.valueOf(taskInfo.taskId);
        }
        logV("Animating mixed client exit fullscreen transition task#%d, closingTopTransparentTask#%d", numValueOf2, numValueOf);
        if (changeFindTaskChange != null) {
            Optional<SystemModalsTransitionHandler> optional = this.systemModalsTransitionHandler;
            final TransitionInfo.Change change = changeFindTaskChange;
            Consumer<? super SystemModalsTransitionHandler> consumer = new Consumer() { // from class: com.android.wm.shell.desktopmode.DesktopMixedTransitionHandler.animateClientExitFullscreenToDesktopTransition.1
                @Override // java.util.function.Consumer
                public final void accept(SystemModalsTransitionHandler systemModalsTransitionHandler) {
                    DesktopMixedTransitionHandler desktopMixedTransitionHandler = DesktopMixedTransitionHandler.this;
                    ActivityManager.RunningTaskInfo taskInfo3 = change.getTaskInfo();
                    desktopMixedTransitionHandler.logV("Animating system modal close: taskId=%d", taskInfo3 != null ? Integer.valueOf(taskInfo3.taskId) : null);
                    ref$IntRef.element = 1;
                    transitionInfo.getChanges().remove(change);
                    systemModalsTransitionHandler.animateSystemModal(change.getLeash(), transaction, transaction2, transitionFinishCallback2, false);
                }
            };
            transitionFinishCallback2 = transitionFinishCallback2;
            optional.ifPresent(consumer);
        }
        ref$IntRef2.element = ref$IntRef.element + 1;
        this.desktopFullscreenRequestHandler.startExitFullscreenToDesktopAnimation(clientExitFullscreenToDesktop.getToDesktopTask(), iBinder, transitionInfo, transaction, transaction2, transitionFinishCallback2);
        return true;
    }

    private final boolean animateCloseTransition(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        TransitionInfo.Change changeFindCloseDesktopTaskChange = findCloseDesktopTaskChange(transitionInfo);
        if (changeFindCloseDesktopTaskChange == null) {
            logW("Should have closing desktop task", new Object[0]);
            return false;
        }
        ActivityManager.RunningTaskInfo taskInfo = changeFindCloseDesktopTaskChange.getTaskInfo();
        logV("Animating mixed close transition task#%s", String.valueOf(taskInfo != null ? Integer.valueOf(taskInfo.taskId) : null));
        return isWallpaperActivityClosing(transitionInfo) ? dispatchCloseLastDesktopTaskAnimation(iBinder, transitionInfo, transaction, transaction2, transitionFinishCallback) : this.closeDesktopTaskTransitionHandler.startAnimation(iBinder, transitionInfo, transaction, transaction2, transitionFinishCallback);
    }

    private final boolean animateLaunchTransition(PendingMixedTransition.Launch launch, IBinder iBinder, final TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, final SurfaceControl.Transaction transaction2, final Transitions.TransitionFinishCallback transitionFinishCallback) {
        Ref$IntRef ref$IntRef;
        Transitions.TransitionFinishCallback transitionFinishCallback2;
        ActivityManager.RunningTaskInfo taskInfo;
        ActivityManager.RunningTaskInfo taskInfo2;
        final SurfaceControl.Transaction transaction3 = transaction;
        Integer exitingImmersiveTask = launch.getExitingImmersiveTask();
        Integer numValueOf = null;
        TransitionInfo.Change changeFindTaskChange = exitingImmersiveTask != null ? findTaskChange(transitionInfo, exitingImmersiveTask.intValue()) : null;
        Integer closingTopTransparentTask = launch.getClosingTopTransparentTask();
        TransitionInfo.Change changeFindTaskChange2 = closingTopTransparentTask != null ? findTaskChange(transitionInfo, closingTopTransparentTask.intValue()) : null;
        TransitionInfo.Change changeFindDesktopTaskLaunchChange = findDesktopTaskLaunchChange(transitionInfo, launch.getLaunchingTask());
        if (changeFindDesktopTaskLaunchChange == null) {
            if (changeFindTaskChange == null) {
                logV("No launch Change, returning", new Object[0]);
                return false;
            }
            Path$$ExternalSyntheticBUOutline0.m$1("Check failed.");
            return false;
        }
        final Ref$IntRef ref$IntRef2 = new Ref$IntRef();
        final Ref$IntRef ref$IntRef3 = new Ref$IntRef();
        ref$IntRef3.element = -1;
        final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        final Transitions.TransitionFinishCallback transitionFinishCallback3 = new Transitions.TransitionFinishCallback() { // from class: com.android.wm.shell.desktopmode.DesktopMixedTransitionHandler$animateLaunchTransition$finishCb$1
            /* JADX WARN: Type inference failed for: r4v1, types: [T, android.window.WindowContainerTransaction] */
            @Override // com.android.wm.shell.transition.Transitions.TransitionFinishCallback
            public final void onTransitionFinished(WindowContainerTransaction windowContainerTransaction) {
                Ref$IntRef ref$IntRef4 = ref$IntRef3;
                ref$IntRef4.element--;
                Ref$ObjectRef<WindowContainerTransaction> ref$ObjectRef2 = ref$ObjectRef;
                ref$ObjectRef2.element = this.merge(ref$ObjectRef2.element, windowContainerTransaction);
                if (ref$IntRef3.element > 0) {
                    return;
                }
                transitionFinishCallback.onTransitionFinished(ref$ObjectRef.element);
            }
        };
        ActivityManager.RunningTaskInfo taskInfo3 = changeFindDesktopTaskLaunchChange.getTaskInfo();
        taskInfo3.getClass();
        Integer numValueOf2 = Integer.valueOf(taskInfo3.taskId);
        String strValueOf = String.valueOf((changeFindTaskChange2 == null || (taskInfo2 = changeFindTaskChange2.getTaskInfo()) == null) ? null : Integer.valueOf(taskInfo2.taskId));
        if (changeFindTaskChange != null && (taskInfo = changeFindTaskChange.getTaskInfo()) != null) {
            numValueOf = Integer.valueOf(taskInfo.taskId);
        }
        logV("Animating mixed launch transition task#%d, closingTopTransparentTask#%s immersiveExitTask#%s", numValueOf2, strValueOf, String.valueOf(numValueOf));
        if (launch.getDragEvent() != null) {
            return this.desktopModeDragAndDropTransitionHandler.startAnimation(transitionInfo, launch.getDragEvent(), transaction3, transitionFinishCallback);
        }
        if (changeFindTaskChange2 != null) {
            Optional<SystemModalsTransitionHandler> optional = this.systemModalsTransitionHandler;
            final TransitionInfo.Change change = changeFindTaskChange2;
            Consumer<? super SystemModalsTransitionHandler> consumer = new Consumer() { // from class: com.android.wm.shell.desktopmode.DesktopMixedTransitionHandler.animateLaunchTransition.1
                @Override // java.util.function.Consumer
                public final void accept(SystemModalsTransitionHandler systemModalsTransitionHandler) {
                    DesktopMixedTransitionHandler desktopMixedTransitionHandler = DesktopMixedTransitionHandler.this;
                    ActivityManager.RunningTaskInfo taskInfo4 = change.getTaskInfo();
                    desktopMixedTransitionHandler.logV("Animating system modal close: taskId=%s", String.valueOf(taskInfo4 != null ? Integer.valueOf(taskInfo4.taskId) : null));
                    ref$IntRef2.element = 1;
                    transitionInfo.getChanges().remove(change);
                    systemModalsTransitionHandler.animateSystemModal(change.getLeash(), transaction3, transaction2, transitionFinishCallback3, false);
                }
            };
            ref$IntRef = ref$IntRef2;
            transaction3 = transaction3;
            transitionFinishCallback2 = transitionFinishCallback3;
            optional.ifPresent(consumer);
        } else {
            ref$IntRef = ref$IntRef2;
            transitionFinishCallback2 = transitionFinishCallback3;
        }
        int i = ref$IntRef.element;
        if (changeFindTaskChange == null) {
            ref$IntRef3.element = i + 1;
            return dispatchToLeftoverHandler$default(this, iBinder, transitionInfo, transaction, transaction2, transitionFinishCallback2, null, 32, null);
        }
        ref$IntRef3.element = i + 2;
        transitionInfo.getChanges().remove(changeFindTaskChange);
        this.desktopImmersiveController.animateResizeChange(changeFindTaskChange, transaction3, transaction2, transitionFinishCallback2);
        return dispatchToLeftoverHandler$default(this, iBinder, transitionInfo, transaction3, transaction2, transitionFinishCallback2, null, 32, null);
    }

    private final boolean animateMinimizeTransition(PendingMixedTransition.Minimize minimize, IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        boolean zIsTrue = true;
        if (transitionInfo.getType() != 1020 && transitionInfo.getType() != 1113) {
            zIsTrue = DesktopModeFlags.ENABLE_DESKTOP_WINDOWING_BACK_NAVIGATION.isTrue();
        }
        if (!zIsTrue) {
            logV("Not animating pending minimize transition", new Object[0]);
            return false;
        }
        TransitionInfo.Change changeFindTaskChange = findTaskChange(transitionInfo, minimize.getMinimizingTask());
        if (changeFindTaskChange == null) {
            logW("Should have minimizing desktop task", new Object[0]);
            return false;
        }
        ActivityManager.RunningTaskInfo taskInfo = changeFindTaskChange.getTaskInfo();
        logV("Animating mixed minimize transition task#%d", taskInfo != null ? Integer.valueOf(taskInfo.taskId) : null);
        return minimize.isLastTask() ? dispatchToLeftoverHandler$default(this, iBinder, transitionInfo, transaction, transaction2, transitionFinishCallback, null, 32, null) : this.desktopMinimizationTransitionHandler.startAnimation(iBinder, transitionInfo, transaction, transaction2, transitionFinishCallback);
    }

    private final boolean animateSwitchDeskTransitionIfNeeded(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        DesksTransitionObserver.DeskToDeskTransition deskToDeskTransitionFindDeskToDeskTransition = this.desksTransitionObserver.findDeskToDeskTransition(iBinder);
        if (deskToDeskTransitionFindDeskToDeskTransition == null) {
            return false;
        }
        logV("Animating mixed desk switch transition from desk=%d to desk%d", Integer.valueOf(deskToDeskTransitionFindDeskToDeskTransition.getFromDeskId()), Integer.valueOf(deskToDeskTransitionFindDeskToDeskTransition.getToDeskId()));
        this.deskSwitchTransitionHandler.addPendingTransition(iBinder, deskToDeskTransitionFindDeskToDeskTransition.getUserId(), deskToDeskTransitionFindDeskToDeskTransition.getDisplayId(), deskToDeskTransitionFindDeskToDeskTransition.getFromDeskId(), deskToDeskTransitionFindDeskToDeskTransition.getToDeskId());
        return this.deskSwitchTransitionHandler.startAnimation(iBinder, transitionInfo, transaction, transaction2, transitionFinishCallback);
    }

    private final boolean dispatchCloseLastDesktopTaskAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        return dispatchToLeftoverHandler$default(this, iBinder, transitionInfo, transaction, transaction2, transitionFinishCallback, null, 32, null);
    }

    private final boolean dispatchToLeftoverHandler(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, final Transitions.TransitionFinishCallback transitionFinishCallback, final Function0 function0) {
        return this.transitions.dispatchTransition(iBinder, transitionInfo, transaction, transaction2, new Transitions.TransitionFinishCallback() { // from class: com.android.wm.shell.desktopmode.DesktopMixedTransitionHandler.dispatchToLeftoverHandler.1
            @Override // com.android.wm.shell.transition.Transitions.TransitionFinishCallback
            public final void onTransitionFinished(WindowContainerTransaction windowContainerTransaction) {
                Function0 function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
                transitionFinishCallback.onTransitionFinished(windowContainerTransaction);
            }
        }, this) != null;
    }

    public static /* synthetic */ boolean dispatchToLeftoverHandler$default(DesktopMixedTransitionHandler desktopMixedTransitionHandler, IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback, Function0 function0, int i, Object obj) {
        if ((i & 32) != 0) {
            function0 = null;
        }
        return desktopMixedTransitionHandler.dispatchToLeftoverHandler(iBinder, transitionInfo, transaction, transaction2, transitionFinishCallback, function0);
    }

    private final TransitionInfo.Change findCloseDesktopTaskChange(TransitionInfo transitionInfo) {
        ActivityManager.RunningTaskInfo taskInfo;
        Object obj = null;
        if (transitionInfo.getType() != 2) {
            return null;
        }
        Iterator it = transitionInfo.getChanges().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            TransitionInfo.Change change = (TransitionInfo.Change) next;
            if (change.getMode() == 2 && !change.hasFlags(2) && ((taskInfo = change.getTaskInfo()) == null || taskInfo.taskId != -1)) {
                ActivityManager.RunningTaskInfo taskInfo2 = change.getTaskInfo();
                if (taskInfo2 != null && taskInfo2.getWindowingMode() == 5) {
                    obj = next;
                    break;
                }
            }
        }
        return (TransitionInfo.Change) obj;
    }

    private final TransitionInfo.Change findDesktopTaskLaunchChange(TransitionInfo transitionInfo, Integer num) {
        TransitionInfo.Change changeFindTaskChange;
        return (num == null || (changeFindTaskChange = findTaskChange(transitionInfo, num.intValue())) == null) ? findLaunchChange(transitionInfo) : changeFindTaskChange;
    }

    private final TransitionInfo.Change findLaunchChange(TransitionInfo transitionInfo) {
        Object next;
        Iterator it = transitionInfo.getChanges().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            TransitionInfo.Change change = (TransitionInfo.Change) next;
            if (change.getMode() == 1 && change.getTaskInfo() != null) {
                ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
                taskInfo.getClass();
                if (taskInfo.isFreeform()) {
                    break;
                }
            }
        }
        return (TransitionInfo.Change) next;
    }

    private final TransitionInfo.Change findTaskChange(TransitionInfo transitionInfo, int i) {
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

    public static /* synthetic */ void getPendingMixedTransitions$annotations() {
    }

    private final boolean handleNonPendingTransition(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        boolean zAnimateSwitchDeskTransitionIfNeeded = animateSwitchDeskTransitionIfNeeded(iBinder, transitionInfo, transaction, transaction2, transitionFinishCallback);
        if (!zAnimateSwitchDeskTransitionIfNeeded) {
            logV("No pending desktop transition", new Object[0]);
        }
        return zAnimateSwitchDeskTransitionIfNeeded;
    }

    private final boolean isWallpaperActivityClosing(TransitionInfo transitionInfo) {
        List<TransitionInfo.Change> changes = transitionInfo.getChanges();
        if ((changes instanceof Collection) && changes.isEmpty()) {
            return false;
        }
        for (TransitionInfo.Change change : changes) {
            if (TransitionUtil.isClosingMode(change.getMode()) && change.getTaskInfo() != null) {
                DesktopWallpaperActivity.Companion companion = DesktopWallpaperActivity.Companion;
                ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
                taskInfo.getClass();
                if (companion.isWallpaperTask(taskInfo)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logV(String str, Object... objArr) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public final WindowContainerTransaction merge(WindowContainerTransaction windowContainerTransaction, WindowContainerTransaction windowContainerTransaction2) {
        return windowContainerTransaction2 == null ? windowContainerTransaction : windowContainerTransaction == null ? windowContainerTransaction2 : merge(windowContainerTransaction, windowContainerTransaction2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onTransitionConsumed$lambda$13(IBinder iBinder, PendingMixedTransition pendingMixedTransition) {
        return Intrinsics.areEqual(pendingMixedTransition.getTransition(), iBinder);
    }

    public static /* synthetic */ IBinder startLaunchTransition$default(DesktopMixedTransitionHandler desktopMixedTransitionHandler, int i, WindowContainerTransaction windowContainerTransaction, Integer num, Integer num2, Integer num3, DragEvent dragEvent, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            num2 = null;
        }
        if ((i2 & 16) != 0) {
            num3 = null;
        }
        if ((i2 & 32) != 0) {
            dragEvent = null;
        }
        return desktopMixedTransitionHandler.startLaunchTransition(i, windowContainerTransaction, num, num2, num3, dragEvent);
    }

    public final void addPendingMixedTransition(PendingMixedTransition pendingMixedTransition) {
        this.pendingMixedTransitions.add(pendingMixedTransition);
    }

    public final List<PendingMixedTransition> getPendingMixedTransitions() {
        return this.pendingMixedTransitions;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
        return null;
    }

    public final boolean hasTransition(IBinder iBinder) {
        List<PendingMixedTransition> list = this.pendingMixedTransitions;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(((PendingMixedTransition) it.next()).getTransition(), iBinder)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public void onTransitionConsumed(IBinder iBinder, boolean z, SurfaceControl.Transaction transaction) {
        List<PendingMixedTransition> list = this.pendingMixedTransitions;
        DesktopMixedTransitionHandler$$ExternalSyntheticLambda0 desktopMixedTransitionHandler$$ExternalSyntheticLambda0 = new DesktopMixedTransitionHandler$$ExternalSyntheticLambda0();
        desktopMixedTransitionHandler$$ExternalSyntheticLambda0.f$0 = iBinder;
        VarHandle.storeStoreFence();
        CollectionsKt__MutableCollectionsKt.removeAll((List) list, (Function1) desktopMixedTransitionHandler$$ExternalSyntheticLambda0);
        super.onTransitionConsumed(iBinder, z, transaction);
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public boolean startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        Object next;
        Iterator<T> it = this.pendingMixedTransitions.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((PendingMixedTransition) next).getTransition(), iBinder)) {
                break;
            }
        }
        PendingMixedTransition pendingMixedTransition = (PendingMixedTransition) next;
        if (pendingMixedTransition == null) {
            return handleNonPendingTransition(iBinder, transitionInfo, transaction, transaction2, transitionFinishCallback);
        }
        this.pendingMixedTransitions.remove(pendingMixedTransition);
        logV("Animating pending mixed transition: %s", pendingMixedTransition);
        if (pendingMixedTransition instanceof PendingMixedTransition.Close) {
            return animateCloseTransition(iBinder, transitionInfo, transaction, transaction2, transitionFinishCallback);
        }
        if (pendingMixedTransition instanceof PendingMixedTransition.Launch) {
            return animateLaunchTransition((PendingMixedTransition.Launch) pendingMixedTransition, iBinder, transitionInfo, transaction, transaction2, transitionFinishCallback);
        }
        if (pendingMixedTransition instanceof PendingMixedTransition.Minimize) {
            return animateMinimizeTransition((PendingMixedTransition.Minimize) pendingMixedTransition, iBinder, transitionInfo, transaction, transaction2, transitionFinishCallback);
        }
        if (pendingMixedTransition instanceof PendingMixedTransition.SwitchDesk) {
            return animateSwitchDeskTransitionIfNeeded(iBinder, transitionInfo, transaction, transaction2, transitionFinishCallback);
        }
        if (pendingMixedTransition instanceof PendingMixedTransition.ClientEnterFullscreenFromDesktop) {
            return animateClientEnterFullscreenFromDesktopTransition((PendingMixedTransition.ClientEnterFullscreenFromDesktop) pendingMixedTransition, iBinder, transitionInfo, transaction, transaction2, transitionFinishCallback);
        }
        if (pendingMixedTransition instanceof PendingMixedTransition.ClientExitFullscreenToDesktop) {
            return animateClientExitFullscreenToDesktopTransition((PendingMixedTransition.ClientExitFullscreenToDesktop) pendingMixedTransition, iBinder, transitionInfo, transaction, transaction2, transitionFinishCallback);
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return false;
    }

    public final IBinder startLaunchTransition(int i, WindowContainerTransaction windowContainerTransaction, Integer num, Integer num2, Integer num3, DragEvent dragEvent) {
        if (num3 == null) {
            logV("Starting mixed launch transition for task#%d", num);
        } else {
            logV("Starting mixed launch transition for task#%d with immersive exit of task#%d", num, num3);
        }
        IBinder iBinderStartTransition = this.transitions.startTransition(i, windowContainerTransaction, this);
        List<PendingMixedTransition> list = this.pendingMixedTransitions;
        iBinderStartTransition.getClass();
        list.add(new PendingMixedTransition.Launch(iBinderStartTransition, num, num2, num3, dragEvent));
        return iBinderStartTransition;
    }

    @Override // com.android.wm.shell.freeform.FreeformTaskTransitionStarter
    public IBinder startMinimizedModeTransition(WindowContainerTransaction windowContainerTransaction, int i, boolean z) {
        if (windowContainerTransaction == null) {
            Path$$ExternalSyntheticBUOutline0.m("Required value was null.");
            return null;
        }
        IBinder iBinderStartTransition = this.transitions.startTransition(1020, windowContainerTransaction, this);
        List<PendingMixedTransition> list = this.pendingMixedTransitions;
        iBinderStartTransition.getClass();
        list.add(new PendingMixedTransition.Minimize(iBinderStartTransition, i, z));
        return iBinderStartTransition;
    }

    @Override // com.android.wm.shell.freeform.FreeformTaskTransitionStarter
    public IBinder startPipTransition(WindowContainerTransaction windowContainerTransaction) {
        return this.freeformTaskTransitionHandler.startPipTransition(windowContainerTransaction);
    }

    @Override // com.android.wm.shell.freeform.FreeformTaskTransitionStarter
    public IBinder startRemoveTransition(WindowContainerTransaction windowContainerTransaction) {
        if (!DesktopModeFlags.ENABLE_DESKTOP_WINDOWING_EXIT_TRANSITIONS_BUGFIX.isTrue()) {
            return this.freeformTaskTransitionHandler.startRemoveTransition(windowContainerTransaction);
        }
        if (windowContainerTransaction == null) {
            Path$$ExternalSyntheticBUOutline0.m("Required value was null.");
            return null;
        }
        IBinder iBinderStartTransition = this.transitions.startTransition(2, windowContainerTransaction, this);
        List<PendingMixedTransition> list = this.pendingMixedTransitions;
        iBinderStartTransition.getClass();
        list.add(new PendingMixedTransition.Close(iBinderStartTransition));
        return iBinderStartTransition;
    }

    public final IBinder startSwitchDeskTransition(int i, WindowContainerTransaction windowContainerTransaction) {
        IBinder iBinderStartTransition = this.transitions.startTransition(i, windowContainerTransaction, this);
        List<PendingMixedTransition> list = this.pendingMixedTransitions;
        iBinderStartTransition.getClass();
        list.add(new PendingMixedTransition.SwitchDesk(iBinderStartTransition));
        return iBinderStartTransition;
    }

    public final IBinder startTaskLimitMinimizeTransition(WindowContainerTransaction windowContainerTransaction, int i) {
        IBinder iBinderStartTransition = this.transitions.startTransition(DesktopModeTransitionTypes.TRANSIT_DESKTOP_MODE_TASK_LIMIT_MINIMIZE, windowContainerTransaction, this);
        List<PendingMixedTransition> list = this.pendingMixedTransitions;
        iBinderStartTransition.getClass();
        list.add(new PendingMixedTransition.Minimize(iBinderStartTransition, i, false));
        return iBinderStartTransition;
    }

    @Override // com.android.wm.shell.freeform.FreeformTaskTransitionStarter
    public void startWindowingModeTransition(int i, WindowContainerTransaction windowContainerTransaction) {
        this.freeformTaskTransitionHandler.startWindowingModeTransition(i, windowContainerTransaction);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class PendingMixedTransition {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class ClientEnterFullscreenFromDesktop extends PendingMixedTransition {
            private final int fromDesktopTask;
            private final IBinder transition;

            public ClientEnterFullscreenFromDesktop(IBinder iBinder, int i) {
                super(null);
                this.transition = iBinder;
                this.fromDesktopTask = i;
            }

            public static /* synthetic */ ClientEnterFullscreenFromDesktop copy$default(ClientEnterFullscreenFromDesktop clientEnterFullscreenFromDesktop, IBinder iBinder, int i, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    iBinder = clientEnterFullscreenFromDesktop.transition;
                }
                if ((i2 & 2) != 0) {
                    i = clientEnterFullscreenFromDesktop.fromDesktopTask;
                }
                return clientEnterFullscreenFromDesktop.copy(iBinder, i);
            }

            public final IBinder component1() {
                return this.transition;
            }

            public final int component2() {
                return this.fromDesktopTask;
            }

            public final ClientEnterFullscreenFromDesktop copy(IBinder iBinder, int i) {
                return new ClientEnterFullscreenFromDesktop(iBinder, i);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof ClientEnterFullscreenFromDesktop)) {
                    return false;
                }
                ClientEnterFullscreenFromDesktop clientEnterFullscreenFromDesktop = (ClientEnterFullscreenFromDesktop) obj;
                return Intrinsics.areEqual(this.transition, clientEnterFullscreenFromDesktop.transition) && this.fromDesktopTask == clientEnterFullscreenFromDesktop.fromDesktopTask;
            }

            public final int getFromDesktopTask() {
                return this.fromDesktopTask;
            }

            @Override // com.android.wm.shell.desktopmode.DesktopMixedTransitionHandler.PendingMixedTransition
            public IBinder getTransition() {
                return this.transition;
            }

            public int hashCode() {
                return Integer.hashCode(this.fromDesktopTask) + (this.transition.hashCode() * 31);
            }

            public String toString() {
                return "ClientEnterFullscreenFromDesktop(transition=" + this.transition + ", fromDesktopTask=" + this.fromDesktopTask + ")";
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class ClientExitFullscreenToDesktop extends PendingMixedTransition {
            private final Integer closingTopTransparentTask;
            private final int toDesktopTask;
            private final IBinder transition;

            public ClientExitFullscreenToDesktop(IBinder iBinder, int i, Integer num) {
                super(null);
                this.transition = iBinder;
                this.toDesktopTask = i;
                this.closingTopTransparentTask = num;
            }

            public static /* synthetic */ ClientExitFullscreenToDesktop copy$default(ClientExitFullscreenToDesktop clientExitFullscreenToDesktop, IBinder iBinder, int i, Integer num, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    iBinder = clientExitFullscreenToDesktop.transition;
                }
                if ((i2 & 2) != 0) {
                    i = clientExitFullscreenToDesktop.toDesktopTask;
                }
                if ((i2 & 4) != 0) {
                    num = clientExitFullscreenToDesktop.closingTopTransparentTask;
                }
                return clientExitFullscreenToDesktop.copy(iBinder, i, num);
            }

            public final IBinder component1() {
                return this.transition;
            }

            public final int component2() {
                return this.toDesktopTask;
            }

            public final Integer component3() {
                return this.closingTopTransparentTask;
            }

            public final ClientExitFullscreenToDesktop copy(IBinder iBinder, int i, Integer num) {
                return new ClientExitFullscreenToDesktop(iBinder, i, num);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof ClientExitFullscreenToDesktop)) {
                    return false;
                }
                ClientExitFullscreenToDesktop clientExitFullscreenToDesktop = (ClientExitFullscreenToDesktop) obj;
                return Intrinsics.areEqual(this.transition, clientExitFullscreenToDesktop.transition) && this.toDesktopTask == clientExitFullscreenToDesktop.toDesktopTask && Intrinsics.areEqual(this.closingTopTransparentTask, clientExitFullscreenToDesktop.closingTopTransparentTask);
            }

            public final Integer getClosingTopTransparentTask() {
                return this.closingTopTransparentTask;
            }

            public final int getToDesktopTask() {
                return this.toDesktopTask;
            }

            @Override // com.android.wm.shell.desktopmode.DesktopMixedTransitionHandler.PendingMixedTransition
            public IBinder getTransition() {
                return this.transition;
            }

            public int hashCode() {
                int iM = MonoSpline$$ExternalSyntheticOutline0.m(this.toDesktopTask, this.transition.hashCode() * 31, 31);
                Integer num = this.closingTopTransparentTask;
                return iM + (num == null ? 0 : num.hashCode());
            }

            public String toString() {
                return "ClientExitFullscreenToDesktop(transition=" + this.transition + ", toDesktopTask=" + this.toDesktopTask + ", closingTopTransparentTask=" + this.closingTopTransparentTask + ")";
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Close extends PendingMixedTransition {
            private final IBinder transition;

            public Close(IBinder iBinder) {
                super(null);
                this.transition = iBinder;
            }

            public static /* synthetic */ Close copy$default(Close close, IBinder iBinder, int i, Object obj) {
                if ((i & 1) != 0) {
                    iBinder = close.transition;
                }
                return close.copy(iBinder);
            }

            public final IBinder component1() {
                return this.transition;
            }

            public final Close copy(IBinder iBinder) {
                return new Close(iBinder);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Close) && Intrinsics.areEqual(this.transition, ((Close) obj).transition);
            }

            @Override // com.android.wm.shell.desktopmode.DesktopMixedTransitionHandler.PendingMixedTransition
            public IBinder getTransition() {
                return this.transition;
            }

            public int hashCode() {
                return this.transition.hashCode();
            }

            public String toString() {
                return "Close(transition=" + this.transition + ")";
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Minimize extends PendingMixedTransition {
            private final boolean isLastTask;
            private final int minimizingTask;
            private final IBinder transition;

            public Minimize(IBinder iBinder, int i, boolean z) {
                super(null);
                this.transition = iBinder;
                this.minimizingTask = i;
                this.isLastTask = z;
            }

            public static /* synthetic */ Minimize copy$default(Minimize minimize, IBinder iBinder, int i, boolean z, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    iBinder = minimize.transition;
                }
                if ((i2 & 2) != 0) {
                    i = minimize.minimizingTask;
                }
                if ((i2 & 4) != 0) {
                    z = minimize.isLastTask;
                }
                return minimize.copy(iBinder, i, z);
            }

            public final IBinder component1() {
                return this.transition;
            }

            public final int component2() {
                return this.minimizingTask;
            }

            public final boolean component3() {
                return this.isLastTask;
            }

            public final Minimize copy(IBinder iBinder, int i, boolean z) {
                return new Minimize(iBinder, i, z);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Minimize)) {
                    return false;
                }
                Minimize minimize = (Minimize) obj;
                return Intrinsics.areEqual(this.transition, minimize.transition) && this.minimizingTask == minimize.minimizingTask && this.isLastTask == minimize.isLastTask;
            }

            public final int getMinimizingTask() {
                return this.minimizingTask;
            }

            @Override // com.android.wm.shell.desktopmode.DesktopMixedTransitionHandler.PendingMixedTransition
            public IBinder getTransition() {
                return this.transition;
            }

            public int hashCode() {
                return Boolean.hashCode(this.isLastTask) + MonoSpline$$ExternalSyntheticOutline0.m(this.minimizingTask, this.transition.hashCode() * 31, 31);
            }

            public final boolean isLastTask() {
                return this.isLastTask;
            }

            public String toString() {
                IBinder iBinder = this.transition;
                int i = this.minimizingTask;
                boolean z = this.isLastTask;
                StringBuilder sb = new StringBuilder("Minimize(transition=");
                sb.append(iBinder);
                sb.append(", minimizingTask=");
                sb.append(i);
                sb.append(", isLastTask=");
                return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", sb, z);
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class SwitchDesk extends PendingMixedTransition {
            private final IBinder transition;

            public SwitchDesk(IBinder iBinder) {
                super(null);
                this.transition = iBinder;
            }

            public static /* synthetic */ SwitchDesk copy$default(SwitchDesk switchDesk, IBinder iBinder, int i, Object obj) {
                if ((i & 1) != 0) {
                    iBinder = switchDesk.transition;
                }
                return switchDesk.copy(iBinder);
            }

            public final IBinder component1() {
                return this.transition;
            }

            public final SwitchDesk copy(IBinder iBinder) {
                return new SwitchDesk(iBinder);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof SwitchDesk) && Intrinsics.areEqual(this.transition, ((SwitchDesk) obj).transition);
            }

            @Override // com.android.wm.shell.desktopmode.DesktopMixedTransitionHandler.PendingMixedTransition
            public IBinder getTransition() {
                return this.transition;
            }

            public int hashCode() {
                return this.transition.hashCode();
            }

            public String toString() {
                return "SwitchDesk(transition=" + this.transition + ")";
            }
        }

        public /* synthetic */ PendingMixedTransition(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public abstract IBinder getTransition();

        private PendingMixedTransition() {
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Launch extends PendingMixedTransition {
            private final Integer closingTopTransparentTask;
            private final DragEvent dragEvent;
            private final Integer exitingImmersiveTask;
            private final Integer launchingTask;
            private final IBinder transition;

            public /* synthetic */ Launch(IBinder iBinder, Integer num, Integer num2, Integer num3, DragEvent dragEvent, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(iBinder, num, num2, num3, (i & 16) != 0 ? null : dragEvent);
            }

            public static /* synthetic */ Launch copy$default(Launch launch, IBinder iBinder, Integer num, Integer num2, Integer num3, DragEvent dragEvent, int i, Object obj) {
                if ((i & 1) != 0) {
                    iBinder = launch.transition;
                }
                if ((i & 2) != 0) {
                    num = launch.launchingTask;
                }
                if ((i & 4) != 0) {
                    num2 = launch.closingTopTransparentTask;
                }
                if ((i & 8) != 0) {
                    num3 = launch.exitingImmersiveTask;
                }
                if ((i & 16) != 0) {
                    dragEvent = launch.dragEvent;
                }
                DragEvent dragEvent2 = dragEvent;
                Integer num4 = num2;
                return launch.copy(iBinder, num, num4, num3, dragEvent2);
            }

            public final IBinder component1() {
                return this.transition;
            }

            public final Integer component2() {
                return this.launchingTask;
            }

            public final Integer component3() {
                return this.closingTopTransparentTask;
            }

            public final Integer component4() {
                return this.exitingImmersiveTask;
            }

            public final DragEvent component5() {
                return this.dragEvent;
            }

            public final Launch copy(IBinder iBinder, Integer num, Integer num2, Integer num3, DragEvent dragEvent) {
                return new Launch(iBinder, num, num2, num3, dragEvent);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Launch)) {
                    return false;
                }
                Launch launch = (Launch) obj;
                return Intrinsics.areEqual(this.transition, launch.transition) && Intrinsics.areEqual(this.launchingTask, launch.launchingTask) && Intrinsics.areEqual(this.closingTopTransparentTask, launch.closingTopTransparentTask) && Intrinsics.areEqual(this.exitingImmersiveTask, launch.exitingImmersiveTask) && Intrinsics.areEqual(this.dragEvent, launch.dragEvent);
            }

            public final Integer getClosingTopTransparentTask() {
                return this.closingTopTransparentTask;
            }

            public final DragEvent getDragEvent() {
                return this.dragEvent;
            }

            public final Integer getExitingImmersiveTask() {
                return this.exitingImmersiveTask;
            }

            public final Integer getLaunchingTask() {
                return this.launchingTask;
            }

            @Override // com.android.wm.shell.desktopmode.DesktopMixedTransitionHandler.PendingMixedTransition
            public IBinder getTransition() {
                return this.transition;
            }

            public int hashCode() {
                int iHashCode = this.transition.hashCode() * 31;
                Integer num = this.launchingTask;
                int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
                Integer num2 = this.closingTopTransparentTask;
                int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
                Integer num3 = this.exitingImmersiveTask;
                int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
                DragEvent dragEvent = this.dragEvent;
                return iHashCode4 + (dragEvent != null ? dragEvent.hashCode() : 0);
            }

            public String toString() {
                return "Launch(transition=" + this.transition + ", launchingTask=" + this.launchingTask + ", closingTopTransparentTask=" + this.closingTopTransparentTask + ", exitingImmersiveTask=" + this.exitingImmersiveTask + ", dragEvent=" + this.dragEvent + ")";
            }

            public Launch(IBinder iBinder, Integer num, Integer num2, Integer num3, DragEvent dragEvent) {
                super(null);
                this.transition = iBinder;
                this.launchingTask = num;
                this.closingTopTransparentTask = num2;
                this.exitingImmersiveTask = num3;
                this.dragEvent = dragEvent;
            }
        }
    }
}
