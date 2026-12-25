package com.android.systemui.user.data.repository;

import com.android.systemui.common.coroutine.ChannelExt;
import com.android.systemui.user.data.model.SelectedUserModel;
import com.android.systemui.user.data.model.SelectionStatus;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class UserRepositoryImpl$selectedUser$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Ref$ObjectRef<SelectionStatus> $currentSelectionStatus;
    final /* synthetic */ UserRepositoryImpl $this_run;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserRepositoryImpl$selectedUser$1$1(UserRepositoryImpl userRepositoryImpl, Ref$ObjectRef ref$ObjectRef, Continuation continuation) {
        super(2, continuation);
        this.$this_run = userRepositoryImpl;
        this.$currentSelectionStatus = ref$ObjectRef;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void invokeSuspend$send(Ref$ObjectRef ref$ObjectRef, ProducerScope producerScope, UserRepositoryImpl userRepositoryImpl, SelectionStatus selectionStatus) {
        ref$ObjectRef.element = selectionStatus;
        ChannelExt.INSTANCE.trySendWithFailureLogging(producerScope, new SelectedUserModel(userRepositoryImpl.tracker.getUserInfo(), selectionStatus), "UserRepository", "updated state");
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        UserRepositoryImpl$selectedUser$1$1 userRepositoryImpl$selectedUser$1$1 = new UserRepositoryImpl$selectedUser$1$1(this.$this_run, this.$currentSelectionStatus, continuation);
        userRepositoryImpl$selectedUser$1$1.L$0 = obj;
        return userRepositoryImpl$selectedUser$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((UserRepositoryImpl$selectedUser$1$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Ref$ObjectRef<SelectionStatus> ref$ObjectRef = this.$currentSelectionStatus;
            UserRepositoryImpl userRepositoryImpl = this.$this_run;
            UserRepositoryImpl$selectedUser$1$1$callback$1 userRepositoryImpl$selectedUser$1$1$callback$1 = new UserRepositoryImpl$selectedUser$1$1$callback$1();
            userRepositoryImpl$selectedUser$1$1$callback$1.$currentSelectionStatus = ref$ObjectRef;
            userRepositoryImpl$selectedUser$1$1$callback$1.$$this$conflatedCallbackFlow = producerScope;
            userRepositoryImpl$selectedUser$1$1$callback$1.$this_run = userRepositoryImpl;
            VarHandle.storeStoreFence();
            userRepositoryImpl.tracker.addCallback(userRepositoryImpl$selectedUser$1$1$callback$1, ExecutorsKt.asExecutor(this.$this_run.mainDispatcher));
            Ref$ObjectRef<SelectionStatus> ref$ObjectRef2 = this.$currentSelectionStatus;
            invokeSuspend$send(ref$ObjectRef2, producerScope, this.$this_run, ref$ObjectRef2.element);
            UserRepositoryImpl userRepositoryImpl2 = this.$this_run;
            UserRepositoryImpl$selectedUser$1$1$$ExternalSyntheticLambda0 userRepositoryImpl$selectedUser$1$1$$ExternalSyntheticLambda0 = new UserRepositoryImpl$selectedUser$1$1$$ExternalSyntheticLambda0();
            userRepositoryImpl$selectedUser$1$1$$ExternalSyntheticLambda0.f$0 = userRepositoryImpl2;
            userRepositoryImpl$selectedUser$1$1$$ExternalSyntheticLambda0.f$1 = userRepositoryImpl$selectedUser$1$1$callback$1;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(userRepositoryImpl$selectedUser$1$1$callback$1);
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, userRepositoryImpl$selectedUser$1$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
