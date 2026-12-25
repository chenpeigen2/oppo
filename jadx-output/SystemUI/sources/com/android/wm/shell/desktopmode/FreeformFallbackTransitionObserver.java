package com.android.wm.shell.desktopmode;

import android.app.ActivityManager;
import android.app.TaskInfo;
import android.window.TransitionInfo;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.desktopmode.multidesks.DesksController;
import com.android.wm.shell.desktopmode.multidesks.DesksOrganizer;
import com.android.wm.shell.pinnedlayer.phone.PinnedLayerController;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.TransitionUtil;
import com.android.wm.shell.shared.annotations.ShellMainThreadImmediate;
import com.android.wm.shell.shared.desktopmode.DesktopConfig;
import com.android.wm.shell.transition.Transitions;
import com.oplus.transition.ShellContinuousTransitionController;
import dagger.Lazy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class FreeformFallbackTransitionObserver {
    private final DesksController desksController;
    private final DesksOrganizer desksOrganizer;
    private final DesktopConfig desktopConfig;
    private final Lazy desktopTasksControllerLazy;
    private final DesktopUserRepositories desktopUserRepositories;
    private final Optional<FreeformFallbackTransitionHandler> freeformFallbackTransitionHandler;
    private final CoroutineScope mainScopeImmediate;
    private final Optional<PinnedLayerController> pinnedLayerController;
    private final Transitions transitions;

    public FreeformFallbackTransitionObserver(Transitions transitions, @ShellMainThreadImmediate CoroutineScope coroutineScope, Optional<PinnedLayerController> optional, Lazy lazy, DesktopUserRepositories desktopUserRepositories, DesksOrganizer desksOrganizer, DesksController desksController, DesktopConfig desktopConfig, Optional<FreeformFallbackTransitionHandler> optional2) {
        this.transitions = transitions;
        this.mainScopeImmediate = coroutineScope;
        this.pinnedLayerController = optional;
        this.desktopTasksControllerLazy = lazy;
        this.desktopUserRepositories = desktopUserRepositories;
        this.desksOrganizer = desksOrganizer;
        this.desksController = desksController;
        this.desktopConfig = desktopConfig;
        this.freeformFallbackTransitionHandler = optional2;
    }

    private final boolean isOpeningOrToTop(TransitionInfo.Change change) {
        return TransitionUtil.isOpeningMode(change.getMode()) || isToTop(change);
    }

    private final boolean isToTop(TransitionInfo.Change change) {
        return change.getMode() == 3 || change.hasFlags(ShellContinuousTransitionController.TRANSIT_FLAG_VIEW_SEAMLESS_REMOTE);
    }

    private final List<TransitionInfo.Change> potentialOrphanFreeformTasks(TransitionInfo transitionInfo) {
        List changes = transitionInfo.getChanges();
        ArrayList arrayList = new ArrayList();
        for (Object obj : changes) {
            TransitionInfo.Change change = (TransitionInfo.Change) obj;
            ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
            if (taskInfo == null || !taskInfo.isFreeform()) {
                taskInfo = null;
            }
            if (taskInfo != null && !this.desksOrganizer.isDeskChange(change) && isOpeningOrToTop(change)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final void onTransitionReady(TransitionInfo transitionInfo) {
        int i;
        final DesktopTasksController desktopTasksController = (DesktopTasksController) ((Optional) this.desktopTasksControllerLazy.get()).orElse(null);
        if (desktopTasksController == null) {
            return;
        }
        List<TransitionInfo.Change> listPotentialOrphanFreeformTasks = potentialOrphanFreeformTasks(transitionInfo);
        if (listPotentialOrphanFreeformTasks.isEmpty()) {
            return;
        }
        final ArrayList arrayList = new ArrayList();
        Iterator<TransitionInfo.Change> it = listPotentialOrphanFreeformTasks.iterator();
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            ActivityManager.RunningTaskInfo taskInfo = it.next().getTaskInfo();
            if (taskInfo != null && !this.desktopUserRepositories.getProfile(taskInfo.userId).isActiveTask(taskInfo.taskId)) {
                PinnedLayerController pinnedLayerControllerOrElse = this.pinnedLayerController.orElse(null);
                if (!(pinnedLayerControllerOrElse != null ? pinnedLayerControllerOrElse.isPinned(taskInfo.taskId) : false)) {
                    arrayList.add(taskInfo);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            arrayList2.add(Integer.valueOf(((TaskInfo) obj).taskId));
        }
        ProtoLog.wtf(shellProtoLogGroup, "FreeformFallbackTransitionObserver: A freeform task(s)=%s launched outside a desk and is not pinned, forcing them into desktop.", new Object[]{arrayList2});
        this.transitions.runOnIdle(new Runnable() { // from class: com.android.wm.shell.desktopmode.FreeformFallbackTransitionObserver.onTransitionReady.2

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.wm.shell.desktopmode.FreeformFallbackTransitionObserver$onTransitionReady$2$1, reason: invalid class name */
            final class AnonymousClass1 extends SuspendLambda implements Function2 {
                final /* synthetic */ DesktopTasksController $deskTasksController;
                final /* synthetic */ List<TaskInfo> $pendingMoveToDeskTasks;
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                Object L$5;
                int label;
                final /* synthetic */ FreeformFallbackTransitionObserver this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(List<TaskInfo> list, FreeformFallbackTransitionObserver freeformFallbackTransitionObserver, DesktopTasksController desktopTasksController, Continuation continuation) {
                    super(2, continuation);
                    this.$pendingMoveToDeskTasks = list;
                    this.this$0 = freeformFallbackTransitionObserver;
                    this.$deskTasksController = desktopTasksController;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass1(this.$pendingMoveToDeskTasks, this.this$0, this.$deskTasksController, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:11:0x0057  */
                /* JADX WARN: Removed duplicated region for block: B:20:0x00ba  */
                /* JADX WARN: Removed duplicated region for block: B:21:0x00ce  */
                /* JADX WARN: Removed duplicated region for block: B:30:0x014a  */
                /* JADX WARN: Type inference failed for: r4v6, types: [java.util.Set] */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x00a0 -> B:17:0x00a6). Please report as a decompilation issue!!! */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x00b2 -> B:19:0x00b8). Please report as a decompilation issue!!! */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object invokeSuspend(java.lang.Object r30) {
                    /*
                        Method dump skipped, instructions count: 390
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.FreeformFallbackTransitionObserver.AnonymousClass2.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
                }
            }

            @Override // java.lang.Runnable
            public final void run() {
                BuildersKt.launch$default(FreeformFallbackTransitionObserver.this.mainScopeImmediate, null, null, new AnonymousClass1(arrayList, FreeformFallbackTransitionObserver.this, desktopTasksController, null), 3);
            }
        });
    }
}
