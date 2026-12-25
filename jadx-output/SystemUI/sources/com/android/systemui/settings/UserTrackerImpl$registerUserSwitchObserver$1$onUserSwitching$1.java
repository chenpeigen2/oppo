package com.android.systemui.settings;

import android.os.IRemoteCallback;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class UserTrackerImpl$registerUserSwitchObserver$1$onUserSwitching$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ int $newUserId;
    final /* synthetic */ IRemoteCallback $reply;
    int label;
    final /* synthetic */ UserTrackerImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserTrackerImpl$registerUserSwitchObserver$1$onUserSwitching$1(UserTrackerImpl userTrackerImpl, int i, IRemoteCallback iRemoteCallback, Continuation continuation) {
        super(2, continuation);
        this.this$0 = userTrackerImpl;
        this.$newUserId = i;
        this.$reply = iRemoteCallback;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new UserTrackerImpl$registerUserSwitchObserver$1$onUserSwitching$1(this.this$0, this.$newUserId, this.$reply, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((UserTrackerImpl$registerUserSwitchObserver$1$onUserSwitching$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            UserTrackerImpl userTrackerImpl = this.this$0;
            int i2 = this.$newUserId;
            IRemoteCallback iRemoteCallback = this.$reply;
            UserTrackerImpl$registerUserSwitchObserver$1$onUserSwitching$1$$ExternalSyntheticLambda0 userTrackerImpl$registerUserSwitchObserver$1$onUserSwitching$1$$ExternalSyntheticLambda0 = new UserTrackerImpl$registerUserSwitchObserver$1$onUserSwitching$1$$ExternalSyntheticLambda0();
            userTrackerImpl$registerUserSwitchObserver$1$onUserSwitching$1$$ExternalSyntheticLambda0.f$0 = iRemoteCallback;
            VarHandle.storeStoreFence();
            this.label = 1;
            if (userTrackerImpl.handleUserSwitchingCoroutines(i2, userTrackerImpl$registerUserSwitchObserver$1$onUserSwitching$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
