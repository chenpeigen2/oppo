package com.android.systemui.screencapture.common.data.repository;

import com.android.systemui.kairos.BuildScopeKt;
import com.android.systemui.shared.system.TaskStackChangeListeners;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.channels.ProducerScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class ScreenCaptureRecentTaskRepositoryImpl$recentTasks$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ TaskStackChangeListeners $taskStackChangeListeners;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenCaptureRecentTaskRepositoryImpl$recentTasks$1(TaskStackChangeListeners taskStackChangeListeners, Continuation continuation) {
        super(2, continuation);
        this.$taskStackChangeListeners = taskStackChangeListeners;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ScreenCaptureRecentTaskRepositoryImpl$recentTasks$1 screenCaptureRecentTaskRepositoryImpl$recentTasks$1 = new ScreenCaptureRecentTaskRepositoryImpl$recentTasks$1(this.$taskStackChangeListeners, continuation);
        screenCaptureRecentTaskRepositoryImpl$recentTasks$1.L$0 = obj;
        return screenCaptureRecentTaskRepositoryImpl$recentTasks$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ScreenCaptureRecentTaskRepositoryImpl$recentTasks$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ScreenCaptureRecentTaskRepositoryImpl$recentTasks$1$listener$1 screenCaptureRecentTaskRepositoryImpl$recentTasks$1$listener$1 = new ScreenCaptureRecentTaskRepositoryImpl$recentTasks$1$listener$1();
            screenCaptureRecentTaskRepositoryImpl$recentTasks$1$listener$1.$$this$conflatedCallbackFlow = producerScope;
            VarHandle.storeStoreFence();
            this.$taskStackChangeListeners.registerTaskStackListener(screenCaptureRecentTaskRepositoryImpl$recentTasks$1$listener$1);
            TaskStackChangeListeners taskStackChangeListeners = this.$taskStackChangeListeners;
            ScreenCaptureRecentTaskRepositoryImpl$recentTasks$1$$ExternalSyntheticLambda0 screenCaptureRecentTaskRepositoryImpl$recentTasks$1$$ExternalSyntheticLambda0 = new ScreenCaptureRecentTaskRepositoryImpl$recentTasks$1$$ExternalSyntheticLambda0();
            screenCaptureRecentTaskRepositoryImpl$recentTasks$1$$ExternalSyntheticLambda0.f$0 = taskStackChangeListeners;
            screenCaptureRecentTaskRepositoryImpl$recentTasks$1$$ExternalSyntheticLambda0.f$1 = screenCaptureRecentTaskRepositoryImpl$recentTasks$1$listener$1;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(screenCaptureRecentTaskRepositoryImpl$recentTasks$1$listener$1);
            this.label = 1;
            if (BuildScopeKt.awaitClose(screenCaptureRecentTaskRepositoryImpl$recentTasks$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        Regex$$ExternalSyntheticBUOutline0.m$1();
        return null;
    }
}
