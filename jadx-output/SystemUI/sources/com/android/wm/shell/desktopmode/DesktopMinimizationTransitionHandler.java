package com.android.wm.shell.desktopmode;

import android.animation.Animator;
import android.app.ActivityManager;
import android.content.Context;
import android.os.Handler;
import android.os.IBinder;
import android.os.SystemProperties;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerTransaction;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.TransitionUtil;
import com.android.wm.shell.shared.animation.MinimizeAnimator;
import com.android.wm.shell.transition.Transitions;
import java.lang.invoke.VarHandle;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SpreadBuilder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DesktopMinimizationTransitionHandler implements Transitions.TransitionHandler {

    @Deprecated
    public static final String TAG = "DesktopMinimizationTransitionHandler";
    private final ShellExecutor animExecutor;
    private final Handler animHandler;
    private final DisplayController displayController;
    private final ShellExecutor mainExecutor;
    private static final Companion Companion = new Companion(null);
    private static final Duration TASK_LIMIT_ANIM_START_DELAY = Duration.ofMillis(SystemProperties.getLong("persist.wm.debug.desktop_transitions.minimize.start_delay_ms", 0));

    public DesktopMinimizationTransitionHandler(ShellExecutor shellExecutor, ShellExecutor shellExecutor2, DisplayController displayController, Handler handler) {
        this.mainExecutor = shellExecutor;
        this.animExecutor = shellExecutor2;
        this.displayController = displayController;
        this.animHandler = handler;
    }

    private final Animator createMinimizeAnimation(TransitionInfo.Change change, SurfaceControl.Transaction transaction, Function1 function1, Duration duration) {
        SurfaceControl.Transaction transaction2 = new SurfaceControl.Transaction();
        transaction.hide(change.getLeash());
        ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
        Context displayContext = taskInfo != null ? this.displayController.getDisplayContext(taskInfo.displayId) : null;
        if (displayContext != null) {
            return MinimizeAnimator.create(displayContext, change, transaction2, function1, InteractionJankMonitor.getInstance(), this.animHandler, duration);
        }
        Companion companion = Companion;
        ActivityManager.RunningTaskInfo taskInfo2 = change.getTaskInfo();
        Integer numValueOf = taskInfo2 != null ? Integer.valueOf(taskInfo2.taskId) : null;
        ActivityManager.RunningTaskInfo taskInfo3 = change.getTaskInfo();
        companion.logW("displayContext is null for taskId=%d, displayId=%d", numValueOf, taskInfo3 != null ? Integer.valueOf(taskInfo3.displayId) : null);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startAnimation$lambda$0(DesktopMinimizationTransitionHandler desktopMinimizationTransitionHandler, final List list, final Transitions.TransitionFinishCallback transitionFinishCallback, final Animator animator) {
        desktopMinimizationTransitionHandler.mainExecutor.execute(new Runnable() { // from class: com.android.wm.shell.desktopmode.DesktopMinimizationTransitionHandler$startAnimation$onAnimFinish$1$1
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
    public static final boolean startAnimation$lambda$1(TransitionInfo transitionInfo, TransitionInfo.Change change) {
        if (change.getMode() == transitionInfo.getType()) {
            return true;
        }
        if (transitionInfo.getType() == 1020 && change.getMode() == 4) {
            return true;
        }
        return transitionInfo.getType() == 1113 && change.getMode() == 4;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
        return null;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public boolean startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        if (!TransitionUtil.isClosingType(transitionInfo.getType()) && transitionInfo.getType() != 1020 && transitionInfo.getType() != 1113) {
            return false;
        }
        final ArrayList arrayList = new ArrayList();
        DesktopMinimizationTransitionHandler$$ExternalSyntheticLambda0 desktopMinimizationTransitionHandler$$ExternalSyntheticLambda0 = new DesktopMinimizationTransitionHandler$$ExternalSyntheticLambda0();
        desktopMinimizationTransitionHandler$$ExternalSyntheticLambda0.f$0 = this;
        desktopMinimizationTransitionHandler$$ExternalSyntheticLambda0.f$1 = arrayList;
        desktopMinimizationTransitionHandler$$ExternalSyntheticLambda0.f$2 = transitionFinishCallback;
        VarHandle.storeStoreFence();
        DesktopMinimizationTransitionHandler$$ExternalSyntheticLambda1 desktopMinimizationTransitionHandler$$ExternalSyntheticLambda1 = new DesktopMinimizationTransitionHandler$$ExternalSyntheticLambda1();
        desktopMinimizationTransitionHandler$$ExternalSyntheticLambda1.f$0 = transitionInfo;
        VarHandle.storeStoreFence();
        Duration duration = transitionInfo.getType() == 1113 ? TASK_LIMIT_ANIM_START_DELAY : Duration.ZERO;
        List changes = transitionInfo.getChanges();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : changes) {
            TransitionInfo.Change change = (TransitionInfo.Change) obj;
            change.getClass();
            if (((Boolean) desktopMinimizationTransitionHandler$$ExternalSyntheticLambda1.invoke(change)).booleanValue()) {
                arrayList2.add(obj);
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
            duration.getClass();
            Animator animatorCreateMinimizeAnimation = createMinimizeAnimation(change2, transaction2, desktopMinimizationTransitionHandler$$ExternalSyntheticLambda0, duration);
            if (animatorCreateMinimizeAnimation != null) {
                arrayList3.add(animatorCreateMinimizeAnimation);
            }
        }
        CollectionsKt__MutableCollectionsKt.addAll(arrayList, arrayList3);
        if (arrayList.isEmpty()) {
            return false;
        }
        transaction.apply();
        this.animExecutor.execute(new Runnable() { // from class: com.android.wm.shell.desktopmode.DesktopMinimizationTransitionHandler.startAnimation.3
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

        /* JADX INFO: Access modifiers changed from: private */
        public final void logW(String str, Object... objArr) {
            ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
            String strM = FileProvider$$ExternalSyntheticOutline0.m("%s: ", str);
            SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, DesktopMinimizationTransitionHandler.TAG, objArr);
            ProtoLog.w(shellProtoLogGroup, strM, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
        }

        private Companion() {
        }
    }
}
