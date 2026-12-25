package com.android.systemui.mediaprojection.taskswitcher.domain.interactor;

import android.app.ActivityManager;
import android.util.Log;
import com.android.systemui.mediaprojection.data.model.MediaProjectionState;
import com.android.systemui.mediaprojection.taskswitcher.domain.model.TaskSwitchState;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class TaskSwitchInteractor$special$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ TaskSwitchInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TaskSwitchInteractor$special$$inlined$flatMapLatest$1(Continuation continuation, TaskSwitchInteractor taskSwitchInteractor) {
        super(3, continuation);
        this.this$0 = taskSwitchInteractor;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        TaskSwitchInteractor$special$$inlined$flatMapLatest$1 taskSwitchInteractor$special$$inlined$flatMapLatest$1 = new TaskSwitchInteractor$special$$inlined$flatMapLatest$1((Continuation) obj3, this.this$0);
        taskSwitchInteractor$special$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        taskSwitchInteractor$special$$inlined$flatMapLatest$1.L$1 = obj2;
        return taskSwitchInteractor$special$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow flowFlowOf;
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MediaProjectionState mediaProjectionState = (MediaProjectionState) obj2;
            Log.d("TaskSwitchInteractor", "MediaProjectionState -> " + mediaProjectionState);
            if (mediaProjectionState instanceof MediaProjectionState.Projecting.SingleTask) {
                ActivityManager.RunningTaskInfo task = ((MediaProjectionState.Projecting.SingleTask) mediaProjectionState).getTask();
                Flow foregroundTask = this.this$0.tasksRepository.getForegroundTask();
                TaskSwitchInteractor taskSwitchInteractor = this.this$0;
                TaskSwitchInteractor$taskSwitchChanges$lambda$1$$inlined$map$1 taskSwitchInteractor$taskSwitchChanges$lambda$1$$inlined$map$1 = new TaskSwitchInteractor$taskSwitchChanges$lambda$1$$inlined$map$1();
                taskSwitchInteractor$taskSwitchChanges$lambda$1$$inlined$map$1.$this_unsafeTransform$inlined = foregroundTask;
                taskSwitchInteractor$taskSwitchChanges$lambda$1$$inlined$map$1.this$0 = taskSwitchInteractor;
                taskSwitchInteractor$taskSwitchChanges$lambda$1$$inlined$map$1.$projectedTask$inlined = task;
                VarHandle.storeStoreFence();
                flowFlowOf = taskSwitchInteractor$taskSwitchChanges$lambda$1$$inlined$map$1;
            } else {
                if (!(mediaProjectionState instanceof MediaProjectionState.Projecting.EntireScreen) && !(mediaProjectionState instanceof MediaProjectionState.Projecting.NoScreen) && !(mediaProjectionState instanceof MediaProjectionState.Projecting.AppContent) && !(mediaProjectionState instanceof MediaProjectionState.NotProjecting)) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                flowFlowOf = FlowKt.flowOf(TaskSwitchState.NotProjectingTask.INSTANCE);
            }
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(obj2);
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flowFlowOf, this) == coroutine_suspended) {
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
