package com.android.systemui.mediaprojection.taskswitcher.ui.viewmodel;

import android.app.ActivityManager;
import com.android.systemui.mediaprojection.taskswitcher.domain.interactor.TaskSwitchInteractor;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class TaskSwitcherNotificationViewModel {
    public static final Companion Companion = new Companion();
    public static final long NOTIFICATION_MAX_SHOW_DURATION;
    private static final String TAG = "TaskSwitchNotifVM";
    private final CoroutineDispatcher backgroundDispatcher;
    private final TaskSwitchInteractor interactor;
    private final Flow uiState;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: getNOTIFICATION_MAX_SHOW_DURATION-UwyO8pc$annotations, reason: not valid java name */
        public static /* synthetic */ void m6124getNOTIFICATION_MAX_SHOW_DURATIONUwyO8pc$annotations() {
        }

        /* renamed from: getNOTIFICATION_MAX_SHOW_DURATION-UwyO8pc, reason: not valid java name */
        public final long m6125getNOTIFICATION_MAX_SHOW_DURATIONUwyO8pc() {
            return TaskSwitcherNotificationViewModel.NOTIFICATION_MAX_SHOW_DURATION;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.mediaprojection.taskswitcher.ui.viewmodel.TaskSwitcherNotificationViewModel$onGoBackToTaskClicked$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ ActivityManager.RunningTaskInfo $task;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(ActivityManager.RunningTaskInfo runningTaskInfo, Continuation continuation) {
            super(2, continuation);
            this.$task = runningTaskInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return TaskSwitcherNotificationViewModel.this.new AnonymousClass2(this.$task, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                TaskSwitchInteractor taskSwitchInteractor = TaskSwitcherNotificationViewModel.this.interactor;
                ActivityManager.RunningTaskInfo runningTaskInfo = this.$task;
                this.label = 1;
                if (taskSwitchInteractor.goBackToTask(runningTaskInfo, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    static {
        Duration.Companion companion = Duration.Companion;
        NOTIFICATION_MAX_SHOW_DURATION = DurationKt.toDuration(5, DurationUnit.SECONDS);
    }

    public TaskSwitcherNotificationViewModel(TaskSwitchInteractor taskSwitchInteractor, CoroutineDispatcher coroutineDispatcher) {
        this.interactor = taskSwitchInteractor;
        this.backgroundDispatcher = coroutineDispatcher;
        Flow taskSwitchChanges = taskSwitchInteractor.getTaskSwitchChanges();
        TaskSwitcherNotificationViewModel$special$$inlined$map$1 taskSwitcherNotificationViewModel$special$$inlined$map$1 = new TaskSwitcherNotificationViewModel$special$$inlined$map$1();
        taskSwitcherNotificationViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = taskSwitchChanges;
        VarHandle.storeStoreFence();
        this.uiState = FlowKt.transformLatest(taskSwitcherNotificationViewModel$special$$inlined$map$1, new TaskSwitcherNotificationViewModel$uiState$2(3, null));
    }

    public final Flow getUiState() {
        return this.uiState;
    }

    public final Object onGoBackToTaskClicked(ActivityManager.RunningTaskInfo runningTaskInfo, Continuation continuation) {
        Object objWithContext = BuildersKt.withContext(this.backgroundDispatcher, new AnonymousClass2(runningTaskInfo, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    public final Object onSwitchTaskClicked(ActivityManager.RunningTaskInfo runningTaskInfo, Continuation continuation) {
        Object objSwitchProjectedTask = this.interactor.switchProjectedTask(runningTaskInfo, continuation);
        return objSwitchProjectedTask == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSwitchProjectedTask : Unit.INSTANCE;
    }
}
