package com.android.systemui.authentication.data.repository;

import android.content.Context;
import android.os.UserHandle;
import android.text.ShowSecretsSetting;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class AuthenticationRepositoryImpl$isShowPasswordsTouchEnabled$2$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ int $userId;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ AuthenticationRepositoryImpl this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.authentication.data.repository.AuthenticationRepositoryImpl$isShowPasswordsTouchEnabled$2$1$1, reason: invalid class name */
    public final class AnonymousClass1 implements Function0 {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ Runnable $unregister;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            switch (this.$r8$classId) {
                case 0:
                    this.$unregister.run();
                    break;
                default:
                    this.$unregister.run();
                    break;
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthenticationRepositoryImpl$isShowPasswordsTouchEnabled$2$1(AuthenticationRepositoryImpl authenticationRepositoryImpl, int i, Continuation continuation) {
        super(2, continuation);
        this.this$0 = authenticationRepositoryImpl;
        this.$userId = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        AuthenticationRepositoryImpl$isShowPasswordsTouchEnabled$2$1 authenticationRepositoryImpl$isShowPasswordsTouchEnabled$2$1 = new AuthenticationRepositoryImpl$isShowPasswordsTouchEnabled$2$1(this.this$0, this.$userId, continuation);
        authenticationRepositoryImpl$isShowPasswordsTouchEnabled$2$1.L$0 = obj;
        return authenticationRepositoryImpl$isShowPasswordsTouchEnabled$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AuthenticationRepositoryImpl$isShowPasswordsTouchEnabled$2$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Context contextCreateContextAsUser = this.this$0.context.createContextAsUser(UserHandle.of(this.$userId), 0);
            AuthenticationRepositoryImpl$isShowPasswordsTouchEnabled$2$1$unregister$1 authenticationRepositoryImpl$isShowPasswordsTouchEnabled$2$1$unregister$1 = new AuthenticationRepositoryImpl$isShowPasswordsTouchEnabled$2$1$unregister$1(0);
            authenticationRepositoryImpl$isShowPasswordsTouchEnabled$2$1$unregister$1.$$this$callbackFlow = producerScope;
            authenticationRepositoryImpl$isShowPasswordsTouchEnabled$2$1$unregister$1.$userContext = contextCreateContextAsUser;
            VarHandle.storeStoreFence();
            Runnable runnableRegisterCallback = ShowSecretsSetting.registerCallback(contextCreateContextAsUser, authenticationRepositoryImpl$isShowPasswordsTouchEnabled$2$1$unregister$1);
            producerScope.mo11133trySendJP2dKIU(Boxing.boxBoolean(ShowSecretsSetting.shouldShowTouchInput(contextCreateContextAsUser)));
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
            anonymousClass1.$unregister = runnableRegisterCallback;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(contextCreateContextAsUser);
            this.L$2 = SpillingKt.nullOutSpilledVariable(runnableRegisterCallback);
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, anonymousClass1, this) == coroutine_suspended) {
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
