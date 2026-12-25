package com.android.wm.shell.desktopmode.clientfullscreenrequest;

import android.app.ActivityManager;
import android.app.WindowConfiguration;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.IBinder;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerTransaction;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.wm.shell.common.ClientFullscreenRequestController;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.desktopmode.DesktopModeEventLogger;
import com.android.wm.shell.desktopmode.DesktopTasksController;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.RunOnTransitStart;
import com.android.wm.shell.desktopmode.animation.DesktopToFullscreenTaskAnimator;
import com.android.wm.shell.desktopmode.animation.EnterDesktopTaskAnimator;
import com.android.wm.shell.desktopmode.data.DesktopRepository;
import com.android.wm.shell.desktopmode.desktopwallpaperactivity.DesktopWallpaperActivityTokenProvider;
import com.android.wm.shell.desktopmode.multidesks.DesksController;
import com.android.wm.shell.desktopmode.multidesks.DesksOrganizer;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.TransitionUtil;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.OnTaskResizeAnimationListener;
import com.android.wm.shell.windowdecor.extension.TaskInfoKt;
import java.util.Iterator;
import java.util.Optional;
import java.util.Set;
import java.util.function.Consumer;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SpreadBuilder;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class DesktopFullscreenRequestHandler implements ClientFullscreenRequestController.FullscreenRequestHandler {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "DesktopFullscreenRequestHandler";
    private final Optional<ClientFullscreenRequestController> clientFullscreenRequestController;
    private final Context context;
    private final DesksController desksController;
    private final DesksOrganizer desksOrganizer;
    public DesktopTasksController desktopTasksController;
    private final DesktopUserRepositories desktopUserRepositories;
    private final DesktopWallpaperActivityTokenProvider desktopWallpaperActivityTokenProvider;
    private final DisplayController displayController;
    private final String name;
    private OnTaskResizeAnimationListener onTaskResizeAnimationListener;
    private final Function0 transactionSupplier;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.desktopmode.clientfullscreenrequest.DesktopFullscreenRequestHandler$handleExitFullscreen$1, reason: invalid class name */
    /* loaded from: classes7.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ ClientFullscreenRequestController.FullscreenRequestHandler.EnterResult.Approved.RestorableState $restorableState;
        final /* synthetic */ ActivityManager.RunningTaskInfo $task;
        final /* synthetic */ IBinder $transition;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ActivityManager.RunningTaskInfo runningTaskInfo, ClientFullscreenRequestController.FullscreenRequestHandler.EnterResult.Approved.RestorableState restorableState, IBinder iBinder, Continuation continuation) {
            super(2, continuation);
            this.$task = runningTaskInfo;
            this.$restorableState = restorableState;
            this.$transition = iBinder;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return DesktopFullscreenRequestHandler.this.new AnonymousClass1(this.$task, this.$restorableState, this.$transition, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            DesktopRepository desktopRepository;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DesktopRepository profile = DesktopFullscreenRequestHandler.this.desktopUserRepositories.getProfile(this.$task.userId);
                Integer activeDeskId = profile.getActiveDeskId(this.$task.displayId);
                Integer deskIdFromTaskInfo = DesktopFullscreenRequestHandler.this.desksOrganizer.getDeskIdFromTaskInfo(this.$task);
                DesktopFullscreenRequestHandler.this.logV("handleExitFullscreen taskId=%d displayId=%d winMode=%s activeDesk=%d deskIdFromTaskInfo=%d restorableState=%s", Boxing.boxInt(this.$task.taskId), Boxing.boxInt(this.$task.displayId), WindowConfiguration.windowingModeToString(this.$task.getWindowingMode()), activeDeskId, deskIdFromTaskInfo, this.$restorableState);
                ClientFullscreenRequestController.FullscreenRequestHandler.EnterResult.Approved.RestorableState restorableState = this.$restorableState;
                if (restorableState == null) {
                    DesktopFullscreenRequestHandler.this.logI("handleExitFullscreen with null restorable state, ignoring", new Object[0]);
                    return null;
                }
                boolean z = restorableState instanceof ClientFullscreenRequestController.FullscreenRequestHandler.EnterResult.Approved.RestorableState.Desktop;
                DesktopFullscreenRequestHandler desktopFullscreenRequestHandler = DesktopFullscreenRequestHandler.this;
                if (!z) {
                    desktopFullscreenRequestHandler.logI("handleExitFullscreen for non-desktop state, ignoring", new Object[0]);
                    return null;
                }
                this.L$0 = profile;
                this.L$1 = SpillingKt.nullOutSpilledVariable(activeDeskId);
                this.L$2 = SpillingKt.nullOutSpilledVariable(deskIdFromTaskInfo);
                this.label = 1;
                Object exitTargetDeskId = desktopFullscreenRequestHandler.getExitTargetDeskId(this.$task, (ClientFullscreenRequestController.FullscreenRequestHandler.EnterResult.Approved.RestorableState.Desktop) restorableState, profile, this);
                if (exitTargetDeskId == coroutine_suspended) {
                    return coroutine_suspended;
                }
                desktopRepository = profile;
                obj = exitTargetDeskId;
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                desktopRepository = (DesktopRepository) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            Integer num = (Integer) obj;
            if (num == null) {
                DesktopFullscreenRequestHandler.this.logI("handleExitFullscreen but could not find a target desk, rejecting", new Object[0]);
                return new ClientFullscreenRequestController.FullscreenRequestHandler.ExitResult.Failed(4, DesktopFullscreenRequestHandler.this);
            }
            WindowContainerTransaction windowContainerTransactionHandleFreeformTaskPlacement = DesktopFullscreenRequestHandler.this.getDesktopTasksController().handleFreeformTaskPlacement(this.$task, this.$transition, desktopRepository.getDisplayForDesk(num.intValue()), num, ((ClientFullscreenRequestController.FullscreenRequestHandler.EnterResult.Approved.RestorableState.Desktop) this.$restorableState).getBounds(), 6, DesktopModeEventLogger.Companion.EnterReason.CLIENT_REQUEST_EXIT_FULLSCREEN, true);
            DesktopFullscreenRequestHandler desktopFullscreenRequestHandler2 = DesktopFullscreenRequestHandler.this;
            if (windowContainerTransactionHandleFreeformTaskPlacement != null) {
                return new ClientFullscreenRequestController.FullscreenRequestHandler.ExitResult.Approved(windowContainerTransactionHandleFreeformTaskPlacement, desktopFullscreenRequestHandler2);
            }
            desktopFullscreenRequestHandler2.logI("handleExitFullscreen but placement failed, rejecting", new Object[0]);
            return new ClientFullscreenRequestController.FullscreenRequestHandler.ExitResult.Failed(4, DesktopFullscreenRequestHandler.this);
        }
    }

    public DesktopFullscreenRequestHandler(ShellInit shellInit, Context context, DesktopUserRepositories desktopUserRepositories, DesksOrganizer desksOrganizer, DesksController desksController, DesktopWallpaperActivityTokenProvider desktopWallpaperActivityTokenProvider, DisplayController displayController, Optional<ClientFullscreenRequestController> optional, Function0 function0) {
        this.context = context;
        this.desktopUserRepositories = desktopUserRepositories;
        this.desksOrganizer = desksOrganizer;
        this.desksController = desksController;
        this.desktopWallpaperActivityTokenProvider = desktopWallpaperActivityTokenProvider;
        this.displayController = displayController;
        this.clientFullscreenRequestController = optional;
        this.transactionSupplier = function0;
        shellInit.addInitCallback(new Runnable() { // from class: com.android.wm.shell.desktopmode.clientfullscreenrequest.DesktopFullscreenRequestHandler.2
            @Override // java.lang.Runnable
            public final void run() {
                DesktopFullscreenRequestHandler.this.onInit();
            }
        }, this);
        this.name = TAG;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SurfaceControl.Transaction _init_$lambda$0() {
        return new SurfaceControl.Transaction();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getExitTargetDeskId(ActivityManager.RunningTaskInfo runningTaskInfo, ClientFullscreenRequestController.FullscreenRequestHandler.EnterResult.Approved.RestorableState.Desktop desktop, DesktopRepository desktopRepository, Continuation continuation) {
        int originalDeskId = desktop.getOriginalDeskId();
        Set<Integer> deskIds = desktopRepository.getDeskIds(runningTaskInfo.displayId);
        if (deskIds.contains(Boxing.boxInt(originalDeskId))) {
            return Boxing.boxInt(originalDeskId);
        }
        if (deskIds.isEmpty()) {
            if (DesksController.canCreateDeskInDisplay$default(this.desksController, runningTaskInfo.displayId, runningTaskInfo.userId, false, 4, null)) {
                logI("getExitTargetDeskId original desk does not exist, creating a new one", new Object[0]);
                return DesktopTasksController.createDeskSuspending$default(getDesktopTasksController(), runningTaskInfo.displayId, runningTaskInfo.userId, false, continuation, 4, null);
            }
            logW("getExitTargetDeskId original desk does not exist and can't create new one", new Object[0]);
            return null;
        }
        logI("getExitTargetDeskId original desk does not exist, falling back to the default", new Object[0]);
        Integer defaultDeskId = desktopRepository.getDefaultDeskId(runningTaskInfo.displayId);
        if (defaultDeskId != null) {
            return defaultDeskId;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("Expected a default desk to exist after having checked at least 1 desk exists");
        return null;
    }

    private final boolean isDeskChange(TransitionInfo.Change change) {
        ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
        if (taskInfo == null) {
            return false;
        }
        return this.desktopUserRepositories.getProfile(taskInfo.userId).getDeskIds(taskInfo.displayId).contains(Integer.valueOf(taskInfo.taskId));
    }

    private final boolean isDesktopTaskChange(TransitionInfo.Change change) {
        ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
        if (taskInfo == null) {
            return false;
        }
        return this.desktopUserRepositories.getProfile(taskInfo.userId).isActiveTask(taskInfo.taskId);
    }

    private final boolean isDesktopWallpaper(TransitionInfo.Change change) {
        ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
        if (taskInfo == null) {
            return false;
        }
        return Intrinsics.areEqual(this.desktopWallpaperActivityTokenProvider.getToken(taskInfo.displayId), taskInfo.token);
    }

    private final boolean isHomeChange(TransitionInfo.Change change) {
        ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
        return taskInfo != null && taskInfo.getActivityType() == 2;
    }

    private final boolean isWallpaper(TransitionInfo.Change change) {
        return TransitionUtil.isWallpaper(change);
    }

    private final void logE(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strM = FileProvider$$ExternalSyntheticOutline0.m("%s: ", str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, TAG, objArr);
        ProtoLog.e(shellProtoLogGroup, strM, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logI(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strM = FileProvider$$ExternalSyntheticOutline0.m("%s: ", str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, TAG, objArr);
        ProtoLog.i(shellProtoLogGroup, strM, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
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
    public final void onInit() {
        this.clientFullscreenRequestController.ifPresent(new Consumer() { // from class: com.android.wm.shell.desktopmode.clientfullscreenrequest.DesktopFullscreenRequestHandler.onInit.1
            @Override // java.util.function.Consumer
            public final void accept(ClientFullscreenRequestController clientFullscreenRequestController) {
                clientFullscreenRequestController.addHandler(DesktopFullscreenRequestHandler.this);
            }
        });
    }

    public final DesktopTasksController getDesktopTasksController() {
        DesktopTasksController desktopTasksController = this.desktopTasksController;
        if (desktopTasksController != null) {
            return desktopTasksController;
        }
        return null;
    }

    @Override // com.android.wm.shell.common.ClientFullscreenRequestController.FullscreenRequestHandler
    public String getName() {
        return this.name;
    }

    public final OnTaskResizeAnimationListener getOnTaskResizeAnimationListener() {
        return this.onTaskResizeAnimationListener;
    }

    @Override // com.android.wm.shell.common.ClientFullscreenRequestController.FullscreenRequestHandler
    public ClientFullscreenRequestController.FullscreenRequestHandler.EnterResult handleEnterFullscreen(IBinder iBinder, ActivityManager.RunningTaskInfo runningTaskInfo) {
        boolean zIsActiveTaskInDesk;
        DesktopRepository profile = this.desktopUserRepositories.getProfile(runningTaskInfo.userId);
        Integer activeDeskId = profile.getActiveDeskId(runningTaskInfo.displayId);
        if (activeDeskId != null) {
            zIsActiveTaskInDesk = profile.isActiveTaskInDesk(runningTaskInfo.taskId, activeDeskId.intValue());
        } else {
            zIsActiveTaskInDesk = false;
        }
        Integer deskIdFromTaskInfo = this.desksOrganizer.getDeskIdFromTaskInfo(runningTaskInfo);
        logV("handleEnterFullscreen taskId=%d displayId=%d winMode=%s activeDesk=%d isActiveTaskInDesk=%b deskIdFromTaskInfo=%d", Integer.valueOf(runningTaskInfo.taskId), Integer.valueOf(runningTaskInfo.displayId), WindowConfiguration.windowingModeToString(runningTaskInfo.getWindowingMode()), activeDeskId, Boolean.valueOf(zIsActiveTaskInDesk), deskIdFromTaskInfo);
        if (!zIsActiveTaskInDesk || !Intrinsics.areEqual(activeDeskId, deskIdFromTaskInfo)) {
            logI("handleEnterFullscreen task must be in active desk but wasn't, ignoring", new Object[0]);
            return null;
        }
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        RunOnTransitStart runOnTransitStartAddMoveToFullscreenChanges$default = DesktopTasksController.addMoveToFullscreenChanges$default(getDesktopTasksController(), windowContainerTransaction, runningTaskInfo, true, 0, false, DesktopModeEventLogger.Companion.ExitReason.CLIENT_REQUEST_ENTER_FULLSCREEN, 24, null);
        if (runOnTransitStartAddMoveToFullscreenChanges$default != null) {
            runOnTransitStartAddMoveToFullscreenChanges$default.invoke(iBinder);
        }
        if (activeDeskId != null) {
            return new ClientFullscreenRequestController.FullscreenRequestHandler.EnterResult.Approved(windowContainerTransaction, this, new ClientFullscreenRequestController.FullscreenRequestHandler.EnterResult.Approved.RestorableState.Desktop(activeDeskId.intValue(), runningTaskInfo.configuration.windowConfiguration.getBounds()));
        }
        Path$$ExternalSyntheticBUOutline0.m("Required value was null.");
        return null;
    }

    @Override // com.android.wm.shell.common.ClientFullscreenRequestController.FullscreenRequestHandler
    public ClientFullscreenRequestController.FullscreenRequestHandler.ExitResult handleExitFullscreen(IBinder iBinder, ActivityManager.RunningTaskInfo runningTaskInfo, ClientFullscreenRequestController.FullscreenRequestHandler.EnterResult.Approved.RestorableState restorableState) {
        return (ClientFullscreenRequestController.FullscreenRequestHandler.ExitResult) BuildersKt.runBlocking(EmptyCoroutineContext.INSTANCE, new AnonymousClass1(runningTaskInfo, restorableState, iBinder, null));
    }

    public final WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
        ActivityManager.RunningTaskInfo triggerTask;
        if (!shouldHandleRequest(transitionRequestInfo) || (triggerTask = transitionRequestInfo.getTriggerTask()) == null) {
            return null;
        }
        int type = transitionRequestInfo.getType();
        int i = triggerTask.userId;
        DesktopRepository profile = this.desktopUserRepositories.getProfile(i);
        int i2 = triggerTask.taskId;
        int i3 = triggerTask.displayId;
        Integer activeDeskId = profile.getActiveDeskId(i3);
        Integer deskIdFromTaskInfo = this.desksOrganizer.getDeskIdFromTaskInfo(triggerTask);
        logV("handleRequest taskId=%d displayId=%d activeDeskId=%d taskDeskId=%d userId=%d", Integer.valueOf(i2), Integer.valueOf(i3), activeDeskId, deskIdFromTaskInfo, Integer.valueOf(i));
        if (!TaskInfoKt.isFullscreen(triggerTask)) {
            if (triggerTask.isFreeform()) {
                return DesktopTasksController.handleFreeformTaskPlacement$default(getDesktopTasksController(), triggerTask, iBinder, i3, deskIdFromTaskInfo, null, type, DesktopModeEventLogger.Companion.EnterReason.CLIENT_REQUEST_EXIT_FULLSCREEN, false, 128, null);
            }
            logE("Unsupported mode=%d", Integer.valueOf(triggerTask.getWindowingMode()));
            return null;
        }
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        RunOnTransitStart runOnTransitStartAddMoveToFullscreenChanges$default = DesktopTasksController.addMoveToFullscreenChanges$default(getDesktopTasksController(), windowContainerTransaction, triggerTask, true, 0, true, DesktopModeEventLogger.Companion.ExitReason.CLIENT_REQUEST_ENTER_FULLSCREEN, 8, null);
        if (runOnTransitStartAddMoveToFullscreenChanges$default != null) {
            runOnTransitStartAddMoveToFullscreenChanges$default.invoke(iBinder);
        }
        return windowContainerTransaction;
    }

    public final void setDesktopTasksController(DesktopTasksController desktopTasksController) {
        this.desktopTasksController = desktopTasksController;
    }

    public final void setOnTaskResizeAnimationListener(OnTaskResizeAnimationListener onTaskResizeAnimationListener) {
        this.onTaskResizeAnimationListener = onTaskResizeAnimationListener;
    }

    public final boolean shouldHandleRequest(TransitionRequestInfo transitionRequestInfo) {
        return false;
    }

    public void startEnterFullscreenFromDesktopAnimation(int i, IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        Object next;
        logV("startEnterFullscreenFromDesktopAnimation taskId=%d transition=%s", Integer.valueOf(i), iBinder);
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
        if (next == null) {
            Path$$ExternalSyntheticBUOutline0.m("The task moving to fullscreen must exist in the transition");
        } else {
            DesktopToFullscreenTaskAnimator.animate$default(new DesktopToFullscreenTaskAnimator(this.context, this.transactionSupplier, this.displayController, this.onTaskResizeAnimationListener), (TransitionInfo.Change) next, transaction, transitionFinishCallback, null, null, 24, null);
        }
    }

    public void startExitFullscreenToDesktopAnimation(int i, IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        int i2;
        ActivityManager.RunningTaskInfo taskInfo;
        logV("startExitFullscreenToDesktopAnimation taskId=%d transition=%s", Integer.valueOf(i), iBinder);
        int size = transitionInfo.getChanges().size() * 4;
        int size2 = transitionInfo.getChanges().size() * 3;
        int size3 = transitionInfo.getChanges().size() * 2;
        int size4 = transitionInfo.getChanges().size();
        TransitionInfo.Change change = null;
        for (IndexedValue indexedValue : CollectionsKt___CollectionsKt.withIndex(transitionInfo.getChanges())) {
            int i3 = indexedValue.index;
            TransitionInfo.Change change2 = (TransitionInfo.Change) indexedValue.value;
            SurfaceControl leash = change2.getLeash();
            Rect startAbsBounds = change2.getStartAbsBounds();
            Rect endAbsBounds = change2.getEndAbsBounds();
            Point endRelOffset = change2.getEndRelOffset();
            boolean zIsDesktopTaskChange = isDesktopTaskChange(change2);
            boolean zIsDeskChange = isDeskChange(change2);
            boolean zIsHomeChange = isHomeChange(change2);
            boolean zIsDesktopWallpaper = isDesktopWallpaper(change2);
            boolean zIsWallpaper = isWallpaper(change2);
            int i4 = size;
            if (!zIsDesktopTaskChange || (taskInfo = change2.getTaskInfo()) == null) {
                i2 = size2;
            } else {
                i2 = size2;
                if (taskInfo.taskId == i) {
                    change = change2;
                }
            }
            if (zIsDesktopTaskChange) {
                transaction.setLayer(leash, i4 - i3).setPosition(leash, startAbsBounds.left, startAbsBounds.top).setWindowCrop(leash, startAbsBounds.width(), startAbsBounds.height()).show(leash);
            } else if (zIsDeskChange) {
                transaction.setLayer(leash, i2 - i3).setPosition(leash, endRelOffset.x, endRelOffset.y).setWindowCrop(leash, endAbsBounds.width(), endAbsBounds.height()).show(leash);
            } else if (zIsHomeChange || zIsDesktopWallpaper) {
                transaction.setLayer(leash, size3 - i3).setPosition(leash, endRelOffset.x, endRelOffset.y).setWindowCrop(leash, endAbsBounds.width(), endAbsBounds.height()).show(leash);
            } else if (zIsWallpaper) {
                transaction.setLayer(leash, size4 - i3).setPosition(leash, endRelOffset.x, endRelOffset.y).setWindowCrop(leash, endAbsBounds.width(), endAbsBounds.height()).show(leash);
            } else {
                logW("Unexpected change: %s", change2);
            }
            size = i4;
            size2 = i2;
        }
        if (change != null) {
            EnterDesktopTaskAnimator.animate$default(new EnterDesktopTaskAnimator(this.context, this.transactionSupplier, this.onTaskResizeAnimationListener), change, transaction, transaction2, transitionFinishCallback, null, 16, null);
        } else {
            Path$$ExternalSyntheticBUOutline0.m("The task moving to desktop must exist in the transition");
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

    public DesktopFullscreenRequestHandler(ShellInit shellInit, Context context, DesktopUserRepositories desktopUserRepositories, DesksOrganizer desksOrganizer, DesksController desksController, DesktopWallpaperActivityTokenProvider desktopWallpaperActivityTokenProvider, DisplayController displayController, Optional<ClientFullscreenRequestController> optional) {
        this(shellInit, context, desktopUserRepositories, desksOrganizer, desksController, desktopWallpaperActivityTokenProvider, displayController, optional, new DesktopFullscreenRequestHandler$$ExternalSyntheticLambda0());
    }
}
