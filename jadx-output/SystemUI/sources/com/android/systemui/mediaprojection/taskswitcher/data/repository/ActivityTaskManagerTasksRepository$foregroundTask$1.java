package com.android.systemui.mediaprojection.taskswitcher.data.repository;

import android.app.ActivityManager;
import android.app.ITaskStackListener;
import android.app.TaskStackListener;
import android.util.Log;
import com.android.systemui.common.coroutine.ChannelExt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class ActivityTaskManagerTasksRepository$foregroundTask$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ ActivityTaskManagerTasksRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActivityTaskManagerTasksRepository$foregroundTask$1(ActivityTaskManagerTasksRepository activityTaskManagerTasksRepository, Continuation continuation) {
        super(2, continuation);
        this.this$0 = activityTaskManagerTasksRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ActivityTaskManagerTasksRepository$foregroundTask$1 activityTaskManagerTasksRepository$foregroundTask$1 = new ActivityTaskManagerTasksRepository$foregroundTask$1(this.this$0, continuation);
        activityTaskManagerTasksRepository$foregroundTask$1.L$0 = obj;
        return activityTaskManagerTasksRepository$foregroundTask$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ActivityTaskManagerTasksRepository$foregroundTask$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ITaskStackListener iTaskStackListener = new TaskStackListener() { // from class: com.android.systemui.mediaprojection.taskswitcher.data.repository.ActivityTaskManagerTasksRepository$foregroundTask$1$listener$1
                public void onTaskMovedToFront(ActivityManager.RunningTaskInfo runningTaskInfo) {
                    Log.d("TasksRepository", "onTaskMovedToFront: " + runningTaskInfo);
                    ChannelExt.INSTANCE.trySendWithFailureLogging(producerScope, runningTaskInfo, "TasksRepository", "updated state");
                }
            };
            this.this$0.activityTaskManager.registerTaskStackListener(iTaskStackListener);
            ActivityTaskManagerTasksRepository activityTaskManagerTasksRepository = this.this$0;
            ActivityTaskManagerTasksRepository$foregroundTask$1$$ExternalSyntheticLambda0 activityTaskManagerTasksRepository$foregroundTask$1$$ExternalSyntheticLambda0 = new ActivityTaskManagerTasksRepository$foregroundTask$1$$ExternalSyntheticLambda0();
            activityTaskManagerTasksRepository$foregroundTask$1$$ExternalSyntheticLambda0.f$0 = activityTaskManagerTasksRepository;
            activityTaskManagerTasksRepository$foregroundTask$1$$ExternalSyntheticLambda0.f$1 = iTaskStackListener;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(iTaskStackListener);
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, activityTaskManagerTasksRepository$foregroundTask$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
